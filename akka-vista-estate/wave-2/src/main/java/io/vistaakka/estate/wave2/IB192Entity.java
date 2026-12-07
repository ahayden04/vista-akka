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
 *   Prefix: IB | Name: INTEGRATED BILLING | ^DIC(9.4) IEN: 192 | Wave: 2
 *   Owned FileMan Files: 252 (252 with live ^DD schemas, 4028 total ^DD fields) | Primary File: #363.2 (^IBA(363.2,)
 *   Mapped RPCs: 26 | MUMPS Routines: 2278
 */
@Component(id = "vista-ib-192")
public class IB192Entity extends EventSourcedEntity<IB192Entity.State, IB192Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2:^DPT(", "350:^IB(", "350.1:^IBE(350.1,", "350.2:^IBE(350.2,", "350.21:^IBE(350.21,", "350.3:^IBE(350.3,", "350.4:^IBE(350.4,", "350.41:^IBE(350.41,", "350.5:^IBE(350.5,", "350.6:^IBE(350.6,", "350.7:^IBE(350.7,", "350.71:^IBE(350.71,", "350.8:^IBE(350.8,", "350.9:^IBE(350.9,", "351:^IBE(351,", "351.1:^IBE(351.1,");
  public static final List<String> MAPPED_RPCS = List.of("IBARXM QUERY ONLY", "IBARXM TRANS DATA", "IBARXM TRANS BILL", "IBARXM QUERY SUPPRESS USER", "IBO MT LTC COPAY QUERY", "IBCN INSURANCE QUERY", "IBCN INSURANCE QUERY TASK", "IBTAS 837 CLAIM DATA", "IBTAS 837 EDICLAIMS", "IBTAS 837 ACK", "IBTAS HEALTH", "IBECEA COPAY SYNCH", "IBTAS FACILITY BY VISN", "IBTAS 277STAT", "IBTAS 837 FHIR ENABLE", "IBTAS 837 TEST CLAIMS");
  public static final String PRIMARY_FILE_NUM = "363.2";
  public static final int DD_FILES_TYPED = 252;
  public static final int DD_FIELDS_TYPED = 4028;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2", buildSchema_2());
    map.put("350", buildSchema_350());
    map.put("350.1", buildSchema_350_1());
    map.put("350.2", buildSchema_350_2());
    map.put("350.21", buildSchema_350_21());
    map.put("350.3", buildSchema_350_3());
    map.put("350.4", buildSchema_350_4());
    map.put("350.41", buildSchema_350_41());
    map.put("350.5", buildSchema_350_5());
    map.put("350.6", buildSchema_350_6());
    map.put("350.7", buildSchema_350_7());
    map.put("350.71", buildSchema_350_71());
    map.put("350.8", buildSchema_350_8());
    map.put("350.9", buildSchema_350_9());
    map.put("351", buildSchema_351());
    map.put("351.1", buildSchema_351_1());
    map.put("351.2", buildSchema_351_2());
    map.put("351.3", buildSchema_351_3());
    map.put("351.5", buildSchema_351_5());
    map.put("351.51", buildSchema_351_51());
    map.put("351.52", buildSchema_351_52());
    map.put("351.53", buildSchema_351_53());
    map.put("351.6", buildSchema_351_6());
    map.put("351.61", buildSchema_351_61());
    map.put("351.62", buildSchema_351_62());
    map.put("351.67", buildSchema_351_67());
    map.put("351.7", buildSchema_351_7());
    map.put("351.701", buildSchema_351_701());
    map.put("351.71", buildSchema_351_71());
    map.put("351.73", buildSchema_351_73());
    map.put("351.81", buildSchema_351_81());
    map.put("351.82", buildSchema_351_82());
    map.put("351.83", buildSchema_351_83());
    map.put("351.9", buildSchema_351_9());
    map.put("351.91", buildSchema_351_91());
    map.put("352.1", buildSchema_352_1());
    map.put("352.2", buildSchema_352_2());
    map.put("352.3", buildSchema_352_3());
    map.put("352.4", buildSchema_352_4());
    map.put("352.5", buildSchema_352_5());
    map.put("353", buildSchema_353());
    map.put("353.1", buildSchema_353_1());
    map.put("353.2", buildSchema_353_2());
    map.put("353.3", buildSchema_353_3());
    map.put("353.4", buildSchema_353_4());
    map.put("353.5", buildSchema_353_5());
    map.put("354", buildSchema_354());
    map.put("354.1", buildSchema_354_1());
    map.put("354.2", buildSchema_354_2());
    map.put("354.3", buildSchema_354_3());
    map.put("354.4", buildSchema_354_4());
    map.put("354.5", buildSchema_354_5());
    map.put("354.6", buildSchema_354_6());
    map.put("354.7", buildSchema_354_7());
    map.put("354.71", buildSchema_354_71());
    map.put("354.75", buildSchema_354_75());
    map.put("355.1", buildSchema_355_1());
    map.put("355.12", buildSchema_355_12());
    map.put("355.13", buildSchema_355_13());
    map.put("355.2", buildSchema_355_2());
    map.put("355.3", buildSchema_355_3());
    map.put("355.31", buildSchema_355_31());
    map.put("355.32", buildSchema_355_32());
    map.put("355.33", buildSchema_355_33());
    map.put("355.34", buildSchema_355_34());
    map.put("355.35", buildSchema_355_35());
    map.put("355.351", buildSchema_355_351());
    map.put("355.36", buildSchema_355_36());
    map.put("355.4", buildSchema_355_4());
    map.put("355.5", buildSchema_355_5());
    map.put("355.6", buildSchema_355_6());
    map.put("355.7", buildSchema_355_7());
    map.put("355.8", buildSchema_355_8());
    map.put("355.81", buildSchema_355_81());
    map.put("355.82", buildSchema_355_82());
    map.put("355.9", buildSchema_355_9());
    map.put("355.91", buildSchema_355_91());
    map.put("355.92", buildSchema_355_92());
    map.put("355.93", buildSchema_355_93());
    map.put("355.95", buildSchema_355_95());
    map.put("355.96", buildSchema_355_96());
    map.put("355.97", buildSchema_355_97());
    map.put("355.98", buildSchema_355_98());
    map.put("355.99", buildSchema_355_99());
    map.put("356", buildSchema_356());
    map.put("356.001", buildSchema_356_001());
    map.put("356.002", buildSchema_356_002());
    map.put("356.003", buildSchema_356_003());
    map.put("356.004", buildSchema_356_004());
    map.put("356.005", buildSchema_356_005());
    map.put("356.006", buildSchema_356_006());
    map.put("356.007", buildSchema_356_007());
    map.put("356.008", buildSchema_356_008());
    map.put("356.009", buildSchema_356_009());
    map.put("356.01", buildSchema_356_01());
    map.put("356.011", buildSchema_356_011());
    map.put("356.012", buildSchema_356_012());
    map.put("356.013", buildSchema_356_013());
    map.put("356.014", buildSchema_356_014());
    map.put("356.015", buildSchema_356_015());
    map.put("356.016", buildSchema_356_016());
    map.put("356.017", buildSchema_356_017());
    map.put("356.018", buildSchema_356_018());
    map.put("356.019", buildSchema_356_019());
    map.put("356.02", buildSchema_356_02());
    map.put("356.021", buildSchema_356_021());
    map.put("356.022", buildSchema_356_022());
    map.put("356.023", buildSchema_356_023());
    map.put("356.1", buildSchema_356_1());
    map.put("356.11", buildSchema_356_11());
    map.put("356.2", buildSchema_356_2());
    map.put("356.21", buildSchema_356_21());
    map.put("356.22", buildSchema_356_22());
    map.put("356.25", buildSchema_356_25());
    map.put("356.26", buildSchema_356_26());
    map.put("356.3", buildSchema_356_3());
    map.put("356.399", buildSchema_356_399());
    map.put("356.4", buildSchema_356_4());
    map.put("356.5", buildSchema_356_5());
    map.put("356.6", buildSchema_356_6());
    map.put("356.7", buildSchema_356_7());
    map.put("356.8", buildSchema_356_8());
    map.put("356.85", buildSchema_356_85());
    map.put("356.9", buildSchema_356_9());
    map.put("356.91", buildSchema_356_91());
    map.put("356.93", buildSchema_356_93());
    map.put("356.94", buildSchema_356_94());
    map.put("357", buildSchema_357());
    map.put("357.1", buildSchema_357_1());
    map.put("357.2", buildSchema_357_2());
    map.put("357.3", buildSchema_357_3());
    map.put("357.4", buildSchema_357_4());
    map.put("357.5", buildSchema_357_5());
    map.put("357.6", buildSchema_357_6());
    map.put("357.7", buildSchema_357_7());
    map.put("357.8", buildSchema_357_8());
    map.put("357.91", buildSchema_357_91());
    map.put("357.92", buildSchema_357_92());
    map.put("358", buildSchema_358());
    map.put("358.1", buildSchema_358_1());
    map.put("358.2", buildSchema_358_2());
    map.put("358.3", buildSchema_358_3());
    map.put("358.4", buildSchema_358_4());
    map.put("358.5", buildSchema_358_5());
    map.put("358.6", buildSchema_358_6());
    map.put("358.7", buildSchema_358_7());
    map.put("358.8", buildSchema_358_8());
    map.put("358.91", buildSchema_358_91());
    map.put("36", buildSchema_36());
    map.put("360", buildSchema_360());
    map.put("361", buildSchema_361());
    map.put("361.1", buildSchema_361_1());
    map.put("361.2", buildSchema_361_2());
    map.put("361.3", buildSchema_361_3());
    map.put("361.4", buildSchema_361_4());
    map.put("362.1", buildSchema_362_1());
    map.put("362.3", buildSchema_362_3());
    map.put("362.4", buildSchema_362_4());
    map.put("362.5", buildSchema_362_5());
    map.put("363", buildSchema_363());
    map.put("363.1", buildSchema_363_1());
    map.put("363.2", buildSchema_363_2());
    map.put("363.21", buildSchema_363_21());
    map.put("363.3", buildSchema_363_3());
    map.put("363.31", buildSchema_363_31());
    map.put("363.32", buildSchema_363_32());
    map.put("363.33", buildSchema_363_33());
    map.put("363.34", buildSchema_363_34());
    map.put("364", buildSchema_364());
    map.put("364.1", buildSchema_364_1());
    map.put("364.2", buildSchema_364_2());
    map.put("364.3", buildSchema_364_3());
    map.put("364.4", buildSchema_364_4());
    map.put("364.5", buildSchema_364_5());
    map.put("364.6", buildSchema_364_6());
    map.put("364.7", buildSchema_364_7());
    map.put("364.8", buildSchema_364_8());
    map.put("364.9", buildSchema_364_9());
    map.put("364.91", buildSchema_364_91());
    map.put("364.92", buildSchema_364_92());
    map.put("364.99", buildSchema_364_99());
    map.put("364.991", buildSchema_364_991());
    map.put("365", buildSchema_365());
    map.put("365.011", buildSchema_365_011());
    map.put("365.012", buildSchema_365_012());
    map.put("365.013", buildSchema_365_013());
    map.put("365.014", buildSchema_365_014());
    map.put("365.015", buildSchema_365_015());
    map.put("365.016", buildSchema_365_016());
    map.put("365.017", buildSchema_365_017());
    map.put("365.018", buildSchema_365_018());
    map.put("365.021", buildSchema_365_021());
    map.put("365.022", buildSchema_365_022());
    map.put("365.023", buildSchema_365_023());
    map.put("365.024", buildSchema_365_024());
    map.put("365.025", buildSchema_365_025());
    map.put("365.026", buildSchema_365_026());
    map.put("365.027", buildSchema_365_027());
    map.put("365.028", buildSchema_365_028());
    map.put("365.029", buildSchema_365_029());
    map.put("365.031", buildSchema_365_031());
    map.put("365.032", buildSchema_365_032());
    map.put("365.033", buildSchema_365_033());
    map.put("365.034", buildSchema_365_034());
    map.put("365.035", buildSchema_365_035());
    map.put("365.036", buildSchema_365_036());
    map.put("365.037", buildSchema_365_037());
    map.put("365.038", buildSchema_365_038());
    map.put("365.039", buildSchema_365_039());
    map.put("365.041", buildSchema_365_041());
    map.put("365.042", buildSchema_365_042());
    map.put("365.043", buildSchema_365_043());
    map.put("365.044", buildSchema_365_044());
    map.put("365.045", buildSchema_365_045());
    map.put("365.046", buildSchema_365_046());
    map.put("365.1", buildSchema_365_1());
    map.put("365.11", buildSchema_365_11());
    map.put("365.12", buildSchema_365_12());
    map.put("365.13", buildSchema_365_13());
    map.put("365.14", buildSchema_365_14());
    map.put("365.15", buildSchema_365_15());
    map.put("365.18", buildSchema_365_18());
    map.put("365.19", buildSchema_365_19());
    map.put("365.2", buildSchema_365_2());
    map.put("365.3", buildSchema_365_3());
    map.put("366.01", buildSchema_366_01());
    map.put("366.02", buildSchema_366_02());
    map.put("366.03", buildSchema_366_03());
    map.put("366.11", buildSchema_366_11());
    map.put("366.12", buildSchema_366_12());
    map.put("366.13", buildSchema_366_13());
    map.put("366.14", buildSchema_366_14());
    map.put("366.15", buildSchema_366_15());
    map.put("366.17", buildSchema_366_17());
    map.put("367", buildSchema_367());
    map.put("367.1", buildSchema_367_1());
    map.put("367.11", buildSchema_367_11());
    map.put("368", buildSchema_368());
    map.put("368.001", buildSchema_368_001());
    map.put("368.002", buildSchema_368_002());
    map.put("372", buildSchema_372());
    map.put("373", buildSchema_373());
    map.put("375", buildSchema_375());
    map.put("399", buildSchema_399());
    map.put("399.1", buildSchema_399_1());
    map.put("399.2", buildSchema_399_2());
    map.put("399.3", buildSchema_399_3());
    map.put("399.4", buildSchema_399_4());
    map.put("399.5", buildSchema_399_5());
    map.put("399.6", buildSchema_399_6());
    map.put("409.95", buildSchema_409_95());
    map.put("409.96", buildSchema_409_96());
    return Map.copyOf(map);
  }

  private static void addFields_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("M:MALE", "F:FEMALE"), true));
    list.add(new FileManDD.FieldSpec(".024", "SELF IDENTIFIED GENDER", "selfIdentifiedGender", "SET_OF_CODES", ".24", "4", "", List.of("M:Man", "F:Woman", "TM:Transgender Man", "TF:Transgender Woman", "O:A gender not listed here", "N:Prefer not to answer", "B:Non-Binary"), false));
    list.add(new FileManDD.FieldSpec(".025", "SEXUAL ORIENTATION", "sexualOrientation", "MULTIPLE", ".025", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0251", "SEXUAL ORIENTATION FREE TEXT", "sexualOrientationFreeText", "STRING", ".241", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".033", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MARITAL STATUS", "maritalStatus", "POINTER", "0", "5", "11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "RACE", "race", "POINTER", "0", "6", "10", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "OCCUPATION", "occupation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RELIGIOUS PREFERENCE", "religiousPreference", "POINTER", "0", "8", "13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".081", "DUPLICATE STATUS", "duplicateStatus", "SET_OF_CODES", "0", "18", "", List.of("0:NO UNRESOLVED DUPLICATES", "1:CHECK DUPLICATE RECORDS FILE"), false));
    list.add(new FileManDD.FieldSpec(".082", "PATIENT MERGED TO", "patientMergedTo", "POINTER", "0", "19", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".083", "CHECK FOR DUPLICATE", "checkForDuplicate", "SET_OF_CODES", "0", "20", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".0901", "TERMINAL DIGIT OF SSN", "terminalDigitOfSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0905", "1U4N", "f_0905_1u4n", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0906", "PSEUDO SSN REASON", "pseudoSsnReason", "SET_OF_CODES", "SSN", "1", "", List.of("R:REFUSED TO PROVIDE", "S:SSN UNKNOWN/FOLLOW-UP REQUIRED", "N:NO SSN ASSIGNED"), false));
    list.add(new FileManDD.FieldSpec(".0907", "SSN VERIFICATION STATUS", "ssnVerificationStatus", "SET_OF_CODES", "SSN", "2", "", List.of("4:VERIFIED", "2:INVALID"), false));
    list.add(new FileManDD.FieldSpec(".091", "REMARKS", "remarks", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".092", "PLACE OF BIRTH [CITY]", "placeOfBirthCity", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".093", "PLACE OF BIRTH [STATE]", "placeOfBirthState", "POINTER", "0", "12", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0931", "PLACE OF BIRTH COUNTRY", "placeOfBirthCountry", "POINTER", ".24", "6", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0932", "PLACE OF BIRTH PROVINCE", "placeOfBirthProvince", "STRING", ".24", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".096", "WHO ENTERED PATIENT", "whoEnteredPatient", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".097", "DATE ENTERED INTO FILE", "dateEnteredIntoFile", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".098", "HOW WAS PATIENT ENTERED?", "howWasPatientEntered", "SET_OF_CODES", "0", "17", "", List.of("1:10-10T REGISTRATION"), false));
    list.add(new FileManDD.FieldSpec(".1", "WARD LOCATION", "wardLocation", "STRING", ".1", "E1,30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".101", "ROOM-BED", "roomBed", "STRING", ".101", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".102", "CURRENT MOVEMENT", "currentMovement", "POINTER", ".102", "1", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".103", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", ".103", "1", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".104", "PROVIDER", "provider", "POINTER", ".104", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1041", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", ".1041", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".105", "CURRENT ADMISSION", "currentAdmission", "POINTER", ".105", "1", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".106", "LAST DMMS EPISODE NUMBER", "lastDmmsEpisodeNumber", "NUMBER", ".106", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".107", "LODGER WARD LOCATION", "lodgerWardLocation", "STRING", ".107", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".108", "CURRENT ROOM", "currentRoom", "POINTER", ".108", "1", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".109", "EXCLUDE FROM FACILITY DIR", "excludeFromFacilityDir", "SET_OF_CODES", ".109", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1112", "ZIP+4", "zip4", "STRING", ".11", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1118", "STREET ADDRESS CASS IND", "streetAddressCassInd", "SET_OF_CODES", ".11", "18", "", List.of("Y:CERTIFIED BY CASS", "F:FAILED CASS CERTIFICATION", "NC:NOT CHECKED AGAINST CASS", "PV:PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".1119", "MAILING ADDR OVERRIDE IND", "mailingAddrOverrideInd", "STRING", ".11", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1151", "RESIDENTIAL ADDRESS [LINE 1]", "residentialAddressLine1", "STRING", ".115", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1152", "RESIDENTIAL ADDRESS [LINE 2]", "residentialAddressLine2", "STRING", ".115", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1153", "RESIDENTIAL ADDRESS [LINE 3]", "residentialAddressLine3", "STRING", ".115", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1154", "RESIDENTIAL CITY", "residentialCity", "STRING", ".115", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1155", "RESIDENTIAL STATE", "residentialState", "POINTER", ".115", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1156", "RESIDENTIAL ZIP+4", "residentialZip4", "STRING", ".115", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1157", "RESIDENTIAL COUNTY", "residentialCounty", "NUMBER", ".115", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11571", "RESIDENTIAL PROVINCE", "residentialProvince", "STRING", ".115", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11572", "RESIDENTIAL POSTAL CODE", "residentialPostalCode", "STRING", ".115", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11573", "RESIDENTIAL COUNTRY", "residentialCountry", "POINTER", ".115", "10", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1158", "RESIDENTIAL ADDR CHANGE DT/TM", "residentialAddrChangeDtTm", "DATE_FM", ".115", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11581", "RESIDENTIAL ADDR CHANGE SITE", "residentialAddrChangeSite", "POINTER", ".115", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11582", "RESIDENTIAL ADDR CHANGE SOURCE", "residentialAddrChangeSource", "SET_OF_CODES", ".115", "12", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "NCOA:NCOA", "BVA:BVA", "USPS:USPS", "LACS:LACS", "VOA:VOA", "VET360:VET360", "VAINS:VAINS", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".11583", "RESIDENTIAL ADDR CHANGE USER", "residentialAddrChangeUser", "POINTER", ".115", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1159", "RESIDENTIAL ADDR CASS IND", "residentialAddrCassInd", "SET_OF_CODES", ".115", "19", "", List.of("Y:CERTIFIED BY CASS", "F:FAILED CASS CERTIFICATION", "NC:NOT CHECKED AGAINST CASS", "PV:PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".11591", "RESIDENTIAL ADDR OVERRIDE IND", "residentialAddrOverrideInd", "STRING", ".115", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "COUNTY", "county", "NUMBER", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1171", "PROVINCE", "province", "STRING", ".11", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1172", "POSTAL CODE", "postalCode", "STRING", ".11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1173", "COUNTRY", "country", "POINTER", ".11", "10", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".118", "ADDRESS CHANGE DT/TM", "addressChangeDtTm", "DATE_FM", ".11", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".119", "ADDRESS CHANGE SOURCE", "addressChangeSource", "SET_OF_CODES", ".11", "14", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "NCOA:NCOA", "BVA:BVA", "VAINS:VAINS", "USPS:USPS", "LACS:LACS", "VOA:VOA", "VET360:VET360", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".12", "ADDRESS CHANGE SITE", "addressChangeSite", "POINTER", ".11", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".121", "BAD ADDRESS INDICATOR", "badAddressIndicator", "SET_OF_CODES", ".11", "16", "", List.of("1:UNDELIVERABLE", "2:HOMELESS", "3:OTHER", "4:ADDRESS NOT FOUND"), false));
    list.add(new FileManDD.FieldSpec(".12105", "TEMPORARY ADDRESS ACTIVE?", "temporaryAddressActive", "SET_OF_CODES", ".121", "9", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".1211", "TEMPORARY STREET [LINE 1]", "temporaryStreetLine1", "STRING", ".121", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12111", "TEMPORARY ADDRESS COUNTY", "temporaryAddressCounty", "NUMBER", ".121", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12112", "TEMPORARY ZIP+4", "temporaryZip4", "STRING", ".121", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12113", "TEMPORARY ADDRESS CHANGE DT/TM", "temporaryAddressChangeDtTm", "DATE_FM", ".121", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12114", "TEMPORARY ADDRESS CHANGE SITE", "temporaryAddressChangeSite", "POINTER", ".121", "14", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12115", "TEMPORARY ADDR CASS IND", "temporaryAddrCassInd", "SET_OF_CODES", ".121", "15", "", List.of("Y:CERTIFIED BY CASS", "F:FAILED CASS CERTIFICATION", "NC:NOT CHECKED AGAINST CASS", "PV:PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".12116", "TEMPORARY COUNTRY CODE", "temporaryCountryCode", "POINTER", ".121", "16", "12.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12117", "TEMPORARY EXTENSION", "temporaryExtension", "STRING", ".121", "17", "", List.of(), false));
  }

  private static void addFields_2_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".1212", "TEMPORARY STREET [LINE 2]", "temporaryStreetLine2", "STRING", ".121", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1213", "TEMPORARY STREET [LINE 3]", "temporaryStreetLine3", "STRING", ".121", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1214", "TEMPORARY CITY", "temporaryCity", "STRING", ".121", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1215", "TEMPORARY STATE", "temporaryState", "POINTER", ".121", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1216", "TEMPORARY ZIP CODE", "temporaryZipCode", "STRING", ".121", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1217", "TEMPORARY ADDRESS START DATE", "temporaryAddressStartDate", "DATE_FM", ".121", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1218", "TEMPORARY ADDRESS END DATE", "temporaryAddressEndDate", "DATE_FM", ".121", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1219", "TEMPORARY PHONE NUMBER", "temporaryPhoneNumber", "STRING", ".121", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "ADDRESS CHANGE USER", "addressChangeUser", "POINTER", ".11", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1221", "TEMPORARY ADDRESS PROVINCE", "temporaryAddressProvince", "STRING", ".122", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1222", "TEMPORARY ADDRESS POSTAL CODE", "temporaryAddressPostalCode", "STRING", ".122", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1223", "TEMPORARY ADDRESS COUNTRY", "temporaryAddressCountry", "POINTER", ".122", "3", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE NUMBER [RESIDENCE]", "phoneNumberResidence", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1311", "CELLULAR NUMBER CHANGE SOURCE", "cellularNumberChangeSource", "SET_OF_CODES", ".13", "10", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "VOA:VOA", "VET360:VET360", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".13111", "CELLULAR NUMBER CHANGE SITE", "cellularNumberChangeSite", "POINTER", ".13", "11", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1312", "PAGER NUMBER CHANGE DT/TM", "pagerNumberChangeDtTm", "DATE_FM", ".13", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1313", "PAGER NUMBER CHANGE SOURCE", "pagerNumberChangeSource", "SET_OF_CODES", ".13", "13", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "VOA:VOA"), false));
    list.add(new FileManDD.FieldSpec(".1314", "PAGER NUMBER CHANGE SITE", "pagerNumberChangeSite", "POINTER", ".13", "14", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1315", "CONFIDENTIAL PHONE NUMBER", "confidentialPhoneNumber", "STRING", ".13", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1316", "EMAIL ADDRESS INDICATOR", "emailAddressIndicator", "SET_OF_CODES", ".13", "16", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".1317", "EMAIL ADDRESS INDICATOR DT/TM", "emailAddressIndicatorDtTm", "DATE_FM", ".13", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1318", "EMAIL ADDRESS CHANGE USER", "emailAddressChangeUser", "POINTER", ".13", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1319", "CELLULAR NUMBER CHANGE USER", "cellularNumberChangeUser", "POINTER", ".13", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "PHONE NUMBER [WORK]", "phoneNumberWork", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13201", "CONFIDENTIAL COUNTRY CODE", "confidentialCountryCode", "POINTER", ".132", "10", "12.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1321", "RESIDENCE NUMBER CHANGE DT/TM", "residenceNumberChangeDtTm", "DATE_FM", ".132", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13211", "EXTENSION [RESIDENCE]", "extensionResidence", "STRING", ".132", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13212", "EXTENSION [CELLULAR]", "extensionCellular", "STRING", ".132", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13213", "EXTENSION [WORK]", "extensionWork", "STRING", ".132", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13214", "CONFIDENTIAL EXTENSION", "confidentialExtension", "STRING", ".132", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1322", "RESIDENCE NUMBER CHANGE SOURCE", "residenceNumberChangeSource", "SET_OF_CODES", ".132", "2", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "VOA:VOA", "VET360:VET360", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".1323", "RESIDENCE NUMBER CHANGE SITE", "residenceNumberChangeSite", "POINTER", ".132", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1324", "RESIDENCE NUMBER CHANGE USER", "residenceNumberChangeUser", "POINTER", ".132", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1325", "PHONE [WORK] CHANGE USER", "phoneWorkChangeUser", "POINTER", ".132", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1326", "PHONE [WORK] CHANGE DT/TM", "phoneWorkChangeDtTm", "DATE_FM", ".132", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1327", "COUNTRY CODE [RESIDENCE]", "countryCodeResidence", "POINTER", ".132", "7", "12.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1328", "COUNTRY CODE [CELLULAR]", "countryCodeCellular", "POINTER", ".132", "8", "12.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1329", "COUNTRY CODE [WORK]", "countryCodeWork", "POINTER", ".132", "9", "12.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "EMAIL ADDRESS", "emailAddress", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "PHONE NUMBER [CELLULAR]", "phoneNumberCellular", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "PAGER NUMBER", "pagerNumber", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "EMAIL ADDRESS CHANGE DT/TM", "emailAddressChangeDtTm", "DATE_FM", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "EMAIL ADDRESS CHANGE SOURCE", "emailAddressChangeSource", "SET_OF_CODES", ".13", "7", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "VOA:VOA", "VET360:VET360", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".138", "EMAIL ADDRESS CHANGE SITE", "emailAddressChangeSite", "POINTER", ".13", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".139", "CELLULAR NUMBER CHANGE DT/TM", "cellularNumberChangeDtTm", "DATE_FM", ".13", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CURRENT MEANS TEST STATUS", "currentMeansTestStatus", "POINTER", "0", "14", "408.32", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "CONFIDENTIAL ADDRESS CATEGORY", "confidentialAddressCategory", "MULTIPLE", ".14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14105", "CONFIDENTIAL ADDRESS ACTIVE?", "confidentialAddressActive", "SET_OF_CODES", ".141", "9", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".1411", "CONFIDENTIAL STREET [LINE 1]", "confidentialStreetLine1", "STRING", ".141", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14111", "CONFIDENTIAL ADDRESS COUNTY", "confidentialAddressCounty", "NUMBER", ".141", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14112", "CONFIDENTIAL ADDR CHANGE DT/TM", "confidentialAddrChangeDtTm", "DATE_FM", ".141", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14113", "CONFIDENTIAL ADDR CHANGE SITE", "confidentialAddrChangeSite", "POINTER", ".141", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14114", "CONFIDENTIAL ADDR PROVINCE", "confidentialAddrProvince", "STRING", ".141", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14115", "CONFIDENTIAL ADDR POSTAL CODE", "confidentialAddrPostalCode", "STRING", ".141", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14116", "CONFIDENTIAL ADDR COUNTRY", "confidentialAddrCountry", "POINTER", ".141", "16", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14117", "CONFIDENTIAL ADDR CASS IND", "confidentialAddrCassInd", "SET_OF_CODES", ".141", "17", "", List.of("Y:CERTIFIED BY CASS", "F:FAILED CASS CERTIFICATION", "NC:NOT CHECKED AGAINST CASS", "PV:PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".14118", "CONFIDENTIAL ADDR CHANGE USER", "confidentialAddrChangeUser", "POINTER", ".141", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14119", "CONFIDENTIAL PHONE CHANGE USER", "confidentialPhoneChangeUser", "POINTER", ".141", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1412", "CONFIDENTIAL STREET [LINE 2]", "confidentialStreetLine2", "STRING", ".141", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141201", "CONFIDENTIAL ADDR OVERRIDE IND", "confidentialAddrOverrideInd", "STRING", ".141", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14121", "CONFIDENTIAL PHONE CHG DT/TM", "confidentialPhoneChgDtTm", "DATE_FM", ".141", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14122", "CONFIDENTIAL PHONE CHG SOURCE", "confidentialPhoneChgSource", "SET_OF_CODES", ".141", "22", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "VOA:VOA", "VET360:VET360", "VAPROF:VAPROF"), false));
    list.add(new FileManDD.FieldSpec(".14123", "CONFIDENTIAL PHONE CHG SITE", "confidentialPhoneChgSite", "POINTER", ".141", "23", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1413", "CONFIDENTIAL STREET [LINE 3]", "confidentialStreetLine3", "STRING", ".141", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1414", "CONFIDENTIAL ADDRESS CITY", "confidentialAddressCity", "STRING", ".141", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1415", "CONFIDENTIAL ADDRESS STATE", "confidentialAddressState", "POINTER", ".141", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1416", "CONFIDENTIAL ADDRESS ZIP CODE", "confidentialAddressZipCode", "STRING", ".141", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1417", "CONFIDENTIAL START DATE", "confidentialStartDate", "DATE_FM", ".141", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1418", "CONFIDENTIAL END DATE", "confidentialEndDate", "DATE_FM", ".141", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".152", "INELIGIBLE DATE", "ineligibleDate", "DATE_FM", ".15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".153", "MISSING PERSON DATE", "missingPersonDate", "DATE_FM", ".15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "MISSING OR INELIGIBLE", "missingOrIneligible", "WORD_PROCESSING", ".16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1651", "INELIGIBLE TWX SOURCE", "ineligibleTwxSource", "SET_OF_CODES", "INE", "1", "", List.of("1:VAMC", "2:REGIONAL OFFICE", "3:RPC"), true));
    list.add(new FileManDD.FieldSpec(".1653", "INELIGIBLE TWX CITY", "ineligibleTwxCity", "STRING", "INE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1654", "INELIGIBLE TWX STATE", "ineligibleTwxState", "POINTER", "INE", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1656", "INELIGIBLE VARO DECISION", "ineligibleVaroDecision", "STRING", "INE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1657", "MISSING PERSON TWX SOURCE", "missingPersonTwxSource", "SET_OF_CODES", "INE", "7", "", List.of("1:VAMC", "2:REGIONAL OFFICE", "3:RPC"), false));
    list.add(new FileManDD.FieldSpec(".1658", "MISSING PERSON TWX CITY", "missingPersonTwxCity", "STRING", "INE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1659", "MISSING PERSON TWX STATE", "missingPersonTwxState", "POINTER", "INE", "9", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".172", "FEE HOSPITAL I.D.", "feeHospitalID", "SET_OF_CODES", ".17", "2", "", List.of("I:ISSUED", "C:CANCELLED"), false));
  }

  private static void addFields_2_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".181", "EMERGENCY RESPONSE INDICATOR", "emergencyResponseIndicator", "SET_OF_CODES", ".18", "1", "", List.of("P:PANDEMIC"), false));
    list.add(new FileManDD.FieldSpec(".182", "HISTORIC KATRINA ERI", "historicKatrinaEri", "SET_OF_CODES", "KATR", "1", "", List.of("K:HURRICANE KATRINA"), false));
    list.add(new FileManDD.FieldSpec(".19", "DIVISION", "division", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2101", "K2-COUNTRY", "k2Country", "POINTER", ".211", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21011", "K-WORK PHONE NUMBER", "kWorkPhoneNumber", "STRING", ".21", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21012", "PRIMARY NOK CHANGE DATE/TIME", "primaryNokChangeDateTime", "DATE_FM", ".212", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2102", "K2-PROVINCE", "k2Province", "STRING", ".211", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2103", "K2-POSTAL CODE", "k2PostalCode", "STRING", ".211", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2104", "K2-RELATIONSHIP TYPE", "k2RelationshipType", "POINTER", ".211", "15", "12.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".211", "K-NAME OF PRIMARY NOK", "kNameOfPrimaryNok", "STRING", ".21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".211011", "K2-WORK PHONE NUMBER", "k2WorkPhoneNumber", "STRING", ".211", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".211012", "SECONDARY NOK CHANGE DATE/TIME", "secondaryNokChangeDateTime", "DATE_FM", ".212", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".212", "K-RELATIONSHIP TO PATIENT", "kRelationshipToPatient", "STRING", ".21", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2125", "K-ADDRESS SAME AS PATIENT'S?", "kAddressSameAsPatientS", "SET_OF_CODES", ".21", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".213", "K-STREET ADDRESS [LINE 1]", "kStreetAddressLine1", "STRING", ".21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".214", "K-STREET ADDRESS [LINE 2]", "kStreetAddressLine2", "STRING", ".21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".215", "K-STREET ADDRESS [LINE 3]", "kStreetAddressLine3", "STRING", ".21", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".216", "K-CITY", "kCity", "STRING", ".21", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".217", "K-STATE", "kState", "POINTER", ".21", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".218", "K-ZIP CODE", "kZipCode", "STRING", ".21", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".219", "K-PHONE NUMBER", "kPhoneNumber", "STRING", ".21", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2191", "K2-NAME OF SECONDARY NOK", "k2NameOfSecondaryNok", "STRING", ".211", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2192", "K2-RELATIONSHIP TO PATIENT", "k2RelationshipToPatient", "STRING", ".211", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21925", "K2-ADDRESS SAME AS PATIENT'S?", "k2AddressSameAsPatientS", "SET_OF_CODES", ".211", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".2193", "K2-STREET ADDRESS [LINE 1]", "k2StreetAddressLine1", "STRING", ".211", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2194", "K2-STREET ADDRESS [LINE 2]", "k2StreetAddressLine2", "STRING", ".211", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2195", "K2-STREET ADDRESS [LINE 3]", "k2StreetAddressLine3", "STRING", ".211", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2196", "K2-CITY", "k2City", "STRING", ".211", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2197", "K2-STATE", "k2State", "POINTER", ".211", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2198", "K2-ZIP CODE", "k2ZipCode", "STRING", ".211", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2199", "K2-PHONE NUMBER", "k2PhoneNumber", "STRING", ".211", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2201", "E-ZIP+4", "eZip4", "STRING", ".22", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2202", "D-ZIP+4", "dZip4", "STRING", ".22", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2203", "K2-ZIP+4", "k2Zip4", "STRING", ".22", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2204", "E2-ZIP+4", "e2Zip4", "STRING", ".22", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2205", "EMPLOYER ZIP+4", "employerZip4", "STRING", ".22", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2206", "SPOUSE'S EMP ZIP+4", "spouseSEmpZip4", "STRING", ".22", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2207", "K-ZIP+4", "kZip4", "STRING", ".22", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".221", "K-COUNTRY", "kCountry", "POINTER", ".21", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".222", "K-PROVINCE", "kProvince", "STRING", ".21", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".223", "K-POSTAL CODE", "kPostalCode", "STRING", ".21", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".224", "K-RELATIONSHIP TYPE", "kRelationshipType", "POINTER", ".21", "15", "12.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2401", "FATHER'S NAME", "fatherSName", "STRING", ".24", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2402", "MOTHER'S NAME", "motherSName", "STRING", ".24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2403", "MOTHER'S MAIDEN NAME", "motherSMaidenName", "STRING", ".24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2405", "PREFERRED NAME", "preferredName", "STRING", ".24", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2406", "PRONOUN", "pronoun", "MULTIPLE", ".2406", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24061", "PRONOUN DESCRIPTION", "pronounDescription", "STRING", ".241", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".251", "SPOUSE'S EMPLOYER NAME", "spouseSEmployerName", "STRING", ".25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2514", "SPOUSE'S OCCUPATION", "spouseSOccupation", "STRING", ".25", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2515", "SPOUSE'S EMPLOYMENT STATUS", "spouseSEmploymentStatus", "SET_OF_CODES", ".25", "15", "", List.of("1:EMPLOYED FULL TIME", "2:EMPLOYED PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLYED", "5:RETIRED", "6:ACTIVE MILITARY DUTY", "9:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".2516", "SPOUSE'S RETIREMENT DATE", "spouseSRetirementDate", "DATE_FM", ".25", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".252", "SPOUSE'S EMP STREET [LINE 1]", "spouseSEmpStreetLine1", "STRING", ".25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".253", "SPOUSE'S EMP STREET [LINE 2]", "spouseSEmpStreetLine2", "STRING", ".25", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".254", "SPOUSE'S EMP STREET [LINE 3]", "spouseSEmpStreetLine3", "STRING", ".25", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".255", "SPOUSE'S EMPLOYER'S CITY", "spouseSEmployerSCity", "STRING", ".25", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".256", "SPOUSE'S EMPLOYER'S STATE", "spouseSEmployerSState", "POINTER", ".25", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".257", "SPOUSE'S EMP ZIP CODE", "spouseSEmpZipCode", "STRING", ".25", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".258", "SPOUSE'S EMP PHONE NUMBER", "spouseSEmpPhoneNumber", "STRING", ".25", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".290012", "ZIP+4 (CIVIL)", "zip4Civil", "STRING", ".291", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29013", "ZIP+4 (VA)", "zip4Va", "STRING", ".29", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".291", "DATE RULED INCOMPETENT (VA)", "dateRuledIncompetentVa", "DATE_FM", ".29", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2911", "INSTITUTION (VA)", "institutionVa", "POINTER", ".29", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2912", "GUARDIAN (VA)", "guardianVa", "STRING", ".29", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2913", "RELATIONSHIP (VA)", "relationshipVa", "STRING", ".29", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2914", "STREET ADDRESS 1 (VA)", "streetAddress1Va", "STRING", ".29", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2915", "STREET ADDRESS 2 (VA)", "streetAddress2Va", "STRING", ".29", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2916", "CITY (VA)", "cityVa", "STRING", ".29", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2917", "STATE (VA)", "stateVa", "POINTER", ".29", "9", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2918", "ZIP (VA)", "zipVa", "STRING", ".29", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2919", "PHONE (VA)", "phoneVa", "STRING", ".29", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".292", "DATE RULED INCOMPETENT (CIVIL)", "dateRuledIncompetentCivil", "DATE_FM", ".29", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2921", "INSTITUTION (CIVIL)", "institutionCivil", "STRING", ".291", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2922", "GUARDIAN (CIVIL)", "guardianCivil", "STRING", ".291", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2923", "RELATIONSHIP (CIVIL)", "relationshipCivil", "STRING", ".291", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2924", "STREET ADDRESS 1 (CIVIL)", "streetAddress1Civil", "STRING", ".291", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2925", "STREET ADDRESS 2 (CIVIL)", "streetAddress2Civil", "STRING", ".291", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2926", "CITY (CIVIL)", "cityCivil", "STRING", ".291", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2927", "STATE (CIVIL)", "stateCivil", "POINTER", ".291", "9", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2928", "ZIP (CIVIL)", "zipCivil", "STRING", ".291", "10", "", List.of(), false));
  }

  private static void addFields_2_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".2929", "PHONE (CIVIL)", "phoneCivil", "STRING", ".291", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".293", "RATED INCOMPETENT?", "ratedIncompetent", "SET_OF_CODES", ".29", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".301", "SERVICE CONNECTED?", "serviceConnected", "SET_OF_CODES", ".3", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".3012", "SC AWARD DATE", "scAwardDate", "DATE_FM", ".3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3013", "P&T EFFECTIVE DATE", "pTEffectiveDate", "DATE_FM", ".3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3014", "EFF. DATE COMBINED SC% EVAL.", "effDateCombinedScEval", "DATE_FM", ".3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".302", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", ".3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3025", "RECEIVING VA DISABILITY?", "receivingVaDisability", "SET_OF_CODES", ".3", "11", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".303", "AMOUNT OF VA DISABILITY", "amountOfVaDisability", "NUMBER", ".3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".304", "P&T", "pT", "SET_OF_CODES", ".3", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".305", "UNEMPLOYABLE", "unemployable", "SET_OF_CODES", ".3", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".306", "MONETARY BEN. VERIFY DATE", "monetaryBenVerifyDate", "DATE_FM", ".3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".307", "INELIGIBLE REASON", "ineligibleReason", "STRING", ".3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".308", "*NON-VET CLASSIFICATION", "nonVetClassification", "POINTER", ".3", "8", "24", List.of(), false));
    list.add(new FileManDD.FieldSpec(".309", "AGENCY/ALLIED COUNTRY", "agencyAlliedCountry", "POINTER", ".3", "9", "35", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "*CATEGORY OF BENEFICIARY", "categoryOfBeneficiary", "POINTER", ".3", "10", "45.82", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3111", "EMPLOYER NAME", "employerName", "STRING", ".311", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31115", "EMPLOYMENT STATUS", "employmentStatus", "SET_OF_CODES", ".311", "15", "", List.of("1:EMPLOYED FULL TIME", "2:EMPLOYED PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLOYED", "5:RETIRED", "6:ACTIVE MILITARY DUTY", "9:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".31116", "DATE OF RETIREMENT", "dateOfRetirement", "DATE_FM", ".311", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3112", "GOVERNMENT AGENCY", "governmentAgency", "SET_OF_CODES", ".311", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".3113", "EMPLOYER STREET [LINE 1]", "employerStreetLine1", "STRING", ".311", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3114", "EMPLOYER STREET [LINE 2]", "employerStreetLine2", "STRING", ".311", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3115", "EMPLOYER STREET [LINE 3]", "employerStreetLine3", "STRING", ".311", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3116", "EMPLOYER CITY", "employerCity", "STRING", ".311", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3117", "EMPLOYER STATE", "employerState", "POINTER", ".311", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3118", "EMPLOYER ZIP CODE", "employerZipCode", "STRING", ".311", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3119", "EMPLOYER PHONE NUMBER", "employerPhoneNumber", "STRING", ".311", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".312", "*CLAIM FOLDER LOCATION", "claimFolderLocation", "STRING", ".31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3121", "INSURANCE TYPE", "insuranceType", "MULTIPLE", ".312", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".313", "CLAIM NUMBER", "claimNumber", "STRING", ".31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".314", "CLAIM FOLDER LOCATION", "claimFolderLocation2", "POINTER", ".31", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3192", "COVERED BY HEALTH INSURANCE?", "coveredByHealthInsurance", "SET_OF_CODES", ".31", "11", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".32101", "VIETNAM SERVICE INDICATED?", "vietnamServiceIndicated", "SET_OF_CODES", ".321", "1", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".32102", "AGENT ORANGE EXPOS. INDICATED?", "agentOrangeExposIndicated", "SET_OF_CODES", ".321", "2", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".32103", "RADIATION EXPOSURE INDICATED?", "radiationExposureIndicated", "SET_OF_CODES", ".321", "3", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".32104", "VIETNAM FROM DATE", "vietnamFromDate", "DATE_FM", ".321", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".32105", "VIETNAM TO DATE", "vietnamToDate", "DATE_FM", ".321", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".32107", "AGENT ORANGE REGISTRATION DATE", "agentOrangeRegistrationDate", "DATE_FM", ".321", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32108", "AGENT ORANGE REPORTED TO C.O.", "agentOrangeReportedToCO", "DATE_FM", ".321", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32109", "AGENT ORANGE EXAM DATE", "agentOrangeExamDate", "DATE_FM", ".321", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3211", "AGENT ORANGE REGISTRATION #", "agentOrangeRegistration", "NUMBER", ".321", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32111", "RADIATION REGISTRATION DATE", "radiationRegistrationDate", "DATE_FM", ".321", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32115", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", ".321", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".32116", "TOXIC EXPOSURE RISK ACTIVITY", "toxicExposureRiskActivity", "SET_OF_CODES", ".321", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32117", "PERSIAN GULF INDICATOR", "persianGulfIndicator", "SET_OF_CODES", ".321", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32118", "PERSIAN GULF LAST CHANGE DATE", "persianGulfLastChangeDate", "DATE_FM", ".321", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3212", "RADIATION EXPOSURE METHOD", "radiationExposureMethod", "SET_OF_CODES", ".321", "12", "", List.of("2:HIROSHIMA/NAGASAKI", "3:ATMOS NUCLR TESTING", "4:H/N AND ATMOS TESTING", "5:UNDERGRD NUCLR TESTING", "6:EXPOS AT NUCLR FACILITY", "7:OTHER", "8:ENEWETAK", "9:EXPOS IN PALOMARES B52", "10:THULE AFB B52"), false));
    list.add(new FileManDD.FieldSpec(".3213", "AGENT ORANGE EXPOSURE LOCATION", "agentOrangeExposureLocation", "SET_OF_CODES", ".321", "13", "", List.of("B:BLUE WATER NAVY", "K:KOREAN DMZ", "V:VIETNAM", "T:THAILAND(U.S. OR ROYAL THAI MIL BASE)", "L:LAOS", "C:CAMBODIA(MIMOT OR KREK,KAMPONG CHAM)", "G:GUAM, AMERICAN SAMOA, OR TERRITORIAL WATERS", "J:JOHNSTON ATOLL", "O:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".3214", "FILIPINO VETERAN PROOF", "filipinoVeteranProof", "SET_OF_CODES", ".321", "14", "", List.of("PP:US PASSPORT", "BC:US BIRTH CERTIFICATE", "BA:REPORT OF BIRTH ABROAD OF US CITIZEN", "NA:VERIFICATION OF NATURALIZATION", "PR:VERIFICATION OF PERMANENT RESIDENCY", "VA:VA COMPENSATION AT FULL DOLLAR RATE", "NO:NO PROOF"), false));
    list.add(new FileManDD.FieldSpec(".3215", "SERVICE [OEF OR OIF]", "serviceOefOrOif", "MULTIPLE", ".3215", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3216", "MILITARY SERVICE EPISODE", "militaryServiceEpisode", "MULTIPLE", ".3216", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".321701", "CAMP LEJEUNE", "campLejeune", "SET_OF_CODES", ".3217", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".321702", "CAMP LEJEUNE DATE", "campLejeuneDate", "DATE_FM", ".3217", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".321703", "CAMP LEJEUNE CHANGE SITE", "campLejeuneChangeSite", "STRING", ".3217", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".321704", "CAMP LEJEUNE SOURCE", "campLejeuneSource", "STRING", ".3217", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32171", "CAMP LEJEUNE DATA ENTRY LOCKED", "campLejeuneDataEntryLocked", "SET_OF_CODES", ".32171", "1", "", List.of("1:LOCKED", "0:NOT LOCKED"), false));
    list.add(new FileManDD.FieldSpec(".322", "SERVICE VERIFICATION DATE", "serviceVerificationDate", "DATE_FM", ".32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32201", "PERSIAN GULF SERVICE?", "persianGulfService", "SET_OF_CODES", ".322", "10", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".322011", "PERSIAN GULF FROM DATE", "persianGulfFromDate", "DATE_FM", ".322", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".322012", "PERSIAN GULF TO DATE", "persianGulfToDate", "DATE_FM", ".322", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".322013", "SOUTHWEST ASIA CONDITIONS?", "southwestAsiaConditions", "SET_OF_CODES", ".322", "13", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".322014", "SW ASIA COND REGISTRATION DATE", "swAsiaCondRegistrationDate", "DATE_FM", ".322", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".322015", "SW ASIA COND EXAM DATE", "swAsiaCondExamDate", "DATE_FM", ".322", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".322016", "SOMALIA SERVICE INDICATED?", "somaliaServiceIndicated", "SET_OF_CODES", ".322", "16", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".322017", "SOMALIA FROM DATE", "somaliaFromDate", "DATE_FM", ".322", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".322018", "SOMALIA TO DATE", "somaliaToDate", "DATE_FM", ".322", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".322019", "YUGOSLAVIA SERVICE INDICATED?", "yugoslaviaServiceIndicated", "SET_OF_CODES", ".322", "19", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".32202", "YUGOSLAVIA FROM DATE", "yugoslaviaFromDate", "DATE_FM", ".322", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".322021", "YUGOSLAVIA TO DATE", "yugoslaviaToDate", "DATE_FM", ".322", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3221", "LEBANON SERVICE INDICATED?", "lebanonServiceIndicated", "SET_OF_CODES", ".322", "1", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".3222", "LEBANON FROM DATE", "lebanonFromDate", "DATE_FM", ".322", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3223", "LEBANON TO DATE", "lebanonToDate", "DATE_FM", ".322", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3224", "GRENADA SERVICE INDICATED?", "grenadaServiceIndicated", "SET_OF_CODES", ".322", "4", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".3225", "GRENADA FROM DATE", "grenadaFromDate", "DATE_FM", ".322", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3226", "GRENADA TO DATE", "grenadaToDate", "DATE_FM", ".322", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3227", "PANAMA SERVICE INDICATED?", "panamaServiceIndicated", "SET_OF_CODES", ".322", "7", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".3228", "PANAMA FROM DATE", "panamaFromDate", "DATE_FM", ".322", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3229", "PANAMA TO DATE", "panamaToDate", "DATE_FM", ".322", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".323", "PERIOD OF SERVICE", "periodOfService", "POINTER", ".32", "3", "21", List.of(), false));
    list.add(new FileManDD.FieldSpec(".324", "SERVICE DISCHARGE TYPE [LAST]", "serviceDischargeTypeLast", "POINTER", ".32", "4", "25", List.of(), true));
  }

  private static void addFields_2_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".325", "SERVICE BRANCH [LAST]", "serviceBranchLast", "POINTER", ".32", "5", "23", List.of(), false));
    list.add(new FileManDD.FieldSpec(".326", "SERVICE ENTRY DATE [LAST]", "serviceEntryDateLast", "DATE_FM", ".32", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".327", "SERVICE SEPARATION DATE [LAST]", "serviceSeparationDateLast", "DATE_FM", ".32", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".328", "SERVICE NUMBER [LAST]", "serviceNumberLast", "STRING", ".32", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3285", "SERVICE SECOND EPISODE?", "serviceSecondEpisode", "SET_OF_CODES", ".32", "19", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".329", "SERVICE DISCHARGE TYPE [NTL]", "serviceDischargeTypeNtl", "POINTER", ".32", "9", "25", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3291", "SERVICE BRANCH [NTL]", "serviceBranchNtl", "POINTER", ".32", "10", "23", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32911", "SERVICE COMPONENT [LAST]", "serviceComponentLast", "SET_OF_CODES", ".3291", "1", "", List.of("R:REGULAR", "V:ACTIVATED RESERVE", "G:ACTIVATED NG"), false));
    list.add(new FileManDD.FieldSpec(".32912", "SERVICE COMPONENT [NTL]", "serviceComponentNtl", "SET_OF_CODES", ".3291", "2", "", List.of("R:REGULAR", "V:ACTIVATED RESERVE", "G:ACTIVATED NG"), false));
    list.add(new FileManDD.FieldSpec(".32913", "SERVICE COMPONENT [NNTL]", "serviceComponentNntl", "SET_OF_CODES", ".3291", "3", "", List.of("R:REGULAR", "V:ACTIVATED RESERVE", "G:ACTIVATED NG"), false));
    list.add(new FileManDD.FieldSpec(".3292", "SERVICE ENTRY DATE [NTL]", "serviceEntryDateNtl", "DATE_FM", ".32", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3293", "SERVICE SEPARATION DATE [NTL]", "serviceSeparationDateNtl", "DATE_FM", ".32", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3294", "SERVICE NUMBER [NTL]", "serviceNumberNtl", "STRING", ".32", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32945", "SERVICE THIRD EPISODE?", "serviceThirdEpisode", "SET_OF_CODES", ".32", "20", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".3295", "SERVICE DISCHARGE TYPE [NNTL]", "serviceDischargeTypeNntl", "POINTER", ".32", "14", "25", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3296", "SERVICE BRANCH [NNTL]", "serviceBranchNntl", "POINTER", ".32", "15", "23", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3297", "SERVICE ENTRY DATE [NNTL]", "serviceEntryDateNntl", "DATE_FM", ".32", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3298", "SERVICE SEPARATION DATE [NNTL]", "serviceSeparationDateNntl", "DATE_FM", ".32", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3299", "SERVICE NUMBER [NNTL]", "serviceNumberNntl", "STRING", ".32", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33011", "E-WORK PHONE NUMBER", "eWorkPhoneNumber", "STRING", ".33", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33012", "E-CONTACT CHANGE DATE/TIME", "eContactChangeDateTime", "DATE_FM", ".332", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3305", "E-EMER. CONTACT SAME AS NOK?", "eEmerContactSameAsNok", "SET_OF_CODES", ".33", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".3306", "E-COUNTRY", "eCountry", "POINTER", ".33", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3307", "E-PROVINCE", "eProvince", "STRING", ".33", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3308", "E-POSTAL CODE", "ePostalCode", "STRING", ".33", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3309", "E-RELATIONSHIP TYPE", "eRelationshipType", "POINTER", ".33", "15", "12.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331", "E-NAME", "eName", "STRING", ".33", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331011", "E2-WORK PHONE NUMBER", "e2WorkPhoneNumber", "STRING", ".331", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331012", "E2-COUNTRY", "e2Country", "POINTER", ".331", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331013", "E2-PROVINCE", "e2Province", "STRING", ".331", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331014", "E2-POSTAL CODE", "e2PostalCode", "STRING", ".331", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".331015", "E2-RELATIONSHIP TYPE", "e2RelationshipType", "POINTER", ".331", "15", "12.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3311", "E2-NAME OF SECONDARY CONTACT", "e2NameOfSecondaryContact", "STRING", ".331", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33112", "E2-CONTACT CHANGE DATE/TIME", "e2ContactChangeDateTime", "DATE_FM", ".332", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3312", "E2-RELATIONSHIP TO PATIENT", "e2RelationshipToPatient", "STRING", ".331", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3313", "E2-STREET ADDRESS [LINE 1]", "e2StreetAddressLine1", "STRING", ".331", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3314", "E2-STREET ADDRESS [LINE 2]", "e2StreetAddressLine2", "STRING", ".331", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3315", "E2-STREET ADDRESS [LINE 3]", "e2StreetAddressLine3", "STRING", ".331", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3316", "E2-CITY", "e2City", "STRING", ".331", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3317", "E2-STATE", "e2State", "POINTER", ".331", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3318", "E2-ZIP CODE", "e2ZipCode", "STRING", ".331", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3319", "E2-PHONE NUMBER", "e2PhoneNumber", "STRING", ".331", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".332", "E-RELATIONSHIP TO PATIENT", "eRelationshipToPatient", "STRING", ".33", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".333", "E-STREET ADDRESS [LINE 1]", "eStreetAddressLine1", "STRING", ".33", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".334", "E-STREET ADDRESS [LINE 2]", "eStreetAddressLine2", "STRING", ".33", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".335", "E-STREET ADDRESS [LINE 3]", "eStreetAddressLine3", "STRING", ".33", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".336", "E-CITY", "eCity", "STRING", ".33", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".337", "E-STATE", "eState", "POINTER", ".33", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".338", "E-ZIP CODE", "eZipCode", "STRING", ".33", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".339", "E-PHONE NUMBER", "ePhoneNumber", "STRING", ".33", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34011", "D-WORK PHONE NUMBER", "dWorkPhoneNumber", "STRING", ".34", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34012", "D-COUNTRY", "dCountry", "POINTER", ".34", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34013", "D-PROVINCE", "dProvince", "STRING", ".34", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34014", "D-POSTAL CODE", "dPostalCode", "STRING", ".34", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34015", "D-RELATIONSHIP TYPE", "dRelationshipType", "POINTER", ".34", "15", "12.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3405", "D-DESIGNEE SAME AS NOK?", "dDesigneeSameAsNok", "SET_OF_CODES", ".34", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".341", "D-NAME OF DESIGNEE", "dNameOfDesignee", "STRING", ".34", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3412", "DESIGNEE CHANGE DATE/TIME", "designeeChangeDateTime", "DATE_FM", ".332", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".342", "D-RELATIONSHIP TO PATIENT", "dRelationshipToPatient", "STRING", ".34", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".343", "D-STREET ADDRESS [LINE 1]", "dStreetAddressLine1", "STRING", ".34", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".344", "D-STREET ADDRESS [LINE 2]", "dStreetAddressLine2", "STRING", ".34", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".345", "D-STREET ADDRESS [LINE 3]", "dStreetAddressLine3", "STRING", ".34", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".346", "D-CITY", "dCity", "STRING", ".34", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".347", "D-STATE", "dState", "POINTER", ".34", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".348", "D-ZIP CODE", "dZipCode", "STRING", ".34", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".349", "D-PHONE NUMBER", "dPhoneNumber", "STRING", ".34", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".351", "DATE OF DEATH", "dateOfDeath", "DATE_FM", ".35", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".352", "DEATH ENTERED BY", "deathEnteredBy", "POINTER", ".35", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".353", "SOURCE OF NOTIFICATION", "sourceOfNotification", "POINTER", ".35", "3", "47.76", List.of(), false));
    list.add(new FileManDD.FieldSpec(".354", "DATE OF DEATH LAST UPDATED", "dateOfDeathLastUpdated", "DATE_FM", ".35", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".355", "LAST EDITED BY", "lastEditedBy", "POINTER", ".35", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".357", "SUPPORTING DOCUMENT TYPE", "supportingDocumentType", "POINTER", ".35", "7", "47.75", List.of(), false));
    list.add(new FileManDD.FieldSpec(".358", "DATE OF DEATH OPTION USED", "dateOfDeathOptionUsed", "SET_OF_CODES", ".35", "8", "", List.of("JOBJ:JRN_OBJ", "JAPP:JRN_APP", "JSTN:JRN_STN", "VDE:DEATH ENTRY", "VDP:DISCHARGE A PATIENT"), false));
    list.add(new FileManDD.FieldSpec(".3601", "COLLATERAL SPONSOR'S NAME", "collateralSponsorSName", "POINTER", ".36", "11", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3602", "MILITARY DISABILITY RETIREMENT", "militaryDisabilityRetirement", "SET_OF_CODES", ".36", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".3603", "DISCHARGE DUE TO DISABILITY", "dischargeDueToDisability", "SET_OF_CODES", ".36", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".361", "PRIMARY ELIGIBILITY CODE", "primaryEligibilityCode", "POINTER", ".36", "1", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3611", "ELIGIBILITY STATUS", "eligibilityStatus", "SET_OF_CODES", ".361", "1", "", List.of("P:PENDING VERIFICATION", "R:PENDING RE-VERIFICATION", "V:VERIFIED"), false));
    list.add(new FileManDD.FieldSpec(".3612", "ELIGIBILITY STATUS DATE", "eligibilityStatusDate", "DATE_FM", ".361", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3613", "ELIGIBILITY VERIF. SOURCE", "eligibilityVerifSource", "SET_OF_CODES", ".361", "3", "", List.of("H:HEC", "V:VISTA"), false));
  }

  private static void addFields_2_5(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".3614", "ELIGIBILITY INTERIM RESPONSE", "eligibilityInterimResponse", "DATE_FM", ".361", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3615", "ELIGIBILITY VERIF. METHOD", "eligibilityVerifMethod", "STRING", ".361", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3616", "ELIGIBILITY STATUS ENTERED BY", "eligibilityStatusEnteredBy", "POINTER", ".361", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3617", "USER ENROLLEE VALID THROUGH", "userEnrolleeValidThrough", "DATE_FM", ".361", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3618", "USER ENROLLEE SITE", "userEnrolleeSite", "POINTER", ".361", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".362", "DISABILITY RET. FROM MILITARY?", "disabilityRetFromMilitary", "SET_OF_CODES", ".36", "2", "", List.of("0:NO", "1:YES, RECEIVING MILITARY RETIREMENT", "2:YES, RECEIVING MILITARY RETIREMENT IN LIEU OF VA COMPENSATION", "3:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".36205", "RECEIVING A&A BENEFITS?", "receivingAABenefits", "SET_OF_CODES", ".362", "12", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3621", "AMOUNT OF AID & ATTENDANCE", "amountOfAidAttendance", "NUMBER", ".362", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36215", "RECEIVING HOUSEBOUND BENEFITS?", "receivingHouseboundBenefits", "SET_OF_CODES", ".362", "13", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3622", "AMOUNT OF HOUSEBOUND", "amountOfHousebound", "NUMBER", ".362", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36225", "RECEIVING SOCIAL SECURITY?", "receivingSocialSecurity", "SET_OF_CODES", ".362", "15", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3623", "*AMOUNT OF SOCIAL SECURITY", "amountOfSocialSecurity", "NUMBER", ".362", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36235", "RECEIVING A VA PENSION?", "receivingAVaPension", "SET_OF_CODES", ".362", "14", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3624", "AMOUNT OF VA PENSION", "amountOfVaPension", "NUMBER", ".362", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3625", "*AMOUNT OF MILITARY RETIREMENT", "amountOfMilitaryRetirement", "NUMBER", ".362", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36255", "RECEIVING MILITARY RETIREMENT?", "receivingMilitaryRetirement", "SET_OF_CODES", ".362", "16", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3626", "AMOUNT OF GI INSURANCE", "amountOfGiInsurance", "NUMBER", ".362", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36265", "GI INSURANCE POLICY?", "giInsurancePolicy", "SET_OF_CODES", ".362", "17", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3627", "AMOUNT OF SSI", "amountOfSsi", "NUMBER", ".362", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36275", "RECEIVING SUP. SECURITY (SSI)?", "receivingSupSecuritySsi", "SET_OF_CODES", ".362", "19", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".3628", "AMOUNT OF OTHER RETIREMENT", "amountOfOtherRetirement", "NUMBER", ".362", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36285", "TYPE OF OTHER RETIREMENT", "typeOfOtherRetirement", "SET_OF_CODES", ".362", "18", "", List.of("B:BLACK LUNG", "M:MILITARY", "C:CIVIL", "R:RAILROAD", "O:OTHER", "X:COMBINATIONS OF TYPES"), false));
    list.add(new FileManDD.FieldSpec(".3629", "AMOUNT OF OTHER INCOME", "amountOfOtherIncome", "NUMBER", ".362", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36295", "TOTAL ANNUAL VA CHECK AMOUNT", "totalAnnualVaCheckAmount", "NUMBER", ".362", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".363", "PRIMARY LONG ID", "primaryLongId", "STRING", ".36", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".364", "PRIMARY SHORT ID", "primaryShortId", "STRING", ".36", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".368", "SERVICE DENTAL INJURY?", "serviceDentalInjury", "SET_OF_CODES", ".36", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".369", "SERVICE TEETH EXTRACTED?", "serviceTeethExtracted", "SET_OF_CODES", ".36", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".37", "DATE OF DENTAL TREATMENT", "dateOfDentalTreatment", "MULTIPLE", ".37", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3721", "RATED DISABILITIES (VA)", "ratedDisabilitiesVa", "MULTIPLE", ".372", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3731", "SERVICE CONNECTED CONDITIONS", "serviceConnectedConditions", "MULTIPLE", ".373", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".381", "ELIGIBLE FOR MEDICAID?", "eligibleForMedicaid", "SET_OF_CODES", ".38", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".382", "DATE MEDICAID LAST ASKED", "dateMedicaidLastAsked", "DATE_FM", ".38", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".383", "MEDICAID NUMBER", "medicaidNumber", "STRING", ".38", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3851", "PENSION AWARD EFFECTIVE DATE", "pensionAwardEffectiveDate", "DATE_FM", ".385", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3852", "PENSION AWARD REASON", "pensionAwardReason", "POINTER", ".385", "2", "27.18", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3853", "PENSION TERMINATED DATE", "pensionTerminatedDate", "DATE_FM", ".385", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3854", "PENSION TERMINATED REASON 1", "pensionTerminatedReason1", "POINTER", ".385", "4", "27.18", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3855", "PENSION TERMINATED REASON 2", "pensionTerminatedReason2", "POINTER", ".385", "5", "27.18", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3856", "PENSION TERMINATED REASON 3", "pensionTerminatedReason3", "POINTER", ".385", "6", "27.18", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3857", "PENSION TERMINATED REASON 4", "pensionTerminatedReason4", "POINTER", ".385", "7", "27.18", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3858", "CLASS II DENTAL INDICATOR", "classIiDentalIndicator", "SET_OF_CODES", ".385", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".3859", "DENTAL APPL DUE BEFORE DATE", "dentalApplDueBeforeDate", "DATE_FM", ".385", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".386", "PENSION INDICATOR LOCK", "pensionIndicatorLock", "SET_OF_CODES", ".385", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".3861", "PENSION AWARD LOCK", "pensionAwardLock", "SET_OF_CODES", ".385", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".39", "VETERAN CATASTROPHICALLY DISABLED?", "veteranCatastrophicallyDisabled", "SET_OF_CODES", ".39", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".391", "DECIDED BY", "decidedBy", "STRING", ".39", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".392", "DATE OF DECISION", "dateOfDecision", "DATE_FM", ".39", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".393", "FACILITY MAKING DETERMINATION", "facilityMakingDetermination", "POINTER", ".39", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".394", "REVIEW DATE", "reviewDate", "DATE_FM", ".39", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".395", "METHOD OF DETERMINATION", "methodOfDetermination", "SET_OF_CODES", ".39", "5", "", List.of("2:MEDICAL RECORD REVIEW", "3:PHYSICAL EXAMINATION"), false));
    list.add(new FileManDD.FieldSpec(".3951", "DATE VETERAN REQUESTED CD EVAL", "dateVeteranRequestedCdEval", "DATE_FM", ".39", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3952", "DATE FACILITY INITIATED REVIEW", "dateFacilityInitiatedReview", "DATE_FM", ".39", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3953", "DATE VETERAN WAS NOTIFIED", "dateVeteranWasNotified", "DATE_FM", ".39", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".396", "CD STATUS DIAGNOSES", "cdStatusDiagnoses", "MULTIPLE", ".396", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".397", "CD STATUS PROCEDURES", "cdStatusProcedures", "MULTIPLE", ".397", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".398", "CD STATUS CONDITIONS", "cdStatusConditions", "MULTIPLE", ".398", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".399", "CD HISTORY DATE", "cdHistoryDate", "MULTIPLE", ".399", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".401", "CD DESCRIPTORS", "cdDescriptors", "MULTIPLE", ".401", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".525", "POW STATUS INDICATED?", "powStatusIndicated", "SET_OF_CODES", ".52", "5", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".526", "POW CONFINEMENT LOCATION", "powConfinementLocation", "POINTER", ".52", "6", "22", List.of(), true));
    list.add(new FileManDD.FieldSpec(".527", "POW FROM DATE", "powFromDate", "DATE_FM", ".52", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".528", "POW TO DATE", "powToDate", "DATE_FM", ".52", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".529", "POW STATUS VERIFIED", "powStatusVerified", "DATE_FM", ".52", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5291", "COMBAT SERVICE INDICATED?", "combatServiceIndicated", "SET_OF_CODES", ".52", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".5292", "COMBAT SERVICE LOCATION", "combatServiceLocation", "POINTER", ".52", "12", "22", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5293", "COMBAT FROM DATE", "combatFromDate", "DATE_FM", ".52", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5294", "COMBAT TO DATE", "combatToDate", "DATE_FM", ".52", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5295", "COMBAT VETERAN END DATE", "combatVeteranEndDate", "DATE_FM", ".52", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5296", "CV DATE EDITED", "cvDateEdited", "DATE_FM", ".52", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".531", "CURRENT PH INDICATOR", "currentPhIndicator", "SET_OF_CODES", ".53", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".532", "CURRENT PURPLE HEART STATUS", "currentPurpleHeartStatus", "SET_OF_CODES", ".53", "2", "", List.of("1:PENDING", "2:IN PROCESS", "3:CONFIRMED"), false));
    list.add(new FileManDD.FieldSpec(".533", "CURRENT PURPLE HEART REMARKS", "currentPurpleHeartRemarks", "SET_OF_CODES", ".53", "3", "", List.of("1:UNACCEPTABLE DOCUMENTATION", "2:NO DOCUMENTATION REC'D", "3:ENTERED IN ERROR", "4:UNSUPPORTED PURPLE HEART", "5:VAMC", "6:UNDELIVERABLE MAIL"), false));
    list.add(new FileManDD.FieldSpec(".535", "PH DIVISION", "phDivision", "POINTER", ".53", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".541", "CURRENT MOH INDICATOR", "currentMohIndicator", "SET_OF_CODES", ".54", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".542", "MOH AWARD DATE", "mohAwardDate", "DATE_FM", ".54", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".543", "MOH STATUS DATE", "mohStatusDate", "DATE_FM", ".54", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".544", "MOH COPAYMENT EXEMPTION DATE", "mohCopaymentExemptionDate", "DATE_FM", ".54", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5501", "EXPANDED MH CARE TYPE", "expandedMhCareType", "SET_OF_CODES", ".55", "1", "", List.of("OTH-90:EMERGENT MH OTH", "OTH-EXT:EXTENDED MH OTH"), false));
    list.add(new FileManDD.FieldSpec(".5502", "AUTOMATIC CHANGE DATE", "automaticChangeDate", "DATE_FM", ".55", "2", "", List.of(), false));
  }

  private static void addFields_2_6(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".5601", "PRESUMPTIVE PSYCHOSIS CATEGORY", "presumptivePsychosisCategory", "SET_OF_CODES", ".56", "1", "", List.of("REJ:REJECTED DUE TO INCOME", "LES:LESS THAN 24 MONTHS SERVICE", "OTH:FSM WITH OTH (PP ONLY)", "DEC:VETERAN DECLINES ENROLLMENT", "ACD:ACDUTRA", "DVA:DVA 12D W/CH 17, SEEN FOR SC/MST", "ENR:ENROLLED"), false));
    list.add(new FileManDD.FieldSpec(".571", "INDIAN SELF IDENTIFICATION", "indianSelfIdentification", "SET_OF_CODES", ".57", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".572", "INDIAN START DATE", "indianStartDate", "DATE_FM", ".57", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".573", "INDIAN ATTESTATION DATE", "indianAttestationDate", "DATE_FM", ".57", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".574", "INDIAN END DATE", "indianEndDate", "DATE_FM", ".57", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".575", "INDIAN SELF IDENT CHANGE DT/TM", "indianSelfIdentChangeDtTm", "DATE_FM", ".57", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".576", "INDIAN SELF IDENT CHANGE USER", "indianSelfIdentChangeUser", "POINTER", ".57", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "TEST PATIENT INDICATOR", "testPatientIndicator", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "ALIAS", "alias", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "NAME COMPONENTS", "nameComponents", "POINTER", "NAME", "1", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "K-NAME COMPONENTS", "kNameComponents", "POINTER", "NAME", "2", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "K2-NAME COMPONENTS", "k2NameComponents", "POINTER", "NAME", "3", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "FATHER'S NAME COMPONENTS", "fatherSNameComponents", "POINTER", "NAME", "4", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "MOTHER'S NAME COMPONENTS", "motherSNameComponents", "POINTER", "NAME", "5", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "MOTHERS MAIDEN NAME COMPONENTS", "mothersMaidenNameComponents", "POINTER", "NAME", "6", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "E-NAME COMPONENTS", "eNameComponents", "POINTER", "NAME", "7", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "E2-NAME COMPONENTS", "e2NameComponents", "POINTER", "NAME", "8", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "D-NAME COMPONENTS", "dNameComponents", "POINTER", "NAME", "9", "20", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RACE INFORMATION", "raceInformation", "MULTIPLE", ".02", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENROLLMENT CLINIC", "enrollmentClinic", "MULTIPLE", "DE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ETHNICITY INFORMATION", "ethnicityInformation", "MULTIPLE", ".06", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LANGUAGE DATE/TIME", "languageDateTime", "MULTIPLE", ".207", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.01", "CURRENT HEALTH BENEFIT PLAN", "currentHealthBenefitPlan", "MULTIPLE", "HBP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.02", "HISTORY HEALTH BENEFIT PLAN", "historyHealthBenefitPlan", "MULTIPLE", "HBP1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.01", "CURRENT ENROLLMENT", "currentEnrollment", "POINTER", "ENR", "1", "27.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.02", "PREFERRED FACILITY", "preferredFacility", "POINTER", "ENR", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.03", "SOURCE DESIGNATION", "sourceDesignation", "SET_OF_CODES", "ENR", "3", "", List.of("V:VISTA", "E:ESR", "PA:PCP ACTIVE", "PI:PCP INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("27.04", "PT APPLIED FOR ENROLLMENT?", "ptAppliedForEnrollment", "SET_OF_CODES", "ENR", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("53", "*REACTIONS", "reactions", "SET_OF_CODES", "PI", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("57.1", "*HEIGHT(cm)", "heightCm", "NUMBER", "57", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.2", "*WEIGHT(kg)", "weightKg", "NUMBER", "57", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.4", "SPINAL CORD INJURY", "spinalCordInjury", "SET_OF_CODES", "57", "4", "", List.of("1:PARAPLEGIA-TRAUMATIC", "2:QUADRIPLEGIA-TRAUMATIC", "3:PARAPLEGIA-NONTRAUMATIC", "4:QUADRIPLEGIA-NONTRAUMATIC", "X:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("63", "LABORATORY REFERENCE", "laboratoryReference", "POINTER", "LR", "1", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "LAB REFERRAL REF", "labReferralRef", "POINTER", "LRT", "1", "67", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "CNH CURRENT", "cnhCurrent", "SET_OF_CODES", "NHC", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("220", "DENTAL CLASSIFICATION", "dentalClassification", "POINTER", "DENT", "1", "220.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("220.1", "DENTAL ELIGIBILITY EXPIRATION", "dentalEligibilityExpiration", "DATE_FM", "DENT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("361", "PATIENT ELIGIBILITIES", "patientEligibilities", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391", "TYPE", "type", "POINTER", "TYPE", "1", "391", List.of(), true));
    list.add(new FileManDD.FieldSpec("401.3", "CONDITION", "condition", "SET_OF_CODES", "DAC", "1", "", List.of("S:SERIOUSLY ILL"), false));
    list.add(new FileManDD.FieldSpec("401.4", "DATE ENTERED ON SI LIST", "dateEnteredOnSiList", "DATE_FM", "DAC", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("404.01", "*CURRENT PC PRACTITIONER", "currentPcPractitioner", "POINTER", "PC", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("404.02", "*CURRENT PC TEAM", "currentPcTeam", "POINTER", "PC", "2", "404.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("534", "PH DATE/TIME UPDATED", "phDateTimeUpdated", "MULTIPLE", "PH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.01", "INTEGRATION CONTROL NUMBER", "integrationControlNumber", "NUMBER", "MPI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.02", "ICN CHECKSUM", "icnChecksum", "STRING", "MPI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.03", "COORDINATING MASTER OF RECORD", "coordinatingMasterOfRecord", "POINTER", "MPI", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.04", "LOCALLY ASSIGNED ICN", "locallyAssignedIcn", "SET_OF_CODES", "MPI", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("991.05", "SUBSCRIPTION CONTROL NUMBER", "subscriptionControlNumber", "POINTER", "MPI", "5", "774", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.06", "CMOR ACTIVITY SCORE", "cmorActivityScore", "NUMBER", "MPI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.07", "SCORE CALCULATION DATE", "scoreCalculationDate", "DATE_FM", "MPI", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.08", "TEMPORARY ID NUMBER", "temporaryIdNumber", "STRING", "MPI", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.09", "FOREIGN ID NUMBER", "foreignIdNumber", "STRING", "MPI", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.1", "FULL ICN", "fullIcn", "STRING", "MPI", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.11", "INDIVIDUAL TAX ID", "individualTaxId", "NUMBER", "MPI", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("991.91", "FULL ICN HISTORY", "fullIcnHistory", "MULTIPLE", "MPIFICNHIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("992", "ICN HISTORY", "icnHistory", "MULTIPLE", "MPIFHIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("993", "CMOR HISTORY", "cmorHistory", "MULTIPLE", "MPICMOR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("994", "MULTIPLE BIRTH INDICATOR", "multipleBirthIndicator", "SET_OF_CODES", "MPIMB", "1", "", List.of("N:NO", "Y:*MULTIPLE BIRTH*"), false));
    list.add(new FileManDD.FieldSpec("999", "ABSENCE DIVISION", "absenceDivision", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.1", "INPATIENT WARD", "inpatientWard", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999.2", "LAST MEANS TEST", "lastMeansTest", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "DISPOSITION LOG-IN DATE/TIME", "dispositionLogInDateTime", "MULTIPLE", "DIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.15", "RECEIVED VA CARE PREVIOUSLY?", "receivedVaCarePreviously", "SET_OF_CODES", "1010.15", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("1010.151", "MOST RECENT DATE OF CARE", "mostRecentDateOfCare", "DATE_FM", "1010.15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.1511", "APPOINTMENT REQUEST DATE", "appointmentRequestDate", "DATE_FM", "1010.15", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.1512", "ORIGINAL APPOINTMENT REQUEST", "originalAppointmentRequest", "SET_OF_CODES", "1010.15", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1010.1513", "ORIGINAL APPT REQUEST DATE", "originalApptRequestDate", "DATE_FM", "1010.15", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.1514", "ORIG APPT REQUEST CHG DT/TM", "origApptRequestChgDtTm", "DATE_FM", "1010.15", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.1515", "APPT REQUEST 1010EZ CHG DT/TM", "apptRequest1010ezChgDtTm", "DATE_FM", "1010.15", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.152", "MOST RECENT LOCATION OF CARE", "mostRecentLocationOfCare", "POINTER", "1010.15", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.153", "2ND MOST RECENT DATE OF CARE", "f1010_153_2ndMostRecentDateOfCare", "DATE_FM", "1010.15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.154", "2ND MOST RECENT LOCATION", "f1010_154_2ndMostRecentLocation", "POINTER", "1010.15", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.156", "MOST RECENT 1010EZ", "mostRecent1010ez", "POINTER", "1010.15", "6", "712", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.157", "COMBAT INDICATED ON 1010EZ", "combatIndicatedOn1010ez", "SET_OF_CODES", "1010.15", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1010.158", "DISABILITY DISCHARGE ON 1010EZ", "disabilityDischargeOn1010ez", "SET_OF_CODES", "1010.15", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1010.159", "APPOINTMENT REQUEST ON 1010EZ", "appointmentRequestOn1010ez", "SET_OF_CODES", "1010.15", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1010.161", "APPOINTMENT REQUEST STATUS", "appointmentRequestStatus", "SET_OF_CODES", "1010.16", "1", "", List.of("C:CANCELLED", "E:EWL", "F:FILLED", "I:IN PROCESS/VETERAN CONTACTED"), false));
    list.add(new FileManDD.FieldSpec("1010.162", "DATE STATUS LAST EDITED", "dateStatusLastEdited", "DATE_FM", "1010.16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1010.163", "APPOINTMENT REQUEST COMMENT", "appointmentRequestComment", "STRING", "1010.16", "3", "", List.of(), false));
  }

  private static void addFields_2_7(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1010.164", "DATE COMMENT LAST EDITED", "dateCommentLastEdited", "DATE_FM", "1010.16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "FUGITIVE FELON FLAG", "fugitiveFelonFlag", "SET_OF_CODES", "FFP", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "FFF ENTERED BY", "fffEnteredBy", "POINTER", "FFP", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "FFF DATE ENTERED", "fffDateEntered", "DATE_FM", "FFP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.04", "FFF REMOVED BY", "fffRemovedBy", "POINTER", "FFP", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "FFF DATE REMOVED", "fffDateRemoved", "DATE_FM", "FFP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.09", "FFF REMOVAL REMARKS", "fffRemovalRemarks", "STRING", "FFP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1900", "APPOINTMENT", "appointment", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "VETERAN (Y/N)?", "veteranYN", "SET_OF_CODES", "VET", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("1903", "ARCHIVED DATA", "archivedData", "MULTIPLE", "ARCH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1910", "COMMUNITY CARE PROGRAM", "communityCareProgram", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "DATE LAST EICD RUN", "dateLastEicdRun", "DATE_FM", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3000", "VTS PATIENT FLAG", "vtsPatientFlag", "SET_OF_CODES", "3000", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9000", "DISCHARGED TO CERNER", "dischargedToCerner", "DATE_FM", "CERNER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.01", "INITIAL ODS TREATMENT RECEIVED", "initialOdsTreatmentReceived", "DATE_FM", "ODS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.02", "RECALLED TO ACTIVE DUTY", "recalledToActiveDuty", "SET_OF_CODES", "ODS", "2", "", List.of("0:NO", "1:NATIONAL GUARD", "2:RESERVES"), false));
    list.add(new FileManDD.FieldSpec("11500.03", "RANK", "rank", "POINTER", "ODS", "3", "25002.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "IS PATIENT DIABETIC?", "isPatientDiabetic", "SET_OF_CODES", "500001", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("537025", "NETWORK IDENTIFIER", "networkIdentifier", "STRING", "537025", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537026", "MHV SOCIALIZATION", "mhvSocialization", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537027", "MHV REGISTERED", "mhvRegistered", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("537028", "MHV AUTHENTICATED", "mhvAuthenticated", "SET_OF_CODES", "2", "2", "", List.of("0:NO", "1:YES", "2:ACTION"), false));
    list.add(new FileManDD.FieldSpec("537029", "MHV SECURE MESSAGING", "mhvSecureMessaging", "SET_OF_CODES", "2", "3", "", List.of("0:NO", "1:YES", "2:ACTION"), false));
    list.add(new FileManDD.FieldSpec("537030", "MHVREG UPDATE DATE/TIME", "mhvregUpdateDateTime", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537031", "MHVAUTH UPDATE DATE/TIME", "mhvauthUpdateDateTime", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537032", "MHVSM UPDATE DATE/TIME", "mhvsmUpdateDateTime", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537033", "MHV REGISTER DECLINED TEXT", "mhvRegisterDeclinedText", "STRING", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537034", "MHV AUTH DECLINED TEXT", "mhvAuthDeclinedText", "STRING", "2.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537035", "MHV MSG DECLINED TEXT", "mhvMsgDeclinedText", "STRING", "2.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537036", "MHV REGISTER DECLINED REASON", "mhvRegisterDeclinedReason", "POINTER", "2", "7", "390.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("537037", "MHV AUTH DECLINED REASON", "mhvAuthDeclinedReason", "POINTER", "2", "8", "390.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("537038", "MHV MSG DECLINED REASON", "mhvMsgDeclinedReason", "POINTER", "2", "9", "390.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("537041", "MHV MSG ACTIONS", "mhvMsgActions", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("537042", "MHV AUTH ACTIONS", "mhvAuthActions", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(594);
    addFields_2_0(list);
    addFields_2_1(list);
    addFields_2_2(list);
    addFields_2_3(list);
    addFields_2_4(list);
    addFields_2_5(list);
    addFields_2_6(list);
    addFields_2_7(list);
    return new FileManDD.FileSchema("2", "PATIENT", "^DPT(", List.copyOf(list));
  }

  private static void addFields_350_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTION TYPE", "actionType", "POINTER", "0", "3", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RESULTING FROM", "resultingFrom", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "POINTER", "0", "5", "350.21", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "UNITS", "units", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL CHARGE", "totalCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PARENT CHARGE", "parentCharge", "POINTER", "0", "9", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCELLATION REASON", "cancellationReason", "POINTER", "0", "10", "350.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "AR BILL NUMBER", "arBillNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AR TRANSACTION NUMBER", "arTransactionNumber", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INSTITUTION", "institution", "POINTER", "0", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE BILLED FROM", "dateBilledFrom", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE BILLED TO", "dateBilledTo", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PARENT EVENT", "parentEvent", "POINTER", "0", "16", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "EVENT DATE", "eventDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DATE LAST BILLED", "dateLastBilled", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "IB COPAY TRANSACTION NUMBER", "ibCopayTransactionNumber", "POINTER", "0", "19", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CLINIC STOP", "clinicStop", "POINTER", "0", "20", "352.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "GMT RELATED", "gmtRelated", "SET_OF_CODES", "0", "21", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "COPAYMENT TIER", "copaymentTier", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER LAST UPDATING", "userLastUpdating", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHAMPVA ADM DATE", "champvaAdmDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ON HOLD DATE", "onHoldDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HOLD-REVIEW DATE", "holdReviewDate", "DATE_FM", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_350_0(list);
    return new FileManDD.FileSchema("350", "INTEGRATED BILLING ACTION", "^IB(", List.copyOf(list));
  }

  private static void addFields_350_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CHARGE CATEGORY", "chargeCategory", "POINTER", "0", "3", "430.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SERVICE", "service", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SEQUENCE NUMBER", "sequenceNumber", "SET_OF_CODES", "0", "5", "", List.of("1:NEW", "2:CANCEL", "3:UPDATE", "81:MEDICARE DEDUCTIBLE", "82:CHAMPVA LIMIT", "91:HOSPITAL ADMISSION", "92:NHCU ADMISSION", "93:LTC ADMISSION"), false));
    list.add(new FileManDD.FieldSpec(".06", "CANCELLATION ACTION TYPE", "cancellationActionType", "POINTER", "0", "6", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "UPDATE ACTION TYPE", "updateActionType", "POINTER", "0", "7", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "USER LOOKUP NAME", "userLookupName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NEW ACTION TYPE", "newActionType", "POINTER", "0", "9", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PLACE ON HOLD", "placeOnHold", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "BILLING GROUP", "billingGroup", "SET_OF_CODES", "0", "11", "", List.of("1:INPT/NHCU FEE SERVICE", "2:INPT/NHCU COPAY", "3:INPT/NHCU PER DIEM", "4:OPT COPAY", "5:RX COPAY", "6:CHAMPVA", "7:TRICARE", "8:LTC OPT", "9:LTC INPT"), false));
    list.add(new FileManDD.FieldSpec(".12", "INACTIVE", "inactive", "SET_OF_CODES", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PARENT TRACE LOGIC", "parentTraceLogic", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SET LOGIC", "setLogic", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "FULL PROFILE LOGIC", "fullProfileLogic", "STRING", "30", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ELIGIBILITY LOGIC", "eligibilityLogic", "STRING", "40", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_350_1_0(list);
    return new FileManDD.FileSchema("350.1", "IB ACTION TYPE", "^IBE(350.1,", List.copyOf(list));
  }

  private static void addFields_350_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "KEY", "key", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "IB TRANSACTION TYPE", "ibTransactionType", "POINTER", "0", "3", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UNIT CHARGE, FIXED", "unitChargeFixed", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ADDITIONAL AMOUNT", "additionalAmount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COPAYMENT TIER", "copaymentTier", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "UNIT CHARGE LOGIC", "unitChargeLogic", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ADDITIONAL AMOUNT LOGIC", "additionalAmountLogic", "STRING", "20", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_350_2_0(list);
    return new FileManDD.FileSchema("350.2", "IB ACTION CHARGE", "^IBE(350.2,", List.copyOf(list));
  }

  private static void addFields_350_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PASSED TO AR?", "passedToAr", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "CANCELLED?", "cancelled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ON HOLD?", "onHold", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_350_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_350_21_0(list);
    return new FileManDD.FileSchema("350.21", "IB ACTION STATUS", "^IBE(350.21,", List.copyOf(list));
  }

  private static void addFields_350_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LIMIT", "limit", "SET_OF_CODES", "0", "3", "", List.of("1:RX", "2:OP MEANS TEST", "3:GENERIC", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".04", "CAN CANCEL URGENT CARE", "canCancelUrgentCare", "SET_OF_CODES", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "UC VISIT PROCESSING", "ucVisitProcessing", "SET_OF_CODES", "0", "5", "", List.of("1:REMOVE-ERROR", "2:VISIT ONLY", "3:FREE OR VISIT ONLY", "4:REMOVE-DUPLICATE"), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE", "inactive", "SET_OF_CODES", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "MH VISIT PROCESSING", "mhVisitProcessing", "SET_OF_CODES", "0", "7", "", List.of("1:REMOVE-ERROR", "2:VISIT ONLY", "3:FREE OR VISIT ONLY", "4:REMOVE-DUPLICATE"), false));
    list.add(new FileManDD.FieldSpec(".08", "CAN CANCEL MH VISIT", "canCancelMhVisit", "SET_OF_CODES", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "END DATE", "endDate", "DATE_FM", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_350_3_0(list);
    return new FileManDD.FileSchema("350.3", "IB CHARGE REMOVE REASONS", "^IBE(350.3,", List.copyOf(list));
  }

  private static void addFields_350_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROCEDURE", "procedure", "POINTER", "0", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RATE GROUP", "rateGroup", "POINTER", "0", "3", "350.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
  }

  private static FileManDD.FileSchema buildSchema_350_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_350_4_0(list);
    return new FileManDD.FileSchema("350.4", "BILLABLE AMBULATORY SURGICAL CODE", "^IBE(350.4,", List.copyOf(list));
  }

  private static void addFields_350_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE EFFECTIVE", "dateEffective", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "OLD RATE GROUP", "oldRateGroup", "POINTER", "0", "3", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NEW RATE GROUP", "newRateGroup", "POINTER", "0", "4", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE LOADED", "dateLoaded", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "UPDATE ACTION", "updateAction", "SET_OF_CODES", "0", "6", "", List.of("1:CREATED", "2:ACTIVATED", "3:CHANGED GROUPS", "4:DEACTIVATED"), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("0:NOT TRANSFERED", "1:TRANSFERED"), false));
    list.add(new FileManDD.FieldSpec(".08", "ERROR", "error", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_350_41_0(list);
    return new FileManDD.FileSchema("350.41", "UPDATE BILLABLE AMBULATORY SURGICAL CODE", "^IBE(350.41,", List.copyOf(list));
  }

  private static void addFields_350_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIVISION", "division", "POINTER", "0", "2", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "WAGE PERCENTAGE", "wagePercentage", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "NON-WAGE PERCENTAGE", "nonWagePercentage", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "LOCALITY RATE MODIFIER", "localityRateModifier", "NUMBER", "0", "7", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_350_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_350_5_0(list);
    return new FileManDD.FileSchema("350.5", "BASC LOCALITY MODIFIER", "^IBE(350.5,", List.copyOf(list));
  }

  private static void addFields_350_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARCHIVE LOG #", "archiveLog", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEARCH TEMPLATE", "searchTemplate", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ARCHIVE FILE", "archiveFile", "POINTER", "0", "3", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "# RECORDS ARCHIVED", "recordsArchived", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LOG STATUS", "logStatus", "SET_OF_CODES", "0", "5", "", List.of("1:OPEN", "2:CLOSED", "3:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("1.01", "SEARCH BEGIN DATE/TIME", "searchBeginDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "SEARCH END DATE/TIME", "searchEndDateTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "SEARCH INITIATOR", "searchInitiator", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "ARCHIVE BEGIN DATE/TIME", "archiveBeginDateTime", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "ARCHIVE END DATE/TIME", "archiveEndDateTime", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "ARCHIVE INITIATOR", "archiveInitiator", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "PURGE BEGIN DATE/TIME", "purgeBeginDateTime", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "PURGE END DATE/TIME", "purgeEndDateTime", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PURGE INITIATOR", "purgeInitiator", "POINTER", "3", "3", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_350_6_0(list);
    return new FileManDD.FileSchema("350.6", "IB ARCHIVE/PURGE LOG", "^IBE(350.6,", List.copyOf(list));
  }

  private static void addFields_350_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY CHARGE", "displayCharge", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".03", "COLUMNS", "columns", "SET_OF_CODES", "0", "3", "", List.of("2:TWO VERTICAL", "3:THREE VERTICAL"), true));
    list.add(new FileManDD.FieldSpec(".04", "LINE FORMAT", "lineFormat", "SET_OF_CODES", "0", "4", "", List.of("1:CODE/NAME/$", "2:NAME/CODE/$"), true));
  }

  private static FileManDD.FileSchema buildSchema_350_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_350_7_0(list);
    return new FileManDD.FileSchema("350.7", "AMBULATORY CHECK-OFF SHEET", "^IBE(350.7,", List.copyOf(list));
  }

  private static void addFields_350_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("S:SUB-HEADER", "P:PROCEDURE"), true));
    list.add(new FileManDD.FieldSpec(".04", "CHECK-OFF SHEET", "checkOffSheet", "POINTER", "0", "4", "350.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SUB-HEADER", "subHeader", "POINTER", "0", "5", "350.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROCEDURE", "procedure", "POINTER", "0", "6", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "CHARGE", "charge", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_350_71_0(list);
    return new FileManDD.FileSchema("350.71", "AMBULATORY SURG. CHECK-OFF SHEET PRINT FIELDS", "^IBE(350.71,", List.copyOf(list));
  }

  private static void addFields_350_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR MESSAGE", "errorMessage", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ERROR CODE", "errorCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PACKAGE REPORTING ERROR", "packageReportingError", "SET_OF_CODES", "0", "4", "", List.of("1:INTEGRATED BILLING", "2:ACCOUNTS RECEIVABLE", "3:PHARMACY"), false));
    list.add(new FileManDD.FieldSpec(".05", "ERROR ACTION", "errorAction", "SET_OF_CODES", "0", "5", "", List.of("1:DISPLAY MESSAGE", "2:SEND BULLETIN", "3:EDIT FILE"), false));
    list.add(new FileManDD.FieldSpec(".06", "CORRESPONDING ALERT", "correspondingAlert", "POINTER", "0", "6", "354.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EXECUTABLE LOGIC", "executableLogic", "STRING", "10", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_350_8_0(list);
    return new FileManDD.FileSchema("350.8", "IB ERROR", "^IBE(350.8,", List.copyOf(list));
  }

  private static void addFields_350_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FACILITY NAME", "facilityName", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FILE IN BACKGROUND", "fileInBackground", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".04", "FILER STARTED", "filerStarted", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FILER STOPPED", "filerStopped", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FILER LAST RAN", "filerLastRan", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILER UCI,VOL", "filerUciVol", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FILER HANG TIME", "filerHangTime", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "COPAY BACKGROUND ERROR GROUP", "copayBackgroundErrorGroup", "POINTER", "0", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "FILER QUEUED", "filerQueued", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "MEANS TEST BILLING MAIL GROUP", "meansTestBillingMailGroup", "POINTER", "0", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PER DIEM START DATE", "perDiemStartDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COPAY EXEMPTION MAIL GROUP", "copayExemptionMailGroup", "POINTER", "0", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "USE ALERTS", "useAlerts", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "SUPPRESS MT INS BULLETIN", "suppressMtInsBulletin", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "LAST LTC COMPLETION DATE", "lastLtcCompletionDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DATE/TIME SYSTEM LAST UPDATED", "dateTimeSystemLastUpdated", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "NAME OF CLAIM FORM SIGNER", "nameOfClaimFormSigner", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "TITLE OF CLAIM FORM SIGNER", "titleOfClaimFormSigner", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.04", "*REMARKS ON EACH EDI CLAIM", "remarksOnEachEdiClaim", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.06", "BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.07", "BILL CANCELLATION MAILGROUP", "billCancellationMailgroup", "POINTER", "1", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "1", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.09", "BILL DISAPPROVED MAILGROUP", "billDisapprovedMailgroup", "POINTER", "1", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "*CAN INITIATOR REVIEW", "canInitiatorReview", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.14", "MAS SERVICE POINTER", "masServicePointer", "POINTER", "1", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.15", "CAN CLERK ENTER NON-PTF CODES?", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.16", "ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.17", "USE OP CPT SCREEN?", "useOpCptScreen", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.18", "*DEFAULT AMB SURG REV CODE", "defaultAmbSurgRevCode", "POINTER", "1", "18", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.19", "TRANSFER PROCEDURES TO SCHED?", "transferProceduresToSched", "SET_OF_CODES", "1", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.2", "HOLD MT BILLS W/INS", "holdMtBillsWIns", "SET_OF_CODES", "1", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.21", "MEDICARE PROVIDER NUMBER", "medicareProviderNumber", "STRING", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.22", "MULTIPLE FORM TYPES", "multipleFormTypes", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.23", "CAN INITIATOR AUTHORIZE?", "canInitiatorAuthorize", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.24", "BASC START DATE", "bascStartDate", "DATE_FM", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.25", "DEFAULT DIVISION", "defaultDivision", "POINTER", "1", "25", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.27", "CMS-1500 ADDRESS COLUMN", "cms1500AddressColumn", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.28", "*DEFAULT RX REFILL REV CODE", "defaultRxRefillRevCode", "POINTER", "1", "28", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.29", "DEFAULT RX REFILL DX", "defaultRxRefillDx", "POINTER", "1", "29", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "DEFAULT RX REFILL CPT", "defaultRxRefillCpt", "POINTER", "1", "30", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.31", "UB-04 ADDRESS COLUMN", "ub04AddressColumn", "NUMBER", "1", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.32", "CMS-1500 PRINT LEGACY ID", "cms1500PrintLegacyId", "SET_OF_CODES", "1", "32", "", List.of("Y:YES", "N:NO", "C:CONDITIONAL"), false));
    list.add(new FileManDD.FieldSpec("1.33", "UB-04 PRINT LEGACY ID", "ub04PrintLegacyId", "SET_OF_CODES", "1", "33", "", List.of("Y:YES", "N:NO", "C:CONDITIONAL"), false));
    list.add(new FileManDD.FieldSpec("2.01", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "2", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "CANCELLATION REMARK FOR FISCAL", "cancellationRemarkForFiscal", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "INPT HEALTH SUMMARY", "inptHealthSummary", "POINTER", "2", "8", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "OUTPT HEALTH SUMMARY", "outptHealthSummary", "POINTER", "2", "9", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "*FACILITY NAME FOR BILLING", "facilityNameForBilling", "STRING", "2", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.11", "SITE CONTACT PHONE NUMBER", "siteContactPhoneNumber", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "*CONVERSION LAST BILL DATE", "conversionLastBillDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "*CONVERSION BREAK DATE", "conversionBreakDate", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "COPAY EXEMPTION CONV. STARTED", "copayExemptionConvStarted", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "COPAY EXEMPTION LAST DFN", "copayExemptionLastDfn", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "TOTAL PATIENTS CONVERTED", "totalPatientsConverted", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "TOTAL PATIENTS EXEMPT", "totalPatientsExempt", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "TOTAL PATIENT NON-EXEMPT", "totalPatientNonExempt", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "COUNT OF EXEMPT BILLS", "countOfExemptBills", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "AMOUNT OF CHARGES CHECKED", "amountOfChargesChecked", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "TOTAL EXEMPT DOLLAR AMOUNT", "totalExemptDollarAmount", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "AMOUNT OF NON-EXEMPT CHARGES", "amountOfNonExemptCharges", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "AMOUNT OF CANCELED CHARGES", "amountOfCanceledCharges", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.13", "COPAY EXEMPTION START DATE", "copayExemptionStartDate", "DATE_FM", "3", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.14", "COPAY EXEMPTION STOP DATE", "copayExemptionStopDate", "DATE_FM", "3", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.15", "NON-EXEMPT PATIENTS CONVERTED", "nonExemptPatientsConverted", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.16", "TOTAL BILLS DURING CONVERSION", "totalBillsDuringConversion", "NUMBER", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.17", "COUNT OF BILLS CANCELED", "countOfBillsCanceled", "NUMBER", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.18", "INSURANCE CONVERSION COMPLETE", "insuranceConversionComplete", "DATE_FM", "3", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.19", "BILL/CLAIMS CONV. COMPLETE", "billClaimsConvComplete", "DATE_FM", "3", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.2", "CURRENT INPATIENTS LOADED", "currentInpatientsLoaded", "DATE_FM", "3", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.01", "INSURANCE EXTENDED HELP", "insuranceExtendedHelp", "SET_OF_CODES", "4", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("4.02", "PATIENT OR INSURANCE COMPANY", "patientOrInsuranceCompany", "POINTER", "4", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "HEALTH INSURANCE POLICY", "healthInsurancePolicy", "STRING", "4", "3", "", List.of(), false));
  }

  private static void addFields_350_9_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("4.04", "NEW INSURANCE MAIL GROUP", "newInsuranceMailGroup", "POINTER", "4", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "CENTRAL COLLECTION MAIL GROUP", "centralCollectionMailGroup", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "4", "6", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "IVM CENTER MAIL GROUP", "ivmCenterMailGroup", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "INS. CO. DELETION TASK", "insCoDeletionTask", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "ADMISSION SHEET HEADER LINE 1", "admissionSheetHeaderLine1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "ADMISSION SHEET HEADER LINE 2", "admissionSheetHeaderLine2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "ADMISSION SHEET HEADER LINE 3", "admissionSheetHeaderLine3", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "CLAIMS TRACKING START DATE", "claimsTrackingStartDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "INPATIENT CLAIMS TRACKING", "inpatientClaimsTracking", "SET_OF_CODES", "6", "2", "", List.of("0:OFF", "1:INSURED AND UR ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.03", "OUTPATIENT CLAIMS TRACKING", "outpatientClaimsTracking", "SET_OF_CODES", "6", "3", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.04", "PRESCRIPTION CLAIMS TRACKING", "prescriptionClaimsTracking", "SET_OF_CODES", "6", "4", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.05", "PROSTHETICS CLAIMS TRACKING", "prostheticsClaimsTracking", "SET_OF_CODES", "6", "5", "", List.of("0:OFF", "1:INSURED ONLY", "2:ALL PATIENTS"), false));
    list.add(new FileManDD.FieldSpec("6.06", "USE ADMISSION SHEETS", "useAdmissionSheets", "SET_OF_CODES", "6", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.07", "RANDOM SAMPLE DATE", "randomSampleDate", "DATE_FM", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.08", "MEDICINE SAMPLE SIZE", "medicineSampleSize", "NUMBER", "6", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.09", "MEDICINE WEEKLY ADMISSIONS", "medicineWeeklyAdmissions", "NUMBER", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "MEDICINE RANDOM NUMBER", "medicineRandomNumber", "NUMBER", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.11", "MEDICINE ENTRIES MET", "medicineEntriesMet", "NUMBER", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "MEDICINE ADMISSION COUNTER", "medicineAdmissionCounter", "NUMBER", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "SURGERY SAMPLE SIZE", "surgerySampleSize", "NUMBER", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.14", "SURGERY WEEKLY ADMISSIONS", "surgeryWeeklyAdmissions", "NUMBER", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.15", "SURGERY RANDOM NUMBER", "surgeryRandomNumber", "NUMBER", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.16", "SURGERY ENTRIES MET", "surgeryEntriesMet", "NUMBER", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.17", "SURGERY ADMISSION COUNTER", "surgeryAdmissionCounter", "NUMBER", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.18", "PSYCH SAMPLE SIZE", "psychSampleSize", "NUMBER", "6", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.19", "PSYCH WEEKLY ADMISSIONS", "psychWeeklyAdmissions", "NUMBER", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "PSYCH RANDOM NUMBER", "psychRandomNumber", "NUMBER", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.21", "PSYCH ENTRIES MET", "psychEntriesMet", "NUMBER", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.22", "PSYCH ADMISSION COUNTER", "psychAdmissionCounter", "NUMBER", "6", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.23", "REPORTS ADD TO CLAIMS TRACKING", "reportsAddToClaimsTracking", "SET_OF_CODES", "6", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.24", "AUTO PRINT UNBILLED LIST", "autoPrintUnbilledList", "SET_OF_CODES", "6", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.25", "UNBILLED MAIL GROUP", "unbilledMailGroup", "POINTER", "6", "25", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "AUTO BILLER FREQUENCY", "autoBillerFrequency", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "LAST AUTO BILLER DATE", "lastAutoBillerDate", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "INPATIENT STATUS (AB)", "inpatientStatusAb", "SET_OF_CODES", "7", "3", "", List.of("1:Closed", "2:Released", "3:Transmitted"), false));
    list.add(new FileManDD.FieldSpec("7.04", "NUMBER OF DAYS PT CHARGES HELD", "numberOfDaysPtChargesHeld", "NUMBER", "7", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.05", "DEFAULT RX REFILL DX ICD-10", "defaultRxRefillDxIcd10", "POINTER", "7", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "LIVE TRANSMIT 837 QUEUE", "liveTransmit837Queue", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "DAYS TO WAIT TO PURGE MSGS", "daysToWaitToPurgeMsgs", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "AUTO TRANSMIT BILL FREQUENCY", "autoTransmitBillFrequency", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "MAX # BILLS IN A BATCH", "maxBillsInABatch", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "LAST 837 AUTO-TRANSMIT DATE", "last837AutoTransmitDate", "DATE_FM", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "HOURS TO TRANSMIT BILLS", "hoursToTransmitBills", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "ONLY 1 INS CO PER CLAIM BATCH", "only1InsCoPerClaimBatch", "SET_OF_CODES", "8", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.09", "TEST TRANSMIT 837 QUEUE", "testTransmit837Queue", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "EDI/MRA ACTIVATED", "ediMraActivated", "SET_OF_CODES", "8", "10", "", List.of("0:NOT EDI OR MRA", "1:EDI ONLY", "2:MRA ONLY", "3:BOTH EDI AND MRA"), false));
    list.add(new FileManDD.FieldSpec("8.11", "AUTOMATIC MRA EOB PROCESS?", "automaticMraEobProcess", "SET_OF_CODES", "8", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.12", "ALLOW MRA EOB PROCESSING?", "allowMraEobProcessing", "SET_OF_CODES", "8", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.13", "DATE MRA FIRST ACTIVATED", "dateMraFirstActivated", "DATE_FM", "8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "CMS-1500 AUTO PRINTER", "cms1500AutoPrinter", "POINTER", "8", "14", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.15", "UB-04 AUTO PRINTER", "ub04AutoPrinter", "POINTER", "8", "15", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.16", "EOB AUTO PRINTER", "eobAutoPrinter", "POINTER", "8", "16", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.17", "AUTOMATIC REG EOB PROCESS?", "automaticRegEobProcess", "SET_OF_CODES", "8", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.19", "MRA AUTO PRINTER", "mraAutoPrinter", "POINTER", "8", "19", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "DENTAL ENABLED?", "dentalEnabled", "SET_OF_CODES", "8", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.21", "837 FHIR ENABLED?", "f8_21_837FhirEnabled", "SET_OF_CODES", "8", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8.22", "PCR LAST SEARCH DATE", "pcrLastSearchDate", "DATE_FM", "8", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.23", "PAYERID SWITCH DISABLED?", "payeridSwitchDisabled", "SET_OF_CODES", "8", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "BILLING PORT", "billingPort", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "AWP PORT", "awpPort", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.03", "TCP/IP ADDRESS", "tcpIpAddress", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.04", "PRIMARY BILLING TASK", "primaryBillingTask", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.05", "SECONDARY BILLING TASK", "secondaryBillingTask", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.06", "PRIMARY AWP TASK", "primaryAwpTask", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.07", "SECONDARY AWP TASK", "secondaryAwpTask", "STRING", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.08", "DATE PRIMARY TASK STARTED", "datePrimaryTaskStarted", "DATE_FM", "9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.09", "DATE PRIMARY TASK LAST RAN", "datePrimaryTaskLastRan", "DATE_FM", "9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "SHUTDOWN BACKGROUND JOBS", "shutdownBackgroundJobs", "SET_OF_CODES", "9", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.11", "TASK UCI,VOL", "taskUciVol", "STRING", "9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.12", "AWP CHARGE SET", "awpChargeSet", "POINTER", "9", "12", "363.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.13", "PRESCRIBER ID", "prescriberId", "STRING", "9", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.14", "DEA# OVERRIDE PRESC. ID ", "deaOverridePrescId", "SET_OF_CODES", "9", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.15", "PHARM CALC COMPOUND CODE", "pharmCalcCompoundCode", "SET_OF_CODES", "9", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.01", "PATIENT OR FACILITY", "patientOrFacility", "POINTER", "10", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "TP INPATIENT ACTIVE", "tpInpatientActive", "SET_OF_CODES", "10", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.03", "TP OUTPATIENT ACTIVE", "tpOutpatientActive", "SET_OF_CODES", "10", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.04", "TP PHARMACY ACTIVE", "tpPharmacyActive", "SET_OF_CODES", "10", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.05", "TP PROSTHETICS ACTIVE", "tpProstheticsActive", "SET_OF_CODES", "10", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11.01", "HIPAA NCPDP ACTIVE FLAG", "hipaaNcpdpActiveFlag", "SET_OF_CODES", "11", "1", "", List.of("1:Active", "0:Not Active"), false));
  }

  private static void addFields_350_9_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("11.03", "DEFAULT PAY-TO PROVIDER", "defaultPayToProvider", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "DEFAULT TRICARE PAY-TO PROV", "defaultTricarePayToProv", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "HMS DIRECTORY", "hmsDirectory", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "EII ACTIVE", "eiiActive", "SET_OF_CODES", "13", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13.03", "RESULT FILE NAME", "resultFileName", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.04", "DAY OF MONTH RESULT FILE DUE", "dayOfMonthResultFileDue", "NUMBER", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "DAYS BEFORE LATE MESSAGE SENT", "daysBeforeLateMessageSent", "NUMBER", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.06", "MAX EXT FILE QUE CONFIRM TIME", "maxExtFileQueConfirmTime", "NUMBER", "13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.07", "MAX NUM OF RECORDS PER MESSAGE", "maxNumOfRecordsPerMessage", "NUMBER", "13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.08", "EXTRACT FILES", "extractFiles", "MULTIPLE", "13.08", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRINTED CLAIMS RC EXCLUSIONS", "printedClaimsRcExclusions", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CMN CPT CODES", "cmnCptCodes", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PAY-TO PROVIDERS", "payToProviders", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BILLING PROVIDER FAC TYPES", "billingProviderFacTypes", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NON-MCCF RATE TYPES FOR PTP", "nonMccfRateTypesForPtp", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TRICARE PAY-TO PROVIDERS", "tricarePayToProviders", "MULTIPLE", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "RUNNING CLAIMSMANAGER?", "runningClaimsmanager", "SET_OF_CODES", "50", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.02", "CLAIMSMANAGER WORKING OK?", "claimsmanagerWorkingOk", "SET_OF_CODES", "50", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.03", "GENERAL ERROR MSG MAIL GROUP", "generalErrorMsgMailGroup", "POINTER", "50", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.04", "COMM ERR MSG MAIL GROUP", "commErrMsgMailGroup", "POINTER", "50", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.05", "CLAIMSMANAGER TCP/IP", "claimsmanagerTcpIp", "STRING", "50", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.06", "CLAIMSMANAGER PORTS", "claimsmanagerPorts", "MULTIPLE", "50.06", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.07", "MAILMAN MESSAGE FLAG", "mailmanMessageFlag", "SET_OF_CODES", "50", "7", "", List.of("P:PRIORITY", "N:NORMAL"), false));
    list.add(new FileManDD.FieldSpec("51.01", "FRESHNESS DAYS", "freshnessDays", "NUMBER", "51", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.02", "DAILY MAILMAN MSG", "dailyMailmanMsg", "SET_OF_CODES", "51", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.03", "DAILY MSG TIME", "dailyMsgTime", "STRING", "51", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.04", "MESSAGES MAILGROUP", "messagesMailgroup", "POINTER", "51", "4", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.05", "TIMEOUT DAYS", "timeoutDays", "NUMBER", "51", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.06", "NUMBER RETRIES", "numberRetries", "NUMBER", "51", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.07", "TIMEOUT MAILMAN MSG", "timeoutMailmanMsg", "SET_OF_CODES", "51", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.08", "INQUIRE INACTIVE INSURANCE", "inquireInactiveInsurance", "SET_OF_CODES", "51", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.09", "*INQUIRE POPULAR PAYERS", "inquirePopularPayers", "SET_OF_CODES", "51", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.1", "*NO. POPULAR PAYERS", "noPopularPayers", "NUMBER", "51", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.11", "*POPULAR INSUR CO. FROM DATE", "popularInsurCoFromDate", "DATE_FM", "51", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.12", "*POPULAR INSUR CO. THRU DATE", "popularInsurCoThruDate", "DATE_FM", "51", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.13", "HL7 RESPONSE PROCESSING", "hl7ResponseProcessing", "SET_OF_CODES", "51", "13", "", List.of("B:Batch", "I:Immediate"), true));
    list.add(new FileManDD.FieldSpec("51.14", "HL7 START TIME", "hl7StartTime", "STRING", "51", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.15", "HL7 MAXIMUM NUMBER", "hl7MaximumNumber", "NUMBER", "51", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.16", "*CONTACT PERSON", "contactPerson", "POINTER", "51", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.17", "BATCH EXTRACTS", "batchExtracts", "MULTIPLE", "51.17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.18", "*POPULAR PAYERS", "popularPayers", "MULTIPLE", "51.18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.19", "HL7 STOP TIME", "hl7StopTime", "STRING", "51", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.2", "FAILURE MAILMAN MSG", "failureMailmanMsg", "SET_OF_CODES", "51", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.21", "*MOST POPULAR LAST SAVE DATE", "mostPopularLastSaveDate", "DATE_FM", "51", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.22", "REGISTRATION COMPLETE", "registrationComplete", "SET_OF_CODES", "51", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.23", "INQUIRE SECONDARY INSURANCES", "inquireSecondaryInsurances", "SET_OF_CODES", "51", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51.24", "*MOST POPULAR LAST SAVED BY", "mostPopularLastSavedBy", "POINTER", "51", "24", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("51.25", "MEDICARE PAYER", "medicarePayer", "POINTER", "51", "25", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.26", "RETRY FLAG", "retryFlag", "SET_OF_CODES", "51", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.27", "270 MASTER SWITCH REALTIME", "f51_27_270MasterSwitchRealtime", "SET_OF_CODES", "51", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.28", "270 MASTER SWITCH NIGHTLY", "f51_28_270MasterSwitchNightly", "SET_OF_CODES", "51", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.29", "DAILY NIF STATUS CHECK TIME", "dailyNifStatusCheckTime", "STRING", "51", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.3", "MBI PAYER", "mbiPayer", "POINTER", "51", "30", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.31", "EICD PAYER", "eicdPayer", "POINTER", "51", "31", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.32", "MEDICARE FRESHNESS DAYS", "medicareFreshnessDays", "NUMBER", "51", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.33", "MANILA EIV IIU ENABLED", "manilaEivIiuEnabled", "SET_OF_CODES", "51", "33", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("51.34", "EIV NO GRP NUM A/U", "eivNoGrpNumAU", "NUMBER", "51", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.01", "PURGE DAYS 277 RFAI", "purgeDays277Rfai", "NUMBER", "52", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.02", "WORKLIST PURGE DAYS 277 RFAI", "worklistPurgeDays277Rfai", "NUMBER", "52", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.01", "IIU MASTER SWITCH", "iiuMasterSwitch", "SET_OF_CODES", "53", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("53.02", "IIU ENABLED", "iiuEnabled", "SET_OF_CODES", "53", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.03", "IIU RECENT VISIT DAYS", "iiuRecentVisitDays", "NUMBER", "53", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.04", "IIU MIN DAYS BEFORE SHARING", "iiuMinDaysBeforeSharing", "NUMBER", "53", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.05", "IIU PURGE SENT RECORDS", "iiuPurgeSentRecords", "NUMBER", "53", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.06", "IIU PURGE CANDIDATE RECORDS", "iiuPurgeCandidateRecords", "NUMBER", "53", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.07", "IIU PURGE RECEIVED RECORDS", "iiuPurgeReceivedRecords", "NUMBER", "53", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.01", "INSURANCE IMPORT ENABLED", "insuranceImportEnabled", "SET_OF_CODES", "54", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("54.02", "Daily Buffer Rpt Mail Group", "dailyBufferRptMailGroup", "STRING", "54", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.03", "BUFFER CLEANUP ENABLED", "bufferCleanupEnabled", "SET_OF_CODES", "54", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.04", "BUFFER CLEANUP LAST RUN", "bufferCleanupLastRun", "DATE_FM", "54", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.05", "E1 TRANSACTIONS ENABLED", "e1TransactionsEnabled", "SET_OF_CODES", "54", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54.06", "FUTURE EFFECT DATE PROCESSING", "futureEffectDateProcessing", "SET_OF_CODES", "54", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "DEFAULT SERVICE TYPE CODE 1", "defaultServiceTypeCode1", "POINTER", "60", "1", "365.013", List.of(), true));
    list.add(new FileManDD.FieldSpec("60.02", "DEFAULT SERVICE TYPE CODE 2", "defaultServiceTypeCode2", "POINTER", "60", "2", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.03", "DEFAULT SERVICE TYPE CODE 3", "defaultServiceTypeCode3", "POINTER", "60", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.04", "DEFAULT SERVICE TYPE CODE 4", "defaultServiceTypeCode4", "POINTER", "60", "4", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.05", "DEFAULT SERVICE TYPE CODE 5", "defaultServiceTypeCode5", "POINTER", "60", "5", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.06", "DEFAULT SERVICE TYPE CODE 6", "defaultServiceTypeCode6", "POINTER", "60", "6", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.07", "DEFAULT SERVICE TYPE CODE 7", "defaultServiceTypeCode7", "POINTER", "60", "7", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.08", "DEFAULT SERVICE TYPE CODE 8", "defaultServiceTypeCode8", "POINTER", "60", "8", "365.013", List.of(), false));
  }

  private static void addFields_350_9_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("60.09", "DEFAULT SERVICE TYPE CODE 9", "defaultServiceTypeCode9", "POINTER", "60", "9", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "DEFAULT SERVICE TYPE CODE 10", "defaultServiceTypeCode10", "POINTER", "60", "10", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.11", "DEFAULT SERVICE TYPE CODE 11", "defaultServiceTypeCode11", "POINTER", "60", "11", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.01", "SITE SELECTED SERVICE CODE 1", "siteSelectedServiceCode1", "POINTER", "61", "1", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.02", "SITE SELECTED SERVICE CODE 2", "siteSelectedServiceCode2", "POINTER", "61", "2", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.03", "SITE SELECTED SERIVCE CODE 3", "siteSelectedSerivceCode3", "POINTER", "61", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.04", "SITE SELECTED SERVICE CODE 4", "siteSelectedServiceCode4", "POINTER", "61", "4", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.05", "SITE SELECTED SERVICE CODE 5", "siteSelectedServiceCode5", "POINTER", "61", "5", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.06", "SITE SELECTED SERVICE CODE 6", "siteSelectedServiceCode6", "POINTER", "61", "6", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.07", "SITE SELECTED SERVICE CODE 7", "siteSelectedServiceCode7", "POINTER", "61", "7", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.08", "SITE SELECTED SERVICE CODE 8", "siteSelectedServiceCode8", "POINTER", "61", "8", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.09", "SITE SELECTED SERVICE CODE 9", "siteSelectedServiceCode9", "POINTER", "61", "9", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "LIMIT LENGTH OF EIV FIELDS?", "limitLengthOfEivFields", "SET_OF_CODES", "62", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("62.02", "CPAC ADM FUTURE DAYS", "cpacAdmFutureDays", "NUMBER", "62", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "CPAC APPT PAST DAYS", "cpacApptPastDays", "NUMBER", "62", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "CPAC ADM PAST DAYS", "cpacAdmPastDays", "NUMBER", "62", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "TRICARE APPT FUTURE DAYS", "tricareApptFutureDays", "NUMBER", "62", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "TRICARE ADM FUTURE DAYS", "tricareAdmFutureDays", "NUMBER", "62", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "TRICARE APPT PAST DAYS", "tricareApptPastDays", "NUMBER", "62", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.08", "TRICARE ADM PAST DAYS", "tricareAdmPastDays", "NUMBER", "62", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.09", "PURGE DAYS", "purgeDays", "NUMBER", "62", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62.1", "INQUIRY TRIGGER APPT", "inquiryTriggerAppt", "NUMBER", "62", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.11", "INQUIRY TRIGGER ADM", "inquiryTriggerAdm", "NUMBER", "62", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.12", "HSCR RESPONSE PURGE DAYS", "hscrResponsePurgeDays", "NUMBER", "62", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.13", "CPAC APPT FUTURE DAYS", "cpacApptFutureDays", "NUMBER", "62", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "HCSR CLINIC LIST", "hcsrClinicList", "MULTIPLE", "63", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "HCSR WARD LIST", "hcsrWardList", "MULTIPLE", "64", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "HCSR INSCO APPT LIST", "hcsrInscoApptList", "MULTIPLE", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "HCSR INSCO ADM LIST", "hcsrInscoAdmList", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.01", "HPID/OEID ACTIVE?", "hpidOeidActive", "SET_OF_CODES", "70", "1", "", List.of("0:Not Active", "1:Active"), false));
    list.add(new FileManDD.FieldSpec("70.02", "SHRPE ACTIVATION DATE", "shrpeActivationDate", "DATE_FM", "70", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.01", "COVID-19 RELIEF END DATE", "covid19ReliefEndDate", "DATE_FM", "71", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.02", "COMPACT EFFECTIVE DATE", "compactEffectiveDate", "DATE_FM", "71", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.03", "CLELAND-DOLE EFFECTIVE DATE", "clelandDoleEffectiveDate", "DATE_FM", "71", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.04", "CLELAND-DOLE END DATE", "clelandDoleEndDate", "DATE_FM", "71", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "PRIMARY PAYER ID TYPES MED", "primaryPayerIdTypesMed", "MULTIPLE", "81", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "PRIMARY PAYER ID TYPES COM", "primaryPayerIdTypesCom", "MULTIPLE", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INS. CO's WITHHOLDING SUPPLIMENTAL PAYMENTS", "insCoSWithholdingSupplimentalPayments", "MULTIPLE", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(278);
    addFields_350_9_0(list);
    addFields_350_9_1(list);
    addFields_350_9_2(list);
    addFields_350_9_3(list);
    return new FileManDD.FileSchema("350.9", "IB SITE PARAMETERS", "^IBE(350.9,", List.copyOf(list));
  }

  private static void addFields_351_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CLOCK BEGIN DATE", "clockBeginDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:CURRENT", "2:CLOSED", "3:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec(".05", "1ST 90 DAY INPATIENT AMOUNT", "f_05_1st90DayInpatientAmount", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "2ND 90 DAY INPATIENT AMOUNT", "f_06_2nd90DayInpatientAmount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "3RD 90 DAY INPATIENT AMOUNT", "f_07_3rd90DayInpatientAmount", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "4TH 90 DAY INPATIENT AMOUNT", "f_08_4th90DayInpatientAmount", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NUMBER INPATIENT DAYS", "numberInpatientDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CLOCK END DATE", "clockEndDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER LAST UPDATING", "userLastUpdating", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "UPDATE REASON", "updateReason", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "QUERY SENT", "querySent", "SET_OF_CODES", "1", "5", "", List.of("1:QUERY SENT"), false));
    list.add(new FileManDD.FieldSpec("17", "CLOCK VERSION", "clockVersion", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SYNC ERROR", "syncError", "SET_OF_CODES", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_351_0(list);
    return new FileManDD.FileSchema("351", "MEANS TEST BILLING CLOCK", "^IBE(351,", List.copyOf(list));
  }

  private static void addFields_351_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER LAST UPDATING", "userLastUpdating", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_351_1_0(list);
    return new FileManDD.FileSchema("351.1", "IB CONTINUOUS PATIENT", "^IBE(351.1,", List.copyOf(list));
  }

  private static void addFields_351_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION", "admission", "POINTER", "0", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT TYPE", "patientType", "SET_OF_CODES", "0", "3", "", List.of("1:AGENT ORANGE", "2:IONIZING RADIATION", "3:SOUTHWEST ASIA", "4:SERVICE CONNECTED", "5:MILITARY SEXUAL TRAUMA", "6:HEAD/NECK CANCER", "7:COMBAT VETERAN", "8:PROJECT 112/SHAD"), false));
    list.add(new FileManDD.FieldSpec(".04", "BILLING EVENT", "billingEvent", "POINTER", "0", "4", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT STATUS", "patientStatus", "SET_OF_CODES", "0", "5", "", List.of("1:ADMITTED", "2:DISCHARGED"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE DISCHARGE ENTERED", "dateDischargeEntered", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CARE RELATED TO CONDITION?", "careRelatedToCondition", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "CASE DISPOSITIONED?", "caseDispositioned", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REASON FOR NON-BILLING", "reasonForNonBilling", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DATE/TIME ENTRY CREATED", "dateTimeEntryCreated", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "USER LAST UPDATING", "userLastUpdating", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "2", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_351_2_0(list);
    return new FileManDD.FileSchema("351.2", "SPECIAL INPATIENT BILLING CASES", "^IBE(351.2,", List.copyOf(list));
  }

  private static void addFields_351_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEANS TEST BILLING CLOCK", "meansTestBillingClock", "POINTER", "0", "1", "351", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUERY REFERENCE NUMBER", "queryReferenceNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_351_3_0(list);
    return new FileManDD.FileSchema("351.3", "MEANS TEST BILLING CLOCK VERIFY", "^IBE(351.3,", List.copyOf(list));
  }

  private static void addFields_351_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRESCRIPTION", "prescription", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CARD HOLDER SSN", "cardHolderSsn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NDC", "ndc", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AMOUNT TRANSMITTED", "amountTransmitted", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "QUANTITY", "quantity", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "COPAYMENT CHARGE", "copaymentCharge", "POINTER", "0", "8", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FISCAL INTERMEDIARY CLAIM", "fiscalIntermediaryClaim", "POINTER", "0", "9", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PRODUCT SELECTION REASON", "productSelectionReason", "POINTER", "0", "10", "351.53", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COPAY", "copay", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "INGREDIENT COST PAID", "ingredientCostPaid", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "CONTRACT FEE PAID", "contractFeePaid", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "SALES TAX PAID", "salesTaxPaid", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "TOTAL AMOUNT PAID", "totalAmountPaid", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "AUTHORIZATION NUMBER", "authorizationNumber", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "MESSAGE", "message", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "ACCUMULATED DEDUCTIBLE AMOUNT", "accumulatedDeductibleAmount", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "REMAINING DEDUCTABLE AMOUNT", "remainingDeductableAmount", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "REMAINING BENEFIT AMOUNT", "remainingBenefitAmount", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "ATM APPL TO PER DEDUCTIBLE", "atmApplToPerDeductible", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "AMT COPAY/COINSURANCE", "amtCopayCoinsurance", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "AMT ATTRIB TO PROD SEL", "amtAttribToProdSel", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "AMT EXCEEDING PERIODIC MAX BEN", "amtExceedingPeriodicMaxBen", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "INCENTIVE FEE PAID", "incentiveFeePaid", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "BASIS OF REIMB DETERMINATION", "basisOfReimbDetermination", "SET_OF_CODES", "3", "9", "", List.of("0:NOT SPECIFIED", "1:PAID AS SUBMITTED", "2:REDUCED TO AWP", "3:AWP-X% PRICING", "4:USUAL AND CUSTOMARY", "5:LOWER IF ING. COST PLUS FEES VS U&C", "6:MAC PRICING", "7:MAC REDUCED TO MAC", "8:CONTRACT PRICING"), false));
    list.add(new FileManDD.FieldSpec("3.1", "AMOUNT ATTRIB TO SALES TAX", "amountAttribToSalesTax", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "ERROR CODES", "errorCodes", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "REVERSAL AUTH NUMBER", "reversalAuthNumber", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "REVERSED BY", "reversedBy", "POINTER", "6", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "REVERSAL ERROR CODES", "reversalErrorCodes", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "DUR RESPONSE DATA", "durResponseData", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "ADDITIONAL MESSAGE INFORMATION", "additionalMessageInformation", "STRING", "8", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_351_5_0(list);
    return new FileManDD.FileSchema("351.5", "TRICARE PHARMACY TRANSACTIONS", "^IBA(351.5,", List.copyOf(list));
  }

  private static void addFields_351_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM", "system", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR CODE", "errorCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ERROR MESSAGE", "errorMessage", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_351_51_0(list);
    return new FileManDD.FileSchema("351.51", "TRICARE PHARMACY ERRORS", "^IBE(351.51,", List.copyOf(list));
  }

  private static void addFields_351_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRESCRIPTION", "prescription", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ORIGINAL TRANSACTION", "originalTransaction", "POINTER", "0", "2", "351.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REJECTION DATE", "rejectionDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REJECTION ERROR CODES", "rejectionErrorCodes", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_351_52_0(list);
    return new FileManDD.FileSchema("351.52", "TRICARE PHARMACY REJECTS", "^IBA(351.52,", List.copyOf(list));
  }

  private static void addFields_351_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "LONG REASON", "longReason", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SHORT REASON", "shortReason", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_351_53_0(list);
    return new FileManDD.FileSchema("351.53", "PRODUCT SELECTION REASON", "^IBA(351.53,", List.copyOf(list));
  }

  private static void addFields_351_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE ADDED TO FILE", "dateAddedToFile", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREFERRED FACILITY", "preferredFacility", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TRANSFER PRICING STATUS", "transferPricingStatus", "SET_OF_CODES", "0", "4", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "LAST ADMISSION DATE", "lastAdmissionDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LAST OUTPATIENT VISIT DATE", "lastOutpatientVisitDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LAST PRESCRIPTION DATE", "lastPrescriptionDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST AUTHORIZING PERSON", "lastAuthorizingPerson", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LAST AUTHORIZING FACILITY", "lastAuthorizingFacility", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "OVERRIDDEN FACILITY", "overriddenFacility", "POINTER", "0", "10", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LAST PROSTHETIC DATE", "lastProstheticDate", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_351_6_0(list);
    return new FileManDD.FileSchema("351.6", "TRANSFER PRICING PATIENT", "^IBAT(351.6,", List.copyOf(list));
  }

  private static void addFields_351_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSFER PRICING PATIENT", "transferPricingPatient", "POINTER", "0", "2", "351.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANSACTION DATE", "transactionDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EVENT DATE", "eventDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSACTION STATUS", "transactionStatus", "SET_OF_CODES", "0", "5", "", List.of("X:CANCELLED", "E:ENTERED", "C:COMPLETED", "P:PRICED"), false));
    list.add(new FileManDD.FieldSpec(".06", "APPROVAL DATE", "approvalDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "INTERIM TRANSACTION FLAG", "interimTransactionFlag", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "PARENT TRANSACTION POINTER", "parentTransactionPointer", "POINTER", "0", "8", "351.61", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FROM DATE", "fromDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TO DATE", "toDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PREFERRED FACILITY", "preferredFacility", "POINTER", "0", "11", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "EVENT SOURCE", "eventSource", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PRICED DATE", "pricedDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DRG", "drg", "POINTER", "1", "1", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "DRG AMOUNT", "drgAmount", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INPATIENT LOS", "inpatientLos", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "HIGH TRIM DAYS", "highTrimDays", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "OUTLIER DAYS", "outlierDays", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "OUTLIER RATE", "outlierRate", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PTF POINTER", "ptfPointer", "POINTER", "1", "7", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "DISCHARGE MOVEMENT", "dischargeMovement", "POINTER", "1", "8", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCEDURES", "procedures", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "DRUG", "drug", "POINTER", "4", "1", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "QUANTITY", "quantity", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "DRUG COST", "drugCost", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "*PROSTHETIC ITEM", "prostheticItem", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "PROSTHETIC ITEM COST", "prostheticItemCost", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "AUTHORIZING PERSON", "authorizingPerson", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "TOTAL OUTLIER DAYS", "totalOutlierDays", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "GROSS BILL AMOUNT", "grossBillAmount", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "CATAGORY C BILL AMOUNT", "catagoryCBillAmount", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "INSURANCE BILL AMOUNT", "insuranceBillAmount", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "NET AMOUNT", "netAmount", "NUMBER", "6", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_351_61_0(list);
    return new FileManDD.FileSchema("351.61", "TRANSFER PRICING TRANSACTIONS", "^IBAT(351.61,", List.copyOf(list));
  }

  private static void addFields_351_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FIELD NAME", "fieldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LENGTH", "length", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MULTIPLE FIELD", "multipleField", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "SYNONYM", "synonym", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NUMERIC FIELD", "numericField", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "EXTRACT CODE", "extractCode", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_351_62_0(list);
    return new FileManDD.FileSchema("351.62", "TRANSFER PRICING FIELD DEFINITION", "^IBAT(351.62,", List.copyOf(list));
  }

  private static void addFields_351_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM", "item", "POINTER", "0", "1", "661.1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_351_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_351_67_0(list);
    return new FileManDD.FileSchema("351.67", "TRANSFER PRICING INPT PROSTHETIC ITEMS", "^IBAT(351.67,", List.copyOf(list));
  }

  private static void addFields_351_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPORT NAME", "reportName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISABLE?", "disable", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "INPUT VARIABLE", "inputVariable", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE", "routine", "STRING", "2", "E1,20", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_351_7_0(list);
    return new FileManDD.FileSchema("351.7", "IB DM EXTRACT REPORTS", "^IBE(351.7,", List.copyOf(list));
  }

  private static void addFields_351_701_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATA VARIABLE", "dataVariable", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REPORT", "report", "POINTER", "0", "3", "351.7", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_351_701() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_351_701_0(list);
    return new FileManDD.FileSchema("351.701", "IB DM EXTRACT DATA ELEMENTS", "^IBE(351.701,", List.copyOf(list));
  }

  private static void addFields_351_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONTH/YEAR", "monthYear", "DATE_FM", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("1:ON STANDBY", "2:STARTED", "3:COMPLETED"), true));
    list.add(new FileManDD.FieldSpec(".03", "START RUN DATE", "startRunDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "END RUN DATE", "endRunDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EXTRACT MESSAGE SENT?", "extractMessageSent", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "MESSAGE NUMBER", "messageNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_351_71_0(list);
    return new FileManDD.FileSchema("351.71", "IB DM EXTRACT DATA", "^IBE(351.71,", List.copyOf(list));
  }

  private static void addFields_351_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLERK NAME", "clerkName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRODUCTIVITY REPORT ONLY?", "productivityReportOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".03", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ASSIGNMENT", "assignment", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_351_73_0(list);
    return new FileManDD.FileSchema("351.73", "IB DM WORKLOAD PARAMETERS", "^IBE(351.73,", List.copyOf(list));
  }

  private static void addFields_351_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY CLOCK NUMBER", "facilityClockNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CLOCK BEGIN DATE", "clockBeginDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CLOCK EXPIRATION DATE", "clockExpirationDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("1:OPEN", "2:CLOSED", "3:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec(".06", "EXEMPT DAYS REMAINING", "exemptDaysRemaining", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "CURRENT EVENTS DATE", "currentEventsDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXEMPT DAY NUMBER", "exemptDayNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "4", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.02", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "4", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.03", "USER LAST UPDATING", "userLastUpdating", "POINTER", "4", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "4", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_351_81_0(list);
    return new FileManDD.FileSchema("351.81", "LTC COPAY CLOCK", "^IBA(351.81,", List.copyOf(list));
  }

  private static void addFields_351_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SITE", "site", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VISIT DATE", "visitDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:FREE", "2:BILLED", "3:REMOVED", "4:VISIT ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL NUMBER", "billNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "REASON", "reason", "SET_OF_CODES", "0", "6", "", List.of("1:SC/SA", "2:MISSION Act", "3:Entered in Error", "4:Duplicate Visit", "5:No Copay Added", "6:FRM Override"), false));
    list.add(new FileManDD.FieldSpec(".07", "UNIQUE ID", "uniqueId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ELIGIBILITY GROUP", "eligibilityGroup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "UPDATED", "updated", "SET_OF_CODES", "1", "1", "", List.of("0:EXISTING", "1:NEW OR UPDATED"), false));
    list.add(new FileManDD.FieldSpec("2.01", "PULL REQ", "pullReq", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "EXCEPTIONS?", "exceptions", "SET_OF_CODES", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "EXCEPTION REASON", "exceptionReason", "SET_OF_CODES", "3", "2", "", List.of("E:Eligibility Discrepancy", "N:No Free Visits"), false));
    list.add(new FileManDD.FieldSpec("3.03", "EXCEPTION SITE", "exceptionSite", "POINTER", "3", "3", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_351_82_0(list);
    return new FileManDD.FileSchema("351.82", "IB UC VISIT TRACKING", "^IBUC(351.82,", List.copyOf(list));
  }

  private static void addFields_351_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SITE", "site", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VISIT DATE", "visitDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:FREE", "2:BILLED", "3:REMOVED", "4:VISIT ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL NUMBER", "billNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "REASON", "reason", "SET_OF_CODES", "0", "6", "", List.of("1:SC/SA", "2:CLELAND-DOLE ACT", "3:ENTERED IN ERROR", "4:DUPLICATE VISIT", "5:NO COPAY ADDED", "6:FRM OVERRIDE"), false));
    list.add(new FileManDD.FieldSpec(".07", "UNIQUE ID", "uniqueId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "INTEGRATED BILLING ACTION", "integratedBillingAction", "POINTER", "0", "8", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "UPDATED", "updated", "SET_OF_CODES", "1", "1", "", List.of("0:EXISTING", "1:NEW OR UPDATED"), false));
    list.add(new FileManDD.FieldSpec("3.01", "EXCEPTIONS?", "exceptions", "SET_OF_CODES", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "EXCEPTION REASON", "exceptionReason", "SET_OF_CODES", "3", "2", "", List.of("N:NO FREE VISITS"), false));
    list.add(new FileManDD.FieldSpec("3.03", "EXCEPTION SITE", "exceptionSite", "POINTER", "3", "3", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_351_83_0(list);
    return new FileManDD.FileSchema("351.83", "IB MH VISIT TRACKING", "^IBMH(351.83,", List.copyOf(list));
  }

  private static void addFields_351_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLAIM", "claim", "POINTER", "0", "1", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "POINTER", "0", "2", "351.91", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LAST SENT TO CLAIMSMANAGER", "lastSentToClaimsmanager", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TIMES SENT TO CLAIMSMANAGER", "timesSentToClaimsmanager", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SENT BY", "sentBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ENTERED BY", "enteredBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "OVERRIDDEN?", "overridden", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "OVERRIDDEN BY", "overriddenBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ASSIGNED TO", "assignedTo", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COMMENT DATE/TIME", "commentDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "COMMENT ENTERED BY", "commentEnteredBy", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECEIVED BY CLAIMSMANAGER", "receivedByClaimsmanager", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "ERROR CODE", "errorCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COMMENTS", "comments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "PATIENT ID", "patientId", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "PT LAST NAME", "ptLastName", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PT MIDDLE NAME", "ptMiddleName", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "PT FIRST NAME", "ptFirstName", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "PT DOB", "ptDob", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "PT GENDER", "ptGender", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "ENTRY DATE/TIME", "entryDateTime", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "REF PHYS ID", "refPhysId", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "REF PHYS LAST NAME", "refPhysLastName", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "REF PHYS MIDDLE NAME", "refPhysMiddleName", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "REF PHYS FIRST NAME", "refPhysFirstName", "STRING", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "REF PHYS TITLE", "refPhysTitle", "STRING", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "REF PHYS DEPT", "refPhysDept", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "REF PHYS SPEC", "refPhysSpec", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "REF PHYS DEGREE ID", "refPhysDegreeId", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "REF PHYS UPIN", "refPhysUpin", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "LINE SEGMENT", "lineSegment", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_351_9_0(list);
    return new FileManDD.FileSchema("351.9", "CLAIMSMANAGER BILLS", "^IBA(351.9,", List.copyOf(list));
  }

  private static void addFields_351_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_351_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_351_91_0(list);
    return new FileManDD.FileSchema("351.91", "CLAIMSMANAGER STATUS", "^IBA(351.91,", List.copyOf(list));
  }

  private static void addFields_352_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "APPOINTMENT TYPE", "appointmentType", "POINTER", "0", "2", "409.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "IGNORE MEANS TEST", "ignoreMeansTest", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ON INSURANCE REPORT", "printOnInsuranceReport", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY ON INPUT SCREEN", "displayOnInputScreen", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_352_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_352_1_0(list);
    return new FileManDD.FileSchema("352.1", "BILLABLE APPOINTMENT TYPE", "^IBE(352.1,", List.copyOf(list));
  }

  private static void addFields_352_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPOSITION", "disposition", "POINTER", "0", "1", "37", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IGNORE MEANS TEST BILLING?", "ignoreMeansTestBilling", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_352_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_352_2_0(list);
    return new FileManDD.FileSchema("352.2", "NON-BILLABLE DISPOSITIONS", "^IBE(352.2,", List.copyOf(list));
  }

  private static void addFields_352_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC STOP CODE", "clinicStopCode", "POINTER", "0", "1", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IGNORE MEANS TEST BILLING?", "ignoreMeansTestBilling", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("1:MEANS TEST", "2:THIRD PARTY"), true));
    list.add(new FileManDD.FieldSpec(".05", "THIRD PARTY NON-BILLABLE", "thirdPartyNonBillable", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "THIRD PARTY AUTO BILL", "thirdPartyAutoBill", "SET_OF_CODES", "0", "6", "", List.of("1:NO", "0:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_352_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_352_3_0(list);
    return new FileManDD.FileSchema("352.3", "NON-BILLABLE CLINIC STOP CODES", "^IBE(352.3,", List.copyOf(list));
  }

  private static void addFields_352_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IGNORE MEANS TEST BILLING?", "ignoreMeansTestBilling", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("1:MEANS TEST", "2:THIRD PARTY"), true));
    list.add(new FileManDD.FieldSpec(".05", "THIRD PARTY NON-BILLABLE", "thirdPartyNonBillable", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "THIRD PARTY AUTO BILL", "thirdPartyAutoBill", "SET_OF_CODES", "0", "6", "", List.of("1:NO", "0:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_352_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_352_4_0(list);
    return new FileManDD.FileSchema("352.4", "NON-BILLABLE CLINICS", "^IBE(352.4,", List.copyOf(list));
  }

  private static void addFields_352_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC STOP CODE", "clinicStopCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "BILLABLE TYPE", "billableType", "SET_OF_CODES", "0", "3", "", List.of("0:NON-BILLABLE", "1:BASIC CARE", "2:SPECIALTY CARE"), true));
    list.add(new FileManDD.FieldSpec(".04", "DESCRIPTION", "description", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OVERRIDE FLAG", "overrideFlag", "SET_OF_CODES", "0", "5", "", List.of("1:OVERRIDE"), false));
  }

  private static FileManDD.FileSchema buildSchema_352_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_352_5_0(list);
    return new FileManDD.FileSchema("352.5", "IB CLINIC STOP CODE BILLABLE TYPES", "^IBE(352.5,", List.copyOf(list));
  }

  private static void addFields_353_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT PRINTER (BILLING)", "defaultPrinterBilling", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FOLLOW-UP PRINTER (A/R)", "followUpPrinterAR", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ROUTINE", "routine", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "BASE FILE", "baseFile", "POINTER", "2", "1", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "FORMAT TYPE", "formatType", "SET_OF_CODES", "2", "2", "", List.of("P:PRINTED FORM", "T:TRANSMITTED FORM", "S:BILLING SCREEN"), false));
    list.add(new FileManDD.FieldSpec("2.03", "FORM LENGTH", "formLength", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "NATIONAL FORM", "nationalForm", "SET_OF_CODES", "2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.05", "PARENT FORM", "parentForm", "POINTER", "2", "5", "353", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "SHORT DESCRIPTION", "shortDescription", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "FIELD DELIMITER", "fieldDelimiter", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PRINT FORM NAME", "printFormName", "POINTER", "2", "8", "353", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "LOCAL BILLING SCREEN", "localBillingScreen", "POINTER", "2", "9", "353", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ENTRY PRE-PROCESSOR", "entryPreProcessor", "STRING", "PRE", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ENTRY POST-PROCESSOR", "entryPostProcessor", "STRING", "POST", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "OUTPUT CODE", "outputCode", "STRING", "OUT", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "EXTRACT CODE", "extractCode", "STRING", "EXT", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "FORM PRE-PROCESSOR", "formPreProcessor", "STRING", "FPRE", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "FORM POST-PROCESSOR", "formPostProcessor", "STRING", "FPOST", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_353() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_353_0(list);
    return new FileManDD.FileSchema("353", "BILL FORM TYPE", "^IBE(353,", List.copyOf(list));
  }

  private static void addFields_353_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_353_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_353_1_0(list);
    return new FileManDD.FileSchema("353.1", "PLACE OF SERVICE", "^IBE(353.1,", List.copyOf(list));
  }

  private static void addFields_353_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_353_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_353_2_0(list);
    return new FileManDD.FileSchema("353.2", "TYPE OF SERVICE", "^IBE(353.2,", List.copyOf(list));
  }

  private static void addFields_353_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ATTACHMENT REPORT TYPE CODE", "attachmentReportTypeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ATTACHMENT REPORT TYPE NAME", "attachmentReportTypeName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_353_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_353_3_0(list);
    return new FileManDD.FileSchema("353.3", "IB ATTACHMENT REPORT TYPE", "^IBE(353.3,", List.copyOf(list));
  }

  private static void addFields_353_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REASON", "reason", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_353_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_353_4_0(list);
    return new FileManDD.FileSchema("353.4", "TRANSPORT REASON CODE", "^IBE(353.4,", List.copyOf(list));
  }

  private static void addFields_353_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CONDITION", "condition", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_353_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_353_5_0(list);
    return new FileManDD.FileSchema("353.5", "AMBULANCE CONDITION INDICATORS", "^IBE(353.5,", List.copyOf(list));
  }

  private static void addFields_354_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "COPAY EXEMPTION STATUS DATE", "copayExemptionStatusDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COPAY INCOME EXEMPTION STATUS", "copayIncomeExemptionStatus", "SET_OF_CODES", "0", "4", "", List.of("1:EXEMPT", "0:NON-EXEMPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "COPAY EXEMPTION REASON", "copayExemptionReason", "POINTER", "0", "5", "354.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "EVER HAD IVM INSURANCE?", "everHadIvmInsurance", "SET_OF_CODES", "IVM", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("60", "NO COVERAGE VERIFICATION DATE", "noCoverageVerificationDate", "DATE_FM", "60", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_354_0(list);
    return new FileManDD.FileSchema("354", "BILLING PATIENT", "^IBA(354,", List.copyOf(list));
  }

  private static void addFields_354_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "354", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:COPAY INCOME EXEMPTION"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:EXEMPT", "0:NON-EXEMPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "EXEMPTION REASON", "exemptionReason", "POINTER", "0", "5", "354.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "HOW ADDED", "howAdded", "SET_OF_CODES", "0", "6", "", List.of("1:SYSTEM", "2:MANUAL"), false));
    list.add(new FileManDD.FieldSpec(".07", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME ADDED", "dateTimeAdded", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ALERT", "alert", "POINTER", "0", "9", "354.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "0", "10", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".11", "ELECTRONIC SIGNATURE", "electronicSignature", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SECOND ELECTRONIC SIGNATURE", "secondElectronicSignature", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "RETRO CANCEL BILLS START DATE", "retroCancelBillsStartDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RETRO CANCEL BILLS END DATE", "retroCancelBillsEndDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIOR YEAR THRESHOLDS", "priorYearThresholds", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REMINDER LETTER DATE", "reminderLetterDate", "DATE_FM", "0", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_354_1_0(list);
    return new FileManDD.FileSchema("354.1", "BILLING EXEMPTIONS", "^IBA(354.1,", List.copyOf(list));
  }

  private static void addFields_354_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LONG NAME", "longName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:COPAY INCOME EXEMPTION"), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("0:NON-EXEMPT", "1:EXEMPT"), false));
    list.add(new FileManDD.FieldSpec(".05", "CODE", "code", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ACTIVE", "active", "SET_OF_CODES", "10", "1", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_354_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_354_2_0(list);
    return new FileManDD.FileSchema("354.2", "EXEMPTION REASON", "^IBE(354.2,", List.copyOf(list));
  }

  private static void addFields_354_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:BASIC PENSION", "2:PENSION PLUS A&A"), true));
    list.add(new FileManDD.FieldSpec(".03", "BASE RATE FOR VETERAN", "baseRateForVeteran", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BASE RATE WITH 1 DEPENDENT", "baseRateWith1Dependent", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BASE RATE WITH 2 DEPENDENTS", "baseRateWith2Dependents", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BASE RATE WITH 3 DEPENDENTS", "baseRateWith3Dependents", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "BASE RATE WITH 4 DEPENDENTS", "baseRateWith4Dependents", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BASE RATE WITH 5 DEPENDENTS", "baseRateWith5Dependents", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BASE RATE WITH 6 DEPENDENTS", "baseRateWith6Dependents", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "BASE RATE WITH 7 DEPENDENTS", "baseRateWith7Dependents", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BASE RATE WITH 8 DEPENDENTS", "baseRateWith8Dependents", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ADDITIONAL DEPENDENT AMOUNT", "additionalDependentAmount", "NUMBER", "0", "12", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_354_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_354_3_0(list);
    return new FileManDD.FileSchema("354.3", "BILLING THRESHOLDS", "^IBE(354.3,", List.copyOf(list));
  }

  private static void addFields_354_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILLING ALERT", "billingAlert", "POINTER", "0", "1", "354.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME OF ALERT", "dateTimeOfAlert", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RESOLVED BY", "resolvedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "WHEN RESOLVED", "whenResolved", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_354_4_0(list);
    return new FileManDD.FileSchema("354.4", "BILLING ALERTS", "^IBA(354.4,", List.copyOf(list));
  }

  private static void addFields_354_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PACKAGE ID", "packageId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE TEXT", "messageText", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACTION FLAG", "actionFlag", "SET_OF_CODES", "0", "5", "", List.of("I:INFORMATION ONLY", "R:RUN ROUTINE"), false));
    list.add(new FileManDD.FieldSpec(".06", "ENTRY POINT", "entryPoint", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ROUTINE NAME", "routineName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT GROUPS", "recipientGroups", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCESSING FLAG", "processingFlag", "SET_OF_CODES", "3", "1", "", List.of("D:DISABLED", "E:ENABLED", "M:MANDATORY"), false));
    list.add(new FileManDD.FieldSpec("200", "RECIPIENT USERS", "recipientUsers", "MULTIPLE", "200", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_354_5_0(list);
    return new FileManDD.FileSchema("354.5", "BILLING ALERT DEFINITION", "^IBE(354.5,", List.copyOf(list));
  }

  private static void addFields_354_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LONG NAME", "longName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:INITIAL EXEMPTION", "2:INCOME TEST REMINDER"), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING ADDRESS LINE", "startingAddressLine", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LETTER DEVICE", "letterDevice", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "JOB SCHEDULE", "jobSchedule", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REPRINT DATE", "reprintDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EXCLUDE DOM PATIENTS", "excludeDomPatients", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "MAIN BODY", "mainBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HEADER", "header", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_354_6_0(list);
    return new FileManDD.FileSchema("354.6", "IB FORM LETTER", "^IBE(354.6,", List.copyOf(list));
  }

  private static void addFields_354_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MONTH/YEAR", "monthYear", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_354_7_0(list);
    return new FileManDD.FileSchema("354.7", "IB PATIENT COPAY ACCOUNT", "^IBAM(354.7,", List.copyOf(list));
  }

  private static void addFields_354_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "354.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANS EFFECTIVE DATE", "transEffectiveDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "IB ACTION POINTER", "ibActionPointer", "POINTER", "0", "4", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("P:PENDING TRANSMISSION", "C:COMPLETE", "Y:CANCELLED PENDING TRANSMISSION", "X:CANCELLED COMPLETE"), true));
    list.add(new FileManDD.FieldSpec(".06", "RESULTING FROM", "resultingFrom", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "UNITS", "units", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TOTAL CHARGE", "totalCharge", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PARENT TRANSACTION ENTRY", "parentTransactionEntry", "POINTER", "0", "10", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BILLED AMOUNT", "billedAmount", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "NON-BILLABLE AMOUNT", "nonBillableAmount", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INSTITUTION", "institution", "POINTER", "0", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "USER LAST UPDATING", "userLastUpdating", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ACTION TYPE", "actionType", "POINTER", "0", "18", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "CANCELLATION REASON", "cancellationReason", "POINTER", "0", "19", "350.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "COPAYMENT TIER", "copaymentTier", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSMISSION RECORD", "transmissionRecord", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_354_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_354_71_0(list);
    return new FileManDD.FileSchema("354.71", "IB COPAY TRANSACTIONS", "^IBAM(354.71,", List.copyOf(list));
  }

  private static void addFields_354_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRIORITY LEVEL", "priorityLevel", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MONTHLY CAP AMOUNT", "monthlyCapAmount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "YEARLY CAP AMOUNT", "yearlyCapAmount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TERMINATION DATE", "terminationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "YEAR BASIS", "yearBasis", "SET_OF_CODES", "0", "6", "", List.of("C:CALENDAR YEAR", "F:FISCAL YEAR"), false));
  }

  private static FileManDD.FileSchema buildSchema_354_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_354_75_0(list);
    return new FileManDD.FileSchema("354.75", "IB COPAY CAPS", "^IBAM(354.75,", List.copyOf(list));
  }

  private static void addFields_355_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAJOR CATEGORY", "majorCategory", "SET_OF_CODES", "0", "3", "", List.of("1:MAJOR MEDICAL", "2:DENTAL", "3:HMO", "4:PPO", "5:MEDICARE", "6:MEDICAIDE", "7:CHAMPUS", "8:WORKMANS COMP", "9:INDEMNITY", "10:PRESCRIPTION", "11:MEDICARE SUPPLEMENTAL", "12:ALL OTHER"), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "MASTER TYPE OF PLAN", "masterTypeOfPlan", "POINTER", "0", "5", "355.99", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_355_1_0(list);
    return new FileManDD.FileSchema("355.1", "TYPE OF PLAN", "^IBE(355.1,", List.copyOf(list));
  }

  private static void addFields_355_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IB BUFFER ACRONYM", "ibBufferAcronym", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_12_0(list);
    return new FileManDD.FileSchema("355.12", "SOURCE OF INFORMATION", "^IBE(355.12,", List.copyOf(list));
  }

  private static void addFields_355_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VALUE", "value", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_355_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_355_13_0(list);
    return new FileManDD.FileSchema("355.13", "INSURANCE FILING TIME FRAME", "^IBE(355.13,", List.copyOf(list));
  }

  private static void addFields_355_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_2_0(list);
    return new FileManDD.FileSchema("355.2", "TYPE OF INSURANCE COVERAGE", "^IBE(355.2,", List.copyOf(list));
  }

  private static void addFields_355_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IS THIS A GROUP POLICY?", "isThisAGroupPolicy", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "*GROUP NAME", "groupName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "*GROUP NUMBER", "groupNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "IS UTILIZATION REVIEW REQUIRED", "isUtilizationReviewRequired", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "IS PRE-CERTIFICATION REQUIRED?", "isPreCertificationRequired", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "EXCLUDE PRE-EXISTING CONDITION", "excludePreExistingCondition", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "BENEFITS ASSIGNABLE?", "benefitsAssignable", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "TYPE OF PLAN", "typeOfPlan", "POINTER", "0", "9", "355.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "INDIVIDUAL POLICY PATIENT", "individualPolicyPatient", "POINTER", "0", "10", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INACTIVE", "inactive", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "AMBULATORY CARE CERTIFICATION", "ambulatoryCareCertification", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "PLAN FILING TIME FRAME", "planFilingTimeFrame", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PLAN CATEGORY", "planCategory", "SET_OF_CODES", "0", "14", "", List.of("A:MEDICARE PART A", "B:MEDICARE PART B", "C:MEDICARE OTHER"), false));
    list.add(new FileManDD.FieldSpec(".15", "ELECTRONIC PLAN TYPE", "electronicPlanType", "SET_OF_CODES", "0", "15", "", List.of("16:HMO MEDICARE", "MX:MEDICARE A or B", "TV:TITLE V", "MC:MEDICAID", "BL:BC/BS", "CH:TRICARE", "15:INDEMNITY", "CI:COMMERCIAL", "HM:HMO", "DS:DISABILITY", "12:PPO", "13:POS"), false));
    list.add(new FileManDD.FieldSpec(".16", "PLAN STANDARD FTF", "planStandardFtf", "POINTER", "0", "16", "355.13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PLAN STANDARD FTF VALUE", "planStandardFtfValue", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST VERIFIED", "dateLastVerified", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "VERIFIED BY", "verifiedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "DATE LAST MATCHED", "dateLastMatched", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "LAST MATCHED BY", "lastMatchedBy", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "GROUP NAME", "groupName2", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "GROUP NUMBER", "groupNumber2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "DELETE REASON", "deleteReason", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "PLAN ID", "planId", "POINTER", "6", "1", "366.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "BANKING IDENTIFICATION NUMBER", "bankingIdentificationNumber", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "PROCESSOR CONTROL NUMBER (PCN)", "processorControlNumberPcn", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMMENTS", "comments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_355_3_0(list);
    return new FileManDD.FileSchema("355.3", "GROUP INSURANCE PLAN", "^IBA(355.3,", List.copyOf(list));
  }

  private static void addFields_355_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RIDER", "rider", "POINTER", "0", "3", "355.6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_31_0(list);
    return new FileManDD.FileSchema("355.31", "PLAN LIMITATION CATEGORY", "^IBE(355.31,", List.copyOf(list));
  }

  private static void addFields_355_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PLAN", "plan", "POINTER", "0", "1", "355.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COVERAGE CATEGORY", "coverageCategory", "POINTER", "0", "2", "355.31", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COVERAGE STATUS", "coverageStatus", "SET_OF_CODES", "0", "4", "", List.of("0:NOT COVERED", "1:COVERED", "2:CONDITIONAL COVERAGE"), true));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LIMITATION COMMENT", "limitationComment", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_355_32_0(list);
    return new FileManDD.FileSchema("355.32", "PLAN COVERAGE LIMITATIONS", "^IBA(355.32,", List.copyOf(list));
  }

  private static void addFields_355_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTERED BY", "enteredBy", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE OF INFORMATION", "sourceOfInformation", "POINTER", "0", "3", "355.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("E:ENTERED", "A:ACCEPTED", "R:REJECTED"), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROCESSED BY", "processedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NEW COMPANY", "newCompany", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "NEW GROUP/PLAN", "newGroupPlan", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "NEW POLICY", "newPolicy", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE VERIFIED", "dateVerified", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "VERIFIED BY", "verifiedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "IIV STATUS", "iivStatus", "POINTER", "0", "12", "365.15", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "OVERRIDE FRESHNESS FLAG", "overrideFreshnessFlag", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "REMOTE LOCATION", "remoteLocation", "POINTER", "0", "14", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "IIV PROCESSED DATE", "iivProcessedDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REAL TIME VERIFICATION", "realTimeVerification", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".17", "BPS RESPONSE", "bpsResponse", "POINTER", "0", "17", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "SERVICE DATE", "serviceDate", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "ASSOCIATED IMAGE", "associatedImage", "SET_OF_CODES", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "INSURANCE COMPANY NAME", "insuranceCompanyName", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "PHONE NUMBER", "phoneNumber", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "PRECERTIFICATION PHONE NUMBER", "precertificationPhoneNumber", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.05", "REIMBURSE?", "reimburse", "SET_OF_CODES", "20", "5", "", List.of("Y:WILL REIMBURSE", "*:WILL REIMBURSE IF TREATED UNDER VAR 6046(C) OR VAR 6060.2(A)", "**:DEPENDS ON POLICY, CHECK WITH COMPANY", "N:WILL NOT REIMBURSE"), false));
    list.add(new FileManDD.FieldSpec("21.01", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.02", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", "21", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.03", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", "21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.04", "CITY", "city", "STRING", "21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.05", "STATE", "state", "POINTER", "21", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.06", "ZIP CODE", "zipCode", "STRING", "21", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.01", "IS THIS A GROUP POLICY?", "isThisAGroupPolicy", "SET_OF_CODES", "40", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.02", "*GROUP NAME", "groupName", "STRING", "40", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.03", "*GROUP NUMBER", "groupNumber", "STRING", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.04", "UTILITZATION REVIEW REQUIRED", "utilitzationReviewRequired", "SET_OF_CODES", "40", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.05", "PRECERTIFICATION REQUIRED", "precertificationRequired", "SET_OF_CODES", "40", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.06", "AMBULATORY CARE CERTIFICATION", "ambulatoryCareCertification", "SET_OF_CODES", "40", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.07", "EXCLUDE PREEXISTING CONDITION", "excludePreexistingCondition", "SET_OF_CODES", "40", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.08", "BENEFITS ASSIGNABLE", "benefitsAssignable", "SET_OF_CODES", "40", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.09", "TYPE OF PLAN", "typeOfPlan", "POINTER", "40", "9", "355.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.1", "BANKING IDENTIFICATION NUMBER", "bankingIdentificationNumber", "STRING", "40", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.11", "PROCESSOR CONTROL NUMBER (PCN)", "processorControlNumberPcn", "STRING", "40", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "PATIENT NAME", "patientName", "POINTER", "60", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "60", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.03", "EXPIRATION DATE", "expirationDate", "DATE_FM", "60", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.04", "*SUBSCRIBER ID", "subscriberId", "STRING", "60", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.05", "WHOSE INSURANCE", "whoseInsurance", "SET_OF_CODES", "60", "5", "", List.of("v:VETERAN", "s:SPOUSE", "o:OTHER", "p:PATIENT"), false));
    list.add(new FileManDD.FieldSpec("60.06", "PT. RELATIONSHIP TO INSURED", "ptRelationshipToInsured", "SET_OF_CODES", "60", "6", "", List.of("01:PATIENT", "02:SPOUSE", "03:NATURAL CHILD", "08:EMPLOYEE", "09:DO NOT USE", "11:ORGAN DONOR", "15:INJURED PLANTIFF", "18:DO NOT USE", "32:MOTHER", "33:FATHER", "34:SIGNIFICANT OTHER", "35:LIFE PARTNER"), false));
    list.add(new FileManDD.FieldSpec("60.07", "*NAME OF INSURED", "nameOfInsured", "STRING", "60", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.08", "INSURED'S DOB", "insuredSDob", "DATE_FM", "60", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.09", "INSURED'S SSN", "insuredSSsn", "STRING", "60", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "PRIMARY CARE PROVIDER", "primaryCareProvider", "STRING", "60", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.11", "PRIMARY PROVIDER PHONE", "primaryProviderPhone", "STRING", "60", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.12", "COORDINATION OF BENEFITS", "coordinationOfBenefits", "SET_OF_CODES", "60", "12", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("60.13", "INSURED'S SEX", "insuredSSex", "SET_OF_CODES", "60", "13", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("60.14", "PT. RELATIONSHIP - HIPAA", "ptRelationshipHipaa", "SET_OF_CODES", "60", "14", "", List.of("01:SPOUSE", "18:SELF", "19:CHILD", "20:EMPLOYEE", "29:SIGNIFICANT OTHER", "32:MOTHER", "33:FATHER", "39:ORGAN DONOR", "41:INJURED PLAINTIFF", "53:LIFE PARTNER", "G8:OTHER RELATIONSHIP"), false));
    list.add(new FileManDD.FieldSpec("60.15", "PHARMACY RELATIONSHIP CODE", "pharmacyRelationshipCode", "POINTER", "60", "15", "9002313.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.16", "PHARMACY PERSON CODE", "pharmacyPersonCode", "STRING", "60", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.01", "ESGHP?", "esghp", "SET_OF_CODES", "61", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("61.02", "SPONSORING EMPLOYER NAME", "sponsoringEmployerName", "STRING", "61", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.03", "EMPLOYMENT STATUS", "employmentStatus", "SET_OF_CODES", "61", "3", "", List.of("1:FULL TIME", "2:PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLOYED", "5:RETIRED", "6:ACTIVE MILITARY", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("61.04", "RETIREMENT DATE", "retirementDate", "DATE_FM", "61", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.05", "SEND BILL TO EMPLOYER", "sendBillToEmployer", "SET_OF_CODES", "61", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("61.06", "EMPLOYER CLAIMS STREET LINE 1", "employerClaimsStreetLine1", "STRING", "61", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.07", "EMPLOYER CLAIMS STREET LINE 2", "employerClaimsStreetLine2", "STRING", "61", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.08", "EMPLOYER CLAIMS STREET LINE 3", "employerClaimsStreetLine3", "STRING", "61", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.09", "EMPLOYER CLAIMS CITY", "employerClaimsCity", "STRING", "61", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.1", "EMPLOYER CLAIMS STATE", "employerClaimsState", "POINTER", "61", "10", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.11", "EMPLOYER CLAIMS ZIP CODE", "employerClaimsZipCode", "STRING", "61", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.12", "EMPLOYER CLAIMS PHONE NUMBER", "employerClaimsPhoneNumber", "STRING", "61", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "PATIENT ID", "patientId", "STRING", "62", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "SUBSCRIBER ADDRESS LINE 1", "subscriberAddressLine1", "STRING", "62", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "SUBSCRIBER ADDRESS LINE 2", "subscriberAddressLine2", "STRING", "62", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "SUBSCRIBER ADDRESS CITY", "subscriberAddressCity", "STRING", "62", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "SUBSCRIBER ADDRESS STATE", "subscriberAddressState", "POINTER", "62", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "SUBSCRIBER ADDRESS ZIP", "subscriberAddressZip", "STRING", "62", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "SUBSCRIBER ADDRESS COUNTRY", "subscriberAddressCountry", "STRING", "62", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.08", "SUBSCRIBER ADDRESS SUBDIVISION", "subscriberAddressSubdivision", "STRING", "62", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.09", "SUBSCRIBER PHONE", "subscriberPhone", "STRING", "62", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.01", "INQ SERVICE TYPE CODE 1", "inqServiceTypeCode1", "POINTER", "80", "1", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.02", "INQ SERVICE TYPE CODE 2", "inqServiceTypeCode2", "POINTER", "80", "2", "365.013", List.of(), false));
  }

  private static void addFields_355_33_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("80.03", "INQ SERVICE TYPE CODE 3", "inqServiceTypeCode3", "POINTER", "80", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.04", "INQ SERVICE TYPE CODE 4", "inqServiceTypeCode4", "POINTER", "80", "4", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.05", "INQ SERVICE TYPE CODE 5", "inqServiceTypeCode5", "POINTER", "80", "5", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.06", "INQ SERVICE TYPE CODE 6", "inqServiceTypeCode6", "POINTER", "80", "6", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.07", "INQ SERVICE TYPE CODE 7", "inqServiceTypeCode7", "POINTER", "80", "7", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.08", "INQ SERVICE TYPE CODE 8", "inqServiceTypeCode8", "POINTER", "80", "8", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.09", "INQ SERVICE TYPE CODE 9", "inqServiceTypeCode9", "POINTER", "80", "9", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.1", "INQ SERVICE TYPE CODE 10", "inqServiceTypeCode10", "POINTER", "80", "10", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.11", "INQ SERVICE TYPE CODE 11", "inqServiceTypeCode11", "POINTER", "80", "11", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.12", "INQ SERVICE TYPE CODE 12", "inqServiceTypeCode12", "POINTER", "80", "12", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.13", "INQ SERVICE TYPE CODE 13", "inqServiceTypeCode13", "POINTER", "80", "13", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.14", "INQ SERVICE TYPE CODE 14", "inqServiceTypeCode14", "POINTER", "80", "14", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.15", "INQ SERVICE TYPE CODE 15", "inqServiceTypeCode15", "POINTER", "80", "15", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.16", "INQ SERVICE TYPE CODE 16", "inqServiceTypeCode16", "POINTER", "80", "16", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.17", "INQ SERVICE TYPE CODE 17", "inqServiceTypeCode17", "POINTER", "80", "17", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.18", "INQ SERVICE TYPE CODE 18", "inqServiceTypeCode18", "POINTER", "80", "18", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.19", "INQ SERVICE TYPE CODE 19", "inqServiceTypeCode19", "POINTER", "80", "19", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.2", "INQ SERVICE TYPE CODE 20", "inqServiceTypeCode20", "POINTER", "80", "20", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.01", "GROUP NAME", "groupName2", "STRING", "90", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.02", "GROUP NUMBER", "groupNumber2", "STRING", "90", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.03", "SUBSCRIBER ID", "subscriberId2", "STRING", "90", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.01", "NAME OF INSURED", "nameOfInsured2", "STRING", "91", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(102);
    addFields_355_33_0(list);
    addFields_355_33_1(list);
    return new FileManDD.FileSchema("355.33", "INSURANCE VERIFICATION PROCESSOR", "^IBA(355.33,", List.copyOf(list));
  }

  private static void addFields_355_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONTH", "month", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NUMBER OF QUERIES", "numberOfQueries", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUCCESSFUL INSURANCE QUERIES", "successfulInsuranceQueries", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_34_0(list);
    return new FileManDD.FileSchema("355.34", "INSURANCE REMOTE QUERY RESULTS", "^IBA(355.34,", List.copyOf(list));
  }

  private static void addFields_355_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXTRACT FILE TYPE", "extractFileType", "SET_OF_CODES", "0", "1", "", List.of("NOINSUR:NOINSUR", "ENHNOIN:ENHNOIN", "NORXINS:NORXINS", "NONVERINS:NONVERINS"), false));
    list.add(new FileManDD.FieldSpec(".02", "PROCESS DATE/TIME", "processDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGES", "messages", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY LOG", "activityLog", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_355_35_0(list);
    return new FileManDD.FileSchema("355.35", "HMS EXTRACT FILE STATUS", "^IBA(355.35,", List.copyOf(list));
  }

  private static void addFields_355_351_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NAME", "fileName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CREATION DATE/TIME", "creationDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGES", "messages", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY LOG", "activityLog", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_351() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_355_351_0(list);
    return new FileManDD.FileSchema("355.351", "HMS RESULT FILE STATUS", "^IBA(355.351,", List.copyOf(list));
  }

  private static void addFields_355_36_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF PROCESSING", "typeOfProcessing", "SET_OF_CODES", "0", "2", "", List.of("1:No Touch to No Touch", "2:No Touch to Human", "3:Human to No Touch", "4:Human to Human"), false));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE OF INFORMATION", "sourceOfInformation", "POINTER", "0", "3", "355.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EIV AUTO-UPDATE", "eivAutoUpdate", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "EIV INQUIRY", "eivInquiry", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EIV RESPONSE", "eivResponse", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "BUFFER", "buffer", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "WHICH EXTRACT", "whichExtract", "SET_OF_CODES", "0", "8", "", List.of("1:BUFFER", "2:APPT", "4:EICD", "5:REQUEST ELECTRONIC", "6:ICB/VISTA", "7:MBI"), false));
    list.add(new FileManDD.FieldSpec(".09", "EIV AUTO-LOAD", "eivAutoLoad", "SET_OF_CODES", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_36() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_355_36_0(list);
    return new FileManDD.FileSchema("355.36", "CREATION TO PROCESSING TRACKING", "^IBA(355.36,", List.copyOf(list));
  }

  private static void addFields_355_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BENEFIT YEAR BEGINNING ON", "benefitYearBeginningOn", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HEALTH INSURANCE POLICY", "healthInsurancePolicy", "POINTER", "0", "2", "355.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAX. OUT OF POCKET", "maxOutOfPocket", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "AMBULANCE COVERAGE (%)", "ambulanceCoverage", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST VERIFIED", "dateLastVerified", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "VERIFIED BY", "verifiedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST EDIT BY", "lastEditBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PERSON CONTACTED", "personContacted", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "COMMENTS", "comments", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "CONTACT'S PHONE NUMBER", "contactSPhoneNumber", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "ANNUAL DEDUCTIBLE (OPT)", "annualDeductibleOpt", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PER VISIT DEDUCTIBLE", "perVisitDeductible", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "OUTPATIENT LIFETIME MAXIMUM", "outpatientLifetimeMaximum", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "OUTPATIENT ANNUAL MAXIMUM", "outpatientAnnualMaximum", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "MH LIFETIME OUTPATIENT MAX.", "mhLifetimeOutpatientMax", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "MH ANNUAL OUTPATIENT MAX.", "mhAnnualOutpatientMax", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "DENTAL COVERAGE TYPE", "dentalCoverageType", "SET_OF_CODES", "2", "7", "", List.of("0:NONE", "1:PER VISIT AMOUNT", "2:PERCENTAGE AMOUNT"), false));
    list.add(new FileManDD.FieldSpec("2.08", "DENTAL COVERAGE $ OR %", "dentalCoverageOr", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "OUTPATIENT VISIT (%)", "outpatientVisit", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "EMERGENCY OUTPATIENT (%)", "emergencyOutpatient", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "MENTAL HEALTH OUTPATIENT (%)", "mentalHealthOutpatient", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "PRESCRIPTION (%)", "prescription", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "OUTPATIENT SURGERY (%)", "outpatientSurgery", "NUMBER", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.14", "MH OPT. MAX DAYS PER YEAR", "mhOptMaxDaysPerYear", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.15", "OUTPATIENT VISITS PER YEAR", "outpatientVisitsPerYear", "NUMBER", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "ADULT DAY HEALTH CARE", "adultDayHealthCare", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3.01", "HOME HEALTH CARE LEVEL", "homeHealthCareLevel", "SET_OF_CODES", "3", "1", "", List.of("0:NONE", "1:NURSES AIDE", "2:LPN", "3:RN", "4:THERAPIST/OTHER"), false));
    list.add(new FileManDD.FieldSpec("3.02", "HOME HEALTH VISITS PER YEAR", "homeHealthVisitsPerYear", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "HOME HEALTH MAX DAYS PER YEAR", "homeHealthMaxDaysPerYear", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "HOME HEALTH MED. EQUIPMENT (%)", "homeHealthMedEquipment", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "HOME HEALTH VISIT DEFINITION", "homeHealthVisitDefinition", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "OCCUPATIONAL THERAPY # VISITS", "occupationalTherapyVisits", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "PHYSICAL THERAPY # VISITS", "physicalTherapyVisits", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "SPEECH THERAPY # VISITS", "speechTherapyVisits", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "MEDICATION COUNSELING # VISITS", "medicationCounselingVisits", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "HOSPICE ANNUAL DEDUCTIBLE", "hospiceAnnualDeductible", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "HOSPICE INPATIENT ANNUAL MAX", "hospiceInpatientAnnualMax", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "HOSPICE INPT. LIFETIME MAX", "hospiceInptLifetimeMax", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "ROOM AND BOARD (%)", "roomAndBoard", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "OTHER INPATIENT CHARGES (%)", "otherInpatientCharges", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "IV INFUSION OPT.", "ivInfusionOpt", "SET_OF_CODES", "4", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.07", "IV INFUSION INPT.", "ivInfusionInpt", "SET_OF_CODES", "4", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.08", "IV ANTIBIOTICS OPT.", "ivAntibioticsOpt", "SET_OF_CODES", "4", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.09", "IV ANTIBIOTICS INPT.", "ivAntibioticsInpt", "SET_OF_CODES", "4", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.01", "ANNUAL DEDUCTIBLE (INPATIENT)", "annualDeductibleInpatient", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "PER ADMISSION DEDUCTIBLE", "perAdmissionDeductible", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "INPATIENT LIFETIME MAXIMUM", "inpatientLifetimeMaximum", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "INPATIENT ANNUAL MAXIMUM", "inpatientAnnualMaximum", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "MH LIFETIME INPATIENT MAXIMUM", "mhLifetimeInpatientMaximum", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.06", "MH ANNUAL INPATIENT MAXIMUM", "mhAnnualInpatientMaximum", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.07", "DRUG & ALCOHOL LIFETIME MAX", "drugAlcoholLifetimeMax", "NUMBER", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.08", "DRUG & ALCOHOL ANNUAL MAX", "drugAlcoholAnnualMax", "NUMBER", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.09", "ROOM AND BOARD (%)", "roomAndBoard2", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "NURSING HOME (%)", "nursingHome", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.11", "MENTAL HEALTH INPATIENT (%)", "mentalHealthInpatient", "NUMBER", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.12", "OTHER INPATIENT CHARGES (%)", "otherInpatientCharges2", "NUMBER", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.14", "MH INPT. MAX DAYS PER YEAR", "mhInptMaxDaysPerYear", "NUMBER", "5", "14", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(60);
    addFields_355_4_0(list);
    return new FileManDD.FileSchema("355.4", "ANNUAL BENEFITS", "^IBA(355.4,", List.copyOf(list));
  }

  private static void addFields_355_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "POLICY", "policy", "POINTER", "0", "1", "355.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BENEFIT YEAR BEGINNING ON", "benefitYearBeginningOn", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DEDUCTIBLE MET?", "deductibleMet", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "AMOUNT OF DEDUCTIBLE MET", "amountOfDeductibleMet", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEDUCTIBLE (INPT) MET?", "deductibleInptMet", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "AMOUNT OF DEDUCTIBLE (INP) MET", "amountOfDeductibleInpMet", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DEDUCTIBLE (OPT) MET?", "deductibleOptMet", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AMOUNT OF DEDUCTIBLE (OPT) MET", "amountOfDeductibleOptMet", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "AMT LIFETIME MAX USED (OPT)", "amtLifetimeMaxUsedOpt", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "MH DEDUCTIBLE (INP) MET?", "mhDeductibleInpMet", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "AMOUNT OF MH (INP) DED MET", "amountOfMhInpDedMet", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "MH DEDUCTIBLE (OPT) MET?", "mhDeductibleOptMet", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "AMOUNT OF MH (OPT) DED MET", "amountOfMhOptDedMet", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRE-EXISTING CONDITIONS", "preExistingConditions", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "COORDINATION OF BENEFITS DATA", "coordinationOfBenefitsData", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PATIENT POLICY POINTER", "patientPolicyPointer", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "AMT. MH LIFET. MAX USED (INPT)", "amtMhLifetMaxUsedInpt", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "AMT LIFETIME MAX USED (INPT)", "amtLifetimeMaxUsedInpt", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "AMT MH LIFET MAX USED (OPT)", "amtMhLifetMaxUsedOpt", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST VERIFIED", "dateLastVerified", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "VERIFIED BY", "verifiedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "EDITED BY", "editedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "PERSON CONTACTED", "personContacted", "STRING", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.08", "COMMENT - CLAIMS FILED", "commentClaimsFiled", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "CONTACT'S PHONE NUMBER", "contactSPhoneNumber", "STRING", "1", "9", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_355_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_355_5_0(list);
    return new FileManDD.FileSchema("355.5", "INSURANCE CLAIMS YEAR TO DATE", "^IBA(355.5,", List.copyOf(list));
  }

  private static void addFields_355_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "DESCRIPTION", "description", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_355_6_0(list);
    return new FileManDD.FileSchema("355.6", "INSURANCE RIDERS", "^IBE(355.6,", List.copyOf(list));
  }

  private static void addFields_355_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RIDER", "rider", "POINTER", "0", "1", "355.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "HEALTH INSURANCE POLICY", "healthInsurancePolicy", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_7_0(list);
    return new FileManDD.FileSchema("355.7", "PERSONAL POLICY", "^IBA(355.7,", List.copyOf(list));
  }

  private static void addFields_355_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SPONSOR", "sponsor", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MILITARY STATUS", "militaryStatus", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE DUTY", "R:RETIRED"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRANCH", "branch", "POINTER", "0", "3", "23", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RANK", "rank", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_355_8_0(list);
    return new FileManDD.FileSchema("355.8", "SPONSOR", "^IBA(355.8,", List.copyOf(list));
  }

  private static void addFields_355_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SPONSOR", "sponsor", "POINTER", "0", "2", "355.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FAMILY PREFIX", "familyPrefix", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SPONSOR TYPE", "sponsorType", "SET_OF_CODES", "0", "4", "", List.of("T:TRICARE", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec(".05", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_355_81_0(list);
    return new FileManDD.FileSchema("355.81", "SPONSOR RELATIONSHIP", "^IBA(355.81,", List.copyOf(list));
  }

  private static void addFields_355_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_355_82_0(list);
    return new FileManDD.FileSchema("355.82", "SPONSOR PERSON", "^IBA(355.82,", List.copyOf(list));
  }

  private static void addFields_355_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRACTITIONER", "practitioner", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSURANCE CO", "insuranceCo", "POINTER", "0", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER ID CARE UNIT", "providerIdCareUnit", "POINTER", "0", "3", "355.96", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM TYPE APPLIED TO", "formTypeAppliedTo", "SET_OF_CODES", "0", "4", "", List.of("0:BOTH UB-04 AND CMS-1500 FORMS", "1:UB-04 FORMS ONLY", "2:CMS-1500 FORMS ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL CARE TYPE", "billCareType", "SET_OF_CODES", "0", "5", "", List.of("0:BOTH INPATIENT AND OUTPATIENT", "1:INPATIENT ONLY", "2:OUTPATIENT ONLY", "3:PRESCRIPTION ONLY"), true));
    list.add(new FileManDD.FieldSpec(".06", "PROVIDER ID TYPE", "providerIdType", "POINTER", "0", "6", "355.97", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER ID", "providerId", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "INDEX VALUE INSURANCE CO", "indexValueInsuranceCo", "STRING", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "INDEX VALUE CARE UNIT", "indexValueCareUnit", "STRING", "0", "16", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_355_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_355_9_0(list);
    return new FileManDD.FileSchema("355.9", "IB BILLING PRACTITIONER ID", "^IBA(355.9,", List.copyOf(list));
  }

  private static void addFields_355_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSURANCE CO", "insuranceCo", "POINTER", "0", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER ID CARE UNIT", "providerIdCareUnit", "POINTER", "0", "3", "355.96", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM TYPE APPLIED TO", "formTypeAppliedTo", "SET_OF_CODES", "0", "4", "", List.of("0:BOTH UB-04 AND CMS-1500 FORMS", "1:UB-04 FORMS ONLY", "2:CMS-1500 FORMS ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL CARE TYPE", "billCareType", "SET_OF_CODES", "0", "5", "", List.of("0:BOTH INPATIENT AND OUTPATIENT", "1:INPATIENT ONLY", "2:OUTPATIENT ONLY", "3:PRESCRIPTION ONLY"), true));
    list.add(new FileManDD.FieldSpec(".06", "PROVIDER ID TYPE", "providerIdType", "POINTER", "0", "6", "355.97", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER ID", "providerId", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "INDEX VALUE CARE UNIT", "indexValueCareUnit", "STRING", "0", "10", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_355_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_355_91_0(list);
    return new FileManDD.FileSchema("355.91", "IB INSURANCE CO LEVEL BILLING PROV ID", "^IBA(355.91,", List.copyOf(list));
  }

  private static void addFields_355_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CARE UNITS", "careUnits", "POINTER", "0", "3", "355.95", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FORM TYPE APPLIED TO", "formTypeAppliedTo", "SET_OF_CODES", "0", "4", "", List.of("0:BOTH UB-04 AND CMS-1500 FORMS", "1:UB-04 FORMS ONLY", "2:CMS-1500 ONLY", "3:PRESCRIPTION ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "DIVISION", "division", "POINTER", "0", "5", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PROVIDER ID TYPE", "providerIdType", "POINTER", "0", "6", "355.97", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER ID", "providerId", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "ID TYPE FLAG", "idTypeFlag", "SET_OF_CODES", "0", "8", "", List.of("E:ELECTRONIC PLAN TYPE", "A:ADDITIONAL IDS", "LF:VA LAB/FACILITY ID"), false));
    list.add(new FileManDD.FieldSpec(".1", "INDEX VALUE CARE UNIT", "indexValueCareUnit", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INDEX VALUE DIVISION", "indexValueDivision", "STRING", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_355_92_0(list);
    return new FileManDD.FileSchema("355.92", "FACILITY BILLING ID", "^IBA(355.92,", List.copyOf(list));
  }

  private static void addFields_355_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "0", "2", "", List.of("1:FACILITY/GROUP", "2:INDIVIDUAL"), true));
    list.add(new FileManDD.FieldSpec(".03", "CREDENTIALS", "credentials", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SPECIALTY", "specialty", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STREET ADDRESS", "streetAddress", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "CITY", "city", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STATE", "state", "POINTER", "0", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ZIP CODE", "zipCode", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FACILITY DEFAULT ID NUMBER", "facilityDefaultIdNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "STREET ADDRESS LINE 2", "streetAddressLine2", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "X12 TYPE OF FACILITY", "x12TypeOfFacility", "SET_OF_CODES", "0", "11", "", List.of("77:SERVICE LOCATION", "FA:FACILITY", "LI:INDEPENDENT LAB", "TL:TESTING LAB"), false));
    list.add(new FileManDD.FieldSpec(".12", "STATE LICENSE #", "stateLicense", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PRIMARY ID QUALIFIER", "primaryIdQualifier", "POINTER", "0", "13", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "MAMMOGRAPHY CERTIFICATION #", "mammographyCertification", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "LICENSE STATE", "licenseState", "POINTER", "0", "16", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "SOLE PROPRIETORSHIP", "soleProprietorship", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "NON-VA PROVIDER", "nonVaProvider", "POINTER", "0", "18", "355.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "P&C CONTACT NAME", "pCContactName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "P&C CONTACT PHONE NUMBER", "pCContactPhoneNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "P&C CONTACT PHONE EXTENSION", "pCContactPhoneExtension", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DATE/TIME OF LAST NPI CHANGE", "dateTimeOfLastNpiChange", "MULTIPLE", "NPISTATUS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.01", "NPI", "npi", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TAXONOMY CODE", "taxonomyCode", "MULTIPLE", "TAXONOMY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DATE/TIME LAST FB UPDATE", "dateTimeLastFbUpdate", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DATE/TIME ALLOW FB UPDATE", "dateTimeAllowFbUpdate", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_355_93_0(list);
    return new FileManDD.FileSchema("355.93", "IB NON/OTHER VA BILLING PROVIDER", "^IBA(355.93,", List.copyOf(list));
  }

  private static void addFields_355_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE UNIT", "careUnit", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "3", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DIVISION", "division", "POINTER", "0", "4", "40.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_355_95_0(list);
    return new FileManDD.FileSchema("355.95", "IB PROVIDER ID CARE UNIT", "^IBA(355.95,", List.copyOf(list));
  }

  private static void addFields_355_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE UNIT", "careUnit", "POINTER", "0", "1", "355.95", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "3", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "FORM TYPE APPLIED TO", "formTypeAppliedTo", "SET_OF_CODES", "0", "4", "", List.of("0:BOTH UB-04 AND CMS-1500 FORMS", "1:UB-04 FORM ONLY", "2:CMS-1500 FORM ONLY"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL CARE TYPE", "billCareType", "SET_OF_CODES", "0", "5", "", List.of("0:BOTH INPATIENT AND OUTPATIENT", "1:INPATIENT ONLY", "2:OUTPATIENT ONLY", "3:PRESCRIPTION ONLY"), true));
    list.add(new FileManDD.FieldSpec(".06", "ID TYPE", "idType", "POINTER", "0", "6", "355.97", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_355_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_355_96_0(list);
    return new FileManDD.FileSchema("355.96", "IB INS CO PROVIDER ID CARE UNIT", "^IBA(355.96,", List.copyOf(list));
  }

  private static void addFields_355_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SOURCE LEVEL MINIMUM", "sourceLevelMinimum", "SET_OF_CODES", "0", "2", "", List.of("0:NONE", "1:LICENSING/GOVT AGENCY - EACH PROV", "2:FACILITY - ALL PROV", "3:INSURANCE CO - ALL PROV", "4:INSURANCE CO - EACH PROV", "5:INSURANCE CO - ALL PROV BY CARE UNIT"), true));
    list.add(new FileManDD.FieldSpec(".03", "X12 CODE", "x12Code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FACILITY'S DEFAULT ID #", "facilitySDefaultId", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RESTRICT EDITING", "restrictEditing", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "VALID FOR PERFORMING PROVIDER", "validForPerformingProvider", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "ALLOWABLE FORM TYPE", "allowableFormType", "SET_OF_CODES", "0", "7", "", List.of("I:INSTITUTIONAL", "P:PROFESSIONAL", "B:BOTH INSTITUTIONAL AND PROFESSIONAL"), false));
    list.add(new FileManDD.FieldSpec(".08", "ACTIVE", "active", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "STATE DEA#", "stateDea", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.02", "FEDERAL DEA#", "federalDea", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.03", "STATE LICENSE #", "stateLicense", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.04", "FEDERAL TAX # - FACILITY", "federalTaxFacility", "SET_OF_CODES", "1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.05", "EMC ID TYPE", "emcIdType", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.06", "NETWORK ID TYPE", "networkIdType", "SET_OF_CODES", "1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.07", "PROVIDER'S OWN ID", "providerSOwnId", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.08", "STORED OUTSIDE OF BILLING", "storedOutsideOfBilling", "SET_OF_CODES", "1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.09", "BILLING PROVIDER PRIMARY ID", "billingProviderPrimaryId", "SET_OF_CODES", "1", "9", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_355_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_355_97_0(list);
    return new FileManDD.FileSchema("355.97", "IB PROVIDER ID # TYPE", "^IBE(355.97,", List.copyOf(list));
  }

  private static void addFields_355_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRIMARY ID TYPE", "primaryIdType", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_355_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_355_98_0(list);
    return new FileManDD.FileSchema("355.98", "IB ALTERNATE PRIMARY ID TYPE", "^IBA(355.98,", List.copyOf(list));
  }

  private static void addFields_355_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PLAN NAME", "planName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PHDSC SOURCE OF PAYMENT CODE", "phdscSourceOfPaymentCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PARENT", "parent", "POINTER", "0", "3", "355.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "355.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_355_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_355_99_0(list);
    return new FileManDD.FileSchema("355.99", "MASTER TYPE OF PLAN", "^IBEMTOP(355.99,", List.copyOf(list));
  }

  private static void addFields_356_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY ID", "entryId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VISIT", "visit", "POINTER", "0", "3", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "OUTPATIENT ENCOUNTER", "outpatientEncounter", "POINTER", "0", "4", "409.68", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ADMISSION", "admission", "POINTER", "0", "5", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EPISODE DATE", "episodeDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADMISSION TYPE", "admissionType", "SET_OF_CODES", "0", "7", "", List.of("1:SCHEDULED", "2:URGENT", "3:EMERGENT", "4:UNSCHEDULED", "5:COURT ORDERED"), false));
    list.add(new FileManDD.FieldSpec(".08", "PRESCRIPTION", "prescription", "POINTER", "0", "8", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROSTHETIC ITEM", "prostheticItem", "POINTER", "0", "9", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "REFILL DATE", "refillDate", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INITIAL BILL NUMBER", "initialBillNumber", "POINTER", "0", "11", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "OTHER TYPE OF BILL", "otherTypeOfBill", "SET_OF_CODES", "0", "12", "", List.of("1:TORT FEASOR", "2:FEDERAL OWCP", "3:WORKMAN'S COMP", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".14", "SECOND OPINION REQUIRED", "secondOpinionRequired", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "SECOND OPINION OBTAINED", "secondOpinionObtained", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "EARLIEST AUTO BILL DATE", "earliestAutoBillDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "EVENT TYPE", "eventType", "POINTER", "0", "18", "356.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "REASON NOT BILLABLE", "reasonNotBillable", "POINTER", "0", "19", "356.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "INACTIVE", "inactive", "SET_OF_CODES", "0", "20", "", List.of("0:INACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".21", "ESTIMATED INS. PAYMENT (PRI)", "estimatedInsPaymentPri", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "ESTIMATED INS. PAYMENT (SEC)", "estimatedInsPaymentSec", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ESTIMATED INS. PAYMENT (TER)", "estimatedInsPaymentTer", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "TRACKED AS INSURANCE CLAIM?", "trackedAsInsuranceClaim", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "TRACKED AS RANDOM SAMPLE?", "trackedAsRandomSample", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "TRACKED AS SPECIAL CONDITION", "trackedAsSpecialCondition", "SET_OF_CODES", "0", "26", "", List.of("1:TURP", "2:COPD", "3:CVD", "0:NONE"), false));
    list.add(new FileManDD.FieldSpec(".27", "TRACKED AS A LOCAL ADDITION?", "trackedAsALocalAddition", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".28", "ESTIMATED MT CHARGES", "estimatedMtCharges", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "ESTIMATED TOTAL CHARGES", "estimatedTotalCharges", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "ADMITTING REASON (ICD)", "admittingReasonIcd", "POINTER", "0", "30", "356.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "SPECIAL CONSENT ROI", "specialConsentRoi", "SET_OF_CODES", "0", "31", "", List.of("1:NOT REQUIRED", "2:OBTAINED", "3:REQUIRED", "4:REFUSED"), false));
    list.add(new FileManDD.FieldSpec(".32", "SCHEDULED ADMISSION", "scheduledAdmission", "POINTER", "0", "32", "41.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "HOSPITAL REVIEWS ASSIGNED TO", "hospitalReviewsAssignedTo", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "INS. REVIEWS ASSIGNED TO", "insReviewsAssignedTo", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "FOLLOW-UP TYPE", "followUpType", "SET_OF_CODES", "1", "7", "", List.of("1:NONE", "2:ADMISSION NOTIFICATION", "3:ADMISSION AND DISCHARGE NOTIFICATION", "4:PRE-CERTIFICATION", "5:PRE-CERT AND CONT. STAY", "6:PRE-CERT AND DISCH.", "7:PRE-CERT, CONT. STAY AND DISCH."), false));
    list.add(new FileManDD.FieldSpec("1.08", "*ADDITIONAL COMMENT", "additionalComment", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ECME NUMBER", "ecmeNumber", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "ECME REJECT", "ecmeReject", "SET_OF_CODES", "1", "11", "", List.of("0:NO", "1:REJECTED", "2:CLOSED"), false));
    list.add(new FileManDD.FieldSpec("2.01", "NON BILLABLE CODER", "nonBillableCoder", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "LAST REVIEWED BY", "lastReviewedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "BILLABLE CODER", "billableCoder", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "CODE VALID BILLABLE DATE", "codeValidBillableDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "CODE VALID NON BILLABLE DATE", "codeValidNonBillableDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BILLABLE FINDINGS TYPE", "billableFindingsType", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADDITIONAL COMMENTS", "additionalComments", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_356_0(list);
    return new FileManDD.FileSchema("356", "CLAIMS TRACKING", "^IBT(356,", List.copyOf(list));
  }

  private static void addFields_356_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_001_0(list);
    return new FileManDD.FileSchema("356.001", "X12 278 REQUEST CATEGORY", "^IBT(356.001,", List.copyOf(list));
  }

  private static void addFields_356_002_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_002() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_002_0(list);
    return new FileManDD.FileSchema("356.002", "X12 278 CERTIFICATION TYPE CODE", "^IBT(356.002,", List.copyOf(list));
  }

  private static void addFields_356_003_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_003() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_003_0(list);
    return new FileManDD.FileSchema("356.003", "X12 278 CURRENT HEALTH CONDITION CODE", "^IBT(356.003,", List.copyOf(list));
  }

  private static void addFields_356_004_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_004() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_004_0(list);
    return new FileManDD.FileSchema("356.004", "X12 278 PROGNOSIS CODE", "^IBT(356.004,", List.copyOf(list));
  }

  private static void addFields_356_005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_005_0(list);
    return new FileManDD.FileSchema("356.005", "X12 278 DELAY REASON CODE", "^IBT(356.005,", List.copyOf(list));
  }

  private static void addFields_356_006_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_006() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_006_0(list);
    return new FileManDD.FileSchema("356.006", "X12 278 DIAGNOSIS TYPE", "^IBT(356.006,", List.copyOf(list));
  }

  private static void addFields_356_007_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_007() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_007_0(list);
    return new FileManDD.FileSchema("356.007", "X12 278 DELIVERY PATTERN TIME CODE", "^IBT(356.007,", List.copyOf(list));
  }

  private static void addFields_356_008_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_008() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_008_0(list);
    return new FileManDD.FileSchema("356.008", "X12 278 CONDITION CODE", "^IBT(356.008,", List.copyOf(list));
  }

  private static void addFields_356_009_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_009() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_009_0(list);
    return new FileManDD.FileSchema("356.009", "X12 278 ADMISSION SOURCE", "^IBT(356.009,", List.copyOf(list));
  }

  private static void addFields_356_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_01_0(list);
    return new FileManDD.FileSchema("356.01", "X12 278 PATIENT STATUS", "^IBT(356.01,", List.copyOf(list));
  }

  private static void addFields_356_011_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_011() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_011_0(list);
    return new FileManDD.FileSchema("356.011", "X12 278 NURSING HOME RESIDENTIAL STATUS", "^IBT(356.011,", List.copyOf(list));
  }

  private static void addFields_356_012_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_012() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_012_0(list);
    return new FileManDD.FileSchema("356.012", "X12 278 SUBLUXATION LEVEL CODE", "^IBT(356.012,", List.copyOf(list));
  }

  private static void addFields_356_013_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_013() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_013_0(list);
    return new FileManDD.FileSchema("356.013", "X12 278 OXYGEN EQUIPMENT TYPE", "^IBT(356.013,", List.copyOf(list));
  }

  private static void addFields_356_014_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_014() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_014_0(list);
    return new FileManDD.FileSchema("356.014", "X12 278 OXYGEN TEST CONDITION", "^IBT(356.014,", List.copyOf(list));
  }

  private static void addFields_356_015_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_015() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_015_0(list);
    return new FileManDD.FileSchema("356.015", "X12 278 OXYGEN TEST FINDINGS", "^IBT(356.015,", List.copyOf(list));
  }

  private static void addFields_356_016_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_016() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_016_0(list);
    return new FileManDD.FileSchema("356.016", "X12 278 OXYGEN DELIVERY SYSTEM CODE", "^IBT(356.016,", List.copyOf(list));
  }

  private static void addFields_356_017_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_017() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_017_0(list);
    return new FileManDD.FileSchema("356.017", "X12 278 PATIENT LOCATION", "^IBT(356.017,", List.copyOf(list));
  }

  private static void addFields_356_018_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_018() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_018_0(list);
    return new FileManDD.FileSchema("356.018", "X12 278 REPORT TYPE CODE", "^IBT(356.018,", List.copyOf(list));
  }

  private static void addFields_356_019_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_019() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_019_0(list);
    return new FileManDD.FileSchema("356.019", "X12 278 NURSING HOME LEVEL OF CARE", "^IBT(356.019,", List.copyOf(list));
  }

  private static void addFields_356_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACTION CODE", "actionCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_02_0(list);
    return new FileManDD.FileSchema("356.02", "X12 278 CERTIFICATION ACTION CODES", "^IBT(356.02,", List.copyOf(list));
  }

  private static void addFields_356_021_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DECISION REASON CODE", "decisionReasonCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_021() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_021_0(list);
    return new FileManDD.FileSchema("356.021", "X12 278 HCS DECISION REASON CODES", "^IBT(356.021,", List.copyOf(list));
  }

  private static void addFields_356_022_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_022() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_022_0(list);
    return new FileManDD.FileSchema("356.022", "X12 278 DENTAL NUMBERING SYSTEM", "^IBT(356.022,", List.copyOf(list));
  }

  private static void addFields_356_023_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_023() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_356_023_0(list);
    return new FileManDD.FileSchema("356.023", "HCSR WORKLIST DELETE REASON CODE", "^IBT(356.023,", List.copyOf(list));
  }

  private static void addFields_356_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACKING ID", "trackingId", "POINTER", "0", "2", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DAY FOR REVIEW", "dayForReview", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SEVERITY OF ILLNESS", "severityOfIllness", "POINTER", "0", "4", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INTENSITY OF SERVICE", "intensityOfService", "POINTER", "0", "5", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CRITERIA MET IN 24 HOURS", "criteriaMetIn24Hours", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "SPECIALTY FOR REVIEW", "specialtyForReview", "POINTER", "0", "7", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SPECIALIZED UNIT SI", "specializedUnitSi", "POINTER", "0", "8", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SPECIALIZED UNIT IS", "specializedUnitIs", "POINTER", "0", "9", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROVIDER INTERVIEWED?", "providerInterviewed", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "ADMISSION DECISION INFLUENCED", "admissionDecisionInfluenced", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "D/C SCREENS MET", "dCScreensMet", "POINTER", "0", "12", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPECIAL CARE D/C SCREENS MET", "specialCareDCScreensMet", "POINTER", "0", "13", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SI/IS APPLY ALL DAYS", "siIsApplyAllDays", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "ACTIVE", "active", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "NEXT REVIEW DATE", "nextReviewDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "21", "", List.of("0:INACTIVE", "1:ENTERED", "2:PENDING", "10:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".22", "TYPE OF REVIEW", "typeOfReview", "POINTER", "0", "22", "356.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "REVIEW METHODOLOGY", "reviewMethodology", "SET_OF_CODES", "0", "23", "", List.of("1:INTERQUAL", "2:MILLIMAN & ROBERTSON", "999:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".24", "REVIEW COPIED FROM", "reviewCopiedFrom", "POINTER", "0", "24", "356.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "LAST EDIT ON", "lastEditOn", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE COMPLETED", "dateCompleted", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "COMPLETED BY", "completedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "ADD NEXT REVIEW", "addNextReview", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.14", "NEXT REVIEW EXACTLY THE SAME", "nextReviewExactlyTheSame", "SET_OF_CODES", "1", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.15", "ADDITIONAL REVIEWS REQUIRED", "additionalReviewsRequired", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.17", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "UTILIZATION REVIEW COMMENTS", "utilizationReviewComments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REASON FOR NON-ACUTE ADMISSION", "reasonForNonAcuteAdmission", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REASON FOR NON-ACUTE DAYS", "reasonForNonAcuteDays", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PATIENT", "patient", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_356_1_0(list);
    return new FileManDD.FileSchema("356.1", "HOSPITAL REVIEW", "^IBT(356.1,", List.copyOf(list));
  }

  private static void addFields_356_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_11_0(list);
    return new FileManDD.FileSchema("356.11", "CLAIMS TRACKING REVIEW TYPE", "^IBE(356.11,", List.copyOf(list));
  }

  private static void addFields_356_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACKING ID", "trackingId", "POINTER", "0", "2", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RELATED REVIEW", "relatedReview", "POINTER", "0", "3", "356.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF CONTACT", "typeOfContact", "POINTER", "0", "4", "356.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT", "patient", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PERSON CONTACTED", "personContacted", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CONTACT PHONE #", "contactPhone", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "INSURANCE COMPANY CONTACTED", "insuranceCompanyContacted", "POINTER", "0", "8", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "*CALL REFERENCE NUMBER", "callReferenceNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "APPEAL STATUS", "appealStatus", "SET_OF_CODES", "0", "10", "", List.of("1:OPEN", "2:PENDING", "3:CLOSED", "4:REFERED TO DISTRICT COUNSEL"), false));
    list.add(new FileManDD.FieldSpec(".11", "ACTION", "action", "POINTER", "0", "11", "356.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CARE AUTHORIZED FROM", "careAuthorizedFrom", "DATE_FM", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "CARE AUTHORIZED TO", "careAuthorizedTo", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "DIAGNOSIS AUTHORIZED", "diagnosisAuthorized", "POINTER", "0", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATES OF DENIAL FROM", "datesOfDenialFrom", "DATE_FM", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "DATES OF DENIAL TO", "datesOfDenialTo", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".17", "METHOD OF CONTACT", "methodOfContact", "SET_OF_CODES", "0", "17", "", List.of("1:PHONE", "2:MAIL", "3:OVERNIGHT MAIL", "4:PERSONAL", "5:VOICE MAIL", "6:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".18", "PARENT REVIEW", "parentReview", "POINTER", "0", "18", "356.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "19", "", List.of("0:INACTIVE", "1:ENTERED", "2:PENDING", "10:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".2", "CASE PENDING", "casePending", "SET_OF_CODES", "0", "20", "", List.of("1:UR/CLINICAL INFORMATION", "2:PENDING MEDICAL REVIEW", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".21", "NO COVERAGE", "noCoverage", "SET_OF_CODES", "0", "21", "", List.of("1:PATIENT NOT ELIGIBLE", "2:SERVICE NOT PROGRAM BENEFIT", "3:COVERAGE CANCELED BEFORE TREATMENT", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".22", "FOLLOW-UP WITH APPEAL", "followUpWithAppeal", "SET_OF_CODES", "0", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".23", "TYPE OF APPEAL", "typeOfAppeal", "SET_OF_CODES", "0", "23", "", List.of("1:CLINICAL", "2:ADMINISTRATIVE"), false));
    list.add(new FileManDD.FieldSpec(".24", "NEXT REVIEW DATE", "nextReviewDate", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "NUMBER OF DAYS PENDING APPEAL", "numberOfDaysPendingAppeal", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "OUTPATIENT TREATMENT", "outpatientTreatment", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "TREATMENT AUTHORIZED", "treatmentAuthorized", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".28", "*AUTHORIZATION NUMBER", "authorizationNumber", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "FINAL OUTCOME OF APPEAL", "finalOutcomeOfAppeal", "SET_OF_CODES", "0", "29", "", List.of("1:APPROVED", "2:DENIED", "3:PARTIAL APPROVAL"), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "HEALTH INSURANCE POLICY", "healthInsurancePolicy", "STRING", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.07", "DENY ENTIRE ADMISSION", "denyEntireAdmission", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.08", "AUTHORIZE ENTIRE ADMISSION", "authorizeEntireAdmission", "SET_OF_CODES", "1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.01", "CALL REFERENCE NUMBER", "callReferenceNumber2", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "AUTHORIZATION NUMBER", "authorizationNumber2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMMENTS", "comments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REASONS FOR DENIAL", "reasonsForDenial", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PENALTY", "penalty", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "APPROVE ON APPEAL FROM", "approveOnAppealFrom", "MULTIPLE", "14", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(42);
    addFields_356_2_0(list);
    return new FileManDD.FileSchema("356.2", "INSURANCE REVIEW", "^IBT(356.2,", List.copyOf(list));
  }

  private static void addFields_356_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_21_0(list);
    return new FileManDD.FileSchema("356.21", "CLAIMS TRACKING DENIAL REASONS", "^IBE(356.21,", List.copyOf(list));
  }

  private static void addFields_356_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INSURANCE POLICY", "insurancePolicy", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INPATIENT / OUTPATIENT", "inpatientOutpatient", "SET_OF_CODES", "0", "4", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec(".05", "WARD", "ward", "POINTER", "0", "5", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLINIC", "clinic", "POINTER", "0", "6", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EVENT DATE", "eventDate", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "STATUS", "status", "SET_OF_CODES", "0", "8", "", List.of("01:IN PROGRESS", "02:AWAITING RESPONSE", "03:UNABLE TO SEND", "04:NEGATIVE RESPONSE RECEIVED", "05:POSITIVE RESPONSE RECEIVED", "06:MANUALLY REMOVED", "07:PENDING RESPONSE RECEIVED", "08:FLAGGED FOR NEXT REVIEW", "0:INITIAL ENTRY", "09:215 INQ SENT"), false));
    list.add(new FileManDD.FieldSpec(".09", "MARKED 'IN PROGRESS' BY", "markedInProgressBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE MARKED 'IN PROGRESS'", "dateMarkedInProgress", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "REQUESTED BY", "requestedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INQUIRY", "inquiry", "POINTER", "0", "13", "356.22", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RESPONSE", "response", "POINTER", "0", "14", "356.22", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "SOURCE", "source", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "TICKLER", "tickler", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "FROM RESPONSE", "fromResponse", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "215 TRIGGERED", "f_19_215Triggered", "SET_OF_CODES", "0", "19", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "20", "", List.of("0:X12 217 TRANSACTION", "1:X12 215 TRANSACTION", "2:X12 RESPONSE MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".21", "RESPONSE STATUS", "responseStatus", "SET_OF_CODES", "0", "21", "", List.of("0:Not In-Progress", "1:In Progress"), false));
    list.add(new FileManDD.FieldSpec(".22", "DELETED RESPONSE", "deletedResponse", "SET_OF_CODES", "0", "22", "", List.of("1:DELETED"), false));
    list.add(new FileManDD.FieldSpec(".23", "DATE MANUALLY REMOVED", "dateManuallyRemoved", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "MANUALLY REMOVED BY", "manuallyRemovedBy", "POINTER", "0", "24", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "DELETE REASON", "deleteReason", "POINTER", "0", "25", "356.023", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "MANUAL 215", "manual215", "SET_OF_CODES", "0", "26", "", List.of("0:NOT A MANUAL 215", "1:MANUAL 215"), false));
    list.add(new FileManDD.FieldSpec(".27", "REQ FROM RESP", "reqFromResp", "SET_OF_CODES", "0", "27", "", List.of("0:NO REQUEST CREATED FROM RESPONSE", "1:REQUEST CREATED FROM THIS RESPONSE"), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENTS", "comments", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "REQUEST CATEGORY", "requestCategory", "POINTER", "2", "1", "356.001", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CERTIFICATION TYPE CODE", "certificationTypeCode", "POINTER", "2", "2", "356.002", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SERVICE TYPE CODE", "serviceTypeCode", "POINTER", "2", "3", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "FACILITY TYPE QUALIFIER", "facilityTypeQualifier", "SET_OF_CODES", "2", "4", "", List.of("A:Uniform Billing Claim Form Bill Type", "B:Place of Service Codes for Professional or Dental Services"), false));
    list.add(new FileManDD.FieldSpec("2.05", "FACILITY TYPE", "facilityType", "POINTER", "2", "5", "353.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "LOCATION OF CARE", "locationOfCare", "SET_OF_CODES", "2", "6", "", List.of("1:Hospital - Inpt or Opt (includes clinics)", "2:Skilled Nursing (NHCU)", "3:Home Health Agency", "7:Clinic (only independent/satellite)", "8:Spec. Facility Hosp/Amb Surg Ctr"), false));
    list.add(new FileManDD.FieldSpec("2.07", "BILL CLASSIFICATION", "billClassification", "SET_OF_CODES", "2", "7", "", List.of("8:Swingbed", "1:Inpatient (Medicare-A)", "2:Humanit. Emerg. (Inpatient/Medicare-B)", "3:Outpatient", "4:Humanit. Emerg. (Outpatient/ESRD)"), false));
    list.add(new FileManDD.FieldSpec("2.08", "RELATED CAUSES #1", "relatedCauses1", "SET_OF_CODES", "2", "8", "", List.of("AA:Auto Accident", "AP:Another Party Responsible", "EM:Employment"), false));
    list.add(new FileManDD.FieldSpec("2.09", "RELATED CAUSES #2", "relatedCauses2", "SET_OF_CODES", "2", "9", "", List.of("AP:Another Party Responsible", "EM:Employment"), false));
    list.add(new FileManDD.FieldSpec("2.1", "RELATED CAUSES #3", "relatedCauses3", "SET_OF_CODES", "2", "10", "", List.of("AP:Another Party Responsible", "EM:Employment"), false));
    list.add(new FileManDD.FieldSpec("2.11", "STATE", "state", "POINTER", "2", "11", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "COUNTRY", "country", "POINTER", "2", "12", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "LEVEL OF SERVICE", "levelOfService", "SET_OF_CODES", "2", "13", "", List.of("03:Emergency", "E:Elective", "U:Urgent"), false));
    list.add(new FileManDD.FieldSpec("2.14", "CURRENT HEALTH CONDITION", "currentHealthCondition", "POINTER", "2", "14", "356.003", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.15", "PROGNOSIS CODE", "prognosisCode", "POINTER", "2", "15", "356.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "RELEASE OF INFORMATION CODE", "releaseOfInformationCode", "SET_OF_CODES", "2", "16", "", List.of("M:Prov has Limited or Restricted Ability to Release Data Related to Clm", "Y:Prov has a Signed Statement Permitting Release of Medical Billing Data"), false));
    list.add(new FileManDD.FieldSpec("2.17", "DELAY REASON", "delayReason", "POINTER", "2", "17", "356.005", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.18", "ACCIDENT DATE", "accidentDate", "DATE_FM", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.19", "LAST MENSTRUAL PERIOD DATE", "lastMenstrualPeriodDate", "DATE_FM", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "ESTIMATED DOB", "estimatedDob", "DATE_FM", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.21", "ILLNESS DATE", "illnessDate", "DATE_FM", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.22", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.23", "CERTIFICATION ISSUE DATE", "certificationIssueDate", "DATE_FM", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.24", "CERTIFICATION EXPIRATION DATE", "certificationExpirationDate", "DATE_FM", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.25", "CERTIFICATION EFFECTIVE DATE", "certificationEffectiveDate", "DATE_FM", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.26", "CERT EFFECTIVE THRU DATE", "certEffectiveThruDate", "DATE_FM", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT DIAGNOSIS", "patientDiagnosis", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "HCSD QUANTITY QUALIFIER", "hcsdQuantityQualifier", "POINTER", "4", "1", "365.016", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "HCSD SERVICE UNIT COUNT", "hcsdServiceUnitCount", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "HCSD UNITS OF MEASUREMENT", "hcsdUnitsOfMeasurement", "SET_OF_CODES", "4", "3", "", List.of("DA:Days", "MO:Months", "WK:Weeks"), false));
    list.add(new FileManDD.FieldSpec("4.04", "HCSD SAMPLE SELECTION MODULUS", "hcsdSampleSelectionModulus", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "HCSD TIME PERIOD QUALIFIER", "hcsdTimePeriodQualifier", "POINTER", "4", "5", "365.015", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "HCSD PERIOD COUNT", "hcsdPeriodCount", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "HCSD DELIVERY FREQUENCY", "hcsdDeliveryFrequency", "POINTER", "4", "7", "365.025", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "HCSD DELIVERY TIME PATTERN", "hcsdDeliveryTimePattern", "POINTER", "4", "8", "356.007", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "AMBULANCE CERT. CONDITION", "ambulanceCertCondition", "SET_OF_CODES", "4", "9", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("4.1", "AMBULANCE CONDITION #1", "ambulanceCondition1", "POINTER", "4", "10", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "AMBULANCE CONDITION #2", "ambulanceCondition2", "POINTER", "4", "11", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.12", "AMBULANCE CONDITION #3", "ambulanceCondition3", "POINTER", "4", "12", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.13", "AMBULANCE CONDITION #4", "ambulanceCondition4", "POINTER", "4", "13", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.14", "AMBULANCE CONDITION #5", "ambulanceCondition5", "POINTER", "4", "14", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "CHIROPRACTIC CERT. CONDITION", "chiropracticCertCondition", "SET_OF_CODES", "5", "1", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.02", "CHIROPRACTIC CONDITION #1", "chiropracticCondition1", "POINTER", "5", "2", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "CHIROPRACTIC CONDITION #2", "chiropracticCondition2", "POINTER", "5", "3", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "CHIROPRACTIC CONDITION #3", "chiropracticCondition3", "POINTER", "5", "4", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "CHIROPRACTIC CONDITION #4", "chiropracticCondition4", "POINTER", "5", "5", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.06", "CHIROPRACTIC CONDITION #5", "chiropracticCondition5", "POINTER", "5", "6", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.07", "DME CERT. CONDITION", "dmeCertCondition", "SET_OF_CODES", "5", "7", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.08", "DME CONDITION #1", "dmeCondition1", "POINTER", "5", "8", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.09", "DME CONDITION #2", "dmeCondition2", "POINTER", "5", "9", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "DME CONDITION #3", "dmeCondition3", "POINTER", "5", "10", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.11", "DME CONDITION #4", "dmeCondition4", "POINTER", "5", "11", "356.008", List.of(), false));
  }

  private static void addFields_356_22_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("5.12", "DME CONDITION #5", "dmeCondition5", "POINTER", "5", "12", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.13", "OXYGEN CERT. CONDITION", "oxygenCertCondition", "SET_OF_CODES", "5", "13", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("5.14", "OXYGEN CONDITION #1", "oxygenCondition1", "POINTER", "5", "14", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.15", "OXYGEN CONDITION #2", "oxygenCondition2", "POINTER", "5", "15", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.16", "OXYGEN CONDITION #3", "oxygenCondition3", "POINTER", "5", "16", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.17", "OXYGEN CONDITION #4", "oxygenCondition4", "POINTER", "5", "17", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.18", "OXYGEN CONDITION #5", "oxygenCondition5", "POINTER", "5", "18", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "FUNCT. LIMIT CERT. CONDITION", "functLimitCertCondition", "SET_OF_CODES", "6", "1", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("6.02", "FUNCT. LIMIT CONDITION #1", "functLimitCondition1", "POINTER", "6", "2", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "FUNCT. LIMIT CONDITION #2", "functLimitCondition2", "POINTER", "6", "3", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "FUNCT. LIMIT CONDITION #3", "functLimitCondition3", "POINTER", "6", "4", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "FUNCT. LIMIT CONDITION #4", "functLimitCondition4", "POINTER", "6", "5", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.06", "FUNCT. LIMIT CONDITION #5", "functLimitCondition5", "POINTER", "6", "6", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "ACTIVITIES CERT. CONDITION", "activitiesCertCondition", "SET_OF_CODES", "6", "7", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("6.08", "ACTIVITIES CONDITION #1", "activitiesCondition1", "POINTER", "6", "8", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.09", "ACTIVITIES CONDITION #2", "activitiesCondition2", "POINTER", "6", "9", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "ACTIVITIES CONDITION #3", "activitiesCondition3", "POINTER", "6", "10", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.11", "ACTIVITIES CONDITION #4", "activitiesCondition4", "POINTER", "6", "11", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "ACTIVITIES CONDITION #5", "activitiesCondition5", "POINTER", "6", "12", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "MENTAL STATUS CERT. CONDITION", "mentalStatusCertCondition", "SET_OF_CODES", "6", "13", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("6.14", "MENTAL STATUS CONDITION #1", "mentalStatusCondition1", "POINTER", "6", "14", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.15", "MENTAL STATUS CONDITION #2", "mentalStatusCondition2", "POINTER", "6", "15", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.16", "MENTAL STATUS CONDITION #3", "mentalStatusCondition3", "POINTER", "6", "16", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.17", "MENTAL STATUS CONDITION #4", "mentalStatusCondition4", "POINTER", "6", "17", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.18", "MENTAL STATUS CONDITION #5", "mentalStatusCondition5", "POINTER", "6", "18", "356.008", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "ADMISSION TYPE", "admissionType", "SET_OF_CODES", "7", "1", "", List.of("1:Emergency", "2:Urgent", "3:Elective", "4:Newborn", "5:Trauma", "9:Information not available"), false));
    list.add(new FileManDD.FieldSpec("7.02", "ADMISSION SOURCE", "admissionSource", "POINTER", "7", "2", "356.009", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "PATIENT STATUS", "patientStatus", "POINTER", "7", "3", "356.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.04", "NURSING HOME STATUS", "nursingHomeStatus", "POINTER", "7", "4", "356.011", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.05", "TREATMENT SERIES NUMBER", "treatmentSeriesNumber", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.06", "TREATMENT COUNT", "treatmentCount", "NUMBER", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.07", "SUBLUXATION LEVEL CODE #1", "subluxationLevelCode1", "POINTER", "7", "7", "356.012", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.08", "SUBLUXATION LEVEL CODE #2", "subluxationLevelCode2", "POINTER", "7", "8", "356.012", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.09", "PATIENT CONDITION CODE", "patientConditionCode", "SET_OF_CODES", "7", "9", "", List.of("A:Acute Condition", "C:Chronic Condition", "D:Non-acute Condition", "E:Non-Life Threatening", "F:Routine", "G:Symptomatic", "M:Acute Manifestation of a Chronic Condition"), false));
    list.add(new FileManDD.FieldSpec("7.1", "COMPLICATION INDICATOR", "complicationIndicator", "SET_OF_CODES", "7", "10", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("7.11", "PAT. COND. DESCRIPTION LINE 1", "patCondDescriptionLine1", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.12", "PAT. COND. DESCRIPTION LINE 2", "patCondDescriptionLine2", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.13", "X-RAY AVAILABLE?", "xRayAvailable", "SET_OF_CODES", "7", "13", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("8.01", "OXYGEN EQUIPMENT TYPE #1", "oxygenEquipmentType1", "POINTER", "8", "1", "356.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "OXYGEN EQUIPMENT TYPE #2", "oxygenEquipmentType2", "POINTER", "8", "2", "356.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "OXYGEN EQUIPMENT TYPE #3", "oxygenEquipmentType3", "POINTER", "8", "3", "356.013", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "OXYGEN EQUIPMENT REASON", "oxygenEquipmentReason", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "OXYGEN FLOW RATE", "oxygenFlowRate", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "DAILY OXYGEN USE COUNT", "dailyOxygenUseCount", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "OXYGEN USE PERIOD HOUR COUNT", "oxygenUsePeriodHourCount", "NUMBER", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.08", "RESPIRATORY THERAPIST ORDER", "respiratoryTherapistOrder", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "ARTERIAL BLOOD GAS QUANTITY", "arterialBloodGasQuantity", "NUMBER", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "OXYGEN SATURATION QUANTITY", "oxygenSaturationQuantity", "NUMBER", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.03", "OXYGEN TEST CONDITION", "oxygenTestCondition", "POINTER", "9", "3", "356.014", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.04", "OXYGEN TEST FINDINGS #1", "oxygenTestFindings1", "POINTER", "9", "4", "356.015", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.05", "OXYGEN TEST FINDINGS #2", "oxygenTestFindings2", "POINTER", "9", "5", "356.015", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.06", "OXYGEN TEST FINDINGS #3", "oxygenTestFindings3", "POINTER", "9", "6", "356.015", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.07", "PORTABLE OXYGEN SYSTEM FLOW", "portableOxygenSystemFlow", "NUMBER", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.08", "OXYGEN DELIVERY SYSTEM", "oxygenDeliverySystem", "POINTER", "9", "8", "356.016", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "HOME HEALTH START DATE", "homeHealthStartDate", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "HOME HEALTH CERT. START", "homeHealthCertStart", "DATE_FM", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "HOME HEALTH CERT. END", "homeHealthCertEnd", "DATE_FM", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "COVERED BY MEDICARE?", "coveredByMedicare", "SET_OF_CODES", "10", "4", "", List.of("W:Not applicable", "Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("10.05", "SURGERY DATE", "surgeryDate", "DATE_FM", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "SURGICAL PROCEDURE CODE TYPE", "surgicalProcedureCodeType", "SET_OF_CODES", "10", "6", "", List.of("HC:CPT/HCPCS", "ID:ICD-9-CM"), false));
    list.add(new FileManDD.FieldSpec("10.07", "SURGICAL PROCEDURE CODE", "surgicalProcedureCode", "POINTER", "10", "7", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "PHYSICIAN ORDER DATE", "physicianOrderDate", "DATE_FM", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "LAST VISIT DATE", "lastVisitDate", "DATE_FM", "10", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "PHYSICIAN CONTACT DATE", "physicianContactDate", "DATE_FM", "10", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "LAST ADMISSION START DATE", "lastAdmissionStartDate", "DATE_FM", "10", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.12", "LAST ADMISSION END DATE", "lastAdmissionEndDate", "DATE_FM", "10", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.13", "PATIENT LOCATION", "patientLocation", "POINTER", "10", "13", "356.017", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ATTACHMENTS", "attachments", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MESSAGE TEXT", "messageText", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PATIENT EVENT PROVIDER", "patientEventProvider", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PATIENT EVENT TRANSPORT", "patientEventTransport", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OTHER UMO", "otherUmo", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SERVICE LINE", "serviceLine", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "PREV. AUTHORIZATION #", "prevAuthorization", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.02", "PREV. ADMIN. REFERENCE #", "prevAdminReference", "STRING", "17", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "WEIGHT UNITS", "weightUnits", "SET_OF_CODES", "18", "1", "", List.of("KG:KILOGRAM", "LB:POUND"), false));
    list.add(new FileManDD.FieldSpec("18.02", "PATIENT WEIGHT", "patientWeight", "NUMBER", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.03", "AMBULANCE TRANSPORT CODE", "ambulanceTransportCode", "SET_OF_CODES", "18", "3", "", List.of("I:INITIAL TRIP", "R:RETURN TRIP", "T:TRANSFER TRIP", "X:ROUND TRIP"), false));
    list.add(new FileManDD.FieldSpec("18.04", "AMBULANCE TRANSPORT REASON", "ambulanceTransportReason", "SET_OF_CODES", "18", "4", "", List.of("A:NEAREST FACILITY", "B:PREFERRED PHYSICIAN", "C:NEARNESS OF FAMILY", "D:SPECIALIST OR SPECIAL EQUIP.", "E:REHABILITATION FACILITY", "F:RESIDENTIAL FACILITY"), false));
    list.add(new FileManDD.FieldSpec("18.05", "DISTANCE UNITS", "distanceUnits", "SET_OF_CODES", "18", "5", "", List.of("DH:MILES", "DK:KILOMETERS"), false));
  }

  private static void addFields_356_22_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("18.06", "TRANSPORT DISTANCE", "transportDistance", "NUMBER", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.09", "ROUND TRIP PURPOSE DESCRIPTION", "roundTripPurposeDescription", "STRING", "18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.1", "STRETCHER PURPOSE DESCRIPTION", "stretcherPurposeDescription", "STRING", "18", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "UMO CONTACT NAME", "umoContactName", "STRING", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "COMMUNICATION NO. QUALIFIER-1", "communicationNoQualifier1", "POINTER", "19", "2", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.02", "COMMUNICATION NO. QUALIFIER-2", "communicationNoQualifier2", "POINTER", "19", "3", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.03", "COMMUNICATION NO. QUALIFIER-3", "communicationNoQualifier3", "POINTER", "19", "4", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CONTACT COMMUNICATION NUMBER-1", "contactCommunicationNumber1", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CONTACT COMMUNICATION NUMBER-2", "contactCommunicationNumber2", "STRING", "21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "CONTACT COMMUNICATION NUMBER-3", "contactCommunicationNumber3", "STRING", "22", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DELETE REASON NOTE", "deleteReasonNote", "WORD_PROCESSING", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "AAA SEGMENTS", "aaaSegments", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.01", "CERTIFICATION ACTION CODE", "certificationActionCode", "POINTER", "103", "1", "356.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.02", "REVIEW IDENTIFICATION NUMBER", "reviewIdentificationNumber", "STRING", "103", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.03", "REVIEW DECISION REASON CODE", "reviewDecisionReasonCode", "POINTER", "103", "3", "356.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.04", "SECOND SURGICAL OPINION FLAG", "secondSurgicalOpinionFlag", "SET_OF_CODES", "103", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "TRN SEGMENTS", "trnSegments", "MULTIPLE", "105", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "HI SEGMENTS", "hiSegments", "MULTIPLE", "107", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(178);
    addFields_356_22_0(list);
    addFields_356_22_1(list);
    addFields_356_22_2(list);
    return new FileManDD.FileSchema("356.22", "HCS REVIEW TRANSMISSION", "^IBT(356.22,", List.copyOf(list));
  }

  private static void addFields_356_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROI ENTRY", "roiEntry", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DRUG", "drug", "POINTER", "0", "3", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "4", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ACTIVE?", "active", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ROI ADDED", "dateRoiAdded", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE ROI LAST UPDATED", "dateRoiLastUpdated", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "USER LAST UPDATING", "userLastUpdating", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE LAST USED", "dateLastUsed", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COMMENT", "comment", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_356_25_0(list);
    return new FileManDD.FileSchema("356.25", "CLAIMS TRACKING ROI", "^IBT(356.25,", List.copyOf(list));
  }

  private static void addFields_356_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROI ENTRY", "roiEntry", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SENSITIVE CONDITION", "sensitiveCondition", "SET_OF_CODES", "0", "3", "", List.of("1:DRUG ABUSE", "2:ALCOHOLISM/ALCOHOL ABUSE", "3:TESTING FOR OR INFECTION WITH HIV", "4:SICKLE CELL ANEMIA"), true));
    list.add(new FileManDD.FieldSpec(".04", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "REVOKED", "revoked", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COMMENT", "comment", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_356_26_0(list);
    return new FileManDD.FileSchema("356.26", "CLAIMS TRACKING ROI CONSENT", "^IBT(356.26,", List.copyOf(list));
  }

  private static void addFields_356_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "*GENERAL OR SPECIAL UNIT", "generalOrSpecialUnit", "SET_OF_CODES", "0", "2", "", List.of("1:SPECIAL UNIT CODE", "2:GENERAL UNIT"), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LEVEL OF CARE", "levelOfCare", "SET_OF_CODES", "0", "4", "", List.of("1:CRITICAL CARE", "2:ACUTE CARE - BODY SYSTEM", "3:ACUTE CARE - OTHER"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_356_3_0(list);
    return new FileManDD.FileSchema("356.3", "CLAIMS TRACKING SI/IS CATEGORIES", "^IBE(356.3,", List.copyOf(list));
  }

  private static void addFields_356_399_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLAIM TRACKING ID", "claimTrackingId", "POINTER", "0", "1", "356", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NUMBER", "billNumber", "POINTER", "0", "2", "399", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_356_399() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_356_399_0(list);
    return new FileManDD.FileSchema("356.399", "CLAIMS TRACKING/BILL", "^IBT(356.399,", List.copyOf(list));
  }

  private static void addFields_356_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SHORT NAME", "shortName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "FACTOR", "factor", "SET_OF_CODES", "0", "4", "", List.of("1:SOCIAL FACTORS", "2:ENVIRONMENTAL FACTORS", "3:SCHEDULING", "4:BED/SERVICE AVAILIBILITY", "5:PRACTITIONER FACTOR", "6:ADMINISTRATIVE", "7:COMMUNICATION PROBLEMS", "8:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".05", "DAY OR ADMISSION", "dayOrAdmission", "SET_OF_CODES", "0", "5", "", List.of("1:ADMISSION (NON-ACUTE)", "2:DAY(S) OF CARE (NON ACUTE)"), false));
    list.add(new FileManDD.FieldSpec("10", "REASON", "reason", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_356_4_0(list);
    return new FileManDD.FileSchema("356.4", "CLAIMS TRACKING NON-ACUTE CLASSIFICATIONS", "^IBE(356.4,", List.copyOf(list));
  }

  private static void addFields_356_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DRG", "drg", "POINTER", "0", "1", "80.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "YEAR", "year", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ALOS FOR INS. PURPOSES", "alosForInsPurposes", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_5_0(list);
    return new FileManDD.FileSchema("356.5", "CLAIMS TRACKING ALOS", "^IBE(356.5,", List.copyOf(list));
  }

  private static void addFields_356_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE CODE", "typeCode", "SET_OF_CODES", "0", "3", "", List.of("1:INPATIENT CARE", "2:OUTPATIENT CARE", "3:RX REFILL", "4:PROSTHETICS"), false));
    list.add(new FileManDD.FieldSpec(".04", "AUTOMATE BILLING", "automateBilling", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "BILLING CYCLE", "billingCycle", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DAYS DELAY", "daysDelay", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ENTRY CODE", "entryCode", "NUMBER", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_356_6_0(list);
    return new FileManDD.FileSchema("356.6", "CLAIMS TRACKING TYPE", "^IBE(356.6,", List.copyOf(list));
  }

  private static void addFields_356_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_7_0(list);
    return new FileManDD.FileSchema("356.7", "CLAIMS TRACKING ACTION", "^IBE(356.7,", List.copyOf(list));
  }

  private static void addFields_356_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ECME FLAG", "ecmeFlag", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "ECME PAPER FLAG", "ecmePaperFlag", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_356_8_0(list);
    return new FileManDD.FileSchema("356.8", "CLAIMS TRACKING NON-BILLABLE REASONS", "^IBE(356.8,", List.copyOf(list));
  }

  private static void addFields_356_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "BILLABLE FINDING", "billableFinding", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_356_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_356_85_0(list);
    return new FileManDD.FileSchema("356.85", "CLAIMS TRACKING BILLABLE FINDINGS", "^IBT(356.85,", List.copyOf(list));
  }

  private static void addFields_356_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION MOVEMENT", "admissionMovement", "POINTER", "0", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ONSET DATE THIS VISIT", "onsetDateThisVisit", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("1:PRIMARY", "2:SECONDARY", "3:ADMITTING"), false));
    list.add(new FileManDD.FieldSpec(".05", "POA INDICATOR", "poaIndicator", "SET_OF_CODES", "0", "5", "", List.of("Y:Yes", "N:No", "U:Insufficient Documentation", "W:Clinically Undetermined"), false));
  }

  private static FileManDD.FileSchema buildSchema_356_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_356_9_0(list);
    return new FileManDD.FileSchema("356.9", "INPATIENT DIAGNOSIS", "^IBT(356.9,", List.copyOf(list));
  }

  private static void addFields_356_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "POINTER", "0", "1", "80.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION MOVEMENT", "admissionMovement", "POINTER", "0", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PROCEDURE DATE", "procedureDate", "DATE_FM", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_356_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_356_91_0(list);
    return new FileManDD.FileSchema("356.91", "INPATIENT PROCEDURE", "^IBT(356.91,", List.copyOf(list));
  }

  private static void addFields_356_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "80.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION MOVEMENT", "admissionMovement", "POINTER", "0", "2", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE", "date", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ESTIMATED LENGTH OF STAY", "estimatedLengthOfStay", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DAYS REMAINING", "daysRemaining", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_356_93_0(list);
    return new FileManDD.FileSchema("356.93", "INPATIENT INTERIM DRG", "^IBT(356.93,", List.copyOf(list));
  }

  private static void addFields_356_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF CHANGE", "dateOfChange", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION MOVEMENT", "admissionMovement", "POINTER", "0", "2", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROVIDER", "provider", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE PROVIDER", "typeProvider", "SET_OF_CODES", "0", "4", "", List.of("1:ATTENDING", "2:PROVIDER", "3:ADMITTING"), true));
  }

  private static FileManDD.FileSchema buildSchema_356_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_356_94_0(list);
    return new FileManDD.FileSchema("356.94", "INPATIENT PROVIDERS", "^IBT(356.94,", List.copyOf(list));
  }

  private static void addFields_357_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIMPLEX/DUPLEX", "simplexDuplex", "SET_OF_CODES", "0", "2", "", List.of("0:SIMPLEX", "1:DUPLEX,LONG-EDGE BINDING", "2:DUPLEX,SHORT-EDGE BINDING"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF USE", "typeOfUse", "SET_OF_CODES", "0", "4", "", List.of("0:RESERVED FOR UTILITY", "1:OUTPATIENT ENCOUNTER FORM"), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPILED?", "compiled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES", "F:COMPILATION FAILED"), false));
    list.add(new FileManDD.FieldSpec(".06", "USE ICR?", "useIcr", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TOOLKIT", "toolkit", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNED/MANUAL DATA ENTRY", "scannedManualDataEntry", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:133 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODING SYSTEM UPDATES", "codingSystemUpdates", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_357_0(list);
    return new FileManDD.FileSchema("357", "ENCOUNTER FORM", "^IBE(357,", List.copyOf(list));
  }

  private static void addFields_357_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FORM", "form", "POINTER", "0", "2", "357", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BLOCK'S STARTING ROW", "blockSStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BLOCK'S STARTING COLUMN", "blockSStartingColumn", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WIDTH IN CHARACTERS", "widthInCharacters", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "HEIGHT IN LINES", "heightInLines", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "OUTLINE TYPE", "outlineType", "SET_OF_CODES", "0", "10", "", List.of("1:SOLID LINE", "2:INVISIBLE"), true));
    list.add(new FileManDD.FieldSpec(".11", "BLOCK HEADER", "blockHeader", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HEADER APPEARANCE", "headerAppearance", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "TOOLKIT ORDER", "toolkitOrder", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMPILED STRINGS", "compiledStrings", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMPILED VERTICAL LINES", "compiledVerticalLines", "MULTIPLE", "V", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPILED BUBBLES", "compiledBubbles", "MULTIPLE", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMPILED HAND PRINT FIELDS", "compiledHandPrintFields", "MULTIPLE", "H", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_357_1_0(list);
    return new FileManDD.FileSchema("357.1", "ENCOUNTER FORM BLOCK", "^IBE(357.1,", List.copyOf(list));
  }

  private static void addFields_357_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SUBCOLUMN HEADER APPEARANCE", "subcolumnHeaderAppearance", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COLUMN HEADER", "columnHeader", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COLUMN HEADER APPEARANCE", "columnHeaderAppearance", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBCOLUMNS SEPARATED WITH?", "subcolumnsSeparatedWith", "SET_OF_CODES", "0", "7", "", List.of("1:ONE SPACE", "2:TWO SPACES", "3:LINE", "4:SPACE/LINE/SPACE"), true));
    list.add(new FileManDD.FieldSpec(".08", "EXTRA LINES FOR SELECTIONS", "extraLinesForSelections", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GROUP HEADER APPEARANCE", "groupHeaderAppearance", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SELECTION INTERFACE", "selectionInterface", "POINTER", "0", "11", "357.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "UNDERLINE SELECTIONS?", "underlineSelections", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".13", "NUMBER OF COLUMNS", "numberOfColumns", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "NUMBER OF OTHER", "numberOfOther", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "WHAT TO ALLOCATE SPACE FOR", "whatToAllocateSpaceFor", "SET_OF_CODES", "0", "17", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".18", "WHAT TO SEND TO PCE", "whatToSendToPce", "SET_OF_CODES", "0", "18", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".19", "CLINICAL REMINDER DISPLAY TYPE", "clinicalReminderDisplayType", "SET_OF_CODES", "0", "19", "", List.of("1:DUE NOW ONLY", "2:ALL REMINDERS"), false));
    list.add(new FileManDD.FieldSpec("1", "LIST COLUMN", "listColumn", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBCOLUMN NUMBER", "subcolumnNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_357_2_0(list);
    return new FileManDD.FileSchema("357.2", "SELECTION LIST", "^IBE(357.2,", List.copyOf(list));
  }

  private static void addFields_357_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SELECTION ID", "selectionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLACE HOLDER ONLY", "placeHolderOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SELECTION GROUP", "selectionGroup", "POINTER", "0", "4", "357.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ORDER WITHIN GROUP", "printOrderWithinGroup", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PLACE HOLDER TEXT", "placeHolderText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USE AS SUBHEADER?", "useAsSubheader", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "STOP USING SUBHEADER?", "stopUsingSubheader", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "QUANTITY", "quantity", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCOLUMN VALUE", "subcolumnValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NARRATIVE TO SEND TO PCE", "narrativeToSendToPce", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLINICAL LEXICON ENTRY", "clinicalLexiconEntry", "POINTER", "2", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SECOND CODE", "secondCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "THIRD CODE", "thirdCode", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT MODIFIER", "cptModifier", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ICD CODE EDIT DATE/TIME", "icdCodeEditDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "ICD CHANGES MADE BY", "icdChangesMadeBy", "POINTER", "4", "2", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_357_3_0(list);
    return new FileManDD.FileSchema("357.3", "SELECTION", "^IBE(357.3,", List.copyOf(list));
  }

  private static void addFields_357_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "357.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVISIBLE", "invisible", "SET_OF_CODES", "0", "4", "", List.of("I:INVISIBLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_357_4_0(list);
    return new FileManDD.FileSchema("357.4", "SELECTION GROUP", "^IBE(357.4,", List.copyOf(list));
  }

  private static void addFields_357_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF DATA", "typeOfData", "POINTER", "0", "3", "357.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LAST ITEM INDICATOR", "lastItemIndicator", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "NUMBER ON LIST", "numberOnList", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TEXT LABEL", "textLabel", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TEXT LABEL APPEARANCE", "textLabelAppearance", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TEXT STARTING COLUMN", "textStartingColumn", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "TEXT STARTING ROW", "textStartingRow", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "NUMBER OF FORM LINES FOR TEXT", "numberOfFormLinesForText", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPACING OF TEXT LINES", "spacingOfTextLines", "SET_OF_CODES", "0", "13", "", List.of("1:SINGLE SPACED", "2:DOUBLE SPACED", "3:SINGLE, BUT DOUBLE IF BLANK"), false));
    list.add(new FileManDD.FieldSpec(".14", "WIDTH OF TEXT LINES", "widthOfTextLines", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBFIELD", "subfield", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_357_5_0(list);
    return new FileManDD.FileSchema("357.5", "DATA FIELD", "^IBE(357.5,", List.copyOf(list));
  }

  private static void addFields_357_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY POINT", "entryPoint", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CUSTODIAL PACKAGE", "custodialPackage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VARIABLE DATA?", "variableData", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ACTION TYPE", "actionType", "SET_OF_CODES", "0", "6", "", List.of("1:INPUT", "2:DISPLAY", "3:SELECTION", "4:PRINT REPORT"), true));
    list.add(new FileManDD.FieldSpec(".07", "DATA TYPE", "dataType", "SET_OF_CODES", "0", "7", "", List.of("1:SINGLE VALUE", "2:RECORD", "3:LIST OF SINGLE VALUES", "4:LIST OF RECORDS", "5:WORD PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".08", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AVAILABLE? (Y/N)", "availableYN", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "HEALTH SUMMARY?", "healthSummary", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "TYPE OF HEALTH SUMMARY", "typeOfHealthSummary", "POINTER", "0", "11", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TOOLKIT MEMBER?", "toolkitMember", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "PACKAGE INTERFACE FOR INPUT", "packageInterfaceForInput", "POINTER", "0", "13", "357.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "DO NOT USE DFN AS A SUBSCRIPT", "doNotUseDfnAsASubscript", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "ALLOWED OBJECT USE", "allowedObjectUse", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ASK FOR ADDITIONAL NARRATIVE", "askForAdditionalNarrative", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "ASK FOR CLINICAL LEXICON", "askForClinicalLexicon", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "DQ REQUIRED", "dqRequired", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "ASK FOR CLINICAL REMINDERS", "askForClinicalReminders", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "ASK FOR CPT MODIFIERS?", "askForCptModifiers", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "ICD CODING SYSTEM", "icdCodingSystem", "POINTER", "0", "22", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PIECE 1 DESCRIPTIVE NAME", "piece1DescriptiveName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PIECE 1 MAXIMUM LENGTH", "piece1MaximumLength", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "PIECE 1 RECOMMENDED HEADER", "piece1RecommendedHeader", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "IS PIECE 1 DISPLAYABLE?", "isPiece1Displayable", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.18", "EXPORT SELECTIONS/CHOICES?", "exportSelectionsChoices", "SET_OF_CODES", "2", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "USER LOOKUP", "userLookup", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ENTRY ACTION", "entryAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "EXIT ACTION", "exitAction", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROTECTED LOCAL VARIABLES", "protectedLocalVariables", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRED LOCAL VARIABLES", "requiredLocalVariables", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PCE DIM INPUT TRANSFORM", "pceDimInputTransform", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HELP TEXT", "helpText", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VALIDATOR", "validator", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "PCE DIM NODE", "pceDimNode", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "PCE DIM PIECE, VALUE", "pceDimPieceValue", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.03", "PCE DIM PIECE, NARRATIVE", "pceDimPieceNarrative", "NUMBER", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "PCE DIM PIECE, HEADER", "pceDimPieceHeader", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "PCE DIM PIECE, DATA QUALIFIER", "pceDimPieceDataQualifier", "NUMBER", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.06", "PCE DIM PIECE, QUANTITY", "pceDimPieceQuantity", "NUMBER", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ALLOWABLE QUALIFIERS", "allowableQualifiers", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PCE DIM OUTPUT TRANSFORM", "pceDimOutputTransform", "STRING", "14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATA DESCRIPTION", "dataDescription", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "ALLOW INPUT OF NARRATIVE?", "allowInputOfNarrative", "SET_OF_CODES", "16", "1", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.2", "NARRATIVE DATA TYPE", "narrativeDataType", "POINTER", "16", "2", "359.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "NARRATIVE HEADER", "narrativeHeader", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "ALLOW INPUT OF PRIMARY VALUE?", "allowInputOfPrimaryValue", "SET_OF_CODES", "16", "5", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.6", "PRIMARY VALUE DATA TYPE", "primaryValueDataType", "POINTER", "16", "6", "359.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "PRIMARY VALUE HEADER", "primaryValueHeader", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ALLOW MULTIPLIERS", "allowMultipliers", "SET_OF_CODES", "16", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16.9", "ALLOW INPUT OF MULTIPLE CODES?", "allowInputOfMultipleCodes", "SET_OF_CODES", "16", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "SELECTOR", "selector", "STRING", "17", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MANUAL DATA ENTRY ROUTINE", "manualDataEntryRoutine", "STRING", "18", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXTERNAL DISPLAY VALUES", "externalDisplayValues", "STRING", "19", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PASS DQ AS VALUE", "passDqAsValue", "SET_OF_CODES", "20", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "PCE DIM PIECE, VARIABLE VALUE", "pceDimPieceVariableValue", "STRING", "21", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_357_6_0(list);
    return new FileManDD.FileSchema("357.6", "PACKAGE INTERFACE", "^IBE(357.6,", List.copyOf(list));
  }

  private static void addFields_357_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINE STARTING COLUMN", "lineStartingColumn", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LINE STARTING ROW", "lineStartingRow", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "4", "", List.of("H:HORIZONTAL", "V:VERTICAL"), true));
    list.add(new FileManDD.FieldSpec(".05", "LENGTH", "length", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "BLOCK", "block", "POINTER", "0", "6", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF LINES", "numberOfLines", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LINE SPACING", "lineSpacing", "SET_OF_CODES", "0", "8", "", List.of("s:SINGLE", "d:DOUBLE", "t:TRIPLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_357_7_0(list);
    return new FileManDD.FileSchema("357.7", "FORM LINE", "^IBE(357.7,", List.copyOf(list));
  }

  private static void addFields_357_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "357.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TEXT AREA STARTING COLUMN", "textAreaStartingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TEXT AREA STARTING ROW", "textAreaStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TEXT WIDTH", "textWidth", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TEXT HEIGHT", "textHeight", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_8_0(list);
    return new FileManDD.FileSchema("357.8", "TEXT AREA", "^IBE(357.8,", List.copyOf(list));
  }

  private static void addFields_357_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY STRING", "displayString", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOOL KIT MEMBER?", "toolKitMember", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "REQUIRES SPECIAL PROCEDURE?", "requiresSpecialProcedure", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_357_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_357_91_0(list);
    return new FileManDD.FileSchema("357.91", "MARKING AREA TYPE", "^IBE(357.91,", List.copyOf(list));
  }

  private static void addFields_357_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT CONDITION", "printCondition", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_357_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_357_92_0(list);
    return new FileManDD.FileSchema("357.92", "PRINT CONDITIONS", "^IBE(357.92,", List.copyOf(list));
  }

  private static void addFields_358_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIMPLEX/DUPLEX", "simplexDuplex", "SET_OF_CODES", "0", "2", "", List.of("0:SIMPLEX", "1:DUPLEX,LONG-EDGE BINDING", "2:DUPLEX,SHORT-EDGE BINDING"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF USE", "typeOfUse", "SET_OF_CODES", "0", "4", "", List.of("0:RESERVED FOR UTILITY", "1:OUTPATIENT ENCOUNTER FORM"), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPILED?", "compiled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES", "F:COMPILATION FAILED"), false));
    list.add(new FileManDD.FieldSpec(".06", "USE ICR?", "useIcr", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TOOL KIT", "toolKit", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNABLE?", "scannable", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:132 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPORT NOTES", "exportNotes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_358_0(list);
    return new FileManDD.FileSchema("358", "IMP/EXP ENCOUNTER FORM", "^IBE(358,", List.copyOf(list));
  }

  private static void addFields_358_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FORM", "form", "POINTER", "0", "2", "358", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BLOCK'S STARTING ROW", "blockSStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "BLOCK'S STARTING COLUMN", "blockSStartingColumn", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WIDTH IN CHARACTERS", "widthInCharacters", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "HEIGHT IN LINES", "heightInLines", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "OUTLINE TYPE", "outlineType", "SET_OF_CODES", "0", "10", "", List.of("1:SOLID LINE", "2:INVISIBLE"), true));
    list.add(new FileManDD.FieldSpec(".11", "BLOCK HEADER", "blockHeader", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HEADER APPEARANCE", "headerAppearance", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "TOOL KIT ORDER", "toolKitOrder", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXPORT NOTES", "exportNotes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_358_1_0(list);
    return new FileManDD.FileSchema("358.1", "IMP/EXP ENCOUNTER FORM BLOCK", "^IBE(358.1,", List.copyOf(list));
  }

  private static void addFields_358_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SUBCOLUMN HEADER APPEARANCE", "subcolumnHeaderAppearance", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COLUMN HEADER", "columnHeader", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COLUMN HEADER APPEARANCE", "columnHeaderAppearance", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SUBCOLUMNS SEPARATED WITH?", "subcolumnsSeparatedWith", "SET_OF_CODES", "0", "7", "", List.of("1:ONE SPACE", "2:TWO SPACES", "3:LINE", "4:SPACE/LINE/SPACE"), true));
    list.add(new FileManDD.FieldSpec(".08", "EXTRA LINES FOR SELECTIONS", "extraLinesForSelections", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GROUP HEADER APPEARANCE", "groupHeaderAppearance", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SELECTION ROUTINE", "selectionRoutine", "POINTER", "0", "11", "358.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "UNDERLINE SELECTIONS?", "underlineSelections", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".13", "NUMBER OF COLUMNS", "numberOfColumns", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "NUMBER OF OTHER", "numberOfOther", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "WHAT TO ALLOCATE SPACE FOR", "whatToAllocateSpaceFor", "SET_OF_CODES", "0", "17", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".18", "WHAT TO SEND TO PCE", "whatToSendToPce", "SET_OF_CODES", "0", "18", "", List.of("1:NARRATIVE ONLY", "2:CODE ONLY", "3:NARRATIVE AND CODE"), false));
    list.add(new FileManDD.FieldSpec(".19", "CLINICAL REMINDER DISPLAY TYPE", "clinicalReminderDisplayType", "SET_OF_CODES", "0", "19", "", List.of("1:DUE NOW ONLY", "2:ALL REMINDERS"), false));
    list.add(new FileManDD.FieldSpec("1", "LIST COLUMN", "listColumn", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBCOLUMN NUMBER", "subcolumnNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_358_2_0(list);
    return new FileManDD.FileSchema("358.2", "IMP/EXP SELECTION LIST", "^IBE(358.2,", List.copyOf(list));
  }

  private static void addFields_358_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SELECTION ID", "selectionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLACE HOLDER ONLY", "placeHolderOnly", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "358.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SELECTION GROUP", "selectionGroup", "POINTER", "0", "4", "358.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PRINT ORDER WITHIN GROUP", "printOrderWithinGroup", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PLACE HOLDER TEXT", "placeHolderText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "USE AS PLACE HOLDER", "useAsPlaceHolder", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "END USE AS SUBHEADER?", "endUseAsSubheader", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "QUANTITY", "quantity", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SUBCOLUMN VALUE", "subcolumnValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NARRATIVE TO SEND TO PCE", "narrativeToSendToPce", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLINICAL LEXICON ENTRY", "clinicalLexiconEntry", "POINTER", "2", "2", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "SECOND CODE", "secondCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "THIRD CODE", "thirdCode", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT MODIFIER", "cptModifier", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_358_3_0(list);
    return new FileManDD.FileSchema("358.3", "IMP/EXP SELECTION", "^IBE(358.3,", List.copyOf(list));
  }

  private static void addFields_358_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT ORDER", "printOrder", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SELECTION LIST", "selectionList", "POINTER", "0", "3", "358.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INVISIBLE", "invisible", "SET_OF_CODES", "0", "4", "", List.of("I:INVISIBLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_358_4_0(list);
    return new FileManDD.FileSchema("358.4", "IMP/EXP SELECTION GROUP", "^IBE(358.4,", List.copyOf(list));
  }

  private static void addFields_358_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF DATA", "typeOfData", "POINTER", "0", "3", "358.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LAST ITEM INDICATOR", "lastItemIndicator", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "NUMBER ON LIST", "numberOnList", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TEXT LABEL", "textLabel", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TEXT LABEL APPEARANCE", "textLabelAppearance", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TEXT STARTING COLUMN", "textStartingColumn", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "TEXT STARTING ROW", "textStartingRow", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "NUMBER OF FORM LINES FOR TEXT", "numberOfFormLinesForText", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPACING OF TEXT LINES", "spacingOfTextLines", "SET_OF_CODES", "0", "13", "", List.of("1:SINGLE SPACED", "2:DOUBLE SPACED", "3:SINGLE, BUT DOUBLE IF BLANK"), false));
    list.add(new FileManDD.FieldSpec(".14", "WIDTH OF TEXT LINES", "widthOfTextLines", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBFIELD", "subfield", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_358_5_0(list);
    return new FileManDD.FileSchema("358.5", "IMP/EXP DATA FIELD", "^IBE(358.5,", List.copyOf(list));
  }

  private static void addFields_358_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY POINT", "entryPoint", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CUSTODIAL PACKAGE", "custodialPackage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VARIABLE DATA?", "variableData", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ACTION TYPE", "actionType", "SET_OF_CODES", "0", "6", "", List.of("1:INPUT", "2:DISPLAY", "3:SELECTION", "4:PRINT REPORT"), true));
    list.add(new FileManDD.FieldSpec(".07", "DATA TYPE", "dataType", "SET_OF_CODES", "0", "7", "", List.of("1:SINGLE VALUE", "2:RECORD", "3:LIST OF SINGLE VALUES", "4:LIST OF RECORDS", "5:WORD PROCESSING"), false));
    list.add(new FileManDD.FieldSpec(".08", "PRINT COMPLETE", "printComplete", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AVAILABLE? (Y/N)", "availableYN", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".1", "HEALTH SUMMARY?", "healthSummary", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "TYPE OF HEALTH SUMMARY", "typeOfHealthSummary", "POINTER", "0", "11", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TOOLKIT MEMBER?", "toolkitMember", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "PACKAGE INTERFACE FOR INPUT", "packageInterfaceForInput", "POINTER", "0", "13", "358.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DYNAMIC SELECTIONS", "dynamicSelections", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "DO NOT USE DFN AS A SUBSCRIPT", "doNotUseDfnAsASubscript", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "ALLOWED OBJECT USE", "allowedObjectUse", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ASK FOR ADDITIONAL NARRATIVE", "askForAdditionalNarrative", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "ASK FOR CLINICAL LEXICON", "askForClinicalLexicon", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "DQ REQUIRED", "dqRequired", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".2", "ASK FOR CLINICAL REMINDERS", "askForClinicalReminders", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "ASK FOR CPT MODIFIERS?", "askForCptModifiers", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PIECE 1 DESCRIPTIVE NAME", "piece1DescriptiveName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PIECE 1 MAXIMUM LENGTH", "piece1MaximumLength", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "PIECE 2 DESCRIPTIVE NAME", "piece2DescriptiveName", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "WHAT IS ITS MAXIMUM LENGTH?", "whatIsItsMaximumLength", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "PIECE 3 DESCRIPTIVE NAME", "piece3DescriptiveName", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "PIECE 3 MAXIMUM LENGTH", "piece3MaximumLength", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "PIECE 4 DESCRIPTIVE NAME", "piece4DescriptiveName", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PIECE 4 MAXIMUM LENGTH", "piece4MaximumLength", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "PIECE 5 DESCRIPTIVE NAME", "piece5DescriptiveName", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PIECE 5 MAXIMUM LENGTH", "piece5MaximumLength", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "PIECE 6 DESCRIPTIVE NAME", "piece6DescriptiveName", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "PIECE 6 MAXIMUM LENGTH", "piece6MaximumLength", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "PIECE 7 DESCRIPTIVE NAME", "piece7DescriptiveName", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.14", "PIECE 7 MAXIMUM LENGTH", "piece7MaximumLength", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "PIECE 1 RECOMMENDED HEADER", "piece1RecommendedHeader", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "IS PIECE 1 DISPLAYABLE?", "isPiece1Displayable", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.18", "EXPORT SELECTIONS/CHOICES?", "exportSelectionsChoices", "SET_OF_CODES", "2", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "USER LOOKUP", "userLookup", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ENTRY ACTION", "entryAction", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "EXIT ACTION", "exitAction", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROTECTED LOCAL VARIABLES", "protectedLocalVariables", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUIRED LOCAL VARIABLES", "requiredLocalVariables", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "PIECE 1 NODE", "piece1Node", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "PIECE 2 NODE", "piece2Node", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "PIECE 3 NODE", "piece3Node", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "PIECE 4 NODE", "piece4Node", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "PIECE 5 NODE", "piece5Node", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "PIECE 6 NODE", "piece6Node", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "PIECE 7 NODE", "piece7Node", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PCE DIM INPUT TRANSFORM", "pceDimInputTransform", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HELP TEXT", "helpText", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "VALIDATOR", "validator", "STRING", "11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "PCE DIM NODE", "pceDimNode", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "PCE DIM PIECE, VALUE", "pceDimPieceValue", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.03", "PCE DIM PIECE, NARRATIVE", "pceDimPieceNarrative", "NUMBER", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "PCE DIM PIECE, HEADER", "pceDimPieceHeader", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "PCE DIM PIECE, DATA QUALIFIER", "pceDimPieceDataQualifier", "NUMBER", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.06", "PCE DIM PIECE, QUANTITY", "pceDimPieceQuantity", "NUMBER", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ALLOWABLE QUALIFIERS", "allowableQualifiers", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PCE DIM OUTPUT TRANSFORM", "pceDimOutputTransform", "STRING", "14", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATA DESCRIPTION", "dataDescription", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "ALLOW INPUT OF NARRATIVE?", "allowInputOfNarrative", "SET_OF_CODES", "16", "1", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.2", "NARRATIVE DATA TYPE", "narrativeDataType", "POINTER", "16", "2", "358.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "NARRATIVE HEADER", "narrativeHeader", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "ALLOW INPUT OF PRIMARY VALUE?", "allowInputOfPrimaryValue", "SET_OF_CODES", "16", "5", "", List.of("n:NO", "o:OPTIONAL", "r:REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("16.6", "PRIMARY VALUE DATA TYPE", "primaryValueDataType", "POINTER", "16", "6", "358.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "PRIMARY VALUE HEADER", "primaryValueHeader", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "ALLOW MULTIPLIERS", "allowMultipliers", "SET_OF_CODES", "16", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16.9", "ALLOW INPUT OF MULTIPLE CODES?", "allowInputOfMultipleCodes", "SET_OF_CODES", "16", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "SELECTOR", "selector", "STRING", "17", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MANUAL DATA ENTRY ROUTINE", "manualDataEntryRoutine", "STRING", "18", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXTERNAL DISPLAY VALUES", "externalDisplayValues", "STRING", "19", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PASS DQ AS VALUE", "passDqAsValue", "SET_OF_CODES", "20", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("21", "PCE DIM PIECE, VARIABLE VALUE", "pceDimPieceVariableValue", "STRING", "21", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(76);
    addFields_358_6_0(list);
    return new FileManDD.FileSchema("358.6", "IMP/EXP PACKAGE INTERFACE", "^IBE(358.6,", List.copyOf(list));
  }

  private static void addFields_358_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINE STARTING COLUMN", "lineStartingColumn", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LINE STARTING ROW", "lineStartingRow", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "4", "", List.of("H:HORIZONTAL", "V:VERTICAL"), true));
    list.add(new FileManDD.FieldSpec(".05", "LENGTH", "length", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "BLOCK", "block", "POINTER", "0", "6", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF LINES", "numberOfLines", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "LINE SPACING", "lineSpacing", "SET_OF_CODES", "0", "8", "", List.of("s:SINGLE", "d:DOUBLE", "t:TRIPLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_358_7_0(list);
    return new FileManDD.FileSchema("358.7", "IMP/EXP FORM LINE", "^IBE(358.7,", List.copyOf(list));
  }

  private static void addFields_358_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCK", "block", "POINTER", "0", "2", "358.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TEXT AREA STARTING COLUMN", "textAreaStartingColumn", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TEXT AREA STARTING ROW", "textAreaStartingRow", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TEXT WIDTH", "textWidth", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TEXT HEIGHT", "textHeight", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_358_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_358_8_0(list);
    return new FileManDD.FileSchema("358.8", "IMP/EXP TEXT AREA", "^IBE(358.8,", List.copyOf(list));
  }

  private static void addFields_358_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPLAY STRING", "displayString", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TOOL KIT MEMBER?", "toolKitMember", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "REQUIRES SPECIAL PROCEDURE?", "requiresSpecialProcedure", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_358_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_358_91_0(list);
    return new FileManDD.FileSchema("358.91", "IMP/EXP MARKING AREA", "^IBE(358.91,", List.copyOf(list));
  }

  private static void addFields_36_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW MULTIPLE BEDSECTIONS", "allowMultipleBedsections", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "DIFFERENT REVENUE CODES TO USE", "differentRevenueCodesToUse", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ONE OPT. VISIT ON BILL ONLY", "oneOptVisitOnBillOnly", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "AMBULATORY SURG. REV. CODE", "ambulatorySurgRevCode", "POINTER", "0", "9", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ATTENDING PHYSICIAN ID.", "attendingPhysicianId", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "*HOSPITAL PROVIDER NUMBER", "hospitalProviderNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", ".11", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "BILLING COMPANY NAME", "billingCompanyName", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".119", "FAX NUMBER", "faxNumber", "STRING", ".11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "FILING TIME FRAME", "filingTimeFrame", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".121", "CLAIMS (INPT) STREET ADDRESS 1", "claimsInptStreetAddress1", "STRING", ".12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "CLAIMS (INPT) STREET ADDRESS 2", "claimsInptStreetAddress2", "STRING", ".12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".123", "CLAIMS (INPT) STREET ADDRESS 3", "claimsInptStreetAddress3", "STRING", ".12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".124", "CLAIMS (INPT) PROCESS CITY", "claimsInptProcessCity", "STRING", ".12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "CLAIMS (INPT) PROCESS STATE", "claimsInptProcessState", "POINTER", ".12", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".126", "CLAIMS (INPT) PROCESS ZIP", "claimsInptProcessZip", "STRING", ".12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".127", "CLAIMS (INPT) COMPANY NAME", "claimsInptCompanyName", "POINTER", ".12", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".128", "ANOTHER CO. PROCESS IP CLAIMS?", "anotherCoProcessIpClaims", "SET_OF_CODES", ".12", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".129", "CLAIMS (INPT) FAX", "claimsInptFax", "STRING", ".12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "TYPE OF COVERAGE", "typeOfCoverage", "POINTER", "0", "13", "355.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "PHONE NUMBER", "phoneNumber", "STRING", ".13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1311", "CLAIMS (RX) PHONE NUMBER", "claimsRxPhoneNumber", "STRING", ".13", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", ".13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "PRECERTIFICATION PHONE NUMBER", "precertificationPhoneNumber", "STRING", ".13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1331", "PRECERTIFICATION PORTAL", "precertificationPortal", "STRING", ".13", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".134", "VERIFICATION PHONE NUMBER", "verificationPhoneNumber", "STRING", ".13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".135", "CLAIMS (INPT) PHONE NUMBER", "claimsInptPhoneNumber", "STRING", ".13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".136", "CLAIMS (OPT) PHONE NUMBER", "claimsOptPhoneNumber", "STRING", ".13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".137", "APPEALS PHONE NUMBER", "appealsPhoneNumber", "STRING", ".13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".138", "INQUIRY PHONE NUMBER", "inquiryPhoneNumber", "STRING", ".13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".139", "PRECERT COMPANY NAME", "precertCompanyName", "POINTER", ".13", "9", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".141", "APPEALS ADDRESS ST. [LINE 1]", "appealsAddressStLine1", "STRING", ".14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".142", "APPEALS ADDRESS ST. [LINE 2]", "appealsAddressStLine2", "STRING", ".14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".143", "APPEALS ADDRESS ST. [LINE 3]", "appealsAddressStLine3", "STRING", ".14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".144", "APPEALS ADDRESS CITY", "appealsAddressCity", "STRING", ".14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".145", "APPEALS ADDRESS STATE", "appealsAddressState", "POINTER", ".14", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".146", "APPEALS ADDRESS ZIP", "appealsAddressZip", "STRING", ".14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".147", "APPEALS COMPANY NAME", "appealsCompanyName", "POINTER", ".14", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".148", "ANOTHER CO. PROCESS APPEALS?", "anotherCoProcessAppeals", "SET_OF_CODES", ".14", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".149", "APPEALS FAX", "appealsFax", "STRING", ".14", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRESCRIPTION REFILL REV. CODE", "prescriptionRefillRevCode", "POINTER", "0", "15", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".151", "INQUIRY ADDRESS ST. [LINE 1]", "inquiryAddressStLine1", "STRING", ".15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".152", "INQUIRY ADDRESS ST. [LINE 2]", "inquiryAddressStLine2", "STRING", ".15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".153", "INQUIRY ADDRESS ST. [LINE 3]", "inquiryAddressStLine3", "STRING", ".15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".154", "INQUIRY ADDRESS CITY", "inquiryAddressCity", "STRING", ".15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".155", "INQUIRY ADDRESS STATE", "inquiryAddressState", "POINTER", ".15", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".156", "INQUIRY ADDRESS ZIP CODE", "inquiryAddressZipCode", "STRING", ".15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".157", "INQUIRY COMPANY NAME", "inquiryCompanyName", "POINTER", ".15", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".158", "ANOTHER CO. PROCESS INQUIRIES?", "anotherCoProcessInquiries", "SET_OF_CODES", ".15", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".159", "INQUIRY FAX", "inquiryFax", "STRING", ".15", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REPOINT PATIENTS TO", "repointPatientsTo", "POINTER", "0", "16", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".161", "CLAIMS (OPT) STREET ADDRESS 1", "claimsOptStreetAddress1", "STRING", ".16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".162", "CLAIMS (OPT) STREET ADDRESS 2", "claimsOptStreetAddress2", "STRING", ".16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".163", "CLAIMS (OPT) STREET ADDRESS 3", "claimsOptStreetAddress3", "STRING", ".16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".164", "CLAIMS (OPT) PROCESS CITY", "claimsOptProcessCity", "STRING", ".16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".165", "CLAIMS (OPT) PROCESS STATE", "claimsOptProcessState", "POINTER", ".16", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".166", "CLAIMS (OPT) PROCESS ZIP", "claimsOptProcessZip", "STRING", ".16", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".167", "CLAIMS (OPT) COMPANY NAME", "claimsOptCompanyName", "POINTER", ".16", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".168", "ANOTHER CO. PROCESS OP CLAIMS?", "anotherCoProcessOpClaims", "SET_OF_CODES", ".16", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".169", "CLAIMS (OPT) FAX", "claimsOptFax", "STRING", ".16", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PROFESSIONAL PROVIDER NUMBER", "professionalProviderNumber", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".178", "ANOTHER CO. PROCESS PRECERTS?", "anotherCoProcessPrecerts", "SET_OF_CODES", ".17", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "STANDARD FTF", "standardFtf", "POINTER", "0", "18", "355.13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".181", "CLAIMS (RX) STREET ADDRESS 1", "claimsRxStreetAddress1", "STRING", ".18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".182", "CLAIMS (RX) STREET ADDRESS 2", "claimsRxStreetAddress2", "STRING", ".18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".183", "CLAIMS (RX) STREET ADDRESS 3", "claimsRxStreetAddress3", "STRING", ".18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".184", "CLAIMS (RX) CITY", "claimsRxCity", "STRING", ".18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".185", "CLAIMS (RX) STATE", "claimsRxState", "POINTER", ".18", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".186", "CLAIMS (RX) ZIP", "claimsRxZip", "STRING", ".18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".187", "CLAIMS (RX) COMPANY NAME", "claimsRxCompanyName", "POINTER", ".18", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".188", "ANOTHER CO. PROCESS RX CLAIMS?", "anotherCoProcessRxClaims", "SET_OF_CODES", ".18", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".189", "CLAIMS (RX) FAX", "claimsRxFax", "STRING", ".18", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "STANDARD FTF VALUE", "standardFtfValue", "NUMBER", "0", "19", "", List.of(), false));
  }

  private static void addFields_36_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".191", "CLAIMS (DENTAL) STREET ADDR 1", "claimsDentalStreetAddr1", "STRING", ".19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1911", "CLAIMS (DENTAL) PHONE NUMBER", "claimsDentalPhoneNumber", "STRING", ".19", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".192", "CLAIMS (DENTAL) STREET ADDR 2", "claimsDentalStreetAddr2", "STRING", ".19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".193", "BLANK", "blank", "STRING", ".19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".194", "CLAIMS (DENTAL) PROCESS CITY", "claimsDentalProcessCity", "STRING", ".19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".195", "CLAIMS (DENTAL) PROCESS STATE", "claimsDentalProcessState", "POINTER", ".19", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".196", "CLAIMS (DENTAL) PROCESS ZIP", "claimsDentalProcessZip", "STRING", ".19", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".197", "CLAIMS (DENTAL) COMPANY NAME", "claimsDentalCompanyName", "POINTER", ".19", "7", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".198", "ANOTHER CO. PROC DENT CLAIMS?", "anotherCoProcDentClaims", "SET_OF_CODES", ".19", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".199", "CLAIMS (DENTAL) FAX", "claimsDentalFax", "STRING", ".19", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REIMBURSE?", "reimburse", "SET_OF_CODES", "0", "2", "", List.of("Y:WILL REIMBURSE", "*:WILL REIMBURSE IF TREATED UNDER VAR 6046(C) OR VAR 6060.2(A)", "**:DEPENDS ON POLICY, CHECK WITH COMPANY", "N:WILL NOT REIMBURSE"), true));
    list.add(new FileManDD.FieldSpec("2", "SIGNATURE REQUIRED ON BILL?", "signatureRequiredOnBill", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("3.01", "TRANSMIT ELECTRONICALLY", "transmitElectronically", "SET_OF_CODES", "3", "1", "", List.of("1:YES-LIVE", "2:YES-TEST"), true));
    list.add(new FileManDD.FieldSpec("3.02", "EDI ID NUMBER - PROF", "ediIdNumberProf", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "BIN NUMBER", "binNumber", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "EDI ID NUMBER - INST", "ediIdNumberInst", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "LAST EXTRACT DATE FOR TEST", "lastExtractDateForTest", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "MAX NUMBER TEST BILLS PER DAY", "maxNumberTestBillsPerDay", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "NUMBER TEST BILLS FOR LAST DT", "numberTestBillsForLastDt", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "ELECTRONIC INSURANCE TYPE", "electronicInsuranceType", "SET_OF_CODES", "3", "9", "", List.of("1:HMO", "2:COMMERCIAL", "3:MEDICARE", "4:MEDICAID", "5:GROUP POLICY", "9:OTHER"), false));
    list.add(new FileManDD.FieldSpec("3.1", "PAYER", "payer", "POINTER", "3", "10", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.13", "INS COMPANY LINK TYPE", "insCompanyLinkType", "SET_OF_CODES", "3", "13", "", List.of("P:PARENT", "C:CHILD"), false));
    list.add(new FileManDD.FieldSpec("3.14", "INS COMPANY LINK PARENT", "insCompanyLinkParent", "POINTER", "3", "14", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.15", "EDI ID NUMBER - DENTAL", "ediIdNumberDental", "STRING", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "PERF PROV SECOND ID TYPE 1500", "perfProvSecondIdType1500", "POINTER", "4", "1", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "PERF PROV SECOND ID TYPE UB", "perfProvSecondIdTypeUb", "POINTER", "4", "2", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "SECONDARY ID REQUIREMENTS", "secondaryIdRequirements", "SET_OF_CODES", "4", "3", "", List.of("0:NONE REQUIRED", "1:CMS-1500 REQUIRED", "2:UB-04 REQUIRED", "3:BOTH UB-04 AND CMS-1500 REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("4.04", "REF PROV SEC ID DEF CMS-1500", "refProvSecIdDefCms1500", "POINTER", "4", "4", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "REF PROV SEC ID REQ ON CLAIMS", "refProvSecIdReqOnClaims", "SET_OF_CODES", "4", "5", "", List.of("1:CMS-1500", "0:NONE"), false));
    list.add(new FileManDD.FieldSpec("4.06", "ATT/REND ID BILL SEC ID PROF", "attRendIdBillSecIdProf", "SET_OF_CODES", "4", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.07", "*SEND LAB OR FAC IDS FOR VAMC", "sendLabOrFacIdsForVamc", "SET_OF_CODES", "4", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.08", "ATT/REND ID BILL SEC ID INST", "attRendIdBillSecIdInst", "SET_OF_CODES", "4", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.09", "PERF PROV CARE UNIT PROMPT", "perfProvCareUnitPrompt", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "DELETE 2006 4.1", "delete200641", "POINTER", "4", "10", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "*USE VAMC AS BILL PROV ON 1500", "useVamcAsBillProvOn1500", "SET_OF_CODES", "4", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.12", "*USE VAMC AS BILL PROV ON UB04", "useVamcAsBillProvOnUb04", "SET_OF_CODES", "4", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.13", "*USE BILL PROV VAMC ADDRESS", "useBillProvVamcAddress", "SET_OF_CODES", "4", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.01", "SCHEDULED FOR DELETION", "scheduledForDeletion", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5.02", "REPOINT DELETED COMPANY TO", "repointDeletedCompanyTo", "POINTER", "5", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "EDI INST SECONDARY ID QUAL(1)", "ediInstSecondaryIdQual1", "SET_OF_CODES", "6", "1", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.02", "EDI INST SECONDARY ID(1)", "ediInstSecondaryId1", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "EDI INST SECONDARY ID QUAL(2)", "ediInstSecondaryIdQual2", "SET_OF_CODES", "6", "3", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.04", "EDI INST SECONDARY ID(2)", "ediInstSecondaryId2", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "EDI PROF SECONDARY ID QUAL(1)", "ediProfSecondaryIdQual1", "SET_OF_CODES", "6", "5", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.06", "EDI PROF SECONDARY ID(1)", "ediProfSecondaryId1", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "EDI PROF SECONDARY ID QUAL(2)", "ediProfSecondaryIdQual2", "SET_OF_CODES", "6", "7", "", List.of("2U:PAYER ID #", "FY:CLAIM OFFICE #", "NF:NAIC CODE", "TJ:FED TAXPAYER #"), false));
    list.add(new FileManDD.FieldSpec("6.08", "EDI PROF SECONDARY ID(2)", "ediProfSecondaryId2", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.09", "PRINT SEC/TERT AUTO CLAIMS?", "printSecTertAutoClaims", "SET_OF_CODES", "6", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6.1", "PRINT SEC MED CLAIMS W/O MRA?", "printSecMedClaimsWOMra", "SET_OF_CODES", "6", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.01", "EDI - UMO (278) ID", "ediUmo278Id", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "HPID/OEID", "hpidOeid", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "CHP/SHP", "chpShp", "SET_OF_CODES", "8", "2", "", List.of("C:Controlling Health Plan (CHP)", "S:Subhealth Plan (SHP)"), false));
    list.add(new FileManDD.FieldSpec("8.03", "PARENT CHP (HPID)", "parentChpHpid", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "NIF ID", "nifId", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SYNONYM", "synonym", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REMARKS", "remarks", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PLAN TYPES NO BILL PRV SEC ID", "planTypesNoBillPrvSecId", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ALTERNATE INST PAYER ID TYPE", "alternateInstPayerIdType", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ALTERNATE PROF PAYER ID TYPE", "alternateProfPayerIdType", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "277EDI ID NUMBER", "f17_277ediIdNumber", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("580950.01", "COLLECTIONS DOLLAR LIMIT", "collectionsDollarLimit", "STRING", "AJK1UB", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_36() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(141);
    addFields_36_0(list);
    addFields_36_1(list);
    return new FileManDD.FileSchema("36", "INSURANCE COMPANY", "^DIC(36,", List.copyOf(list));
  }

  private static void addFields_360_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FB AUTHORIZATION ", "fbAuthorization", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "AUTH DELETION DATE/TIME ", "authDeletionDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INITIAL TREATMENT DATE", "initialTreatmentDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "CLAIMS TRACKING ENTRY NUMBER", "claimsTrackingEntryNumber", "POINTER", "1", "1", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "BILL/CLAIMS", "billClaims", "POINTER", "1", "2", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INVOICE NUMBER", "invoiceNumber", "POINTER", "1", "3", "162.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "INTEGRATED BILLING ACTION", "integratedBillingAction", "POINTER", "1", "4", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "IV QUEUE", "ivQueue", "SET_OF_CODES", "2", "1", "", List.of("IV:IV QUEUE", "XX:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("2.02", "UR QUEUE", "urQueue", "SET_OF_CODES", "2", "2", "", List.of("UR:UR QUEUE", "XX:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("2.03", "FR QUEUE", "frQueue", "SET_OF_CODES", "2", "3", "", List.of("FR:FR QUEUE", "XX:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("2.04", "SC QUEUE", "scQueue", "SET_OF_CODES", "2", "4", "", List.of("SC:SC QUEUE", "XX:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("2.05", "BI QUEUE", "biQueue", "SET_OF_CODES", "2", "5", "", List.of("BI:BI QUEUE", "XX:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("3.01", "NEXT REVIEW DT", "nextReviewDt", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "1ST OR 3RD PTY", "f3_02_1stOr3rdPty", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOG", "log", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_360() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_360_0(list);
    return new FileManDD.FileSchema("360", "IB-FB INTERFACE TRACKING", "^IBFB(360,", List.copyOf(list));
  }

  private static void addFields_361_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NUMBER", "billNumber", "POINTER", "0", "1", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE SEVERITY", "messageSeverity", "SET_OF_CODES", "0", "3", "", List.of("R:REJECTION", "I:INFORMATION/WARNING"), false));
    list.add(new FileManDD.FieldSpec(".04", "MESSAGE GENERATION SOURCE", "messageGenerationSource", "SET_OF_CODES", "0", "4", "", List.of("0:NON-PAYER", "1:PAYER"), false));
    list.add(new FileManDD.FieldSpec(".05", "BATCH NUMBER", "batchNumber", "POINTER", "0", "5", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RETURN MESSAGE ID", "returnMessageId", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "BILL'S COB SEQUENCE", "billSCobSequence", "SET_OF_CODES", "0", "7", "", List.of("P:PRIMARY", "S:SECONDARY", "T:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec(".08", "PAYER ID RETURNED", "payerIdReturned", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "9", "", List.of("0:NOT REVIEWED", "1:REVIEW IN PROCESS", "2:REVIEW COMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".1", "FINAL REVIEW ACTION", "finalReviewAction", "SET_OF_CODES", "0", "10", "", List.of("C:BILL CANCELLED - NO FURTHER ACTION", "F:FILED - NO ACTION", "R:BILL CORRECTED/RESUBMITTED", "O:OTHER ACTION"), false));
    list.add(new FileManDD.FieldSpec(".11", "TRANSMIT BILL", "transmitBill", "POINTER", "0", "11", "364", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE GENERATED", "dateGenerated", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "FINAL REVIEW DATE", "finalReviewDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "AUTO FILED WITH NO REVIEW", "autoFiledWithNoReview", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "MESSAGE CHECKSUM", "messageChecksum", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DATE LAST PRINTED VIA MCS", "dateLastPrintedViaMcs", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "STATUS MESSAGE", "statusMessage", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REVIEW DATE", "reviewDate", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBMITTED 'AS IS' DT/TM", "submittedAsIsDtTm", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_361() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_361_0(list);
    return new FileManDD.FileSchema("361", "BILL STATUS MESSAGE", "^IBM(361,", List.copyOf(list));
  }

  private static void addFields_361_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL", "bill", "POINTER", "0", "1", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PAYER NAME", "payerName", "POINTER", "0", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PAYER ID", "payerId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EOB TYPE", "eobType", "SET_OF_CODES", "0", "4", "", List.of("0:NORMAL EOB", "1:MEDICARE MRA"), false));
    list.add(new FileManDD.FieldSpec(".05", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EOB PAID DATE", "eobPaidDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TRACE NUMBER", "traceNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CROSSED OVER NAME", "crossedOverName", "STRING", "51", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CROSSED OVER ID", "crossedOverId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DRG CODE USED", "drgCodeUsed", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DRG WEIGHT USED", "drgWeightUsed", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DISCHARGE FRACTION", "dischargeFraction", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CLAIM STATUS", "claimStatus", "SET_OF_CODES", "0", "13", "", List.of("1:PROCESSED", "2:DENIED", "3:PENDED", "4:REVERSAL", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".14", "ICN", "icn", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "INSURANCE SEQUENCE", "insuranceSequence", "SET_OF_CODES", "0", "15", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), true));
    list.add(new FileManDD.FieldSpec(".16", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "16", "", List.of("0:NOT REVIEWED", "1:REVIEW IN PROCESS", "1.5:COB PROCESSED, NOT AUTHORIZED", "2:ACCEPTED-INTERIM EOB", "3:ACCEPTED-COMPLETE EOB", "4:REJECTED", "9:CLAIM CANCELLED"), false));
    list.add(new FileManDD.FieldSpec(".17", "MANUAL ENTRY?", "manualEntry", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "MANUALLY ENTERED BY", "manuallyEnteredBy", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "TRANSMIT BILL", "transmitBill", "POINTER", "0", "19", "364", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "FINAL REVIEW ACTION", "finalReviewAction", "SET_OF_CODES", "0", "20", "", List.of("C:BILL CANCELLED - NO FURTHER ACTION", "F:FILED - NO ACTION", "R:CORRECTED/RESUBMITTED", "P:COB PROCESSED", "O:OTHER ACTION"), false));
    list.add(new FileManDD.FieldSpec(".21", "CLAIM STATUS CODE", "claimStatusCode", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "PARTIAL EOB", "partialEob", "SET_OF_CODES", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PAYER PAID AMT", "payerPaidAmt", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PATIENT RESPONSIBILITY AMT", "patientResponsibilityAmt", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "COVERED AMT", "coveredAmt", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DISCOUNT AMT", "discountAmt", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "PER DAY LIMIT AMT", "perDayLimitAmt", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "INTEREST AMT", "interestAmt", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "TAX AMT", "taxAmt", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "TOTAL BEFORE TAXES AMT", "totalBeforeTaxesAmt", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "STATEMENT START DATE", "statementStartDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "STATEMENT END DATE", "statementEndDate", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "CLAIM RECEIVED DATE", "claimReceivedDate", "DATE_FM", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "COVERAGE EXPIRATION DATE", "coverageExpirationDate", "DATE_FM", "50", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "CORRECTED PRIORITY PAYER NAME", "correctedPriorityPayerName", "STRING", "50", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "CORRECTED PRIORITY PAYER TYPE", "correctedPriorityPayerType", "SET_OF_CODES", "50", "4", "", List.of("AD:BLUE CROSS/BLUE SHIELD ASSOC", "FI:FEDERAL TAXPAYER", "NI:NAIC", "PP:PHARMACY PROCESSOR NUMBER", "XV:CENTERS FOR MEDICARE/MEDICAID", "PI:PAYER ID"), false));
    list.add(new FileManDD.FieldSpec("1.16", "CORRECTED PRIORITY PAYER ID", "correctedPriorityPayerId", "STRING", "50", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "OTHER SUBSCRIBER NAME", "otherSubscriberName", "STRING", "51", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "TOTAL ALLOWED AMT", "totalAllowedAmt", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "TOTAL SUBMITTED CHARGES", "totalSubmittedCharges", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "NEGATIVE REIMBURSEMENT AMT", "negativeReimbursementAmt", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "HPID/OEID", "hpidOeid", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "M-CARE OUTP REIMBURS. RATE", "mCareOutpReimbursRate", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "M-CARE OUTP HCPCS PAYMNT AMT", "mCareOutpHcpcsPaymntAmt", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "M-CARE OUTP REMARKS CODE-1", "mCareOutpRemarksCode1", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "M-CARE OUTP REMARKS CODE-2", "mCareOutpRemarksCode2", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "M-CARE OUTP REMARKS CODE-3", "mCareOutpRemarksCode3", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "M-CARE OUTP REMARKS CODE-4", "mCareOutpRemarksCode4", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "M-CARE OUTP REMARKS CODE-5", "mCareOutpRemarksCode5", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "M-CARE ESRD PAID AMT", "mCareEsrdPaidAmt", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "M-CARE NON-PAYABLE PROF COMP", "mCareNonPayableProfComp", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "M-CARE INP COV. DAYS/VISIT CT", "mCareInpCovDaysVisitCt", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "M-CARE INP LIFETM PSYCH DY CT", "mCareInpLifetmPsychDyCt", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "M-CARE INP CLAIM DRG AMT", "mCareInpClaimDrgAmt", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "M-CARE INP CAP EXCEPTION AMT", "mCareInpCapExceptionAmt", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "M-CARE INP DISPROP. SHARE AMT", "mCareInpDispropShareAmt", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "M-CARE INP MSP PASS THRU AMT", "mCareInpMspPassThruAmt", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "M-CARE INP PPS CAPITAL AMT", "mCareInpPpsCapitalAmt", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "M-CARE INP PPS CAP FSP-DRG AMT", "mCareInpPpsCapFspDrgAmt", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "M-CARE INP PPS CAP HSP-DRG AMT", "mCareInpPpsCapHspDrgAmt", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "M-CARE INP PPS CAP DSH-DRG AMT", "mCareInpPpsCapDshDrgAmt", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "M-CARE INP OLD CAPITAL AMT", "mCareInpOldCapitalAmt", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.12", "M-CARE INP PPS CAPITAL IME AMT", "mCareInpPpsCapitalImeAmt", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.13", "M-CARE INP PPS OP HOS DRG AMT", "mCareInpPpsOpHosDrgAmt", "NUMBER", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.14", "M-CARE INP COST REPORT DAY CT", "mCareInpCostReportDayCt", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.15", "M-CARE INP PPS OP FED DRG AMT", "mCareInpPpsOpFedDrgAmt", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.16", "M-CARE INP PPS CAP OUTLIER AMT", "mCareInpPpsCapOutlierAmt", "NUMBER", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.17", "M-CARE INP INDIRECT TEACH AMT", "mCareInpIndirectTeachAmt", "NUMBER", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.18", "M-CARE INP NON-PAY PROF COMP", "mCareInpNonPayProfComp", "NUMBER", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.19", "MEDICARE NON-COVERED DAYS", "medicareNonCoveredDays", "NUMBER", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "M-CARE INP PYMNT REMARK CODE-1", "mCareInpPymntRemarkCode1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.011", "REMARK CODE-1 SHORT TEXT", "remarkCode1ShortText", "STRING", "RM1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "M-CARE INP PYMNT REMARK CODE-2", "mCareInpPymntRemarkCode2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.021", "REMARK CODE-2 SHORT TEXT", "remarkCode2ShortText", "STRING", "RM2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "M-CARE INP PYMNT REMARK CODE-3", "mCareInpPymntRemarkCode3", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.031", "REMARK CODE-3 SHORT TEXT", "remarkCode3ShortText", "STRING", "RM3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "M-CARE INP PYMNT REMARK CODE-4", "mCareInpPymntRemarkCode4", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.041", "REMARK CODE-4 SHORT TEXT", "remarkCode4ShortText", "STRING", "RM4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "M-CARE INP PYMNT REMARK CODE-5", "mCareInpPymntRemarkCode5", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.051", "REMARK CODE-5 SHORT TEXT", "remarkCode5ShortText", "STRING", "RM5", "1", "", List.of(), false));
  }

  private static void addFields_361_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("6.01", "NEW PATIENT NAME", "newPatientName", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "NEW PATIENT ID", "newPatientId", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "CORRECTED DATA MESSAGE", "correctedDataMessage", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "TRANSFERRED IN", "transferredIn", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "AR AMOUNTS DISTRIBUTION", "arAmountsDistribution", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "835 CLAIM LEVEL ADJUSTMENTS", "f10_835ClaimLevelAdjustments", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "835 LINE LEVEL ADJUSTMENTS", "f15_835LineLevelAdjustments", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MESSAGE STORAGE ERRORS", "messageStorageErrors", "WORD_PROCESSING", "ERR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REVIEW DATE/TIME", "reviewDateTime", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.01", "PAYER CONTACT NAME", "payerContactName", "STRING", "25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.02", "CONTACT NUMBER 1", "contactNumber1", "STRING", "25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.03", "CONTACT TYPE 1", "contactType1", "SET_OF_CODES", "25", "3", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("25.04", "CONTACT NUMBER 2", "contactNumber2", "STRING", "25", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.05", "CONTACT TYPE 2", "contactType2", "SET_OF_CODES", "25", "5", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("25.06", "CONTACT NUMBER 3", "contactNumber3", "STRING", "25", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.07", "CONTACT TYPE 3", "contactType3", "SET_OF_CODES", "25", "7", "", List.of("EM:E-MAIL", "FX:FAX", "TE:TELEPHONE", "EX:TELEPHONE EXTENSION"), false));
    list.add(new FileManDD.FieldSpec("30.01", "AUTO BILL MESSAGE", "autoBillMessage", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.02", "AUTO BILL MESSAGE DATE/TIME", "autoBillMessageDateTime", "DATE_FM", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.01", "ORIGINAL 06 RECORD DATA", "original06RecordData", "STRING", "6.1", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "MAILMAN HEADER INFORMATION", "mailmanHeaderInformation", "STRING", "6.2", "E1,200", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "BATCH NUMBER", "batchNumber", "POINTER", "100", "1", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.02", "RETURN MESSAGE ID", "returnMessageId", "STRING", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.03", "LAST EDITED BY", "lastEditedBy", "POINTER", "100", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.04", "LAST EDITED DATE", "lastEditedDate", "DATE_FM", "100", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.05", "MESSAGE CHECKSUM", "messageChecksum", "STRING", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MOVE/COPY/REMOVE HISTORY", "moveCopyRemoveHistory", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EEOB REMOVED", "eeobRemoved", "SET_OF_CODES", "102", "1", "", List.of("1:REMOVED"), false));
    list.add(new FileManDD.FieldSpec("103", "PLB DUPLICATE", "plbDuplicate", "SET_OF_CODES", "102", "2", "", List.of("1:DUPLICATE"), false));
    list.add(new FileManDD.FieldSpec("104", "ERA DETAIL", "eraDetail", "STRING", "102", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_361_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(109);
    addFields_361_1_0(list);
    addFields_361_1_1(list);
    return new FileManDD.FileSchema("361.1", "EXPLANATION OF BENEFITS", "^IBM(361.1,", List.copyOf(list));
  }

  private static void addFields_361_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISPOSITION", "disposition", "SET_OF_CODES", "0", "2", "", List.of("0:IGNORE THE REPORT", "1:MAIL REPORT TO MAIL GROUP"), false));
    list.add(new FileManDD.FieldSpec(".03", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_361_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_361_2_0(list);
    return new FileManDD.FileSchema("361.2", "IB ELECTRONIC REPORT DISPOSITION", "^IBE(361.2,", List.copyOf(list));
  }

  private static void addFields_361_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT REVIEW STATUS", "defaultReviewStatus", "SET_OF_CODES", "0", "2", "", List.of("0:AUTO-FILE, NO REVIEW", "1:ALWAYS REQUIRE REVIEW"), false));
    list.add(new FileManDD.FieldSpec(".03", "ADDED BY", "addedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ADDED DATE", "addedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EDITED BY", "editedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EDITED DATE/TIME", "editedDateTime", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_361_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_361_3_0(list);
    return new FileManDD.FileSchema("361.3", "IB MESSAGE SCREEN TEXT", "^IBE(361.3,", List.copyOf(list));
  }

  private static void addFields_361_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLAIM", "claim", "POINTER", "0", "1", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST TRANSMIT DATE", "lastTransmitDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSMIT DATE/TIME", "transmitDateTime", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE", "message", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_361_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_361_4_0(list);
    return new FileManDD.FileSchema("361.4", "EDI TEST CLAIM STATUS MESSAGE", "^IBM(361.4,", List.copyOf(list));
  }

  private static void addFields_362_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLAIMS TRACKING ID", "claimsTrackingId", "POINTER", "0", "2", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BILL NUMBER", "billNumber", "POINTER", "0", "3", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "COMMENTS", "comments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_362_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_362_1_0(list);
    return new FileManDD.FileSchema("362.1", "IB AUTOMATED BILLING COMMENTS", "^IBA(362.1,", List.copyOf(list));
  }

  private static void addFields_362_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NUMBER", "billNumber", "POINTER", "0", "2", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ORDER", "order", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "POA INDICATOR", "poaIndicator", "SET_OF_CODES", "0", "4", "", List.of("Y:Yes", "N:No", "U:No Information", "W:Clinically Undetermined", "1:Blank/Exempt from POA Reporting"), false));
  }

  private static FileManDD.FileSchema buildSchema_362_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_362_3_0(list);
    return new FileManDD.FileSchema("362.3", "IB BILL/CLAIMS DIAGNOSIS", "^IBA(362.3,", List.copyOf(list));
  }

  private static void addFields_362_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NUMBER", "billNumber", "POINTER", "0", "2", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE", "date", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DRUG", "drug", "POINTER", "0", "4", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "RECORD", "recordVal", "POINTER", "0", "5", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NDC #", "ndc", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FORMAT OF NDC#", "formatOfNdc", "SET_OF_CODES", "0", "9", "", List.of("1:4-4-2 FORMAT", "2:5-3-2 FORMAT", "3:5-4-1 FORMAT", "4:5-4-2 FORMAT"), false));
    list.add(new FileManDD.FieldSpec(".1", "FILL NUMBER", "fillNumber", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ORDER DATE", "orderDate", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_362_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_362_4_0(list);
    return new FileManDD.FileSchema("362.4", "IB BILL/CLAIMS PRESCRIPTION REFILL", "^IBA(362.4,", List.copyOf(list));
  }

  private static void addFields_362_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NUMBER", "billNumber", "POINTER", "0", "2", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "*ITEM", "item", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RECORD", "recordVal", "POINTER", "0", "4", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ITEM NAME", "itemName", "STRING", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_362_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_362_5_0(list);
    return new FileManDD.FileSchema("362.5", "IB BILL/CLAIMS PROSTHETICS", "^IBA(362.5,", List.copyOf(list));
  }

  private static void addFields_363_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RATE TYPE", "rateType", "POINTER", "0", "2", "399.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "BILL TYPE", "billType", "SET_OF_CODES", "0", "3", "", List.of("1:INPATIENT", "3:OUTPATIENT"), true));
    list.add(new FileManDD.FieldSpec(".04", "BILLABLE SERVICE", "billableService", "POINTER", "0", "4", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DISPENSING FEE", "dispensingFee", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ADMINISTRATIVE FEE", "administrativeFee", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ADJUSTMENT", "adjustment", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CHARGE SET", "chargeSet", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_363_0(list);
    return new FileManDD.FileSchema("363", "RATE SCHEDULE", "^IBE(363,", List.copyOf(list));
  }

  private static void addFields_363_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILLING RATE", "billingRate", "POINTER", "0", "2", "363.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "BILLABLE EVENT", "billableEvent", "POINTER", "0", "3", "399.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CHARGE TYPE", "chargeType", "SET_OF_CODES", "0", "4", "", List.of("1:INSTITUTIONAL", "2:PROFESSIONAL"), false));
    list.add(new FileManDD.FieldSpec(".05", "DEFAULT REVENUE CODE", "defaultRevenueCode", "POINTER", "0", "5", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT BEDSECTION", "defaultBedsection", "POINTER", "0", "6", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REGION", "region", "POINTER", "0", "7", "363.31", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_363_1_0(list);
    return new FileManDD.FileSchema("363.1", "CHARGE SET", "^IBE(363.1,", List.copyOf(list));
  }

  private static void addFields_363_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CHARGE SET", "chargeSet", "POINTER", "0", "2", "363.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "UNIT CHARGE", "unitCharge", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "REVENUE CODE", "revenueCode", "POINTER", "0", "6", "399.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CPT MODIFIER", "cptModifier", "POINTER", "0", "7", "81.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BASE CHARGE", "baseCharge", "NUMBER", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_363_2_0(list);
    return new FileManDD.FileSchema("363.2", "CHARGE ITEM", "^IBA(363.2,", List.copyOf(list));
  }

  private static void addFields_363_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:NDC #", "9:MISCELLANEOUS"), true));
  }

  private static FileManDD.FileSchema buildSchema_363_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_363_21_0(list);
    return new FileManDD.FileSchema("363.21", "BILLING ITEMS", "^IBA(363.21,", List.copyOf(list));
  }

  private static void addFields_363_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DISTRIBUTION", "distribution", "SET_OF_CODES", "0", "3", "", List.of("1:NATIONAL", "2:LOCAL"), true));
    list.add(new FileManDD.FieldSpec(".04", "BILLABLE ITEM", "billableItem", "SET_OF_CODES", "0", "4", "", List.of("1:BEDSECTION", "2:CPT", "3:NDC #", "4:DRG", "9:MISCELLANEOUS"), true));
    list.add(new FileManDD.FieldSpec(".05", "CHARGE METHOD", "chargeMethod", "SET_OF_CODES", "0", "5", "", List.of("1:COUNT", "2:VA COST", "3:QUANTITY", "4:MILES", "5:MINUTES", "6:HOURS"), true));
    list.add(new FileManDD.FieldSpec(".06", "BASE CHARGE", "baseCharge", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_363_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_363_3_0(list);
    return new FileManDD.FileSchema("363.3", "BILLING RATE", "^IBE(363.3,", List.copyOf(list));
  }

  private static void addFields_363_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REGION", "region", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IDENTIFIER", "identifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DIVISION", "division", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INSTITUTION", "institution", "MULTIPLE", "21", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_363_31_0(list);
    return new FileManDD.FileSchema("363.31", "BILLING REGION", "^IBE(363.31,", List.copyOf(list));
  }

  private static void addFields_363_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:REVENUE CODE LINK", "2:PROVIDER DISCOUNT"), true));
    list.add(new FileManDD.FieldSpec("11", "BILLING RATE/SET", "billingRateSet", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_363_32_0(list);
    return new FileManDD.FileSchema("363.32", "BILLING SPECIAL GROUPS", "^IBE(363.32,", List.copyOf(list));
  }

  private static void addFields_363_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVENUE CODE", "revenueCode", "POINTER", "0", "1", "399.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "GROUP", "group", "POINTER", "0", "2", "363.32", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROCEDURE 1", "procedure1", "POINTER", "0", "3", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PROCEDURE 2", "procedure2", "POINTER", "0", "4", "81", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_363_33_0(list);
    return new FileManDD.FileSchema("363.33", "BILLING REVENUE CODE LINKS", "^IBE(363.33,", List.copyOf(list));
  }

  private static void addFields_363_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROVIDER TYPE", "providerType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "GROUP", "group", "POINTER", "0", "2", "363.32", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PERCENT", "percent", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PERSON CLASS", "personClass", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_363_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_363_34_0(list);
    return new FileManDD.FileSchema("363.34", "BILLING PROVIDER DISCOUNT", "^IBE(363.34,", List.copyOf(list));
  }

  private static void addFields_364_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NUMBER", "billNumber", "POINTER", "0", "1", "399", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BATCH NUMBER", "batchNumber", "POINTER", "0", "2", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "3", "", List.of("X:READY FOR EXTRACT", "P:PENDING AUSTIN RECEIPT", "A0:RECEIVED IN AUSTIN", "A1:ACCEPTED BY NON-PAYER", "A2:ACCEPTED PAYER", "E:ERROR CONDITION", "C:CANCELLED", "R:CORRECTED/RETRANSMITTED", "Z:CLOSED"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS DATE", "statusDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RESUBMIT BATCH NUMBER", "resubmitBatchNumber", "POINTER", "0", "6", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TEST BILL", "testBill", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "COB SEQUENCE", "cobSequence", "SET_OF_CODES", "0", "8", "", List.of("P:PRIMARY", "S:SECONDARY", "T:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec(".09", "837 FHIR TRANS REQUEST", "f_09_837FhirTransRequest", "SET_OF_CODES", "0", "9", "", List.of("0:NEVER REQUESTED", "1:REQUESTED FOR SUBMISSION", "2:REQUEST COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".1", "RESUBMISSION", "resubmission", "SET_OF_CODES", "0", "10", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".11", "FHIR BUNDLE VALIDATION", "fhirBundleValidation", "SET_OF_CODES", "0", "11", "", List.of("0:COMPLETE", "1:INPROGRESS"), false));
    list.add(new FileManDD.FieldSpec(".12", "OLD STATUS", "oldStatus", "STRING", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_364_0(list);
    return new FileManDD.FileSchema("364", "EDI TRANSMIT BILL", "^IBA(364,", List.copyOf(list));
  }

  private static void addFields_364_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATCH NUMBER", "batchNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LATEST RECEIPT STATUS", "latestReceiptStatus", "SET_OF_CODES", "0", "2", "", List.of("P:PENDING AUSTIN RECEIPT", "A0:RECEIVED IN AUSTIN"), false));
    list.add(new FileManDD.FieldSpec(".03", "NUMBER OF BILLS", "numberOfBills", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MAIL MESSAGE", "mailMessage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BATCH REJECTED", "batchRejected", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "BILL TYPE", "billType", "SET_OF_CODES", "0", "6", "", List.of("2:CMS-1500 (PROF)", "3:UB-04 (INST)", "7:J430D (DENT)"), false));
    list.add(new FileManDD.FieldSpec(".07", "BATCH TYPE", "batchType", "SET_OF_CODES", "0", "7", "", List.of("1:EDI 837 BILL SUBMISSION"), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BATCH RESUBMIT TASK", "batchResubmitTask", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "BATCH RESUBMIT INCOMPLETE", "batchResubmitIncomplete", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "REJECT MESSAGE", "rejectMessage", "POINTER", "0", "11", "364.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "12", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "BATCH RESUBMIT DATE", "batchResubmitDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TEST BATCH", "testBatch", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "PREVIOUS BATCH", "previousBatch", "POINTER", "0", "15", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE FIRST SENT", "dateFirstSent", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "FIRST SENT BY", "firstSentBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST SENT", "dateLastSent", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST SENT BY", "lastSentBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "LATEST STATUS DATE", "latestStatusDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "DATE LATEST STATUS RECORDED", "dateLatestStatusRecorded", "DATE_FM", "1", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_364_1_0(list);
    return new FileManDD.FileSchema("364.1", "EDI TRANSMISSION BATCH", "^IBA(364.1,", List.copyOf(list));
  }

  private static void addFields_364_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE #", "message", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE TYPE", "messageType", "POINTER", "0", "2", "364.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE RECORDED", "dateRecorded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BATCH NUMBER", "batchNumber", "POINTER", "0", "4", "364.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMIT BILL", "transmitBill", "POINTER", "0", "5", "364", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("P:PENDING", "U:UPDATING"), true));
    list.add(new FileManDD.FieldSpec(".07", "PATIENT", "patient", "POINTER", "0", "7", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SOURCE LEVEL", "sourceLevel", "SET_OF_CODES", "0", "8", "", List.of("0:PRIOR TO PAYER", "1:FROM PAYER"), false));
    list.add(new FileManDD.FieldSpec(".1", "MESSAGE DATE", "messageDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "UPDATE TASK", "updateTask", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATA BASE UPDATED", "dataBaseUpdated", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "SOURCE", "source", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CLAIM RESUBMITTED TEST", "claimResubmittedTest", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.03", "STATUS CHANGED DATE", "statusChangedDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "STATUS CHANGED BY", "statusChangedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE", "message2", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_364_2_0(list);
    return new FileManDD.FileSchema("364.2", "EDI MESSAGES", "^IBA(364.2,", List.copyOf(list));
  }

  private static void addFields_364_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CODE", "messageCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILGROUP TO NOTIFY", "mailgroupToNotify", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TAG", "tag", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ROUTINE", "routine", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY TEXT", "displayText", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_364_3_0(list);
    return new FileManDD.FileSchema("364.3", "IB MESSAGE ROUTER", "^IBE(364.3,", List.copyOf(list));
  }

  private static void addFields_364_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE NUMBER", "ruleNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EARLIEST ACTIVATE DATE", "earliestActivateDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION TYPE", "transmissionType", "SET_OF_CODES", "0", "3", "", List.of("1:EDI only", "2:MRA only", "3:Both EDI and MRA"), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "4", "", List.of("1:OUTPATIENT only", "2:INPATIENT only", "3:Both INPT and OUTPT"), true));
    list.add(new FileManDD.FieldSpec(".05", "FORM TYPE", "formType", "SET_OF_CODES", "0", "5", "", List.of("1:INSTITUTIONAL (UB-04) only", "2:PROFESSIONAL (CMS-1500 and J430D) only", "3:Both INST (UB-04) and PROF (CMS-1500 and J430D)"), true));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "INSURANCE COMPANY OPTION", "insuranceCompanyOption", "SET_OF_CODES", "0", "7", "", List.of("1:APPLY ONLY TO SPECIFIC COMPANIES", "2:DO NOT APPLY TO SPECIFIC COMPANIES", "3:APPLY TO ALL COMPANIES"), true));
    list.add(new FileManDD.FieldSpec(".08", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "BILL TYPE RESTRICTIONS", "billTypeRestrictions", "MULTIPLE", "BTYP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "TYPE OF RULE", "typeOfRule", "SET_OF_CODES", "0", "11", "", List.of("0:LIMIT TO FORM TYPE", "1:LIMIT TO SOME BILL TYPES", "2:MRA REQUEST RESTRICTIONS", "9:LOCALLY DEFINED"), true));
    list.add(new FileManDD.FieldSpec("1", "RULE CODE", "ruleCode", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXCLUDED INSURANCE COMPANY", "excludedInsuranceCompany", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INCLUDED INSURANCE COMPANY", "includedInsuranceCompany", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RULE DESCRIPTION", "ruleDescription", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "RULE ADDED BY", "ruleAddedBy", "POINTER", "10", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "RULE ADDED DATE", "ruleAddedDate", "DATE_FM", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "RULE LAST EDITED BY", "ruleLastEditedBy", "POINTER", "10", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "RULE LAST EDITED DATE", "ruleLastEditedDate", "DATE_FM", "10", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_364_4_0(list);
    return new FileManDD.FileSchema("364.4", "IB EDI TRANSMISSION RULE", "^IBE(364.4,", List.copyOf(list));
  }

  private static void addFields_364_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SECURITY LEVEL", "securityLevel", "SET_OF_CODES", "0", "2", "", List.of("N:NATIONAL,NO EDIT", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF ELEMENT", "typeOfElement", "SET_OF_CODES", "0", "3", "", List.of("F:NON-MULTIPLE FILEMAN FIELD", "E:EXTRACTED VIA CODE", "C:CONSTANT VALUE"), true));
    list.add(new FileManDD.FieldSpec(".04", "ELEMENT CATEGORY", "elementCategory", "SET_OF_CODES", "0", "4", "", List.of("I:INDIVIDUAL ELEMENT", "G:GROUP ELEMENT"), true));
    list.add(new FileManDD.FieldSpec(".05", "BASE FILE", "baseFile", "POINTER", "0", "5", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FILEMAN FIELD REFERENCE", "filemanFieldReference", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILEMAN RETURN FORMAT", "filemanReturnFormat", "SET_OF_CODES", "0", "7", "", List.of("I:INTERNAL", "E:EXTERNAL"), false));
    list.add(new FileManDD.FieldSpec(".08", "CONSTANT VALUE", "constantValue", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "EXTRACT CODE", "extractCode", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ARRAY ROOT", "arrayRoot", "STRING", "2", "E1,50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_364_5_0(list);
    return new FileManDD.FileSchema("364.5", "IB DATA ELEMENT DEFINITION", "^IBA(364.5,", List.copyOf(list));
  }

  private static void addFields_364_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL FORM", "billForm", "POINTER", "0", "1", "353", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SECURITY LEVEL", "securityLevel", "SET_OF_CODES", "0", "2", "", List.of("N:NATIONAL,NO EDIT", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec(".03", "ASSOCIATED FORM DEFINITION", "associatedFormDefinition", "POINTER", "0", "3", "364.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PAGE OR SEQUENCE", "pageOrSequence", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FIRST LINE NUMBER", "firstLineNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAX NUMBER LINES", "maxNumberLines", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LOCAL OVERRIDE ALLOWED", "localOverrideAllowed", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "STARTING COLUMN OR PIECE", "startingColumnOrPiece", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LENGTH", "length", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CALCULATE ONLY OR OUTPUT", "calculateOnlyOrOutput", "SET_OF_CODES", "0", "11", "", List.of("1:CALCULATE ONLY", "0:OUTPUT"), false));
    list.add(new FileManDD.FieldSpec(".12", "TRANSMIT IGNORES IF NULL", "transmitIgnoresIfNull", "SET_OF_CODES", "0", "12", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec(".13", "DATA REQUIRED FOR FIELD", "dataRequiredForField", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_364_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_364_6_0(list);
    return new FileManDD.FileSchema("364.6", "IB FORM SKELETON DEFINITION", "^IBA(364.6,", List.copyOf(list));
  }

  private static void addFields_364_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FORM FIELD REFERENCE", "formFieldReference", "POINTER", "0", "1", "364.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SECURITY LEVEL", "securityLevel", "SET_OF_CODES", "0", "2", "", List.of("N:NATIONAL,NO EDIT", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATA ELEMENT", "dataElement", "POINTER", "0", "3", "364.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SCREEN PROMPT", "screenPrompt", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "5", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BILL TYPE", "billType", "SET_OF_CODES", "0", "6", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec(".07", "PAD CHARACTER", "padCharacter", "SET_OF_CODES", "0", "7", "", List.of("ZL:ZERO PAD ON LEFT", "ZR:ZERO PAD ON RIGHT", "SL:SPACE PAD ON LEFT", "SR:SPACE PAD ON RIGHT", "N:NO PAD REQUIRED"), false));
    list.add(new FileManDD.FieldSpec(".08", "REQUIRED", "required", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "EDIT STATUS", "editStatus", "SET_OF_CODES", "0", "9", "", List.of("E:EDITABLE", "D:DISPLAY ONLY"), false));
    list.add(new FileManDD.FieldSpec(".1", "EDIT GROUP NUMBER", "editGroupNumber", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FORMAT CODE", "formatCode", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FORMAT CODE DESCRIPTION", "formatCodeDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_364_7_0(list);
    return new FileManDD.FileSchema("364.7", "IB FORM FIELD CONTENT", "^IBA(364.7,", List.copyOf(list));
  }

  private static void addFields_364_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRIMARY ID", "primaryId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TPA ID", "tpaId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CLAIM OFFICE ID", "claimOfficeId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CLAIM TYPE", "claimType", "SET_OF_CODES", "0", "4", "", List.of("1:ALL CLAIM TYPES", "2:PROFESSIONAL CLAIMS", "3:INSTITUTIONAL CLAIMS"), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME LAST MODIFIED", "dateTimeLastModified", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LAST USED", "lastUsed", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NUMBER OF TIMES USED", "numberOfTimesUsed", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TEST or PRODUCTION", "testOrProduction", "SET_OF_CODES", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DELETED / INACTIVE", "deletedInactive", "SET_OF_CODES", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "EXCLUDED SERVICE CLAIM TYPE", "excludedServiceClaimType", "SET_OF_CODES", "0", "11", "", List.of("1:ALL CLAIM TYPES", "2:PROFESSIONAL CLAIMS", "3:INSTITUTIONAL CLAIMS"), false));
    list.add(new FileManDD.FieldSpec(".12", "EXCLUDED SERVICE LAST UPDATED", "excludedServiceLastUpdated", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "EXCLUDED SERVICE LAST USED", "excludedServiceLastUsed", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "EXCLUDED SERVICE # TIMES USED", "excludedServiceTimesUsed", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "LAST CLAIM NUMBER", "lastClaimNumber", "STRING", "0", "15", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_364_8_0(list);
    return new FileManDD.FileSchema("364.8", "PAYER ID - COB SWITCH", "^IBA(364.8,", List.copyOf(list));
  }

  private static void addFields_364_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT LAST NAME", "patientLastName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT FIRST NAME", "patientFirstName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT MIDDLE NAME", "patientMiddleName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "IN-PATIENT/OUT-PATIENT", "inPatientOutPatient", "SET_OF_CODES", "0", "5", "", List.of("I:IN-PATIENT", "O:OUT-PATIENT"), false));
    list.add(new FileManDD.FieldSpec(".06", "FORM TYPE", "formType", "POINTER", "0", "6", "353", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER", "provider", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PROVIDER TYPE", "providerType", "SET_OF_CODES", "0", "8", "", List.of("DN:REFERRING PROVIDER", "P3:PRIMARY CARE PROVIDER", "82:RENDERING PROVIDER", "DQ:SUPERVISING PROVIDER", "71:ATTENDING PROVIDER", "72:OPERATING PHYSICIAN"), false));
    list.add(new FileManDD.FieldSpec(".09", "PROVIDER NPI", "providerNpi", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PATIENT DOB", "patientDob", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PATIENT SSN", "patientSsn", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "SERVICE DATE", "serviceDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CPT", "cpt", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PRIMARY DX", "primaryDx", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "X12 CLAIM NUMBER", "x12ClaimNumber", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "STATUS", "status", "SET_OF_CODES", "0", "16", "", List.of("0:OPEN", "1:IN PROGRESS", "2:CLOSED", "3:PURGED"), false));
    list.add(new FileManDD.FieldSpec(".17", "PRIMARY INS", "primaryIns", "POINTER", "0", "17", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "SECONDARY INS", "secondaryIns", "POINTER", "0", "18", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "TERTIARY INS", "tertiaryIns", "POINTER", "0", "19", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "SITE NUMBER", "siteNumber", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "READY FOR POWER BI EXTRACT?", "readyForPowerBiExtract", "SET_OF_CODES", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "STATUS DATE CHANGED", "statusDateChanged", "DATE_FM", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "DAYS ON A WORKLIST", "daysOnAWorklist", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "SITE NUMBER IN JSON", "siteNumberInJson", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "SERVICE FACILITY", "serviceFacility", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "SERVICE FACILITY NPI", "serviceFacilityNpi", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "PAID AMOUNT", "paidAmount", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "CHARGE AMOUNT", "chargeAmount", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "PAYER CLAIM CONTROL NUMBER", "payerClaimControlNumber", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "SECONDARY DX", "secondaryDx", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "EXEMPT FROM SC/SA", "exemptFromScSa", "SET_OF_CODES", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "SEGMENT", "segment", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PATIENT", "patient", "POINTER", "2", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "CLAIM NUMBER", "claimNumber", "POINTER", "2", "2", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "AUTHORIZED?", "authorized", "SET_OF_CODES", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "ASSIGNED TO GROUP", "assignedToGroup", "SET_OF_CODES", "3", "1", "", List.of("FRT:FACILITY REVENUE TECHNICIANS", "RUR:REVENUE UTILIZATION REVIEW", "IV:INSURANCE VERIFICATION", "BILL:BILLING", "PTF:FACILITY REVENUE TECHNICIANS PTF"), false));
    list.add(new FileManDD.FieldSpec("3.02", "INITIAL ASSIGNED GROUP", "initialAssignedGroup", "SET_OF_CODES", "3", "2", "", List.of("FRT:FACILITY REVENUE TECHNICIANS", "RUR:REVENUE UTILIZATION REVIEW", "IV:INSURANCE VERIFICATION", "BILL:BILLING", "PTF:FACILITY REVENUE TECHNICIANS PTF"), false));
    list.add(new FileManDD.FieldSpec("3.03", "DATE ASSIGNED", "dateAssigned", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "DAYS ON GROUP WORKLIST", "daysOnGroupWorklist", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PREVIOUS ACTIVITY", "previousActivity", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REASONS NOT AUTOBILLED", "reasonsNotAutobilled", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SERVICE LINE NUMBER", "serviceLineNumber", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INITIAL REASON NOT AUTOBILLED", "initialReasonNotAutobilled", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_364_9_0(list);
    return new FileManDD.FileSchema("364.9", "ACC X12 ENCOUNTERS", "^IBA(364.9,", List.copyOf(list));
  }

  private static void addFields_364_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON CODE", "reasonCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_364_91_0(list);
    return new FileManDD.FileSchema("364.91", "ACC X12 CLAIM FAILURES", "^IBA(364.91,", List.copyOf(list));
  }

  private static void addFields_364_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACTIVITY CODE", "activityCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT STATUS CHANGED TO", "defaultStatusChangedTo", "SET_OF_CODES", "0", "3", "", List.of("0:OPEN", "1:IN PROGRESS", "2:CLOSED"), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "ASSIGNING GROUP", "assigningGroup", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_364_92_0(list);
    return new FileManDD.FileSchema("364.92", "ACC ACTIVITY CODES", "^IBA(364.92,", List.copyOf(list));
  }

  private static void addFields_364_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NUMBER", "stationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIVISION", "division", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CPAC", "cpac", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ROLL-UP", "rollUp", "SET_OF_CODES", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DEACTIVATED DATE", "deactivatedDate", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_364_99_0(list);
    return new FileManDD.FileSchema("364.99", "ACC DIVISION ROLLUP", "^IBA(364.99,", List.copyOf(list));
  }

  private static void addFields_364_991_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PARAMETER", "parameter", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "VALUE", "value", "STRING", "1", "E1,1025", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_364_991() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_364_991_0(list);
    return new FileManDD.FileSchema("364.991", "IB TAS PARAMETERS", "^IBA(364.991,", List.copyOf(list));
  }

  private static void addFields_365_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PAYER", "payer", "POINTER", "0", "3", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BUFFER ENTRY", "bufferEntry", "POINTER", "0", "4", "355.33", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMISSION QUEUE", "transmissionQueue", "POINTER", "0", "5", "365.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TRANSMISSION STATUS", "transmissionStatus", "POINTER", "0", "6", "365.14", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME RECEIVED", "dateTimeReceived", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TRACE NUMBER", "traceNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "RESPONSE TYPE", "responseType", "SET_OF_CODES", "0", "10", "", List.of("O:Original", "U:Unsolicited"), false));
    list.add(new FileManDD.FieldSpec(".11", "DO NOT PURGE", "doNotPurge", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "INSUR RECORD IEN", "insurRecordIen", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "EIV AUTO-UPDATE", "eivAutoUpdate", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "REQUESTED SERVICE DATE", "requestedServiceDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "REQUESTED SERVICE TYPE CODE", "requestedServiceTypeCode", "POINTER", "0", "15", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "EIV AUTO-LOAD", "eivAutoLoad", "SET_OF_CODES", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "*NAME OF INSURED", "nameOfInsured", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "INSURED DOB", "insuredDob", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INSURED SSN", "insuredSsn", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "INSURED SEX", "insuredSex", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "*SUBSCRIBER ID", "subscriberId", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "*GROUP NAME", "groupName", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "*GROUP NUMBER", "groupNumber", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "WHOSE INSURANCE", "whoseInsurance", "SET_OF_CODES", "1", "8", "", List.of("v:VETERAN", "s:SPOUSE", "o:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1.09", "PT RELATIONSHIP TO INSURED", "ptRelationshipToInsured", "SET_OF_CODES", "1", "9", "", List.of("01:PATIENT", "02:SPOUSE", "03:NATURAL CHILD", "08:EMPLOYEE", "09:UNKNOWN", "11:ORGAN DONOR", "15:INJURED PLAINTIFF", "18:PARENT", "34:OTHER ADULT"), false));
    list.add(new FileManDD.FieldSpec("1.1", "SERVICE DATE", "serviceDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "EXPIRATION DATE", "expirationDate", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "COORDINATION OF BENEFITS", "coordinationOfBenefits", "SET_OF_CODES", "1", "13", "", List.of("1:PRIMARY", "2:SECONDARY", "3:TERTIARY"), false));
    list.add(new FileManDD.FieldSpec("1.14", "ERROR CONDITION", "errorCondition", "POINTER", "1", "14", "365.017", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "ERROR ACTION", "errorAction", "POINTER", "1", "15", "365.018", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "DATE OF DEATH", "dateOfDeath", "DATE_FM", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "CERTIFICATION DATE", "certificationDate", "DATE_FM", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.18", "MEMBER ID", "memberId", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.19", "PAYER UPDATED POLICY", "payerUpdatedPolicy", "DATE_FM", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "POLICY NUMBER", "policyNumber", "STRING", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ELIGIBILITY/BENEFIT", "eligibilityBenefit", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONTACT PERSON", "contactPerson", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "ERROR TEXT", "errorText", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "SUBSCRIBER ADDRESS LINE 1", "subscriberAddressLine1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "SUBSCRIBER ADDRESS LINE 2", "subscriberAddressLine2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "SUBSCRIBER ADDRESS CITY", "subscriberAddressCity", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "SUBSCRIBER ADDRESS STATE", "subscriberAddressState", "POINTER", "5", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "SUBSCRIBER ADDRESS ZIP", "subscriberAddressZip", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.06", "SUBSCRIBER ADDRESS COUNTRY", "subscriberAddressCountry", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.07", "SUBSCRIBER ADDRESS SUBDIVISION", "subscriberAddressSubdivision", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REJECT REASONS", "rejectReasons", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SUBSCRIBER DATES", "subscriberDates", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "PT. RELATIONSHIP - HIPAA", "ptRelationshipHipaa", "POINTER", "8", "1", "365.037", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "GROUP REFERENCE INFORMATION", "groupReferenceInformation", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "GROUP PROVIDER INFO", "groupProviderInfo", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HEALTH CARE CODE INFORMATION", "healthCareCodeInformation", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "MILITARY INFO STATUS CODE", "militaryInfoStatusCode", "POINTER", "12", "1", "365.039", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "MILITARY EMPLOYMENT STATUS", "militaryEmploymentStatus", "POINTER", "12", "2", "365.046", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.03", "MILITARY GOVT AFFILIATION CODE", "militaryGovtAffiliationCode", "POINTER", "12", "3", "365.041", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "MILITARY PERSONNEL DESCRIPTION", "militaryPersonnelDescription", "STRING", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "MILITARY SERVICE RANK CODE", "militaryServiceRankCode", "POINTER", "12", "5", "365.042", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.06", "DATE TIME PERIOD FORMAT QUAL", "dateTimePeriodFormatQual", "POINTER", "12", "6", "365.032", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.07", "DATE TIME PERIOD", "dateTimePeriod", "STRING", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "NAME OF INSURED", "nameOfInsured2", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "SUBSCRIBER ID", "subscriberId2", "STRING", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.01", "GROUP NAME", "groupName2", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.02", "GROUP NUMBER", "groupNumber2", "STRING", "14", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(63);
    addFields_365_0(list);
    return new FileManDD.FileSchema("365", "IIV RESPONSE", "^IBCN(365,", List.copyOf(list));
  }

  private static void addFields_365_011_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_011() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_011_0(list);
    return new FileManDD.FileSchema("365.011", "X12 271 ELIGIBILITY/BENEFIT", "^IBE(365.011,", List.copyOf(list));
  }

  private static void addFields_365_012_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_012() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_012_0(list);
    return new FileManDD.FileSchema("365.012", "X12 271 COVERAGE LEVEL", "^IBE(365.012,", List.copyOf(list));
  }

  private static void addFields_365_013_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_013() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_013_0(list);
    return new FileManDD.FileSchema("365.013", "X12 271 SERVICE TYPE", "^IBE(365.013,", List.copyOf(list));
  }

  private static void addFields_365_014_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_014() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_014_0(list);
    return new FileManDD.FileSchema("365.014", "X12 271 INSURANCE TYPE", "^IBE(365.014,", List.copyOf(list));
  }

  private static void addFields_365_015_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_015() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_015_0(list);
    return new FileManDD.FileSchema("365.015", "X12 271 TIME PERIOD QUALIFIER", "^IBE(365.015,", List.copyOf(list));
  }

  private static void addFields_365_016_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_016() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_016_0(list);
    return new FileManDD.FileSchema("365.016", "X12 271 QUANTITY QUALIFIER", "^IBE(365.016,", List.copyOf(list));
  }

  private static void addFields_365_017_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_017() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_017_0(list);
    return new FileManDD.FileSchema("365.017", "X12 271 ERROR CONDITION", "^IBE(365.017,", List.copyOf(list));
  }

  private static void addFields_365_018_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_018() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_018_0(list);
    return new FileManDD.FileSchema("365.018", "X12 271 ERROR ACTION", "^IBE(365.018,", List.copyOf(list));
  }

  private static void addFields_365_021_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_021() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_021_0(list);
    return new FileManDD.FileSchema("365.021", "X12 271 CONTACT QUALIFIER", "^IBE(365.021,", List.copyOf(list));
  }

  private static void addFields_365_022_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_022() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_022_0(list);
    return new FileManDD.FileSchema("365.022", "X12 271 ENTITY IDENTIFIER CODE", "^IBE(365.022,", List.copyOf(list));
  }

  private static void addFields_365_023_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_023() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_023_0(list);
    return new FileManDD.FileSchema("365.023", "X12 271 IDENTIFICATION QUALIFIER", "^IBE(365.023,", List.copyOf(list));
  }

  private static void addFields_365_024_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_024() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_024_0(list);
    return new FileManDD.FileSchema("365.024", "X12 271 PROVIDER CODE", "^IBE(365.024,", List.copyOf(list));
  }

  private static void addFields_365_025_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_025() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_025_0(list);
    return new FileManDD.FileSchema("365.025", "X12 271 DELIVERY FREQUENCY CODE", "^IBE(365.025,", List.copyOf(list));
  }

  private static void addFields_365_026_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_026() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_026_0(list);
    return new FileManDD.FileSchema("365.026", "X12 271 DATE QUALIFIER", "^IBE(365.026,", List.copyOf(list));
  }

  private static void addFields_365_027_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_027() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_027_0(list);
    return new FileManDD.FileSchema("365.027", "X12 271 LOOP ID", "^IBE(365.027,", List.copyOf(list));
  }

  private static void addFields_365_028_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_028() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_028_0(list);
    return new FileManDD.FileSchema("365.028", "X12 271 REFERENCE IDENTIFICATION", "^IBE(365.028,", List.copyOf(list));
  }

  private static void addFields_365_029_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_029() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_029_0(list);
    return new FileManDD.FileSchema("365.029", "X12 271 UNITS OF MEASUREMENT", "^IBE(365.029,", List.copyOf(list));
  }

  private static void addFields_365_031_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_031() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_031_0(list);
    return new FileManDD.FileSchema("365.031", "X12 271 ENTITY RELATIONSHIP CODE", "^IBE(365.031,", List.copyOf(list));
  }

  private static void addFields_365_032_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_032() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_032_0(list);
    return new FileManDD.FileSchema("365.032", "X12 271 DATE FORMAT QUALIFIER", "^IBE(365.032,", List.copyOf(list));
  }

  private static void addFields_365_033_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_033() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_033_0(list);
    return new FileManDD.FileSchema("365.033", "X12 271 YES/NO RESPONSE CODE ", "^IBE(365.033,", List.copyOf(list));
  }

  private static void addFields_365_034_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_034() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_034_0(list);
    return new FileManDD.FileSchema("365.034", "X12 271 LOCATION QUALIFER", "^IBE(365.034,", List.copyOf(list));
  }

  private static void addFields_365_035_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_035() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_035_0(list);
    return new FileManDD.FileSchema("365.035", "X12 271 PROCEDURE CODING METHOD", "^IBE(365.035,", List.copyOf(list));
  }

  private static void addFields_365_036_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_036() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_036_0(list);
    return new FileManDD.FileSchema("365.036", "X12 271 DELIVERY PATTERN", "^IBE(365.036,", List.copyOf(list));
  }

  private static void addFields_365_037_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_037() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_037_0(list);
    return new FileManDD.FileSchema("365.037", "X12 271 PATIENT RELATIONSHIP", "^IBE(365.037,", List.copyOf(list));
  }

  private static void addFields_365_038_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_038() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_038_0(list);
    return new FileManDD.FileSchema("365.038", "X12 271 INJURY CATEGORY", "^IBE(365.038,", List.copyOf(list));
  }

  private static void addFields_365_039_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_039() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_039_0(list);
    return new FileManDD.FileSchema("365.039", "X12 271 MILITARY PERSONNEL INFO STATUS CODE", "^IBE(365.039,", List.copyOf(list));
  }

  private static void addFields_365_041_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_041() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_041_0(list);
    return new FileManDD.FileSchema("365.041", "X12 271 MILITARY GOVT SERVICE AFFILIATION", "^IBE(365.041,", List.copyOf(list));
  }

  private static void addFields_365_042_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_042() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_042_0(list);
    return new FileManDD.FileSchema("365.042", "X12 271 MILITARY SERVICE RANK", "^IBE(365.042,", List.copyOf(list));
  }

  private static void addFields_365_043_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_043() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_043_0(list);
    return new FileManDD.FileSchema("365.043", "X12 271 ENTITY TYPE QUALIFIER", "^IBE(365.043,", List.copyOf(list));
  }

  private static void addFields_365_044_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_044() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_044_0(list);
    return new FileManDD.FileSchema("365.044", "X12 271 CODE LIST QUALIFIER", "^IBE(365.044,", List.copyOf(list));
  }

  private static void addFields_365_045_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_045() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_045_0(list);
    return new FileManDD.FileSchema("365.045", "X12 271 NATURE OF INJURY CODES", "^IBE(365.045,", List.copyOf(list));
  }

  private static void addFields_365_046_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE LAST EDITED", "dateLastEdited", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FSC CONTROLLED", "fscControlled", "SET_OF_CODES", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_046() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_046_0(list);
    return new FileManDD.FileSchema("365.046", "X12 271 MILITARY EMPLOYMENT STATUS CODE", "^IBE(365.046,", List.copyOf(list));
  }

  private static void addFields_365_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PAYER", "payer", "POINTER", "0", "3", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMISSION STATUS", "transmissionStatus", "POINTER", "0", "4", "365.14", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BUFFER ENTRY", "bufferEntry", "POINTER", "0", "5", "355.33", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NO. OF TRANSMISSIONS", "noOfTransmissions", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NO. OF RETRIES", "noOfRetries", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE OF FUTURE TRANSMISSION", "dateOfFutureTransmission", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "WHICH EXTRACT", "whichExtract", "SET_OF_CODES", "0", "10", "", List.of("1:Buffer", "2:Appt", "4:EICD", "5:REQUEST ELECTRONIC", "6:ICB/VISTA", "7:MBI REQUEST"), false));
    list.add(new FileManDD.FieldSpec(".11", "QUERY FLAG", "queryFlag", "SET_OF_CODES", "0", "11", "", List.of("I:Identification", "V:Verification"), false));
    list.add(new FileManDD.FieldSpec(".12", "SERVICE DATE", "serviceDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INSUR RECORD IEN", "insurRecordIen", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "OVERRIDE FRESHNESS FLAG", "overrideFreshnessFlag", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "STATUS DATE", "statusDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "HL7 SUBSCRIBER ID FIELD", "hl7SubscriberIdField", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "FRESHNESS DATE", "freshnessDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "PASS BUFFER?", "passBuffer", "SET_OF_CODES", "0", "18", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".19", "HL7 PATIENT ID FIELD", "hl7PatientIdField", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "SERVICE TYPE CODE", "serviceTypeCode", "POINTER", "0", "20", "365.013", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "EICD INS-FND IEN", "eicdInsFndIen", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ORIGINAL INSUR CO NAME", "originalInsurCoName", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "GROUP NUMBER", "groupNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "GROUP NAME", "groupName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "ORIGINAL SUBSCRIBER ID", "originalSubscriberId", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HL7 MESSAGES", "hl7Messages", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "MANUAL REQUEST DATE/TIME", "manualRequestDateTime", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "SOURCE OF INFORMATION", "sourceOfInformation", "POINTER", "3", "2", "355.12", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_365_1_0(list);
    return new FileManDD.FileSchema("365.1", "IIV TRANSMISSION QUEUE", "^IBCN(365.1,", List.copyOf(list));
  }

  private static void addFields_365_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTO MATCH VALUE", "autoMatchValue", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSURANCE COMPANY NAME", "insuranceCompanyName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ENTERED BY", "enteredBy", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "LAST EDITED BY", "lastEditedBy", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ORIGINAL ENTERED VALUE", "originalEnteredValue", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "ORIGINAL INSURANCE COMPANY", "originalInsuranceCompany", "STRING", "0", "8", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_365_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_365_11_0(list);
    return new FileManDD.FileSchema("365.11", "IIV AUTO MATCH", "^IBCN(365.11,", List.copyOf(list));
  }

  private static void addFields_365_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAYER NAME", "payerName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VA NATIONAL ID", "vaNationalId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CMS NATIONAL ID", "cmsNationalId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "EDI ID NUMBER - PROF", "ediIdNumberProf", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EDI ID NUMBER - INST", "ediIdNumberInst", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEACTIVATED", "deactivated", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE/TIME DEACTIVATED", "dateTimeDeactivated", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ISBLUE", "isblue", "SET_OF_CODES", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "APPLICATION", "application", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_365_12_0(list);
    return new FileManDD.FileSchema("365.12", "PAYER", "^IBE(365.12,", List.copyOf(list));
  }

  private static void addFields_365_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_365_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_365_13_0(list);
    return new FileManDD.FileSchema("365.13", "PAYER APPLICATION", "^IBE(365.13,", List.copyOf(list));
  }

  private static void addFields_365_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_365_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_365_14_0(list);
    return new FileManDD.FileSchema("365.14", "IIV TRANSMISSION STATUS", "^IBE(365.14,", List.copyOf(list));
  }

  private static void addFields_365_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ASCII VALUE FOR IIV STATUS", "asciiValueForIivStatus", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EXPAND ENTRY ACTION", "expandEntryAction", "SET_OF_CODES", "0", "3", "", List.of("1:EE Update is Allowed", "0:EE Update is Not Allowed"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CORRECTIVE ACTION", "correctiveAction", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_365_15_0(list);
    return new FileManDD.FileSchema("365.15", "IIV STATUS TABLE", "^IBE(365.15,", List.copyOf(list));
  }

  private static void addFields_365_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EICD TRANSMISSION", "eicdTransmission", "POINTER", "0", "1", "365.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EICD DATE CREATED", "eicdDateCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EICD PAYER", "eicdPayer", "POINTER", "0", "3", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "EICD TRACE NUMBER", "eicdTraceNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EICD PATIENT", "eicdPatient", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "EICD RESPONSE", "eicdResponse", "POINTER", "0", "6", "365", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EICD RESPONSE RESULT", "eicdResponseResult", "SET_OF_CODES", "0", "7", "", List.of("0:Error", "1:Active Policies Found", "2:No Active Policies Found", "3:Clearinghouse Timeout"), false));
    list.add(new FileManDD.FieldSpec("5", "INSURANCE DISCOVERED", "insuranceDiscovered", "MULTIPLE", "INS-FND", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_365_18_0(list);
    return new FileManDD.FileSchema("365.18", "EIV EICD TRACKING", "^IBCN(365.18,", List.copyOf(list));
  }

  private static void addFields_365_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DIRECTION", "direction", "SET_OF_CODES", "0", "3", "", List.of("S:SENDER", "R:RECEIVER"), true));
    list.add(new FileManDD.FieldSpec("1.01", "SENDER STATUS", "senderStatus", "SET_OF_CODES", "1", "1", "", List.of("W:WAITING", "P:PARTIAL", "C:COMPLETE", "F:FAILED MISSING DATA"), false));
    list.add(new FileManDD.FieldSpec("1.02", "PAYER", "payer", "POINTER", "1", "2", "365.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INSUR RECORD IEN", "insurRecordIen", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "EIV AUTO-UPDATE", "eivAutoUpdate", "SET_OF_CODES", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "SENDER BUFFER", "senderBuffer", "POINTER", "1", "5", "355.33", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "SENDER SUBSCRIBER ID", "senderSubscriberId", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "SEND COORDINATION OF BENEFITS", "sendCoordinationOfBenefits", "SET_OF_CODES", "1", "7", "", List.of("1:Primary", "2:Secondary", "3:Tertiary"), false));
    list.add(new FileManDD.FieldSpec("1.08", "ICB PROCESSED BUFFER", "icbProcessedBuffer", "SET_OF_CODES", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DESTINATION VAMC", "destinationVamc", "MULTIPLE", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "RECEIVER STATUS", "receiverStatus", "SET_OF_CODES", "2", "1", "", List.of("S:SAVED TO BUFFER", "V:VISITED TOO LONG AGO", "R:RECEIVE IIU DATA IS OFF", "D:DUPLICATE", "I:IIU ENABLED IS OFF", "E:ERROR SAVING TO IIU", "B:ERROR SAVING TO BUFFER"), false));
    list.add(new FileManDD.FieldSpec("2.02", "RECEIVER STATUS DATE/TIME", "receiverStatusDateTime", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "RECEIVER BUFFER", "receiverBuffer", "POINTER", "2", "3", "355.33", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "ORIGINATING VAMC", "originatingVamc", "MULTIPLE", "2.1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_365_19_0(list);
    return new FileManDD.FileSchema("365.19", "INTERFACILITY INSURANCE UPDATE", "^IBCN(365.19,", List.copyOf(list));
  }

  private static void addFields_365_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESPONSE ID", "responseId", "POINTER", "0", "1", "365", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "2", "", List.of("0:Not Reviewed", "1:In Process", "2:Complete"), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENT", "comment", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_365_2_0(list);
    return new FileManDD.FileSchema("365.2", "IIV RESPONSE REVIEW", "^IBCN(365.2,", List.copyOf(list));
  }

  private static void addFields_365_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RECEIVED DATE/TIME", "receivedDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BPS RESPONSE", "bpsResponse", "POINTER", "0", "3", "9002313.03", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSACTION STATUS", "transactionStatus", "SET_OF_CODES", "0", "4", "", List.of("A:APPROVED", "R:REJECTED"), false));
    list.add(new FileManDD.FieldSpec(".05", "BUFFER ENTRY", "bufferEntry", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DO NOT PURGE", "doNotPurge", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.1", "INSURANCE SUB IEN", "insuranceSubIen", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "INSURANCE IEN", "insuranceIen", "POINTER", "1", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "INSURANCE COMPANY NAME", "insuranceCompanyName", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "GROUP PLAN IEN", "groupPlanIen", "POINTER", "1", "4", "355.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "GROUP NUMBER", "groupNumber", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "SUBSCRIBER ID", "subscriberId", "STRING", "1", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_365_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_365_3_0(list);
    return new FileManDD.FileSchema("365.3", "EIV E1 TRANSACTION RESPONSE LOG", "^IBCN(365.3,", List.copyOf(list));
  }

  private static void addFields_366_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLOCKED?", "blocked", "SET_OF_CODES", "0", "2", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "PRIMARY CONTACT NAME", "primaryContactName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PRIMARY CONTACT PREFIX", "primaryContactPrefix", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PRIMARY CONTACT DEGREE", "primaryContactDegree", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ALTERNATE CONTACT NAME", "alternateContactName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "ALTERNATE CONTACT PREFIX", "alternateContactPrefix", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ALTERNATE CONTACT DEGREE", "alternateContactDegree", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTACT MEANS", "contactMeans", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_366_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_366_01_0(list);
    return new FileManDD.FileSchema("366.01", "NCPDP PROCESSOR", "^IBCNR(366.01,", List.copyOf(list));
  }

  private static void addFields_366_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "PRIMARY CONTACT NAME", "primaryContactName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PRIMARY CONTACT PREFIX", "primaryContactPrefix", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PRIMARY CONTACT DEGREE", "primaryContactDegree", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ALTERNATE CONTACT NAME", "alternateContactName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "ALTERNATE CONTACT PREFIX", "alternateContactPrefix", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ALTERNATE CONTACT DEGREE", "alternateContactDegree", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTACT MEANS", "contactMeans", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_366_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_366_02_0(list);
    return new FileManDD.FileSchema("366.02", "PHARMACY BENEFITS MANAGER (PBM)", "^IBCNR(366.02,", List.copyOf(list));
  }

  private static void addFields_366_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "NAME - SHORT", "nameShort", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("BC:Blue Cross", "CO:Commercial", "TC:TRICARE", "UC:Uncategorized"), false));
    list.add(new FileManDD.FieldSpec(".06", "REGION", "region", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "PRIMARY CONTACT NAME", "primaryContactName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PRIMARY CONTACT PREFIX", "primaryContactPrefix", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PRIMARY CONTACT DEGREE", "primaryContactDegree", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ALTERNATE CONTACT NAME", "alternateContactName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "ALTERNATE CONTACT PREFIX", "alternateContactPrefix", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ALTERNATE CONTACT DEGREE", "alternateContactDegree", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTACT MEANS", "contactMeans", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "PHARMACY BENEFITS MANAGER NAME", "pharmacyBenefitsManagerName", "POINTER", "10", "1", "366.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "BANKING IDENTIFICATION NUMBER", "bankingIdentificationNumber", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "PROCESSOR CONTROL NUMBER (PCN)", "processorControlNumberPcn", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "NCPDP PROCESSOR NAME", "ncpdpProcessorName", "POINTER", "10", "4", "366.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "ENABLED?", "enabled", "SET_OF_CODES", "10", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("10.06", "SOFTWARE VENDOR ID", "softwareVendorId", "STRING", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "BILLING PAYER SHEET NAME", "billingPayerSheetName", "POINTER", "10", "7", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "REVERSAL PAYER SHEET NAME", "reversalPayerSheetName", "POINTER", "10", "8", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "REBILL PAYER SHEET NAME", "rebillPayerSheetName", "POINTER", "10", "9", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "MAXIMUM NCPDP TRANSACTIONS", "maximumNcpdpTransactions", "NUMBER", "10", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "TEST BILLING PAYER SHEET", "testBillingPayerSheet", "POINTER", "10", "11", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.12", "TEST REVERSAL PAYER SHEET NAME", "testReversalPayerSheetName", "POINTER", "10", "12", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.13", "TEST REBILL PAYER SHEET NAME", "testRebillPayerSheetName", "POINTER", "10", "13", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.14", "TEST ELIGIBILITY SHEET NAME", "testEligibilitySheetName", "POINTER", "10", "14", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.15", "ELIGIBILITY PAYER SHEET NAME", "eligibilityPayerSheetName", "POINTER", "10", "15", "9002313.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "RX PRIMARY CONTACT NAME", "rxPrimaryContactName", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "RX PRIMARY CONTACT PREFIX", "rxPrimaryContactPrefix", "STRING", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.03", "RX PRIMARY CONTACT DEGREE", "rxPrimaryContactDegree", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "RX ALTERNATE CONTACT NAME", "rxAlternateContactName", "STRING", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.05", "RX ALTERNATE CONTACT PREFIX", "rxAlternateContactPrefix", "STRING", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.06", "RX ALTERNATE CONTACT DEGREE", "rxAlternateContactDegree", "STRING", "11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RX CONTACT MEANS", "rxContactMeans", "MULTIPLE", "12", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_366_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_366_03_0(list);
    return new FileManDD.FileSchema("366.03", "PLAN", "^IBCNR(366.03,", List.copyOf(list));
  }

  private static void addFields_366_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_366_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_366_11_0(list);
    return new FileManDD.FileSchema("366.11", "NCPDP PROCESSOR APPLICATION", "^IBCNR(366.11,", List.copyOf(list));
  }

  private static void addFields_366_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_366_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_366_12_0(list);
    return new FileManDD.FileSchema("366.12", "PHARMACY BENEFITS MANAGER (PBM) APPLICATION", "^IBCNR(366.12,", List.copyOf(list));
  }

  private static void addFields_366_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_366_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_366_13_0(list);
    return new FileManDD.FileSchema("366.13", "PLAN APPLICATION", "^IBCNR(366.13,", List.copyOf(list));
  }

  private static void addFields_366_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EVENT", "event", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_366_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_366_14_0(list);
    return new FileManDD.FileSchema("366.14", "IB NCPDP EVENT LOG", "^IBCNR(366.14,", List.copyOf(list));
  }

  private static void addFields_366_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRESCRIPTION REFERENCE", "prescriptionReference", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RATE ELIGIBILITY DETERMINED", "rateEligibilityDetermined", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RATE TYPE DETERMINED", "rateTypeDetermined", "POINTER", "0", "3", "399.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COPAYMENT CHARGE", "copaymentCharge", "POINTER", "0", "4", "350", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_366_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_366_15_0(list);
    return new FileManDD.FileSchema("366.15", "IB NCPDP PRESCRIPTION", "^IBCNR(366.15,", List.copyOf(list));
  }

  private static void addFields_366_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NON-BILLABLE REASON", "nonBillableReason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_366_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_366_17_0(list);
    return new FileManDD.FileSchema("366.17", "IB NCPDP NON-BILLABLE REASONS", "^IBCNR(366.17,", List.copyOf(list));
  }

  private static void addFields_367_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSMISSION QUEUE", "transmissionQueue", "POINTER", "0", "2", "367.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RESPONSE TYPE", "responseType", "SET_OF_CODES", "0", "3", "", List.of("R:REQUESTED", "U:UNSOLICITED"), true));
    list.add(new FileManDD.FieldSpec(".04", "INSURANCE COMPANY", "insuranceCompany", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROCESSING STATUS", "processingStatus", "SET_OF_CODES", "0", "5", "", List.of("R:RESPONSE PROCESSED", "X:EXCEPTION REPORT", "EL:ERROR WITH LEGACY IDS", "ED:ERROR WITH DATA", "EXR:ERROR - EXCEPTION REPORT REJECT"), false));
    list.add(new FileManDD.FieldSpec(".06", "STATUS DATE/TIME", "statusDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VISTA UNIQUE ID", "vistaUniqueId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PARENT CHP (HPID)", "parentChpHpid", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CHP/SHP", "chpShp", "SET_OF_CODES", "0", "9", "", List.of("C:CHP", "S:SHP"), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE OF FUTURE PURGE", "dateOfFuturePurge", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "IDENTIFIERS", "identifiers", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_367() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_367_0(list);
    return new FileManDD.FileSchema("367", "HPID/OEID RESPONSE", "^IBCNH(367,", List.copyOf(list));
  }

  private static void addFields_367_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSURANCE COMPANY", "insuranceCompany", "POINTER", "0", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "4", "", List.of("A:AWAITING RESPONSE", "R:RESPONSE PROCESSED", "X:EXCEPTION REPORT", "EL:ERROR WITH LEGACY IDS", "ED:ERROR WITH DATA", "EXR:ERROR - EXCEPTION REPORT REJECT"), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS DATE/TIME", "statusDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESPONSE", "response", "POINTER", "0", "7", "367", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "IDENTIFIERS", "identifiers", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "CITY", "city", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "STATE", "state", "POINTER", "2", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "ZIP CODE", "zipCode", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "BILLING COMPANY NAME", "billingCompanyName", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "TYPE OF COVERAGE", "typeOfCoverage", "POINTER", "2", "7", "355.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PHONE NUMBER", "phoneNumber", "STRING", "2", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_367_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_367_1_0(list);
    return new FileManDD.FileSchema("367.1", "HPID/OEID TRANSMISSION QUEUE", "^IBCNH(367.1,", List.copyOf(list));
  }

  private static void addFields_367_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_367_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_367_11_0(list);
    return new FileManDD.FileSchema("367.11", "INSURANCE COMPANY ID TYPE", "^IBE(367.11,", List.copyOf(list));
  }

  private static void addFields_368_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUEST DATE/TIME", "requestDateTime", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSACTION DATE/TIME", "transactionDateTime", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PAYER NAME", "payerName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PAYER IDENTIFIER", "payerIdentifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PAYER CONTACT NAME", "payerContactName", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "PAYER CONTACT COMM TYPE 1", "payerContactCommType1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "PAYER CONTACT COMM TYPE 2", "payerContactCommType2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "PAYER CONTACT COMM TYPE 3", "payerContactCommType3", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "PAYER CONTACT COMMUNICATION 1", "payerContactCommunication1", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "PAYER CONTACT COMMUNICATION 2", "payerContactCommunication2", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "PAYER CONTACT COMMUNICATION 3", "payerContactCommunication3", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "INFORMATION RECEIVER NAME", "informationReceiverName", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "INFORMATION RECEIVER ID", "informationReceiverId", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "SERVICE PROVIDER NAME", "serviceProviderName", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "SERVICE PROV FED TAXPAYER CODE", "serviceProvFedTaxpayerCode", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "SERVICE PROVIDER ID", "serviceProviderId", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "PATIENT NAME", "patientName", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "PATIENT PRIMARY IDENTIFIER", "patientPrimaryIdentifier", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "PATIENT CONTROL NUMBER", "patientControlNumber", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "PAYER CLAIM CONTROL NUMBER", "payerClaimControlNumber", "STRING", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.03", "MEDICAL RECORD NUMBER", "medicalRecordNumber", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "CLEARINGHOUSE TRACE NUMBER", "clearinghouseTraceNumber", "STRING", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "RESPONSE DUE DATE", "responseDueDate", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "REPORT TRANSMISSION CODE", "reportTransmissionCode", "STRING", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STC SEQ", "stcSeq", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.03", "CLAIM SERVICE START DATE", "claimServiceStartDate", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.04", "CLAIM SERVICE END DATE", "claimServiceEndDate", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.05", "CLAIM SERVICE PERIOD", "claimServicePeriod", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.01", "PAYER RESPONSE CONTACT NAME", "payerResponseContactName", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.01", "PAYER RESP CONTACT COMM TYPE 1", "payerRespContactCommType1", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.02", "PAYER RESP CONTACT COMM TYPE 2", "payerRespContactCommType2", "STRING", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.03", "PAYER RESP CONTACT COMM TYPE 3", "payerRespContactCommType3", "STRING", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "PAYER RESPONSE CONTACT COMM 1", "payerResponseContactComm1", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "PAYER RESPONSE CONTACT COMM 2", "payerResponseContactComm2", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "PAYER RESPONSE CONTACT COMM 3", "payerResponseContactComm3", "STRING", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "PAYER RESP CONTACT ADDR LINE 1", "payerRespContactAddrLine1", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "PAYER RESP CONTACT ADDR LINE 2", "payerRespContactAddrLine2", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "PAYER RESP CONTACT CITY", "payerRespContactCity", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "PAYER RESP CONTACT STATE", "payerRespContactState", "STRING", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.05", "PAYER RESP CONTACT ZIP CODE", "payerRespContactZipCode", "STRING", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.06", "PAYER RESP CONTACT COUNTRY", "payerRespContactCountry", "STRING", "20", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.07", "PAYER RESP CONT CNTRY SUBDIV", "payerRespContCntrySubdiv", "STRING", "20", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "STC-SVC LINE STAT INFO SEQ", "stcSvcLineStatInfoSeq", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.03", "PRIMARY LOINC", "primaryLoinc", "STRING", "22", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.01", "REFERENCE ID-INST TYPE OF BILL", "referenceIdInstTypeOfBill", "STRING", "25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.01", "PAYER CONTACT COMM 1 EXTENSION", "payerContactComm1Extension", "STRING", "26", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.01", "PAYER CONTACT COMM 2 EXTENSION", "payerContactComm2Extension", "STRING", "27", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.01", "PAYER CONTACT COMM 3 EXTENSION", "payerContactComm3Extension", "STRING", "28", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.01", "PAYER RESP CONTACT COMM 1 EXT", "payerRespContactComm1Ext", "STRING", "29", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "PAYER RESP CONTACT COMM 2 EXT", "payerRespContactComm2Ext", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.01", "PAYER RESP CONTACT COMM 3 EXT", "payerRespContactComm3Ext", "STRING", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.01", "PAYER ENTITY IDENTIFIER CODE", "payerEntityIdentifierCode", "STRING", "80", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.02", "PAYER ENTITY TYPE QUALIFIER", "payerEntityTypeQualifier", "STRING", "80", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.03", "PAYER ID CODE QUALIFIER", "payerIdCodeQualifier", "STRING", "80", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.04", "PAYER CONTACT FUNCTION CODE", "payerContactFunctionCode", "STRING", "80", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.05", "INFORMATION RECEIVER ENTITY ID", "informationReceiverEntityId", "STRING", "80", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.06", "INFO RECEIVER ENTITY TYPE", "infoReceiverEntityType", "STRING", "80", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.07", "INFO RECEIVER ID QUALIFIER", "infoReceiverIdQualifier", "STRING", "80", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.08", "SERVICE PROV ENTITY ID CODE", "serviceProvEntityIdCode", "STRING", "80", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.09", "SERVICE PROV ENTITY TYPE QUAL", "serviceProvEntityTypeQual", "STRING", "80", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.1", "SERVICE PROVIDER ID QUALIFIER", "serviceProviderIdQualifier", "STRING", "80", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.11", "PATIENT ENTITY IDENTIFIER CODE", "patientEntityIdentifierCode", "STRING", "80", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.12", "PATIENT ENTITY TYPE QUALIFIER", "patientEntityTypeQualifier", "STRING", "80", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.13", "PATIENT ID CODE QUALIFIER", "patientIdCodeQualifier", "STRING", "80", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.14", "PAYER CLAIM TRACE TYPE CODE", "payerClaimTraceTypeCode", "STRING", "80", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.18", "REFERENCE ID QUALIFIER-PT CRTL", "referenceIdQualifierPtCrtl", "STRING", "80", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.19", "REFERENCE ID QUALIFIER-INST", "referenceIdQualifierInst", "STRING", "80", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.2", "REFERENCE ID QUALIFIER-MRN", "referenceIdQualifierMrn", "STRING", "80", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.21", "REFERENCE ID QUALIFIER-CTN", "referenceIdQualifierCtn", "STRING", "80", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.22", "CLAIM SERVICE DT/TM QUALIFIER", "claimServiceDtTmQualifier", "STRING", "80", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.23", "CLAIM SERV DT/TM PERIOD QUAL", "claimServDtTmPeriodQual", "STRING", "80", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.24", "RESPONSE DUE DT/TM QUALIFIER", "responseDueDtTmQualifier", "STRING", "80", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.25", "RESPONSE DUE DT/TM PERIOD QUAL", "responseDueDtTmPeriodQual", "STRING", "80", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.26", "CLAIM SUPP INFO REPORT TYPE", "claimSuppInfoReportType", "STRING", "80", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.27", "PAYER RESP CONTACT FUNC CODE", "payerRespContactFuncCode", "STRING", "80", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.29", "SERVICE LINE DT/TM QUALIFIER", "serviceLineDtTmQualifier", "STRING", "80", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.3", "SERVICE LINE DT/TM PERIOD QUAL", "serviceLineDtTmPeriodQual", "STRING", "80", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.02", "REQUEST DATE/TIME [D]", "requestDateTimeD", "DATE_FM", "100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.03", "MESSAGE DATE/TIME [D]", "messageDateTimeD", "DATE_FM", "100", "3", "", List.of(), false));
  }

  private static void addFields_368_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("101.01", "PAYER NAME [D]", "payerNameD", "POINTER", "101", "1", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.01", "PAYER CONTACT COMM TYPE 1 [D]", "payerContactCommType1D", "POINTER", "102", "1", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.02", "PAYER CONTACT COMM TYPE 2 [D]", "payerContactCommType2D", "POINTER", "102", "2", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.03", "PAYER CONTACT COMM TYPE 3 [D]", "payerContactCommType3D", "POINTER", "102", "3", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("109.01", "PATIENT NAME [D]", "patientNameD", "POINTER", "109", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("111.01", "PATIENT CONTROL NUMBER [D]", "patientControlNumberD", "POINTER", "111", "1", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("112.01", "RESPONSE DUE DATE [D]", "responseDueDateD", "DATE_FM", "112", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "STC SEQ [D]", "stcSeqD", "MULTIPLE", "113", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.03", "CLAIM SERVICE START DATE [D]", "claimServiceStartDateD", "DATE_FM", "114", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.04", "CLAIM SERVICE END DATE [D]", "claimServiceEndDateD", "DATE_FM", "114", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.01", "PAYER RESP CONT COM TYPE 1 [D]", "payerRespContComType1D", "POINTER", "116", "1", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.02", "PAYER RESP CONT COM TYPE 2 [D]", "payerRespContComType2D", "POINTER", "116", "2", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.03", "PAYER RESP CONT COM TYPE 3 [D]", "payerRespContComType3D", "POINTER", "116", "3", "365.021", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.04", "PAYER RESP CONTACT ADDR ST [D]", "payerRespContactAddrStD", "POINTER", "120", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.05", "PAYER RESP CONT POSTAL/ZIP [D]", "payerRespContPostalZipD", "POINTER", "120", "5", "5.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.06", "PAYER RESP CONTACT COUNTRY [D]", "payerRespContactCountryD", "POINTER", "120", "6", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "STC-SVC LINE STAT INFO SEQ [D]", "stcSvcLineStatInfoSeqD", "MULTIPLE", "121", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.01", "DELETED FLAG", "deletedFlag", "SET_OF_CODES", "200", "1", "", List.of("0:Not Deleted", "1:Deleted"), false));
    list.add(new FileManDD.FieldSpec("200.02", "DELETED DATE/TIME", "deletedDateTime", "DATE_FM", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.03", "DELETED BY", "deletedBy", "POINTER", "200", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.04", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "200", "4", "", List.of("0:NOT BEING REVIEWED", "1:REVIEW IN PROCESS"), false));
    list.add(new FileManDD.FieldSpec("200.05", "REVIEW STATUS DATE/TIME", "reviewStatusDateTime", "DATE_FM", "200", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.06", "REVIEW STATUS BY", "reviewStatusBy", "POINTER", "200", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "RFAI WORKLIST COMMENTS", "rfaiWorklistComments", "MULTIPLE", "201", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_368() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(104);
    addFields_368_0(list);
    addFields_368_1(list);
    return new FileManDD.FileSchema("368", "HEALTH CARE CLAIM RFAI (277)", "^IBA(368,", List.copyOf(list));
  }

  private static void addFields_368_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLAIM STATUS CATEGORY CODE", "claimStatusCategoryCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_368_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_368_001_0(list);
    return new FileManDD.FileSchema("368.001", "X12 277 CLAIM STATUS CATEGORY", "^IBE(368.001,", List.copyOf(list));
  }

  private static void addFields_368_002_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_368_002() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_368_002_0(list);
    return new FileManDD.FileSchema("368.002", "X12 277 PRODUCT OR SERVICE ID QUAL", "^IBE(368.002,", List.copyOf(list));
  }

  private static void addFields_372_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGES PER BATCH", "messagesPerBatch", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SERVICE MASTER DIRECTORY", "serviceMasterDirectory", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL GROUP FOR SERVICE MASTER", "mailGroupForServiceMaster", "POINTER", "0", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MAIL GROUP FOR CHARGE", "mailGroupForCharge", "POINTER", "0", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CHARGE PROCESSOR RUNNING", "chargeProcessorRunning", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "CHARGE PROCESS START TIME", "chargeProcessStartTime", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "MASTER SWITCH", "masterSwitch", "SET_OF_CODES", "1", "1", "", List.of("1:ON", "0:OFF"), true));
    list.add(new FileManDD.FieldSpec("1.02", "EFFECTIVE DATE/TIME", "effectiveDateTime", "DATE_FM", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CURRENT CHARGE ID", "currentChargeId", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SWITCH HISTORY", "switchHistory", "MULTIPLE", "H", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SERVICE MASTER HISTORY", "serviceMasterHistory", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_372() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_372_0(list);
    return new FileManDD.FileSchema("372", "PFSS SITE PARAMETERS", "^IBBAS(372,", List.copyOf(list));
  }

  private static void addFields_373_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CHARGE NUMBER", "chargeNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "0", "2", "375", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "UNIQUE CHARGE ID", "uniqueChargeId", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("CG:CHARGE", "CD:CREDIT"), true));
    list.add(new FileManDD.FieldSpec(".06", "DEPARTMENT", "department", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "SERVICE CODE", "serviceCode", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "ORDER IEN", "orderIen", "POINTER", "0", "8", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CLINICAL EVENT ID", "clinicalEventId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE/TIME CREATED", "dateTimeCreated", "DATE_FM", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "HL7 MESSAGE ID", "hl7MessageId", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "TEST PATIENT", "testPatient", "SET_OF_CODES", "0", "20", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3.03", "PROCEDURE CODE", "procedureCode", "POINTER", "PR1", "3", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.05", "PROCEDURE DATE/TIME", "procedureDateTime", "DATE_FM", "PR1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.06", "FUNCTIONAL TYPE", "functionalType", "STRING", "PR1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "SURGEON", "surgeon", "POINTER", "PR1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "ATTENDING SURGEON", "attendingSurgeon", "POINTER", "PR1", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.16", "PROCEDURE CODE MODIFIER(S)", "procedureCodeModifierS", "STRING", "PR1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIAGNOSIS", "diagnosis", "MULTIPLE", "DG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SC/EI CLASSIFICATION", "scEiClassification", "MULTIPLE", "ZCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "TRANSACTION DATE", "transactionDate", "DATE_FM", "FT1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.06", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "FT1", "6", "", List.of("CG:CHARGE", "CD:CREDIT"), true));
    list.add(new FileManDD.FieldSpec("6.07", "CHARGE CODE", "chargeCode", "NUMBER", "FT1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "TRANSACTION QUANTITY", "transactionQuantity", "NUMBER", "FT1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "DEPARTMENT CODE", "departmentCode", "STRING", "FT1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.16", "ASSIGNED PATIENT LOCATION", "assignedPatientLocation", "POINTER", "FT1", "16", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.18", "PATIENT TYPE", "patientType", "SET_OF_CODES", "FT1", "18", "", List.of("0:NOT RX COPAY EXEMPT", "1:RX COPAY EXEMPT"), false));
    list.add(new FileManDD.FieldSpec("6.2", "PERFORMED BY", "performedBy", "POINTER", "FT1", "20", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.21", "ORDERED BY", "orderedBy", "POINTER", "FT1", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.22", "UNIT COST", "unitCost", "NUMBER", "FT1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.29", "NDC", "ndc", "STRING", "FT1", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.31", "TRANSACTION REF. KEY", "transactionRefKey", "SET_OF_CODES", "FT1", "31", "", List.of("1:PSO NSC RX COPAY", "2:PSO SC RX COPAY", "3:PSO NSC RX COPAY CANCEL", "4:PSO NSC RX COPAY UPDATE", "5:PSO SC RX COPAY CANCEL", "6:PSO SC RX COPAY UPDATE"), false));
    list.add(new FileManDD.FieldSpec("7.01", "QUANTITY/TIMING", "quantityTiming", "STRING", "RXE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.15", "RX NUMBER", "rxNumber", "STRING", "RXE", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.17", "REFILLS DISPENSED", "refillsDispensed", "NUMBER", "RXE", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.18", "DATE OF MOST RECENT FILL", "dateOfMostRecentFill", "DATE_FM", "RXE", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.31", "SUPPLEMENTARY CODE", "supplementaryCode", "STRING", "RXE", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROCEDURE TEXT", "procedureText", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.01", "VENDOR", "vendor", "POINTER", "23", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.02", "OBL#", "obl", "STRING", "23", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.01", "STATUS", "status", "SET_OF_CODES", "99", "1", "", List.of("E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("99.02", "ERROR TEXT", "errorText", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.03", "ERROR DATE/TIME", "errorDateTime", "DATE_FM", "99", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_373() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(43);
    addFields_373_0(list);
    return new FileManDD.FileSchema("373", "PFSS CHARGE CACHE", "^IBBAD(373,", List.copyOf(list));
  }

  private static void addFields_375_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCOUNT REFERENCE", "accountReference", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXTERNAL ACCOUNT NUMBER", "externalAccountNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "APPLICATION REFERENCE", "applicationReference", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EXTERNAL ACCT REC'D", "externalAcctRecD", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "TEST PATIENT", "testPatient", "SET_OF_CODES", "0", "20", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.02", "PATIENT CLASS", "patientClass", "SET_OF_CODES", "PV1", "2", "", List.of("I:INPATIENT", "O:OUTPATIENT"), true));
    list.add(new FileManDD.FieldSpec("1.03", "PATIENT LOCATION", "patientLocation", "POINTER", "PV1", "3", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "APPOINTMENT TYPE", "appointmentType", "POINTER", "PV1", "4", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "PV1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "CONSULTING PHYSICIAN", "consultingPhysician", "POINTER", "PV1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PURPOSE OF VISIT", "purposeOfVisit", "SET_OF_CODES", "PV1", "10", "", List.of("1:C&P", "2:10-10", "3:SV", "4:UV"), false));
    list.add(new FileManDD.FieldSpec("1.17", "ADMITTING PHYSICIAN", "admittingPhysician", "POINTER", "PV1", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.18", "PRIMARY STOP CODE", "primaryStopCode", "POINTER", "PV1", "18", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.25", "CHECK-IN DATE/TIME", "checkInDateTime", "DATE_FM", "PV1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.41", "CREDIT STOP CODE", "creditStopCode", "POINTER", "PV1", "41", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.44", "ADMIT DATE/TIME", "admitDateTime", "DATE_FM", "PV1", "44", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.45", "DISCHARGE DATE/TIME", "dischargeDateTime", "DATE_FM", "PV1", "45", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "ALTERNATE VISIT ID", "alternateVisitId", "STRING", "PV1", "50", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.51", "WORKLOAD NON-COUNT", "workloadNonCount", "SET_OF_CODES", "PV1", "51", "", List.of("Y:WNC", "N:WC"), false));
    list.add(new FileManDD.FieldSpec("1.52", "OTHER PROVIDER", "otherProvider", "POINTER", "PV1", "52", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "ELIGIBILITY OF VISIT", "eligibilityOfVisit", "POINTER", "PV2", "7", "8.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "EXPECTED ADMIT DATE/TIME", "expectedAdmitDateTime", "DATE_FM", "PV2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.24", "APPOINTMENT STATUS", "appointmentStatus", "SET_OF_CODES", "PV2", "24", "", List.of("R:SCHEDULED/KEPT", "I:INPATIENT", "NS:NO-SHOW", "NSR:NO-SHOW/RESCHEDULED", "CP:CANCELLED BY PATIENT", "CPR:CANCELLED BY PATIENT/RESCHEDULED", "CC:CANCELLED BY CLINIC", "CCR:CANCELLED BY CLINIC/RESCHEDULED", "NT:NO ACTION TAKEN"), false));
    list.add(new FileManDD.FieldSpec("2.46", "PT STATUS EFFECTIVE DATE", "ptStatusEffectiveDate", "DATE_FM", "PV2", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PROCEDURE CODE", "procedureCode", "POINTER", "PR1", "3", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "FUNCTIONAL TYPE", "functionalType", "STRING", "PR1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "SURGEON", "surgeon", "POINTER", "PR1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.16", "PROCEDURE CODE MODIFIER(S)", "procedureCodeModifierS", "STRING", "PR1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIAGNOSIS", "diagnosis", "MULTIPLE", "DG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SC/EI CLASSIFICATION", "scEiClassification", "MULTIPLE", "ZCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROCEDURE TEXT", "procedureText", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DIAGNOSIS TEXT", "diagnosisText", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FACILITY ID", "facilityId", "POINTER", "13", "1", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.01", "SURGICAL CASE #", "surgicalCase", "POINTER", "14", "1", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.02", "SURGICAL SPECIALTY", "surgicalSpecialty", "POINTER", "14", "2", "45.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.01", "RADIOLOGY CLINICAL HX", "radiologyClinicalHx", "POINTER", "15", "1", "75.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.01", "OUTSIDE LOCATION", "outsideLocation", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "EVENT HISTORY", "eventHistory", "MULTIPLE", "99", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_375() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_375_0(list);
    return new FileManDD.FileSchema("375", "PFSS ACCOUNT", "^IBBAA(375,", List.copyOf(list));
  }

  private static void addFields_399_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL NUMBER", "billNumber", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT DATE", "eventDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "LOCATION OF CARE", "locationOfCare", "SET_OF_CODES", "0", "4", "", List.of("1:HOSPITAL (INCLUDES CLINIC) - INPT. OR OPT.", "2:SKILLED NURSING (NHCU)", "7:CLINIC (WHEN INDEPENDENT OR SATELLITE)"), true));
    list.add(new FileManDD.FieldSpec(".05", "BILL CLASSIFICATION", "billClassification", "SET_OF_CODES", "0", "5", "", List.of("1:INPATIENT (MEDICARE PART A)", "2:HUMANITARIAN EMERGENCY (INPT./MEDICARE PART B)", "3:OUTPATIENT", "4:HUMANITARIAN EMERGENCY (OPT./ESRD)"), true));
    list.add(new FileManDD.FieldSpec(".06", "TIMEFRAME OF BILL", "timeframeOfBill", "SET_OF_CODES", "0", "6", "", List.of("1:ADMIT THRU DISCHARGE", "2:INTERIM - FIRST CLAIM", "3:INTERIM - CONTINUING CLAIM", "4:INTERIM - LAST CLAIM", "5:LATE CHARGES ONLY", "6:ADJUSTMENT PRIOR CLAIM", "7:REPLACEMENT PRIOR CLAIM", "8:VOID/CANCEL PRIOR CLAIM", "0:NON-PAY/ZERO CLAIM"), true));
    list.add(new FileManDD.FieldSpec(".07", "RATE TYPE", "rateType", "POINTER", "0", "7", "399.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PTF ENTRY NUMBER", "ptfEntryNumber", "POINTER", "0", "8", "45", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PROCEDURE CODING METHOD", "procedureCodingMethod", "SET_OF_CODES", "0", "9", "", List.of("4:CPT-4", "5:HCPCS (HCFA COMMON PROCEDURE CODING SYSTEM)", "9:ICD"), false));
    list.add(new FileManDD.FieldSpec(".11", "WHO'S RESPONSIBLE FOR BILL?", "whoSResponsibleForBill", "SET_OF_CODES", "0", "11", "", List.of("p:PATIENT", "i:INSURER", "o:OTHER"), true));
    list.add(new FileManDD.FieldSpec(".13", "STATUS", "status", "SET_OF_CODES", "0", "13", "", List.of("0:CLOSED", "1:ENTERED/NOT REVIEWED", "2:REQUEST MRA", "3:AUTHORIZED", "4:PRNT/TX", "5:**NOT USED**", "7:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec(".14", "STATUS DATE", "statusDate", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "BILL COPIED FROM", "billCopiedFrom", "POINTER", "0", "15", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "NON-VA DISCHARGE DATE", "nonVaDischargeDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PRIMARY BILL", "primaryBill", "POINTER", "0", "17", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "SC AT TIME OF CARE", "scAtTimeOfCare", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "FORM TYPE", "formType", "POINTER", "0", "19", "353", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "AUTO", "auto", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".21", "CURRENT BILL PAYER SEQUENCE", "currentBillPayerSequence", "SET_OF_CODES", "0", "21", "", List.of("P:PRIMARY INSURANCE", "S:SECONDARY INSURANCE", "T:TERTIARY INSURANCE", "A:PATIENT"), false));
    list.add(new FileManDD.FieldSpec(".22", "DEFAULT DIVISION", "defaultDivision", "POINTER", "0", "22", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "UB-04 LOCATION OF CARE", "ub04LocationOfCare", "SET_OF_CODES", "0", "24", "", List.of("1:HOSPITAL - INPT OR OPT (INCLUDES CLINICS)", "2:SKILLED NURSING (NHCU)", "3:HOME HEALTH AGENCY", "7:CLINIC (ONLY INDEPENDENT/SATELITE)", "8:SPEC. FACILITY HOSP/AMB SURG CTR"), true));
    list.add(new FileManDD.FieldSpec(".25", "UB-04 BILL CLASSIFICATION", "ub04BillClassification", "POINTER", "0", "25", "399.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".26", "UB-04 TIMEFRAME OF BILL", "ub04TimeframeOfBill", "SET_OF_CODES", "0", "26", "", List.of("1:ADMIT THRU DISCHARGE", "2:INTERIM - 1ST CLAIM", "3:INTERIM - CONTINUING CLAIM", "4:INTERIM - LAST CLAIM", "5:LATE CHARGES ONLY", "6:ADJUSTMENT CLAIM", "7:REPLACEMENT CLAIM", "8:VOID/CANCEL PRIOR CLAIM", "0:NON-PAY/ZERO CLAIM"), true));
    list.add(new FileManDD.FieldSpec(".27", "BILL CHARGE TYPE", "billChargeType", "SET_OF_CODES", "0", "27", "", List.of("1:INSTITUTIONAL", "2:PROFESSIONAL"), false));
    list.add(new FileManDD.FieldSpec(".28", "INITIAL DATE OF SERVICE", "initialDateOfService", "DATE_FM", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DATE ENTERED", "dateEntered", "DATE_FM", "S", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENTERED/EDITED BY", "enteredEditedBy", "POINTER", "S", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INITIAL REVIEW", "initialReview", "STRING", "S", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INITIAL REVIEW DATE", "initialReviewDate", "DATE_FM", "S", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INITIAL REVIEWER", "initialReviewer", "POINTER", "S", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SECONDARY REVIEW", "secondaryReview", "STRING", "S", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MRA REQUESTED DATE", "mraRequestedDate", "DATE_FM", "S", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MRA REQUESTOR", "mraRequestor", "POINTER", "S", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "AUTHORIZE BILL GENERATION?", "authorizeBillGeneration", "STRING", "S", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AUTHORIZATION DATE", "authorizationDate", "DATE_FM", "S", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTHORIZER", "authorizer", "POINTER", "S", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE FIRST PRINTED", "dateFirstPrinted", "DATE_FM", "S", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "FIRST PRINTED BY", "firstPrintedBy", "POINTER", "S", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST PRINTED", "dateLastPrinted", "DATE_FM", "S", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LAST PRINTED BY", "lastPrintedBy", "POINTER", "S", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CANCEL BILL?", "cancelBill", "STRING", "S", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DATE BILL CANCELLED", "dateBillCancelled", "DATE_FM", "S", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "BILL CANCELLED BY", "billCancelledBy", "POINTER", "S", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "REASON CANCELLED", "reasonCancelled", "STRING", "S", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "LAST AUSTIN CONFIRM DATE", "lastAustinConfirmDate", "DATE_FM", "TX", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LAST ELECTRONIC EXTRACT DATE", "lastElectronicExtractDate", "DATE_FM", "TX", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MRA RECORDED DATE", "mraRecordedDate", "DATE_FM", "TX", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "IS DUPLICATE?", "isDuplicate", "SET_OF_CODES", "S", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("24", "CLAIM MRA STATUS", "claimMraStatus", "SET_OF_CODES", "TX", "5", "", List.of("0:NO MRA NEEDED", "1N:MRA NEEDED/NOT YET REQUESTED", "1R:MRA REQUESTED", "C:VALID MRA RECEIVED", "A:MRA SKIPPED"), false));
    list.add(new FileManDD.FieldSpec("25", "REQUEST AN MRA?", "requestAnMra", "STRING", "TX", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRINTED VIA EDI?", "printedViaEdi", "SET_OF_CODES", "TX", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("27", "FORCE CLAIM TO PRINT", "forceClaimToPrint", "SET_OF_CODES", "TX", "8", "", List.of("0:NO FORCED PRINT", "1:FORCE LOCAL PRINT", "2:*FORCE CLEARINGHOUSE PRINT"), false));
    list.add(new FileManDD.FieldSpec("28", "FORCE PRINT MRA SECONDARY", "forcePrintMraSecondary", "SET_OF_CODES", "TX", "9", "", List.of("0:NO FORCED PRINT", "1:MEDICARE SECONDARY FORCE LOCAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("28.1", "MRA REVIEW STATUS", "mraReviewStatus", "SET_OF_CODES", "TX", "10", "", List.of("0:NOT BEING REVIEWED", "1:REVIEW IN PROCESS"), false));
    list.add(new FileManDD.FieldSpec("29", "BILL CLONED TO", "billClonedTo", "POINTER", "S1", "1", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "BILL CLONED FROM", "billClonedFrom", "POINTER", "S1", "2", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE BILL CLONED", "dateBillCloned", "DATE_FM", "S1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "BILL CLONED BY", "billClonedBy", "POINTER", "S1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REASON CLONED", "reasonCloned", "STRING", "S1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AUTO PROCESSED FROM CLAIM", "autoProcessedFromClaim", "POINTER", "S1", "6", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AUTO PROCESS", "autoProcess", "SET_OF_CODES", "S1", "7", "", List.of("1:WORKLIST", "2:AUTO LOCAL PRINT", "3:AUTO EDI", "4:NO LONGER ON WORKLIST"), false));
    list.add(new FileManDD.FieldSpec("36", "AUTO PROCESS REASON", "autoProcessReason", "POINTER", "S1", "8", "350.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "REMOVED FROM WORKLIST BY", "removedFromWorklistBy", "POINTER", "S1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "ON TAS PCR?", "onTasPcr", "SET_OF_CODES", "S1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "REMOVED FROM WORKLIST HOW", "removedFromWorklistHow", "SET_OF_CODES", "UF32", "4", "", List.of("RM:REMOVE ACTION", "PC:PROCESS COB ACTION", "CL:CLONE ACTION", "CA:CANCELLED ACTION", "CR:CORRECTED ACTION"), false));
    list.add(new FileManDD.FieldSpec("39", "REMOVED FROM WORKLIST DATE", "removedFromWorklistDate", "DATE_FM", "UF32", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CONDITION CODE", "conditionCode", "MULTIPLE", "CC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OCCURRENCE CODE", "occurrenceCode", "MULTIPLE", "OC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "REVENUE CODE", "revenueCode", "MULTIPLE", "RC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "OP VISITS DATE(S)", "opVisitsDateS", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "REASON(S) DISAPPROVED-INITIAL", "reasonSDisapprovedInitial", "MULTIPLE", "D1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "REASON(S) DISAPPROVED-SECOND", "reasonSDisapprovedSecond", "MULTIPLE", "D2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "RETURNED LOG DATE/TIME", "returnedLogDateTime", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "VALUE CODE", "valueCode", "MULTIPLE", "CV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "OTHER CARE", "otherCare", "MULTIPLE", "OT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "*CPT PROCEDURE CODE (1)", "cptProcedureCode1", "POINTER", "C", "1", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "*CPT PROCEDURE CODE (2)", "cptProcedureCode2", "POINTER", "C", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "*CPT PROCEDURE CODE (3)", "cptProcedureCode3", "POINTER", "C", "3", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "*ICD PROCEDURE CODE (1)", "icdProcedureCode1", "POINTER", "C", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "*ICD PROCEDURE CODE (2)", "icdProcedureCode2", "POINTER", "C", "5", "80.1", List.of(), false));
  }

  private static void addFields_399_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("56", "*ICD PROCEDURE CODE (3)", "icdProcedureCode3", "POINTER", "C", "6", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "*HCFA PROCEDURE CODE (1)", "hcfaProcedureCode1", "POINTER", "C", "7", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "*HCFA PROCEDURE CODE (2)", "hcfaProcedureCode2", "POINTER", "C", "8", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "*HCFA PROCEDURE CODE (3)", "hcfaProcedureCode3", "POINTER", "C", "9", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OUTPATIENT DIAGNOSIS", "outpatientDiagnosis", "STRING", "C", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "*PROCDEDURE DATE (1)", "procdedureDate1", "DATE_FM", "C", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "*PROCEDURE DATE (2)", "procedureDate2", "DATE_FM", "C", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "*PROCEDURE DATE (3)", "procedureDate3", "DATE_FM", "C", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("65", "*ICD DIAGNOSIS CODE (2)", "icdDiagnosisCode2", "POINTER", "C", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "*ICD DIAGNOSIS CODE (3)", "icdDiagnosisCode3", "POINTER", "C", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "*ICD DIAGNOSIS CODE (4)", "icdDiagnosisCode4", "POINTER", "C", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "*ICD DIAGNOSIS CODE (5)", "icdDiagnosisCode5", "POINTER", "C", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "MRA REQUEST CLAIM COMMENTS", "mraRequestClaimComments", "MULTIPLE", "TXC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "EOB CLAIM COMMENTS", "eobClaimComments", "MULTIPLE", "TXC2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "BANDING DATE", "bandingDate", "DATE_FM", "DEN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "TREATMENT MONTHS COUNT", "treatmentMonthsCount", "NUMBER", "DEN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "TREATMENT MONTHS REMAINING", "treatmentMonthsRemaining", "NUMBER", "DEN", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "TREATMENT INDICATOR", "treatmentIndicator", "SET_OF_CODES", "DEN", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("96", "TOOTH NUMBER", "toothNumber", "MULTIPLE", "DEN1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "DENTAL CLAIM NOTE", "dentalClaimNote", "STRING", "DEN2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PRIMARY INSURANCE CARRIER", "primaryInsuranceCarrier", "POINTER", "M", "1", "36", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "SECONDARY INSURANCE CARRIER", "secondaryInsuranceCarrier", "POINTER", "M", "2", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TERTIARY INSURANCE CARRIER", "tertiaryInsuranceCarrier", "POINTER", "M", "3", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "MAILING ADDRESS NAME", "mailingAddressName", "STRING", "M", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "MAILING ADDRESS STREET", "mailingAddressStreet", "STRING", "M", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "MAILING ADDRESS STREET2", "mailingAddressStreet2", "STRING", "M", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "MAILING ADDRESS CITY", "mailingAddressCity", "STRING", "M", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "MAILING ADDRESS STATE", "mailingAddressState", "POINTER", "M", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "MAILING ADDRESS ZIP CODE", "mailingAddressZipCode", "STRING", "M", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*PATIENT SHORT MAILING ADDRESS", "patientShortMailingAddress", "STRING", "M", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("111", "RESPONSIBLE INSTITUTION", "responsibleInstitution", "POINTER", "M", "11", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("112", "PRIMARY INSURANCE POLICY", "primaryInsurancePolicy", "STRING", "M", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "SECONDARY INSURANCE POLICY", "secondaryInsurancePolicy", "STRING", "M", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "TERTIARY INSURANCE POLICY", "tertiaryInsurancePolicy", "STRING", "M", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "MAILING ADDRESS STREET3", "mailingAddressStreet3", "STRING", "M1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "PRIMARY PROVIDER #", "primaryProvider", "STRING", "M1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "SECONDARY PROVIDER #", "secondaryProvider", "STRING", "M1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "TERTIARY PROVIDER #", "tertiaryProvider", "STRING", "M1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PRIMARY BILL #", "primaryBill2", "POINTER", "M1", "5", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "SECONDARY BILL #", "secondaryBill", "POINTER", "M1", "6", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "TERTIARY BILL #", "tertiaryBill", "POINTER", "M1", "7", "399", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "PRIMARY ID QUALIFIER", "primaryIdQualifier", "POINTER", "M1", "10", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "SECONDARY ID QUALIFIER", "secondaryIdQualifier", "POINTER", "M1", "11", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "TERTIARY ID QUALIFIER", "tertiaryIdQualifier", "POINTER", "M1", "12", "355.97", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "BILL PAYER CARRIER", "billPayerCarrier", "POINTER", "MP", "1", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "BILL PAYER POLICY", "billPayerPolicy", "STRING", "MP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PRIMARY PAYER-ALT ID TYPE", "primaryPayerAltIdType", "POINTER", "M2", "1", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "PRIMARY PAYER-ALT ID", "primaryPayerAltId", "STRING", "M2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "SECONDARY PAYER-ALT ID TYPE", "secondaryPayerAltIdType", "POINTER", "M2", "3", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "SECONDARY PAYER-ALT ID", "secondaryPayerAltId", "STRING", "M2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "TERTIARY PAYER-ALT ID TYPE", "tertiaryPayerAltIdType", "POINTER", "M2", "5", "355.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "TERTIARY PAYER-ALT ID", "tertiaryPayerAltId", "STRING", "M2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "STATEMENT COVERS FROM", "statementCoversFrom", "DATE_FM", "U", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("152", "STATEMENT COVERS TO", "statementCoversTo", "DATE_FM", "U", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("153", "POWER OF ATTORNEY COMPLETED?", "powerOfAttorneyCompleted", "STRING", "U", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("154", "WHOSE EMPLOYMENT INFO.?", "whoseEmploymentInfo", "SET_OF_CODES", "U", "4", "", List.of("p:PATIENT", "s:SPOUSE"), true));
    list.add(new FileManDD.FieldSpec("155", "IS THIS A SENSITIVE RECORD?", "isThisASensitiveRecord", "STRING", "U", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("156", "ASSIGNMENT OF BENEFITS", "assignmentOfBenefits", "STRING", "U", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("157", "R.O.I. FORM(S) COMPLETED?", "rOIFormSCompleted", "STRING", "U", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "TYPE OF ADMISSION", "typeOfAdmission", "SET_OF_CODES", "U", "8", "", List.of("1:EMERGENCY", "2:URGENT", "3:ELECTIVE", "4:NEWBORN", "5:TRAUMA", "9:INFORMATION NOT AVAILABLE"), false));
    list.add(new FileManDD.FieldSpec("159", "SOURCE OF ADMISSION", "sourceOfAdmission", "SET_OF_CODES", "U", "9", "", List.of("1:PHYSICIAN REFERRAL", "2:CLINIC REFERRAL", "3:HMO REFERRAL", "4:TRANSFER FROM HOSPITAL", "5:TRANSFER FROM SKILLED NURSING FAC.", "6:TRANSFER FROM OTHER HEALTH CARE FAC.", "7:EMERGENCY ROOM", "8:COURT/LAW ENFORCEMENT", "9:INFO NOT AVAILABLE"), false));
    list.add(new FileManDD.FieldSpec("159.5", "NON-PTF ADMISSION HOUR", "nonPtfAdmissionHour", "STRING", "U", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "ACCIDENT HOUR", "accidentHour", "STRING", "U", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "DISCHARGE BEDSECTION", "dischargeBedsection", "POINTER", "U", "11", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "DISCHARGE STATUS", "dischargeStatus", "POINTER", "U", "12", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "TREATMENT AUTHORIZATION CODE", "treatmentAuthorizationCode", "STRING", "U", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "BC/BS PROVIDER #", "bcBsProvider", "STRING", "U", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("165", "LENGTH OF STAY", "lengthOfStay", "STRING", "U", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "UNABLE TO WORK FROM", "unableToWorkFrom", "DATE_FM", "U", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "UNABLE TO WORK TO", "unableToWorkTo", "DATE_FM", "U", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "*PLACE OF SERVICE", "placeOfService", "POINTER", "U", "18", "353.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "*TYPE OF SERVICE", "typeOfService", "POINTER", "U", "19", "353.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "PPS", "pps", "POINTER", "U1", "15", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "TOTAL CHARGES", "totalCharges", "NUMBER", "U1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "OFFSET AMOUNT", "offsetAmount", "NUMBER", "U1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "OFFSET DESCRIPTION", "offsetDescription", "STRING", "U1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "*UB82 FORM LOCATOR 2", "ub82FormLocator2", "STRING", "U1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "*FORM LOCATOR 9", "formLocator9", "STRING", "U1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "*FORM LOCATOR 27", "formLocator27", "STRING", "U1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "*FORM LOCATOR 45", "formLocator45", "STRING", "U1", "7", "", List.of(), false));
  }

  private static void addFields_399_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("208", "*BILL COMMENT", "billComment", "STRING", "U1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "FISCAL YEAR 1", "fiscalYear1", "STRING", "U1", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("210", "*FY 1 CHARGES", "fy1Charges", "NUMBER", "U1", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("211", "FISCAL YEAR 2", "fiscalYear2", "STRING", "U1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "*FY 2 CHARGES", "fy2Charges", "NUMBER", "U1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "*FORM LOCATOR 92", "formLocator92", "STRING", "U1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "*FORM LOCATOR 93", "formLocator93", "STRING", "U1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "POINTER", "U2", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "COVERED DAYS", "coveredDays", "NUMBER", "U2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "NON-COVERED DAYS", "nonCoveredDays", "NUMBER", "U2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "PRIMARY PRIOR PAYMENT", "primaryPriorPayment", "NUMBER", "U2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "SECONDARY PRIOR PAYMENT", "secondaryPriorPayment", "NUMBER", "U2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "TERTIARY PRIOR PAYMENT", "tertiaryPriorPayment", "NUMBER", "U2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "CO-INSURANCE DAYS", "coInsuranceDays", "NUMBER", "U2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "PROVIDER", "provider", "MULTIPLE", "PRV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "SECONDARY AUTHORIZATION CODE", "secondaryAuthorizationCode", "STRING", "U2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "TERTIARY AUTHORIZATION CODE", "tertiaryAuthorizationCode", "STRING", "U2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "NON-VA FACILITY", "nonVaFacility", "POINTER", "U2", "10", "355.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "NON-VA CARE TYPE", "nonVaCareType", "SET_OF_CODES", "U2", "11", "", List.of("1:FEE BASIS, NON-LAB", "2:FEE BASIS, LAB", "3:NON-FEE BASIS, NON-LAB", "4:NON-FEE BASIS, LAB"), false));
    list.add(new FileManDD.FieldSpec("234", "NON-VA CARE ID #", "nonVaCareId", "STRING", "U2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "LAB CLIA NUMBER", "labCliaNumber", "STRING", "U2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236", "HOMEBOUND", "homebound", "SET_OF_CODES", "U2", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("237", "DATE LAST SEEN", "dateLastSeen", "DATE_FM", "U2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "SPECIAL PROGRAM INDICATOR", "specialProgramIndicator", "SET_OF_CODES", "U2", "16", "", List.of("01:EPSDT/CHAP", "02:Phys Handicapped Children Program", "03:Special Fed Funding", "05:Disability", "07:Induced Abortion - Danger to Life", "08:Induced Abortion - Rape or Incest", "09:2nd Opinion/Surgery"), false));
    list.add(new FileManDD.FieldSpec("239", "PRIMARY EMC ID CARE UNIT", "primaryEmcIdCareUnit", "STRING", "U2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "SECONDARY EMC ID CARE UNIT", "secondaryEmcIdCareUnit", "STRING", "U2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "TERTIARY EMC ID CARE UNIT", "tertiaryEmcIdCareUnit", "STRING", "U2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "MAMMOGRAPHY CERT NUMBER", "mammographyCertNumber", "STRING", "U3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "SERVICE FACILITY TAXONOMY", "serviceFacilityTaxonomy", "POINTER", "U3", "2", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "NON-VA FACILITY TAXONOMY", "nonVaFacilityTaxonomy", "POINTER", "U3", "3", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "LAST XRAY DATE", "lastXrayDate", "DATE_FM", "U3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "DATE OF INITIAL TREATMENT", "dateOfInitialTreatment", "DATE_FM", "U3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "DATE OF ACUTE MANIFESTATION", "dateOfAcuteManifestation", "DATE_FM", "U3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "PATIENT CONDITION CODE", "patientConditionCode", "SET_OF_CODES", "U3", "7", "", List.of("A:Acute Condition", "C:Chronic Condition", "D:Non-acute Condition", "E:Non-Life Threatening", "F:Routine", "G:Symptomatic", "M:Acute Manifestation of a Chronic Condition"), false));
    list.add(new FileManDD.FieldSpec("249", "PRV DIAGNOSIS (1)", "prvDiagnosis1", "POINTER", "U3", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "PRV DIAGNOSIS (2)", "prvDiagnosis2", "POINTER", "U3", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "PRV DIAGNOSIS (3)", "prvDiagnosis3", "POINTER", "U3", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "BILLING PROVIDER TAXONOMY", "billingProviderTaxonomy", "POINTER", "U3", "11", "8932.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "PRIMARY REFERRAL NUMBER", "primaryReferralNumber", "STRING", "UF32", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "SECONDARY REFERRAL NUMBER", "secondaryReferralNumber", "STRING", "UF32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "TERTIARY REFERRAL NUMBER", "tertiaryReferralNumber", "STRING", "UF32", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "COB TOTAL NON-COVERED AMOUNT", "cobTotalNonCoveredAmount", "NUMBER", "U4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "PROPERTY/CASUALTY CLAIM NUMBER", "propertyCasualtyClaimNumber", "STRING", "U4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "PROP/CAS DATE OF 1ST CONTACT", "propCasDateOf1stContact", "DATE_FM", "U4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "DISABILITY START DATE", "disabilityStartDate", "DATE_FM", "U4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "DISABILITY END DATE", "disabilityEndDate", "DATE_FM", "U4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "PRIMARY SURGICAL PROC CODE", "primarySurgicalProcCode", "POINTER", "U4", "7", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("267", "SECONDARY SURGICAL PROC CODE", "secondarySurgicalProcCode", "POINTER", "U4", "8", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("268", "PROPERTY/CASUALTY CONTACT NAME", "propertyCasualtyContactName", "STRING", "U4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269", "PROP/CAS COMMUNICATION NUMBER", "propCasCommunicationNumber", "NUMBER", "U4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269.1", "PROP/CAS EXTENSION NUMBER", "propCasExtensionNumber", "NUMBER", "U4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "AMBULANCE P/U ADDRESS 1", "ambulancePUAddress1", "STRING", "U5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272", "AMBULANCE P/U ADDRESS 2", "ambulancePUAddress2", "STRING", "U5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "AMBULANCE P/U CITY", "ambulancePUCity", "STRING", "U5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "AMBULANCE P/U STATE", "ambulancePUState", "POINTER", "U5", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "AMBULANCE P/U ZIP", "ambulancePUZip", "STRING", "U5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("276", "AMBULANCE D/O LOCATION", "ambulanceDOLocation", "STRING", "U6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("277", "AMBULANCE D/O ADDRESS 1", "ambulanceDOAddress1", "STRING", "U6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "AMBULANCE D/O ADDRESS 2", "ambulanceDOAddress2", "STRING", "U6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "AMBULANCE D/O CITY", "ambulanceDOCity", "STRING", "U6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "AMBULANCE D/O STATE", "ambulanceDOState", "POINTER", "U6", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "AMBULANCE D/O ZIP", "ambulanceDOZip", "STRING", "U6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("282", "ASSUMED CARE DATE", "assumedCareDate", "DATE_FM", "U4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("283", "RELINQUISHED CARE DATE", "relinquishedCareDate", "DATE_FM", "U4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284", "ATTACHMENT CONTROL NUMBER", "attachmentControlNumber", "STRING", "U8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("285", "ATTACHMENT REPORT TYPE", "attachmentReportType", "POINTER", "U8", "2", "353.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("286", "ATTACHMENT REPORT TRANS CODE", "attachmentReportTransCode", "SET_OF_CODES", "U8", "3", "", List.of("AA:Available on Request at Provider Site", "BM:By Mail", "EL:Electronically Only", "EM:E-Mail", "FT:File Transfer", "FX:By Fax"), false));
    list.add(new FileManDD.FieldSpec("287", "PATIENT WEIGHT (LB)", "patientWeightLb", "NUMBER", "U7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("288", "TRANSPORT REASON CODE", "transportReasonCode", "POINTER", "U7", "2", "353.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("289", "AMBULANCE TRANSPORT DISTANCE", "ambulanceTransportDistance", "NUMBER", "U7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "ROUND TRIP PURPOSE DESCRIPTION", "roundTripPurposeDescription", "STRING", "U7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "STRETCHER PURPOSE DESCRIPTION", "stretcherPurposeDescription", "STRING", "U7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "AMBULANCE CONDITION INDICATOR", "ambulanceConditionIndicator", "MULTIPLE", "U9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "PRIMARY NODE", "primaryNode", "STRING", "I1", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "SECONDARY NODE", "secondaryNode", "STRING", "I2", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("303", "TERTIARY NODE", "tertiaryNode", "STRING", "I3", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("304", "PROCEDURES", "procedures", "MULTIPLE", "CP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("371", "PRIMARY NODE 7", "primaryNode7", "STRING", "I17", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("372", "SECONDARY NODE 7", "secondaryNode7", "STRING", "I27", "E1,240", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("373", "TERTIARY NODE 7", "tertiaryNode7", "STRING", "I37", "E1,240", "", List.of(), true));
  }

  private static void addFields_399_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("400", "BLOCK 31", "block31", "STRING", "UF2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("402", "BILL REMARKS", "billRemarks", "STRING", "UF2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("453", "FORM LOCATOR 64A", "formLocator64a", "STRING", "UF3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("454", "FORM LOCATOR 64B", "formLocator64b", "STRING", "UF3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("455", "FORM LOCATOR 64C", "formLocator64c", "STRING", "UF3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("457", "*FORM LOCATOR 57", "formLocator57", "STRING", "UF31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("458", "*FORM LOCATOR 78", "formLocator78", "STRING", "UF31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("459", "FORM LOC 19-UNSPECIFIED DATA", "formLoc19UnspecifiedData", "STRING", "UF31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460", "ECME NUMBER", "ecmeNumber", "STRING", "M1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("461", "ECME APPROVAL", "ecmeApproval", "STRING", "M1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("471", "PRIMARY INSURANCE HPID", "primaryInsuranceHpid", "NUMBER", "M1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("472", "SECONDARY INSURANCE HPID", "secondaryInsuranceHpid", "NUMBER", "M1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("473", "TERTIARY INSURANCE HPID", "tertiaryInsuranceHpid", "NUMBER", "M1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("474", "PRIMARY HPID EDIT DATE/TIME", "primaryHpidEditDateTime", "DATE_FM", "MP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("475", "PRIMARY HPID CHANGES MADE BY", "primaryHpidChangesMadeBy", "POINTER", "MP", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("476", "SECONDARY HPID EDIT DATE/TIME", "secondaryHpidEditDateTime", "DATE_FM", "MP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("477", "SECONDARY HPID CHANGES MADE BY", "secondaryHpidChangesMadeBy", "POINTER", "MP", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("478", "TERTIARY HPID EDIT DATE/TIME", "tertiaryHpidEditDateTime", "DATE_FM", "MP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("479", "TERTIARY HPID CHANGES MADE BY", "tertiaryHpidChangesMadeBy", "POINTER", "MP", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10003", "FL-24K", "fl24k", "STRING", "10001", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10004", "PROVIDER NAME", "providerName", "POINTER", "10001", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "L-SPONSOR CODE/SSN", "lSponsorCodeSsn", "STRING", "500001", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500002", "L-CHECK BOX 1 OTH", "lCheckBox1Oth", "STRING", "10001", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500003", "L-BLK1 CHOICES", "lBlk1Choices", "SET_OF_CODES", "500003", "1", "", List.of("GRP:                              X", "OTH:                                            X"), false));
  }

  private static FileManDD.FileSchema buildSchema_399() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(264);
    addFields_399_0(list);
    addFields_399_1(list);
    addFields_399_2(list);
    addFields_399_3(list);
    return new FileManDD.FileSchema("399", "BILL/CLAIMS", "^DGCR(399,", List.copyOf(list));
  }

  private static void addFields_399_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "OCCURRENCE CODE", "occurrenceCode", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "BEDSECTION", "bedsection", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "IB ACTION TYPE (COPAYMENT)", "ibActionTypeCopayment", "POINTER", "0", "7", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "IB ACTION TYPE (PER DIEM)", "ibActionTypePerDiem", "POINTER", "0", "8", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "OCC RELATED TO", "occRelatedTo", "SET_OF_CODES", "0", "9", "", List.of("1:EMPLOYMENT", "2:AUTO ACCIDENT", "3:OTHER ACCIDENT"), false));
    list.add(new FileManDD.FieldSpec(".17", "OCCURRENCE SPAN", "occurrenceSpan", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "VALUE CODE", "valueCode", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "VALUE CODE AMOUNT", "valueCodeAmount", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "BILLABLE SERVICE", "billableService", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "BILLABLE EVENT", "billableEvent", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".22", "CONDITION CODE", "conditionCode", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".23", "BILL CLASSIFICATION", "billClassification", "SET_OF_CODES", "0", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".24", "VALID LOCATION OF CARE VALUES", "validLocationOfCareValues", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "OTHER CARE", "otherCare", "POINTER", "0", "25", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "VALUE CODE OBSOLETE DATE", "valueCodeObsoleteDate", "DATE_FM", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "VALUE CODE HELP TEXT", "valueCodeHelpText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VALUE CODE AMOUNT SCREEN", "valueCodeAmountScreen", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_399_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_399_1_0(list);
    return new FileManDD.FileSchema("399.1", "MCCR UTILITY", "^DGCR(399.1,", List.copyOf(list));
  }

  private static void addFields_399_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVENUE CODE", "revenueCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STANDARD ABBREVIATION", "standardAbbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTIVATE", "activate", "SET_OF_CODES", "0", "3", "", List.of("1:ACTIVATE CODE", "0:INACTIVATE CODE"), true));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ALL INCLUSIVE", "allInclusive", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_399_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_399_2_0(list);
    return new FileManDD.FileSchema("399.2", "REVENUE CODE", "^DGCR(399.2,", List.copyOf(list));
  }

  private static void addFields_399_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILL NAME", "billName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "IS THIS A THIRD PARTY BILL?", "isThisAThirdPartyBill", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "ACCOUNTS RECEIVABLE CATEGORY", "accountsReceivableCategory", "POINTER", "0", "6", "430.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "WHO'S RESPONSIBLE", "whoSResponsible", "SET_OF_CODES", "0", "7", "", List.of("p:PATIENT", "i:INSURER", "o:OTHER (INSTITUTION)"), false));
    list.add(new FileManDD.FieldSpec(".08", "REIMBURSABLE INSURANCE?", "reimbursableInsurance", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "NSC STATEMENT ON UB BILLS", "nscStatementOnUbBills", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "ELECTRONIC TRANSMIT", "electronicTransmit", "SET_OF_CODES", "0", "10", "", List.of("0:NOT ALLOWED", "1:ALLOWED"), false));
    list.add(new FileManDD.FieldSpec(".11", "BILL RESULTING FROM", "billResultingFrom", "POINTER", "0", "11", "430.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("580950.1", "COLLECT?", "collect", "SET_OF_CODES", "AJK1UB", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_399_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_399_3_0(list);
    return new FileManDD.FileSchema("399.3", "RATE TYPE", "^DGCR(399.3,", List.copyOf(list));
  }

  private static void addFields_399_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_399_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_399_4_0(list);
    return new FileManDD.FileSchema("399.4", "MCCR INCONSISTENT DATA ELEMENTS", "^DGCR(399.4,", List.copyOf(list));
  }

  private static void addFields_399_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BILLING BEDSECTION", "billingBedsection", "POINTER", "0", "2", "399.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "REVENUE CODE", "revenueCode", "POINTER", "0", "3", "399.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AMOUNT", "amount", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ACTIVE", "active", "SET_OF_CODES", "0", "5", "", List.of("0:NOT ACTIVE", "1:YES, ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".06", "PAYORS TO USE WITH", "payorsToUseWith", "SET_OF_CODES", "0", "6", "", List.of("i:INSURANCE CO.", "p:PATIENTS", "o:OTHER (INSTITUTIONS)", "op:PATIENTS & INSTITUTIONS", "iop:ALL BUT CAT C'S", "iopc:ALL", "c:CAT C. BILLS ONLY", "opc:ALL BUT INSURANCE CO.'S"), false));
    list.add(new FileManDD.FieldSpec(".07", "NON-STANDARD RATE", "nonStandardRate", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_399_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_399_5_0(list);
    return new FileManDD.FileSchema("399.5", "BILLING RATES", "^DGCR(399.5,", List.copyOf(list));
  }

  private static void addFields_399_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INDUSTRY CODE", "industryCode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DATA NODE", "dataNode", "STRING", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_399_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_399_6_0(list);
    return new FileManDD.FileSchema("399.6", "CMN FORM TYPES", "^IBE(399.6,", List.copyOf(list));
  }

  private static void addFields_409_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BASIC DEFAULT ENCOUNTER FORM", "basicDefaultEncounterForm", "POINTER", "0", "2", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUPPLMNTL FORM - ESTBLSHED PT.", "supplmntlFormEstblshedPt", "POINTER", "0", "3", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SUPPLMNTL FORM - FIRST VISIT", "supplmntlFormFirstVisit", "POINTER", "0", "4", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORM W/O PATIENT DATA", "formWOPatientData", "POINTER", "0", "5", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SUPPLMNTL FORM #1 ALL PATIENTS", "supplmntlForm1AllPatients", "POINTER", "0", "6", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESERVED FOR FUTURE USE", "reservedForFutureUse", "POINTER", "0", "7", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SUPPLMNTL FORM #2 ALL PATIENTS", "supplmntlForm2AllPatients", "POINTER", "0", "8", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUPPLMNTL FORM #3 ALL PATIENTS", "supplmntlForm3AllPatients", "POINTER", "0", "9", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DON'T USE PCMM PROVIDERS", "donTUsePcmmProviders", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXCLUDED REPORT", "excludedReport", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_409_95_0(list);
    return new FileManDD.FileSchema("409.95", "PRINT MANAGER CLINIC SETUP", "^SD(409.95,", List.copyOf(list));
  }

  private static void addFields_409_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_96_0(list);
    return new FileManDD.FileSchema("409.96", "PRINT MANAGER DIVISION SETUP", "^SD(409.96,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(363.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String chargeSet,
      String effectiveDate,
      String inactiveDate,
      Double unitCharge,
      String revenueCode,
      String cptModifier,
      Double baseCharge,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "363.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (chargeSet != null && !chargeSet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, chargeSet);
      if (effectiveDate != null && !effectiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, effectiveDate);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactiveDate);
      if (unitCharge != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(unitCharge));
      if (revenueCode != null && !revenueCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, revenueCode);
      if (cptModifier != null && !cptModifier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, cptModifier);
      if (baseCharge != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(baseCharge));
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
      return new State(id, "IB", 192, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ib-192-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ib-192-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ib-192-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IB192Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: DGYQ | Name: DGYQ | ^DIC(9.4) IEN: 409 | Wave: 1
 *   Owned FileMan Files: 6 (6 with live ^DD schemas, 809 total ^DD fields) | Primary File: #405 (^DGPM()
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-dgyq-409")
public class DGYQ409Entity extends EventSourcedEntity<DGYQ409Entity.State, DGYQ409Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2:^DPT(", "391.1:^DG(391.1,", "405:^DGPM(", "41.1:^DGS(41.1,", "45:^DGPT(", "45.7:^DIC(45.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "405";
  public static final int DD_FILES_TYPED = 6;
  public static final int DD_FIELDS_TYPED = 809;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2", buildSchema_2());
    map.put("391.1", buildSchema_391_1());
    map.put("405", buildSchema_405());
    map.put("41.1", buildSchema_41_1());
    map.put("45", buildSchema_45());
    map.put("45.7", buildSchema_45_7());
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

  private static void addFields_391_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIVISION", "division", "MULTIPLE", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_391_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_391_1_0(list);
    return new FileManDD.FileSchema("391.1", "AMIS SEGMENT", "^DG(391.1,", List.copyOf(list));
  }

  private static void addFields_405_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION", "transaction", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "0", "4", "405.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TRANSFER FACILITY", "transferFacility", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WARD LOCATION", "wardLocation", "POINTER", "0", "6", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ROOM-BED", "roomBed", "POINTER", "0", "7", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRIMARY PHYSICIAN", "primaryPhysician", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FACILITY TREATING SPECIALTY", "facilityTreatingSpecialty", "POINTER", "0", "9", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DIAGNOSIS [SHORT]", "diagnosisShort", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "ADMITTED FOR SC CONDITION?", "admittedForScCondition", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "ADMITTING REGULATION", "admittingRegulation", "POINTER", "0", "12", "43.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ABSENCE RETURN DATE", "absenceReturnDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ADMISSION/CHECK-IN MOVEMENT", "admissionCheckInMovement", "POINTER", "0", "14", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "ASIH ADMISSION", "asihAdmission", "POINTER", "0", "15", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "PTF ENTRY", "ptfEntry", "POINTER", "0", "16", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DISCHARGE/CHECK-OUT MOVEMENT", "dischargeCheckOutMovement", "POINTER", "0", "17", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "MAS MOVEMENT TYPE", "masMovementType", "POINTER", "0", "18", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".19", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "19", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "0", "20", "8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".21", "ASIH TRANSFER", "asihTransfer", "POINTER", "0", "21", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".22", "ASIH SEQUENCE", "asihSequence", "NUMBER", "0", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "DMMS EPISODE NUMBER", "dmmsEpisodeNumber", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "RELATED PHYSICAL MOVEMENT", "relatedPhysicalMovement", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "SCHEDULED ADMISSION?", "scheduledAdmission", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "PTF PURGE STATUS", "ptfPurgeStatus", "SET_OF_CODES", "0", "26", "", List.of("1:PURGED", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".27", "VISIT FILE ENTRY", "visitFileEntry", "POINTER", "0", "27", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "REASON FOR LODGING", "reasonForLodging", "POINTER", "LD", "1", "406.41", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "LODGING COMMENTS", "lodgingComments", "STRING", "LD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "DISPOSITION", "disposition", "SET_OF_CODES", "LD", "3", "", List.of("a:ADMITTED", "d:DISMISSED"), true));
    list.add(new FileManDD.FieldSpec("40", "EXCLUDE FROM FACILITY DIR", "excludeFromFacilityDir", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FACILITY DIRECTORY EXCLUSION", "facilityDirectoryExclusion", "SET_OF_CODES", "DIR", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "FACILITY DIRECTORY TIME STAMP", "facilityDirectoryTimeStamp", "DATE_FM", "DIR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FACILITY DIRECTORY USER", "facilityDirectoryUser", "POINTER", "DIR", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SOURCE OF ADMISSION", "sourceOfAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PTF MOVEMENT NUMBER", "ptfMovementNumber", "NUMBER", "PTF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NEXT PTF MOVEMENT", "nextPtfMovement", "NUMBER", "PTF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ADMITTING CATEGORY", "admittingCategory", "POINTER", "PTF", "4", "35.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ELIGIBILITY", "eligibility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "IRT BACKGROUND JOB RUN", "irtBackgroundJobRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DIAGNOSIS", "diagnosis", "WORD_PROCESSING", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ENTERED BY", "enteredBy", "POINTER", "USR", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "ENTERED ON", "enteredOn", "DATE_FM", "USR", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "LAST EDITED BY", "lastEditedBy", "POINTER", "USR", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST EDITED ON", "lastEditedOn", "DATE_FM", "USR", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("200", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "LENGTH OF STAY", "lengthOfStay", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "PASS DAYS", "passDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "DAYS ABSENT", "daysAbsent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "ASIH DAYS", "asihDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ORIGINAL ADMISSION DATE", "originalAdmissionDate", "DATE_FM", "ORG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.01", "ODS AT ADMISSION", "odsAtAdmission", "SET_OF_CODES", "ODS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.02", "NON-VA FACILITY?", "nonVaFacility", "SET_OF_CODES", "ODS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.03", "AT VA EXPENSE?", "atVaExpense", "SET_OF_CODES", "ODS", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.04", "ODS ADMISSION ENTRY", "odsAdmissionEntry", "POINTER", "ODS", "4", "11500.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.05", "DISPLACED FOR ODS PATIENT?", "displacedForOdsPatient", "SET_OF_CODES", "ODS", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.06", "VA COST TO TRAVEL", "vaCostToTravel", "NUMBER", "ODS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.07", "DISPLACED PATIENT", "displacedPatient", "POINTER", "ODS", "7", "11500.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_405() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_405_0(list);
    return new FileManDD.FileSchema("405", "PATIENT MOVEMENT", "^DGPM(", List.copyOf(list));
  }

  private static void addFields_41_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RESERVATION DATE/TIME", "reservationDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LENGTH OF STAY EXPECTED", "lengthOfStayExpected", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ADMITTING DIAGNOSIS", "admittingDiagnosis", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PROVIDER", "provider", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SURGERY", "surgery", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "OPT/NSC STATUS", "optNscStatus", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "WARD", "ward", "POINTER", "0", "8", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "9", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "WARD OR TREATING SPECIALTY", "wardOrTreatingSpecialty", "SET_OF_CODES", "0", "10", "", List.of("W:WARD", "T:TREATING SPECIALTY"), true));
    list.add(new FileManDD.FieldSpec("11", "PERSON SCHEDULING ADMIT", "personSchedulingAdmit", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DIVISION", "division", "POINTER", "0", "12", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE/TIME CANCELLED", "dateTimeCancelled", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CANCELLED BY", "cancelledBy", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REASON CANCELLED", "reasonCancelled", "SET_OF_CODES", "0", "15", "", List.of("1:EXPIRED", "2:OVERDUE", "3:REFUSED ADMISSION", "4:NO AVAILABLE BEDS", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec("16", "WAS PATIENT NOTIFIED", "wasPatientNotified", "SET_OF_CODES", "0", "16", "", List.of("0:YES", "1:NO", "2:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("17", "ADMITTED", "admitted", "POINTER", "0", "17", "405", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_41_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_41_1_0(list);
    return new FileManDD.FileSchema("41.1", "SCHEDULED ADMISSION", "^DGS(41.1,", List.copyOf(list));
  }

  private static void addFields_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "INTERNAL ADMISSION #", "internalAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FACILITY", "facility", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FEE BASIS", "feeBasis", "SET_OF_CODES", "0", "4", "", List.of("1:FEE BASIS"), false));
    list.add(new FileManDD.FieldSpec("5", "SUFFIX", "suffix", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("0:Open", "1:Closed", "2:Released", "3:Transmitted"), false));
    list.add(new FileManDD.FieldSpec("7", "CLOSED OUT BY", "closedOutBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "CLOSE OUT FILE", "closeOutFile", "POINTER", "0", "9", "45.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CLOSE OUT DATE", "closeOutDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "RELEASE DATE", "releaseDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "TRANSMISSION DATE", "transmissionDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FIRST CLOSED OUT AT", "firstClosedOutAt", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DRG", "drg", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MEANS TEST INDICATOR", "meansTestIndicator", "SET_OF_CODES", "0", "10", "", List.of("AS:SERVICE CONNECTED", "AN:NSC MT COPAY EXEMPT", "B:CAT B", "C:MT COPAY REQUIRED", "N:NON VET", "X:NOT APPLICABLE", "U:NOT DONE/COMPLETED", "G:GMT COPAY REQUIRED"), true));
    list.add(new FileManDD.FieldSpec("11", "TYPE OF RECORD", "typeOfRecord", "SET_OF_CODES", "0", "11", "", List.of("1:PTF", "2:CENSUS"), true));
    list.add(new FileManDD.FieldSpec("12", "CORRESPONDING PTF RECORD", "correspondingPtfRecord", "POINTER", "0", "12", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CENSUS DATE", "censusDate", "POINTER", "0", "13", "45.86", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INITIAL DATE OF SERVICE", "initialDateOfService", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SOURCE OF ADMISSION", "sourceOfAdmission", "POINTER", "101", "1", "45.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "101", "8", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*TRANSFERING FACILITY", "transferingFacility", "POINTER", "101", "2", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "TRANSFERRING FACILITY", "transferringFacility", "NUMBER", "101", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.2", "TRANSFERRING SUFFIX", "transferringSuffix", "STRING", "101", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SOURCE OF PAYMENT", "sourceOfPayment", "SET_OF_CODES", "101", "3", "", List.of("1:CONTRACT-PUBLIC&PRIV", "2:SHARING", "3:CONTRACT-MILT&FED AGENCY", "4:PAID UNAUTH"), false));
    list.add(new FileManDD.FieldSpec("23", "CATEGORY OF BENEFICIARY", "categoryOfBeneficiary", "POINTER", "101", "4", "45.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CPT RECORD DATE/TIME", "cptRecordDateTime", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "401", "f40_401", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.01", "PROCEDURE 1", "procedure1", "POINTER", "401P", "1", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.02", "PROCEDURE 2", "procedure2", "POINTER", "401P", "2", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.03", "PROCEDURE 3", "procedure3", "POINTER", "401P", "3", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.04", "PROCEDURE 4", "procedure4", "POINTER", "401P", "4", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.05", "PROCEDURE 5", "procedure5", "POINTER", "401P", "5", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "501", "f50_501", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "601", "f60_601", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DISCHARGE SPECIALTY", "dischargeSpecialty", "POINTER", "70", "2", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "TYPE OF DISPOSITION", "typeOfDisposition", "SET_OF_CODES", "70", "3", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), false));
    list.add(new FileManDD.FieldSpec("72.1", "DISCHARGE STATUS", "dischargeStatus", "SET_OF_CODES", "70", "14", "", List.of("1:BED OCCUPANT", "2:ON PASS", "3:ON LEAVE", "4:ASIH"), false));
    list.add(new FileManDD.FieldSpec("73", "OUTPATIENT TREATMENT", "outpatientTreatment", "SET_OF_CODES", "70", "4", "", List.of("1:YES", "3:NO"), false));
    list.add(new FileManDD.FieldSpec("74", "VA AUSPICES", "vaAuspices", "SET_OF_CODES", "70", "5", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("75", "PLACE OF DISPOSITION", "placeOfDisposition", "POINTER", "70", "6", "45.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "*RECEIVING FACILITY", "receivingFacility", "POINTER", "70", "7", "45.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.1", "RECEIVING FACILITY", "receivingFacility2", "NUMBER", "70", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.2", "RECEIVING SUFFIX", "receivingSuffix", "STRING", "70", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ASIH DAYS", "asihDays", "NUMBER", "70", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "C&P STATUS", "cPStatus", "SET_OF_CODES", "70", "9", "", List.of("1:COMP/SC COND >10%", "2:NON-COMP/SC COND<10%", "3:COMP/SC (+10%) NO MED CARE", "4:NON-COMP(-10%) SC NO MED CARE-VA PENSION", "5:VA PENSION-NO SC COND", "6:NON-COMP(-10%) SC NO MED CARE NO PENSION", "7:NO PENSION-NO SC", "8:NON-VET"), false));
    list.add(new FileManDD.FieldSpec("79", "PRINCIPAL DIAGNOSIS", "principalDiagnosis", "POINTER", "70", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.1", "PROVIDER", "provider", "POINTER", "70", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.16", "SECONDARY DIAGNOSIS 1", "secondaryDiagnosis1", "POINTER", "70", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.17", "SECONDARY DIAGNOSIS 2", "secondaryDiagnosis2", "POINTER", "70", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.18", "SECONDARY DIAGNOSIS 3", "secondaryDiagnosis3", "POINTER", "70", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.19", "SECONDARY DIAGNOSIS 4", "secondaryDiagnosis4", "POINTER", "70", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2", "PROVIDER SSN", "providerSsn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.201", "SECONDARY DIAGNOSIS 5", "secondaryDiagnosis5", "POINTER", "70", "20", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.21", "SECONDARY DIAGNOSIS 6", "secondaryDiagnosis6", "POINTER", "70", "21", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.22", "SECONDARY DIAGNOSIS 7", "secondaryDiagnosis7", "POINTER", "70", "22", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.23", "SECONDARY DIAGNOSIS 8", "secondaryDiagnosis8", "POINTER", "70", "23", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24", "SECONDARY DIAGNOSIS 9", "secondaryDiagnosis9", "POINTER", "70", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.241", "SECONDARY DIAGNOSIS 10", "secondaryDiagnosis10", "POINTER", "71", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.242", "SECONDARY DIAGNOSIS 11", "secondaryDiagnosis11", "POINTER", "71", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.243", "SECONDARY DIAGNOSIS 12", "secondaryDiagnosis12", "POINTER", "71", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.244", "SECONDARY DIAGNOSIS 13", "secondaryDiagnosis13", "POINTER", "71", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.245", "SECONDARY DIAGNOSIS 14", "secondaryDiagnosis14", "POINTER", "71", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.246", "SECONDARY DIAGNOSIS 15", "secondaryDiagnosis15", "POINTER", "71", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.247", "SECONDARY DIAGNOSIS 16", "secondaryDiagnosis16", "POINTER", "71", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.248", "SECONDARY DIAGNOSIS 17", "secondaryDiagnosis17", "POINTER", "71", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.249", "SECONDARY DIAGNOSIS 18", "secondaryDiagnosis18", "POINTER", "71", "9", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.2491", "SECONDARY DIAGNOSIS 19", "secondaryDiagnosis19", "POINTER", "71", "10", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24911", "SECONDARY DIAGNOSIS 20", "secondaryDiagnosis20", "POINTER", "71", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24912", "SECONDARY DIAGNOSIS 21", "secondaryDiagnosis21", "POINTER", "71", "12", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24913", "SECONDARY DIAGNOSIS 22", "secondaryDiagnosis22", "POINTER", "71", "13", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24914", "SECONDARY DIAGNOSIS 23", "secondaryDiagnosis23", "POINTER", "71", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.24915", "SECONDARY DIAGNOSIS 24", "secondaryDiagnosis24", "POINTER", "71", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("79.25", "TREATED FOR SC CONDITION", "treatedForScCondition", "SET_OF_CODES", "70", "25", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("79.26", "TREATED FOR AO CONDITION", "treatedForAoCondition", "SET_OF_CODES", "70", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.27", "TREATED FOR IR CONDITION", "treatedForIrCondition", "SET_OF_CODES", "70", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.28", "EXPOSED TO SW ASIA CONDITIONS", "exposedToSwAsiaConditions", "SET_OF_CODES", "70", "28", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_45_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79.29", "TREATMENT FOR MST", "treatmentForMst", "SET_OF_CODES", "70", "29", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.3", "TREATMENT FOR HEAD/NECK CA", "treatmentForHeadNeckCa", "SET_OF_CODES", "70", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.31", "POTENTIALLY RELATED TO COMBAT", "potentiallyRelatedToCombat", "SET_OF_CODES", "70", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.32", "TREATMENT FOR SHAD", "treatmentForShad", "SET_OF_CODES", "70", "32", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79.33", "TRT FOR ACUTE SUICIDAL CRISIS", "trtForAcuteSuicidalCrisis", "SET_OF_CODES", "70", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "PRINCIPAL DIAGNOSIS pre 1986", "principalDiagnosisPre1986", "POINTER", "70", "11", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "LOS", "los", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82.01", "POA PRINCIPAL DIAGNOSIS", "poaPrincipalDiagnosis", "SET_OF_CODES", "82", "1", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.02", "POA SECONDARY DIAGNOSIS 1", "poaSecondaryDiagnosis1", "SET_OF_CODES", "82", "2", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.03", "POA SECONDARY DIAGNOSIS 2", "poaSecondaryDiagnosis2", "SET_OF_CODES", "82", "3", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.04", "POA SECONDARY DIAGNOSIS 3", "poaSecondaryDiagnosis3", "SET_OF_CODES", "82", "4", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.05", "POA SECONDARY DIAGNOSIS 4", "poaSecondaryDiagnosis4", "SET_OF_CODES", "82", "5", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.06", "POA SECONDARY DIAGNOSIS 5", "poaSecondaryDiagnosis5", "SET_OF_CODES", "82", "6", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.07", "POA SECONDARY DIAGNOSIS 6", "poaSecondaryDiagnosis6", "SET_OF_CODES", "82", "7", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.08", "POA SECONDARY DIAGNOSIS 7", "poaSecondaryDiagnosis7", "SET_OF_CODES", "82", "8", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.09", "POA SECONDARY DIAGNOSIS 8", "poaSecondaryDiagnosis8", "SET_OF_CODES", "82", "9", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.1", "POA SECONDARY DIAGNOSIS 9", "poaSecondaryDiagnosis9", "SET_OF_CODES", "82", "10", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.11", "POA SECONDARY DIAGNOSIS 10", "poaSecondaryDiagnosis10", "SET_OF_CODES", "82", "11", "", List.of("Y:Present on  Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.12", "POA SECONDARY DIAGNOSIS 11", "poaSecondaryDiagnosis11", "SET_OF_CODES", "82", "12", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.13", "POA SECONDARY DIAGNOSIS 12", "poaSecondaryDiagnosis12", "SET_OF_CODES", "82", "13", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.14", "POA SECONDARY DIAGNOSIS 13", "poaSecondaryDiagnosis13", "SET_OF_CODES", "82", "14", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.15", "POA SECONDARY DIAGNOSIS 14", "poaSecondaryDiagnosis14", "SET_OF_CODES", "82", "15", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.16", "POA SECONDARY DIAGNOSIS 15", "poaSecondaryDiagnosis15", "SET_OF_CODES", "82", "16", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.17", "POA SECONDARY DIAGNOSIS 16", "poaSecondaryDiagnosis16", "SET_OF_CODES", "82", "17", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.18", "POA SECONDARY DIAGNOSIS 17", "poaSecondaryDiagnosis17", "SET_OF_CODES", "82", "18", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.19", "POA SECONDARY DIAGNOSIS 18", "poaSecondaryDiagnosis18", "SET_OF_CODES", "82", "19", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.2", "POA SECONDARY DIAGNOSIS 19", "poaSecondaryDiagnosis19", "SET_OF_CODES", "82", "20", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.21", "POA SECONDARY DIAGNOSIS 20", "poaSecondaryDiagnosis20", "SET_OF_CODES", "82", "21", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.22", "POA SECONDARY DIAGNOSIS 21", "poaSecondaryDiagnosis21", "SET_OF_CODES", "82", "22", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.23", "POA SECONDARY DIAGNOSIS 22", "poaSecondaryDiagnosis22", "SET_OF_CODES", "82", "23", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.24", "POA SECONDARY DIAGNOSIS 23", "poaSecondaryDiagnosis23", "SET_OF_CODES", "82", "24", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("82.25", "POA SECONDARY DIAGNOSIS 24", "poaSecondaryDiagnosis24", "SET_OF_CODES", "82", "25", "", List.of("Y:Present on Admission", "N:Not Present on Admission", "U:Insufficient Docum to Present on Admission", "W:Can't Determine if Present on Admission", "1:Exempt"), false));
    list.add(new FileManDD.FieldSpec("99", "TERMINAL DIGIT", "terminalDigit", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CODING CLERK", "codingClerk", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.07", "INCOME", "income", "NUMBER", "101", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "CENSUS YEAR", "censusYear", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.01", "KIDNEY SOURCE", "kidneySource", "SET_OF_CODES", "300", "1", "", List.of("1:Live Donor", "2:Cadaver"), false));
    list.add(new FileManDD.FieldSpec("300.02", "SUICIDE/SELF INFLICT INDICATOR", "suicideSelfInflictIndicator", "SET_OF_CODES", "300", "2", "", List.of("1:Attempted Suicide", "2:Accomplished Suicide", "3:Self Inflicted Injury"), false));
    list.add(new FileManDD.FieldSpec("300.03", "LEGIONNAIRE'S DISEASE", "legionnaireSDisease", "SET_OF_CODES", "300", "3", "", List.of("1:Yes", "2:No"), false));
    list.add(new FileManDD.FieldSpec("300.04", "SUBSTANCE ABUSE", "substanceAbuse", "POINTER", "300", "4", "45.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.05", "PSYCHIATRY CLASS. SEVERITY", "psychiatryClassSeverity", "SET_OF_CODES", "300", "5", "", List.of("0:INADEQUATE INFORMATION OR NO CHANGE IN CONDITION", "1:NONE", "2:MILD", "3:MODERATE", "4:SEVERE", "5:EXTREME", "6:CATASTROPHIC"), false));
    list.add(new FileManDD.FieldSpec("300.06", "CURRENT FUNCTIONAL ASSESSMENT", "currentFunctionalAssessment", "NUMBER", "300", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300.07", "HIGH LEVEL PSYCH CLASS", "highLevelPsychClass", "NUMBER", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("535", "535", "f535_535", "MULTIPLE", "535", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460000", "CENSUS RECORD", "censusRecord", "SET_OF_CODES", "460", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("460001", "AUSTIN ACCEPTANCE", "austinAcceptance", "DATE_FM", "460", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460002", "AUSTIN EAL ERROR", "austinEalError", "DATE_FM", "460", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460003", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "460", "5", "6", List.of(), false));
    list.add(new FileManDD.FieldSpec("460004", "ATTENDING RESIDENT", "attendingResident", "POINTER", "460", "6", "6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(129);
    addFields_45_0(list);
    addFields_45_1(list);
    return new FileManDD.FileSchema("45", "PTF", "^DGPT(", List.copyOf(list));
  }

  private static void addFields_45_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPECIALTY", "specialty", "POINTER", "0", "2", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVICE", "service", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROVIDERS", "providers", "MULTIPLE", "PRO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_7_0(list);
    return new FileManDD.FileSchema("45.7", "FACILITY TREATING SPECIALTY", "^DIC(45.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(405) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String transaction,
      String patient,
      String typeOfMovement,
      String transferFacility,
      String wardLocation,
      String roomBed,
      String primaryPhysician,
      String facilityTreatingSpecialty,
      String diagnosisShort,
      String admittedForScCondition,
      String admittingRegulation,
      String absenceReturnDate,
      String admissionCheckInMovement,
      String asihAdmission,
      String ptfEntry,
      String dischargeCheckOutMovement,
      String masMovementType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "405",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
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
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (transaction != null && !transaction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, transaction);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patient);
      if (typeOfMovement != null && !typeOfMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, typeOfMovement);
      if (transferFacility != null && !transferFacility.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, transferFacility);
      if (wardLocation != null && !wardLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, wardLocation);
      if (roomBed != null && !roomBed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, roomBed);
      if (primaryPhysician != null && !primaryPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, primaryPhysician);
      if (facilityTreatingSpecialty != null && !facilityTreatingSpecialty.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, facilityTreatingSpecialty);
      if (diagnosisShort != null && !diagnosisShort.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, diagnosisShort);
      if (admittedForScCondition != null && !admittedForScCondition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, admittedForScCondition);
      if (admittingRegulation != null && !admittingRegulation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, admittingRegulation);
      if (absenceReturnDate != null && !absenceReturnDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, absenceReturnDate);
      if (admissionCheckInMovement != null && !admissionCheckInMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, admissionCheckInMovement);
      if (asihAdmission != null && !asihAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, asihAdmission);
      if (ptfEntry != null && !ptfEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, ptfEntry);
      if (dischargeCheckOutMovement != null && !dischargeCheckOutMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, dischargeCheckOutMovement);
      if (masMovementType != null && !masMovementType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, masMovementType);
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
      return new State(id, "DGYQ", 409, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyq-409-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyq-409-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyq-409-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYQ409Entity(EventSourcedEntityContext context) {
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

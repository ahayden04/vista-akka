package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: PS | Name: PHARMACY | ^DIC(9.4) IEN: 18 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 69 (69 with live ^DD schemas, 1866 total ^DD fields)
 */
public final class PS18Schema {
  private PS18Schema() {}

  public static final String PRIMARY_FILE_NUM = "56";
  public static final int DD_FILES_TYPED = 69;
  public static final int DD_FIELDS_TYPED = 1866;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2", buildSchema_2());
    map.put("50", buildSchema_50());
    map.put("50.5", buildSchema_50_5());
    map.put("50.60699", buildSchema_50_60699());
    map.put("50.621", buildSchema_50_621());
    map.put("50.622", buildSchema_50_622());
    map.put("50.623", buildSchema_50_623());
    map.put("50.624", buildSchema_50_624());
    map.put("50.625", buildSchema_50_625());
    map.put("50.626", buildSchema_50_626());
    map.put("50.627", buildSchema_50_627());
    map.put("50.7", buildSchema_50_7());
    map.put("50.9", buildSchema_50_9());
    map.put("51", buildSchema_51());
    map.put("51.23", buildSchema_51_23());
    map.put("51.24", buildSchema_51_24());
    map.put("51.25", buildSchema_51_25());
    map.put("51.26", buildSchema_51_26());
    map.put("51.28", buildSchema_51_28());
    map.put("51.29", buildSchema_51_29());
    map.put("51.5", buildSchema_51_5());
    map.put("51.7", buildSchema_51_7());
    map.put("52", buildSchema_52());
    map.put("52.09", buildSchema_52_09());
    map.put("52.35", buildSchema_52_35());
    map.put("52.43", buildSchema_52_43());
    map.put("52.444", buildSchema_52_444());
    map.put("52.45", buildSchema_52_45());
    map.put("52.46", buildSchema_52_46());
    map.put("52.47", buildSchema_52_47());
    map.put("52.48", buildSchema_52_48());
    map.put("52.49", buildSchema_52_49());
    map.put("52.5", buildSchema_52_5());
    map.put("52.51", buildSchema_52_51());
    map.put("52.53", buildSchema_52_53());
    map.put("52.54", buildSchema_52_54());
    map.put("52.75", buildSchema_52_75());
    map.put("52.85", buildSchema_52_85());
    map.put("52.86", buildSchema_52_86());
    map.put("52.87", buildSchema_52_87());
    map.put("52.9", buildSchema_52_9());
    map.put("52.91", buildSchema_52_91());
    map.put("52.92", buildSchema_52_92());
    map.put("53", buildSchema_53());
    map.put("53.46", buildSchema_53_46());
    map.put("53.47", buildSchema_53_47());
    map.put("53.8", buildSchema_53_8());
    map.put("54", buildSchema_54());
    map.put("55", buildSchema_55());
    map.put("56", buildSchema_56());
    map.put("57", buildSchema_57());
    map.put("57.23", buildSchema_57_23());
    map.put("57.8", buildSchema_57_8());
    map.put("58", buildSchema_58());
    map.put("58.4", buildSchema_58_4());
    map.put("58.41", buildSchema_58_41());
    map.put("58.42", buildSchema_58_42());
    map.put("58.6", buildSchema_58_6());
    map.put("58.601", buildSchema_58_601());
    map.put("58.63", buildSchema_58_63());
    map.put("58.64", buildSchema_58_64());
    map.put("58.7", buildSchema_58_7());
    map.put("58.71", buildSchema_58_71());
    map.put("58.72", buildSchema_58_72());
    map.put("59", buildSchema_59());
    map.put("59.73", buildSchema_59_73());
    map.put("59.74", buildSchema_59_74());
    map.put("59.8", buildSchema_59_8());
    map.put("59.9", buildSchema_59_9());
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

  private static void addFields_50_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_50_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_5_0(list);
    return new FileManDD.FileSchema("50.5", "DRUG CLASSIFICATION", "^PS(50.5,", List.copyOf(list));
  }

  private static void addFields_50_60699_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RXNORM NAME", "rxnormName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RXCUI CODE", "rxcuiCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TERM TYPE", "termType", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "ASSOCIATED VA DOSAGE FORMS", "associatedVaDosageForms", "MULTIPLE", "ASSOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "50.60699", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_60699() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_50_60699_0(list);
    return new FileManDD.FileSchema("50.60699", "MASTER DOSAGE FORM", "^PSMDF(50.60699,", List.copyOf(list));
  }

  private static void addFields_50_621_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TITLE", "title", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMMON BRAND NAMES", "commonBrandNames", "WORD_PROCESSING", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BLANK LINE", "blankLine", "WORD_PROCESSING", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PHONETICS", "phonetics", "WORD_PROCESSING", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HOW TO TAKE", "howToTake", "WORD_PROCESSING", "H", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USES", "uses", "WORD_PROCESSING", "U", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SIDE EFFECTS", "sideEffects", "WORD_PROCESSING", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WARNINGS", "warnings", "WORD_PROCESSING", "W", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OVERDOSE", "overdose", "WORD_PROCESSING", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MISSED DOSE", "missedDose", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG INTERACTIONS", "drugInteractions", "WORD_PROCESSING", "I", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRECAUTIONS", "precautions", "WORD_PROCESSING", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STORAGE", "storage", "WORD_PROCESSING", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MEDIC ALERT", "medicAlert", "WORD_PROCESSING", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NOTES", "notes", "WORD_PROCESSING", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DISCLAIMER", "disclaimer", "WORD_PROCESSING", "Z", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_621() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_50_621_0(list);
    return new FileManDD.FileSchema("50.621", "PMI-ENGLISH", "^PS(50.621,", List.copyOf(list));
  }

  private static void addFields_50_622_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TITLE", "title", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMMON BRAND NAMES", "commonBrandNames", "WORD_PROCESSING", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BLANK LINE", "blankLine", "WORD_PROCESSING", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PHONETICS", "phonetics", "WORD_PROCESSING", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HOW TO TAKE", "howToTake", "WORD_PROCESSING", "H", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USES", "uses", "WORD_PROCESSING", "U", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SIDE EFFECTS", "sideEffects", "WORD_PROCESSING", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WARNINGS", "warnings", "WORD_PROCESSING", "W", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OVERDOSE", "overdose", "WORD_PROCESSING", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MISSED DOSE", "missedDose", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DRUG INTERACTIONS", "drugInteractions", "WORD_PROCESSING", "I", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRECAUTIONS", "precautions", "WORD_PROCESSING", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STORAGE", "storage", "WORD_PROCESSING", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MEDIC ALERT", "medicAlert", "WORD_PROCESSING", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NOTES", "notes", "WORD_PROCESSING", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DISCLAIMER", "disclaimer", "WORD_PROCESSING", "Z", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50_622() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_50_622_0(list);
    return new FileManDD.FileSchema("50.622", "PMI-SPANISH", "^PS(50.622,", List.copyOf(list));
  }

  private static void addFields_50_623_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GCNSEQNO", "gcnseqno", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ENGLISH PMI ENTRY", "englishPmiEntry", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_50_623() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_623_0(list);
    return new FileManDD.FileSchema("50.623", "PMI MAP-ENGLISH", "^PS(50.623,", List.copyOf(list));
  }

  private static void addFields_50_624_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GCNSEQNO", "gcnseqno", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPANISH PMI ENTRY", "spanishPmiEntry", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_50_624() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_50_624_0(list);
    return new FileManDD.FileSchema("50.624", "PMI MAP-SPANISH", "^PS(50.624,", List.copyOf(list));
  }

  private static void addFields_50_625_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WARNING LABEL TEXT", "warningLabelText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIFIC TO GENDER", "specificToGender", "SET_OF_CODES", "2", "1", "", List.of("F:FEMALE", "M:MALE"), false));
  }

  private static FileManDD.FileSchema buildSchema_50_625() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_50_625_0(list);
    return new FileManDD.FileSchema("50.625", "WARNING LABEL-ENGLISH", "^PS(50.625,", List.copyOf(list));
  }

  private static void addFields_50_626_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPANISH WARNING LABEL TEXT", "spanishWarningLabelText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIFIC TO GENDER", "specificToGender", "SET_OF_CODES", "2", "1", "", List.of("F:FEMALE", "M:MALE"), false));
  }

  private static FileManDD.FileSchema buildSchema_50_626() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_50_626_0(list);
    return new FileManDD.FileSchema("50.626", "WARNING LABEL-SPANISH", "^PS(50.626,", List.copyOf(list));
  }

  private static void addFields_50_627_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GCNSEQNO", "gcnseqno", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NUMBER", "number", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY", "priority", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_50_627() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_50_627_0(list);
    return new FileManDD.FileSchema("50.627", "WARNING LABEL MAP", "^PS(50.627,", List.copyOf(list));
  }

  private static void addFields_50_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOSAGE FORM", "dosageForm", "POINTER", "0", "2", "50.606", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IV FLAG", "ivFlag", "SET_OF_CODES", "0", "3", "", List.of("1:IV"), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DAY (nD) or DOSE (nL) LIMIT", "dayNdOrDoseNlLimit", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT MED ROUTE", "defaultMedRoute", "POINTER", "0", "6", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SCHEDULE TYPE", "scheduleType", "SET_OF_CODES", "0", "7", "", List.of("OC:ON CALL", "O:ONE TIME", "P:PRN", "R:FILL ON REQUEST"), false));
    list.add(new FileManDD.FieldSpec(".08", "SCHEDULE", "schedule", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUPPLY", "supply", "SET_OF_CODES", "0", "9", "", List.of("1:SUPPLY"), false));
    list.add(new FileManDD.FieldSpec("1", "HIGH RISK/HIGH ALERT", "highRiskHighAlert", "SET_OF_CODES", "0", "14", "", List.of("0:NOT HIGH RISK/ALERT", "1:HIGH RISK/ALERT-NO WITNESS REQUIRED IN BCMA", "2:RECOMMEND WITNESS IN BCMA-HIGH RISK/ALERT", "3:WITNESS REQUIRED IN BCMA-HIGH RISK/ALERT"), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FORMULARY STATUS", "formularyStatus", "SET_OF_CODES", "0", "12", "", List.of("1:N/F"), false));
    list.add(new FileManDD.FieldSpec("6", "OI-DRUG TEXT ENTRY", "oiDrugTextEntry", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PATIENT INSTRUCTIONS", "patientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "OTHER LANGUAGE INSTRUCTIONS", "otherLanguageInstructions", "STRING", "INS1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NON-VA MED", "nonVaMed", "SET_OF_CODES", "0", "10", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "ASSOCIATED IMMUNIZATION", "associatedImmunization", "POINTER", "IMM", "1", "9999999.14", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "USE DOSAGE FORM MED ROUTE LIST", "useDosageFormMedRouteList", "SET_OF_CODES", "0", "13", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("11", "POSSIBLE MED ROUTES", "possibleMedRoutes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PROMPT FOR REMOVAL IN BCMA", "promptForRemovalInBcma", "SET_OF_CODES", "4", "1", "", List.of("0:No Removal Required", "1:Removal at Next Administration", "2:Removal Period Optional Prior to Next Administration", "3:Removal Period Required Prior to Next Administration"), false));
    list.add(new FileManDD.FieldSpec("13", "INDICATIONS FOR USE", "indicationsForUse", "MULTIPLE", "IND", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MOST COMMON INDICATION FOR USE", "mostCommonIndicationForUse", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "OTHER MOST COMMON INDICATION", "otherMostCommonIndication", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "OTHER LANGUAGE INDICATIONS", "otherLanguageIndications", "MULTIPLE", "INDO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "RESPIRATORY THERAPY DRUG?", "respiratoryTherapyDrug", "SET_OF_CODES", "4", "3", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_50_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_50_7_0(list);
    return new FileManDD.FileSchema("50.7", "PHARMACY ORDERABLE ITEM", "^PS(50.7,", List.copyOf(list));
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

  private static void addFields_51_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST DATABANK MED ROUTE", "firstDatabankMedRoute", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "51.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_51_23_0(list);
    return new FileManDD.FileSchema("51.23", "STANDARD MEDICATION ROUTES", "^PS(51.23,", List.copyOf(list));
  }

  private static void addFields_51_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST DATABANK DOSE UNIT", "firstDatabankDoseUnit", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DOSE FORM INDICATOR", "doseFormIndicator", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "51.24", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_51_24_0(list);
    return new FileManDD.FileSchema("51.24", "DOSE UNITS", "^PS(51.24,", List.copyOf(list));
  }

  private static void addFields_51_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOSE UNIT 1", "doseUnit1", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOSE UNIT 2", "doseUnit2", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_51_25_0(list);
    return new FileManDD.FileSchema("51.25", "DOSE UNIT CONVERSION", "^PS(51.25,", List.copyOf(list));
  }

  private static void addFields_51_26_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST DATABANK GENE", "firstDatabankGene", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STANDARD PHENOTYPE", "standardPhenotype", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "51.26", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_26() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_51_26_0(list);
    return new FileManDD.FileSchema("51.26", "PHARMACOGENOMIC GENES", "^PS(51.26,", List.copyOf(list));
  }

  private static void addFields_51_28_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIRST DATABANK PHENOTYPE", "firstDatabankPhenotype", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "51.28", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_28() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_51_28_0(list);
    return new FileManDD.FileSchema("51.28", "PHARMACOGENOMIC PHENOTYPES", "^PS(51.28,", List.copyOf(list));
  }

  private static void addFields_51_29_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT ICN", "patientIcn", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GENE", "gene", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_29() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_51_29_0(list);
    return new FileManDD.FileSchema("51.29", "PHARMACOGENOMIC EMAIL LOG", "^PS(51.29,", List.copyOf(list));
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

  private static void addFields_51_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEXT", "text", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_51_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_51_7_0(list);
    return new FileManDD.FileSchema("51.7", "DRUG TEXT", "^PS(51.7,", List.copyOf(list));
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

  private static void addFields_52_09_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOG DATE/TIME", "logDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RX NUMBER", "rxNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SITE NUMBER", "siteNumber", "POINTER", "0", "4", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "5", "", List.of("RF:REFILL", "PR:PARTIAL FILL", "OR:OUTSIDE REFILL", "OP:OUTSIDE PARTIAL FILL"), false));
    list.add(new FileManDD.FieldSpec(".06", "OUTGOING REQUEST PHARMACIST", "outgoingRequestPharmacist", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".061", "REMOTE FILLING PERSON", "remoteFillingPerson", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".062", "REMOTE CHECKING PHARMACIST", "remoteCheckingPharmacist", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".063", "HOST REFILL IEN", "hostRefillIen", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".064", "HOST PARTIAL IEN", "hostPartialIen", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".065", "HOST RX LOG IEN", "hostRxLogIen", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "QUANTITY", "quantity", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REFILL/PARTIAL DATE", "refillPartialDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DISPENSED DATE", "dispensedDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "RELEASED DATE/TIME", "releasedDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REMOTE DRUG NAME", "remoteDrugName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "LOCAL (MATCHED) DRUG", "localMatchedDrug", "POINTER", "1", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "TOTAL REFILL/PARTIAL FILL COST", "totalRefillPartialFillCost", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "VA PRODUCT ID", "vaProductId", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE DETAILS", "messageDetails", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LABEL DATA", "labelData", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPAI MESSAGE ID", "opaiMessageId", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "HOST SITE ID", "hostSiteId", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "DISP ADD NAME", "dispAddName", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.3", "DISP ADD DNS", "dispAddDns", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "DISP MULTI ADDS", "dispMultiAdds", "SET_OF_CODES", "4", "5", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_09() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_52_09_0(list);
    return new FileManDD.FileSchema("52.09", "REMOTE PRESCRIPTION LOG", "^PSRXR(52.09,", List.copyOf(list));
  }

  private static void addFields_52_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PATIENT CENTRIC VIEW", "patientCentricView", "MULTIPLE", "PCV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SINGLE PATIENT VIEW", "singlePatientView", "MULTIPLE", "SPV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PRESCRIPTION VIEW", "prescriptionView", "MULTIPLE", "RXV", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_52_35_0(list);
    return new FileManDD.FileSchema("52.35", "ERX HOLDING QUEUE PREFERENCES", "^PS(52.35,", List.copyOf(list));
  }

  private static void addFields_52_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT ICN", "patientIcn", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT SSN", "patientSsn", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RX #", "rx", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTITUTION", "institution", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RESULT", "result", "SET_OF_CODES", "0", "6", "", List.of("0:NOT PROCESSED", "1:FILLED", "2:NOT FILLED"), false));
    list.add(new FileManDD.FieldSpec("7", "MHEV UPDATE", "mhevUpdate", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "PRESCRIPTION IEN", "prescriptionIen", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PATIENT", "patient", "POINTER", "0", "9", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "REMARKS", "remarks", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LOGIN DATE", "loginDate", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_52_43_0(list);
    return new FileManDD.FileSchema("52.43", "PRESCRIPTION REFILL REQUEST", "^PS(52.43,", List.copyOf(list));
  }

  private static void addFields_52_444_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRESCRIPTION NUMBER", "prescriptionNumber", "POINTER", "0", "1", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "POINTER", "0", "2", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCESSED DATE", "processedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("NOT FILLED:NOT FILLED"), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER RENEW FLAG", "orderRenewFlag", "SET_OF_CODES", "0", "6", "", List.of("N:NON-RENEWABLE ORDER", "U:UNSIGNED ORDERS ARE ALLOWED", "I:UNSIGNED ORDERS ARE NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("6", "RENEW PROCESSING RESULT", "renewProcessingResult", "SET_OF_CODES", "0", "7", "", List.of("0:PROCESSING PROBLEM", "1:PROCESSING OK", "2:USER STOPPED", "3:NOT PRIMARY CARE PROVIDER", "5:PROVIDER TERMINATED"), false));
    list.add(new FileManDD.FieldSpec("7", "HOST USER ID#", "hostUserId", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROVIDER RENEW FLAG", "providerRenewFlag", "SET_OF_CODES", "0", "9", "", List.of("A:ANY PROVIDER CAN RENEW", "P:ONLY THE PRIMARY CARE CAN RENEW"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_444() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_52_444_0(list);
    return new FileManDD.FileSchema("52.444", "PHARMACY TELEPHONE REFILLS", "^PS(52.444,", List.copyOf(list));
  }

  private static void addFields_52_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "SERVICE REASON CODE", "serviceReasonCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE TYPE ABBREVIATION", "codeTypeAbbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE DESCRIPTION", "codeDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FULL DESCRIPTION", "fullDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "NCIT SUBTYPE", "ncitSubtype", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CHANGE REQUEST REASON TEXT", "changeRequestReasonText", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CH REQ REASON TEXT BY DIVISION", "chReqReasonTextByDivision", "MULTIPLE", "21", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_52_45_0(list);
    return new FileManDD.FileSchema("52.45", "ERX SERVICE REASON CODES", "^PS(52.45,", List.copyOf(list));
  }

  private static void addFields_52_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST NAME", "lastName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FIRST NAME", "firstName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "MIDDLE NAME", "middleName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SUFFIX", "suffix", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PREFIX", "prefix", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "GENDER", "gender", "SET_OF_CODES", "1", "3", "", List.of("M:MALE", "F:FEMALE", "O:OTHER", "N:NOT IDENTIFIED", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ERX EXTERNAL PHARMACY", "erxExternalPharmacy", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "FILE ID", "fileId", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "MEDICAL RECORD ID #", "medicalRecordId", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "ACCOUNT NUMBER", "accountNumber", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SSN", "ssn", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "LINKED VISTA PATIENT", "linkedVistaPatient", "POINTER", "2", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "COUNTRY CODE", "countryCode", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "PATIENT RELATIONSHIP", "patientRelationship", "SET_OF_CODES", "1", "7", "", List.of("1:MEMBER", "2:SPOUSE", "3:CHILD/DEPENDENT", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec("2", "COMMUNICATION", "communication", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "ADDRESS LINE 1", "addressLine1", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "ADDRESS LINE 2", "addressLine2", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "CITY", "city", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "STATE/PROVINCE", "stateProvince", "POINTER", "4", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "POSTAL CODE", "postalCode", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "IDENTIFICATION", "identification", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST LOCKED BY", "lastLockedBy", "POINTER", "6", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "FORMER LAST NAME", "formerLastName", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "FORMER FIRST NAME", "formerFirstName", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "FORMER MIDDLE NAME", "formerMiddleName", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "FORMER SUFFIX", "formerSuffix", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "FORMER PREFIX", "formerPrefix", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "PATIENT LOCATION FACILITY/UNIT", "patientLocationFacilityUnit", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "PATIENT LOCATION/ROOM", "patientLocationRoom", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "PATIENT LOCATION/BED", "patientLocationBed", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.4", "LANGUAGE NAME CODE", "languageNameCode", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "GESTATIONAL AGE", "gestationalAge", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "HOSPICE INDICATOR", "hospiceIndicator", "SET_OF_CODES", "8", "6", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("9.1", "ALTERNATE CONTACT LAST NAME", "alternateContactLastName", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "ALTERNATE CONTACT FIRST NAME", "alternateContactFirstName", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "ALTERNATE CONTACT MIDDLE NAME", "alternateContactMiddleName", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "ALTERNATE CONTACT SUFFIX", "alternateContactSuffix", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "ALTERNATE CONTACT PREFIX", "alternateContactPrefix", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.6", "ALT CONTACT RELATIONSHIP", "altContactRelationship", "POINTER", "9", "6", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "ALT CONTACT FORMER LAST NAME", "altContactFormerLastName", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "ALT CONTACT FORMER FIRST NAME", "altContactFormerFirstName", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "ALT CONTACT FORMER MIDDLE NAME", "altContactFormerMiddleName", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "ALT CONTACT FORMER SUFFIX", "altContactFormerSuffix", "STRING", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "ALT CONTACT FORMER PREFIX", "altContactFormerPrefix", "STRING", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.1", "ALT CONTACT ADDRESS LINE 1", "altContactAddressLine1", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.2", "ALT CONTACT ADDRESS LINE 2", "altContactAddressLine2", "STRING", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.3", "ALT CONTACT CITY", "altContactCity", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.4", "ALT CONTACT STATE", "altContactState", "POINTER", "11", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "ALT CONTACT POSTAL CODE", "altContactPostalCode", "STRING", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "ALT CONTACT COUNTRY CODE", "altContactCountryCode", "STRING", "11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "2017 COMMUNICATION", "f13_2017Communication", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "2017 DIRECT ADDRESS", "f14_2017DirectAddress", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "2017 ALT COMMUNICATION", "f15_2017AltCommunication", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "2017 ALT DIRECT ADDRESS", "f16_2017AltDirectAddress", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "2017 MEDICARE NUMBER", "f17_1_2017MedicareNumber", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "2017 MEDICAID NUMBER", "f17_2_2017MedicaidNumber", "STRING", "17", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "2017 MEDICAL RECORD ID #", "f17_3_2017MedicalRecordId", "STRING", "17", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.1", "2017 ACCOUNT NUMBER", "f18_1_2017AccountNumber", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.2", "2017 SSN", "f18_2_2017Ssn", "STRING", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "2017 MUTUALLY DEFINED", "f18_3_2017MutuallyDefined", "STRING", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.4", "2017 REMS PATIENT ID", "f18_4_2017RemsPatientId", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "2017 SUBSTANCES", "f19_2017Substances", "MULTIPLE", "19", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(64);
    addFields_52_46_0(list);
    return new FileManDD.FileSchema("52.46", "ERX EXTERNAL PATIENT", "^PS(52.46,", List.copyOf(list));
  }

  private static void addFields_52_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NCPDP ID", "ncpdpId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "NPI", "npi", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DEA NUMBER", "deaNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STORE NAME", "storeName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "ADDRESS LINE 1", "addressLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "ADDRESS LINE 2", "addressLine2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "CITY", "city", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "STATE/PROVINCE", "stateProvince", "POINTER", "1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "POSTAL CODE", "postalCode", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "TYPE", "type", "SET_OF_CODES", "1", "6", "", List.of("VA:VA FACILITY", "EF:EXTERNAL FACILITY", "EP:EXTERNAL PHARMACY", "OP:OTHER FACILITY"), false));
    list.add(new FileManDD.FieldSpec("1.7", "COUNTRY CODE", "countryCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "SPECIALTY", "specialty", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "IDENTIFICATION", "identification", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMUNICATION", "communication", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ASSOCIATED ERX PERSON", "associatedErxPerson", "POINTER", "4", "1", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "FORMER LAST NAME", "formerLastName", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "FORMER FIRST NAME", "formerFirstName", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "FORMER MIDDLE NAME", "formerMiddleName", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "FORMER SUFFIX", "formerSuffix", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "FORMER PREFIX", "formerPrefix", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "2017 COMMUNICATION", "f7_2017Communication", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "2017 DIRECT ADDRESS", "f8_2017DirectAddress", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "2017 STATE LICENSE NUMBER", "f9_1_2017StateLicenseNumber", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "2017 MEDICARE NUMBER", "f9_2_2017MedicareNumber", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "2017 MEDICAID NUMBER", "f9_3_2017MedicaidNumber", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "2017 UPIN", "f9_4_2017Upin", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "2017 HIN", "f9_5_2017Hin", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.6", "2017 MUTUALLY DEFINED", "f9_6_2017MutuallyDefined", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "2017 NCPDP ID", "f10_1_2017NcpdpId", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "2017 NPI", "f10_2_2017Npi", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "2017 DEA NUMBER", "f10_3_2017DeaNumber", "STRING", "10", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_52_47_0(list);
    return new FileManDD.FileSchema("52.47", "ERX EXTERNAL PHARMACY", "^PS(52.47,", List.copyOf(list));
  }

  private static void addFields_52_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST NAME", "lastName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FIRST NAME", "firstName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MIDDLE NAME", "middleName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SUFFIX", "suffix", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PREFIX", "prefix", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PERSON TYPE", "personType", "SET_OF_CODES", "1", "1", "", List.of("P:PHARMACIST", "PR:PRESCRIBER", "S:SUPERVISOR", "O:OTHER", "FP:FOLLOWUP PRESCRIBER"), false));
    list.add(new FileManDD.FieldSpec("1.2", "SPECIALTY", "specialty", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "ASSOCIATED ERX PHARMACY", "associatedErxPharmacy", "POINTER", "1", "3", "52.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "NCPDP ID", "ncpdpId", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "NPI", "npi", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "DEA #", "dea", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "HIN", "hin", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "STATE LICENSE NUMBER", "stateLicenseNumber", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "BUSINESS NAME", "businessName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "COUNTRY CODE", "countryCode", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "PRESCRIBER PLACE OF SERVICE", "prescriberPlaceOfService", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "FORMER LAST NAME", "formerLastName", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "FORMER FIRST NAME", "formerFirstName", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "FORMER MIDDLE NAME", "formerMiddleName", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "FORMER SUFFIX", "formerSuffix", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.8", "FORMER PREFIX", "formerPrefix", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMUNICATION", "communication", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "STREET ADDRESS LINE 1", "streetAddressLine1", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "ADDRESS LINE 2", "addressLine2", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.3", "CITY", "city", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "STATE/PROVINCE", "stateProvince", "POINTER", "4", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "POSTAL CODE", "postalCode", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "AGENT LAST NAME", "agentLastName", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "AGENT FIRST NAME", "agentFirstName", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "AGENT MIDDLE NAME", "agentMiddleName", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "AGENT SUFFIX", "agentSuffix", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "AGENT PREFIX", "agentPrefix", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IDENTIFICATION", "identification", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "AGENT FORMER LAST NAME", "agentFormerLastName", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "AGENT FORMER FIRST NAME", "agentFormerFirstName", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "AGENT FORMER MIDDLE NAME", "agentFormerMiddleName", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.4", "AGENT FORMER SUFFIX", "agentFormerSuffix", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "AGENT FORMER PREFIX", "agentFormerPrefix", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "2017 COMMUNICATION", "f11_2017Communication", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "2017 DIRECT ADDRESS", "f12_2017DirectAddress", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "2017 STATE LICENCE #", "f14_1_2017StateLicence", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "2017 MEDICARE NUMBER", "f14_2_2017MedicareNumber", "STRING", "14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.3", "2017 MEDICAID NUMBER", "f14_3_2017MedicaidNumber", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.4", "2017 UPIN", "f14_4_2017Upin", "STRING", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "2017 DEA NUMBER", "f14_5_2017DeaNumber", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.6", "2017 HIN", "f14_6_2017Hin", "STRING", "14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.7", "2017 SOCIAL SECURITY", "f14_7_2017SocialSecurity", "STRING", "14", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.1", "2017 NPI", "f15_1_2017Npi", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.2", "2017 CERTIFICATE TO PRESCRIBE", "f15_2_2017CertificateToPrescribe", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.3", "2017 DATA 2000 WAIVER ID", "f15_3_2017Data2000WaiverId", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.4", "2017 MUTUALLY DEFINED", "f15_4_2017MutuallyDefined", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "2017 REMS ID", "f15_5_2017RemsId", "STRING", "15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.6", "2017 STATE CS NUMBER", "f15_6_2017StateCsNumber", "STRING", "15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "2017 PL NCPDP ID", "f17_1_2017PlNcpdpId", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "2017 PL STATE LICENSE NUMBER", "f17_2_2017PlStateLicenseNumber", "STRING", "17", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "2017 PL MEDICARE NUMBER", "f17_3_2017PlMedicareNumber", "STRING", "17", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "2017 PL MEDICAID NUMBER", "f17_4_2017PlMedicaidNumber", "STRING", "17", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "2017 PL UPIN", "f17_5_2017PlUpin", "STRING", "17", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "2017 PL FACILITY ID", "f17_6_2017PlFacilityId", "STRING", "17", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.1", "2017 PL DEA NUMBER", "f18_1_2017PlDeaNumber", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.2", "2017 PL HIN", "f18_2_2017PlHin", "STRING", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "2017 PL NPI", "f18_3_2017PlNpi", "STRING", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.4", "2017 PL MUTUALLY DEFINED ID", "f18_4_2017PlMutuallyDefinedId", "STRING", "18", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "2017 PL REMS HEALTHCARE ID", "f18_5_2017PlRemsHealthcareId", "STRING", "18", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.6", "2017 PL BUSINESS NAME", "f18_6_2017PlBusinessName", "STRING", "18", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "VETERINARIAN?", "veterinarian", "SET_OF_CODES", "19", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_52_48_0(list);
    return new FileManDD.FileSchema("52.48", "ERX EXTERNAL PERSON", "^PS(52.48,", List.copyOf(list));
  }

  private static void addFields_52_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ERX HUB ID", "erxHubId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATED OR PARENT MESSAGE ID", "relatedOrParentMessageId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MESSAGE DATE/TIME", "messageDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "EXTERNAL PATIENT IDENTIFIER", "externalPatientIdentifier", "POINTER", "0", "4", "52.46", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VISTA PATIENT", "vistaPatient", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INSTITUTION", "institution", "POINTER", "0", "6", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "PHARMACY SYSTEM", "pharmacySystem", "POINTER", "0", "7", "59.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MESSAGE TYPE", "messageType", "SET_OF_CODES", "0", "8", "", List.of("RR:RXRENEWALREQUEST", "RE:RXRENEWALRESPONSE", "N:NEWRX", "CR:RXCHANGEREQUEST", "RXF:RXFILL", "IE:INBOUND ERROR", "OE:OUTBOUND ERROR", "CA:CANCELRX", "CN:CANCELRXRESPONSE", "CX:RXCHANGERESPONSE"), false));
    list.add(new FileManDD.FieldSpec(".09", "EXTERNAL/PROVIDER ORDER NUMBER", "externalProviderOrderNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "VISTA PENDING OUTPATIENT ORDER", "vistaPendingOutpatientOrder", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "OE/RR ORDER NUMBER", "oeRrOrderNumber", "POINTER", "0", "11", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "PHARMACY PRESCRIPTION NUMBER", "pharmacyPrescriptionNumber", "POINTER", "0", "12", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "RELATES TO HUB ID", "relatesToHubId", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "SUGGESTED VISTA RX", "suggestedVistaRx", "POINTER", "0", "15", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ERX ORDER STATUS", "erxOrderStatus", "POINTER", "1", "1", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "DRUG VALIDATED BY", "drugValidatedBy", "POINTER", "1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "DRUG VALIDATED DATE/TIME", "drugValidatedDateTime", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "PATIENT VALIDATED BY", "patientValidatedBy", "POINTER", "1", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "PATIENT VALIDATED DATE/TIME", "patientValidatedDateTime", "DATE_FM", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "PROV STAT (AUTO MATCHING)", "provStatAutoMatching", "SET_OF_CODES", "1", "2", "", List.of("1:MATCHED", "0:NOT MATCHED", "2:MATCHED/EDITED"), false));
    list.add(new FileManDD.FieldSpec("1.3", "PROV STAT (MANUAL VALIDATION)", "provStatManualValidation", "SET_OF_CODES", "1", "3", "", List.of("1:VALIDATED", "0:NOT VALIDATED"), false));
    list.add(new FileManDD.FieldSpec("1.4", "DRUG STAT (AUTO MATCHING)", "drugStatAutoMatching", "SET_OF_CODES", "1", "4", "", List.of("1:MATCHED", "0:NOT MATCHED", "2:MATCHED/EDITED"), false));
    list.add(new FileManDD.FieldSpec("1.5", "DRUG STAT (MANUAL VALIDATION)", "drugStatManualValidation", "SET_OF_CODES", "1", "5", "", List.of("1:VALIDATED", "0:NOT VALIDATED"), false));
    list.add(new FileManDD.FieldSpec("1.6", "PATIENT STATUS (AUTO MATCHING)", "patientStatusAutoMatching", "SET_OF_CODES", "1", "6", "", List.of("1:MATCHED", "0:NOT MATCHED", "2:MATCHED/EDITED"), false));
    list.add(new FileManDD.FieldSpec("1.7", "PATIENT STATUS (MANUAL VAL)", "patientStatusManualVal", "SET_OF_CODES", "1", "7", "", List.of("1:VALIDATED", "0:NOT VALIDATED"), false));
    list.add(new FileManDD.FieldSpec("1.8", "PROVIDER VALIDATED BY", "providerValidatedBy", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "PROVIDER VALIDATED DATE/TIME", "providerValidatedDateTime", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "EXTERNAL PROVIDER", "externalProvider", "POINTER", "2", "1", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "EXTERNAL PHARMACIST", "externalPharmacist", "POINTER", "2", "2", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "VA MATCHED PROVIDER", "vaMatchedProvider", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "TO/FROM QUALIFIER", "toFromQualifier", "SET_OF_CODES", "2", "4", "", List.of("P:PHARMACY", "C:CLINIC", "M:MAILBOX", "D:PRESCRIBER", "ZZZ:MUTUALLY DEFINED"), false));
    list.add(new FileManDD.FieldSpec("2.5", "ERX EXTERNAL PHARMACY", "erxExternalPharmacy", "POINTER", "2", "5", "52.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "ERX EXTERNAL SUPERVISOR", "erxExternalSupervisor", "POINTER", "2", "6", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "PROVIDER AUTO VALIDATED FLAG", "providerAutoValidatedFlag", "SET_OF_CODES", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "EXTERNAL DRUG/SUPPLY", "externalDrugSupply", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "MATCHED DRUG/SUPPLY", "matchedDrugSupply", "POINTER", "3", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "PRODUCT CODE", "productCode", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "DRUG DB CODE QUALIFIER", "drugDbCodeQualifier", "POINTER", "4", "10", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "PRODUCT CODE QUALIFIER", "productCodeQualifier", "SET_OF_CODES", "4", "2", "", List.of("ND:NATIONAL DRUG CODE (NDC)", "MF:MANUFACTURER", "UP:UNIVERSAL PRODUCT CODE (UPC)"), false));
    list.add(new FileManDD.FieldSpec("4.3", "STRENGTH", "strength", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "DRUG DB CODE", "drugDbCode", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "FORM SOURCE CODE", "formSourceCode", "SET_OF_CODES", "4", "5", "", List.of("AA:NCI PHARMACEUTICAL DOSAGE FORM", "AB:NCI UNITS OF PRESENTATION", "AC:NCI POTENCY UNIT"), false));
    list.add(new FileManDD.FieldSpec("4.6", "FORM CODE", "formCode", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "STRENGTH SOURCE CODE", "strengthSourceCode", "SET_OF_CODES", "4", "7", "", List.of("AA:NCI PHARMACEUTICAL DOSAGE FORM", "AB:NCI UNITS OF PRESENTATION", "AC:NCI POTENCY UNIT"), false));
    list.add(new FileManDD.FieldSpec("4.8", "STRENGTH CODE", "strengthCode", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.9", "DEA SCHEDULE", "deaSchedule", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "QUANTITY", "quantity", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "CODE LIST QUALIFIER", "codeListQualifier", "SET_OF_CODES", "5", "2", "", List.of("38:ORIGINAL QUANTITY", "40:REMAINING QUANTITY", "87:QUANTITY RECEIVED", "QS:QUANTIFY SUFFICIENT"), false));
    list.add(new FileManDD.FieldSpec("5.3", "UNIT SOURCE CODE", "unitSourceCode", "SET_OF_CODES", "5", "3", "", List.of("AA:NCI PHARMACEUTICAL DOSAGE FORM", "AB:NCI UNITS OF PRESENTATION", "AC:NCI VALUES OF PROPERTY OR", "AC:NCI POTENCY UNIT"), false));
    list.add(new FileManDD.FieldSpec("5.4", "POTENCY UNIT CODE", "potencyUnitCode", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS SUPPLY", "daysSupply", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "REFILLS", "refills", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "REFILL QUALIFIER", "refillQualifier", "SET_OF_CODES", "5", "7", "", List.of("R:NUMBER OF REFILLS", "PRN:AS NEEDED", "P:PHARMACY REQUESTED REFILLS", "A:ADDITIONAL REFILLS AUTHORIZED"), false));
    list.add(new FileManDD.FieldSpec("5.8", "SUBSTITUTIONS", "substitutions", "SET_OF_CODES", "5", "8", "", List.of("0:NO PRODUCT SELECTION INDICATED", "1:SUBSTITUTION NOT ALLOWED BY PRESCRIBER"), false));
    list.add(new FileManDD.FieldSpec("5.9", "WRITTEN DATE", "writtenDate", "DATE_FM", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "LAST FILL DATE", "lastFillDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "EXPIRATION DATE", "expirationDate", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.3", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.4", "PERIOD END", "periodEnd", "DATE_FM", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "DELIVERED ON DATE", "deliveredOnDate", "DATE_FM", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.6", "DATE VALIDATED", "dateValidated", "DATE_FM", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.7", "FUTURE FILL HOLD DATE", "futureFillHoldDate", "DATE_FM", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DIRECTIONS", "directions", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NOTES", "notes", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DIAGNOSIS", "diagnosis", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "PRIOR AUTHORIZATION", "priorAuthorization", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "PRIOR AUTHORIZATION QUALIFIER", "priorAuthorizationQualifier", "POINTER", "10", "3", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.4", "PRIOR AUTHORIZATION STATUS", "priorAuthorizationStatus", "SET_OF_CODES", "10", "4", "", List.of("A:APPROVED", "D:DENIED", "R:REQUESTED", "N:NOT REQUIRED", "F:DEFERRED"), false));
    list.add(new FileManDD.FieldSpec("10.5", "DO NOT FILL", "doNotFill", "SET_OF_CODES", "10", "5", "", List.of("1:YES", "2:EMERGENCY", "3:HOLD"), false));
    list.add(new FileManDD.FieldSpec("10.6", "NEEDED NO LATER THAN", "neededNoLaterThan", "DATE_FM", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.7", "TIMEZONE", "timezone", "STRING", "10", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.8", "TIME ZONE DIFFERENCE QUANTITY", "timeZoneDifferenceQuantity", "STRING", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.9", "NEEDED NO LATER THAN REASON", "neededNoLaterThanReason", "STRING", "10", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STRUCTURED SIG", "structuredSig", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ORDER CHECKS", "orderChecks", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "PATIENT FACILITY UNIT", "patientFacilityUnit", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.2", "BED", "bed", "STRING", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.3", "ROOM", "room", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "OBSERVATION", "observation", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OBSERVATION NOTES", "observationNotes", "STRING", "15", "1", "", List.of(), false));
  }

  private static void addFields_52_49_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("16", "DRUG USE EVALUATION", "drugUseEvaluation", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "EXTERNAL PHARMACY", "externalPharmacy", "POINTER", "17", "1", "52.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "EXTERNAL PHARMACIST", "externalPharmacist2", "POINTER", "17", "2", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "TRANSFERRED TO VA PHARMACY", "transferredToVaPharmacy", "POINTER", "17", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "XFER TO EXTERNAL PHARMACY", "xferToExternalPharmacy", "POINTER", "17", "4", "52.47", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PAYER INFORMATION", "payerInformation", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "STATUS HISTORY", "statusHistory", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AUDIT LOG", "auditLog", "MULTIPLE", "AUD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "VISTA QUANTITY", "vistaQuantity", "NUMBER", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.2", "VISTA DAYS SUPPLY", "vistaDaysSupply", "NUMBER", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "VISTA VERB", "vistaVerb", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "VISTA ROUTING", "vistaRouting", "SET_OF_CODES", "20", "4", "", List.of("M:MAIL", "W:WINDOW", "P:PARKED"), false));
    list.add(new FileManDD.FieldSpec("20.5", "VISTA REFILLS", "vistaRefills", "NUMBER", "20", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.6", "VISTA CLINIC", "vistaClinic", "POINTER", "20", "6", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "QUANTITY/TIMING", "quantityTiming", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "FROM", "from", "STRING", "22", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "FROM QUALIFIER", "fromQualifier", "SET_OF_CODES", "22", "2", "", List.of("P:PHARMACY", "D:PRESCRIBER"), false));
    list.add(new FileManDD.FieldSpec("22.3", "TO", "to", "STRING", "22", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.4", "TO QUALIFIER", "toQualifier", "SET_OF_CODES", "22", "4", "", List.of("P:PHARMACY", "D:PRESCRIBER"), false));
    list.add(new FileManDD.FieldSpec("22.5", "CH SENT DATE/TIME", "chSentDateTime", "DATE_FM", "22", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.1", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "24", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.2", "DIVISION", "division", "POINTER", "24", "2", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.3", "SENDER SECONDARY ID", "senderSecondaryId", "STRING", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.4", "SENDER TERTIARY ID", "senderTertiaryId", "STRING", "24", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "RECEIVER SECONDARY ID", "receiverSecondaryId", "STRING", "24", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.6", "RECEIVER TERTIARY ID", "receiverTertiaryId", "STRING", "24", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SENDER'S MESSAGE ID", "senderSMessageId", "STRING", "25", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.2", "PENDING OUTPATIENT ORDER#", "pendingOutpatientOrder", "NUMBER", "25", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VA DISPENSING INSTRUCTIONS", "vaDispensingInstructions", "MULTIPLE", "SIG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "VA PATIENT INSTRUCTIONS", "vaPatientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "DRUG COVERAGE STATUS", "drugCoverageStatus", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "INDICATION FOR USE", "indicationForUse", "STRING", "IND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.1", "INDICATION FOR USE FLAG", "indicationForUseFlag", "SET_OF_CODES", "IND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.2", "OTHER LANG INDICATION FOR USE", "otherLangIndicationForUse", "STRING", "IND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "VA PROVIDER COMMENTS", "vaProviderComments", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "VA UNEXPANDED SIG", "vaUnexpandedSig", "WORD_PROCESSING", "31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "EXTERNAL FORM CODE", "externalFormCode", "STRING", "41", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EXTERNAL POTENCY UNIT CODE", "externalPotencyUnitCode", "STRING", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EXTERNAL STRENTH CODE", "externalStrenthCode", "STRING", "43", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PAYER CARDHOLDER ID CONVERTED?", "payerCardholderIdConverted", "SET_OF_CODES", "44", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("49", "MEDICATION DISPENSED/REQUESTED", "medicationDispensedRequested", "MULTIPLE", "49", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REQUEST/RESPONSE COMMENTS", "requestResponseComments", "STRING", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.1", "NOTE ADDED BY", "noteAddedBy", "POINTER", "50.1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.2", "NOTE DATE/TIME", "noteDateTime", "DATE_FM", "50.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.1", "REFILL/CHANGE REQUEST PERSON", "refillChangeRequestPerson", "POINTER", "51", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.2", "# OF REFILLS REQUESTED", "ofRefillsRequested", "NUMBER", "51", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "RESPONSE VALUE", "responseValue", "SET_OF_CODES", "52", "1", "", List.of("A:APPROVED", "D:DENIED", "DNP:DENIED, NEW RX TO FOLLOW", "AWC:APPROVED WITH CHANGES", "R:REPLACE", "V:VALIDATED"), false));
    list.add(new FileManDD.FieldSpec("52.2", "RESPONSE NOTE", "responseNote", "STRING", "52", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.3", "RESPONSE REFERENCE NUMBER", "responseReferenceNumber", "STRING", "52", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "RESPONSE CODES", "responseCodes", "MULTIPLE", "55", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "REQUEST/RESPONSE ERROR TEXT", "requestResponseErrorText", "STRING", "60", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.1", "REQUEST/RESPONSE ERROR CODE", "requestResponseErrorCode", "SET_OF_CODES", "60", "2", "", List.of("600:COMMUNICATION PROBLEM - TRY AGAIN LATER", "601:RECEIVER UNABLE TO PROCESS - DO NOT RETRY", "602:RECEIVER SYSTEM ERROR - TRY AGAIN LATER", "900:TRANSACTION REJECTED - DO NOT RETRY"), false));
    list.add(new FileManDD.FieldSpec("61", "REQUEST/RESPONSE ERR DCODES", "requestResponseErrDcodes", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.1", "FACILITY NAME", "facilityName", "STRING", "22", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.2", "FACILITY ADDRESS LINE 1", "facilityAddressLine1", "STRING", "22", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.3", "FACILITY ADDRESS LINE 2", "facilityAddressLine2", "STRING", "22", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.4", "FACILITY CITY", "facilityCity", "STRING", "23", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.5", "FACILITY STATE", "facilityState", "POINTER", "25", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.6", "FACILITY ZIP CODE", "facilityZipCode", "STRING", "25", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.7", "COUNTRY CODE", "countryCode", "STRING", "29", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "FACILITY IDENTIFICATION", "facilityIdentification", "MULTIPLE", "26", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "COMMUNICATION", "communication", "MULTIPLE", "27", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "2017 FACILITY COMMUNICATION", "f73_2017FacilityCommunication", "MULTIPLE", "73", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.1", "2017 FAC NCPDPID", "f74_1_2017FacNcpdpid", "STRING", "74", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.2", "2017 FAC STATE LIC NUMBER", "f74_2_2017FacStateLicNumber", "STRING", "74", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.3", "2017 FAC MEDICARE NUMBER", "f74_3_2017FacMedicareNumber", "STRING", "74", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.4", "2017 FAC MEDICAID NUMBER", "f74_4_2017FacMedicaidNumber", "STRING", "74", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.5", "2017 FAC UPIN", "f74_5_2017FacUpin", "STRING", "74", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.6", "2017 FACILITY ID", "f74_6_2017FacilityId", "STRING", "74", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.1", "2017 FAC DEA NUMBER", "f75_1_2017FacDeaNumber", "STRING", "75", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.2", "2017 FAC HIN", "f75_2_2017FacHin", "STRING", "75", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.3", "2017 FAC NPI", "f75_3_2017FacNpi", "STRING", "75", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.4", "2017 FAC MUTUALLY DEFINED", "f75_4_2017FacMutuallyDefined", "STRING", "75", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.5", "2017 FAC REMS ENROLLMENT ID", "f75_5_2017FacRemsEnrollmentId", "STRING", "75", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "2017 FACILITY DIRECT ADDRESS", "f76_2017FacilityDirectAddress", "STRING", "76", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.1", "CHANGE REQUEST TYPE", "changeRequestType", "SET_OF_CODES", "80", "1", "", List.of("C1:SIGNIFICANT CHANGE", "C2:FREQUENCY CHANGE", "C3:INSIGNIFICANT CHANGE"), false));
    list.add(new FileManDD.FieldSpec("80.2", "RETURN RECEIPT", "returnReceipt", "STRING", "80", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.3", "REQUEST REFERENCE NUMBER", "requestReferenceNumber", "STRING", "80", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80.4", "CHANGE RX STATUS FLAG", "changeRxStatusFlag", "SET_OF_CODES", "80", "4", "", List.of("C:CANCEL", "D:DISCONTINUE"), false));
    list.add(new FileManDD.FieldSpec("80.5", "CHANGE/CANCEL DENIED BY HUB", "changeCancelDeniedByHub", "SET_OF_CODES", "80", "5", "", List.of("1:YES"), false));
  }

  private static void addFields_52_49_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("95.1", "CONTROLLED SUBSTANCE INDICATOR", "controlledSubstanceIndicator", "SET_OF_CODES", "95", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.2", "CS DIG SIGNATURE DIGEST METHOD", "csDigSignatureDigestMethod", "STRING", "95", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.3", "CS DIG SIGNATURE DIGEST VALUE", "csDigSignatureDigestValue", "STRING", "95", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.4", "CS DIG SIGNATURE VALUE", "csDigSignatureValue", "WORD_PROCESSING", "CSSIG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.5", "CS DIG SIGNATURE X509 DATA", "csDigSignatureX509Data", "WORD_PROCESSING", "X509DAT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PROCESSING ERRORS", "processingErrors", "MULTIPLE", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "MESSAGE HISTORY", "messageHistory", "MULTIPLE", "201", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301.1", "2017 LTC LEVEL OF CHANGE", "f301_1_2017LtcLevelOfChange", "POINTER", "301", "1", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("301.2", "2017 URGENCY INDICATOR CODE", "f301_2_2017UrgencyIndicatorCode", "SET_OF_CODES", "301", "2", "", List.of("S:STANDARD", "X:URGENT/EXPEDITED"), false));
    list.add(new FileManDD.FieldSpec("301.3", "2017 PROHIBIT RENEWAL REQUEST", "f301_3_2017ProhibitRenewalRequest", "SET_OF_CODES", "301", "3", "", List.of("TRUE:1", "FALSE:0"), false));
    list.add(new FileManDD.FieldSpec("302", "2017 NO KNOWN ALLERGIES", "f302_2017NoKnownAllergies", "SET_OF_CODES", "302", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("303", "2017 ALLERGIES", "f303_2017Allergies", "MULTIPLE", "303", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "2017 BENEFITS COORDINATION", "f304_2017BenefitsCoordination", "MULTIPLE", "304", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "2017 OBSERVATION NOTES", "f305_2017ObservationNotes", "STRING", "305", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "2017 OBSERVATION", "f306_2017Observation", "MULTIPLE", "306", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307.1", "2017 FOLLOW-UP PRESCRIBER", "f307_1_2017FollowUpPrescriber", "POINTER", "307", "1", "52.48", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "2017 MEDICATIONS", "f311_2017Medications", "MULTIPLE", "311", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312.1", "SCRIPT VERSION NUMBER", "scriptVersionNumber", "SET_OF_CODES", "312", "1", "", List.of("1:20170715 SCRIPT VERSION"), false));
    list.add(new FileManDD.FieldSpec("312.2", "REQUEST REFERENCE NUMBER", "requestReferenceNumber2", "STRING", "312", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312.3", "RETURN RECEIPT", "returnReceipt2", "STRING", "312", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.1", "ECL VERSION", "eclVersion", "STRING", "313", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.2", "DATA TYPE VERSION", "dataTypeVersion", "STRING", "313", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.3", "STRUCTURES VERSION", "structuresVersion", "STRING", "313", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.4", "TRANSACTION DOMAIN", "transactionDomain", "STRING", "313", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.5", "TRANSACTION VERSION", "transactionVersion", "STRING", "313", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313.6", "TRANSPORT VERSION", "transportVersion", "STRING", "313", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314.1", "SENDER SOFTWARE DEVELOPER", "senderSoftwareDeveloper", "STRING", "314", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314.2", "SENDER SOFTWARE PRODUCT", "senderSoftwareProduct", "STRING", "314", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314.3", "SENDER SOFTWARE VERSION REL", "senderSoftwareVersionRel", "STRING", "314", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("315.1", "CHANGE MES REQ CODE", "changeMesReqCode", "POINTER", "315", "1", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("316", "CHANGE MES SUB CODE", "changeMesSubCode", "MULTIPLE", "316", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("317", "CHANGE REQUEST REASON TEXT", "changeRequestReasonText", "WORD_PROCESSING", "317", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318.1", "CH RES STATE LICENSE NUM", "chResStateLicenseNum", "STRING", "318", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318.2", "CH RES MEDICARE NUMBER", "chResMedicareNumber", "STRING", "318", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318.3", "CH RES MEDICAID NUMBER", "chResMedicaidNumber", "STRING", "318", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319.1", "CH RES UPIN", "chResUpin", "STRING", "319", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319.2", "CH RES DEA NUMBER", "chResDeaNumber", "STRING", "319", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319.3", "CH RES HIN", "chResHin", "STRING", "319", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319.4", "CH RES SOCIAL SECURITY NUMBER", "chResSocialSecurityNumber", "STRING", "319", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("319.5", "CH RES NPI", "chResNpi", "STRING", "319", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320.1", "CH REQ PROGRESS NOTE REF #", "chReqProgressNoteRef", "NUMBER", "320", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320.2", "CH REQ PROGRESS NOTE COMMENT", "chReqProgressNoteComment", "STRING", "320", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321.1", "CH RES CERT TO PRESCRIBE", "chResCertToPrescribe", "STRING", "321", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321.2", "CH RES DATA 2000 WAIVER ID", "chResData2000WaiverId", "STRING", "321", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321.3", "CH RES MUTUALLY DEFINED", "chResMutuallyDefined", "STRING", "321", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("322.1", "CH RES REMS PROVIDER ID", "chResRemsProviderId", "STRING", "322", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("322.2", "CH RES STATE SUBSTANCE NUMBER", "chResStateSubstanceNumber", "STRING", "322", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("323", "CH RES SUPERVISOR", "chResSupervisor", "POINTER", "323", "1", "52.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("324", "VAL CH RES DATE", "valChResDate", "DATE_FM", "324", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("325", "CH RES SPECIALTY", "chResSpecialty", "STRING", "325", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(210);
    addFields_52_49_0(list);
    addFields_52_49_1(list);
    addFields_52_49_2(list);
    return new FileManDD.FileSchema("52.49", "ERX HOLDING QUEUE", "^PS(52.49,", List.copyOf(list));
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

  private static void addFields_52_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PERSON", "person", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REPRINT", "reprint", "SET_OF_CODES", "0", "5", "", List.of("1:REPRINT"), false));
    list.add(new FileManDD.FieldSpec("6", "SITE PARAMETER", "siteParameter", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISPENSE DEVICE", "dispenseDevice", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILL TYPE", "fillType", "SET_OF_CODES", "0", "8", "", List.of("F:REGULAR FILL", "P:PARTIAL FILL"), false));
    list.add(new FileManDD.FieldSpec("9", "FILL NUMBER", "fillNumber", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE SERVER ID", "messageServerId", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CLIENT SERVER ID", "clientServerId", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ERROR CODE", "errorCode", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMMENTS", "comments", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "10", "", List.of("1:PROCESSING", "2:PROCESSED", "3:PROCESS FAILED", "4:RESUBMISSION"), false));
    list.add(new FileManDD.FieldSpec("15", "DIVISION", "division", "POINTER", "0", "11", "59", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_52_51_0(list);
    return new FileManDD.FileSchema("52.51", "PHARMACY EXTERNAL INTERFACE", "^PS(52.51,", List.copyOf(list));
  }

  private static void addFields_52_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DNS", "dns", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PORT", "port", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_52_53_0(list);
    return new FileManDD.FileSchema("52.53", "PHARMACY AUTOMATED DISPENSING DEVICES", "^PS(52.53,", List.copyOf(list));
  }

  private static void addFields_52_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OVERRIDE REASON", "overrideReason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_52_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_52_54_0(list);
    return new FileManDD.FileSchema("52.54", "CLOZAPINE OVERRIDE REASONS", "^PS(52.54,", List.copyOf(list));
  }

  private static void addFields_52_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME D/C", "dateTimeDC", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".662", "SIG", "sig", "STRING", ".662", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DRUG", "drug", "POINTER", "0", "3", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ROOM-BED", "roomBed", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WARD", "ward", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WARD IEN", "wardIen", "POINTER", "0", "7", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PS ORDER IEN", "psOrderIen", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "WARD GROUP", "wardGroup", "POINTER", "0", "9", "57.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS", "status", "STRING", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_52_75_0(list);
    return new FileManDD.FileSchema("52.75", "IV MEDICATION ORDERS DC'D", "^PS(52.75,", List.copyOf(list));
  }

  private static void addFields_52_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXP/CANCEL CUTOFF", "expCancelCutoff", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SORT BY", "sortBy", "SET_OF_CODES", "0", "3", "", List.of("RX:RX NUMBER", "DR:DRUG NAME", "ID:ISSUE DATE", "LF:LAST FILL"), false));
    list.add(new FileManDD.FieldSpec("3", "SORT ORDER", "sortOrder", "SET_OF_CODES", "0", "4", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("4", "DISPLAY SIG", "displaySig", "SET_OF_CODES", "0", "5", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("5", "GROUP BY STATUS", "groupByStatus", "SET_OF_CODES", "0", "6", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("6", "DISPLAY ORDER COUNT", "displayOrderCount", "SET_OF_CODES", "0", "7", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("51", "USER", "user", "MULTIPLE", "USER", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_52_85_0(list);
    return new FileManDD.FileSchema("52.85", "EPHARMACY MEDICATION PROFILE PREFERENCES", "^PS(52.85,", List.copyOf(list));
  }

  private static void addFields_52_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE OF LAST UPDATE", "dateOfLastUpdate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REJECT WORKLIST DAYS", "rejectWorklistDays", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REJ RESOLUTION REQUIRED CODE", "rejResolutionRequiredCode", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EPHARMACY RESPONSE PAUSE", "epharmacyResponsePause", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IGNORE THRESHOLD", "ignoreThreshold", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.8651", "TRANSFER REJECT CODE", "transferRejectCode", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_52_86_0(list);
    return new FileManDD.FileSchema("52.86", "EPHARMACY SITE PARAMETERS", "^PS(52.86,", List.copyOf(list));
  }

  private static void addFields_52_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUDIT ID", "auditId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESCRIPTION", "prescription", "POINTER", "0", "2", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FILL", "fill", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIVISION", "division", "POINTER", "0", "5", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PROVIDER", "provider", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NDC", "ndc", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DRUG", "drug", "POINTER", "0", "8", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BILL COST", "billCost", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ECME NUMBER", "ecmeNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QTY", "qty", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PATIENT STATUS", "patientStatus", "POINTER", "1", "1", "53", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "AUDIT TYPE", "auditType", "SET_OF_CODES", "1", "2", "", List.of("R:NCPDP REJECT", "N:NON BILLABLE", "I:INPATIENT", "P:PARTIAL FILL"), false));
    list.add(new FileManDD.FieldSpec("13", "NCPDP REJECT CODE", "ncpdpRejectCode", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "USER", "user", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE OF ACTION", "dateOfAction", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DATE OF SERVICE", "dateOfService", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "JUSTIFICATION", "justification", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ELIGIBILITY", "eligibility", "SET_OF_CODES", "1", "3", "", List.of("T:TRICARE", "C:CHAMPVA"), false));
  }

  private static FileManDD.FileSchema buildSchema_52_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_52_87_0(list);
    return new FileManDD.FileSchema("52.87", "PSO AUDIT LOG", "^PS(52.87,", List.copyOf(list));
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

  private static void addFields_52_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE PHARMACY BENEFIT BEGAN", "datePharmacyBenefitBegan", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVATION OF BENEFIT DATE", "inactivationOfBenefitDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVATION REASON CODE", "inactivationReasonCode", "SET_OF_CODES", "0", "4", "", List.of("1:SEEN BY VA PROVIDER", "2:NO/SHOW/CANCELLATION", "3:PATIENT ENDED", "4:NON-FORMULARY RX NOT ACCEPTED", "5:PATIENT EXPIRED", "6:ALL RX'S INACTIVE", "7:EXCLUSION", "8:PATIENT REFUSED APPT", "9:PATIENT UNREACHABLE", "10:PROGRAM ENDED"), false));
    list.add(new FileManDD.FieldSpec("4", "DESIRED APPOINTMENT DATE", "desiredAppointmentDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WAIT TYPE", "waitType", "SET_OF_CODES", "0", "6", "", List.of("E:EWL", "M:MANUAL", "S:SCHEDULED APPOINTMENT", "X:SCHEDULED APPOINTMENT & EWL"), false));
    list.add(new FileManDD.FieldSpec("6", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "INSTITUTION", "institution", "POINTER", "0", "8", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "EXCLUSION REASON", "exclusionReason", "SET_OF_CODES", "0", "9", "", List.of("1:ACTIVE RX", "2:ACTUAL APPT. < 30 DAYS FROM DATE APPT. MADE", "3:BOTH"), false));
    list.add(new FileManDD.FieldSpec("9", "PRIMARY CARE SCHEDULE APT DATE", "primaryCareScheduleAptDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RX #", "rx", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DATE LETTER PRINTED", "dateLetterPrinted", "DATE_FM", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_52_91_0(list);
    return new FileManDD.FileSchema("52.91", "TPB ELIGIBILITY", "^PS(52.91,", List.copyOf(list));
  }

  private static void addFields_52_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT INSTITUTION", "parentInstitution", "POINTER", "0", "2", "52.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TPB CONTACT PHONE 1", "tpbContactPhone1", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TPB CONTACT PHONE 2", "tpbContactPhone2", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ADDRESS LINE 1", "addressLine1", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ADDRESS LINE 2", "addressLine2", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "CITY", "city", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ZIP CODE", "zipCode", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATE", "state", "POINTER", "0", "9", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ADDRESS LINE 1 (MAILING)", "addressLine1Mailing", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ADDRESS LINE 2 (MAILING)", "addressLine2Mailing", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "CITY (MAILING)", "cityMailing", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "STATE (MAILING)", "stateMailing", "POINTER", "1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "ZIP CODE (MAILING)", "zipCodeMailing", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DIRECTORS SIG LINE 1", "directorsSigLine1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DIRECTORS SIG LINE 2", "directorsSigLine2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "DIRECTORS SIG LINE 3", "directorsSigLine3", "STRING", "2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_52_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_52_92_0(list);
    return new FileManDD.FileSchema("52.92", "TPB INSTITUTION LETTERS", "^PS(52.92,", List.copyOf(list));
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

  private static void addFields_53_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NUMBER OF DAYS UNTIL STOP", "numberOfDaysUntilStop", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AUTO-DC IMO ORDERS", "autoDcImoOrders", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SEND TO BCMA?", "sendToBcma", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "MISSING DOSE PRINTER", "missingDosePrinter", "POINTER", "1", "5", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRE-EXCHANGE REPORT DEVICE", "preExchangeReportDevice", "POINTER", "1", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IMO DC/EXPIRED DAY LIMIT", "imoDcExpiredDayLimit", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLINIC APPT DATE RANGE MIN", "clinicApptDateRangeMin", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CLINIC APPT DATE RANGE MAX", "clinicApptDateRangeMax", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OPIOID TREATMENT CLINIC?", "opioidTreatmentClinic", "SET_OF_CODES", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_53_46_0(list);
    return new FileManDD.FileSchema("53.46", "CLINIC DEFINITION", "^PS(53.46,", List.copyOf(list));
  }

  private static void addFields_53_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EXPANSION", "expansion", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_53_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_53_47_0(list);
    return new FileManDD.FileSchema("53.47", "INFUSION INSTRUCTIONS", "^PS(53.47,", List.copyOf(list));
  }

  private static void addFields_53_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORDER NUMBER", "orderNumber", "POINTER", "0", "2", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER ENTERING", "userEntering", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "APPROVING TEAM MEMBER", "approvingTeamMember", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "REASON FOR OVERRIDE", "reasonForOverride", "POINTER", "0", "5", "52.54", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SECOND APPROVING TEAM MEMBER", "secondApprovingTeamMember", "POINTER", "1", "1", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_53_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_53_8_0(list);
    return new FileManDD.FileSchema("53.8", "CLOZAPINE MEDICATION OVERRIDES", "^PS(53.8,", List.copyOf(list));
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

  private static void addFields_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_57_0(list);
    return new FileManDD.FileSchema("57", "ALLERGY/DISORDER", "^DIC(57,", List.copyOf(list));
  }

  private static void addFields_57_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OPEN VMS LOCAL DIRECTORY", "openVmsLocalDirectory", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INSTALL VERSION", "installVersion", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "UNIX/NT LOCAL DIRECTORY", "unixNtLocalDirectory", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRIMARY PPS-N MAIL GROUP", "primaryPpsNMailGroup", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SECONDARY MAIL GROUP", "secondaryMailGroup", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DOWNLOAD VERSION", "downloadVersion", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DOWNLOAD STATUS", "downloadStatus", "SET_OF_CODES", "0", "8", "", List.of("N:NOT IN PROGRESS", "Y:IN PROGRESS"), false));
    list.add(new FileManDD.FieldSpec("10", "INSTALL STATUS", "installStatus", "SET_OF_CODES", "0", "9", "", List.of("N:NOT IN PROGRESS", "Y:IN PROGRESS"), false));
    list.add(new FileManDD.FieldSpec("11", "ECDSA", "ecdsa", "SET_OF_CODES", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "REMOTE SERVER ADDRESS", "remoteServerAddress", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMOTE DIRECTORY ACCESS", "remoteDirectoryAccess", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REMOTE SFTP USER ID", "remoteSftpUserId", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SCHEDULED OPTION", "scheduledOption", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "MENU OPTIONS", "menuOptions", "MULTIPLE", "3.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PROTOCOLS", "protocols", "MULTIPLE", "3.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SFTP PRIVATE KEY TEXT", "sftpPrivateKeyText", "WORD_PROCESSING", "PRVKEY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SFTP PUBLIC KEY TEXT", "sftpPublicKeyText", "WORD_PROCESSING", "PUBKEY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SFTP SSH KEY FORMAT", "sftpSshKeyFormat", "SET_OF_CODES", "FILE1", "1", "", List.of("OSSH:OpenSSH Format (Used by Linux)", "SSH2:SSH2 Format (Used by OpenVMS)"), false));
    list.add(new FileManDD.FieldSpec("41", "SFTP SSH KEY ENCRYPTION", "sftpSshKeyEncryption", "SET_OF_CODES", "FILE1", "2", "", List.of("RSA:Rivest, Shamir & Adleman (Names)", "ECDSA:Elliptic Curve Digital Signature Algorithm (ECDSA)"), false));
    list.add(new FileManDD.FieldSpec("45", "LEGACY UPDATE PROCESSING", "legacyUpdateProcessing", "SET_OF_CODES", "0", "10", "", List.of("N:NO", "Y:YES"), true));
    list.add(new FileManDD.FieldSpec("50", "DOWNLOAD HISTORY", "downloadHistory", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REJECT HISTORY", "rejectHistory", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INSTALL HISTORY", "installHistory", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_57_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_57_23_0(list);
    return new FileManDD.FileSchema("57.23", "PPS-N UPDATE CONTROL", "^PS(57.23,", List.copyOf(list));
  }

  private static void addFields_57_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLINIC", "clinic", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_57_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_57_8_0(list);
    return new FileManDD.FileSchema("57.8", "CLINIC GROUP", "^PS(57.8,", List.copyOf(list));
  }

  private static void addFields_58_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_58() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_58_0(list);
    return new FileManDD.FileSchema("58", "REACTION SEVERITY", "^DIC(58,", List.copyOf(list));
  }

  private static void addFields_58_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VERSION", "version", "MULTIPLE", "VER", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_58_4_0(list);
    return new FileManDD.FileSchema("58.4", "SPMP ASAP RECORD DEFINITION", "^PS(58.4,", List.copyOf(list));
  }

  private static void addFields_58_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATE", "state", "POINTER", "0", "1", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ASAP VERSION", "asapVersion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INCLUDE NON-VETERAN PATIENTS", "includeNonVeteranPatients", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "REPORTING FREQUENCY IN DAYS", "reportingFrequencyInDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPEN VMS LOCAL DIRECTORY", "openVmsLocalDirectory", "STRING", "FILE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FILE NAME PREFIX", "fileNamePrefix", "STRING", "FILE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FILE EXTENSION", "fileExtension", "SET_OF_CODES", "FILE", "3", "", List.of(".TXT:.TXT", ".DAT:.DAT"), true));
    list.add(new FileManDD.FieldSpec("7", "STATE SFTP SERVER IP ADDRESS", "stateSftpServerIpAddress", "STRING", "FILE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATE SFTP SERVER USERNAME", "stateSftpServerUsername", "STRING", "FILE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STATE SFTP SERVER PORT #", "stateSftpServerPort", "NUMBER", "FILE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATE SFTP SERVER DIRECTORY", "stateSftpServerDirectory", "STRING", "FILE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LAST EXPORT DATE RUN", "lastExportDateRun", "DATE_FM", "EXPORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TRANSMIT RETURN TO STOCK", "transmitReturnToStock", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "SFTP TRANSMISSION MODE", "sftpTransmissionMode", "SET_OF_CODES", "0", "6", "", List.of("A:AUTOMATIC [SSH KEYS]", "M:MANUAL [PASSWORD]"), false));
    list.add(new FileManDD.FieldSpec("14", "LAST RET TO STOCK RX EXPORTED", "lastRetToStockRxExported", "POINTER", "EXPORT", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "UNIX/LINUX LOCAL DIRECTORY", "unixLinuxLocalDirectory", "STRING", "FILE1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "WINDOWS/NT LOCAL DIRECTORY", "windowsNtLocalDirectory", "STRING", "FILE1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "RENAME FILE AFTER UPLOAD", "renameFileAfterUpload", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("18", "SFTP SSH KEY FORMAT", "sftpSshKeyFormat", "SET_OF_CODES", "EXPORT", "2", "", List.of("OSSH:OpenSSH Format (Used by Linux)", "SSH2:SSH2 Format (Used by OpenVMS)"), false));
    list.add(new FileManDD.FieldSpec("19", "SFTP SSH KEY ENCRYPTION", "sftpSshKeyEncryption", "SET_OF_CODES", "EXPORT", "3", "", List.of("DSA:Digital Signature Algorithm (NOT SUPPORTED)", "RSA:Rivest, Shamir & Adleman (Names)", "ECDSA:Elliptic Curve Digital Signature Algorithm (ECDSA)", "EDDSA:Edward-curve Digital Signature Algorithm (EDDSA)"), false));
    list.add(new FileManDD.FieldSpec("20", "ZERO REPORT ASAP VERSION", "zeroReportAsapVersion", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SEND EXPORT STATE PARAMETER", "sendExportStateParameter", "SET_OF_CODES", "0", "8", "", List.of("0:SEND TO STATE OF GEOGRAPHIC PHARMACY", "1:BOTH GEO PHARMACY STATE AND STATE OF DELIVERY", "2:SEND TO STATE OF PATIENT DELIVERY"), false));
    list.add(new FileManDD.FieldSpec("22", "ZERO REPORT DEFAULT DIVISION", "zeroReportDefaultDivision", "POINTER", "1", "2", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "SFTP SSH PRIVATE KEY TEXT", "sftpSshPrivateKeyText", "WORD_PROCESSING", "PRVKEY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "SFTP SSH PUBLIC KEY TEXT", "sftpSshPublicKeyText", "WORD_PROCESSING", "PUBKEY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_58_41_0(list);
    return new FileManDD.FileSchema("58.41", "SPMP STATE PARAMETERS", "^PS(58.41,", List.copyOf(list));
  }

  private static void addFields_58_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATCH NUMBER", "batchNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATE", "state", "POINTER", "0", "2", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXPORT TYPE", "exportType", "SET_OF_CODES", "0", "3", "", List.of("SC:SCHEDULED", "MA:MANUAL", "RX:SINGLE RX", "VD:VOID ONLY", "ZR:ZERO RPT"), false));
    list.add(new FileManDD.FieldSpec("3", "BATCH STATUS", "batchStatus", "SET_OF_CODES", "0", "4", "", List.of("N:NEW", "X:EXPORTED", "E:ERROR(S) FOUND", "C:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("4", "BEGIN RELEASE DATE/TIME", "beginReleaseDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "END RELEASE DATE/TIME", "endReleaseDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EXPORT FILE NAME", "exportFileName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EXPORTED BY", "exportedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DATE/TIME BATCH CREATED", "dateTimeBatchCreated", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DATE/TIME BATCH EXPORTED", "dateTimeBatchExported", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CREATED BY", "createdBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PRESCRIPTIONS", "prescriptions", "MULTIPLE", "RX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DEBUG REASON", "debugReason", "MULTIPLE", "DR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "ZERO REPORT SITES", "zeroReportSites", "MULTIPLE", "ZRS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_58_42_0(list);
    return new FileManDD.FileSchema("58.42", "SPMP EXPORT BATCH", "^PS(58.42,", List.copyOf(list));
  }

  private static void addFields_58_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION DATE/TIME", "transactionDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPENSING DEVICE", "dispensingDevice", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "INBOUND PADE SYSTEM", "inboundPadeSystem", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "DRAWER", "drawer", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG", "drug", "POINTER", "0", "3", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "QUANTITY", "quantity", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "5", "", List.of("L:LOAD", "U:UNLOAD", "R:RETURN", "V:VEND", "W:WASTE", "C:COUNT", "F:REFILL", "B:EMPTY", "E:EXPIRED", "D:DESTOCK", "A:DISCREPANCY", "N:CANCEL"), true));
    list.add(new FileManDD.FieldSpec("5", "DRUG FORM", "drugForm", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "USER", "user", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "USER EXTERNAL ID", "userExternalId", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "USER TEXT NAME", "userTextName", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WITNESS", "witness", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "WITNESS EXTERNAL ID", "witnessExternalId", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "WITNESS TEXT NAME", "witnessTextName", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DIVISION", "division", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOSPITAL LOCATION", "hospitalLocation", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "POCKET", "pocket", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SUBDRAWER", "subdrawer", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "EXPECTED BEGIN BALANCE", "expectedBeginBalance", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACTUAL BEGIN BALANCE", "actualBeginBalance", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PATIENT", "patient", "POINTER", "0", "15", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "PATIENT TEXT LAST NAME", "patientTextLastName", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "PATIENT TEXT FIRST NAME", "patientTextFirstName", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.3", "PATIENT ID", "patientId", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PHARMACY ORDER", "pharmacyOrder", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "POCKET BALANCE", "pocketBalance", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DEVICE BALANCE", "deviceBalance", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DRUG NAME", "drugName", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ALTERNATE DRUG ID", "alternateDrugId", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DRUG LOT NUMBER", "drugLotNumber", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "TRANSACTION COMMENT", "transactionComment", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "STATUS", "status", "SET_OF_CODES", "3", "1", "", List.of("P:PENDING", "C:COMPLETED", "I:INCOMPLETE"), false));
    list.add(new FileManDD.FieldSpec("23", "PAR QUANTITY", "parQuantity", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "MISSING PATIENT ID", "missingPatientId", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "MISSING PATIENT NAME", "missingPatientName", "STRING", "3", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_58_6_0(list);
    return new FileManDD.FileSchema("58.6", "PADE INBOUND TRANSACTIONS", "^PS(58.6,", List.copyOf(list));
  }

  private static void addFields_58_601_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PADE INVENTORY SYSTEM", "padeInventorySystem", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPENSING DEVICE", "dispensingDevice", "MULTIPLE", "DEVICE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PADE VENDOR", "padeVendor", "POINTER", "0", "2", "58.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ALTERNATE SYSTEM NAME", "alternateSystemName", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DWO MESSAGE ENTITY", "dwoMessageEntity", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CONFIG ERRORS MAIL GROUP", "configErrorsMailGroup", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATA ERRORS MAIL GROUP", "dataErrorsMailGroup", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_601() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_58_601_0(list);
    return new FileManDD.FileSchema("58.601", "PADE INVENTORY SYSTEM", "^PS(58.601,", List.copyOf(list));
  }

  private static void addFields_58_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPENSING DEVICE", "dispensingDevice", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PADE INVENTORY SYSTEM", "padeInventorySystem", "POINTER", "0", "2", "58.601", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "POINTER", "2", "1", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SEND DWO MESSAGES", "sendDwoMessages", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "PADE STATUS", "padeStatus", "SET_OF_CODES", "0", "4", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "WARD GROUP", "wardGroup", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WARD LOCATION", "wardLocation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CLINIC GROUP", "clinicGroup", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLINIC LOCATION", "clinicLocation", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PADE RESET", "padeReset", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "WILDCARD CLINIC NAME", "wildcardClinicName", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SEND 'PATIENT NOT ON FILE' MSG", "sendPatientNotOnFileMsg", "SET_OF_CODES", "8", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "ALTERNATE IDENTIFIER", "alternateIdentifier", "STRING", "8", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_58_63_0(list);
    return new FileManDD.FileSchema("58.63", "PADE DISPENSING DEVICE", "^PS(58.63,", List.copyOf(list));
  }

  private static void addFields_58_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PADE ID", "padeId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "PADE INBOUND SYSTEM", "padeInboundSystem", "POINTER", "0", "4", "58.601", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VISTA USER", "vistaUser", "POINTER", "0", "3", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_58_64_0(list);
    return new FileManDD.FileSchema("58.64", "PADE USER", "^PS(58.64,", List.copyOf(list));
  }

  private static void addFields_58_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PADE SYSTEM", "padeSystem", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DNS NAME/IP ADDRESS", "dnsNameIpAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PORT", "port", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SEND DRUG FILE MESSAGES", "sendDrugFileMessages", "SET_OF_CODES", "0", "5", "", List.of("N:NEW DRUGS", "U:UPDATES", "B:BOTH", "X:NONE"), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "SEND CHECKIN/SURG HL7 FOR INPT", "sendCheckinSurgHl7ForInpt", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3.6", "DAYS TO PULL AHEAD FOR BG JOB", "daysToPullAheadForBgJob", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "RE-SEND ORDERS AT CHECK-IN", "reSendOrdersAtCheckIn", "SET_OF_CODES", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIVISION", "division", "MULTIPLE", "DIV", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_58_7_0(list);
    return new FileManDD.FileSchema("58.7", "PADE SYSTEM SETUP", "^PS(58.7,", List.copyOf(list));
  }

  private static void addFields_58_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PADE SEND AREA", "padeSendArea", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_58_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_58_71_0(list);
    return new FileManDD.FileSchema("58.71", "PADE SEND AREA", "^PS(58.71,", List.copyOf(list));
  }

  private static void addFields_58_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE DATE/TIME", "messageDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDER NUMBER", "orderNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HL7 MESSAGE ID", "hl7MessageId", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EVENT TYPE", "eventType", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DIVISION", "division", "POINTER", "0", "6", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PIVOT NUMBER", "pivotNumber", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WARD", "ward", "POINTER", "0", "8", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLINIC/OR", "clinicOr", "POINTER", "0", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VISIT NUMBER", "visitNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PADE SYSTEM", "padeSystem", "POINTER", "0", "11", "58.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "WARD SEND AREA", "wardSendArea", "POINTER", "0", "12", "58.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CLINIC/OR SEND AREA", "clinicOrSendArea", "POINTER", "0", "13", "58.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMMENTS", "comments", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DRUG", "drug", "POINTER", "0", "15", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ORDER ACTION", "orderAction", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "APPOINTMENT DATE/TIME", "appointmentDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "772 POINTER", "f17_772Pointer", "POINTER", "0", "18", "772", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_58_72_0(list);
    return new FileManDD.FileSchema("58.72", "PADE OUTBOUND MESSAGES", "^PS(58.72,", List.copyOf(list));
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

  private static void addFields_59_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISABLE/ENABLE FLAG", "disableEnableFlag", "SET_OF_CODES", "0", "1", "", List.of("0:ENABLE", "1:DISABLE"), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY", "activity", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_59_73_0(list);
    return new FileManDD.FileSchema("59.73", "VENDOR DISABLE/ENABLE", "^PS(59.73,", List.copyOf(list));
  }

  private static void addFields_59_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME VENDOR UNAVAILABLE", "dateTimeVendorUnavailable", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME VENDOR AVAILABLE", "dateTimeVendorAvailable", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOTAL TIME NOT AVAILABLE", "totalTimeNotAvailable", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MESSAGE SENT", "messageSent", "SET_OF_CODES", "0", "4", "", List.of("1:MESSAGE SENT"), false));
  }

  private static FileManDD.FileSchema buildSchema_59_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_59_74_0(list);
    return new FileManDD.FileSchema("59.74", "VENDOR INTERFACE DATA", "^PS(59.74,", List.copyOf(list));
  }

  private static void addFields_59_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SORT GROUP", "sortGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_59_8_0(list);
    return new FileManDD.FileSchema("59.8", "OUTPATIENT CLINIC SORT GROUP", "^PS(59.8,", List.copyOf(list));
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

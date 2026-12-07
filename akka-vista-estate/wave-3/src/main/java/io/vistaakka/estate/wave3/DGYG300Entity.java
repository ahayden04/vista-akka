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
 *   Prefix: DGYG | Name: DGYG CO-PAY EXEMPTION PATCH | ^DIC(9.4) IEN: 300 | Wave: 3
 *   Owned FileMan Files: 8 (8 with live ^DD schemas, 893 total ^DD fields) | Primary File: #408.41 (^DGMT(408.41,)
 *   Mapped RPCs: 0 | MUMPS Routines: 4
 */
@Component(id = "vista-dgyg-300")
public class DGYG300Entity extends EventSourcedEntity<DGYG300Entity.State, DGYG300Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2:^DPT(", "408.21:^DGMT(408.21,", "408.31:^DGMT(408.31,", "408.32:^DG(408.32,", "408.33:^DG(408.33,", "408.41:^DGMT(408.41,", "408.42:^DG(408.42,", "43:^DG(43,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "408.41";
  public static final int DD_FILES_TYPED = 8;
  public static final int DD_FIELDS_TYPED = 893;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2", buildSchema_2());
    map.put("408.21", buildSchema_408_21());
    map.put("408.31", buildSchema_408_31());
    map.put("408.32", buildSchema_408_32());
    map.put("408.33", buildSchema_408_33());
    map.put("408.41", buildSchema_408_41());
    map.put("408.42", buildSchema_408_42());
    map.put("43", buildSchema_43());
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

  private static void addFields_408_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "YEAR", "year", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT RELATION", "patientRelation", "POINTER", "0", "2", "408.12", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "RETIREMENT AND PENSION", "retirementAndPension", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VA PENSION", "vaPension", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SOCIAL SECURITY (NOT SSI)", "socialSecurityNotSsi", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "U.S. CIVIL SERVICE", "uSCivilService", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "U.S. RAILROAD RETIREMENT", "uSRailroadRetirement", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "MILITARY RETIREMENT", "militaryRetirement", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "UNEMPLOYMENT COMPENSATION", "unemploymentCompensation", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "OTHER RETIREMENT", "otherRetirement", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TOTAL INCOME FROM EMPLOYMENT", "totalIncomeFromEmployment", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "INTEREST, DIVIDEND, OR ANNUITY", "interestDividendOrAnnuity", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "WORKERS COMP. OR BLACK LUNG", "workersCompOrBlackLung", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ALL OTHER INCOME", "allOtherIncome", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "COPIED DATA", "copiedData", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "SPOUSE VA DISABILITY/COMP", "spouseVaDisabilityComp", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "COURT MANDATED", "courtMandated", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "YEARS ESTIMATED TAXABLE INCOME", "yearsEstimatedTaxableIncome", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ADJUSTED MEDICAL EXPENSES", "adjustedMedicalExpenses", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "FUNERAL AND BURIAL EXPENSES", "funeralAndBurialExpenses", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "EDUCATIONAL EXPENSES", "educationalExpenses", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "RENT/MORTGAGE", "rentMortgage", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "UTILITIES", "utilities", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "CAR PAYMENT", "carPayment", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "FOOD", "food", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "COURT-ORDERED PAYMENTS", "courtOrderedPayments", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "INSURANCE", "insurance", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "TAXES", "taxes", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "TAXES (PROPERTY,PERSONAL)", "taxesPropertyPersonal", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "GROSS MEDICAL EXPENSES", "grossMedicalExpenses", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CASH, AMOUNTS IN BANK ACCOUNTS", "cashAmountsInBankAccounts", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "STOCKS AND BONDS", "stocksAndBonds", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "REAL PROPERTY", "realProperty", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "OTHER PROPERTY OR ASSETS", "otherPropertyOrAssets", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "DEBTS", "debts", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "RESIDENCE", "residence", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "OTHER RESIDENCES/LAND/FARM", "otherResidencesLandFarm", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "VEHICLE(S)", "vehicleS", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "OTHER LIQUID ASSETS", "otherLiquidAssets", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "*ANNUAL MEANS TEST", "annualMeansTest", "POINTER", "MT", "1", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "TOTAL SPOUSE INCOME", "totalSpouseIncome", "NUMBER", "TOT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "TOTAL SPOUSE NET WORTH", "totalSpouseNetWorth", "NUMBER", "TOT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "TOTAL CHILDREN INCOME", "totalChildrenIncome", "NUMBER", "TOT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "TOTAL CHILDREN NET WORTH", "totalChildrenNetWorth", "NUMBER", "TOT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "TOTAL VETERAN STOCKS, BONDS", "totalVeteranStocksBonds", "NUMBER", "TOT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ENTERED BY", "enteredBy", "POINTER", "USR", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "ENTERED ON", "enteredOn", "DATE_FM", "USR", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST EDITED BY", "lastEditedBy", "POINTER", "USR", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "LAST EDITED ON", "lastEditedOn", "DATE_FM", "USR", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_408_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_408_21_0(list);
    return new FileManDD.FileSchema("408.21", "INDIVIDUAL ANNUAL INCOME", "^DGMT(408.21,", List.copyOf(list));
  }

  private static void addFields_408_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF TEST", "dateOfTest", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".019", "TYPE OF TEST", "typeOfTest", "POINTER", "0", "19", "408.33", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "POINTER", "0", "3", "408.32", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INCOME", "income", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NET WORTH", "netWorth", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPLETED BY", "completedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME COMPLETED", "dateTimeCompleted", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CATEGORY CHANGED BY", "categoryChangedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE/TIME CATEGORY CHANGED", "dateTimeCategoryChanged", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ADJUDICATION DATE/TIME", "adjudicationDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "AGREED TO PAY DEDUCTIBLE", "agreedToPayDeductible", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "THRESHOLD A", "thresholdA", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "THRESHOLD B", "thresholdB", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DECLINES TO GIVE INCOME INFO", "declinesToGiveIncomeInfo", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "DEDUCTIBLE EXPENSES", "deductibleExpenses", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PREVIOUS YEARS THRESHOLD", "previousYearsThreshold", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".17", "NO LONGER REQUIRED DATE", "noLongerRequiredDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "TOTAL DEPENDENTS", "totalDependents", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "HARDSHIP?", "hardship", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "HARDSHIP REVIEW DATE", "hardshipReviewDate", "DATE_FM", "0", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".22", "APPROVED BY", "approvedBy", "POINTER", "0", "22", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "SOURCE OF INCOME TEST", "sourceOfIncomeTest", "POINTER", "0", "23", "408.34", List.of(), true));
    list.add(new FileManDD.FieldSpec(".24", "DATE VETERAN SIGNED TEST", "dateVeteranSignedTest", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "DATE IVM VERIFIED MT COMPLETED", "dateIvmVerifiedMtCompleted", "DATE_FM", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "REFUSED TO SIGN", "refusedToSign", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".27", "GMT THRESHOLD", "gmtThreshold", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "MEANS TEST SIGNED?", "meansTestSigned", "SET_OF_CODES", "0", "29", "", List.of("1:YES", "0:NO", "9:DELETED"), false));
    list.add(new FileManDD.FieldSpec("1", "BULLETIN DATE", "bulletinDate", "DATE_FM", "BUL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY INCOME TEST FOR YEAR?", "primaryIncomeTestForYear", "SET_OF_CODES", "PRIM", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("2.01", "HARDSHIP EFFECTIVE DATE", "hardshipEffectiveDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DATE/TIME TEST LAST EDITED", "dateTimeTestLastEdited", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "TEST-DETERMINED STATUS", "testDeterminedStatus", "POINTER", "2", "3", "408.32", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "SITE GRANTING HARDSHIP", "siteGrantingHardship", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "SITE CONDUCTING TEST", "siteConductingTest", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "LINKED RX COPAY/MEANS TEST", "linkedRxCopayMeansTest", "POINTER", "2", "6", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "REASON FOR EXEMPTION", "reasonForExemption", "POINTER", "2", "7", "714.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "LINKED LTC CO-PAY/MEANS TEST", "linkedLtcCoPayMeansTest", "POINTER", "2", "8", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "HARDSHIP REASON", "hardshipReason", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "1010EC FORM", "f2_1_1010ecForm", "SET_OF_CODES", "2", "10", "", List.of("1:DEC 2002"), false));
    list.add(new FileManDD.FieldSpec("2.11", "MEANS TEST VERSION", "meansTestVersion", "SET_OF_CODES", "2", "11", "", List.of("0:Before Feb 2005 Format", "1:Feb 2005"), false));
    list.add(new FileManDD.FieldSpec("2.12", "HARDSHIP EXPIRED", "hardshipExpired", "SET_OF_CODES", "2", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.13", "HARDSHIP EXPIRATION DATE", "hardshipExpirationDate", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INCOME DATA PURGED PER IRS/SSA", "incomeDataPurgedPerIrsSsa", "DATE_FM", "PURGE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BT FINANCIAL INDICATOR", "btFinancialIndicator", "SET_OF_CODES", "4", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("50", "COMMENT", "comment", "WORD_PROCESSING", "C", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(46);
    addFields_408_31_0(list);
    return new FileManDD.FileSchema("408.31", "ANNUAL MEANS TEST", "^DGMT(408.31,", List.copyOf(list));
  }

  private static void addFields_408_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".019", "TYPE OF TEST", "typeOfTest", "POINTER", "0", "19", "408.33", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "3", "", List.of("D:DISCRETIONARY", "M:MANDATORY", "N:NOT APPLICABLE"), true));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MESSAGE", "message", "STRING", "MSG", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_408_32_0(list);
    return new FileManDD.FileSchema("408.32", "MEANS TEST STATUS", "^DG(408.32,", List.copyOf(list));
  }

  private static void addFields_408_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_408_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_408_33_0(list);
    return new FileManDD.FileSchema("408.33", "TYPE OF TEST", "^DG(408.33,", List.copyOf(list));
  }

  private static void addFields_408_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF CHANGE", "dateOfChange", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".019", "TYPE OF TEST", "typeOfTest", "POINTER", "0", "19", "408.33", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF CHANGE", "typeOfChange", "POINTER", "0", "2", "408.42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MEANS TEST", "meansTest", "POINTER", "0", "3", "408.31", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "OLD VALUE", "oldValue", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "NEW VALUE", "newValue", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EDITED BY", "editedBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "OLD SOURCE OF INCOME TEST", "oldSourceOfIncomeTest", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NEW SOURCE OF INCOME TEST", "newSourceOfIncomeTest", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "INCOME PERSON", "incomePerson", "POINTER", "0", "10", "408.13", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_408_41_0(list);
    return new FileManDD.FileSchema("408.41", "MEANS TEST CHANGES", "^DGMT(408.41,", List.copyOf(list));
  }

  private static void addFields_408_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_408_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_408_42_0(list);
    return new FileManDD.FileSchema("408.42", "MEANS TEST CHANGES TYPE", "^DG(408.42,", List.copyOf(list));
  }

  private static void addFields_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEMODIALYSIS WARD", "hemodialysisWard", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM TIMEOUT", "systemTimeout", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS TO MAINTAIN G&L CORR", "daysToMaintainGLCorr", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FOR LATE DISPOSITION", "timeForLateDisposition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPPLEMENTAL 10/10", "supplemental1010", "SET_OF_CODES", "0", "8", "", List.of("1:DO NOT PRINT WITH 10 10", "0:PRINT WITH 10 10"), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT DRUG PROFILES WITH 10-10", "printDrugProfilesWith1010", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT PTF MESSAGE PRINTER", "defaultPtfMessagePrinter", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "PRINT PTF MESSAGES?", "printPtfMessages", "SET_OF_CODES", "0", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.6", "AUTOMATIC PTF MESSAGES?", "automaticPtfMessages", "SET_OF_CODES", "0", "40", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLIEST DATE FOR G&L", "earliestDateForGL", "DATE_FM", "GL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIDIVISION MED CENTER?", "multidivisionMedCenter", "SET_OF_CODES", "GL", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL CENTER NAME", "medicalCenterName", "POINTER", "GL", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "AFFILIATED", "affiliated", "SET_OF_CODES", "GL", "4", "", List.of("0:NO", "1:YES", "2:INTERMEDIATE"), true));
    list.add(new FileManDD.FieldSpec("14", "*HONEYWELL SITE", "honeywellSite", "SET_OF_CODES", "H", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "NURSING HOME WARDS?", "nursingHomeWards", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DOMICILIARY WARDS?", "domiciliaryWards", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "USE HINQ INQUIRY?", "useHinqInquiry", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "EMBOSSERS ON-LINE", "embossersOnLine", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "USE CLOSEST PRINTER", "useClosestPrinter", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT CODE SHEET PRINTER", "defaultCodeSheetPrinter", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "VIEW CHECK OUT INFO DEFAULT", "viewCheckOutInfoDefault", "SET_OF_CODES", "0", "32", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("33", "DAYS TO MAINTAIN SENSITIVITY", "daysToMaintainSensitivity", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SHOW STATUS SCREEN", "showStatusScreen", "SET_OF_CODES", "0", "34", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("37", "CONSISTENCY CHECKER ON?", "consistencyCheckerOn", "SET_OF_CODES", "0", "37", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ABBREVIATED PATIENT INQUIRY?", "abbreviatedPatientInquiry", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "ASK DEVICE IN REGISTRATION", "askDeviceInRegistration", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "RUN CO-PAY SOFTWARE?", "runCoPaySoftware", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT HEALTH SUMMARY?", "printHealthSummary", "SET_OF_CODES", "0", "42", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "DEFAULT HEALTH SUMMARY", "defaultHealthSummary", "POINTER", "0", "43", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "CHOICE OF DRUG PROFILE TYPE?", "choiceOfDrugProfileType", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT TYPE OF DRUG PROFILE", "defaultTypeOfDrugProfile", "SET_OF_CODES", "0", "45", "", List.of("A:ACTION", "I:INFORMATIONAL"), false));
    list.add(new FileManDD.FieldSpec("46", "DAYS TO UPDATE MEDICAID", "daysToUpdateMedicaid", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRINT ENCOUNTER FORM AT REG.", "printEncounterFormAtReg", "SET_OF_CODES", "0", "47", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "DEFAULT EF PRINTER", "defaultEfPrinter", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "G&L STARTED", "gLStarted", "DATE_FM", "GLS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECALC STARTED", "recalcStarted", "DATE_FM", "GLS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RECALC UP TO", "recalcUpTo", "DATE_FM", "GLS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ZTSK(RECALC)", "ztskRecalc", "NUMBER", "GLS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SCHEDULED(RECALC)", "scheduledRecalc", "DATE_FM", "GLS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CPU(RECALC)", "cpuRecalc", "STRING", "GLS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTO RECALC LAST STARTED", "autoRecalcLastStarted", "DATE_FM", "GLS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CPU(AUTO RECALC)", "cpuAutoRecalc", "STRING", "GLS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTO RECALC FINISHED", "autoRecalcFinished", "DATE_FM", "GLS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTO RECALC BACK TO", "autoRecalcBackTo", "DATE_FM", "GLS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "G&L LAST RUN", "gLLastRun", "DATE_FM", "GLS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REGISTRATION TEMPLATE (LOCAL)", "registrationTemplateLocal", "POINTER", "0", "35", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "USE HIGH INTENSITY ON SCREENS?", "useHighIntensityOnScreens", "SET_OF_CODES", "0", "36", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "EXCLUDE WHICH TERMINAL TYPES?", "excludeWhichTerminalTypes", "MULTIPLE", "TERM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONSISTENCY PURGE STARTED", "consistencyPurgeStarted", "DATE_FM", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONSISTENCY PURGE LAST RAN", "consistencyPurgeLastRan", "DATE_FM", "CON", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONSISTENCY REBUILD STARTED", "consistencyRebuildStarted", "DATE_FM", "CON", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONSISTENCY REBUILD LAST RAN", "consistencyRebuildLastRan", "DATE_FM", "CON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONSISTENCY UPDATE STARTED", "consistencyUpdateStarted", "DATE_FM", "CON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CONSISTENCY UPDATE LAST RAN", "consistencyUpdateLastRan", "DATE_FM", "CON", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OVERDUE ABSENCE SEARCH DATE", "overdueAbsenceSearchDate", "DATE_FM", "CON", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "PROVIDER CONVERSION", "providerConversion", "MULTIPLE", "PCON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PROVIDER CONVERSION LOG", "providerConversionLog", "WORD_PROCESSING", "PCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SUSPENSE FILE PENDING", "suspenseFilePending", "SET_OF_CODES", "HQ", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "AUTO-REQUEUE OF PROCESSING", "autoRequeueOfProcessing", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("108", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*TARGET ROUTING SYMBOL", "targetRoutingSymbol", "SET_OF_CODES", "HQ", "10", "", List.of("TGE:TGE (Philly)", "TGC:TGC (Hines)", "TGW:TGW (Austin)"), false));
    list.add(new FileManDD.FieldSpec("111", "MAILMAN INTERFACE", "mailmanInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "14", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("140", "VADATS CODE", "vadatsCode", "MULTIPLE", "HQVD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "HINQ NOMAIL GROUP", "hinqNomailGroup", "POINTER", "HQNMG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "SCLR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "SCHEDULING ARCHIVE DATE", "schedulingArchiveDate", "MULTIPLE", "SDAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "APPT SEARCH THRESHOLD", "apptSearchThreshold", "NUMBER", "SCLR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "PATIENT OR CLINIC", "patientOrClinic", "POINTER", "SCLR", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "APPT. UPDATE MAIL GROUP", "apptUpdateMailGroup", "POINTER", "SCLR", "15", "3.8", List.of(), false));
  }

  private static void addFields_43_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("216", "NPCDB MAIL GROUP", "npcdbMailGroup", "POINTER", "SCLR", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "LATE ACTIVITY MAIL GROUP", "lateActivityMailGroup", "POINTER", "SCLR", "17", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE CHECK OUT REQUIRED", "dateCheckOutRequired", "DATE_FM", "SCLR", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("224", "ALLOW UP-ARROW OUT OF CLASS.", "allowUpArrowOutOfClass", "SET_OF_CODES", "SCLR", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("226", "API ERRORS MAIL GROUP", "apiErrorsMailGroup", "POINTER", "SCLR", "26", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "API NOTIFICATIONS TO PROCESS", "apiNotificationsToProcess", "SET_OF_CODES", "SCLR", "27", "", List.of("E:ERRORS ONLY", "WE:WARNINGS & ERRORS", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("250", "MEANS TEST DATA", "meansTestData", "MULTIPLE", "MT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "*CARE COSTS", "careCosts", "MULTIPLE", "MT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.701", "CURRENT PIVOT ENTRY", "currentPivotEntry", "NUMBER", "HL7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("391.7012", "SEND PIMS HL7 V2.2 MESSAGES", "sendPimsHl7V22Messages", "SET_OF_CODES", "HL7", "2", "", List.of("1:SEND", "0:STOP"), false));
    list.add(new FileManDD.FieldSpec("391.7013", "SEND PIMS HL7 V2.3 MESSAGES", "sendPimsHl7V23Messages", "SET_OF_CODES", "HL7", "3", "", List.of("1:SEND", "0:STOP", "2:SUSPEND"), false));
    list.add(new FileManDD.FieldSpec("391.7014", "CREATE MFU FOR RAI MDS", "createMfuForRaiMds", "SET_OF_CODES", "HL7", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("391.702", "PIVOT FILE DAYS TO RETAIN", "pivotFileDaysToRetain", "NUMBER", "HL7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.705", "RAI INTEGRATED SITE", "raiIntegratedSite", "SET_OF_CODES", "HL7", "5", "", List.of("0:NOT INTEGRATED", "1:INTEGRATED, SINGLE DB", "2:INTEGRATED, MULTIPLE DB"), false));
    list.add(new FileManDD.FieldSpec("401", "IRT BACKGROUND JOB LAST RUN", "irtBackgroundJobLastRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "DEATH GROUP", "deathGroup", "POINTER", "NOT", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "NEW PATIENT GROUP", "newPatientGroup", "POINTER", "NOT", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "NAME CHANGE GROUP", "nameChangeGroup", "POINTER", "NOT", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SSN CHANGE GROUP", "ssnChangeGroup", "POINTER", "NOT", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "UNVERIFIED ADMIT GROUP", "unverifiedAdmitGroup", "POINTER", "NOT", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "INCONSISTENCY EDIT GROUP", "inconsistencyEditGroup", "POINTER", "NOT", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "NON-VETERAN ADMIT GROUP", "nonVeteranAdmitGroup", "POINTER", "NOT", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "OVERDUE ABSENCES GROUP", "overdueAbsencesGroup", "POINTER", "NOT", "8", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "PATIENT DELETED GROUP", "patientDeletedGroup", "POINTER", "NOT", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "SENSITIVE REC ACCESSED GROUP", "sensitiveRecAccessedGroup", "POINTER", "NOT", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "SENSITIVITY REMOVED GROUP", "sensitivityRemovedGroup", "POINTER", "NOT", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "AUTO RECALC GROUP", "autoRecalcGroup", "POINTER", "NOT", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "MEANS TEST REQUIRED GROUP", "meansTestRequiredGroup", "POINTER", "NOT", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "IRT SHORT FORM LIST GROUP", "irtShortFormListGroup", "POINTER", "NOT", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "AMIS 420 STARTED", "amis420Started", "DATE_FM", "AMIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "AMIS 420 LAST COMPLETED", "amis420LastCompleted", "DATE_FM", "AMIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "AMIS 420 TASK NUMBER", "amis420TaskNumber", "NUMBER", "AMIS", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("603", "AMIS 420 STARTED BY", "amis420StartedBy", "POINTER", "AMIS", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("604", "AMIS 420 RUNNING", "amis420Running", "SET_OF_CODES", "AMIS", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("605", "PERIOD CHECKED", "periodChecked", "STRING", "AMIS", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "RUG BACKGROUND JOB LAST RUN", "rugBackgroundJobLastRun", "DATE_FM", "RUG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "RUG17 CONVERSION DATE", "rug17ConversionDate", "DATE_FM", "RUG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "BT CERTIFYING OFFICIAL", "btCertifyingOfficial", "POINTER", "BT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "BT OTHER EXPENSES ASKED", "btOtherExpensesAsked", "SET_OF_CODES", "BT", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("722", "USE TEMPORARY ADDRESS", "useTemporaryAddress", "SET_OF_CODES", "BT", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("723", "COREFLS ACTIVE", "coreflsActive", "SET_OF_CODES", "BT", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "ROUTINE", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*NAME OF UB82 SIGNER", "nameOfUb82Signer", "STRING", "UB82", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "*TITLE OF UB82 SIGNER", "titleOfUb82Signer", "STRING", "UB82", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "UB82", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("903", "*REMARK TO APPEAR ON EACH UB82", "remarkToAppearOnEachUb82", "STRING", "UB82", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "*FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "UB82", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("905", "*BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "UB82", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("906", "*UB82 CANCELLATION MAILGROUP", "ub82CancellationMailgroup", "POINTER", "UB82", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "*BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "UB82", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("908", "*UB82 DISAPPROVED MAILGROUP", "ub82DisapprovedMailgroup", "POINTER", "UB82", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "*PRINT '001' FOR TOTAL CHARGES", "print001ForTotalCharges", "SET_OF_CODES", "UB82", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("910", "*CAN INITIATOR REVIEW?", "canInitiatorReview", "SET_OF_CODES", "UB82", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("911", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "UB82-1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("912", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "UB82-1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "UB82-1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "UB82-1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("915", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "UB82-1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "UB82-1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("917", "*UB-82 INITIALIZATION NUMBER", "ub82InitializationNumber", "STRING", "UB82", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("918", "*UB-82 BILL NUMBER ASSIGNMENT", "ub82BillNumberAssignment", "STRING", "UB82", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "*MAS SERVICE POINTER", "masServicePointer", "POINTER", "UB82", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("920", "*CANCELLATION REMARK FOR FISCA", "cancellationRemarkForFisca", "STRING", "UB82-1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("921", "*CAN CLERK ENTER NON-PTF CODES", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "UB82", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("922", "*ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "UB82", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("923", "*USE OP CPT SCREEN", "useOpCptScreen", "SET_OF_CODES", "UB82", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("926", "*LAST MEANS TEST CONVERTED", "lastMeansTestConverted", "NUMBER", "MTC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("927", "*DATE MT CONVERSION STARTED", "dateMtConversionStarted", "DATE_FM", "MTC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("928", "*DATE MT CONVERSION COMPLETED", "dateMtConversionCompleted", "DATE_FM", "MTC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "VERSION", "version", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.01", "G&L INITIALIZATION DATE", "gLInitializationDate", "DATE_FM", "G", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.02", "SSN FORMAT", "ssnFormat", "SET_OF_CODES", "G", "2", "", List.of("1:WHOLE SSN", "6:LAST FOUR"), true));
    list.add(new FileManDD.FieldSpec("1000.03", "MEANS TEST DISPLAY", "meansTestDisplay", "SET_OF_CODES", "G", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.04", "PATIENT'S TREATING SPECIALTY", "patientSTreatingSpecialty", "SET_OF_CODES", "G", "4", "", List.of("1:SHOW", "0:DON'T SHOW"), true));
    list.add(new FileManDD.FieldSpec("1000.05", "TWO/THREE COLUMN DISPLAY", "twoThreeColumnDisplay", "SET_OF_CODES", "G", "5", "", List.of("2:TWO", "3:THREE"), true));
    list.add(new FileManDD.FieldSpec("1000.06", "SHOW NON-MOVEMENTS ON G&L", "showNonMovementsOnGL", "SET_OF_CODES", "G", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.07", "RECALCULATE FROM", "recalculateFrom", "DATE_FM", "G", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.08", "COUNT VIETNAM VETS REMAINING", "countVietnamVetsRemaining", "SET_OF_CODES", "G", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.09", "COUNT OVER 65'S REMAINING", "countOver65SRemaining", "SET_OF_CODES", "G", "9", "", List.of("1:YES", "0:NO"), true));
  }

  private static void addFields_43_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1000.1", "DEFAULT TREATING SPECIALTY", "defaultTreatingSpecialty", "POINTER", "G", "10", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.11", "TSR INITIALIZATION DATE", "tsrInitializationDate", "DATE_FM", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "PRE-REGISTRATION SORT", "preRegistrationSort", "SET_OF_CODES", "DGPRE", "1", "", List.of("P:PATIENT NAME", "S:MEDICAL SERVICE"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "DAYS BETWEEN CALLS", "daysBetweenCalls", "NUMBER", "DGPRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "BACKGROUND JOB FUNCTION", "backgroundJobFunction", "SET_OF_CODES", "DGPRE", "3", "", List.of("D:DELETE ALL ENTRIES", "P:DELETE CALLED PATIENTS", "DA:DELETE ENTRIES AND ADD NEW", "PA:DELETE CALLED PATIENTS AND ADD NEW", "AO:ADD NEW ENTRIES ONLY", "N:NOTHING"), false));
    list.add(new FileManDD.FieldSpec("1100.04", "DAYS TO MAINTAIN LOG", "daysToMaintainLog", "NUMBER", "DGPRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "DAYS TO PULL APPOINTMENT", "daysToPullAppointment", "NUMBER", "DGPRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.06", "RUN FOR WEEKEND", "runForWeekend", "SET_OF_CODES", "DGPRE", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1100.07", "Enable My HealtheVet Prompts?", "enableMyHealthevetPrompts", "SET_OF_CODES", "DGPRE", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1110", "CLINIC EXCLUSION", "clinicExclusion", "MULTIPLE", "DGPREC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1120", "ELIGIBILITY EXCLUSION", "eligibilityExclusion", "MULTIPLE", "DGPREE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "INTEGRATED NAME", "integratedName", "STRING", "INTEG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RESTRICT PATIENT RECORD ACCESS", "restrictPatientRecordAccess", "SET_OF_CODES", "REC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1202", "PURPLE HEART SORT", "purpleHeartSort", "SET_OF_CODES", "PH", "1", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("1203", "NET WORTH CALCULATION", "netWorthCalculation", "SET_OF_CODES", "GMT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1205", "VFA START DATE", "vfaStartDate", "DATE_FM", "VFA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "AO STA EXP DATE", "aoStaExpDate", "DATE_FM", "ENR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "SWAC STA EXP DATE", "swacStaExpDate", "DATE_FM", "ENR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PROCESS MVI DOD UPDATE?", "processMviDodUpdate", "SET_OF_CODES", "MVI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1402", "BWN ACTIVE DATE", "bwnActiveDate", "DATE_FM", "BWN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "ENABLE REALTIME ADDRESS UPDATE", "enableRealtimeAddressUpdate", "SET_OF_CODES", "RTAU", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(181);
    addFields_43_0(list);
    addFields_43_1(list);
    addFields_43_2(list);
    return new FileManDD.FileSchema("43", "MAS PARAMETERS", "^DG(43,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(408.41) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateOfChange,
      String typeOfChange,
      String meansTest,
      String patient,
      String oldValue,
      String newValue,
      String editedBy,
      String oldSourceOfIncomeTest,
      String newSourceOfIncomeTest,
      String incomePerson,
      String typeOfTest,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "408.41",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (dateOfChange != null && !dateOfChange.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateOfChange);
      if (typeOfChange != null && !typeOfChange.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, typeOfChange);
      if (meansTest != null && !meansTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, meansTest);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, patient);
      if (oldValue != null && !oldValue.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, oldValue);
      if (newValue != null && !newValue.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, newValue);
      if (editedBy != null && !editedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, editedBy);
      if (oldSourceOfIncomeTest != null && !oldSourceOfIncomeTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, oldSourceOfIncomeTest);
      if (newSourceOfIncomeTest != null && !newSourceOfIncomeTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, newSourceOfIncomeTest);
      if (incomePerson != null && !incomePerson.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, incomePerson);
      if (typeOfTest != null && !typeOfTest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, typeOfTest);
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
      return new State(id, "DGYG", 300, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyg-300-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyg-300-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyg-300-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYG300Entity(EventSourcedEntityContext context) {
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

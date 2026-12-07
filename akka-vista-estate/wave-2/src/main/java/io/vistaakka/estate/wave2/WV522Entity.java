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
 *   Prefix: WV | Name: WOMEN'S HEALTH | ^DIC(9.4) IEN: 522 | Wave: 2
 *   Owned FileMan Files: 25 (25 with live ^DD schemas, 330 total ^DD fields) | Primary File: #790.404 (^WV(790.404,)
 *   Mapped RPCs: 8 | MUMPS Routines: 128
 */
@Component(id = "vista-wv-522")
public class WV522Entity extends EventSourcedEntity<WV522Entity.State, WV522Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("790:^WV(790,", "790.01:^WV(790.01,", "790.011:^WV(790.011,", "790.02:^WV(790.02,", "790.03:^WV(790.03,", "790.04:^WV(790.04,", "790.07:^WV(790.07,", "790.08:^WV(790.08,", "790.1:^WV(790.1,", "790.2:^WV(790.2,", "790.3:^WV(790.3,", "790.31:^WV(790.31,", "790.32:^WV(790.32,", "790.4:^WV(790.4,", "790.403:^WV(790.403,", "790.404:^WV(790.404,");
  public static final List<String> MAPPED_RPCS = List.of("WVRPCOR COVER", "WVRPCOR POSTREP", "WVRPCOR SAVEDATA", "WVRPCOR EIE", "WVRPCOR REASONS", "WVRPCOR SITES", "WVRPCOR CONSAVE", "WVRPCOR DETAIL");
  public static final String PRIMARY_FILE_NUM = "790.404";
  public static final int DD_FILES_TYPED = 25;
  public static final int DD_FIELDS_TYPED = 330;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("790", buildSchema_790());
    map.put("790.01", buildSchema_790_01());
    map.put("790.011", buildSchema_790_011());
    map.put("790.02", buildSchema_790_02());
    map.put("790.03", buildSchema_790_03());
    map.put("790.04", buildSchema_790_04());
    map.put("790.07", buildSchema_790_07());
    map.put("790.08", buildSchema_790_08());
    map.put("790.1", buildSchema_790_1());
    map.put("790.2", buildSchema_790_2());
    map.put("790.3", buildSchema_790_3());
    map.put("790.31", buildSchema_790_31());
    map.put("790.32", buildSchema_790_32());
    map.put("790.4", buildSchema_790_4());
    map.put("790.403", buildSchema_790_403());
    map.put("790.404", buildSchema_790_404());
    map.put("790.405", buildSchema_790_405());
    map.put("790.5", buildSchema_790_5());
    map.put("790.51", buildSchema_790_51());
    map.put("790.6", buildSchema_790_6());
    map.put("790.71", buildSchema_790_71());
    map.put("790.72", buildSchema_790_72());
    map.put("790.8", buildSchema_790_8());
    map.put("790.9", buildSchema_790_9());
    map.put("791", buildSchema_791());
    return Map.copyOf(map);
  }

  private static void addFields_790_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILING ADDRESS-STREET", "mailingAddressStreet", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAILING ADDRESS-CITY", "mailingAddressCity", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MAILING ADDRESS-STATE", "mailingAddressState", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAILING ADDRESS-ZIP", "mailingAddressZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SSN#", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CASE MANAGER", "caseManager", "POINTER", "0", "10", "790.01", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "CX TX NEED", "cxTxNeed", "POINTER", "0", "11", "790.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "CX TX NEED DUE DATE", "cxTxNeedDueDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DES DAUGHTER", "desDaughter", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".16", "PAP REGIMEN", "papRegimen", "POINTER", "0", "16", "790.03", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "PAP REGIMEN START DATE", "papRegimenStartDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "BR TX NEED", "brTxNeed", "POINTER", "0", "18", "790.51", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "BR TX NEED DUE DATE", "brTxNeedDueDate", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "DATE OF FIRST ENCOUNTER", "dateOfFirstEncounter", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "REFERRAL SOURCE", "referralSource", "POINTER", "0", "22", "790.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "FAMILY HX OF BR CA", "familyHxOfBrCa", "SET_OF_CODES", "0", "23", "", List.of("0:no family history", "1:2nd degree relative", "2:1st degree relative", "3:>1 1st degree relatives", "4:personal history", "9:unknown"), false));
    list.add(new FileManDD.FieldSpec(".24", "DATE INACTIVE", "dateInactive", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "BREAST TX FACILITY", "breastTxFacility", "POINTER", "0", "25", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "CERVICAL TX FACILITY", "cervicalTxFacility", "POINTER", "0", "26", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "CST", "cst", "SET_OF_CODES", "0", "28", "", List.of("Y:Yes", "N:No", "D:Declined to Answer", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec(".29", "MATERNITY CARE COORDINATOR", "maternityCareCoordinator", "POINTER", "0", "29", "790.011", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "NOTES", "notes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPOINTMENTS", "appointments", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPLETE ADDRESS", "completeAddress", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PREGNANCY STATUSES", "pregnancyStatuses", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LACTATION STATUSES", "lactationStatuses", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_790_0(list);
    return new FileManDD.FileSchema("790", "WV PATIENT", "^WV(790,", List.copyOf(list));
  }

  private static void addFields_790_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CASE MANAGER", "caseManager", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_01_0(list);
    return new FileManDD.FileSchema("790.01", "WV CASE MANAGER", "^WV(790.01,", List.copyOf(list));
  }

  private static void addFields_790_011_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_011() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_011_0(list);
    return new FileManDD.FileSchema("790.011", "WV MATERNITY CARE COORDINATOR", "^WV(790.011,", List.copyOf(list));
  }

  private static void addFields_790_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE/FACILITY NAME", "siteFacilityName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT CASE MANAGER", "defaultCaseManager", "POINTER", "0", "2", "790.01", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AUTOQUEUE NORMAL PAP LETTERS", "autoqueueNormalPapLetters", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "PAP RESULT NORMAL LETTER", "papResultNormalLetter", "POINTER", "0", "4", "790.404", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ASK CASE MANAGER", "askCaseManager", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "DEFAULT #DAYS TO PRINT LETTER", "defaultDaysToPrintLetter", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "AUTOQUEUE NORMAL MAM LETTERS", "autoqueueNormalMamLetters", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "MAM RESULT NORMAL LETTER", "mamResultNormalLetter", "POINTER", "0", "8", "790.404", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "IMPORT MAMS FROM RADIOLOGY", "importMamsFromRadiology", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "UPDATE RESULTS/DX", "updateResultsDx", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "UPDATE TREATMENT NEEDS", "updateTreatmentNeeds", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "AGENCY", "agency", "SET_OF_CODES", "0", "15", "", List.of("v:VA"), false));
    list.add(new FileManDD.FieldSpec(".23", "STATUS OF IMPORTED MAMMOGRAMS", "statusOfImportedMammograms", "SET_OF_CODES", "0", "23", "", List.of("o:OPEN", "c:CLOSED"), false));
    list.add(new FileManDD.FieldSpec(".24", "IMPORT TESTS FROM LAB", "importTestsFromLab", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".25", "INCLUDE ALL NON-VETERANS (RAD)", "includeAllNonVeteransRad", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "INCLUDE ALL NON-VETERANS (LAB)", "includeAllNonVeteransLab", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".27", "PRIMARY ELIGIBILITY CODE (RAD)", "primaryEligibilityCodeRad", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "PRIMARY ELIGIBILITY CODE (LAB)", "primaryEligibilityCodeLab", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PAP ACTIVE", "papActive", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.03", "PAP DEF DAYS DELINQ", "papDefDaysDelinq", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "COBX ACTIVE", "cobxActive", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2.03", "COBX DEF DAYS DELINQ", "cobxDefDaysDelinq", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "HYST ACTIVE", "hystActive", "SET_OF_CODES", "3", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3.03", "HYST DEF DAYS DELINQ", "hystDefDaysDelinq", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "CRYO ACTIVE", "cryoActive", "SET_OF_CODES", "4", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.03", "CRYO DEF DAYS DELINQ", "cryoDefDaysDelinq", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "ECBX ACTIVE", "ecbxActive", "SET_OF_CODES", "7", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7.03", "ECBX DEF DAYS DELINQ", "ecbxDefDaysDelinq", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "EMBX ACTIVE", "embxActive", "SET_OF_CODES", "8", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.03", "EMBX DEF DAYS DELINQ", "embxDefDaysDelinq", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "LEEP ACTIVE", "leepActive", "SET_OF_CODES", "17", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17.03", "LEEP DEF DAYS DELINQ", "leepDefDaysDelinq", "NUMBER", "17", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "ECC ACTIVE", "eccActive", "SET_OF_CODES", "18", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18.03", "ECC DEF DAYS DELINQ", "eccDefDaysDelinq", "NUMBER", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "CONE ACTIVE", "coneActive", "SET_OF_CODES", "19", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19.03", "CONE DEF DAYS DELINQ", "coneDefDaysDelinq", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "HCG ACTIVE", "hcgActive", "SET_OF_CODES", "20", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20.03", "HCG DEF DAYS DELINQ", "hcgDefDaysDelinq", "NUMBER", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.01", "STD ACTIVE", "stdActive", "SET_OF_CODES", "21", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("21.03", "STD DEF DAYS DELINQ", "stdDefDaysDelinq", "NUMBER", "21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.01", "LASA ACTIVE", "lasaActive", "SET_OF_CODES", "22", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("22.03", "LASA DEF DAYS DELINQ", "lasaDefDaysDelinq", "NUMBER", "22", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.01", "LASC ACTIVE", "lascActive", "SET_OF_CODES", "23", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("23.03", "LASC DEF DAYS DELINQ", "lascDefDaysDelinq", "NUMBER", "23", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.01", "GYNC ACTIVE", "gyncActive", "SET_OF_CODES", "24", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("24.03", "GYNC DEF DAYS DELINQ", "gyncDefDaysDelinq", "NUMBER", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.01", "MAMB ACTIVE", "mambActive", "SET_OF_CODES", "25", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25.03", "MAMB DEF DAYS DELINQ", "mambDefDaysDelinq", "NUMBER", "25", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.01", "MAMU ACTIVE", "mamuActive", "SET_OF_CODES", "26", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26.03", "MAMU DEF DAYS DELINQ", "mamuDefDaysDelinq", "NUMBER", "26", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.01", "CBE ACTIVE", "cbeActive", "SET_OF_CODES", "27", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("27.03", "CBE DEF DAYS DELINQ", "cbeDefDaysDelinq", "NUMBER", "27", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.01", "MAMS ACTIVE", "mamsActive", "SET_OF_CODES", "28", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("28.03", "MAMS DEF DAYS DELINQ", "mamsDefDaysDelinq", "NUMBER", "28", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.01", "GSCON ACTIVE", "gsconActive", "SET_OF_CODES", "29", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29.03", "GSCON DEF DAYS DELINQ", "gsconDefDaysDelinq", "NUMBER", "29", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "NDBX ACTIVE", "ndbxActive", "SET_OF_CODES", "30", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("30.03", "NDBX DEF DAYS DELINQ", "ndbxDefDaysDelinq", "NUMBER", "30", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.01", "OPBX ACTIVE", "opbxActive", "SET_OF_CODES", "31", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31.03", "OPBX DEF DAYS DELINQ", "opbxDefDaysDelinq", "NUMBER", "31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.01", "LMPY ACTIVE", "lmpyActive", "SET_OF_CODES", "32", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32.03", "LMPY DEF DAYS DELINQ", "lmpyDefDaysDelinq", "NUMBER", "32", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.01", "MAST ACTIVE", "mastActive", "SET_OF_CODES", "33", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("33.03", "MAST DEF DAYS DELINQ", "mastDefDaysDelinq", "NUMBER", "33", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.01", "FNDL ACTIVE", "fndlActive", "SET_OF_CODES", "34", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("34.03", "FNDL DEF DAYS DELINQ", "fndlDefDaysDelinq", "NUMBER", "34", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.01", "STBX ACTIVE", "stbxActive", "SET_OF_CODES", "35", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35.03", "STBX DEF DAYS DELINQ", "stbxDefDaysDelinq", "NUMBER", "35", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.01", "CIMP ACTIVE", "cimpActive", "SET_OF_CODES", "37", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("37.03", "CIMP DEF DAYS DELINQ", "cimpDefDaysDelinq", "NUMBER", "37", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.01", "BRUL ACTIVE", "brulActive", "SET_OF_CODES", "38", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("38.03", "BRUL DEF DAYS DELINQ", "brulDefDaysDelinq", "NUMBER", "38", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.01", "TUBE ACTIVE", "tubeActive", "SET_OF_CODES", "39", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39.03", "TUBE DEF DAYS DELINQ", "tubeDefDaysDelinq", "NUMBER", "39", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.01", "PELUS ACTIVE", "pelusActive", "SET_OF_CODES", "40", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40.03", "PELUS DEF DAYS DELINQ", "pelusDefDaysDelinq", "NUMBER", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.01", "VAGUS ACTIVE", "vagusActive", "SET_OF_CODES", "41", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41.03", "VAGUS DEF DAYS DELINQ", "vagusDefDaysDelinq", "NUMBER", "41", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42.01", "BREAST MRI ACTIVE", "breastMriActive", "SET_OF_CODES", "42", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42.03", "BREAST MRI DAYS DELINQ", "breastMriDaysDelinq", "NUMBER", "42", "3", "", List.of(), false));
  }

  private static void addFields_790_02_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("43", "ENTERED IN ERROR REASONS", "enteredInErrorReasons", "MULTIPLE", "43", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44.01", "TIU ANCILLARY DATA MESSAGE", "tiuAncillaryDataMessage", "STRING", "44", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.01", "BR TOMO BILAT ACTIVE", "brTomoBilatActive", "SET_OF_CODES", "45", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45.03", "BR TOMO BILAT DELINQ", "brTomoBilatDelinq", "NUMBER", "45", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.01", "BR TOMO SCR ACTIVE", "brTomoScrActive", "SET_OF_CODES", "46", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("46.03", "BR TOMO SCR DAYS DELINQ", "brTomoScrDaysDelinq", "NUMBER", "46", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.01", "BR TOMO UNILAT ACTIVE", "brTomoUnilatActive", "SET_OF_CODES", "47", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("47.03", "BR TOMO UNILAT DAYS DELINQ", "brTomoUnilatDaysDelinq", "NUMBER", "47", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(88);
    addFields_790_02_0(list);
    addFields_790_02_1(list);
    return new FileManDD.FileSchema("790.02", "WV SITE PARAMETER", "^WV(790.02,", List.copyOf(list));
  }

  private static void addFields_790_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAP REGIMEN", "papRegimen", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SELECTION#", "selection", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_03_0(list);
    return new FileManDD.FileSchema("790.03", "WV PAP REGIMEN", "^WV(790.03,", List.copyOf(list));
  }

  private static void addFields_790_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BEGIN DATE", "beginDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "790", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PAP REGIMEN", "papRegimen", "POINTER", "0", "3", "790.03", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_790_04_0(list);
    return new FileManDD.FileSchema("790.04", "WV PAP REGIMEN LOG", "^WV(790.04,", List.copyOf(list));
  }

  private static void addFields_790_07_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("2", "UPPERCASE REFERRAL SOURCE", "uppercaseReferralSource", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_07() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_790_07_0(list);
    return new FileManDD.FileSchema("790.07", "WV REFERRAL SOURCE", "^WV(790.07,", List.copyOf(list));
  }

  private static void addFields_790_08_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LAB ACCESSION#", "labAccession", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER", "provider", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HEALTH CARE FACILITY", "healthCareFacility", "POINTER", "0", "10", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "WARD/CLINIC/LOCATION", "wardClinicLocation", "POINTER", "0", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE OF PROCEDURE", "dateOfProcedure", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ENTERING USER", "enteringUser", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "DATE FIRST ENTERED", "dateFirstEntered", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34", "FACILITY WHERE ACESSIONED", "facilityWhereAcessioned", "POINTER", "0", "34", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.18", "LAB DATA FILE IEN", "labDataFileIen", "NUMBER", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.19", "LAB INVERSE DATE/TIME", "labInverseDateTime", "STRING", "0", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "LAB SUBSCRIPT", "labSubscript", "STRING", "0", "38", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_08() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_790_08_0(list);
    return new FileManDD.FileSchema("790.08", "WV LAB TESTS", "^WV(790.08,", List.copyOf(list));
  }

  private static void addFields_790_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESSION#", "accession", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "790", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PROCEDURE", "procedure", "POINTER", "0", "4", "790.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "RESULTS/DIAGNOSIS", "resultsDiagnosis", "POINTER", "0", "5", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SEC RESULT/DIAGNOSIS", "secResultDiagnosis", "POINTER", "0", "6", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PROVIDER", "provider", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HPV", "hpv", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "MAM UNILATERAL: LEFT OR RIGHT", "mamUnilateralLeftOrRight", "SET_OF_CODES", "0", "9", "", List.of("l:LEFT", "r:RIGHT"), false));
    list.add(new FileManDD.FieldSpec(".1", "HEALTH CARE FACILITY", "healthCareFacility", "POINTER", "0", "10", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "WARD/CLINIC/LOCATION", "wardClinicLocation", "POINTER", "0", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "DATE OF PROCEDURE", "dateOfProcedure", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COMPLETE BY (DATE)", "completeByDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "STATUS", "status", "SET_OF_CODES", "0", "14", "", List.of("o:OPEN", "c:CLOSED", "e:ENTER IN ERROR"), false));
    list.add(new FileManDD.FieldSpec(".15", "RADIOLOGY MAM CASE#", "radiologyMamCase", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PROCESSED Y/N?", "processedYN", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".18", "ENTERING USER", "enteringUser", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "DATE FIRST ENTERED", "dateFirstEntered", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "SATISFACTORY EXAM", "satisfactoryExam", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "T-ZONE SEEN ENTIRELY", "tZoneSeenEntirely", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".22", "LESION OUTSIDE CANAL", "lesionOutsideCanal", "SET_OF_CODES", "0", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".23", "MULTIFOCAL", "multifocal", "SET_OF_CODES", "0", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".24", "NUMBER OF QUADRANTS", "numberOfQuadrants", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".245", "QUADRANT LOCATIONS", "quadrantLocations", "STRING", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "ECC DYSPLASIA", "eccDysplasia", "SET_OF_CODES", "0", "25", "", List.of("y:YES", "n:NO", "nd:Not Done", "i:Insufficient Tissue"), false));
    list.add(new FileManDD.FieldSpec(".26", "ECTOCERVICAL BIOPSY", "ectocervicalBiopsy", "POINTER", "0", "26", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "MARGINS CLEAR", "marginsClear", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".28", "STD EVALUATION", "stdEvaluation", "POINTER", "0", "28", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "IMPRESSION", "impression", "POINTER", "0", "29", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "SCREENING PAP", "screeningPap", "POINTER", "0", "30", "790.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "STAGE AT FINAL DX", "stageAtFinalDx", "SET_OF_CODES", "0", "31", "", List.of("1:I", "2:II", "3:III", "4:IV", "5:S-Local", "6:S-Regional", "7:S-Distant", "8:Unknown"), false));
    list.add(new FileManDD.FieldSpec(".32", "DATE RESULTS RECEIVED", "dateResultsReceived", "DATE_FM", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33", "FINAL DX PAP/COLP", "finalDxPapColp", "POINTER", "0", "33", "790.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34", "FACILITY WHERE ACCESSIONED", "facilityWhereAccessioned", "POINTER", "0", "34", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".35", "RADIOLOGY CREDIT METHOD", "radiologyCreditMethod", "SET_OF_CODES", "0", "35", "", List.of("0:Regular Credit", "1:Interpretation Only", "2:No credit", "3:Technical Component Only"), false));
    list.add(new FileManDD.FieldSpec(".36", "OUTSIDE REPORT", "outsideReport", "SET_OF_CODES", "0", "36", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("1.01", "NOTES", "notes", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "LAB ACCESSION#", "labAccession", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.18", "LAB DATA FILE IEN", "labDataFileIen", "NUMBER", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.19", "LAB INVERSE DATE/TIME", "labInverseDateTime", "STRING", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "LAB SUBSCRIPT", "labSubscript", "STRING", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "COMMENTS", "comments", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REPORTS", "reports", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROCEDURE ACTIONS", "procedureActions", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PREVIOUS DIAGNOSIS", "previousDiagnosis", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(44);
    addFields_790_1_0(list);
    return new FileManDD.FileSchema("790.1", "WV PROCEDURE", "^WV(790.1,", List.copyOf(list));
  }

  private static void addFields_790_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE TYPE", "procedureType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ASK COLPOSCOPY-TYPE RESULTS", "askColposcopyTypeResults", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "ACCESSION PREFIX", "accessionPrefix", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PACKAGE", "packageVal", "SET_OF_CODES", "0", "5", "", List.of("R:RADIOLOGY/NM"), false));
    list.add(new FileManDD.FieldSpec(".06", "LAST ACCESSION#", "lastAccession", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CPT CODE", "cptCode", "POINTER", "0", "8", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ICD CODE", "icdCode", "POINTER", "0", "9", "80.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ASK MARGINS CLEAR? QUESTION", "askMarginsClearQuestion", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SYNONYM1", "synonym1", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "SYNONYM2", "synonym2", "STRING", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MORPHOLOGY SNOMED CODE", "morphologySnomedCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOPOGRAPHY SNOMED CODE", "topographySnomedCode", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REMINDER TERM", "reminderTerm", "POINTER", "3", "1", "811.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_790_2_0(list);
    return new FileManDD.FileSchema("790.2", "WV PROCEDURE TYPE", "^WV(790.2,", List.copyOf(list));
  }

  private static void addFields_790_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFUSAL DATE", "refusalDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "790", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "3", "790.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "REASON", "reason", "SET_OF_CODES", "0", "4", "", List.of("1:TREATED ELSEWHERE", "2:NO REASON", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("4", "COMMENTS", "comments", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_790_3_0(list);
    return new FileManDD.FileSchema("790.3", "WV REFUSALS", "^WV(790.3,", List.copyOf(list));
  }

  private static void addFields_790_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESULTS/DIAGNOSIS", "resultsDiagnosis", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRIORITY", "priority", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ASSOCIATED PROCEDURE-3", "associatedProcedure3", "POINTER", "0", "3", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED PROCEDURE-4", "associatedProcedure4", "POINTER", "0", "4", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ASSOCIATED PROCEDURE-5", "associatedProcedure5", "POINTER", "0", "5", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ASSOCIATED PROCEDURE-6", "associatedProcedure6", "POINTER", "0", "6", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ASSOCIATED PROCEDURE-7", "associatedProcedure7", "POINTER", "0", "7", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ASSOCIATED PROCEDURE-8", "associatedProcedure8", "POINTER", "0", "8", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ASSOCIATED PROCEDURE-9", "associatedProcedure9", "POINTER", "0", "9", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ASSOCIATED PROCEDURE-10", "associatedProcedure10", "POINTER", "0", "10", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ASSOCIATED PROCEDURE-11", "associatedProcedure11", "POINTER", "0", "11", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ASSOCIATED PROCEDURE-12", "associatedProcedure12", "POINTER", "0", "12", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "ASSOCIATED PROCEDURE-13", "associatedProcedure13", "POINTER", "0", "13", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ASSOCIATED PROCEDURE-14", "associatedProcedure14", "POINTER", "0", "14", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ASSOCIATED PROCEDURE-15", "associatedProcedure15", "POINTER", "0", "15", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "ASSOCIATED PROCEDURE-16", "associatedProcedure16", "POINTER", "0", "16", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ASSOCIATED PROCEDURE-17", "associatedProcedure17", "POINTER", "0", "17", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ASSOCIATED PROCEDURE-18", "associatedProcedure18", "POINTER", "0", "18", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "ASSOCIATED PROCEDURE-19", "associatedProcedure19", "POINTER", "0", "19", "790.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "ASSOC WITH ALL PROCEDURES", "assocWithAllProcedures", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "NORMAL/ABNORMAL", "normalAbnormal", "SET_OF_CODES", "0", "21", "", List.of("0:NORMAL", "1:ABNORMAL", "2:NO RESULT"), true));
    list.add(new FileManDD.FieldSpec(".22", "INCLUDES HPV", "includesHpv", "SET_OF_CODES", "0", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".23", "EXCLUDE FROM REGULAR OUTPUTS", "excludeFromRegularOutputs", "SET_OF_CODES", "0", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".3", "SYNONYM1", "synonym1", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "SYNONYM2", "synonym2", "STRING", "0", "31", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_790_31_0(list);
    return new FileManDD.FileSchema("790.31", "WV RESULTS/DIAGNOSIS", "^WV(790.31,", List.copyOf(list));
  }

  private static void addFields_790_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WOMEN'S HEALTH DX", "womenSHealthDx", "POINTER", "0", "1", "790.31", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RADIOLOGY DIAGNOSTIC CODE", "radiologyDiagnosticCode", "POINTER", "0", "2", "78.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_32_0(list);
    return new FileManDD.FileSchema("790.32", "WV DIAGNOSTIC CODE TRANSLATION", "^WV(790.32,", List.copyOf(list));
  }

  private static void addFields_790_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "790", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE NOTIFICATION OPENED", "dateNotificationOpened", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE OF NOTIFICATION", "typeOfNotification", "POINTER", "0", "3", "790.403", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PURPOSE OF NOTIFICATION", "purposeOfNotification", "POINTER", "0", "4", "790.404", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OUTCOME", "outcome", "POINTER", "0", "5", "790.405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ACCESSION#", "accession", "POINTER", "0", "6", "790.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY", "facility", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DATE NOTIFICATION CLOSED", "dateNotificationClosed", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PT EDUCATION", "ptEducation", "SET_OF_CODES", "0", "9", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE LETTER PRINTED", "dateLetterPrinted", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PRINT DATE", "printDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "COMPLETE BY (DATE)", "completeByDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "STATUS", "status", "SET_OF_CODES", "0", "14", "", List.of("o:OPEN", "c:CLOSED", "e:ENTER IN ERROR"), false));
    list.add(new FileManDD.FieldSpec("1", "WHO CONTACTED", "whoContacted", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CONTACTED DATE", "contactedDate", "DATE_FM", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_790_4_0(list);
    return new FileManDD.FileSchema("790.4", "WV NOTIFICATION", "^WV(790.4,", List.copyOf(list));
  }

  private static void addFields_790_403_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINTABLE (EG.,LETTER)", "printableEgLetter", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_403() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_790_403_0(list);
    return new FileManDD.FileSchema("790.403", "WV NOTIFICATION TYPE", "^WV(790.403,", List.copyOf(list));
  }

  private static void addFields_790_404_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NOTIFICATION PURPOSE", "notificationPurpose", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRIORITY", "priority", "SET_OF_CODES", "0", "2", "", List.of("1:URGENT", "2:ASAP", "3:ROUTINE"), true));
    list.add(new FileManDD.FieldSpec(".03", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "ASSOCIATE WITH BR/CX TX", "associateWithBrCxTx", "SET_OF_CODES", "0", "5", "", List.of("BR:BREAST TX", "CX:CERVICAL TX"), false));
    list.add(new FileManDD.FieldSpec(".06", "RESULT OR REMINDER LETTER", "resultOrReminderLetter", "SET_OF_CODES", "0", "6", "", List.of("1:RESULT", "0:REMINDER"), false));
    list.add(new FileManDD.FieldSpec(".07", "BR TX NEED", "brTxNeed", "POINTER", "0", "7", "790.51", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BR TX DUE DATE", "brTxDueDate", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "CX TX NEED", "cxTxNeed", "POINTER", "0", "9", "790.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CX TX DUE DATE", "cxTxDueDate", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "LETTER TEXT", "letterText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_404() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_790_404_0(list);
    return new FileManDD.FileSchema("790.404", "WV NOTIFICATION PURPOSE", "^WV(790.404,", List.copyOf(list));
  }

  private static void addFields_790_405_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OUTCOME", "outcome", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_790_405() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_405_0(list);
    return new FileManDD.FileSchema("790.405", "WV NOTIFICATION OUTCOME", "^WV(790.405,", List.copyOf(list));
  }

  private static void addFields_790_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CERVICAL TX NEED", "cervicalTxNeed", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_790_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_790_5_0(list);
    return new FileManDD.FileSchema("790.5", "WV CERVICAL TX NEED", "^WV(790.5,", List.copyOf(list));
  }

  private static void addFields_790_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BREAST TX NEED", "breastTxNeed", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_790_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_790_51_0(list);
    return new FileManDD.FileSchema("790.51", "WV BREAST TX NEED", "^WV(790.51,", List.copyOf(list));
  }

  private static void addFields_790_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LETTER", "letter", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "LETTER TEXT", "letterText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_790_6_0(list);
    return new FileManDD.FileSchema("790.6", "WV LETTER", "^WV(790.6,", List.copyOf(list));
  }

  private static void addFields_790_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF SNAPSHOT", "dateOfSnapshot", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "Facility", "facility", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "Total Women in Register", "totalWomenInRegister", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "Women Who Are Pregnant", "womenWhoArePregnant", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "Women Who Are DES Daughters", "womenWhoAreDesDaughters", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PAP Needs Not Spec'd/Dated", "papNeedsNotSpecDDated", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PAP Needs Spec'd & Past Due", "papNeedsSpecDPastDue", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAM Needs Not Spec'd/Dated", "mamNeedsNotSpecDDated", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "MAM Needs Spec'd & Past Due", "mamNeedsSpecDPastDue", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "Total Procedures Status OPEN", "totalProceduresStatusOpen", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "OPEN Procedures Past Due", "openProceduresPastDue", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "Total PAPS for the Year", "totalPapsForTheYear", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "Total MAMS for the Year", "totalMamsForTheYear", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "Total Notifications Stat OPEN", "totalNotificationsStatOpen", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "OPEN Notifications Past Due", "openNotificationsPastDue", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "Number of Letters Queued", "numberOfLettersQueued", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "Total CBEs for the Year", "totalCbesForTheYear", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "TYPE OF YEAR", "typeOfYear", "SET_OF_CODES", "0", "18", "", List.of("F:Fiscal Year", "C:Calendar Year"), false));
    list.add(new FileManDD.FieldSpec(".5", "Breast Ultrasounds", "breastUltrasounds", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".51", "Clinical Breast Exams", "clinicalBreastExams", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".52", "Colposcopy Impression (NO BX)", "colposcopyImpressionNoBx", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".53", "Colposcopy W/Biopsy", "colposcopyWBiopsy", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".54", "Cone Biopsy", "coneBiopsy", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".55", "Cryotherapy", "cryotherapy", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".56", "Ectocervical Biopsy", "ectocervicalBiopsy", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".57", "Endocervical Currettage", "endocervicalCurrettage", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".58", "Endometrial Biopsy", "endometrialBiopsy", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".59", "Fine Needle Aspiration", "fineNeedleAspiration", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "General Surgery Consult", "generalSurgeryConsult", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "Gyn Onc Consult", "gynOncConsult", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".62", "Hysterectomy", "hysterectomy", "NUMBER", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".63", "Laser Abilation", "laserAbilation", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".64", "Laser Cone", "laserCone", "NUMBER", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".65", "Leep", "leep", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".66", "Lumpectomy", "lumpectomy", "NUMBER", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".67", "Mammogram Dx Bilat", "mammogramDxBilat", "NUMBER", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".68", "Mammogram Dx Unilat", "mammogramDxUnilat", "NUMBER", "2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".69", "Mammogram Screening", "mammogramScreening", "NUMBER", "2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "Masectomy", "masectomy", "NUMBER", "2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".71", "Needle Biopsy", "needleBiopsy", "NUMBER", "2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".72", "Open Biopsy", "openBiopsy", "NUMBER", "2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".73", "Pap Smear", "papSmear", "NUMBER", "2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".74", "Pregnancy Test", "pregnancyTest", "NUMBER", "2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".75", "STD Evaluation", "stdEvaluation", "NUMBER", "2", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".76", "Stereotactic Biopsy", "stereotacticBiopsy", "NUMBER", "2", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".77", "Tubal Ligation", "tubalLigation", "NUMBER", "2", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".78", "Pelvic Ultrasound", "pelvicUltrasound", "NUMBER", "2", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".79", "Vaginal Ultrasound", "vaginalUltrasound", "NUMBER", "2", "30", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_790_71_0(list);
    return new FileManDD.FileSchema("790.71", "WV SNAPSHOT REPORTS", "^WV(790.71,", List.copyOf(list));
  }

  private static void addFields_790_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER", "user", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AGE RANGE FOR PROC STATS", "ageRangeForProcStats", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AGE RANGE FOR SCRN RATES", "ageRangeForScrnRates", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_790_72_0(list);
    return new FileManDD.FileSchema("790.72", "WV AGE RANGE DEFAULT", "^WV(790.72,", List.copyOf(list));
  }

  private static void addFields_790_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "790", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VISIT", "visit", "POINTER", "0", "2", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIU DOCUMENT", "tiuDocument", "POINTER", "0", "3", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOCATION OF DATA", "locationOfData", "SET_OF_CODES", "0", "4", "", List.of("4:PREGNANCY STATUSES", "5:LACTATION STATUSES"), false));
    list.add(new FileManDD.FieldSpec("10", "ACTIVITIES", "activities", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_790_8_0(list);
    return new FileManDD.FileSchema("790.8", "WV DATA NEEDING REVIEW", "^WV(790.8,", List.copyOf(list));
  }

  private static void addFields_790_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OCCURRED", "dateTimeOccurred", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS TYPE", "statusType", "SET_OF_CODES", "0", "3", "", List.of("P:PREGNANCY", "L:LACTATION"), false));
    list.add(new FileManDD.FieldSpec("4", "CODING SYSTEM", "codingSystem", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODE", "code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE OF INTEREST", "dateOfInterest", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_790_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_790_9_0(list);
    return new FileManDD.FileSchema("790.9", "WV PREGNANCY/LACTATION STATUS CONFLICT EVENTS", "^WV(790.9,", List.copyOf(list));
  }

  private static void addFields_791_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONTRACEPTIVE METHOD", "contraceptiveMethod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PREGNANCY RISK LEVEL", "pregnancyRiskLevel", "SET_OF_CODES", "0", "2", "", List.of("1:HIGH", "2:LOW"), false));
    list.add(new FileManDD.FieldSpec("10", "CODE TO DETERMINE RISK LEVEL", "codeToDetermineRiskLevel", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_791_0(list);
    return new FileManDD.FileSchema("791", "WV CONTRACEPTIVE METHODS", "^WV(791,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(790.404) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String notificationPurpose,
      String priority,
      String synonym,
      String active,
      String associateWithBrCxTx,
      String resultOrReminderLetter,
      String brTxNeed,
      String brTxDueDate,
      String cxTxNeed,
      String cxTxDueDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "790.404",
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
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (notificationPurpose != null && !notificationPurpose.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, notificationPurpose);
      if (priority != null && !priority.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, priority);
      if (synonym != null && !synonym.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, synonym);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, active);
      if (associateWithBrCxTx != null && !associateWithBrCxTx.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, associateWithBrCxTx);
      if (resultOrReminderLetter != null && !resultOrReminderLetter.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, resultOrReminderLetter);
      if (brTxNeed != null && !brTxNeed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, brTxNeed);
      if (brTxDueDate != null && !brTxDueDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, brTxDueDate);
      if (cxTxNeed != null && !cxTxNeed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, cxTxNeed);
      if (cxTxDueDate != null && !cxTxDueDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, cxTxDueDate);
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
      return new State(id, "WV", 522, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("wv-522-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("wv-522-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("wv-522-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public WV522Entity(EventSourcedEntityContext context) {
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

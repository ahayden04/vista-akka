package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: DG | Name: REGISTRATION | ^DIC(9.4) IEN: 114 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 158 (158 with live ^DD schemas, 1819 total ^DD fields)
 */
public final class DG114Schema {
  private DG114Schema() {}

  public static final String PRIMARY_FILE_NUM = "81";
  public static final int DD_FILES_TYPED = 158;
  public static final int DD_FIELDS_TYPED = 1819;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("10", buildSchema_10());
    map.put("10.99", buildSchema_10_99());
    map.put("11", buildSchema_11());
    map.put("11.99", buildSchema_11_99());
    map.put("12.11", buildSchema_12_11());
    map.put("12.12", buildSchema_12_12());
    map.put("13", buildSchema_13());
    map.put("13.99", buildSchema_13_99());
    map.put("21", buildSchema_21());
    map.put("22", buildSchema_22());
    map.put("23", buildSchema_23());
    map.put("25", buildSchema_25());
    map.put("25.11", buildSchema_25_11());
    map.put("26.11", buildSchema_26_11());
    map.put("26.12", buildSchema_26_12());
    map.put("26.13", buildSchema_26_13());
    map.put("26.14", buildSchema_26_14());
    map.put("26.15", buildSchema_26_15());
    map.put("26.16", buildSchema_26_16());
    map.put("26.17", buildSchema_26_17());
    map.put("26.18", buildSchema_26_18());
    map.put("26.19", buildSchema_26_19());
    map.put("26.21", buildSchema_26_21());
    map.put("26.22", buildSchema_26_22());
    map.put("27.11", buildSchema_27_11());
    map.put("27.12", buildSchema_27_12());
    map.put("27.14", buildSchema_27_14());
    map.put("27.15", buildSchema_27_15());
    map.put("27.16", buildSchema_27_16());
    map.put("27.17", buildSchema_27_17());
    map.put("27.18", buildSchema_27_18());
    map.put("28.11", buildSchema_28_11());
    map.put("29.11", buildSchema_29_11());
    map.put("30", buildSchema_30());
    map.put("33", buildSchema_33());
    map.put("33.1", buildSchema_33_1());
    map.put("33.3", buildSchema_33_3());
    map.put("35", buildSchema_35());
    map.put("35.1", buildSchema_35_1());
    map.put("35.2", buildSchema_35_2());
    map.put("36", buildSchema_36());
    map.put("37", buildSchema_37());
    map.put("38.1", buildSchema_38_1());
    map.put("38.5", buildSchema_38_5());
    map.put("38.6", buildSchema_38_6());
    map.put("389.9", buildSchema_389_9());
    map.put("39.1", buildSchema_39_1());
    map.put("39.2", buildSchema_39_2());
    map.put("39.3", buildSchema_39_3());
    map.put("390", buildSchema_390());
    map.put("390.01", buildSchema_390_01());
    map.put("390.02", buildSchema_390_02());
    map.put("390.03", buildSchema_390_03());
    map.put("390.04", buildSchema_390_04());
    map.put("391.1", buildSchema_391_1());
    map.put("391.23", buildSchema_391_23());
    map.put("391.31", buildSchema_391_31());
    map.put("391.91", buildSchema_391_91());
    map.put("391.919", buildSchema_391_919());
    map.put("391.92", buildSchema_391_92());
    map.put("391.98", buildSchema_391_98());
    map.put("391.984", buildSchema_391_984());
    map.put("391.99", buildSchema_391_99());
    map.put("392", buildSchema_392());
    map.put("392.1", buildSchema_392_1());
    map.put("392.2", buildSchema_392_2());
    map.put("392.3", buildSchema_392_3());
    map.put("392.4", buildSchema_392_4());
    map.put("393", buildSchema_393());
    map.put("393.1", buildSchema_393_1());
    map.put("393.2", buildSchema_393_2());
    map.put("393.3", buildSchema_393_3());
    map.put("393.41", buildSchema_393_41());
    map.put("40.8", buildSchema_40_8());
    map.put("405", buildSchema_405());
    map.put("405.1", buildSchema_405_1());
    map.put("405.2", buildSchema_405_2());
    map.put("405.3", buildSchema_405_3());
    map.put("405.4", buildSchema_405_4());
    map.put("405.5", buildSchema_405_5());
    map.put("405.6", buildSchema_405_6());
    map.put("406.41", buildSchema_406_41());
    map.put("407.7", buildSchema_407_7());
    map.put("408", buildSchema_408());
    map.put("408.11", buildSchema_408_11());
    map.put("408.12", buildSchema_408_12());
    map.put("408.13", buildSchema_408_13());
    map.put("408.21", buildSchema_408_21());
    map.put("408.22", buildSchema_408_22());
    map.put("408.31", buildSchema_408_31());
    map.put("408.32", buildSchema_408_32());
    map.put("408.33", buildSchema_408_33());
    map.put("408.41", buildSchema_408_41());
    map.put("408.42", buildSchema_408_42());
    map.put("408.43", buildSchema_408_43());
    map.put("41.1", buildSchema_41_1());
    map.put("41.2", buildSchema_41_2());
    map.put("41.41", buildSchema_41_41());
    map.put("41.42", buildSchema_41_42());
    map.put("41.43", buildSchema_41_43());
    map.put("41.9", buildSchema_41_9());
    map.put("42", buildSchema_42());
    map.put("42.4", buildSchema_42_4());
    map.put("42.5", buildSchema_42_5());
    map.put("42.55", buildSchema_42_55());
    map.put("42.6", buildSchema_42_6());
    map.put("42.7", buildSchema_42_7());
    map.put("42.8", buildSchema_42_8());
    map.put("43", buildSchema_43());
    map.put("43.1", buildSchema_43_1());
    map.put("43.11", buildSchema_43_11());
    map.put("43.4", buildSchema_43_4());
    map.put("43.5", buildSchema_43_5());
    map.put("43.61", buildSchema_43_61());
    map.put("43.7", buildSchema_43_7());
    map.put("45", buildSchema_45());
    map.put("45.1", buildSchema_45_1());
    map.put("45.2", buildSchema_45_2());
    map.put("45.3", buildSchema_45_3());
    map.put("45.4", buildSchema_45_4());
    map.put("45.5", buildSchema_45_5());
    map.put("45.6", buildSchema_45_6());
    map.put("45.61", buildSchema_45_61());
    map.put("45.62", buildSchema_45_62());
    map.put("45.64", buildSchema_45_64());
    map.put("45.7", buildSchema_45_7());
    map.put("45.81", buildSchema_45_81());
    map.put("45.82", buildSchema_45_82());
    map.put("45.83", buildSchema_45_83());
    map.put("45.84", buildSchema_45_84());
    map.put("45.85", buildSchema_45_85());
    map.put("45.86", buildSchema_45_86());
    map.put("45.87", buildSchema_45_87());
    map.put("45.88", buildSchema_45_88());
    map.put("45.89", buildSchema_45_89());
    map.put("45.9", buildSchema_45_9());
    map.put("45.91", buildSchema_45_91());
    map.put("46", buildSchema_46());
    map.put("46.1", buildSchema_46_1());
    map.put("46.11", buildSchema_46_11());
    map.put("46.12", buildSchema_46_12());
    map.put("46.13", buildSchema_46_13());
    map.put("46.14", buildSchema_46_14());
    map.put("46.3", buildSchema_46_3());
    map.put("46.4", buildSchema_46_4());
    map.put("46.5", buildSchema_46_5());
    map.put("47", buildSchema_47());
    map.put("47.75", buildSchema_47_75());
    map.put("47.76", buildSchema_47_76());
    map.put("47.761", buildSchema_47_761());
    map.put("47.77", buildSchema_47_77());
    map.put("47.78", buildSchema_47_78());
    map.put("8", buildSchema_8());
    map.put("8.1", buildSchema_8_1());
    map.put("8.2", buildSchema_8_2());
    map.put("81", buildSchema_81());
    map.put("81.1", buildSchema_81_1());
    map.put("81.2", buildSchema_81_2());
    return Map.copyOf(map);
  }

  private static void addFields_10_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HL7 VALUE", "hl7Value", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CDC VALUE", "cdcValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PTF VALUE", "ptfValue", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "RACE MASTER", "raceMaster", "POINTER", "MASTER", "1", "10.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "INACTIVE", "inactive", "SET_OF_CODES", ".02", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("202", "INACTIVATION DATE", "inactivationDate", "DATE_FM", ".02", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_10() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_10_0(list);
    return new FileManDD.FileSchema("10", "RACE", "^DIC(10,", List.copyOf(list));
  }

  private static void addFields_10_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "ASSOCIATED VA RACES", "associatedVaRaces", "MULTIPLE", "ASSOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "10.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_10_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_10_99_0(list);
    return new FileManDD.FileSchema("10.99", "RACE MASTER", "^DGRAM(10.99,", List.copyOf(list));
  }

  private static void addFields_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MARITAL STATUS CODE", "maritalStatusCode", "SET_OF_CODES", "0", "3", "", List.of("D:DIVORCED", "M:MARRIED", "N:NEVER MARRIED", "S:SEPARATED", "W:WIDOWED", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("90", "MASTER MARITAL STATUS", "masterMaritalStatus", "POINTER", "MASTER", "1", "11.99", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_11_0(list);
    return new FileManDD.FileSchema("11", "MARITAL STATUS", "^DIC(11,", List.copyOf(list));
  }

  private static void addFields_11_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "ASSOCIATED VA MARITAL STATUSES", "associatedVaMaritalStatuses", "MULTIPLE", "ASSOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "11.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_11_99_0(list);
    return new FileManDD.FileSchema("11.99", "MASTER MARITAL STATUS", "^DGMMS(11.99,", List.copyOf(list));
  }

  private static void addFields_12_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE?", "active", "SET_OF_CODES", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_12_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_12_11_0(list);
    return new FileManDD.FileSchema("12.11", "PATIENT CONTACT RELATION", "^DG(12.11,", List.copyOf(list));
  }

  private static void addFields_12_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COUNTRY DIALING CODE", "countryDialingCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "COUNTRY DISPLAY NAME", "countryDisplayName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_12_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_12_12_0(list);
    return new FileManDD.FileSchema("12.12", "TELEPHONE COUNTRY CODE", "^DG(12.12,", List.copyOf(list));
  }

  private static void addFields_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLASSIFICATION", "classification", "SET_OF_CODES", "0", "3", "", List.of("1:CATHOLIC", "2:PROTESTANT", "3:JEWISH", "4:ORTHODOX", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec("3", "CODE", "code", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "MASTER RELIGION", "masterReligion", "POINTER", "MASTER", "1", "13.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_13_0(list);
    return new FileManDD.FileSchema("13", "RELIGION", "^DIC(13,", List.copyOf(list));
  }

  private static void addFields_13_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "ASSOCIATED VA RELIGIONS", "associatedVaReligions", "MULTIPLE", "ASSOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "13.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_13_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_13_99_0(list);
    return new FileManDD.FileSchema("13.99", "MASTER RELIGION", "^DGMR(13.99,", List.copyOf(list));
  }

  private static void addFields_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "BEGIN DATE", "beginDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "END DATE", "endDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "WAR/PEACE", "warPeace", "SET_OF_CODES", "0", "6", "", List.of("W:WAR", "P:PEACE"), false));
    list.add(new FileManDD.FieldSpec(".07", "LATEST DOB", "latestDob", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "INACTIVE", "inactive", "SET_OF_CODES", "0", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "PTF CODE", "ptfCode", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ELIGIBILITY", "eligibility", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SYNONYM", "synonym", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "20", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_21_0(list);
    return new FileManDD.FileSchema("21", "PERIOD OF SERVICE", "^DIC(21,", List.copyOf(list));
  }

  private static void addFields_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CODE", "code", "POINTER", "0", "3", "21", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_22_0(list);
    return new FileManDD.FileSchema("22", "POW PERIOD", "^DIC(22,", List.copyOf(list));
  }

  private static void addFields_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_23_0(list);
    return new FileManDD.FileSchema("23", "BRANCH OF SERVICE", "^DIC(23,", List.copyOf(list));
  }

  private static void addFields_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_25_0(list);
    return new FileManDD.FileSchema("25", "TYPE OF DISCHARGE", "^DIC(25,", List.copyOf(list));
  }

  private static void addFields_25_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME ", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PLAN CODE", "planCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SHORT DESCRIPTION", "shortDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "COVERAGE CODE", "coverageCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_25_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_25_11_0(list);
    return new FileManDD.FileSchema("25.11", "HEALTH BENEFIT PLAN", "^DGHBP(25.11,", List.copyOf(list));
  }

  private static void addFields_26_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "POINTER", "0", "3", "26.16", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "REVIEW FREQUENCY DAYS", "reviewFrequencyDays", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NOTIFICATION DAYS", "notificationDays", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "REVIEW MAIL GROUP", "reviewMailGroup", "POINTER", "0", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TIU PN TITLE", "tiuPnTitle", "POINTER", "0", "7", "8925.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINCIPAL INVESTIGATOR(S)", "principalInvestigatorS", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_26_11_0(list);
    return new FileManDD.FileSchema("26.11", "PRF LOCAL FLAG", "^DGPF(26.11,", List.copyOf(list));
  }

  private static void addFields_26_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FLAG NAME", "flagName", "POINTER", "0", "1", "26.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FLAG EDIT DATE/TIME", "flagEditDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED/EDITED BY", "enteredEditedBy", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "EDIT REASON", "editReason", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_26_12_0(list);
    return new FileManDD.FileSchema("26.12", "PRF LOCAL FLAG HISTORY", "^DGPF(26.12,", List.copyOf(list));
  }

  private static void addFields_26_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FLAG NAME", "flagName", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".04", "OWNER SITE", "ownerSite", "POINTER", "0", "4", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ORIGINATING SITE", "originatingSite", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ASSIGNMENT NARRATIVE", "assignmentNarrative", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DBRS NUMBER", "dbrsNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_26_13_0(list);
    return new FileManDD.FileSchema("26.13", "PRF ASSIGNMENT", "^DGPF(26.13,", List.copyOf(list));
  }

  private static void addFields_26_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PRF ASSIGNMENT", "prfAssignment", "POINTER", "0", "1", "26.13", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME", "dateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ACTION", "action", "SET_OF_CODES", "0", "3", "", List.of("1:NEW ASSIGNMENT", "2:CONTINUE", "3:INACTIVATE", "4:REACTIVATE", "5:ENTERED IN ERROR", "6:DBRS#/OTHER FIELD UPDATE", "7:REFRESH INACTIVE", "8:REFRESH ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".04", "ENTERED BY", "enteredBy", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "APPROVED BY", "approvedBy", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "TIU PN LINK", "tiuPnLink", "POINTER", "0", "6", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "CREATED BY SITE", "createdBySite", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "HISTORY COMMENTS", "historyComments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DBRS NUMBER", "dbrsNumber", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_26_14_0(list);
    return new FileManDD.FileSchema("26.14", "PRF ASSIGNMENT HISTORY", "^DGPF(26.14,", List.copyOf(list));
  }

  private static void addFields_26_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "POINTER", "0", "3", "26.16", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "REVIEW FREQUENCY DAYS", "reviewFrequencyDays", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "NOTIFICATION DAYS", "notificationDays", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "REVIEW MAIL GROUP", "reviewMailGroup", "POINTER", "0", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TIU PN TITLE", "tiuPnTitle", "POINTER", "0", "7", "8925.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINCIPAL INVESTIGATOR(S)", "principalInvestigatorS", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_26_15_0(list);
    return new FileManDD.FileSchema("26.15", "PRF NATIONAL FLAG", "^DGPF(26.15,", List.copyOf(list));
  }

  private static void addFields_26_16_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_26_16() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_26_16_0(list);
    return new FileManDD.FileSchema("26.16", "PRF TYPE", "^DGPF(26.16,", List.copyOf(list));
  }

  private static void addFields_26_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRF ASSIGNMENT HISTORY", "prfAssignmentHistory", "POINTER", "0", "2", "26.14", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("T:TRANSMITTED", "A:ACCEPTED", "RJ:REJECTED", "M:MARKED FOR RE-TRANSMIT", "RT:RE-TRANSMITTED"), true));
    list.add(new FileManDD.FieldSpec(".05", "SITE TRANSMITTED TO", "siteTransmittedTo", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ACK RECEIVED DATE/TIME", "ackReceivedDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ERROR CODES", "errorCodes", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_26_17_0(list);
    return new FileManDD.FileSchema("26.17", "PRF HL7 TRANSMISSION LOG", "^DGPF(26.17,", List.copyOf(list));
  }

  private static void addFields_26_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRF SOFTWARE ACTIVATION DATE", "prfSoftwareActivationDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRF HL7 UPDATE STATUS", "prfHl7UpdateStatus", "SET_OF_CODES", "0", "3", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec("3", "PRF HL7 QUERY STATUS", "prfHl7QueryStatus", "SET_OF_CODES", "0", "4", "", List.of("0:INACTIVE", "1:DIRECT", "2:DEFERRED"), true));
    list.add(new FileManDD.FieldSpec("4", "PRF HL7 RETRANSMIT DATE/TIME", "prfHl7RetransmitDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRF HL7 AUTO RETRANSMIT PERIOD", "prfHl7AutoRetransmitPeriod", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRF PHASE 2 ACTIVATION", "prfPhase2Activation", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_26_18_0(list);
    return new FileManDD.FileSchema("26.18", "PRF PARAMETERS", "^DGPF(26.18,", List.copyOf(list));
  }

  private static void addFields_26_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EVENT", "event", "POINTER", "0", "2", "26.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("T:TRANSMITTED", "AN:ACCEPTED W/NO RESULTS", "A:ACCEPTED W/RESULTS", "RJ:REJECTED", "RT:RETRANSMITTED"), true));
    list.add(new FileManDD.FieldSpec(".05", "SITE TRANSMITTED TO", "siteTransmittedTo", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ACK RECEIVED DATE/TIME", "ackReceivedDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ERROR CODES", "errorCodes", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_26_19_0(list);
    return new FileManDD.FileSchema("26.19", "PRF HL7 QUERY LOG", "^DGPF(26.19,", List.copyOf(list));
  }

  private static void addFields_26_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INITIAL TIMESTAMP", "initialTimestamp", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CURRENT STATUS", "currentStatus", "SET_OF_CODES", "0", "3", "", List.of("C:COMPLETE", "I:INCOMPLETE", "E:ERROR"), true));
  }

  private static FileManDD.FileSchema buildSchema_26_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_26_21_0(list);
    return new FileManDD.FileSchema("26.21", "PRF HL7 EVENT", "^DGPF(26.21,", List.copyOf(list));
  }

  private static void addFields_26_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST DATE/TIME", "requestDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUESTED BY", "requestedBy", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PRF FLAG", "prfFlag", "POINTER", "0", "4", "26.15", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("1:SENT", "2:PENDING", "3:APPROVED", "4:REJECTED", "5:ERROR", "6:NO RESPONSE"), true));
    list.add(new FileManDD.FieldSpec(".06", "REVIEWED BY", "reviewedBy", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REVIEW DATE/TIME", "reviewDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "QUERY ID", "queryId", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "HL7 MESSAGE ID", "hl7MessageId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SENDING FACILITY", "sendingFacility", "POINTER", "0", "10", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ERROR DESCRIPTION", "errorDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "REQUEST COMMENT", "requestComment", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "REVIEW COMMENT", "reviewComment", "STRING", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_26_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_26_22_0(list);
    return new FileManDD.FileSchema("26.22", "PRF HL7 REQUEST LOG", "^DGPF(26.22,", List.copyOf(list));
  }

  private static void addFields_27_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION DATE", "applicationDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE OF ENROLLMENT", "sourceOfEnrollment", "SET_OF_CODES", "0", "3", "", List.of("1:VAMC", "2:HEC", "3:OTHER VAMC", "4:HAC"), true));
    list.add(new FileManDD.FieldSpec(".04", "ENROLLMENT STATUS", "enrollmentStatus", "POINTER", "0", "4", "27.15", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "REASON CANCELED/DECLINED", "reasonCanceledDeclined", "SET_OF_CODES", "0", "5", "", List.of("1:DISSATISFIED WITH CARE", "2:GEOGRAPHIC ACCESS", "3:OTHER INSURANCE", "4:OTHER", "5:ACA PREFERENCE", "6:ENROLLMENT CLERICAL ERROR"), false));
    list.add(new FileManDD.FieldSpec(".06", "FACILITY RECEIVED", "facilityReceived", "POINTER", "0", "6", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ENROLLMENT PRIORITY", "enrollmentPriority", "SET_OF_CODES", "0", "7", "", List.of("1:GROUP 1", "2:GROUP 2", "3:GROUP 3", "4:GROUP 4", "5:GROUP 5", "6:GROUP 6", "7:GROUP 7", "8:GROUP 8"), false));
    list.add(new FileManDD.FieldSpec(".08", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PRIOR ENROLLMENT RECORD", "priorEnrollmentRecord", "POINTER", "0", "9", "27.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ENROLLMENT DATE", "enrollmentDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ENROLLMENT END DATE", "enrollmentEndDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ENROLLMENT SUBGROUP", "enrollmentSubgroup", "SET_OF_CODES", "0", "12", "", List.of("1:a", "2:b", "3:c", "4:d", "5:e", "7:g"), false));
    list.add(new FileManDD.FieldSpec(".13", "REASON FOR CLOSED APPLICATION", "reasonForClosedApplication", "SET_OF_CODES", "0", "13", "", List.of("1:ABANDONED APPLICATION"), false));
    list.add(new FileManDD.FieldSpec(".14", "PT APPLIED FOR ENROLLMENT?", "ptAppliedForEnrollment", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "REGISTRATION ONLY REASON", "registrationOnlyReason", "POINTER", "0", "15", "408.43", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "REGISTRATION ONLY DATE", "registrationOnlyDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "SOURCE OF REGISTRATION", "sourceOfRegistration", "SET_OF_CODES", "0", "17", "", List.of("1:VAMC", "2:HEC", "3:HCA", "4:CARMA", "5:OTHER", "6:HAC", "7:SELFSRV", "8:USVBA", "9:USADAR"), false));
    list.add(new FileManDD.FieldSpec("25", "CANCELED/DECLINED REMARKS", "canceledDeclinedRemarks", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "ELIGIBILITY CODE", "eligibilityCode", "POINTER", "E", "1", "8.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.02", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "E", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.03", "SERVICE CONNECTED PERCENTAGE", "serviceConnectedPercentage", "NUMBER", "E", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.04", "POW STATUS INDICATED", "powStatusIndicated", "SET_OF_CODES", "E", "4", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.05", "RECEIVING A&A BENEFITS", "receivingAABenefits", "SET_OF_CODES", "E", "5", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.06", "RECEIVING HOUSEBOUND BENEFITS", "receivingHouseboundBenefits", "SET_OF_CODES", "E", "6", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.07", "RECEIVING A VA PENSION", "receivingAVaPension", "SET_OF_CODES", "E", "7", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.08", "TOTAL ANNUAL VA CHECK AMOUNT", "totalAnnualVaCheckAmount", "NUMBER", "E", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.09", "DISABILITY RET. FROM MILITARY", "disabilityRetFromMilitary", "SET_OF_CODES", "E", "9", "", List.of("0:NO", "1:YES, RECEIVING MILITARY RETIREMENT", "2:YES, RECEIVING MILITARY RETIREMENT IN LIEU OF VA COMPENSATION", "3:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.1", "MEDICAID", "medicaid", "SET_OF_CODES", "E", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("50.11", "EXPOSED TO AGENT ORANGE", "exposedToAgentOrange", "SET_OF_CODES", "E", "11", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.12", "RADIATION EXPOSURE INDICATED", "radiationExposureIndicated", "SET_OF_CODES", "E", "12", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.13", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "E", "13", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("50.14", "MEANS TEST STATUS", "meansTestStatus", "POINTER", "E", "14", "408.32", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.15", "VETERAN CATASTROPHICALLY DISABLED", "veteranCatastrophicallyDisabled", "SET_OF_CODES", "E", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.16", "PURPLE HEART INDICATED?", "purpleHeartIndicated", "SET_OF_CODES", "E", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.17", "UNEMPLOYABLE", "unemployable", "SET_OF_CODES", "E", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.18", "COMBAT VETERAN END DATE", "combatVeteranEndDate", "DATE_FM", "E", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.19", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "E", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.2", "DISCHARGED DUE TO DISABILITY", "dischargedDueToDisability", "SET_OF_CODES", "E", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.22", "AGENT ORANGE EXPOSURE LOCATION", "agentOrangeExposureLocation", "SET_OF_CODES", "E", "22", "", List.of("B:BLUE WATER NAVY", "K:KOREAN DMZ", "V:VIETNAM", "T:THAILAND(U.S. OR ROYAL THAI MIL BASE)", "L:LAOS", "C:CAMBODIA(MIMOT OR KREK,KAMPONG CHAM)", "G:GUAM, AMERICAN SAMOA, OR TERRITORIAL WATERS", "J:JOHNSTON ATOLL", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("50.23", "MEDAL OF HONOR INDICATED?", "medalOfHonorIndicated", "SET_OF_CODES", "E", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.24", "CAMP LEJEUNE INDICATED?", "campLejeuneIndicated", "SET_OF_CODES", "E", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50.25", "CAMP LEJEUNE DATE", "campLejeuneDate", "DATE_FM", "E", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.26", "CAMP LEJEUNE CHANGE SITE", "campLejeuneChangeSite", "STRING", "E", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.27", "CAMP LEJEUNE SOURCE", "campLejeuneSource", "STRING", "E", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.28", "MOH AWARD DATE", "mohAwardDate", "DATE_FM", "E", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.29", "MOH STATUS DATE", "mohStatusDate", "DATE_FM", "E", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.3", "MOH COPAYMENT EXEMPTION DATE", "mohCopaymentExemptionDate", "DATE_FM", "E", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.31", "EXPANDED MH CARE TYPE", "expandedMhCareType", "SET_OF_CODES", "E", "31", "", List.of("OTH-90:EMERGENT MH OTH", "OTH-EXT:EXTENDED MH CARE"), false));
    list.add(new FileManDD.FieldSpec("75.01", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "U", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("75.02", "ENTERED BY", "enteredBy", "POINTER", "U", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "RADIATION EXPOSURE METHOD", "radiationExposureMethod", "SET_OF_CODES", "E", "21", "", List.of("2:HIROSHIMA/NAGASAKI", "3:ATMOS NUCLR TESTING", "4:H/N AND ATMOS TESTING", "5:UNDERGRD NUCLR TESTING", "6:EXPOS AT NUCLR FACILITY", "7:OTHER", "8:ENEWETAK", "9:EXPOS IN PALOMARES B52", "10:THULE AFB B52"), false));
  }

  private static FileManDD.FileSchema buildSchema_27_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(51);
    addFields_27_11_0(list);
    return new FileManDD.FileSchema("27.11", "PATIENT ENROLLMENT", "^DGEN(27.11,", List.copyOf(list));
  }

  private static void addFields_27_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DT/TM SENT", "dtTmSent", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:TRANSMITTED", "1:CLOSED", "2:RE-TRANSMITTED", "3:RECEIVED/UPLOADED", "4:RECEIVED/NO UPLOAD"), true));
    list.add(new FileManDD.FieldSpec(".05", "MESSAGE ID", "messageId", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DT/TM RESPONSE", "dtTmResponse", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESPONSE MESSAGE ID", "responseMessageId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NOTIFY", "notify", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FIRST DT/TM", "firstDtTm", "DATE_FM", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ERROR MESSAGE", "errorMessage", "STRING", "10", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_27_12_0(list);
    return new FileManDD.FileSchema("27.12", "ENROLLMENT QUERY LOG", "^DGEN(27.12,", List.copyOf(list));
  }

  private static void addFields_27_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME OF UPLOAD", "dateTimeOfUpload", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RESULTANT CHANGES", "resultantChanges", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_27_14_0(list);
    return new FileManDD.FileSchema("27.14", "ENROLLMENT/ELIGIBILITY UPLOAD AUDIT", "^DGENA(27.14,", List.copyOf(list));
  }

  private static void addFields_27_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENROLLMENT CATEGORY", "enrollmentCategory", "SET_OF_CODES", "0", "2", "", List.of("E:ENROLLED", "N:NOT ENROLLED", "P:IN PROCESS"), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_27_15_0(list);
    return new FileManDD.FileSchema("27.15", "ENROLLMENT STATUS", "^DGEN(27.15,", List.copyOf(list));
  }

  private static void addFields_27_16_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EGT EFFECTIVE DATE", "egtEffectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EGT PRIORITY", "egtPriority", "SET_OF_CODES", "0", "2", "", List.of("1:GROUP 1", "2:GROUP 2", "3:GROUP 3", "4:GROUP 4", "5:GROUP 5", "6:GROUP 6", "7:GROUP 7", "8:GROUP 8"), true));
    list.add(new FileManDD.FieldSpec(".03", "EGT SUBGROUP", "egtSubgroup", "SET_OF_CODES", "0", "3", "", List.of("1:a", "3:c", "4:d"), false));
    list.add(new FileManDD.FieldSpec(".04", "EGT TYPE", "egtType", "SET_OF_CODES", "0", "4", "", List.of("1:ANNUAL FISCAL YEAR", "2:STOP NEW ENROLLMENTS DURING CYCLE", "3:MID-CYCLE CHANGE", "4:ENROLLMENT DECISION"), true));
    list.add(new FileManDD.FieldSpec(".05", "FEDERAL REGISTER DATE", "federalRegisterDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "SOURCE OF EGT", "sourceOfEgt", "SET_OF_CODES", "0", "7", "", List.of("1:HEC"), false));
    list.add(new FileManDD.FieldSpec(".08", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("25", "REMARKS", "remarks", "STRING", "R", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_16() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_27_16_0(list);
    return new FileManDD.FileSchema("27.16", "ENROLLMENT GROUP THRESHOLD", "^DGEN(27.16,", List.copyOf(list));
  }

  private static void addFields_27_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("P:PROCEDURE", "D:DIAGNOSIS", "C:CONDITION", "DE:DESCRIPTOR"), true));
    list.add(new FileManDD.FieldSpec("3", "ICD OR CPT CODE", "icdOrCptCode", "POINTER", "0", "3", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AFFECTED LIMB", "affectedLimb", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TEST SCORE RANGE", "testScoreRange", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HELP TEXT", "helpText", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VALIDATION", "validation", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "HL7 TRANSMISSION VALUE", "hl7TransmissionValue", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "ICD VERSION", "icdVersion", "POINTER", "0", "9", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LONG DESCRIPTION", "longDescription", "STRING", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_27_17_0(list);
    return new FileManDD.FileSchema("27.17", "CATASTROPHIC DISABILITY REASONS", "^DGEN(27.17,", List.copyOf(list));
  }

  private static void addFields_27_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_27_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_27_18_0(list);
    return new FileManDD.FileSchema("27.18", "PENSION AWARD REASONS", "^DG(27.18,", List.copyOf(list));
  }

  private static void addFields_28_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NTR INDICATOR", "ntrIndicator", "SET_OF_CODES", "0", "2", "", List.of("N:NO", "Y:YES"), true));
    list.add(new FileManDD.FieldSpec(".03", "SCREENING STATUS", "screeningStatus", "SET_OF_CODES", "0", "3", "", List.of("1:NO EXPOSURE CLAIMED", "2:PENDING DOCUMENTATION", "3:PENDING DIAGNOSIS", "4:VERIFIED MILITARY MEDICAL RECORD AND DIAGNOSIS", "5:VERIFIED SERVICE RECORD AND DIAGNOSIS", "6:NO SUPPORTING DOCUMENTATION"), true));
    list.add(new FileManDD.FieldSpec(".04", "NTR TREATMENT", "ntrTreatment", "SET_OF_CODES", "0", "4", "", List.of("N:NO", "Y:YES", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec(".05", "MILITARY AVIATOR PRE 1/31/1955", "militaryAviatorPre1311955", "SET_OF_CODES", "0", "5", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "SUBMARINE TRAINING PRE 1/1/65", "submarineTrainingPre1165", "SET_OF_CODES", "0", "6", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME NTR ENTERED", "dateTimeNtrEntered", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NTR ENTERED BY", "ntrEnteredBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NTR PRIMARY ENTRY", "ntrPrimaryEntry", "SET_OF_CODES", "0", "9", "", List.of("1:PRIMARY ENTRY"), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE/TIME SUPERSEDED", "dateTimeSuperseded", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "VERIFICATION METHOD", "verificationMethod", "SET_OF_CODES", "1", "1", "", List.of("M:MILITARY MEDICAL RECORD", "S:QUALIFYING MILITARY SERVICE", "N:NOT QUALIFIED"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE/TIME VERIFIED", "dateTimeVerified", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "VERIFIED BY", "verifiedBy", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "SITE VERIFYING DOCUMENTATION", "siteVerifyingDocumentation", "POINTER", "1", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "HEAD/NECK CA DX", "headNeckCaDx", "SET_OF_CODES", "2", "1", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2.02", "DATE/TIME DX VERIFIED", "dateTimeDxVerified", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "DX VERIFIED BY", "dxVerifiedBy", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "SITE VERIFYING DX", "siteVerifyingDx", "POINTER", "2", "4", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_28_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_28_11_0(list);
    return new FileManDD.FileSchema("28.11", "NOSE AND THROAT RADIUM HISTORY", "^DGNT(28.11,", List.copyOf(list));
  }

  private static void addFields_29_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MST CHANGE STATUS DATE", "mstChangeStatusDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MST STATUS", "mstStatus", "SET_OF_CODES", "0", "3", "", List.of("Y:Yes, Screened reports MST", "N:No, Screened does not report MST", "D:Screened Declines to answer", "U:Unknown, not screened"), true));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER DETERMINING STATUS", "providerDeterminingStatus", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "USER CHANGING STATUS", "userChangingStatus", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SITE DETERMINING STATUS", "siteDeterminingStatus", "POINTER", "0", "6", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_29_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_29_11_0(list);
    return new FileManDD.FileSchema("29.11", "MST HISTORY", "^DGMS(29.11,", List.copyOf(list));
  }

  private static void addFields_30_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "Number", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REASON TYPE", "reasonType", "SET_OF_CODES", "0", "3", "", List.of("1:NOT COUNTED", "0:COUNTED"), false));
  }

  private static FileManDD.FileSchema buildSchema_30() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_30_0(list);
    return new FileManDD.FileSchema("30", "DISPOSITION LATE REASON", "^DIC(30,", List.copyOf(list));
  }

  private static void addFields_33_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OTH PATIENT", "othPatient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OTH STATUS", "othStatus", "SET_OF_CODES", "0", "2", "", List.of("0:INACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".03", "PENDING AUTH REQ DATE", "pendingAuthReqDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PENDING REQUEST ENTERED BY", "pendingRequestEnteredBy", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PENDING AUTH SYS DATE/TIME", "pendingAuthSysDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PENDING AUTH REQUEST FACILITY", "pendingAuthRequestFacility", "POINTER", "0", "6", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PENDING AUTH REQUEST (Y/N)", "pendingAuthRequestYN", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "PEND AUTH CREATION DATE/TIME", "pendAuthCreationDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "OTH 365 DAY CLOCK", "oth365DayClock", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ELIGIBILITY CHANGES", "eligibilityChanges", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DENIED REQUEST", "deniedRequest", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_33() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_33_0(list);
    return new FileManDD.FileSchema("33", "OTH ELIGIBILITY PATIENT", "^DGOTH(33,", List.copyOf(list));
  }

  private static void addFields_33_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CATEGORY CHANGES", "categoryChanges", "MULTIPLE", "CH", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_33_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_33_1_0(list);
    return new FileManDD.FileSchema("33.1", "PRESUMPTIVE PSYCHOSIS CATEGORY CHANGES", "^DGPP(33.1,", List.copyOf(list));
  }

  private static void addFields_33_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ICN", "icn", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CALLING ROUTINE", "callingRoutine", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REQUEST DATE TIMESTAMP", "requestDateTimestamp", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATA RESPONSE CODE", "dataResponseCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RESPONSE DATE TIMESTAMP", "responseDateTimestamp", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_33_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_33_3_0(list);
    return new FileManDD.FileSchema("33.3", "COMPACT ACT TRANSACTION LOG", "^DGCOMP(33.3,", List.copyOf(list));
  }

  private static void addFields_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ELIGIBILITY CODE NUMBER", "eligibilityCodeNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTRY TYPE", "entryType", "SET_OF_CODES", "0", "4", "", List.of("C:COUNTRY", "A:OTHER AGENCY"), false));
  }

  private static FileManDD.FileSchema buildSchema_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_35_0(list);
    return new FileManDD.FileSchema("35", "OTHER FEDERAL AGENCY", "^DIC(35,", List.copyOf(list));
  }

  private static void addFields_35_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "A/P", "aP", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CATEGORY", "category", "POINTER", "0", "2", "35.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_35_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_35_1_0(list);
    return new FileManDD.FileSchema("35.1", "SHARING AGREEMENT CATEGORY", "^DG(35.1,", List.copyOf(list));
  }

  private static void addFields_35_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_35_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_35_2_0(list);
    return new FileManDD.FileSchema("35.2", "SHARING AGREEMENT SUB-CATEGORY", "^DG(35.2,", List.copyOf(list));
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

  private static void addFields_37_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPLICATION CODE", "applicationCode", "SET_OF_CODES", "0", "3", "", List.of("R:REGISTRATION", "C:CLINIC"), false));
    list.add(new FileManDD.FieldSpec("3", "DISPOSITION ACTION", "dispositionAction", "SET_OF_CODES", "0", "4", "", List.of("H:HOSPITAL", "S:SCH-ADMIT", "O:OUTPATIENT", "I:INACTIVE", "D:DOMICILIARY", "N:NURSING HOME", "E:NO EFFECT", "X:NO CHANGE (INACTIVE IF NONE)", "P:PENDING"), true));
    list.add(new FileManDD.FieldSpec("4", "CONTINUING CARE", "continuingCare", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "*AMIS 331 GROUP", "amis331Group", "SET_OF_CODES", "0", "6", "", List.of("H:HOSPITAL CARE", "O:OUTPATIENT CARE", "N:NURSING HOME CARE", "D:DOMICILIARY CARE", "X:NOT IN NEED", "C:CANCELED", "Z:NOT COUNTED", "P:PENDING"), false));
    list.add(new FileManDD.FieldSpec("8", "*AMIS 320 GROUP", "amis320Group", "SET_OF_CODES", "0", "8", "", List.of("1:HOSPITAL", "2:NHC", "3:DOM", "4:OPC", "5:NOT IN NEED", "6:CANCELLED", "7:NOT ELIGIBLE", "8:RESOURCES NOT AVAIL.", "9:NOT AGREEING TO PAY DEDUCT.", "10:REFERRED TO OTHER VA FACILITY", "11:PENDING"), true));
    list.add(new FileManDD.FieldSpec("9", "AMIS 401-420 DISPOSITION GROUP", "amis401420DispositionGroup", "SET_OF_CODES", "0", "9", "", List.of("1:CANCEL", "2:COMMUNITY", "3:DOM ADMIT", "4:DOM W/L", "5:FEE BASIS", "6:HOSP ADMIT", "7:HOSP W/L", "8:NHCU ADMIT", "9:NHCU W/L", "10:NO CARE REQ", "11:OTHER", "12:OP CARE REC"), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE", "inactive", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50", "SYNONYM", "synonym", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "*HONEYWELL CODE", "honeywellCode", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PROGRAM ACTION", "programAction", "STRING", "P", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_37() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_37_0(list);
    return new FileManDD.FileSchema("37", "DISPOSITION", "^DIC(37,", List.copyOf(list));
  }

  private static void addFields_38_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SECURITY LEVEL", "securityLevel", "SET_OF_CODES", "0", "2", "", List.of("0:NON-SENSITIVE", "1:SENSITIVE"), true));
    list.add(new FileManDD.FieldSpec("3", "SECURITY ASSIGNED BY", "securityAssignedBy", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME SECURITY ASSIGNED", "dateTimeSecurityAssigned", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SECURITY SOURCE", "securitySource", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DATE/TIME RECORD ACCESSED", "dateTimeRecordAccessed", "MULTIPLE", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_38_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_38_1_0(list);
    return new FileManDD.FileSchema("38.1", "DG SECURITY LOG", "^DGSL(38.1,", List.copyOf(list));
  }

  private static void addFields_38_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INITIALLY IDENTIFIED", "initiallyIdentified", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "IDENTIFIED BY", "identifiedBy", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "LAST UPDATED", "lastUpdated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAST UPDATED BY", "lastUpdatedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BULLETIN SENT", "bulletinSent", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INCONSISTENCY", "inconsistency", "MULTIPLE", "I", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_38_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_38_5_0(list);
    return new FileManDD.FileSchema("38.5", "INCONSISTENT DATA", "^DGIN(38.5,", List.copyOf(list));
  }

  private static void addFields_38_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TEXT", "text", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "KEY REQUIRED", "keyRequired", "SET_OF_CODES", "0", "3", "", List.of("0:NO KEY REQUIRED", "1:ELIGIBILITY VERIFIED", "2:MONEY VERFIED", "3:SERVICE VERIFIED", "4:KEY ALWAYS REQUIRED"), true));
    list.add(new FileManDD.FieldSpec("4", "SET ELIG DR STRING", "setEligDrString", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "CHECK/DON'T CHECK", "checkDonTCheck", "SET_OF_CODES", "0", "5", "", List.of("0:CHECK", "1:DON'T CHECK"), false));
    list.add(new FileManDD.FieldSpec("6", "USE FOR Z07 CHECK", "useForZ07Check", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_38_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_38_6_0(list);
    return new FileManDD.FileSchema("38.6", "INCONSISTENT DATA ELEMENTS", "^DGIN(38.6,", List.copyOf(list));
  }

  private static void addFields_389_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MEDICAL CENTER DIVISION", "medicalCenterDivision", "POINTER", "0", "3", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STATION NUMBER", "stationNumber", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "IS PRIMARY DIVISION", "isPrimaryDivision", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE", "inactive", "SET_OF_CODES", "0", "6", "", List.of("1:YES - INACTIVE", "0:NO - ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".07", "OTHER INSTITUTION", "otherInstitution", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("17000", "INTEGRATION NAME", "integrationName", "STRING", "INTEG", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_389_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_389_9_0(list);
    return new FileManDD.FileSchema("389.9", "STATION NUMBER (TIME SENSITIVE)", "^VA(389.9,", List.copyOf(list));
  }

  private static void addFields_39_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "CARD TYPE", "cardType", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEFAULT DEVICE", "defaultDevice", "POINTER", "0", "2", "39.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MANDATORY HOLD", "mandatoryHold", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "2:NO", "0:ASK"), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT NUMBER OF CARDS", "defaultNumberOfCards", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "6", "", List.of("1:NON SERVICE CONNECTED", "2:SERVICE CONNECTED", "9:FREE TEXT", "3:NON-VETERAN", "10:WRISTBAND"), true));
    list.add(new FileManDD.FieldSpec("10", "LINE NUMBER", "lineNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MAIL TO REQUESTOR", "mailToRequestor", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("12", "CARDS IN HOLD", "cardsInHold", "MULTIPLE", "HOLD", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_39_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_39_1_0(list);
    return new FileManDD.FileSchema("39.1", "EMBOSSED CARD TYPE", "^DIC(39.1,", List.copyOf(list));
  }

  private static void addFields_39_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MUMPS CODE", "mumpsCode", "STRING", "1", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_39_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_39_2_0(list);
    return new FileManDD.FileSchema("39.2", "EMBOSSING DATA", "^DIC(39.2,", List.copyOf(list));
  }

  private static void addFields_39_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "EMBOSSER TYPE", "embosserType", "SET_OF_CODES", "0", "2", "", List.of("1:DATA CARD", "2:ADDRESSOGRAPH", "0:PLAIN PRINTER"), false));
    list.add(new FileManDD.FieldSpec("2", "NUMBER OF CARDS EMBOSSED", "numberOfCardsEmbossed", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_39_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_39_3_0(list);
    return new FileManDD.FileSchema("39.3", "EMBOSSER EQUIPMENT FILE", "^DIC(39.3,", List.copyOf(list));
  }

  private static void addFields_390_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF CHANGE", "dateTimeOfChange", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "RATED DISABILITIES (VA)", "ratedDisabilitiesVa", "POINTER", "0", "3", "31", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DISABILITY %", "disability", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "EXTREMITY AFFECTED", "extremityAffected", "SET_OF_CODES", "0", "5", "", List.of("BL:BOTH LOWER", "BU:BOTH UPPER", "RL:RIGHT LOWER", "RU:RIGHT UPPER", "LL:LEFT LOWER", "LU:LEFT UPPER"), false));
    list.add(new FileManDD.FieldSpec("6", "ORIGINAL EFFECTIVE DATE", "originalEffectiveDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CURRENT EFFECTIVE DATE", "currentEffectiveDate", "DATE_FM", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_390_0(list);
    return new FileManDD.FileSchema("390", "ENROLLMENT RATED DISABILITY UPLOAD AUDIT", "^DGRDUA(390,", List.copyOf(list));
  }

  private static void addFields_390_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY SEQUENCE", "displaySequence", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "DISPLAY TEXT", "displayText", "STRING", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT TEXT", "patientText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FOLLOWUP ACTION", "followupAction", "STRING", "4", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_390_01_0(list);
    return new FileManDD.FileSchema("390.01", "MHV SOCIALIZATION", "^DGMHV(390.01,", List.copyOf(list));
  }

  private static void addFields_390_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ACTION", "action", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SELECTABLE LOCATIONS", "selectableLocations", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISPLAY TEXT", "displayText", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_390_02_0(list);
    return new FileManDD.FileSchema("390.02", "MHV SOCIALIZATION ACTIONS", "^DGMHV(390.02,", List.copyOf(list));
  }

  private static void addFields_390_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SELECTABLE AT", "selectableAt", "SET_OF_CODES", "0", "2", "", List.of("1:REGISTRATON", "2:AUTHENTICATION", "3:SECURE MESSAGING", "12:REGISTRATION,AUTHENTICATION", "123:REGISTRATION,AUTHENTICATION,SECURE MESSAGING", "13:REGISTRATION,SECURE MESSAGING", "23:AUTHENTICATION,SECURE MESSAGING"), false));
  }

  private static FileManDD.FileSchema buildSchema_390_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_390_03_0(list);
    return new FileManDD.FileSchema("390.03", "MHV DECLINED REASONS", "^DGMHV(390.03,", List.copyOf(list));
  }

  private static void addFields_390_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "SET_OF_CODES", "0", "1", "", List.of("S:SOCIALIZATION", "R:REGISTRATION", "A:AUTHENTICATION", "M:SECURE MESSAGING"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_390_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_390_04_0(list);
    return new FileManDD.FileSchema("390.04", "MHV ACTION SELECTION", "^DGMHV(390.04,", List.copyOf(list));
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

  private static void addFields_391_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE NUMBER", "fileNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FIELD NUMBER", "fieldNumber", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "FIELD DESCRIPTION", "fieldDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Disable Field", "disableField", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5", "ORDER INDEX", "orderIndex", "STRING", "0", "6", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_391_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_391_23_0(list);
    return new FileManDD.FileSchema("391.23", "DG REGISTER ONCE FIELD DEFINITION", "^DGRO(391.23,", List.copyOf(list));
  }

  private static void addFields_391_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD NUMBER", "recordNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VENDOR", "vendor", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CONSULT NUMBER", "consultNumber", "POINTER", "0", "4", "123", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CARE COORDINATOR", "careCoordinator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ACTIVATION DATE", "activationDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TRANSACTION", "transaction", "MULTIPLE", "TRAN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_391_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_391_31_0(list);
    return new FileManDD.FileSchema("391.31", "HOME TELEHEALTH PATIENT", "^DGHT(391.31,", List.copyOf(list));
  }

  private static void addFields_391_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE LAST TREATED", "dateLastTreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADT/HL7 EVENT REASON", "adtHl7EventReason", "POINTER", "0", "7", "391.72", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ROI SIGNED INDICATOR", "roiSignedIndicator", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "SOURCE ID TYPE", "sourceIdType", "SET_OF_CODES", "0", "9", "", List.of("NI:National unique individual identifier", "PI:Patient internal identifier", "PN:Person number", "EI:Employee number", "SS:Social Security number", "NPI:National provider identifier"), false));
    list.add(new FileManDD.FieldSpec("10", "ASSIGNING AUTHORITY", "assigningAuthority", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SOURCE ID", "sourceId", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "IDENTIFIER STATUS", "identifierStatus", "SET_OF_CODES", "2", "3", "", List.of("A:Active", "H:Merged"), false));
  }

  private static FileManDD.FileSchema buildSchema_391_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_391_91_0(list);
    return new FileManDD.FileSchema("391.91", "TREATING FACILITY LIST", "^DGCN(391.91,", List.copyOf(list));
  }

  private static void addFields_391_919_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CERNER ENABLED?", "cernerEnabled", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_391_919() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_391_919_0(list);
    return new FileManDD.FileSchema("391.919", "EHRM MIGRATED FACILITIES", "^DGCN(391.919,", List.copyOf(list));
  }

  private static void addFields_391_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PERSON", "person", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SOURCE ID", "sourceId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SOURCE ID TYPE", "sourceIdType", "SET_OF_CODES", "0", "4", "", List.of("NI:National unique individual identifier", "PI:Patient internal identifier", "PN:Person number", "EI:Employee number", "SS:Social Security number", "NPI:National provider identifier"), false));
    list.add(new FileManDD.FieldSpec(".05", "ASSIGNING AUTHORITY", "assigningAuthority", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "IDENTIFIER STATUS", "identifierStatus", "SET_OF_CODES", "0", "6", "", List.of("A:Active", "H:Merged"), false));
  }

  private static FileManDD.FileSchema buildSchema_391_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_391_92_0(list);
    return new FileManDD.FileSchema("391.92", "NEW PERSON TREATING FACILITY LIST", "^DGCN(391.92,", List.copyOf(list));
  }

  private static void addFields_391_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF EVENT", "dateOfEvent", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "POINTER", "0", "4", "391.984", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "WHEN COMPLETED", "whenCompleted", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "WHO COMPLETED", "whoCompleted", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "FROM WHOM", "fromWhom", "STRING", "FRM", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_391_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_391_98_0(list);
    return new FileManDD.FileSchema("391.98", "PATIENT DATA EXCEPTION", "^DGCN(391.98,", List.copyOf(list));
  }

  private static void addFields_391_984_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_391_984() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_391_984_0(list);
    return new FileManDD.FileSchema("391.984", "EXCEPTION STATUS", "^DGCN(391.984,", List.copyOf(list));
  }

  private static void addFields_391_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXCEPTION", "exception", "POINTER", "0", "1", "391.98", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FILE", "file", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "FIELD", "field", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "MASTER FILE", "masterFile", "POINTER", "0", "4", "391.98", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EDITED?", "edited", "SET_OF_CODES", "0", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "UNRESOLVED?", "unresolved", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("50", "VALUE", "value", "STRING", "VAL", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_391_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_391_99_0(list);
    return new FileManDD.FileSchema("391.99", "PATIENT DATA ELEMENT", "^DGCN(391.99,", List.copyOf(list));
  }

  private static void addFields_392_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Claim DATE/TIME", "claimDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ELIGIBILITY", "eligibility", "POINTER", "0", "3", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SC PERCENTAGE", "scPercentage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CERTIFICATION DATE", "certificationDate", "POINTER", "0", "5", "392.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACCOUNT", "account", "POINTER", "0", "6", "392.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "CARRIER", "carrier", "POINTER", "0", "7", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "MOST ECON. COST", "mostEconCost", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEDUCTIBLE AMOUNT", "deductibleAmount", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AMOUNT PAYABLE", "amountPayable", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DIVISION", "division", "POINTER", "0", "11", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "WHO ENTERED INTO FILE", "whoEnteredIntoFile", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE ENTERED INTO THE FILE", "dateEnteredIntoTheFile", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COREFLS CARRIER", "coreflsCarrier", "POINTER", "0", "14", "392.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACE OF DEPARTURE [LINE 1]", "placeOfDepartureLine1", "STRING", "D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACE OF DEPARTURE [LINE 2]", "placeOfDepartureLine2", "STRING", "D", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACE OF DEPARTURE [LINE 3]", "placeOfDepartureLine3", "STRING", "D", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CITY OF DEPARTURE", "cityOfDeparture", "STRING", "D", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.1", "STATE OF DEPARTURE", "stateOfDeparture", "POINTER", "D", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.2", "ZIP CODE/DEPARTURE", "zipCodeDeparture", "STRING", "D", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESTINATION [LINE 1]", "destinationLine1", "STRING", "T", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DESTINATION [LINE 2]", "destinationLine2", "STRING", "T", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DESTINATION [LINE 3]", "destinationLine3", "STRING", "T", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CITY OF DESTINATION", "cityOfDestination", "STRING", "T", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.1", "STATE OF DESTINATION", "stateOfDestination", "POINTER", "T", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.2", "ZIP CODE/DESTINATION", "zipCodeDestination", "STRING", "T", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ONE WAY/ROUND TRIP", "oneWayRoundTrip", "SET_OF_CODES", "M", "1", "", List.of("1:ONE WAY", "2:ROUND TRIP"), true));
    list.add(new FileManDD.FieldSpec("32", "MILEAGE/ONE WAY", "mileageOneWay", "NUMBER", "M", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("33", "TOTAL MILEAGE AMOUNT", "totalMileageAmount", "NUMBER", "M", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MEALS & LODGING", "mealsLodging", "NUMBER", "M", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "FERRY, BRIDGES, ETC.", "ferryBridgesEtc", "NUMBER", "M", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "AUTHORIZING PERSON", "authorizingPerson", "POINTER", "A", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ATTENDANT/PAYEE", "attendantPayee", "STRING", "A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "C&P REVIEW VISIT", "cPReviewVisit", "SET_OF_CODES", "A", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43.1", "BT CLAIM ELIGIBILITY CODE", "btClaimEligibilityCode", "POINTER", "1", "2", "392.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.2", "BT CLAIM ELIGIBILITY ADDITION", "btClaimEligibilityAddition", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.4", "SC APPOINTMENT", "scAppointment", "SET_OF_CODES", "A", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43.5", "QUALIFIED APPOINTMENT", "qualifiedAppointment", "SET_OF_CODES", "A", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("44", "MODE OF TRANSPORTATION", "modeOfTransportation", "POINTER", "A", "4", "392.43", List.of(), true));
    list.add(new FileManDD.FieldSpec("45", "DENIAL LETTER ISSUED", "denialLetterIssued", "SET_OF_CODES", "A", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("45.1", "DENIAL LETTER ISSUED DATE", "denialLetterIssuedDate", "DATE_FM", "A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.2", "CLAIM DENIED", "claimDenied", "SET_OF_CODES", "A", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("45.3", "DATE CLAIM DENIED", "dateClaimDenied", "DATE_FM", "A", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.4", "CLAIM DENIED REASON", "claimDeniedReason", "POINTER", "A", "10", "392.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REMARKS", "remarks", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "BUS PASS OR TICKET", "busPassOrTicket", "SET_OF_CODES", "B", "1", "", List.of("P:PASS", "T:TICKET"), false));
    list.add(new FileManDD.FieldSpec("53", "BUS PASS EXPIRATION DATE", "busPassExpirationDate", "DATE_FM", "B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COMMON CARRIER DATE REIMBURSED", "commonCarrierDateReimbursed", "DATE_FM", "C", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55", "COMMON CARRIER FEE", "commonCarrierFee", "NUMBER", "C", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55.1", "COMMON CARRIER REQUIRED", "commonCarrierRequired", "SET_OF_CODES", "C", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("56", "TYPE OF CLAIM", "typeOfClaim", "SET_OF_CODES", "0", "15", "", List.of("M:MILEAGE", "S:SPECIAL MODE"), true));
    list.add(new FileManDD.FieldSpec("57", "SPECIAL MODE OF TRANSPORTATION", "specialModeOfTransportation", "POINTER", "SP", "1", "392.42", List.of(), true));
    list.add(new FileManDD.FieldSpec("58", "INVOICE NUMBER", "invoiceNumber", "STRING", "SP", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("59", "DATE INVOICE RECEIVED", "dateInvoiceReceived", "DATE_FM", "SP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "TOTAL INVOICE AMOUNT", "totalInvoiceAmount", "NUMBER", "SP", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("61", "BASE RATE FEE", "baseRateFee", "NUMBER", "SP", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "MILEAGE FEE", "mileageFee", "NUMBER", "SP", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "NO SHOW/NO LOAD FEE", "noShowNoLoadFee", "NUMBER", "SP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "WAIT TIME FEE", "waitTimeFee", "NUMBER", "SP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "EXTRA CREW FEE", "extraCrewFee", "NUMBER", "SP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "SPECIAL EQUIPMENT FEE", "specialEquipmentFee", "NUMBER", "SP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "SPECIAL MODE RT/ONE-WAY", "specialModeRtOneWay", "SET_OF_CODES", "SP", "11", "", List.of("R:ROUND TRIP", "O:ONE WAY"), true));
    list.add(new FileManDD.FieldSpec("68", "SPECIAL MODE TOTAL MILES", "specialModeTotalMiles", "NUMBER", "SP", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("69", "OTHER SM TRANSPORTATION", "otherSmTransportation", "STRING", "SP", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PRE-AUTHORIZED", "preAuthorized", "SET_OF_CODES", "SP", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("71", "SPECIAL MODE VENDOR", "specialModeVendor", "POINTER", "SP", "14", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("72", "SPECIAL MODE OTHER REMARKS", "specialModeOtherRemarks", "STRING", "SP", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "SP MODE DEPARTURE ADDRESS1", "spModeDepartureAddress1", "STRING", "SPAD", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("74", "SP MODE DEPARTURE ADDRESS2", "spModeDepartureAddress2", "STRING", "SPAD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "SP MODE DEPARTURE CITY", "spModeDepartureCity", "STRING", "SPAD", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("76", "SP MODE DEPARTURE STATE", "spModeDepartureState", "POINTER", "SPAD", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("77", "SP MODE DEPARTURE ZIP CODE", "spModeDepartureZipCode", "STRING", "SPAD", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("78", "SP MODE DESTINATION 1", "spModeDestination1", "STRING", "SPAD", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("79", "SP MODE DESTINATION 2", "spModeDestination2", "STRING", "SPAD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SP MODE DESTINATION 3", "spModeDestination3", "STRING", "SPAD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SP MODE DESTINATION CITY", "spModeDestinationCity", "STRING", "SPAD", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("82", "SP MODE DESTINATION STATE", "spModeDestinationState", "POINTER", "SPAD", "10", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("83", "SP MODE DESTINATION ZIP CODE", "spModeDestinationZipCode", "STRING", "SPAD", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("84", "PRE-AUTHORIZED BY", "preAuthorizedBy", "POINTER", "SP", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "SPECIAL MODE CLAIM AUTHORIZED", "specialModeClaimAuthorized", "SET_OF_CODES", "SP", "15", "", List.of("1:YES", "0:NO"), false));
  }

  private static void addFields_392_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("86", "DATE/TIME AUTHORIZED", "dateTimeAuthorized", "DATE_FM", "SP", "17", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(81);
    addFields_392_0(list);
    addFields_392_1(list);
    return new FileManDD.FileSchema("392", "BENEFICIARY TRAVEL CLAIM", "^DGBT(392,", List.copyOf(list));
  }

  private static void addFields_392_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CITY OR TOWN", "cityOrTown", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATE", "state", "POINTER", "0", "2", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT MILEAGE", "defaultMileage", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ZIP", "zip", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "* ADDITIONAL INFORMATION", "additionalInformation", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "* MOST ECON/PUBLIC TRANS. COST", "mostEconPublicTransCost", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DIVISION MILEAGE", "divisionMileage", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_392_1_0(list);
    return new FileManDD.FileSchema("392.1", "BENEFICIARY TRAVEL DISTANCE", "^DGBT(392.1,", List.copyOf(list));
  }

  private static void addFields_392_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE CERTIFIED", "dateCertified", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ELIGIBLE", "eligible", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("4", "AMOUNT CERTIFIED", "amountCertified", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EDITED BY", "editedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST EDITED", "lastEdited", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ADDRESS LINE [1]", "addressLine1", "STRING", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ADDRESS LINE [2]", "addressLine2", "STRING", "A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ADDRESS LINE [3]", "addressLine3", "STRING", "A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CITY", "city", "STRING", "A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATE", "state", "POINTER", "A", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ZIP", "zip", "STRING", "A", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COUNTY CODE", "countyCode", "STRING", "A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MEANS TEST STATUS", "meansTestStatus", "STRING", "A", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PRIMARY ELIGIBILITY", "primaryEligibility", "STRING", "A", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_392_2_0(list);
    return new FileManDD.FileSchema("392.2", "BENEFICIARY TRAVEL CERTIFICATION", "^DGBT(392.2,", List.copyOf(list));
  }

  private static void addFields_392_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCOUNT", "account", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCOUNT NUMBER", "accountNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE DATE", "activeDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACCOUNT TYPE", "accountType", "SET_OF_CODES", "0", "5", "", List.of("1:EMERGENCIES", "2:INTERFACILITY", "3:SPECIAL MODE", "4:ALL OTHER", "5:C&P EXAMS"), true));
  }

  private static FileManDD.FileSchema buildSchema_392_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_392_3_0(list);
    return new FileManDD.FileSchema("392.3", "BENEFICIARY TRAVEL ACCOUNT", "^DGBT(392.3,", List.copyOf(list));
  }

  private static void addFields_392_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "MODE OF TRANSPORTATION", "modeOfTransportation", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_392_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_392_4_0(list);
    return new FileManDD.FileSchema("392.4", "BENEFICIARY TRAVEL MODE OF TRANSPORTATION", "^DGBT(392.4,", List.copyOf(list));
  }

  private static void addFields_393_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF DEFICIENCY", "typeOfDeficiency", "POINTER", "0", "2", "393.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EVENT DATE", "eventDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ADMISSION", "admission", "POINTER", "0", "4", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LOCATION", "location", "POINTER", "0", "5", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "DIVISION", "division", "POINTER", "0", "6", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "SPECIALTY", "specialty", "POINTER", "0", "7", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "SERVICE", "service", "POINTER", "0", "8", "393.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "PRIMARY PHYSICIAN", "primaryPhysician", "POINTER", "0", "9", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "STATUS", "status", "POINTER", "0", "11", "393.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "PHYSICIAN RESPONSIBLE", "physicianResponsible", "POINTER", "0", "12", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "INPATIENT REPORT?", "inpatientReport", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".14", "PHYSICIAN FOR DEFICIENCY", "physicianForDeficiency", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "DATE DICTATED", "dateDictated", "DATE_FM", "DT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "DICTATED BY", "dictatedBy", "POINTER", "DT", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "DATE TRANSCRIBED", "dateTranscribed", "DATE_FM", "DT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "TRANSCRIBED BY", "transcribedBy", "POINTER", "DT", "4", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "DATE SIGNED", "dateSigned", "DATE_FM", "DT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "SIGNED BY", "signedBy", "POINTER", "DT", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "DATE REVIEWED", "dateReviewed", "DATE_FM", "DT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "REVIEWED BY", "reviewedBy", "POINTER", "DT", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "COMMENTS", "comments", "STRING", "MSG", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_393_0(list);
    return new FileManDD.FileSchema("393", "INCOMPLETE RECORDS", "^VAS(393,", List.copyOf(list));
  }

  private static void addFields_393_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_393_1_0(list);
    return new FileManDD.FileSchema("393.1", "MAS SERVICE", "^DG(393.1,", List.copyOf(list));
  }

  private static void addFields_393_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_393_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_393_2_0(list);
    return new FileManDD.FileSchema("393.2", "IRT STATUS", "^DG(393.2,", List.copyOf(list));
  }

  private static void addFields_393_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DAYS FOR DICTATION", "daysForDictation", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DAYS FOR SIGNATURE", "daysForSignature", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DAYS FOR REVIEW", "daysForReview", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CATEGORY", "category", "POINTER", "0", "6", "393.41", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "TRACK DEFICIENCY", "trackDeficiency", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".08", "STANDARD DEFICIENCY?", "standardDeficiency", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "UNEDITABLE DEFICIENCY", "uneditableDeficiency", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_393_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_393_3_0(list);
    return new FileManDD.FileSchema("393.3", "IRT TYPE OF DEFICIENCY", "^VAS(393.3,", List.copyOf(list));
  }

  private static void addFields_393_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY ORDER", "displayOrder", "NUMBER", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_393_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_393_41_0(list);
    return new FileManDD.FileSchema("393.41", "TYPE OF CATEGORY", "^VAS(393.41,", List.copyOf(list));
  }

  private static void addFields_40_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUM", "num", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "INSTITUTION FILE POINTER", "institutionFilePointer", "POINTER", "0", "7", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PRINT WRISTBANDS", "printWristbands", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EMPLOYEE HEALTH COUNTS", "employeeHealthCounts", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OUTPATIENT ONLY", "outpatientOnly", "SET_OF_CODES", "0", "3", "", List.of("1:OUTPATIENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT 'AA'<96' ON G&L", "printAa96OnGL", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT 'AA' ON G&L", "printAaOnGL", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "NHCU/DOM/HOSP G&L", "nhcuDomHospGL", "SET_OF_CODES", "0", "6", "", List.of("0:COMBINED", "1:SEPARATE"), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT 1010 PRINTER", "default1010Printer", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DEFAULT DRUG PROFILE PRINTER", "defaultDrugProfilePrinter", "STRING", "DEV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT ROUTING SLIP PRINTER", "defaultRoutingSlipPrinter", "STRING", "DEV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "DIVISION PTF PRINTER", "divisionPtfPrinter", "STRING", "DEV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CENSUS DATE", "censusDate", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.01", "PRF ASSIGNMENT OWNERSHIP", "prfAssignmentOwnership", "SET_OF_CODES", "PRF", "1", "", List.of("1:ENABLED", "0:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("26.02", "PRF OWNERSHIP EDITED", "prfOwnershipEdited", "DATE_FM", "PRF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.03", "PRF OWNERSHIP EDITED BY", "prfOwnershipEditedBy", "POINTER", "PRF", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "ADDRESS LOCATION ON LETTERS", "addressLocationOnLetters", "SET_OF_CODES", "LTR", "1", "", List.of("1:BOTTOM", "0:TOP"), false));
    list.add(new FileManDD.FieldSpec("30.02", "OP LAB TEST START TIME", "opLabTestStartTime", "STRING", "LTR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "OP EKG START TIME", "opEkgStartTime", "STRING", "LTR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.04", "OP X-RAY START TIME", "opXRayStartTime", "STRING", "LTR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.01", "DISPLAY MEANS TEST REQUIRED", "displayMeansTestRequired", "SET_OF_CODES", "MT", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35.02", "MEANS TEST TEXT", "meansTestText", "STRING", "MT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.03", "DISPLAY MEANS TEST REQ IF GUI", "displayMeansTestReqIfGui", "SET_OF_CODES", "MT", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "OP VISIT DATE", "opVisitDate", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "TREATING SPECIALTY", "treatingSpecialty", "MULTIPLE", "TS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "TRACK INCOMPLETE SUMMARIES?", "trackIncompleteSummaries", "SET_OF_CODES", "DT", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.02", "DEFAULT PRIMARY PHYSICIAN", "defaultPrimaryPhysician", "SET_OF_CODES", "DT", "2", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.03", "ARE REPORTS REVIEWED?", "areReportsReviewed", "SET_OF_CODES", "DT", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.04", "DEFAULT REVIEWING PHYSICIAN", "defaultReviewingPhysician", "SET_OF_CODES", "DT", "4", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.05", "TRACK OUTPATIENT OP REPORTS?", "trackOutpatientOpReports", "SET_OF_CODES", "DT", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.06", "DAYS FOR DICTATION", "daysForDictation", "NUMBER", "DT", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.07", "DAYS FOR SIGNATURE", "daysForSignature", "NUMBER", "DT", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.08", "DAYS FOR REVIEW", "daysForReview", "NUMBER", "DT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.09", "INCOMPLETE SUMMARIES MESSAGE", "incompleteSummariesMessage", "STRING", "DT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "DEFAULT PHYS. FOR SIGNATURE", "defaultPhysForSignature", "SET_OF_CODES", "DT", "10", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.2", "STD. DEFIC. FOR SHORT FORMS?", "stdDeficForShortForms", "SET_OF_CODES", "DT", "11", "", List.of("1:YES", "0:N"), true));
    list.add(new FileManDD.FieldSpec("100.3", "DEFAULT MEDICAL RECORD TYPE", "defaultMedicalRecordType", "POINTER", "DT", "12", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("900.01", "RAI SUBSCRIPTION NUMBER", "raiSubscriptionNumber", "POINTER", "RAI", "1", "774", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_40_8_0(list);
    return new FileManDD.FileSchema("40.8", "MEDICAL CENTER DIVISION", "^DG(40.8,", List.copyOf(list));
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

  private static void addFields_405_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION TYPE", "transactionType", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MOVEMENT TYPE", "movementType", "POINTER", "0", "3", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "ASK SPECIALTY AT MOVEMENT?", "askSpecialtyAtMovement", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".07", "PRINT NAME", "printName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CAN ONLY FOLLOW MOVEMENT(S)", "canOnlyFollowMovementS", "MULTIPLE", "F", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_405_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_405_1_0(list);
    return new FileManDD.FileSchema("405.1", "FACILITY MOVEMENT TYPE", "^DG(405.1,", List.copyOf(list));
  }

  private static void addFields_405_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION TYPE", "transactionType", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ASK SPECIALTY AT MOVEMENT?", "askSpecialtyAtMovement", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "ASK FACILITY ON MOVEMENT?", "askFacilityOnMovement", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".07", "MODULE GENERATED/SELECTABLE?", "moduleGeneratedSelectable", "SET_OF_CODES", "0", "7", "", List.of("0:MODULE GENERATED", "1:SELECTABLE"), true));
    list.add(new FileManDD.FieldSpec(".08", "PTF DISCHARGE CODE", "ptfDischargeCode", "SET_OF_CODES", "0", "8", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), true));
    list.add(new FileManDD.FieldSpec("10", "CAN ONLY FOLLOW MOVEMENT(S)", "canOnlyFollowMovementS", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESCRIPTION", "description", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50.01", "ABSENCE MOVEMENT?", "absenceMovement", "SET_OF_CODES", "E", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.02", "CAN MOVEMENT FOLLOW ADMISSION?", "canMovementFollowAdmission", "SET_OF_CODES", "E", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.03", "ASIH MOVEMENT?", "asihMovement", "SET_OF_CODES", "E", "3", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_405_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_405_2_0(list);
    return new FileManDD.FileSchema("405.2", "MAS MOVEMENT TYPE", "^DG(405.2,", List.copyOf(list));
  }

  private static void addFields_405_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_405_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_405_3_0(list);
    return new FileManDD.FileSchema("405.3", "MAS MOVEMENT TRANSACTION TYPE", "^DG(405.3,", List.copyOf(list));
  }

  private static void addFields_405_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "POINTER", "0", "2", "405.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "CURRENTLY OUT-OF-SERVICE?", "currentlyOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "WARD(S) WHICH CAN ASSIGN", "wardSWhichCanAssign", "MULTIPLE", "W", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "OUT-OF-SERVICE DATE", "outOfServiceDate", "MULTIPLE", "I", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_405_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_405_4_0(list);
    return new FileManDD.FileSchema("405.4", "ROOM-BED", "^DG(405.4,", List.copyOf(list));
  }

  private static void addFields_405_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_405_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_405_5_0(list);
    return new FileManDD.FileSchema("405.5", "MAS OUT-OF-SERVICE", "^DG(405.5,", List.copyOf(list));
  }

  private static void addFields_405_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_405_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_405_6_0(list);
    return new FileManDD.FileSchema("405.6", "ROOM-BED DESCRIPTION", "^DG(405.6,", List.copyOf(list));
  }

  private static void addFields_406_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_406_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_406_41_0(list);
    return new FileManDD.FileSchema("406.41", "LODGING REASON", "^DG(406.41,", List.copyOf(list));
  }

  private static void addFields_407_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LINES/MSG FIXED LENGTH RECORD", "linesMsgFixedLengthRecord", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LINES/MSG VARIABLE LENGTH REC", "linesMsgVariableLengthRec", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MAIL ROUTER", "mailRouter", "MULTIPLE", "R", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_407_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_407_7_0(list);
    return new FileManDD.FileSchema("407.7", "TRANSMISSION ROUTERS", "^VAT(407.7,", List.copyOf(list));
  }

  private static void addFields_408_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RUN DATE", "runDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPORT MONTH/YR", "reportMonthYr", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "REPORT RANGE", "reportRange", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SITE CODE", "siteCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REPORT TYPE", "reportType", "SET_OF_CODES", "0", "5", "", List.of("1:OPC VISITS", "2:DISCHARGES", "3:OPC RESEARCH", "4:OPC 10/10 VISITS"), false));
    list.add(new FileManDD.FieldSpec("5", "*TRANSMISSION", "transmission", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "ELAPSED TIME", "elapsedTime", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE DATE", "messageDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "MESSAGE ID", "messageId", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "REMOTE MESSAGE ID", "remoteMessageId", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ELIGIBILITY", "eligibility", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PTS REMAINING", "ptsRemaining", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DUZ", "duz", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMPLETED?", "completed", "SET_OF_CODES", "2", "4", "", List.of("0:PENDING", "1:COMPLETE", "2:NEW"), false));
  }

  private static FileManDD.FileSchema buildSchema_408() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_408_0(list);
    return new FileManDD.FileSchema("408", "DISCRETIONARY WORKLOAD", "^VAT(408,", List.copyOf(list));
  }

  private static void addFields_408_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".03", "SEX", "sex", "SET_OF_CODES", "0", "3", "", List.of("M:MALE", "F:FEMALE", "E:EITHER"), true));
    list.add(new FileManDD.FieldSpec(".04", "ALLOWABLE FOR MEANS TEST?", "allowableForMeansTest", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_408_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_408_11_0(list);
    return new FileManDD.FileSchema("408.11", "RELATIONSHIP", "^DG(408.11,", List.copyOf(list));
  }

  private static void addFields_408_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "RELATIONSHIP", "relationship", "POINTER", "0", "2", "408.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PERSON", "person", "POINTER", "0", "3", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("75", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_408_12_0(list);
    return new FileManDD.FileSchema("408.12", "PATIENT RELATION", "^DGPR(408.12,", List.copyOf(list));
  }

  private static void addFields_408_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX", "sex", "SET_OF_CODES", "0", "2", "", List.of("M:MALE", "F:FEMALE"), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PSEUDO SSN REASON", "pseudoSsnReason", "SET_OF_CODES", "0", "10", "", List.of("R:REFUSED TO PROVIDE", "S:SSN UNKNOWN/FOLLOW-UP REQUIRED", "N:NO SSN ASSIGNED"), true));
    list.add(new FileManDD.FieldSpec(".11", "SSN VERIFICATION STATUS", "ssnVerificationStatus", "SET_OF_CODES", "0", "11", "", List.of("4:VERIFIED", "2:INVALID"), false));
    list.add(new FileManDD.FieldSpec("1.1", "MAIDEN NAME", "maidenName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "CITY", "city", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "STATE", "state", "POINTER", "1", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "ZIP", "zip", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "TELEPHONE NUMBER", "telephoneNumber", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "SPOUSE ADDR LAST DT/TM UPDATED", "spouseAddrLastDtTmUpdated", "DATE_FM", "1", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_408_13_0(list);
    return new FileManDD.FileSchema("408.13", "INCOME PERSON", "^DGPR(408.13,", List.copyOf(list));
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

  private static void addFields_408_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INDIVIDUAL ANNUAL INCOME", "individualAnnualIncome", "POINTER", "0", "2", "408.21", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "MARRIED LAST CALENDAR YEAR", "marriedLastCalendarYear", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".06", "LIVED WITH PATIENT", "livedWithPatient", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "AMOUNT CONTRIBUTED TO SPOUSE", "amountContributedToSpouse", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DEPENDENT CHILDREN", "dependentChildren", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "INCAPABLE OF SELF-SUPPORT", "incapableOfSelfSupport", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "CONTRIBUTED TO SUPPORT", "contributedToSupport", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "CHILD HAD INCOME", "childHadIncome", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "INCOME AVAILABLE TO YOU", "incomeAvailableToYou", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "NUMBER OF DEPENDENT CHILDREN", "numberOfDependentChildren", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "MARRIED THIS YEAR", "marriedThisYear", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "LIVING WITH PATIENT", "livingWithPatient", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "RESIDING IN THE COMMUNITY", "residingInTheCommunity", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "LEGALLY SEPARATED", "legallySeparated", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "CHILD 18-23 IN SCHOOL", "child1823InSchool", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".19", "AMOUNT CONTRIBUTED TO CHILD", "amountContributedToChild", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "CONTRIBUTED TO SPOUSAL SUPPORT", "contributedToSpousalSupport", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "ANNUAL MEANS TEST", "annualMeansTest", "POINTER", "MT", "1", "408.31", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_408_22_0(list);
    return new FileManDD.FileSchema("408.22", "INCOME RELATION", "^DGMT(408.22,", List.copyOf(list));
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

  private static void addFields_408_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("1:REGISTER A PATIENT", "2:COLLATERAL OF PATIENT", "3:RECORD CREATED BY HEC", "4:VBA AUTO REGISTRATION"), true));
    list.add(new FileManDD.FieldSpec(".03", "CODE", "code", "NUMBER", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_408_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_408_43_0(list);
    return new FileManDD.FileSchema("408.43", "PATIENT REGISTRATION ONLY REASON", "^DG(408.43,", List.copyOf(list));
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

  private static void addFields_41_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUNDAY", "sunday", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "MONDAY", "monday", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "TUESDAY", "tuesday", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "WEDNESDAY", "wednesday", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "THURSDAY", "thursday", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "FRIDAY", "friday", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "SATURDAY", "saturday", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DIVISION", "division", "POINTER", "0", "9", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIALYSIS DATE", "dialysisDate", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_41_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_41_2_0(list);
    return new FileManDD.FileSchema("41.2", "DIALYSIS PATIENT", "^DG(41.2,", List.copyOf(list));
  }

  private static void addFields_41_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE CHANGED", "dateChanged", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_41_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_41_41_0(list);
    return new FileManDD.FileSchema("41.41", "PRE-REGISTRATION AUDIT", "^DGS(41.41,", List.copyOf(list));
  }

  private static void addFields_41_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DIVISION", "division", "POINTER", "0", "2", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SSN", "ssn", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PHONE", "phone", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LAST UPDATED", "lastUpdated", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CALLED", "called", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "APPT CLINIC", "apptClinic", "POINTER", "0", "7", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "APPT DATE/TIME", "apptDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MEDICAL SERVICE", "medicalService", "SET_OF_CODES", "1", "1", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "R:REHAB MEDICINE", "N:NEUROLOGY", "0:NONE"), false));
  }

  private static FileManDD.FileSchema buildSchema_41_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_41_42_0(list);
    return new FileManDD.FileSchema("41.42", "PRE-REGISTRATION CALL LIST", "^DGS(41.42,", List.copyOf(list));
  }

  private static void addFields_41_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE CALLED", "dateCalled", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("B:BUSY", "C:CONNECTED", "D:DEATH", "K:CALL BACK", "M:LEFT CALLBACK MESSAGE", "N:NO ANSWER", "P:NO PHONE", "T:DON'T CALL", "U:UNCOOPERATIVE", "V:PREVIOUSLY UPDATED", "W:WRONG NUMBER", "X:CHANGE INFORMATION"), true));
    list.add(new FileManDD.FieldSpec("4", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DIVISION", "division", "POINTER", "0", "5", "40.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_41_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_41_43_0(list);
    return new FileManDD.FileSchema("41.43", "PRE-REGISTRATION CALL LOG", "^DGS(41.43,", List.copyOf(list));
  }

  private static void addFields_41_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CENSUS", "census", "MULTIPLE", "C", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_41_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_41_9_0(list);
    return new FileManDD.FileSchema("41.9", "CENSUS", "^DG(41.9,", List.copyOf(list));
  }

  private static void addFields_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "DIVISION", "division", "POINTER", "0", "11", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".017", "SPECIALTY", "specialty", "POINTER", "0", "12", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BEDSECTION", "bedsection", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "NC:NON-COUNT"), true));
    list.add(new FileManDD.FieldSpec(".035", "RAI/MDS WARD", "raiMdsWard", "SET_OF_CODES", "0", "16", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".04", "PRINT WARD ON WRISTBAND", "printWardOnWristband", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "FY TARGET", "fyTarget", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SERIOUSLY ILL", "seriouslyIll", "SET_OF_CODES", "0", "14", "", List.of("1:INCLUDE ON SERIOUSLY ILL LIST"), false));
    list.add(new FileManDD.FieldSpec(".1", "TERMINAL", "terminal", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIMARY LOCATION", "primaryLocation", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "INTERMEDIATE MEDICINE - LTC", "intermediateMedicineLtc", "SET_OF_CODES", "0", "17", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".2", "CURRENTLY OUT-OF-SERVICE?", "currentlyOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "BEDS OUT-OF-SERVICE", "bedsOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "AUTHORIZED BEDS", "authorizedBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "OPERATING BEDS", "operatingBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "HOSPITAL LOCATION FILE POINTER", "hospitalLocationFilePointer", "POINTER", "44", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "AUTHORIZED BEDS DATE", "authorizedBedsDate", "MULTIPLE", "AUTH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "OUT-OF-SERVICE DATE", "outOfServiceDate", "MULTIPLE", "OOS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "G&L ORDER", "gLOrder", "NUMBER", "ORDER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "TOTALS", "totals", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("804", "G&L HEADER", "gLHeader", "STRING", "HEADER", "E1,89", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1490", "*ACUITY CLASS", "acuityClass", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1491", "*NSERV", "nserv", "SET_OF_CODES", "0", "7", "", List.of("1:MED", "2:SUR", "3:ICU", "4:PSY"), true));
  }

  private static FileManDD.FileSchema buildSchema_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_42_0(list);
    return new FileManDD.FileSchema("42", "WARD LOCATION", "^DIC(42,", List.copyOf(list));
  }

  private static void addFields_42_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "RE:RESPITE CARE"), true));
    list.add(new FileManDD.FieldSpec("4", "ASK PSYCHIATRIC QUESTIONS?", "askPsychiatricQuestions", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "BILLING RATE BEDSECTION", "billingRateBedsection", "POINTER", "0", "5", "399.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MPCR ACCOUNT", "mpcrAccount", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PTF CODE", "ptfCode", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_42_4_0(list);
    return new FileManDD.FileSchema("42.4", "SPECIALTY", "^DIC(42.4,", List.copyOf(list));
  }

  private static void addFields_42_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PATIENT", "patient", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_42_5_0(list);
    return new FileManDD.FileSchema("42.5", "WAIT LIST", "^DGWAIT(", List.copyOf(list));
  }

  private static void addFields_42_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "5", "", List.of("h:HOSPITAL", "n:NURSING HOME", "o:OUTPATIENT", "a:ALL"), true));
    list.add(new FileManDD.FieldSpec("6", "SC/NSC", "scNsc", "SET_OF_CODES", "0", "6", "", List.of("0:SC OR NSC", "1:NSC", "2:SC"), true));
    list.add(new FileManDD.FieldSpec("10", "ACTIVE", "active", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50", "SYNONYM", "synonym", "MULTIPLE", "S", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_42_55_0(list);
    return new FileManDD.FileSchema("42.55", "PRIORITY GROUPING", "^DIC(42.55,", List.copyOf(list));
  }

  private static void addFields_42_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AMIS MONTH/YEAR", "amisMonthYear", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SEGMENT", "segment", "MULTIPLE", "SE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_42_6_0(list);
    return new FileManDD.FileSchema("42.6", "AMIS 334-341", "^DGAM(334,", List.copyOf(list));
  }

  private static void addFields_42_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONTH/YR", "monthYr", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SEGMENT", "segment", "MULTIPLE", "SE", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_42_7_0(list);
    return new FileManDD.FileSchema("42.7", "AMIS 345&346", "^DGAM(345,", List.copyOf(list));
  }

  private static void addFields_42_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONTH-YEAR", "monthYear", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIVISION", "division", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_42_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_42_8_0(list);
    return new FileManDD.FileSchema("42.8", "AMIS 358", "^DGAM(358,", List.copyOf(list));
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

  private static void addFields_43_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.01", "OPT FEE", "optFee", "NUMBER", "MT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "MEDICINE (1-DAY)", "medicine1Day", "NUMBER", "MT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "SURGERY (1-DAY)", "surgery1Day", "NUMBER", "MT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "SPINAL CORD INJURY (1-DAY)", "spinalCordInjury1Day", "NUMBER", "MT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "PSYCHIATRY (1-DAY)", "psychiatry1Day", "NUMBER", "MT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "VA NHCU (1-DAY)", "vaNhcu1Day", "NUMBER", "MT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "INTERMEDIATE CARE (1-DAY)", "intermediateCare1Day", "NUMBER", "MT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "REHAB. MEDICINE (1-DAY)", "rehabMedicine1Day", "NUMBER", "MT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "BLIND REHAB (1-DAY)", "blindRehab1Day", "NUMBER", "MT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "NEUROLOGY (1-DAY)", "neurology1Day", "NUMBER", "MT", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "ALCOHOL/DRUG TREATMENT (1-DAY)", "alcoholDrugTreatment1Day", "NUMBER", "MT", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "$ PER WWU", "perWwu", "NUMBER", "PT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "COST FOR 1-DAY LOS", "costFor1DayLos", "NUMBER", "PT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "CENSUS PER DIEM COST", "censusPerDiemCost", "NUMBER", "PT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "HIGH OUTLIER COST PER DAY", "highOutlierCostPerDay", "NUMBER", "PT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "DEDUCTIBLE/VISIT", "deductibleVisit", "NUMBER", "BT", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "DEDUCTIBLE/MONTH", "deductibleMonth", "NUMBER", "BT", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.03", "MILEAGE RATE", "mileageRate", "NUMBER", "BT", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.04", "FISCAL SYMBOLS", "fiscalSymbols", "STRING", "BT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.05", "C&P REVIEW VISIT MILEAGE RATE", "cPReviewVisitMileageRate", "NUMBER", "BT", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "MONETARY AWARD(S)", "monetaryAwardS", "MULTIPLE", "MA", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_43_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_43_1_0(list);
    return new FileManDD.FileSchema("43.1", "MAS EVENT RATES", "^DG(43.1,", List.copyOf(list));
  }

  private static void addFields_43_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_43_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_43_11_0(list);
    return new FileManDD.FileSchema("43.11", "MAS AWARD", "^DG(43.11,", List.copyOf(list));
  }

  private static void addFields_43_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*REGULATION #", "regulation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CFR #", "cfr", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "NURSING HOME", "nursingHome", "SET_OF_CODES", "0", "5", "", List.of("1:USE FOR NH"), false));
    list.add(new FileManDD.FieldSpec("6", "EDR CODE", "edrCode", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_43_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_43_4_0(list);
    return new FileManDD.FileSchema("43.4", "VA ADMITTING REGULATION", "^DIC(43.4,", List.copyOf(list));
  }

  private static void addFields_43_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF CHANGE", "dateOfChange", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF CHANGE", "typeOfChange", "POINTER", "0", "2", "43.61", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OLD VALUE", "oldValue", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NEW VALUE", "newValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PATIENT", "patient", "POINTER", "0", "5", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ADMISSION THIS APPLIES TO", "admissionThisAppliesTo", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY PERSON", "entryPerson", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EARLIEST DATE TO CORRECT", "earliestDateToCorrect", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "TRANSFER DATE", "transferDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RECALCULATION DATE", "recalculationDate", "DATE_FM", "10", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_43_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_43_5_0(list);
    return new FileManDD.FileSchema("43.5", "G&L CORRECTIONS", "^DGS(43.5,", List.copyOf(list));
  }

  private static void addFields_43_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_43_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_43_61_0(list);
    return new FileManDD.FileSchema("43.61", "G&L TYPE OF CHANGE", "^DG(43.61,", List.copyOf(list));
  }

  private static void addFields_43_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ADT OPTION NAME", "adtOptionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IDENTIFIER", "identifier", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TEMPLATE FILE", "templateFile", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TEMPLATE TYPE", "templateType", "SET_OF_CODES", "0", "4", "", List.of("E:EDIT", "P:PRINT", "S:SORT"), true));
    list.add(new FileManDD.FieldSpec("5", "EDIT TEMPLATE NAME", "editTemplateName", "POINTER", "0", "5", ".402", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PRINT TEMPLATE NAME", "printTemplateName", "POINTER", "0", "6", ".4", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SORT TEMPLATE NAME", "sortTemplateName", "POINTER", "0", "7", ".401", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DISTRIBUTED TEMPLATE NAME", "distributedTemplateName", "STRING", "0", "8", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_43_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_43_7_0(list);
    return new FileManDD.FileSchema("43.7", "ADT TEMPLATE", "^DG(43.7,", List.copyOf(list));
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

  private static void addFields_45_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PTF CODE", "ptfCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "PRINT NAME", "printName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMIT TYPE", "admitType", "POINTER", "0", "3", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MEANS TEST X FLAG", "meansTestXFlag", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "STATION TYPE", "stationType", "MULTIPLE", "ST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PLACE OF ADMISSION", "placeOfAdmission", "SET_OF_CODES", "0", "11", "", List.of("1:HOSPITAL", "2:NHCU", "3:DOMICILIARY", "4:MILITARY HOSPITAL", "5:CNH"), true));
  }

  private static FileManDD.FileSchema buildSchema_45_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_45_1_0(list);
    return new FileManDD.FileSchema("45.1", "SOURCE OF ADMISSION", "^DIC(45.1,", List.copyOf(list));
  }

  private static void addFields_45_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NUMBER", "stationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION TYPE", "stationType", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION ID", "stationId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "NAME", "name", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATE", "state", "POINTER", "0", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DISTRICT", "district", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "COUNTY", "county", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_45_2_0(list);
    return new FileManDD.FileSchema("45.2", "PTF TRANSFERRING FACILITY", "^DGTF(", List.copyOf(list));
  }

  private static void addFields_45_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SPECIALTY", "specialty", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_45_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_45_3_0(list);
    return new FileManDD.FileSchema("45.3", "SURGICAL SPECIALTY", "^DIC(45.3,", List.copyOf(list));
  }

  private static void addFields_45_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DIALYSIS TYPE DESCRIPTION", "dialysisTypeDescription", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIALYSIS CODE NUMBER", "dialysisCodeNumber", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_4_0(list);
    return new FileManDD.FileSchema("45.4", "PTF DIALYSIS TYPE", "^DG(45.4,", List.copyOf(list));
  }

  private static void addFields_45_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENTRY CLERK", "entryClerk", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT DATE/TIME", "printDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE", "message", "WORD_PROCESSING", "M", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_5_0(list);
    return new FileManDD.FileSchema("45.5", "PTF MESSAGE", "^DGM(", List.copyOf(list));
  }

  private static void addFields_45_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "3", "", List.of("A:OUTPATIENT TREATMENT", "B:HOSPITAL CARE", "C:NURSING CARE"), false));
  }

  private static FileManDD.FileSchema buildSchema_45_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_6_0(list);
    return new FileManDD.FileSchema("45.6", "PLACE OF DISPOSITION", "^DIC(45.6,", List.copyOf(list));
  }

  private static void addFields_45_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_61_0(list);
    return new FileManDD.FileSchema("45.61", "PTF ABUSED SUBSTANCE", "^DIC(45.61,", List.copyOf(list));
  }

  private static void addFields_45_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ARCHIVE USER", "archiveUser", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ARCHIVE DATE", "archiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ARCHIVE STATUS", "archiveStatus", "SET_OF_CODES", "0", "4", "", List.of("1:ARCHIVED", "0:NOT ARCHIVED"), false));
    list.add(new FileManDD.FieldSpec(".05", "PURGE USER", "purgeUser", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PURGE DATE", "purgeDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PURGE STATUS", "purgeStatus", "SET_OF_CODES", "0", "7", "", List.of("1:PURGE DATA", "0:NOT PURGED"), false));
    list.add(new FileManDD.FieldSpec(".08", "SEARCH TEMPLATE", "searchTemplate", "POINTER", "0", "8", ".401", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "# OF RECORDS", "ofRecords", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "START DATE", "startDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "END DATE", "endDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ARCHIVE/PURGE DATA", "archivePurgeData", "WORD_PROCESSING", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_45_62_0(list);
    return new FileManDD.FileSchema("45.62", "PTF ARCHIVE/PURGE HISTORY FILE", "^DGP(45.62,", List.copyOf(list));
  }

  private static void addFields_45_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "POSITION", "position", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_64_0(list);
    return new FileManDD.FileSchema("45.64", "PTF AUSTIN ERROR CODES", "^DGP(45.64,", List.copyOf(list));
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

  private static void addFields_45_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*SUFFIXES", "suffixes", "MULTIPLE", "SU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SUFFIX PTR", "suffixPtr", "MULTIPLE", "S", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_45_81_0(list);
    return new FileManDD.FileSchema("45.81", "STATION TYPE", "^DIC(45.81,", List.copyOf(list));
  }

  private static void addFields_45_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INTERPRETATION", "interpretation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EARLIEST DATE OF ADMISSION", "earliestDateOfAdmission", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EARLIEST DATE OF BIRTH", "earliestDateOfBirth", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LATEST DATE OF BIRTH", "latestDateOfBirth", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EARLIEST AGE", "earliestAge", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATION TYPE", "stationType", "MULTIPLE", "ST", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_45_82_0(list);
    return new FileManDD.FileSchema("45.82", "CATEGORY OF BENEFICIARY", "^DIC(45.82,", List.copyOf(list));
  }

  private static void addFields_45_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PTF RECORD", "ptfRecord", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_83_0(list);
    return new FileManDD.FileSchema("45.83", "PTF RELEASE", "^DGP(45.83,", List.copyOf(list));
  }

  private static void addFields_45_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PTF RECORD", "ptfRecord", "POINTER", "0", "1", "45", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMISSION DATE", "admissionDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLOSE OUT DATE", "closeOutDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LAST CLOSED OUT BY", "lastClosedOutBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RELEASE DATE", "releaseDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RELEASED BY", "releasedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRG", "drg", "POINTER", "0", "6", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STORED(0)", "stored0", "STRING", "10", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STORED(.11)", "stored11", "STRING", ".11", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STORED(.52)", "stored52", "STRING", ".52", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STORED(.321)", "stored321", "STRING", ".321", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "STORED(.32)", "stored32", "STRING", ".32", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STORED(57)", "stored57", "STRING", "57", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STORED(.3)", "stored3", "STRING", ".3", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_45_84_0(list);
    return new FileManDD.FileSchema("45.84", "PTF CLOSE OUT", "^DGP(45.84,", List.copyOf(list));
  }

  private static void addFields_45_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ADMISSION ENTRY", "admissionEntry", "POINTER", "0", "3", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CENSUS DATE", "censusDate", "POINTER", "0", "4", "45.86", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "WARD ON CENSUS DATE", "wardOnCensusDate", "POINTER", "0", "6", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PTF NUMBER", "ptfNumber", "POINTER", "0", "12", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CENSUS STATUS", "censusStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "CENSUS RECORD NUMBER", "censusRecordNumber", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_45_85_0(list);
    return new FileManDD.FileSchema("45.85", "CENSUS WORKFILE", "^DG(45.85,", List.copyOf(list));
  }

  private static void addFields_45_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLOSEOUT DATE", "closeoutDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OK TO XMIT PTF TRANSACTIONS", "okToXmitPtfTransactions", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CURRENTLY ACTIVE?", "currentlyActive", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "CENSUS PERIOD START DATE", "censusPeriodStartDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WORKFILE LAST UPDATED", "workfileLastUpdated", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_86_0(list);
    return new FileManDD.FileSchema("45.86", "PTF CENSUS DATE", "^DG(45.86,", List.copyOf(list));
  }

  private static void addFields_45_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE INITIATED", "dateInitiated", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAIL MSG #", "mailMsg", "POINTER", "0", "3", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BLOCK", "block", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SSN", "ssn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ADMISSION DATE/TIME", "admissionDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADMITTING FACILITY/SUFFIX", "admittingFacilitySuffix", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "REQUESTING FACILITY/SUFFIX", "requestingFacilitySuffix", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PATIENT", "patient", "POINTER", "0", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ADMITTING INSTITUTION", "admittingInstitution", "POINTER", "0", "10", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_45_87_0(list);
    return new FileManDD.FileSchema("45.87", "PTF TRANSACTION REQUEST LOG", "^DGP(45.87,", List.copyOf(list));
  }

  private static void addFields_45_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FLAG", "flag", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_88_0(list);
    return new FileManDD.FileSchema("45.88", "PTF EXPANDED CODE CATEGORY", "^DIC(45.88,", List.copyOf(list));
  }

  private static void addFields_45_89_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "POINTER", "0", "1", "45.88", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIAGNOSIS/PROCEDURE CODE", "diagnosisProcedureCode", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ABUSED SUBSTANCE DEFAULT", "abusedSubstanceDefault", "POINTER", "0", "4", "45.61", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ICD VERSION", "icdVersion", "POINTER", "0", "5", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "NAME", "name", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_89() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_45_89_0(list);
    return new FileManDD.FileSchema("45.89", "PTF EXPANDED CODE", "^DIC(45.89,", List.copyOf(list));
  }

  private static void addFields_45_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ASSESSMENT DATE", "assessmentDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SSN", "ssn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEX", "sex", "SET_OF_CODES", "0", "4", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("5", "YEAR OF BIRTH", "yearOfBirth", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ASSESSMENT PURPOSE", "assessmentPurpose", "SET_OF_CODES", "0", "6", "", List.of("1:ADMISSION/TRANSFER", "2:SEMI-ANNUAL CENSUS", "3:CONTRACT NURSING HOME"), true));
    list.add(new FileManDD.FieldSpec("7", "DATE OF ADMISSION/TRANSFER IN", "dateOfAdmissionTransferIn", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MEDICAL CENTER", "medicalCenter", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "BED SECTION", "bedSection", "SET_OF_CODES", "0", "9", "", List.of("I:INTERMEDIATE MEDICINE", "N:NHCU"), false));
    list.add(new FileManDD.FieldSpec("10", "TRACHEOSTOMY CARE/SUCTIONING", "tracheostomyCareSuctioning", "SET_OF_CODES", "0", "10", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "SUCTIONING-GENERAL(DAILY)", "suctioningGeneralDaily", "SET_OF_CODES", "0", "11", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "OXYGEN(DAILY)", "oxygenDaily", "SET_OF_CODES", "0", "12", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "RESPIRATORY CARE", "respiratoryCare", "SET_OF_CODES", "0", "13", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "TUBE FEEDING", "tubeFeeding", "SET_OF_CODES", "0", "14", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "PARENTERAL FEEDING", "parenteralFeeding", "SET_OF_CODES", "0", "15", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "WOUND CARE", "woundCare", "SET_OF_CODES", "0", "16", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "CHEMOTHERAPY", "chemotherapy", "SET_OF_CODES", "0", "17", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "TRANSFUSIONS", "transfusions", "SET_OF_CODES", "0", "18", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "DIALYSIS/APHORESIS", "dialysisAphoresis", "SET_OF_CODES", "0", "19", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "RADIATION THERAPY", "radiationTherapy", "SET_OF_CODES", "0", "20", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "TUBE FEEDING ROUTE", "tubeFeedingRoute", "SET_OF_CODES", "0", "21", "", List.of("1:1> N/A - NOT TUBE FED", "2:2> NASOGASTRIC", "3:3> NASODUODENAL", "4:4> NASOJEJUNAL", "5:5> ESOPHAGOSTOMY", "6:6> JEJUNOSTOMY", "7:7> GASTROSTOMY"), false));
    list.add(new FileManDD.FieldSpec("22", "RESERVED1", "reserved1", "SET_OF_CODES", "0", "22", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "DECUBITUS LEVEL", "decubitusLevel", "SET_OF_CODES", "0", "23", "", List.of("0:NO REDDENED SKIN", "1:REDDENED SKIN,POTENTIAL BREAKDOWN", "2:SUPERFICIAL LAYER OF BROKEN OR BLISTERED SKIN", "3:SUBCUTANEOUS SKIN BROKEN DOWN", "4:NECROTIC BREAKDOWN", "5:AT LEVEL 4,DOES NOT FULFILL QUALIFIERS"), false));
    list.add(new FileManDD.FieldSpec("24", "COMATOSE", "comatose", "SET_OF_CODES", "0", "24", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEHYDRATION", "dehydration", "SET_OF_CODES", "0", "25", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "INTERNAL BLEEDING", "internalBleeding", "SET_OF_CODES", "0", "26", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "STASIS ULCER", "stasisUlcer", "SET_OF_CODES", "0", "27", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "TERMINALLY ILL", "terminallyIll", "SET_OF_CODES", "0", "28", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "RESERVE2", "reserve2", "SET_OF_CODES", "0", "29", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "RESERVE3", "reserve3", "SET_OF_CODES", "0", "30", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "RESERVE4", "reserve4", "SET_OF_CODES", "0", "31", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "QUADRIPLEGIA", "quadriplegia", "SET_OF_CODES", "0", "32", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "MULTIPLE SCLEROSIS", "multipleSclerosis", "SET_OF_CODES", "0", "33", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "URINARY TRACT INFECTION", "urinaryTractInfection", "SET_OF_CODES", "0", "34", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "HEMIPLEGIA", "hemiplegia", "SET_OF_CODES", "0", "35", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "RESERVE5", "reserve5", "SET_OF_CODES", "0", "36", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "RESERVE6", "reserve6", "SET_OF_CODES", "0", "37", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "RESERVE7", "reserve7", "SET_OF_CODES", "0", "38", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "RESERVE8", "reserve8", "SET_OF_CODES", "0", "39", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "EATING", "eating", "SET_OF_CODES", "0", "40", "", List.of("1:1> FEEDS SELF", "2:2> INTERMITTENT SUPERVISION", "3:3> CONTINUED HELP", "4:4> HAND FED", "5:5> TUBE FED"), false));
    list.add(new FileManDD.FieldSpec("41", "MOBILITY", "mobility", "SET_OF_CODES", "0", "41", "", List.of("1:1> WALKS,NO SUPERVISION", "2:2> WALKS,INTERMITTENT SUPERVISION", "3:3> WALKS,CONSTANT SUPERVISION", "4:4> WHEELS,NO SUPERVISION", "5:5> WHEELED"), false));
    list.add(new FileManDD.FieldSpec("42", "TRANSFER", "transfer", "SET_OF_CODES", "0", "42", "", List.of("1:1> NO SUPERVISION", "2:2> INTERMITTENT SUPERVISION", "3:3> ASSISTANCE OF 1 PERSON", "4:4> ASSISTANCE OF 2 PEOPLE", "5:5> CANNOT GET OUT OF BED"), false));
    list.add(new FileManDD.FieldSpec("43", "TOILETING", "toileting", "SET_OF_CODES", "0", "43", "", List.of("1:1> NO SUPERVISION", "2:2> INTERMITTENT SUPERVISION", "3:3> CONTINENT,REQUIRES SUPERVISION", "4:4> INCONTINENT,NOT TAKEN TO TOILET", "5:5> INCONTINENT,TAKEN TO TOILET"), false));
    list.add(new FileManDD.FieldSpec("44", "VERBAL DISRUPTION", "verbalDisruption", "SET_OF_CODES", "0", "44", "", List.of("1:1> NONE IN PAST 4 WEEKS", "2:2> 1-3 TIMES IN PAST 4 WEEKS", "3:3> SHORT LIVED AT LEAST ONCE A WEEK", "4:4> UNPREDICTABLE", "5:5> AT LEVEL 4,DOES NOT FULFILL QUALIFIERS"), false));
    list.add(new FileManDD.FieldSpec("45", "PHYSICAL AGGRESSION", "physicalAggression", "SET_OF_CODES", "0", "45", "", List.of("1:1> NONE IN PAST 4 WEEKS", "2:2> UNPREDICTABLE IN PAST 4 WEEKS", "3:3> PREDICTABLE DURING SPECIFIC ROUTINES", "4:4> UNPREDICTABLE,AT LEAST ONCE A WEEK", "5:5> AT LEVEL 4,DOES NOT FULFILL QUALIFIERS"), false));
    list.add(new FileManDD.FieldSpec("46", "DISRUPTIVE BEHAVIOR", "disruptiveBehavior", "SET_OF_CODES", "0", "46", "", List.of("1:1> NONE IN PAST 4 WEEKS", "2:2> NOT DISRUPTIVE TO OTHERS", "3:3> DISRUPTIVE IN PAST 4 WEEKS", "4:4> AT LEAST ONCE A WEEK", "5:5> AT LEVEL 4,DOES NOT FULFILL QUALIFIERS"), false));
    list.add(new FileManDD.FieldSpec("47", "HALLUCINATIONS", "hallucinations", "SET_OF_CODES", "0", "47", "", List.of("1:NO", "2:YES", "3:YES,BUT DOES NOT FULFILL THE QUALIFIERS"), false));
    list.add(new FileManDD.FieldSpec("48", "PHYSICAL THERAPY LEVEL", "physicalTherapyLevel", "SET_OF_CODES", "0", "48", "", List.of("1:1> DOES NOT RECEIVE", "2:2> MAINTENANCE PROGRAM", "3:3> RESTORATIVE PROGRAM", "4:4> NON-QUALIFYING PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("49", "PT DAYS PER WEEK", "ptDaysPerWeek", "NUMBER", "0", "49", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.5", "PT HOURS/MINUTES PER WEEK", "ptHoursMinutesPerWeek", "NUMBER", "0", "63", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OCCUPATIONAL THERAPY LEVEL", "occupationalTherapyLevel", "SET_OF_CODES", "0", "50", "", List.of("1:1> DOES NOT RECEIVE", "2:2> MAINTENANCE PROGRAM", "3:3> RESTORATIVE PROGRAM", "4:4> NON-QUALIFYING PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("51", "OT DAYS PER WEEK", "otDaysPerWeek", "NUMBER", "0", "51", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.5", "OT HOURS/MINUTES PER WEEK", "otHoursMinutesPerWeek", "NUMBER", "0", "64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CORRECTIVE THERAPY LEVEL", "correctiveTherapyLevel", "SET_OF_CODES", "0", "52", "", List.of("1:1> DOES NOT RECEIVE", "2:2> MAINTENANCE PROGRAM", "3:3> RESTORATIVE PROGRAM", "4:4> NON-QUALIFYING PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("53", "CT DAYS PER WEEK", "ctDaysPerWeek", "NUMBER", "0", "53", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53.5", "CT HOURS/MINUTES PER WEEK", "ctHoursMinutesPerWeek", "NUMBER", "0", "65", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MANUAL ARTS THERAPY LEVEL", "manualArtsTherapyLevel", "SET_OF_CODES", "0", "54", "", List.of("1:1> DOES NOT RECEIVE", "2:2> MAINTENANCE PROGRAM", "3:3> RESTORATIVE PROGRAM", "4:4> NON-QUALIFYING PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("55", "MAT DAYS PER WEEK", "matDaysPerWeek", "NUMBER", "0", "55", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.5", "MAT HOURS/MINUTES PER WEEK", "matHoursMinutesPerWeek", "NUMBER", "0", "66", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "EDUCATIONAL THERAPY LEVEL", "educationalTherapyLevel", "SET_OF_CODES", "0", "56", "", List.of("1:1> DOES NOT RECEIVE", "2:2> MAINTENANCE PROGRAM", "3:3> RESTORATIVE PROGRAM", "4:4> NON-QUALIFYING PROGRAM"), false));
    list.add(new FileManDD.FieldSpec("57", "ET DAYS PER WEEK", "etDaysPerWeek", "NUMBER", "0", "57", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.5", "ET HOURS/MINUTES PER WEEK", "etHoursMinutesPerWeek", "NUMBER", "0", "67", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CHRONIC VENTILATOR DEP. (CVD)", "chronicVentilatorDepCvd", "SET_OF_CODES", "0", "58", "", List.of("2:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "TIME SINCE BECOMING CVD", "timeSinceBecomingCvd", "SET_OF_CODES", "0", "59", "", List.of("1:1> N/A - NOT CVD", "2:2> LESS THAN 2 MONTHS", "3:3> 2 TO 6 MONTHS", "4:4> 6 TO 36 MONTHS", "5:5> MORE THAN 36 MONTHS"), false));
    list.add(new FileManDD.FieldSpec("60", "WEANING ATTEMPT FREQUENCY", "weaningAttemptFrequency", "SET_OF_CODES", "0", "60", "", List.of("1:1> N/A - NOT CVD", "2:2> NO ATTEMPTS IN THE PAST SIX MONTHS", "3:3> DAILY ATTEMPTS", "4:4> WEEKLY ATTEMPTS", "5:5> MONTHLY ATTEMPTS"), false));
    list.add(new FileManDD.FieldSpec("61", "IS PNP>-20CM AND VC>15ML", "isPnp20cmAndVc15ml", "SET_OF_CODES", "0", "61", "", List.of("1:1> N/A - NOT CVD", "2:2> NO", "3:3> YES", "4:4> NOT MEASURED IN THE LAST 2 MONTHS"), false));
    list.add(new FileManDD.FieldSpec("62", "CAUSE FOR RESPIRATORY FAILURE", "causeForRespiratoryFailure", "SET_OF_CODES", "0", "62", "", List.of("1:1> N/A - NOT CVD", "2:2> COPD", "3:3> AMYOTROPHIC LATERAL SCLEROSIS", "4:4> STROKE/HEAD INJURY", "5:5> SPINAL CORD INJURY", "6:6> KYPHOSCOLIOSIS", "7:7> 2 OR MORE OF THE ABOVE", "8:8> NONE OF THE ABOVE", "9:9> UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("70", "LOCATION", "location", "POINTER", "R", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "RUG-II GROUP", "rugIiGroup", "POINTER", "R", "2", "45.91", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "ADL SUM", "adlSum", "NUMBER", "R", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DATE EDITED", "dateEdited", "MULTIPLE", "U", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "CATEGORY", "category", "SET_OF_CODES", "R", "4", "", List.of("1:HEAVY REHABILITATION", "2:SPECIAL CARE", "3:CLINICAL COMPLEX", "4:BEHAVIORAL", "5:PHYSICAL"), false));
    list.add(new FileManDD.FieldSpec("80", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "C", "1", "", List.of("1:COMPLETED", "2:CLOSED", "3:RELEASE", "4:TRANSMITTED", "0:OPEN", "5:INCOMPLETE"), false));
    list.add(new FileManDD.FieldSpec("81", "CLOSE OUT DATE", "closeOutDate", "DATE_FM", "C", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CLOSED OUT BY", "closedOutBy", "POINTER", "C", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "TRANSMISSION DATE", "transmissionDate", "DATE_FM", "C", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "REOPENED BY", "reopenedBy", "POINTER", "C", "5", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(78);
    addFields_45_9_0(list);
    return new FileManDD.FileSchema("45.9", "PAF", "^DG(45.9,", List.copyOf(list));
  }

  private static void addFields_45_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_45_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_45_91_0(list);
    return new FileManDD.FileSchema("45.91", "RUG-II", "^DG(45.91,", List.copyOf(list));
  }

  private static void addFields_46_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CPT MODIFIER 1", "cptModifier1", "POINTER", "0", "2", "81.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CPT MODIFIER 2", "cptModifier2", "POINTER", "0", "3", "81.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PRIMARY DIAGNOSIS", "primaryDiagnosis", "POINTER", "0", "4", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SECONDARY DIAGNOSIS 1", "secondaryDiagnosis1", "POINTER", "0", "5", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SECONDARY DIAGNOSIS 2", "secondaryDiagnosis2", "POINTER", "0", "6", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SECONDARY DIAGNOSIS 3", "secondaryDiagnosis3", "POINTER", "0", "7", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TREATED FOR SC CONDITION", "treatedForScCondition", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".09", "TREATED FOR AO CONDITION", "treatedForAoCondition", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".1", "TREATED FOR IR CONDITION", "treatedForIrCondition", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".11", "EXPOSED TO ENVIR CONTAMINANTS", "exposedToEnvirContaminants", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".12", "TREATMENT FOR MST", "treatmentForMst", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".13", "TREATMENT FOR HEAD/NECK CA", "treatmentForHeadNeckCa", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".131", "COMBAT VET", "combatVet", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "CPT RECORD DATE/TIME", "cptRecordDateTime", "DATE_FM", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "PTF", "ptf", "POINTER", "1", "3", "45", List.of(), true));
    list.add(new FileManDD.FieldSpec(".17", "SOURCE", "source", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "USER", "user", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "QUANTITY", "quantity", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "SECONDARY DIAGNOSIS 4", "secondaryDiagnosis4", "POINTER", "0", "15", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "SECONDARY DIAGNOSIS 5", "secondaryDiagnosis5", "POINTER", "0", "16", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "SECONDARY DIAGNOSIS 6", "secondaryDiagnosis6", "POINTER", "0", "17", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "SECONDARY DIAGNOSIS 7", "secondaryDiagnosis7", "POINTER", "0", "18", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DELETE DATE", "deleteDate", "DATE_FM", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_46_0(list);
    return new FileManDD.FileSchema("46", "INPATIENT CPT CODE", "^DGCPT(46,", List.copyOf(list));
  }

  private static void addFields_46_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TREATED FOR SC CONDITION", "treatedForScCondition", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".03", "TREATED FOR AO CONDITION", "treatedForAoCondition", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "TREATMENT FOR IR CONDITION", "treatmentForIrCondition", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".05", "EXPOSURE TO SW ASIA CONDITIONS", "exposureToSwAsiaConditions", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".06", "TREATMENT FOR MST", "treatmentForMst", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".07", "TREATMENT FOR HEAD/NECK CA", "treatmentForHeadNeckCa", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".08", "COMBAT VET", "combatVet", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "TREATMENT FOR SHAD", "treatmentForShad", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1", "PTF", "ptf", "POINTER", "1", "1", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SOURCE", "source", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "USER", "user", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DELETE DATE", "deleteDate", "DATE_FM", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_46_1_0(list);
    return new FileManDD.FileSchema("46.1", "INPATIENT POV", "^DGICD9(46.1,", List.copyOf(list));
  }

  private static void addFields_46_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NEW NAME", "newName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "OLD DATA", "oldData", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FILE NUMBER", "fileNumber", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INTERNAL ENTRY NUMBER", "internalEntryNumber", "NUMBER", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_46_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_46_11_0(list);
    return new FileManDD.FileSchema("46.11", "RAI MDS MONITOR", "^DGRU(46.11,", List.copyOf(list));
  }

  private static void addFields_46_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VISTA WARD NAME", "vistaWardName", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COTS WARD NAME", "cotsWardName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_46_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_46_12_0(list);
    return new FileManDD.FileSchema("46.12", "RAI MDS WARD TRANSLATION", "^DGRU(46.12,", List.copyOf(list));
  }

  private static void addFields_46_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VISTA ROOM-BED NAME", "vistaRoomBedName", "POINTER", "0", "1", "405.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COTS ROOM-BED NAME", "cotsRoomBedName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_46_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_46_13_0(list);
    return new FileManDD.FileSchema("46.13", "RAI MDS ROOM-BED TRANSLATION", "^DGRU(46.13,", List.copyOf(list));
  }

  private static void addFields_46_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TO ASIH DATE/TIME", "toAsihDateTime", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_46_14_0(list);
    return new FileManDD.FileSchema("46.14", "RAI MDS ASIH PATIENT", "^DGRU(46.14,", List.copyOf(list));
  }

  private static void addFields_46_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUED DATE/TIME", "queuedDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "2", "", List.of("C:CREATE", "I:INQUIRY", "U:UPDATE"), false));
    list.add(new FileManDD.FieldSpec(".03", "AUDIT DATE/TIME", "auditDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "USER", "user", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MENU OPT", "menuOpt", "POINTER", "0", "6", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FILENUM", "filenum", "POINTER", "0", "7", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SITE", "site", "POINTER", "0", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "JSON", "json", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_46_3_0(list);
    return new FileManDD.FileSchema("46.3", "DG VAS QUEUE", "^DGAUDIT(", List.copyOf(list));
  }

  private static void addFields_46_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUDITED FILE", "auditedFile", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST RECORD EXPORTED", "lastRecordExported", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATA VALUE OF LAST RECORD", "dataValueOfLastRecord", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE VAS STARTED", "dateVasStarted", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_46_4_0(list);
    return new FileManDD.FileSchema("46.4", "DG VAS EXPORT", "^DGAUDIT1(", List.copyOf(list));
  }

  private static void addFields_46_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VAS STATUS", "vasStatus", "SET_OF_CODES", "0", "2", "", List.of("0:Don't generate or send data", "1:Generate and send data", "2:Generate data, don't send"), false));
    list.add(new FileManDD.FieldSpec("2", "VAS DEBUGGING FLAG", "vasDebuggingFlag", "SET_OF_CODES", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_46_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_46_5_0(list);
    return new FileManDD.FileSchema("46.5", "DG VAS CONFIG", "^DGAUDIT2(", List.copyOf(list));
  }

  private static void addFields_47_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_47() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_47_0(list);
    return new FileManDD.FileSchema("47", "MAS FORMS AND SCREENS", "^DIC(47,", List.copyOf(list));
  }

  private static void addFields_47_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUPPORTING DOCUMENTATION TYPE", "supportingDocumentationType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE CODE", "typeCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_47_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_47_75_0(list);
    return new FileManDD.FileSchema("47.75", "SUPPORTING DOCUMENTATION TYPES", "^DG(47.75,", List.copyOf(list));
  }

  private static void addFields_47_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE OF NOTIFICATION", "sourceOfNotification", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NOTIFICATION CODE", "notificationCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACTIVE?", "active", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_47_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_47_76_0(list);
    return new FileManDD.FileSchema("47.76", "SOURCE OF NOTIFICATIONS", "^DG(47.76,", List.copyOf(list));
  }

  private static void addFields_47_761_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE OF NOTIFICATION", "sourceOfNotification", "POINTER", "0", "1", "47.76", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DOCUMENT TYPES", "documentTypes", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_47_761() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_47_761_0(list);
    return new FileManDD.FileSchema("47.761", "SOURCE OF NOTIFICATION BUSINESS RULES", "^DG(47.761,", List.copyOf(list));
  }

  private static void addFields_47_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEXUAL ORIENTATION TYPE", "sexualOrientationType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE CODE", "typeCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_47_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_47_77_0(list);
    return new FileManDD.FileSchema("47.77", "SEXUAL ORIENTATION TYPES", "^DG(47.77,", List.copyOf(list));
  }

  private static void addFields_47_78_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRONOUN TYPE", "pronounType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE CODE", "typeCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_47_78() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_47_78_0(list);
    return new FileManDD.FileSchema("47.78", "PRONOUN TYPES", "^DG(47.78,", List.copyOf(list));
  }

  private static void addFields_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "MAKE RECORD SENSITIVE?", "makeRecordSensitive", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "CARD COLOR", "cardColor", "SET_OF_CODES", "0", "2", "", List.of("P:PURPLE", "B:BLUE", "R:RED"), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VA CODE NUMBER", "vaCodeNumber", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("N:NON-VETERAN", "Y:VETERAN"), true));
    list.add(new FileManDD.FieldSpec("5", "PRINT NAME", "printName", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE", "inactive", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "SELECT AS ADDITIONAL", "selectAsAdditional", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "MAS ELIGIBILITY CODE", "masEligibilityCode", "POINTER", "0", "9", "8.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "ID FORMAT", "idFormat", "POINTER", "0", "10", "8.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SYNONYM", "synonym", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AGENCY", "agency", "POINTER", "0", "11", "4.11", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_8_0(list);
    return new FileManDD.FileSchema("8", "ELIGIBILITY CODE", "^DIC(8,", List.copyOf(list));
  }

  private static void addFields_8_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CARD COLOR", "cardColor", "SET_OF_CODES", "0", "2", "", List.of("P:PURPLE", "B:BLUE", "R:RED"), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VA CODE NUMBER", "vaCodeNumber", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("N:NON-VETERAN", "Y:VETERAN"), true));
    list.add(new FileManDD.FieldSpec("5", "PRINT NAME", "printName", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE", "inactive", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "SELECT AS ADDITIONAL", "selectAsAdditional", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_8_1_0(list);
    return new FileManDD.FileSchema("8.1", "MAS ELIGIBILITY CODE", "^DIC(8.1,", List.copyOf(list));
  }

  private static void addFields_8_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROMPT USER FOR ID?", "promptUserForId", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "CROSS REFERENCE SET LOGIC", "crossReferenceSetLogic", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CROSS REFERENCE KILL LOGIC", "crossReferenceKillLogic", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "XECUTABLE 'HELP'", "xecutableHelp", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "WORD_PROCESSING", "DESCRIPTION", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INPUT TRANSFORM", "inputTransform", "STRING", "TRANSFORM", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "DEFAULT LONG ID VALUE LOGIC", "defaultLongIdValueLogic", "STRING", "LONG", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SHORT ID TRANSFORM", "shortIdTransform", "STRING", "SHORT", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_8_2_0(list);
    return new FileManDD.FileSchema("8.2", "IDENTIFICATION FORMAT", "^DIC(8.2,", List.copyOf(list));
  }

  private static void addFields_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CPT CATEGORY", "cptCategory", "POINTER", "0", "3", "81.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE CODE"), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE", "source", "SET_OF_CODES", "0", "6", "", List.of("C:CPT", "H:HCPCS", "L:LOCAL"), false));
    list.add(new FileManDD.FieldSpec("7", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE DATE", "activeDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "AGE(LOW)", "ageLow", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "AGE(HIGH)", "ageHigh", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "SEX", "sex", "SET_OF_CODES", "10", "3", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("50", "DESCRIPTION", "description", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SHORT NAME (VERSIONED)", "shortNameVersioned", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DESCRIPTION (VERSIONED)", "descriptionVersioned", "MULTIPLE", "62", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_81_0(list);
    return new FileManDD.FileSchema("81", "CPT", "^ICPT(", List.copyOf(list));
  }

  private static void addFields_81_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY NAME", "categoryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF CATEGORY", "typeOfCategory", "SET_OF_CODES", "0", "2", "", List.of("m:MAJOR CATEGORY", "s:SUB-CATEGORY"), false));
    list.add(new FileManDD.FieldSpec("3", "MAJOR CATEGORY", "majorCategory", "POINTER", "0", "3", "81.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BEGIN CPT RANGE", "beginCptRange", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "END CPT RANGE", "endCptRange", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SOURCE", "source", "SET_OF_CODES", "0", "6", "", List.of("C:CPT", "H:HCPCS"), false));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTION", "description", "WORD_PROCESSING", "D", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_81_1_0(list);
    return new FileManDD.FileSchema("81.1", "CPT CATEGORY", "", List.copyOf(list));
  }

  private static void addFields_81_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DISTRIBUTION DATE", "distributionDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SIGNON COPYRIGHT MESSAGE", "signonCopyrightMessage", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_81_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_81_2_0(list);
    return new FileManDD.FileSchema("81.2", "CPT COPYRIGHT", "^DIC(81.2,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String cptCode,
      String shortName,
      String cptCategory,
      String inactiveFlag,
      String source,
      String inactiveDate,
      String activeDate,
      Double ageLow,
      Double ageHigh,
      String sex,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "81",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("10", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (cptCode != null && !cptCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, cptCode);
      if (shortName != null && !shortName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, shortName);
      if (cptCategory != null && !cptCategory.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, cptCategory);
      if (inactiveFlag != null && !inactiveFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactiveFlag);
      if (source != null && !source.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, source);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, inactiveDate);
      if (activeDate != null && !activeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, activeDate);
      if (ageLow != null) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(1, String.valueOf(ageLow));
      if (ageHigh != null) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(2, String.valueOf(ageHigh));
      if (sex != null && !sex.isEmpty()) byNode.computeIfAbsent("10", k -> new LinkedHashMap<>()).put(3, sex);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

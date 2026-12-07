package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: GMRA | Name: ADVERSE REACTION TRACKING | ^DIC(9.4) IEN: 247 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 133 total ^DD fields)
 */
public final class GMRA247Schema {
  private GMRA247Schema() {}

  public static final String PRIMARY_FILE_NUM = "120.82";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 133;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("120.8", buildSchema_120_8());
    map.put("120.82", buildSchema_120_82());
    map.put("120.83", buildSchema_120_83());
    map.put("120.84", buildSchema_120_84());
    map.put("120.85", buildSchema_120_85());
    return Map.copyOf(map);
  }

  private static void addFields_120_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REACTANT", "reactant", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GMR ALLERGY", "gmrAllergy", "POINTER", "0", "3", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DRUG INGREDIENTS", "drugIngredients", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DRUG CLASSES", "drugClasses", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "ALLERGY TYPE", "allergyType", "STRING", "0", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ORIGINATION DATE/TIME", "originationDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ORIGINATOR", "originator", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "OBSERVED/HISTORICAL", "observedHistorical", "SET_OF_CODES", "0", "6", "", List.of("o:OBSERVED", "h:HISTORICAL"), true));
    list.add(new FileManDD.FieldSpec("7", "*REPORTABLE", "reportable", "SET_OF_CODES", "0", "21", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "HISTORICAL SEVERITY", "historicalSeverity", "SET_OF_CODES", "0", "8", "", List.of("1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("9", "HISTORICAL DATE/TIME OF EVENT", "historicalDateTimeOfEvent", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REACTIONS", "reactions", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CHART MARKED", "chartMarked", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ID BAND MARKED", "idBandMarked", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ORIGINATOR SIGN OFF", "originatorSignOff", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "MECHANISM", "mechanism", "SET_OF_CODES", "0", "14", "", List.of("A:ALLERGY", "P:PHARMACOLOGIC", "U:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec("19", "VERIFIED", "verified", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "VERIFICATION DATE/TIME", "verificationDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VERIFIER", "verifier", "POINTER", "0", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ENTERED IN ERROR", "enteredInError", "SET_OF_CODES", "ER", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("23", "DATE/TIME ENTERED IN ERROR", "dateTimeEnteredInError", "DATE_FM", "ER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "USER ENTERING IN ERROR", "userEnteringInError", "POINTER", "ER", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COMMENTS", "comments", "MULTIPLE", "26", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_120_8_0(list);
    return new FileManDD.FileSchema("120.8", "PATIENT ALLERGIES", "^GMR(120.8,", List.copyOf(list));
  }

  private static void addFields_120_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ALLERGY TYPE", "allergyType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NATIONAL ALLERGY", "nationalAllergy", "SET_OF_CODES", "0", "3", "", List.of("1:NATIONAL ALLERGY"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DRUG INGREDIENTS", "drugIngredients", "MULTIPLE", "ING", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VA DRUG CLASSES", "vaDrugClasses", "MULTIPLE", "CLASS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CODING SYSTEM", "codingSystem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_120_82_0(list);
    return new FileManDD.FileSchema("120.82", "GMR ALLERGIES", "^GMRD(120.82,", List.copyOf(list));
  }

  private static void addFields_120_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NATIONAL SIGN/SYMPTOM", "nationalSignSymptom", "SET_OF_CODES", "0", "2", "", List.of("1:NATIONAL SIGN/SYMPTOM"), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODING SYSTEM", "codingSystem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_120_83_0(list);
    return new FileManDD.FileSchema("120.83", "SIGN/SYMPTOMS", "^GMRD(120.83,", List.copyOf(list));
  }

  private static void addFields_120_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TOP 10 REACTIONS", "top10Reactions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AUTOVERIFY FOOD/DRUG/OTHER", "autoverifyFoodDrugOther", "SET_OF_CODES", "0", "2", "", List.of("0:NO AUTOVERIFY", "1:AUTOVERIFY DRUG ONLY", "2:AUTOVERIFY FOOD ONLY", "3:AUTOVERIFY DRUG/FOOD", "4:AUTOVERIFY OTHER ONLY", "5:AUTOVERIFY DRUG/OTHER", "6:AUTOVERIFY FOOD/OTHER", "7:AUTOVERIFY ALL"), false));
    list.add(new FileManDD.FieldSpec("3", "AUTOVERIFY OBSERVED/HISTORICAL", "autoverifyObservedHistorical", "SET_OF_CODES", "0", "3", "", List.of("0:NO AUTOVERIFY", "1:AUTOVERIFY HISTORICAL ONLY", "2:AUTOVERIFY OBSERVED ONLY", "3:AUTOVERIFY BOTH"), false));
    list.add(new FileManDD.FieldSpec("3.5", "AUTOVERIFY LOGICAL OPERATOR", "autoverifyLogicalOperator", "SET_OF_CODES", "0", "6", "", List.of("!:OR", "&:AND"), false));
    list.add(new FileManDD.FieldSpec("4", "REQUIRE ORIGINATOR COMMENTS", "requireOriginatorComments", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "*LAST DFN CONVERTED", "lastDfnConverted", "NUMBER", "CONV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "*CONVERSION TASK NUMBER", "conversionTaskNumber", "NUMBER", "CONV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "*CONVERSION FINISHED", "conversionFinished", "SET_OF_CODES", "CONV", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "DIVISION", "division", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MARK ID BAND FLAG", "markIdBandFlag", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7.1", "METHOD OF NOTIFICATION", "methodOfNotification", "SET_OF_CODES", "0", "8", "", List.of("0:BULLETIN", "1:OE/RR TEAMS", "2:NO NOTIFICATION"), false));
    list.add(new FileManDD.FieldSpec("7.2", "ALERT ID BAND/CHART MARK", "alertIdBandChartMark", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7.3", "NEW ADMISSION CHART MARK", "newAdmissionChartMark", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "*3.0 CONVERSION LAST DFN", "f8_30ConversionLastDfn", "NUMBER", "CONV3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "*3.0 TASK NUMBER", "f8_1_30TaskNumber", "STRING", "CONV3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "*CONVERSION FINISHED", "conversionFinished2", "SET_OF_CODES", "CONV3", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "NKA CONVERSION", "nkaConversion", "MULTIPLE", "NKA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FDA DATA REQUIRED", "fdaDataRequired", "SET_OF_CODES", "0", "7", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("10.1", "E/E DESCRIPTION ACTIVE", "eEDescriptionActive", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "REPORTER NAME", "reporterName", "STRING", "RPT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REPORTER ADDRESS1", "reporterAddress1", "STRING", "RPT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REPORTER ADDRESS2", "reporterAddress2", "STRING", "RPT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REPORTER ADDRESS3", "reporterAddress3", "STRING", "RPT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REPORTER CITY", "reporterCity", "STRING", "RPT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REPORTER STATE", "reporterState", "POINTER", "RPT", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "REPORTER ZIP", "reporterZip", "STRING", "RPT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "REPORTER PHONE", "reporterPhone", "STRING", "RPT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "OCCUPATION", "occupation", "STRING", "RPT", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*CONVERSION OF NKA", "conversionOfNka", "SET_OF_CODES", "CONNKA", "1", "", List.of("y:YES", "n:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_120_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_120_84_0(list);
    return new FileManDD.FileSchema("120.84", "GMR ALLERGY SITE PARAMETERS", "^GMRD(120.84,", List.copyOf(list));
  }

  private static void addFields_120_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF EVENT", "dateTimeOfEvent", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "RELATED REACTION", "relatedReaction", "POINTER", "0", "15", "120.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "OBSERVER", "observer", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DATE REPORTED", "dateReported", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "REPORTING USER", "reportingUser", "POINTER", "0", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REACTIONS", "reactions", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUSPECTED AGENT", "suspectedAgent", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RELEVANT TEST/LAB DATA", "relevantTestLabData", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUESTION #1", "question1", "SET_OF_CODES", "0", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "QUESTION #2", "question2", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "QUESTION #3", "question3", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "QUESTION #4", "question4", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "QUESTION #5", "question5", "SET_OF_CODES", "0", "7", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("9.1", "NO. DAY HOSPITALIZED", "noDayHospitalized", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUESTION #6", "question6", "SET_OF_CODES", "0", "9", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "QUESTION #7", "question7", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "QUESTION #8", "question8", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12.1", "QUESTION #9", "question9", "SET_OF_CODES", "0", "16", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12.2", "QUESTION #10", "question10", "SET_OF_CODES", "0", "17", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "CONCOMITANT DRUGS", "concomitantDrugs", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "OTHER RELATED HISTORY", "otherRelatedHistory", "WORD_PROCESSING", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "SEVERITY", "severity", "SET_OF_CODES", "0", "14", "", List.of("1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("22", "DATE MD NOTIFIED", "dateMdNotified", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FDA QUESTION #1", "fdaQuestion1", "SET_OF_CODES", "PTC1", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "FDA QUESTION #2", "fdaQuestion2", "SET_OF_CODES", "PTC1", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "FDA QUESTION #3", "fdaQuestion3", "SET_OF_CODES", "PTC1", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "FDA QUESTION #4", "fdaQuestion4", "SET_OF_CODES", "PTC1", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("26.1", "FDA QUESTION #5", "fdaQuestion5", "SET_OF_CODES", "PTC1", "13", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "DATE REPORTED TO FDA", "dateReportedToFda", "DATE_FM", "PTC1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "DATE OF PATIENT CONSENT TO MFR", "dateOfPatientConsentToMfr", "DATE_FM", "PTC1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DATE SENT TO MFR", "dateSentToMfr", "DATE_FM", "PTC1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "*DATE SENT TO RCPM", "dateSentToRcpm", "DATE_FM", "PTC1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DATE SENT TO VAERS", "dateSentToVaers", "DATE_FM", "PTC1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "P&T ACTION FDA REPORT", "pTActionFdaReport", "SET_OF_CODES", "PTC1", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("31.2", "P&T ACTION MFR REPORT", "pTActionMfrReport", "SET_OF_CODES", "PTC1", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("31.3", "*P&T ACTION RCPM REPORT", "pTActionRcpmReport", "SET_OF_CODES", "PTC1", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("31.5", "P&T ADDENDUM", "pTAddendum", "MULTIPLE", "PTC2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "REPORTER NAME", "reporterName", "STRING", "RPT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "REPORTER ADDRESS1", "reporterAddress1", "STRING", "RPT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "REPORTER ADDRESS2", "reporterAddress2", "STRING", "RPT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "REPORTER ADDRESS3", "reporterAddress3", "STRING", "RPT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "REPORTER CITY", "reporterCity", "STRING", "RPT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "REPORTER STATE", "reporterState", "POINTER", "RPT", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "REPORTER ZIP", "reporterZip", "STRING", "RPT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REPORTER PHONE", "reporterPhone", "STRING", "RPT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "RPT QUESTION #1", "rptQuestion1", "SET_OF_CODES", "RPT", "9", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "RPT QUESTION #2", "rptQuestion2", "SET_OF_CODES", "RPT", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("52.1", "OCCUPATION", "occupation", "STRING", "RPT", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "MANUFACTURER NAME", "manufacturerName", "STRING", "MFR1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MFR ADDRESS #1", "mfrAddress1", "STRING", "MFR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "MFR ADDRESS #2", "mfrAddress2", "STRING", "MFR1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "MFR ADDRESS #3", "mfrAddress3", "STRING", "MFR1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "MFR CITY", "mfrCity", "STRING", "MFR1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "MFR STATE", "mfrState", "POINTER", "MFR1", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "MFR ZIP", "mfrZip", "STRING", "MFR1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "IND/NDA # FOR SUPPORT DRUG", "indNdaForSupportDrug", "STRING", "MFR2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "MFR CONTROL #", "mfrControl", "STRING", "MFR2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DATE RECEIVED BY MFR", "dateReceivedByMfr", "DATE_FM", "MFR2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "REPORT SOURCE", "reportSource", "MULTIPLE", "63", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "15 DAY REPORT", "f64_15DayReport", "SET_OF_CODES", "MFR2", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("65", "REPORT TYPE", "reportType", "SET_OF_CODES", "MFR2", "5", "", List.of("i:INITIAL", "f:FOLLOWUP"), false));
  }

  private static FileManDD.FileSchema buildSchema_120_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(62);
    addFields_120_85_0(list);
    return new FileManDD.FileSchema("120.85", "ADVERSE REACTION REPORTING", "^GMR(120.85,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String allergyType,
      String nationalAllergy,
      String masterEntryForVuid,
      String vuid,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "120.82",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (allergyType != null && !allergyType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, allergyType);
      if (nationalAllergy != null && !nationalAllergy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, nationalAllergy);
      if (masterEntryForVuid != null && !masterEntryForVuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(2, masterEntryForVuid);
      if (vuid != null && !vuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(1, vuid);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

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
 *   Prefix: EAS | Name: ENROLLMENT APPLICATION SYSTEM | ^DIC(9.4) IEN: 538 | Wave: 2
 *   Owned FileMan Files: 10 (10 with live ^DD schemas, 115 total ^DD fields) | Primary File: #712.5 (^EAS(712.5,)
 *   Mapped RPCs: 1 | MUMPS Routines: 195
 */
@Component(id = "vista-eas-538")
public class EAS538Entity extends EventSourcedEntity<EAS538Entity.State, EAS538Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("711:^EAS(711,", "712:^EAS(712,", "712.5:^EAS(712.5,", "712.6:^EAS(712.6,", "713:^EAS(713,", "713.1:^EAS(713.1,", "713.2:^EAS(713.2,", "713.3:^EAS(713.3,", "714.1:^EAS(714.1,", "714.5:^EASPFS(714.5,");
  public static final List<String> MAPPED_RPCS = List.of("EAS ESR MESSAGING");
  public static final String PRIMARY_FILE_NUM = "712.5";
  public static final int DD_FILES_TYPED = 10;
  public static final int DD_FIELDS_TYPED = 115;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("711", buildSchema_711());
    map.put("712", buildSchema_712());
    map.put("712.5", buildSchema_712_5());
    map.put("712.6", buildSchema_712_6());
    map.put("713", buildSchema_713());
    map.put("713.1", buildSchema_713_1());
    map.put("713.2", buildSchema_713_2());
    map.put("713.3", buildSchema_713_3());
    map.put("714.1", buildSchema_714_1());
    map.put("714.5", buildSchema_714_5());
    return Map.copyOf(map);
  }

  private static void addFields_711_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ASSIGNED DATA NAME", "assignedDataName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DATA KEY", "dataKey", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1.1", "INACTIVATE DATE", "inactivateDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "VERSION #", "version", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MAP-TO FILE", "mapToFile", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MAP-TO SUB-FILE", "mapToSubFile", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MAP-TO FIELD", "mapToField", "STRING", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY NAME", "displayName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DIR(0)", "dir0", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TRANSFORM", "transform", "STRING", "T", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_711() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_711_0(list);
    return new FileManDD.FileSchema("711", "1010EZ MAPPING", "^EAS(711,", List.copyOf(list));
  }

  private static void addFields_712_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION #", "application", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "WEB SUBMISSION ID", "webSubmissionId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "RELATED MESSAGE #", "relatedMessage", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "APPLICANT NAME", "applicantName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "APPLICANT SSN&DOB", "applicantSsnDob", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTRY DATE", "entryDate", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.1", "ENTERED BY", "enteredBy", "POINTER", "0", "7", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.2", "SOURCE", "source", "SET_OF_CODES", "0", "8", "", List.of("W:WEB", "V:VISTA"), true));
    list.add(new FileManDD.FieldSpec("3.3", "VETERAN TYPE", "veteranType", "SET_OF_CODES", "0", "9", "", List.of("1:SC 50-100%", "2:SC <50%", "3:SC 0%", "4:POW", "5:PURPLE HEART", "6:MIL. RETIREE", "7:NSC"), false));
    list.add(new FileManDD.FieldSpec("3.4", "LINK TO FILE #2", "linkToFile2", "POINTER", "0", "10", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "NEW PATIENT", "newPatient", "SET_OF_CODES", "0", "11", "", List.of("1:NEW PATIENT"), false));
    list.add(new FileManDD.FieldSpec("3.6", "VERSION #", "version", "STRING", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.7", "EXPECT COPY FROM VET", "expectCopyFromVet", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3.8", "FINANCIAL DISCLOSURE", "financialDisclosure", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "DATE SIGNED BY APPLICANT", "dateSignedByApplicant", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "VERIFY DATE", "verifyDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "VERIFIED BY", "verifiedBy", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.3", "APPLICANT E-MAIL", "applicantEMail", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "APPOINTMENT REQUESTED", "appointmentRequested", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.5", "APPLYING TO", "applyingTo", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "SIG. REMOVAL DATE", "sigRemovalDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "SIG. REMOVED BY", "sigRemovedBy", "POINTER", "1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "REVIEW DATE", "reviewDate", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "REVIEWED BY", "reviewedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "PRINT DATE", "printDate", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "PRINTED BY", "printedBy", "POINTER", "2", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "FILING DATE", "filingDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "FILED BY", "filedBy", "POINTER", "2", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "UPDATE DATE", "updateDate", "DATE_FM", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "UPDATED BY", "updatedBy", "POINTER", "2", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "CLOSE DATE", "closeDate", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "CLOSED BY", "closedBy", "POINTER", "2", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "FILING TASK", "filingTask", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATA ELEMENTS", "dataElements", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SERVICES REQUESTED", "servicesRequested", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMMENTS", "comments", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_712() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(36);
    addFields_712_0(list);
    return new FileManDD.FileSchema("712", "1010EZ HOLDING", "^EAS(712,", List.copyOf(list));
  }

  private static void addFields_712_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GMT EFFECTIVE YEAR", "gmtEffectiveYear", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FIPS CODE", "fipsCode", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "STATE", "state", "POINTER", "0", "3", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "COUNTY NAME", "countyName", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "MSA CODE", "msaCode", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "GMT THRESHOLD 1", "gmtThreshold1", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "GMT THRESHOLD 2", "gmtThreshold2", "NUMBER", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "GMT THRESHOLD 3", "gmtThreshold3", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".14", "GMT THRESHOLD 4", "gmtThreshold4", "NUMBER", "1", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "GMT THRESHOLD 5", "gmtThreshold5", "NUMBER", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "GMT THRESHOLD 6", "gmtThreshold6", "NUMBER", "1", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".17", "GMT THRESHOLD 7", "gmtThreshold7", "NUMBER", "1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".18", "GMT THRESHOLD 8", "gmtThreshold8", "NUMBER", "1", "8", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_712_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_712_5_0(list);
    return new FileManDD.FileSchema("712.5", "GMT THRESHOLDS", "^EAS(712.5,", List.copyOf(list));
  }

  private static void addFields_712_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ZIP CODE", "zipCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MSA CODE", "msaCode", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_712_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_712_6_0(list);
    return new FileManDD.FileSchema("712.6", "GMT MSA CODE", "^EAS(712.6,", List.copyOf(list));
  }

  private static void addFields_713_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LAST RUN DATE", "lastRunDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST INTERACTIVE USER", "lastInteractiveUser", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LAST INTERACTIVE RUN DATE", "lastInteractiveRunDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRIMARY PRINT DEVICE", "primaryPrintDevice", "POINTER", "0", "5", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MT COMPLETION BULLETIN?", "mtCompletionBulletin", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "ALLOW FILTERING BY LOCATION?", "allowFilteringByLocation", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "ALLOW OTHER RETURN ADDRESS", "allowOtherReturnAddress", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "ENVELOPE OFFSET", "envelopeOffset", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "*ADDITIONAL PRINT LOCATIONS", "additionalPrintLocations", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "IN USE", "inUse", "SET_OF_CODES", "L", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_713() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_713_0(list);
    return new FileManDD.FileSchema("713", "EAS MT PARAMETERS", "^EAS(713,", List.copyOf(list));
  }

  private static void addFields_713_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROHIBIT LETTER FROM PRINTING", "prohibitLetterFromPrinting", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "PROHIBIT LETTER EFFECTIVE DATE", "prohibitLetterEffectiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WHO ENTERED PROHIBIT FLAG", "whoEnteredProhibitFlag", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE PROHIBIT FLAG ENTERED", "dateProhibitFlagEntered", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROHIBIT LETTER REASON", "prohibitLetterReason", "STRING", "10", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_713_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_713_1_0(list);
    return new FileManDD.FileSchema("713.1", "EAS MT PATIENT STATUS", "^EAS(713.1,", List.copyOf(list));
  }

  private static void addFields_713_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "PROCESSING DATE", "processingDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RECIPIENT", "recipient", "POINTER", "0", "2", "713.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MEANS TEST DATE", "meansTestDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MEANS TEST RETURNED?", "meansTestReturned", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("5", "DATE MEANS TEST RETURNED", "dateMeansTestReturned", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WHO ENTERED RETURNED MT", "whoEnteredReturnedMt", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "60-DAY LETTER DATE", "f8_60DayLetterDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "60-DAY FLAG TO PRINT?", "f9_60DayFlagToPrint", "SET_OF_CODES", "6", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "60-DAY LETTER PRINTED?", "f10_60DayLetterPrinted", "SET_OF_CODES", "6", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10.5", "60-DAY PRINT DATE", "f10_5_60DayPrintDate", "DATE_FM", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "30-DAY LETTER DATE", "f11_30DayLetterDate", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "30-DAY FLAG TO PRINT?", "f12_30DayFlagToPrint", "SET_OF_CODES", "4", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "30-DAY LETTER PRINTED?", "f13_30DayLetterPrinted", "SET_OF_CODES", "4", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13.5", "30-DAY PRINT DATE", "f13_5_30DayPrintDate", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ZERO-DAY LETTER DATE", "zeroDayLetterDate", "DATE_FM", "Z", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ZERO-DAY FLAG TO PRINT?", "zeroDayFlagToPrint", "SET_OF_CODES", "Z", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "ZERO-DAY LETTER PRINTED?", "zeroDayLetterPrinted", "SET_OF_CODES", "Z", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19.5", "ZERO-DAY PRINT DATE", "zeroDayPrintDate", "DATE_FM", "Z", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_713_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_713_2_0(list);
    return new FileManDD.FileSchema("713.2", "EAS MT LETTER STATUS", "^EAS(713.2,", List.copyOf(list));
  }

  private static void addFields_713_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:60-DAY LETTERS", "2:30-DAY LETTERS", "3:REPORT OF CONTACT", "4:ZERO-DAY LETTERS"), false));
    list.add(new FileManDD.FieldSpec("3", "INITIAL SECTION OF LETTER", "initialSectionOfLetter", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PREFERRED LOCATION", "preferredLocation", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_713_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_713_3_0(list);
    return new FileManDD.FileSchema("713.3", "EAS MT LETTERS", "^EAS(713.3,", List.copyOf(list));
  }

  private static void addFields_714_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_714_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_714_1_0(list);
    return new FileManDD.FileSchema("714.1", "LTC CO-PAY EXEMPTION", "^EAS(714.1,", List.copyOf(list));
  }

  private static void addFields_714_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LAST DATE", "lastDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "LTC LOS", "ltcLos", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "LTC EXEMPT", "ltcExempt", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "EXEMPT REASON", "exemptReason", "POINTER", "0", "5", "714.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "180 DAY MAX CHARGE", "f_06_180DayMaxCharge", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "GREATER THAN 180 DAY AMOUNT", "greaterThan180DayAmount", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAX OUTPATIENT CHARGE", "maxOutpatientCharge", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE ADDED", "dateAdded", "DATE_FM", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_714_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_714_5_0(list);
    return new FileManDD.FileSchema("714.5", "EAS LTC MONTHLY MAX CALCULATIONS", "^EASPFS(714.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(712.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String gmtEffectiveYear,
      Double fipsCode,
      String state,
      String countyName,
      Double msaCode,
      Double gmtThreshold1,
      Double gmtThreshold2,
      Double gmtThreshold3,
      Double gmtThreshold4,
      Double gmtThreshold5,
      Double gmtThreshold6,
      Double gmtThreshold7,
      Double gmtThreshold8,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "712.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (gmtEffectiveYear != null && !gmtEffectiveYear.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, gmtEffectiveYear);
      if (fipsCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(fipsCode));
      if (state != null && !state.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, state);
      if (countyName != null && !countyName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, countyName);
      if (msaCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(msaCode));
      if (gmtThreshold1 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, String.valueOf(gmtThreshold1));
      if (gmtThreshold2 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, String.valueOf(gmtThreshold2));
      if (gmtThreshold3 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, String.valueOf(gmtThreshold3));
      if (gmtThreshold4 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, String.valueOf(gmtThreshold4));
      if (gmtThreshold5 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, String.valueOf(gmtThreshold5));
      if (gmtThreshold6 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, String.valueOf(gmtThreshold6));
      if (gmtThreshold7 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, String.valueOf(gmtThreshold7));
      if (gmtThreshold8 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, String.valueOf(gmtThreshold8));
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
      return new State(id, "EAS", 538, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("eas-538-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("eas-538-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("eas-538-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EAS538Entity(EventSourcedEntityContext context) {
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

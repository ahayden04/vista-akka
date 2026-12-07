package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: TIU | Name: TEXT INTEGRATION UTILITIES | ^DIC(9.4) IEN: 516 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 34 (34 with live ^DD schemas, 433 total ^DD fields)
 */
public final class TIU516Schema {
  private TIU516Schema() {}

  public static final String PRIMARY_FILE_NUM = "8927";
  public static final int DD_FILES_TYPED = 34;
  public static final int DD_FIELDS_TYPED = 433;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8925", buildSchema_8925());
    map.put("8925.1", buildSchema_8925_1());
    map.put("8925.2", buildSchema_8925_2());
    map.put("8925.3", buildSchema_8925_3());
    map.put("8925.4", buildSchema_8925_4());
    map.put("8925.5", buildSchema_8925_5());
    map.put("8925.6", buildSchema_8925_6());
    map.put("8925.7", buildSchema_8925_7());
    map.put("8925.71", buildSchema_8925_71());
    map.put("8925.8", buildSchema_8925_8());
    map.put("8925.9", buildSchema_8925_9());
    map.put("8925.91", buildSchema_8925_91());
    map.put("8925.93", buildSchema_8925_93());
    map.put("8925.94", buildSchema_8925_94());
    map.put("8925.95", buildSchema_8925_95());
    map.put("8925.97", buildSchema_8925_97());
    map.put("8925.98", buildSchema_8925_98());
    map.put("8925.99", buildSchema_8925_99());
    map.put("8926", buildSchema_8926());
    map.put("8926.1", buildSchema_8926_1());
    map.put("8926.2", buildSchema_8926_2());
    map.put("8926.3", buildSchema_8926_3());
    map.put("8926.4", buildSchema_8926_4());
    map.put("8926.5", buildSchema_8926_5());
    map.put("8926.6", buildSchema_8926_6());
    map.put("8926.72", buildSchema_8926_72());
    map.put("8926.73", buildSchema_8926_73());
    map.put("8926.74", buildSchema_8926_74());
    map.put("8926.75", buildSchema_8926_75());
    map.put("8926.76", buildSchema_8926_76());
    map.put("8927", buildSchema_8927());
    map.put("8927.1", buildSchema_8927_1());
    map.put("8927.9", buildSchema_8927_9());
    map.put("8928", buildSchema_8928());
    return Map.copyOf(map);
  }

  private static void addFields_8925_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT TYPE", "documentType", "POINTER", "0", "1", "8925.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "9000001", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VISIT", "visit", "POINTER", "0", "3", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PARENT DOCUMENT TYPE", "parentDocumentType", "POINTER", "0", "4", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "POINTER", "0", "5", "8925.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PARENT", "parent", "POINTER", "0", "6", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EPISODE BEGIN DATE/TIME", "episodeBeginDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EPISODE END DATE/TIME", "episodeEndDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "URGENCY", "urgency", "SET_OF_CODES", "0", "9", "", List.of("P:priority", "R:routine"), false));
    list.add(new FileManDD.FieldSpec(".1", "LINE COUNT", "lineCount", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CREDIT STOP CODE ON COMPLETION", "creditStopCodeOnCompletion", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "MARK DISCH DT FOR CORRECTION", "markDischDtForCorrection", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "VISIT TYPE", "visitType", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT TEXT", "reportText", "WORD_PROCESSING", "TEXT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EDIT TEXT BUFFER", "editTextBuffer", "WORD_PROCESSING", "TEMP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1202", "AUTHOR/DICTATOR", "authorDictator", "POINTER", "12", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1203", "CLINIC", "clinic", "POINTER", "12", "3", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1204", "EXPECTED SIGNER", "expectedSigner", "POINTER", "12", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1205", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "12", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1206", "SERVICE CREDIT STOP", "serviceCreditStop", "POINTER", "12", "6", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1207", "SECONDARY VISIT", "secondaryVisit", "POINTER", "12", "7", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1208", "EXPECTED COSIGNER", "expectedCosigner", "POINTER", "12", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1209", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "12", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1210", "ORDER NUMBER", "orderNumber", "POINTER", "12", "10", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1211", "VISIT LOCATION", "visitLocation", "POINTER", "12", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1212", "DIVISION", "division", "POINTER", "12", "12", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "REFERENCE DATE", "referenceDate", "DATE_FM", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "ENTERED BY", "enteredBy", "POINTER", "13", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1303", "CAPTURE METHOD", "captureMethod", "SET_OF_CODES", "13", "3", "", List.of("D:direct", "U:upload", "C:converted", "R:remote procedure", "O:copy"), false));
    list.add(new FileManDD.FieldSpec("1304", "RELEASE DATE/TIME", "releaseDateTime", "DATE_FM", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1305", "VERIFICATION DATE/TIME", "verificationDateTime", "DATE_FM", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1306", "VERIFIED BY", "verifiedBy", "POINTER", "13", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1307", "DICTATION DATE", "dictationDate", "DATE_FM", "13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1308", "SUSPENSE DATE/TIME", "suspenseDateTime", "DATE_FM", "13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PATIENT MOVEMENT RECORD", "patientMovementRecord", "POINTER", "14", "1", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec("1402", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "14", "2", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "IRT RECORD", "irtRecord", "POINTER", "14", "3", "393", List.of(), false));
    list.add(new FileManDD.FieldSpec("1404", "SERVICE", "service", "POINTER", "14", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("1405", "REQUESTING PACKAGE REFERENCE", "requestingPackageReference", "POINTER", "14", "5", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("1406", "RETRACTED ORIGINAL", "retractedOriginal", "POINTER", "14", "6", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("1407", "PRF FLAG ACTION", "prfFlagAction", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "SIGNATURE DATE/TIME", "signatureDateTime", "DATE_FM", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "SIGNED BY", "signedBy", "POINTER", "15", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "SIGNATURE BLOCK NAME", "signatureBlockName", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNATURE BLOCK TITLE", "signatureBlockTitle", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "SIGNATURE MODE", "signatureMode", "SET_OF_CODES", "15", "5", "", List.of("E:electronic", "C:chart"), false));
    list.add(new FileManDD.FieldSpec("1506", "COSIGNATURE NEEDED", "cosignatureNeeded", "SET_OF_CODES", "15", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1507", "COSIGNATURE DATE/TIME", "cosignatureDateTime", "DATE_FM", "15", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "COSIGNED BY", "cosignedBy", "POINTER", "15", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "COSIGNATURE BLOCK NAME", "cosignatureBlockName", "STRING", "15", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "COSIGNATURE BLOCK TITLE", "cosignatureBlockTitle", "STRING", "15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "COSIGNATURE MODE", "cosignatureMode", "SET_OF_CODES", "15", "11", "", List.of("E:electronic", "C:chart"), false));
    list.add(new FileManDD.FieldSpec("1512", "MARKED SIGNED ON CHART BY", "markedSignedOnChartBy", "POINTER", "15", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "MARKED COSIGNED ON CHART BY", "markedCosignedOnChartBy", "POINTER", "15", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1601", "AMENDMENT DATE/TIME", "amendmentDateTime", "DATE_FM", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1602", "AMENDED BY", "amendedBy", "POINTER", "16", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1603", "AMENDMENT SIGNED", "amendmentSigned", "DATE_FM", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1604", "AMENDMENT SIGN BLOCK NAME", "amendmentSignBlockName", "STRING", "16", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1605", "AMENDMENT SIGN BLOCK TITLE", "amendmentSignBlockTitle", "STRING", "16", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1606", "ADMINISTRATIVE CLOSURE DATE", "administrativeClosureDate", "DATE_FM", "16", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1607", "ADMIN CLOSURE SIG BLOCK NAME", "adminClosureSigBlockName", "STRING", "16", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1608", "ADMIN CLOSURE SIG BLOCK TITLE", "adminClosureSigBlockTitle", "STRING", "16", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1609", "ARCHIVE/PURGE DATE/TIME", "archivePurgeDateTime", "DATE_FM", "16", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1610", "DELETED BY", "deletedBy", "POINTER", "16", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1611", "DELETION DATE", "deletionDate", "DATE_FM", "16", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1612", "REASON FOR DELETION", "reasonForDeletion", "SET_OF_CODES", "16", "12", "", List.of("P:privacy act", "A:administrative"), false));
    list.add(new FileManDD.FieldSpec("1613", "ADMINISTRATIVE CLOSURE MODE", "administrativeClosureMode", "SET_OF_CODES", "16", "13", "", List.of("M:manual", "S:scanned document"), false));
    list.add(new FileManDD.FieldSpec("1701", "SUBJECT (OPTIONAL description)", "subjectOptionalDescription", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1801", "VBC LINE COUNT", "vbcLineCount", "NUMBER", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2101", "ID PARENT", "idParent", "POINTER", "21", "1", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("15001", "VISIT ID", "visitId", "STRING", "150", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70201", "PROCEDURE SUMMARY CODE", "procedureSummaryCode", "SET_OF_CODES", "702", "1", "", List.of("1:Normal", "2:Abnormal", "3:Borderline", "4:Incomplete", "5:Machine Resulted"), false));
    list.add(new FileManDD.FieldSpec("70202", "DATE/TIME PERFORMED", "dateTimePerformed", "DATE_FM", "702", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89261", "VHA ENTERPRISE STANDARD TITLE", "vhaEnterpriseStandardTitle", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(75);
    addFields_8925_0(list);
    return new FileManDD.FileSchema("8925", "TIU DOCUMENT", "^TIU(8925,", List.copyOf(list));
  }

  private static void addFields_8925_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRINT NAME", "printName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("CL:CLASS", "DC:DOCUMENT CLASS", "DOC:TITLE", "CO:COMPONENT", "O:OBJECT"), true));
    list.add(new FileManDD.FieldSpec(".05", "PERSONAL OWNER", "personalOwner", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLASS OWNER", "classOwner", "POINTER", "0", "6", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "POINTER", "0", "7", "8925.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "IN USE", "inUse", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "SHARED", "shared", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "ORPHAN", "orphan", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HAS BOILTXT", "hasBoiltxt", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "NATIONAL STANDARD", "nationalStandard", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "POSTING INDICATOR", "postingIndicator", "SET_OF_CODES", "0", "14", "", List.of("C:crisis note", "W:warning", "A:allergy/ADR", "D:directive", "E:ineligible"), false));
    list.add(new FileManDD.FieldSpec(".15", "PRF FLAG", "prfFlag", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "UPLOAD DELIMITED ASCII HEADER", "uploadDelimitedAsciiHeader", "MULTIPLE", "ITEM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "UPLOAD TARGET FILE", "uploadTargetFile", "POINTER", "1", "1", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "LAYGO ALLOWED", "laygoAllowed", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.03", "TARGET TEXT FIELD SUBSCRIPT", "targetTextFieldSubscript", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "BOILERPLATE ON UPLOAD ENABLED", "boilerplateOnUploadEnabled", "SET_OF_CODES", "1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "UPLOAD CAPTIONED ASCII HEADER", "uploadCaptionedAsciiHeader", "MULTIPLE", "HEAD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BOILERPLATE TEXT", "boilerplateText", "WORD_PROCESSING", "DFLT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "OK TO DISTRIBUTE", "okToDistribute", "SET_OF_CODES", "3", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3.03", "SUPPRESS VISIT SELECTION", "suppressVisitSelection", "SET_OF_CODES", "3", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "UPLOAD LOOK-UP METHOD", "uploadLookUpMethod", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "COMMIT ACTION", "commitAction", "STRING", "4.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "RELEASE ACTION", "releaseAction", "STRING", "4.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.3", "VERIFICATION ACTION", "verificationAction", "STRING", "4.3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "DELETE ACTION", "deleteAction", "STRING", "4.4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.45", "PACKAGE REASSIGNMENT ACTION", "packageReassignmentAction", "STRING", "4.45", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "UPLOAD POST-FILING CODE", "uploadPostFilingCode", "STRING", "4.5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "ENTRY ACTION", "entryAction", "STRING", "4.6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "EXIT ACTION", "exitAction", "STRING", "4.7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "UPLOAD FILING ERROR CODE", "uploadFilingErrorCode", "STRING", "4.8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.9", "POST-SIGNATURE CODE", "postSignatureCode", "STRING", "4.9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EDIT TEMPLATE", "editTemplate", "STRING", "5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRINT METHOD", "printMethod", "STRING", "6", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "PRINT FORM HEADER", "printFormHeader", "STRING", "6.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "PRINT FORM NUMBER", "printFormNumber", "STRING", "6.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "PRINT GROUP", "printGroup", "NUMBER", "6.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.14", "ALLOW CUSTOM FORM HEADERS", "allowCustomFormHeaders", "SET_OF_CODES", "6.1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6.5", "ON BROWSE EVENT", "onBrowseEvent", "STRING", "6.5", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.51", "ON RETRACT EVENT", "onRetractEvent", "STRING", "6.51", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VISIT LINKAGE METHOD", "visitLinkageMethod", "STRING", "7", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VALIDATION METHOD", "validationMethod", "STRING", "8", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "OBJECT METHOD", "objectMethod", "STRING", "9", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEM", "item", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STAT AUTO PRINT EVENT", "statAutoPrintEvent", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ROUTINE AUTO PRINT EVENT", "routineAutoPrintEvent", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PROCESSING STEPS", "processingSteps", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DIALOG", "dialog", "MULTIPLE", "DIALOG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "VHA ENTERPRISE STANDARD TITLE", "vhaEnterpriseStandardTitle", "POINTER", "15", "1", "8926.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "MAP ATTEMPTED", "mapAttempted", "DATE_FM", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "MAP ATTEMPTED BY", "mapAttemptedBy", "POINTER", "15", "3", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(54);
    addFields_8925_1_0(list);
    return new FileManDD.FileSchema("8925.1", "TIU DOCUMENT DEFINITION", "^TIU(8925.1,", List.copyOf(list));
  }

  private static void addFields_8925_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCESS ID NUMBER", "processIdNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PROCESS BEGIN TIME", "processBeginTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PROCESS END TIME", "processEndTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT TEXT", "reportText", "WORD_PROCESSING", "TEXT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ERROR LOG ENTRIES", "errorLogEntries", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8925_2_0(list);
    return new FileManDD.FileSchema("8925.2", "TIU UPLOAD BUFFER", "^TIU(8925.2,", List.copyOf(list));
  }

  private static void addFields_8925_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ERROR CODE #", "errorCode", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ERROR TEXT", "errorText", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ALERT TYPE", "alertType", "SET_OF_CODES", "0", "3", "", List.of("I:information only", "F:follow-up action"), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8925_3_0(list);
    return new FileManDD.FileSchema("8925.3", "TIU UPLOAD ERROR DEFINITION", "^TIU(8925.3,", List.copyOf(list));
  }

  private static void addFields_8925_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DOCUMENT TYPE", "documentType", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ERROR DESCRIPTION", "errorDescription", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BUFFER FILE POINTER", "bufferFilePointer", "POINTER", "0", "5", "8925.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RESOLUTION STATUS", "resolutionStatus", "SET_OF_CODES", "0", "6", "", List.of("1:RESOLVED", "0:UNRESOLVED"), false));
    list.add(new FileManDD.FieldSpec(".07", "RESOLUTION DATE", "resolutionDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "EVENT TYPE", "eventType", "SET_OF_CODES", "0", "8", "", List.of("0:Success", "1:Filing Error", "2:Missing Field Error"), false));
    list.add(new FileManDD.FieldSpec(".09", "DIVISION", "division", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "HEADER TEXT", "headerText", "WORD_PROCESSING", "HEAD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MISSING FIELDS", "missingFields", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_8925_4_0(list);
    return new FileManDD.FileSchema("8925.4", "TIU UPLOAD LOG", "^TIU(8925.4,", List.copyOf(list));
  }

  private static void addFields_8925_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIU DOCUMENT NAME", "tiuDocumentName", "POINTER", "0", "1", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EDIT DATE/TIME", "editDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EDITED BY", "editedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INITIAL CHECKSUM", "initialChecksum", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FINAL CHECKSUM", "finalChecksum", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PRE-EDIT TEXT", "preEditText", "WORD_PROCESSING", "TEXT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REASSIGNMENT DATE/TIME", "reassignmentDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "REASSIGNED BY", "reassignedBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "INITIAL PATIENT", "initialPatient", "POINTER", "1", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "FINAL PATIENT", "finalPatient", "POINTER", "1", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "INITIAL VISIT DATE/TIME", "initialVisitDateTime", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "FINAL VISIT DATE/TIME", "finalVisitDateTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "INITIAL VISIT LOCATION", "initialVisitLocation", "POINTER", "1", "7", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "FINAL VISIT LOCATION", "finalVisitLocation", "POINTER", "1", "8", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "INITIAL VISIT TYPE", "initialVisitType", "SET_OF_CODES", "1", "9", "", List.of("A:ambulatory", "H:hospitalization", "I:in hospital", "T:telecommunications", "E:event (historical)"), false));
    list.add(new FileManDD.FieldSpec("1.1", "FINAL VISIT TYPE", "finalVisitType", "SET_OF_CODES", "1", "10", "", List.of("A:ambulatory", "H:hospitalization", "I:in hospital", "T:telecommunications", "E:event (historical)"), false));
    list.add(new FileManDD.FieldSpec("1.11", "INITIAL VISIT RECORD", "initialVisitRecord", "POINTER", "1", "11", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "FINAL VISIT RECORD", "finalVisitRecord", "POINTER", "1", "12", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DELETION DATE/TIME", "deletionDateTime", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DELETED BY", "deletedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "REASON FOR DELETION", "reasonForDeletion", "SET_OF_CODES", "2", "3", "", List.of("P:privacy act", "A:administrative"), false));
    list.add(new FileManDD.FieldSpec("3.01", "INTERDISCIPLINARY NOTE ACTION", "interdisciplinaryNoteAction", "SET_OF_CODES", "3", "1", "", List.of("a:Attachment", "d:Detachment"), false));
    list.add(new FileManDD.FieldSpec("3.02", "DATE/TIME OF ACTION", "dateTimeOfAction", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "PERSON", "person", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "ID ENTRY STATUS", "idEntryStatus", "POINTER", "3", "4", "8925.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "ID PARENT", "idParent", "POINTER", "3", "5", "8925", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_8925_5_0(list);
    return new FileManDD.FileSchema("8925.5", "TIU AUDIT TRAIL", "^TIU(8925.5,", List.copyOf(list));
  }

  private static void addFields_8925_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SYMBOL", "symbol", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SEQUENCE", "sequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "APPLIES TO", "appliesTo", "SET_OF_CODES", "0", "4", "", List.of("DOCMT:document", "DEF:document definition"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_8925_6_0(list);
    return new FileManDD.FileSchema("8925.6", "TIU STATUS", "^TIU(8925.6,", List.copyOf(list));
  }

  private static void addFields_8925_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIU DOCUMENT NUMBER", "tiuDocumentNumber", "POINTER", "0", "1", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "COSIGNATURE NEEDED", "cosignatureNeeded", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "EXPECTED SIGNER", "expectedSigner", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COSIGNATURE DATE/TIME", "cosignatureDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ACTUAL COSIGNER", "actualCosigner", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COSIGNER'S SIGNATURE BLOCK", "cosignerSSignatureBlock", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COSIGNER'S TITLE", "cosignerSTitle", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "COSIGNATURE MODE", "cosignatureMode", "SET_OF_CODES", "0", "8", "", List.of("E:electronic", "C:chart"), false));
    list.add(new FileManDD.FieldSpec(".09", "SIGNED BY SURROGATE", "signedBySurrogate", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_8925_7_0(list);
    return new FileManDD.FileSchema("8925.7", "TIU MULTIPLE SIGNATURE", "^TIU(8925.7,", List.copyOf(list));
  }

  private static void addFields_8925_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".03", "CASE SENSITIVE", "caseSensitive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "INCLUDE SPACES", "includeSpaces", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "TEXT TO SEARCH", "textToSearch", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ALERT MESSAGE", "alertMessage", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "SIGNER ALERT MESSAGE", "signerAlertMessage", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SEARCH STRING", "searchString", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CPRS TEAM", "cprsTeam", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VISIT LOCATION", "visitLocation", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "VISIT LOCATION STRING", "visitLocationString", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_8925_71_0(list);
    return new FileManDD.FileSchema("8925.71", "TIU TEXT EVENTS", "^TIU(8925.71,", List.copyOf(list));
  }

  private static void addFields_8925_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEARCH CATEGORY", "searchCategory", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CROSS-REFERENCE", "crossReference", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DISPLAY NAME", "displayName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED FILE", "associatedFile", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SCREEN", "screen", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOOK-UP CODE", "lookUpCode", "STRING", "2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_8925_8_0(list);
    return new FileManDD.FileSchema("8925.8", "TIU SEARCH CATEGORIES", "^TIU(8925.8,", List.copyOf(list));
  }

  private static void addFields_8925_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT", "document", "POINTER", "0", "1", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROBLEM", "problem", "POINTER", "0", "2", "9000011", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PURPOSE OF VISIT", "purposeOfVisit", "POINTER", "0", "3", "9000010.07", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CLINICAL TERM", "clinicalTerm", "POINTER", "0", "4", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROVIDER NARRATIVE", "providerNarrative", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ICD9 DIAGNOSIS", "icd9Diagnosis", "POINTER", "0", "6", "80", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8925_9_0(list);
    return new FileManDD.FileSchema("8925.9", "TIU PROBLEM LINK", "^TIU(8925.9,", List.copyOf(list));
  }

  private static void addFields_8925_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT", "document", "POINTER", "0", "1", "8925", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IMAGE", "image", "POINTER", "0", "2", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LINKED DATA OBJECT", "linkedDataObject", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8925_91_0(list);
    return new FileManDD.FileSchema("8925.91", "TIU EXTERNAL DATA LINK", "^TIU(8925.91,", List.copyOf(list));
  }

  private static void addFields_8925_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "PROGRESS NOTES", "progressNotes", "SET_OF_CODES", "1", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.02", "LAST PROGRESS NOTE PRINTED", "lastProgressNotePrinted", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PROGRESS NOTES DEFAULT PRINTER", "progressNotesDefaultPrinter", "POINTER", "1", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EXCLUDE FROM PN BATCH PRINT", "excludeFromPnBatchPrint", "SET_OF_CODES", "3", "1", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8925_93_0(list);
    return new FileManDD.FileSchema("8925.93", "TIU PRINT PARAMETERS", "^TIU(8925.93,", List.copyOf(list));
  }

  private static void addFields_8925_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LOCATION TO PRINT ON FOOTER", "locationToPrintOnFooter", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "LAST PROGRESS NOTE PRINTED", "lastProgressNotePrinted", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PROGRESS NOTES BATCH PRINTER", "progressNotesBatchPrinter", "POINTER", "1", "2", "3.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8925_94_0(list);
    return new FileManDD.FileSchema("8925.94", "TIU DIVISION PRINT PARAMETERS", "^TIU(8925.94,", List.copyOf(list));
  }

  private static void addFields_8925_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT DEFINITION", "documentDefinition", "POINTER", "0", "1", "8925.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUIRE RELEASE", "requireRelease", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "REQUIRE MAS VERIFICATION", "requireMasVerification", "SET_OF_CODES", "0", "3", "", List.of("1:YES, ALWAYS", "0:NO", "2:UPLOAD ONLY", "3:DIRECT ENTRY ONLY"), false));
    list.add(new FileManDD.FieldSpec(".04", "REQUIRE AUTHOR TO SIGN", "requireAuthorToSign", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "WHEN MAY CHART COPY BE PRINTED", "whenMayChartCopyBePrinted", "POINTER", "0", "5", "8925.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ROUTINE PRINT EVENT(S)", "routinePrintEventS", "SET_OF_CODES", "0", "6", "", List.of("R:release", "V:verification", "B:both"), false));
    list.add(new FileManDD.FieldSpec(".07", "STAT PRINT EVENT(S)", "statPrintEventS", "SET_OF_CODES", "0", "7", "", List.of("R:release", "V:verification", "B:both"), false));
    list.add(new FileManDD.FieldSpec(".08", "MANUAL PRINT AFTER ENTRY", "manualPrintAfterEntry", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "ALLOW CHART PRINT OUTSIDE MAS", "allowChartPrintOutsideMas", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "ALLOW >1 RECORDS PER VISIT", "allow1RecordsPerVisit", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "ENABLE IRT INTERFACE", "enableIrtInterface", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "IRT DEFICIENCY", "irtDeficiency", "POINTER", "0", "12", "393.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DEFAULT PRINTER", "defaultPrinter", "POINTER", "0", "13", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SUPPRESS DX/CPT ON ENTRY", "suppressDxCptOnEntry", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "FORCE RESPONSE TO EXPOSURES", "forceResponseToExposures", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "ASK DX/CPT ON ALL OPT VISITS", "askDxCptOnAllOptVisits", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "SEND ALERTS ON ADDENDA", "sendAlertsOnAddenda", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "ORDER ID ENTRIES BY TITLE", "orderIdEntriesByTitle", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "SEND ALERTS ON NEW ID ENTRY", "sendAlertsOnNewIdEntry", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SEND COSIGNATURE ALERT", "sendCosignatureAlert", "SET_OF_CODES", "0", "20", "", List.of("0:After Author has SIGNED", "1:Immediately"), false));
    list.add(new FileManDD.FieldSpec("1", "PROCESSING STEPS", "processingSteps", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIVISION", "division", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EDITOR SET-UP CODE", "editorSetUpCode", "STRING", "3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FILING ERROR ALERT RECIPIENTS", "filingErrorAlertRecipients", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USERS REQUIRING COSIGNATURE", "usersRequiringCosignature", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HEADING", "heading", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "FOOTER", "footer", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLOSING", "closing", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "JUSTIFY HEADING", "justifyHeading", "SET_OF_CODES", "9", "1", "", List.of("LJ:LEFT JUSTIFIED", "CJ:CENTER JUSTIFIED", "RJ:RIGHT JUSTIFIED"), false));
    list.add(new FileManDD.FieldSpec("9.02", "JUSTIFY FOOTER", "justifyFooter", "SET_OF_CODES", "9", "2", "", List.of("LJ:LEFT JUSTIFY", "CJ:CENTER JUSTIFY", "RJ:RIGHT JUSTIFY"), false));
    list.add(new FileManDD.FieldSpec("9.03", "JUSTIFY CLOSING", "justifyClosing", "SET_OF_CODES", "9", "3", "", List.of("LJ:LEFT JUSTIFY", "CJ:CENTER JUSTIFY", "RJ:RIGHT JUSTIFY"), false));
    list.add(new FileManDD.FieldSpec("9.04", "PAGE NUMBERS", "pageNumbers", "SET_OF_CODES", "9", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9.05", "JUSTIFY PAGE NUMBERS", "justifyPageNumbers", "SET_OF_CODES", "9", "5", "", List.of("LJ:LEFT JUSTIFIED", "CJ:CENTER JUSTIFIED", "RJ:RIGHT JUSTIFIED"), false));
    list.add(new FileManDD.FieldSpec("9.06", "INSERT BLANK LINES", "insertBlankLines", "NUMBER", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "EXCLUDE FROM COPY/PASTE", "excludeFromCopyPaste", "SET_OF_CODES", "10", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_8925_95_0(list);
    return new FileManDD.FileSchema("8925.95", "TIU DOCUMENT PARAMETERS", "^TIU(8925.95,", List.copyOf(list));
  }

  private static void addFields_8925_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATA CONVERTED", "dataConverted", "SET_OF_CODES", "0", "1", "", List.of("PN:PROGRESS NOTES", "DS:DISCHARGE SUMMARY"), true));
    list.add(new FileManDD.FieldSpec(".02", "START DATE", "startDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "COMPLETED DATE", "completedDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "STARTING IEN", "startingIen", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROCESSING IEN", "processingIen", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RECORDS PROCESSED", "recordsProcessed", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ERROR COUNTER", "errorCounter", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "STOPPING IEN", "stoppingIen", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ROLLBACK - START", "rollbackStart", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "ROLLBACK - STOP", "rollbackStop", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "HALT CONVERSION", "haltConversion", "SET_OF_CODES", "2", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_8925_97_0(list);
    return new FileManDD.FileSchema("8925.97", "TIU CONVERSIONS", "^TIU(8925.97,", List.copyOf(list));
  }

  private static void addFields_8925_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PERSON", "person", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PARENT DOCUMENT CLASS", "parentDocumentClass", "POINTER", "0", "2", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DEFAULT TYPE", "defaultType", "POINTER", "0", "3", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PERSONAL DOCUMENT LIST", "personalDocumentList", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8925_98_0(list);
    return new FileManDD.FileSchema("8925.98", "TIU PERSONAL DOCUMENT TYPE LIST", "^TIU(8925.98,", List.copyOf(list));
  }

  private static void addFields_8925_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENABLE ELECTRONIC SIGNATURE", "enableElectronicSignature", "SET_OF_CODES", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CHARACTERS PER LINE", "charactersPerLine", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "GRACE PERIOD FOR PURGE", "gracePeriodForPurge", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "GRACE PERIOD FOR SIGNATURE", "gracePeriodForSignature", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OPTIMIZE LIST BUILDING FOR", "optimizeListBuildingFor", "SET_OF_CODES", "0", "6", "", List.of("P:performance", "S:security"), false));
    list.add(new FileManDD.FieldSpec(".07", "SUPPRESS REVIEW NOTES PROMPT", "suppressReviewNotesPrompt", "SET_OF_CODES", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DEFAULT PRIMARY PROVIDER", "defaultPrimaryProvider", "SET_OF_CODES", "0", "8", "", List.of("0:NONE, DON'T PROMPT", "1:DEFAULT, BY LOCATION", "2:AUTHOR (IF PROVIDER)"), false));
    list.add(new FileManDD.FieldSpec(".09", "ASCII UPLOAD SOURCE", "asciiUploadSource", "SET_OF_CODES", "0", "9", "", List.of("H:host file server", "R:remote computer"), false));
    list.add(new FileManDD.FieldSpec(".1", "RECORD HEADER SIGNAL", "recordHeaderSignal", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "END OF MESSAGE SIGNAL", "endOfMessageSignal", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "BEGIN REPORT TEXT SIGNAL", "beginReportTextSignal", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "MAJOR DELIMITER", "majorDelimiter", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "FUTURE APPOINTMENT RANGE", "futureAppointmentRange", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PACE CHARACTER", "paceCharacter", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "UPLOAD HEADER FORMAT", "uploadHeaderFormat", "SET_OF_CODES", "0", "16", "", List.of("C:captioned", "D:delimited string"), false));
    list.add(new FileManDD.FieldSpec(".17", "UPLOAD PROTOCOL", "uploadProtocol", "SET_OF_CODES", "0", "17", "", List.of("a:ASCII", "k:KERMIT"), false));
    list.add(new FileManDD.FieldSpec(".18", "RUN UPLOAD FILER IN FOREGROUND", "runUploadFilerInForeground", "SET_OF_CODES", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "ENABLE CHART COPY PROMPT", "enableChartCopyPrompt", "SET_OF_CODES", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ENABLE DICTATION CONTROL", "enableDictationControl", "SET_OF_CODES", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "AMENDMENT SIGNATURE BLOCK", "amendmentSignatureBlock", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "BLANK CHARACTER STRING", "blankCharacterString", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "ENABLE NOTIFICATIONS DATE", "enableNotificationsDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "UPLOAD ERROR ALERT RECIPIENT", "uploadErrorAlertRecipient", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "START OF ADD SGNR ALERT PERIOD", "startOfAddSgnrAlertPeriod", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "END OF ADD SGNR ALERT PERIOD", "endOfAddSgnrAlertPeriod", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "LENGTH OF SIGNER ALERT PERIOD", "lengthOfSignerAlertPeriod", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "MINIMUM COPY WORDS", "minimumCopyWords", "NUMBER", "4", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.2", "COPY/PASTE VERIFY PERCENTAGE", "copyPasteVerifyPercentage", "NUMBER", "4", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.4", "COPY/PASTE USERCLASS", "copyPasteUserclass", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DICTATION INSTRUCTIONS", "dictationInstructions", "WORD_PROCESSING", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8925_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_8925_99_0(list);
    return new FileManDD.FileSchema("8925.99", "TIU PARAMETERS", "^TIU(8925.99,", List.copyOf(list));
  }

  private static void addFields_8926_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER NAME", "userName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DEFAULT LOCATION", "defaultLocation", "POINTER", "0", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REVIEW SCREEN SORT FIELD", "reviewScreenSortField", "SET_OF_CODES", "0", "3", "", List.of("P:patient", "D:document type", "R:reference date", "S:status", "C:completion date", "A:author", "E:expected cosigner"), false));
    list.add(new FileManDD.FieldSpec(".04", "REVIEW SCREEN SORT ORDER", "reviewScreenSortOrder", "SET_OF_CODES", "0", "4", "", List.of("A:ascending", "D:descending"), false));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY MENUS", "displayMenus", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "PATIENT SELECTION PREFERENCE", "patientSelectionPreference", "SET_OF_CODES", "0", "6", "", List.of("S:single", "M:multiple"), false));
    list.add(new FileManDD.FieldSpec(".07", "ASK 'Save changes?' AFTER EDIT", "askSaveChangesAfterEdit", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "ASK SUBJECT FOR PROGRESS NOTES", "askSubjectForProgressNotes", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "DEFAULT COSIGNER", "defaultCosigner", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "NUMBER OF NOTES ON REV SCREEN", "numberOfNotesOnRevScreen", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SUPPRESS REVIEW NOTES PROMPT", "suppressReviewNotesPrompt", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".21", "USE TEMPLATE REQD FLD HLITE", "useTemplateReqdFldHlite", "SET_OF_CODES", "2", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec(".22", "TEMPLATE REQD FLD HLITE COLOR", "templateReqdFldHliteColor", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "TEMPLATE REQD FLD NAV LOCATION", "templateReqdFldNavLocation", "SET_OF_CODES", "2", "3", "", List.of("0:TOP", "1:LEFT", "2:RIGHT", "3:BOTTOM"), false));
    list.add(new FileManDD.FieldSpec("1", "LOCATION BY DAY OF WEEK", "locationByDayOfWeek", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_8926_0(list);
    return new FileManDD.FileSchema("8926", "TIU PERSONAL PREFERENCES", "^TIU(8926,", List.copyOf(list));
  }

  private static void addFields_8926_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STANDARD TITLE", "standardTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "SUBJECT MATTER DOMAIN", "subjectMatterDomain", "POINTER", "0", "4", "8926.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ROLE", "role", "POINTER", "0", "5", "8926.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SETTING", "setting", "POINTER", "0", "6", "8926.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "SERVICE", "service", "POINTER", "0", "7", "8926.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DOCUMENT TYPE", "documentType", "POINTER", "0", "8", "8926.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODING SYSTEM", "codingSystem", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_8926_1_0(list);
    return new FileManDD.FileSchema("8926.1", "TIU VHA ENTERPRISE STANDARD TITLE", "^TIU(8926.1,", List.copyOf(list));
  }

  private static void addFields_8926_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBJECT MATTER DOMAIN", "subjectMatterDomain", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE EXPRESSION", "alternateExpression", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8926_2_0(list);
    return new FileManDD.FileSchema("8926.2", "TIU LOINC SUBJECT MATTER DOMAIN", "^TIU(8926.2,", List.copyOf(list));
  }

  private static void addFields_8926_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROLE", "role", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE EXPRESSION", "alternateExpression", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8926_3_0(list);
    return new FileManDD.FileSchema("8926.3", "TIU LOINC ROLE", "^TIU(8926.3,", List.copyOf(list));
  }

  private static void addFields_8926_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SETTING", "setting", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE EXPRESSION", "alternateExpression", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8926_4_0(list);
    return new FileManDD.FileSchema("8926.4", "TIU LOINC SETTING", "^TIU(8926.4,", List.copyOf(list));
  }

  private static void addFields_8926_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE", "service", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE EXPRESSION", "alternateExpression", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8926_5_0(list);
    return new FileManDD.FileSchema("8926.5", "TIU LOINC SERVICE", "^TIU(8926.5,", List.copyOf(list));
  }

  private static void addFields_8926_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT TYPE", "documentType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALTERNATE EXPRESSION", "alternateExpression", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8926_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8926_6_0(list);
    return new FileManDD.FileSchema("8926.6", "TIU LOINC DOCUMENT TYPE", "^TIU(8926.6,", List.copyOf(list));
  }

  private static void addFields_8926_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYNONYM", "synonym", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUBJECT MATTER DOMAIN", "subjectMatterDomain", "POINTER", "0", "2", "8926.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8926_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8926_72_0(list);
    return new FileManDD.FileSchema("8926.72", "TIU LOINC SMD SYNONYMS", "^TIU(8926.72,", List.copyOf(list));
  }

  private static void addFields_8926_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYNONYM", "synonym", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ROLE", "role", "POINTER", "0", "2", "8926.3", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8926_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8926_73_0(list);
    return new FileManDD.FileSchema("8926.73", "TIU LOINC ROLE SYNONYMS", "^TIU(8926.73,", List.copyOf(list));
  }

  private static void addFields_8926_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYNONYM", "synonym", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SETTING", "setting", "POINTER", "0", "2", "8926.4", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8926_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8926_74_0(list);
    return new FileManDD.FileSchema("8926.74", "TIU LOINC SETTING SYNONYMS", "^TIU(8926.74,", List.copyOf(list));
  }

  private static void addFields_8926_75_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYNONYM", "synonym", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SERVICE", "service", "POINTER", "0", "2", "8926.5", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8926_75() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8926_75_0(list);
    return new FileManDD.FileSchema("8926.75", "TIU LOINC SERVICE SYNONYMS", "^TIU(8926.75,", List.copyOf(list));
  }

  private static void addFields_8926_76_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYNONYM", "synonym", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOCUMENT TYPE", "documentType", "POINTER", "0", "2", "8926.6", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_8926_76() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_8926_76_0(list);
    return new FileManDD.FileSchema("8926.76", "TIU LOINC DOCUMENT TYPE SYNONYMS", "^TIU(8926.76,", List.copyOf(list));
  }

  private static void addFields_8927_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BLANK LINES", "blankLines", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("T:TEMPLATE", "G:GROUP TEMPLATE", "C:CLASS CONTAINER", "P:PERSONAL ROOT CONTAINER", "R:SHARED ROOT CONTAINER", "TF:TITLE ROOT FOLDER", "CF:CONSULT ROOT FOLDER", "OF:PROCEDURE ROOT FOLDER"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".05", "EXCLUDE FROM GROUP BOILERPLATE", "excludeFromGroupBoilerplate", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "PERSONAL OWNER", "personalOwner", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EDITOR CLASS", "editorClass", "POINTER", "0", "7", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DIALOG", "dialog", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "DISPLAY ONLY", "displayOnly", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "FIRST LINE", "firstLine", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".11", "ONE ITEM ONLY", "oneItemOnly", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "HIDE DIALOG ITEMS", "hideDialogItems", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "HIDE TREE ITEMS", "hideTreeItems", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".14", "INDENT ITEMS", "indentItems", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".15", "REMINDER DIALOG", "reminderDialog", "POINTER", "0", "15", "801.41", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "LOCK", "lock", "SET_OF_CODES", "0", "16", "", List.of("0:Not Locked", "1:Locked"), false));
    list.add(new FileManDD.FieldSpec(".17", "COM OBJECT", "comObject", "POINTER", "0", "17", "101.15", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "COM PARAM", "comParam", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "LINK", "link", "POINTER", "0", "19", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CONSULT LOCK", "consultLock", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "BOILERPLATE TEXT", "boilerplateText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEMS", "items", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8927() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_8927_0(list);
    return new FileManDD.FileSchema("8927", "TIU TEMPLATE", "^TIU(8927,", List.copyOf(list));
  }

  private static void addFields_8927_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("E:Edit Box", "C:Combo Box", "B:Button", "X:Check Boxes", "R:Radio Buttons", "D:Date", "N:Numeric", "H:Hyperlink", "W:Word Processing", "T:Text"), true));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "LENGTH", "length", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DEFAULT TEXT", "defaultText", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LIST MANAGER TEXT", "listManagerText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEFAULT INDEX", "defaultIndex", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "REQUIRED", "required", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".09", "SEPARATE LINES", "separateLines", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".1", "MAX LENGTH", "maxLength", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INDENT", "indent", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "PAD", "pad", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "MIN VALUE", "minValue", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "MAX VALUE", "maxValue", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "INCREMENT", "increment", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "DATE TYPE", "dateType", "SET_OF_CODES", "0", "16", "", List.of("D:DATE", "T:DATE & TIME", "R:DATE & REQUIRED TIME", "C:COMBO STYLE", "Y:COMBO YEAR ONLY", "M:COMBO YEAR & MONTH"), false));
    list.add(new FileManDD.FieldSpec(".17", "CONSULT LOCK", "consultLock", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "URL", "url", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ITEMS", "items", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8927_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_8927_1_0(list);
    return new FileManDD.FileSchema("8927.1", "TIU TEMPLATE FIELD", "^TIU(8927.1,", List.copyOf(list));
  }

  private static void addFields_8927_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNAUTHORIZED ABBREVIATION", "unauthorizedAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLASS", "classVal", "SET_OF_CODES", "0", "2", "", List.of("N:NATIONAL", "L:LOCAL"), true));
    list.add(new FileManDD.FieldSpec(".03", "ABBREVIATION EXACT MATCH", "abbreviationExactMatch", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ACTIVE", "I:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".05", "NOTE", "note", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8927_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8927_9_0(list);
    return new FileManDD.FileSchema("8927.9", "TIU UNAUTHORIZED ABBREVIATION", "^TIU(8927.9,", List.copyOf(list));
  }

  private static void addFields_8928_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PASTE DATE", "pasteDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PASTING USER", "pastingUser", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INSTITUTION", "institution", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PASTED TO IEN", "pastedToIen", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PASTED TO DOCUMENT LOCATION", "pastedToDocumentLocation", "POINTER", "0", "5", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "COPY FROM IEN", "copyFromIen", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "COPY FROM LOCATION", "copyFromLocation", "POINTER", "0", "7", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "COPY/PASTE MATCH PCT", "copyPasteMatchPct", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "CAPTURING APP", "capturingApp", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "OUTSIDE COPY", "outsideCopy", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "PARENT", "parent", "POINTER", "0", "11", "8928", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "FORCE SEARCH", "forceSearch", "SET_OF_CODES", "0", "12", "", List.of("0:NORMAL SEARCH", "1:FORCE SEARCH", "2:PREVENT SEARCH"), false));
    list.add(new FileManDD.FieldSpec("1", "PASTED TEXT", "pastedText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COPIED TEXT", "copiedText", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8928() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_8928_0(list);
    return new FileManDD.FileSchema("8928", "PASTED TEXT TRACKING", "^TIUP(8928,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double blankLines,
      String type,
      String status,
      String excludeFromGroupBoilerplate,
      String personalOwner,
      String editorClass,
      String dialog,
      String displayOnly,
      String firstLine,
      String oneItemOnly,
      String hideDialogItems,
      String hideTreeItems,
      String indentItems,
      String reminderDialog,
      String lock,
      String comObject,
      String comParam,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8927",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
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
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (blankLines != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(blankLines));
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, type);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, status);
      if (excludeFromGroupBoilerplate != null && !excludeFromGroupBoilerplate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, excludeFromGroupBoilerplate);
      if (personalOwner != null && !personalOwner.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, personalOwner);
      if (editorClass != null && !editorClass.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, editorClass);
      if (dialog != null && !dialog.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, dialog);
      if (displayOnly != null && !displayOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, displayOnly);
      if (firstLine != null && !firstLine.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, firstLine);
      if (oneItemOnly != null && !oneItemOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, oneItemOnly);
      if (hideDialogItems != null && !hideDialogItems.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, hideDialogItems);
      if (hideTreeItems != null && !hideTreeItems.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, hideTreeItems);
      if (indentItems != null && !indentItems.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, indentItems);
      if (reminderDialog != null && !reminderDialog.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, reminderDialog);
      if (lock != null && !lock.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, lock);
      if (comObject != null && !comObject.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, comObject);
      if (comParam != null && !comParam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, comParam);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

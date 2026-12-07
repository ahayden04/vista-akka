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
 *   Prefix: DVBA | Name: AUTOMATED MED INFO EXCHANGE | ^DIC(9.4) IEN: 173 | Wave: 2
 *   Owned FileMan Files: 11 (11 with live ^DD schemas, 229 total ^DD fields) | Primary File: #31 (^DIC(31,)
 *   Mapped RPCs: 195 | MUMPS Routines: 261
 */
@Component(id = "vista-dvba-173")
public class DVBA173Entity extends EventSourcedEntity<DVBA173Entity.State, DVBA173Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("31:^DIC(31,", "396:^DVB(396,", "396.1:^DVB(396.1,", "396.2:^DVB(396.2,", "396.3:^DVB(396.3,", "396.4:^DVB(396.4,", "396.5:^DVB(396.5,", "396.6:^DVB(396.6,", "396.7:^DVB(396.7,", "396.94:^DVB(396.94,", "396.95:^DVB(396.95,");
  public static final List<String> MAPPED_RPCS = List.of("DVBAB GET SET", "DVBAB REPORT CHECKLIST", "DVBAB CHECK CREDENTIALS", "DVBAB FIND EXAMS", "DVBAB SEND MSG", "DVBAB APPOINTMENT LIST", "DVBAB REPORT LISTS", "DVBAB PTINQ", "DVBAB INCREASE EXAM COUNT", "DVBAB HEALTH SUMMARY TEXT", "DVBAB 2507 PENDING REPORT", "DVBAB INST LIST", "DVBAB DATETIME", "DVBAB AMIS REPORT", "DVBAB SC VETERAN REPORT", "DVBAB PENDING C&P REPORT");
  public static final String PRIMARY_FILE_NUM = "31";
  public static final int DD_FILES_TYPED = 11;
  public static final int DD_FIELDS_TYPED = 229;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("31", buildSchema_31());
    map.put("396", buildSchema_396());
    map.put("396.1", buildSchema_396_1());
    map.put("396.2", buildSchema_396_2());
    map.put("396.3", buildSchema_396_3());
    map.put("396.4", buildSchema_396_4());
    map.put("396.5", buildSchema_396_5());
    map.put("396.6", buildSchema_396_6());
    map.put("396.7", buildSchema_396_7());
    map.put("396.94", buildSchema_396_94());
    map.put("396.95", buildSchema_396_95());
    return Map.copyOf(map);
  }

  private static void addFields_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DX CODE", "dxCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SENSITIVE CONDITION PRINT NAME", "sensitiveConditionPrintName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LONG DESCRIPTION", "longDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RELATED ICD CODES", "relatedIcdCodes", "MULTIPLE", "ICD", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_31_0(list);
    return new FileManDD.FileSchema("31", "DISABILITY CONDITION", "^DIC(31,", List.copyOf(list));
  }

  private static void addFields_396_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "ADDITIONAL REMARKS", "additionalRemarks", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "C-NUMBER", "cNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SOC SEC NUMBER", "socSecNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMISSION DATE", "admissionDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NOTICE OF DISCHARGE", "noticeOfDischarge", "SET_OF_CODES", "0", "5", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("4.5", "NOTICE/DISCHG STATUS", "noticeDischgStatus", "SET_OF_CODES", "0", "9", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("4.6", "NOTICE OF DISCHARGE DIVISION", "noticeOfDischargeDivision", "POINTER", "6", "9", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "NOTICE OF DISCHARGE TRAN DATE", "noticeOfDischargeTranDate", "DATE_FM", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "NOTICE/DISCHG COMPLETION DATE", "noticeDischgCompletionDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.9", "EDIT4.5", "edit45", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HOSPITAL SUMMARY", "hospitalSummary", "SET_OF_CODES", "0", "6", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("5.5", "HOSPITAL SUMMARY STATUS", "hospitalSummaryStatus", "SET_OF_CODES", "0", "11", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("5.6", "HOSPITAL SUMMARY DIVISION", "hospitalSummaryDivision", "POINTER", "6", "11", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "HOSPITAL SUMMARY TRAN DATE", "hospitalSummaryTranDate", "DATE_FM", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.8", "HOSP SUMMARY COMPLETION DATE", "hospSummaryCompletionDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.9", "EDIT5.5", "edit55", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CERTIFICATE (21-DAY)", "certificate21Day", "SET_OF_CODES", "0", "7", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("6.5", "(21-DAY) CERTIFICATE STATUS", "f6_5_21DayCertificateStatus", "SET_OF_CODES", "0", "13", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("6.6", "CERTIFICATE (21-DAY) DIVISION", "certificate21DayDivision", "POINTER", "6", "13", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.7", "CERTIFICATE (21-DAY) TRAN DATE", "certificate21DayTranDate", "DATE_FM", "7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.8", "(21-DAY) COMPLETION DATE", "f6_8_21DayCompletionDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.81", "21 DAY CERT TEXT", "f6_81_21DayCertText", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.82", "21 DAY CERT RELEASE STATUS", "f6_82_21DayCertReleaseStatus", "SET_OF_CODES", "4", "1", "", List.of("R:RELEASED, READY TO PRINT", "P:PRINTED BY RO", "N:NEW"), false));
    list.add(new FileManDD.FieldSpec("6.83", "21 DAY CERT MAS RELEASE DATE", "f6_83_21DayCertMasReleaseDate", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.84", "21 DAY CERT RELEASED BY", "f6_84_21DayCertReleasedBy", "POINTER", "4", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.85", "DATE 21 DAY CERT PRINTED BY RO", "date21DayCertPrintedByRo", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.86", "21 DAY CERT TO DATE", "f6_86_21DayCertToDate", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.87", "21 DAY CERT WARD", "f6_87_21DayCertWard", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.88", "21 DAY CERT BED", "f6_88_21DayCertBed", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.89", "21 DAY CERT PRINTED BY", "f6_89_21DayCertPrintedBy", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.9", "EDIT6.5", "edit65", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OTHER/EXAM (REVIEW REMARKS)", "otherExamReviewRemarks", "SET_OF_CODES", "0", "8", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("7.6", "OTHER/EXAM LISTED IN REM DIV", "otherExamListedInRemDiv", "POINTER", "6", "15", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.7", "OTHER/EXAM LISTED TRAN DATE", "otherExamListedTranDate", "DATE_FM", "7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATUS OF OTHER/EXAM", "statusOfOtherExam", "SET_OF_CODES", "0", "15", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("8.5", "OTHER/EXAM COMPLETION DATE", "otherExamCompletionDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "EDIT8", "edit8", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SPECIAL REPORT", "specialReport", "SET_OF_CODES", "0", "16", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("9.6", "SPECIAL REPORT DIVISION", "specialReportDivision", "POINTER", "6", "17", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.7", "SPECIAL REPORT TRAN DATE", "specialReportTranDate", "DATE_FM", "7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS OF SPECIAL REPORT", "statusOfSpecialReport", "SET_OF_CODES", "0", "17", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("10.5", "SPECIAL REPORT COMPLETION DATE", "specialReportCompletionDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.7", "EDIT10", "edit10", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMPETENCY REPORT", "competencyReport", "SET_OF_CODES", "0", "18", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("11.6", "COMPETENCY REPORT DIVISION", "competencyReportDivision", "POINTER", "6", "19", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.7", "COMPETENCY REPORT TRAN DATE", "competencyReportTranDate", "DATE_FM", "7", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STATUS OF COMPETENCY REPORT", "statusOfCompetencyReport", "SET_OF_CODES", "0", "19", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("12.5", "COMPETENCY RPT COMPLETION DATE", "competencyRptCompletionDate", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.7", "EDIT12", "edit12", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VA FORM 21-2680", "vaForm212680", "SET_OF_CODES", "0", "20", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("13.6", "VA FORM 21-2680 DIVISION", "vaForm212680Division", "POINTER", "6", "21", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.7", "VA FORM 21-2680 TRAN DATE", "vaForm212680TranDate", "DATE_FM", "7", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "STATUS OF VA FORM 21-2680", "statusOfVaForm212680", "SET_OF_CODES", "0", "21", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("14.5", "FORM 21-2680 COMPLETION DATE", "form212680CompletionDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.7", "EDIT14", "edit14", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ASSET INFORMATION", "assetInformation", "SET_OF_CODES", "0", "22", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("15.6", "ASSET INFORMATION DIVISION", "assetInformationDivision", "POINTER", "6", "23", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.7", "ASSET INFORMATION TRAN DATE", "assetInformationTranDate", "DATE_FM", "7", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STATUS OF ASSET INFORMATION", "statusOfAssetInformation", "SET_OF_CODES", "0", "23", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("16.5", "ASSET INFO COMPLETION DATE", "assetInfoCompletionDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "EDIT16", "edit16", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ADMISSION REPORT", "admissionReport", "SET_OF_CODES", "0", "24", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("17.4", "ADMISSION REPORT STATUS", "admissionReportStatus", "SET_OF_CODES", "1", "7", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("17.6", "ADMISSION REPORT DIVISION", "admissionReportDivision", "POINTER", "6", "7", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.7", "ADMISSION REPORT TRAN DATE", "admissionReportTranDate", "DATE_FM", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.8", "ADMISSION RPT COMPLETION DATE", "admissionRptCompletionDate", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.9", "EDIT17.4", "edit174", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "OPT TREATMENT RPT (DATE RANGE)", "optTreatmentRptDateRange", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.6", "OPT TREATMENT RPT DIVISION", "optTreatmentRptDivision", "POINTER", "6", "26", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.7", "OPT TREATMENT RPT TRAN DATE", "optTreatmentRptTranDate", "DATE_FM", "7", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "STATUS OF OPT TREATMENT RPT", "statusOfOptTreatmentRpt", "SET_OF_CODES", "0", "26", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("19.5", "OPT TREAT RPT COMPLETION DATE", "optTreatRptCompletionDate", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.7", "EDIT19", "edit19", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BEGINNING DATE/CARE (CHAP 17)", "beginningDateCareChap17", "SET_OF_CODES", "0", "27", "", List.of("YES:YES", "NO:NO"), true));
    list.add(new FileManDD.FieldSpec("20.6", "BEGINNING DATE/CARE DIVISION", "beginningDateCareDivision", "POINTER", "6", "28", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.7", "BEGINNING DATE/CARE TRAN DATE", "beginningDateCareTranDate", "DATE_FM", "7", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "STATUS-BEG DATE/CARE (CHAP 17)", "statusBegDateCareChap17", "SET_OF_CODES", "0", "28", "", List.of("P:PENDING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec("21.5", "BEG/DATE/CARE COMPLETION DATE", "begDateCareCompletionDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.7", "EDIT21", "edit21", "STRING", "2", "5", "", List.of(), false));
  }

  private static void addFields_396_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("22", "*ADDITIONAL REMARKS", "additionalRemarks2", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DATE OF REQUEST", "dateOfRequest", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DATE LAST STATUS EDIT", "dateLastStatusEdit", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FINALIZATION DATE", "finalizationDate", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "FINALIZED BY", "finalizedBy", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "REQUESTING LOCATION", "requestingLocation", "STRING", "2", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "REQUESTED BY", "requestedBy", "STRING", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "DIVISION", "division", "POINTER", "2", "9", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("30", "DOCUMENT TYPE", "documentType", "SET_OF_CODES", "2", "10", "", List.of("L:ACTIVITY DATE", "A:ADMISSION DATE"), true));
  }

  private static FileManDD.FileSchema buildSchema_396() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(89);
    addFields_396_0(list);
    addFields_396_1(list);
    return new FileManDD.FileSchema("396", "FORM 7131", "^DVB(396,", List.copyOf(list));
  }

  private static void addFields_396_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "*DAYS TO KEEP 2507 HISTORY", "daysToKeep2507History", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ALL ADMISSIONS REPORT DATE", "allAdmissionsReportDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISCHARGE REPORT DATE", "dischargeReportDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INCOMPETENT REPORT DATE", "incompetentReportDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "READMISSION REPORT DATE", "readmissionReportDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SERVICE-CONNECTED REPORT DATE", "serviceConnectedReportDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PENSION/A&A REPORT DATE", "pensionAAReportDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*NUMBER OF DAYS TO KEEP HISTOR", "numberOfDaysToKeepHistor", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REGIONAL OFFICES ALLOWED", "regionalOfficesAllowed", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REMOTE SITE (7131)", "remoteSite7131", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REMOTE SITE (2507)", "remoteSite2507", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "2507 INTEGRITY REPORT STATUS", "f14_2507IntegrityReportStatus", "SET_OF_CODES", "0", "15", "", List.of("1:OPEN", "2:COMPLETED", "3:ALL", "4:OFF"), true));
    list.add(new FileManDD.FieldSpec("15", "C&P ROUTING LOCATION", "cPRoutingLocation", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "RUN NEW REQUESTS ON SATURDAY?", "runNewRequestsOnSaturday", "SET_OF_CODES", "0", "14", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("17", "APPT LINKING ENHANCED DIALOGUE", "apptLinkingEnhancedDialogue", "SET_OF_CODES", "0", "18", "", List.of("0:OFF", "1:ON"), true));
    list.add(new FileManDD.FieldSpec("18", "C&P REPORT PARAMETER", "cPReportParameter", "SET_OF_CODES", "0", "19", "", List.of("0:OFF", "1:ON"), true));
    list.add(new FileManDD.FieldSpec("50", "LAST EXAM NUMBER", "lastExamNumber", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "POST INIT SCRATCH", "postInitScratch", "STRING", "POST", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_396_1_0(list);
    return new FileManDD.FileSchema("396.1", "AMIE SITE PARAMETER", "^DVB(396.1,", List.copyOf(list));
  }

  private static void addFields_396_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "7132 ADMISSION DATE", "f1_7132AdmissionDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "7132 ADMISSION POINTER", "f2_7132AdmissionPointer", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "7132 STATUS", "f3_7132Status", "SET_OF_CODES", "0", "4", "", List.of("P:PRINTED", "R:READY TO PRINT"), false));
    list.add(new FileManDD.FieldSpec("3.5", "7132 ROUTING LOCATION", "f3_5_7132RoutingLocation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE 7132 PRINTED", "date7132Printed", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "7132 PRINTED BY", "f5_7132PrintedBy", "POINTER", "0", "6", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_2_0(list);
    return new FileManDD.FileSchema("396.2", "AMIE REPORT", "^DVB(396.2,", List.copyOf(list));
  }

  private static void addFields_396_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUEST DATE", "requestDate", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REGIONAL OFFICE NUMBER", "regionalOfficeNumber", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "REQUESTER", "requester", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE REPORTED TO MAS", "dateReportedToMas", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE SCHEDULING COMPLETED", "dateSchedulingCompleted", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE COMPLETED", "dateCompleted", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE STATUS LAST CHANGED", "dateStatusLastChanged", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRIORITY OF EXAM", "priorityOfExam", "SET_OF_CODES", "0", "10", "", List.of("T:TERMINAL", "P:POW", "OS:ORIGINAL SC", "ON:ORIGINAL NSC", "I:INCREASE", "R:REVIEW", "OTR:OTHER", "E:INSUFFICIENT EXAM", "AO:AGENT ORANGE", "BDD:BEN DELIV AT DISCHG", "QS:QUICK START", "IDES:IDES"), true));
    list.add(new FileManDD.FieldSpec("9.1", "CLAIM TYPE", "claimType", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OTHER DISABILITIES [Line 1]", "otherDisabilitiesLine1", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "OTHER DISABILITIES [Line 2]", "otherDisabilitiesLine2", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "OTHER DISABILITIES [Line 3]", "otherDisabilitiesLine3", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSCRIPTION DATE", "transcriptionDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE APPROVED", "dateApproved", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE RELEASED", "dateReleased", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RELEASED BY", "releasedBy", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE PRINTED BY THE RO", "datePrintedByTheRo", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRINTED BY", "printedBy", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "REQUEST STATUS", "requestStatus", "POINTER", "0", "18", "396.33", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "ELAPSED TIME", "elapsedTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CANCELLED BY", "cancelledBy", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CLAIM FOLDER REQUIRED?", "claimFolderRequired", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("21.1", "ELECTRONIC CLAIM FOLDER AVAIL", "electronicClaimFolderAvail", "SET_OF_CODES", "5", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("22", "OTHER DOCUMENTS REQUIRED?", "otherDocumentsRequired", "SET_OF_CODES", "1", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("23", "REMARKS", "remarks", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.3", "LAST EXAM ADD DATE", "lastExamAddDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.4", "LAST PERSON TO ADD EXAM", "lastPersonToAddExam", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "REMARKS MODIFICATION DATE", "remarksModificationDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.6", "REMARKS MODIFIED BY", "remarksModifiedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ROUTING LOCATION", "routingLocation", "POINTER", "1", "4", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "APPROVED BY", "approvedBy", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "APPROVAL DATE/TIME", "approvalDateTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "*EXAM", "exam", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.5", "RETURNED TO OWNER SITE BY", "returnedToOwnerSiteBy", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OWNER DOMAIN", "ownerDomain", "POINTER", "0", "22", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LAST RATING EXAM DATE", "lastRatingExamDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ORIGINAL REQUEST POINTER", "originalRequestPointer", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "TRANSFERRED TO ANOTHER SITE?", "transferredToAnotherSite", "SET_OF_CODES", "4", "1", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "DATE TRANSFERRED TO OTHER SITE", "dateTransferredToOtherSite", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DATE TRANSFRD IN FRM REM SITE", "dateTransfrdInFrmRemSite", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE ALL TRANSFERS RETURNED", "dateAllTransfersReturned", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "REROUTE DATE/TIME", "rerouteDateTime", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ORIGINAL 2507 REQUEST", "original2507Request", "POINTER", "5", "1", "396.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGINAL 2507 PROCESSING TIME", "original2507ProcessingTime", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "REQUEST UUID", "requestUuid", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SPECIAL CONSIDERATIONS", "specialConsiderations", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "INSUFFICIENT REQUEST", "insufficientRequest", "SET_OF_CODES", "10", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_396_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_396_3_0(list);
    return new FileManDD.FileSchema("396.3", "2507 REQUEST", "^DVB(396.3,", List.copyOf(list));
  }

  private static void addFields_396_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXAM REFERENCE NUMBER", "examReferenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "2507 REQUEST", "f_02_2507Request", "POINTER", "0", "2", "396.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EXAM TYPE", "examType", "POINTER", "0", "3", "396.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("O:OPEN", "C:COMPLETED", "X:CANCELED BY MAS", "RX:CANCELED BY RO", "T:TRANSFERRED OUT"), false));
    list.add(new FileManDD.FieldSpec(".05", "WORK SHEET PRINTED", "workSheetPrinted", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE OF EXAM", "dateOfExam", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EXAMINING PHYSICIAN", "examiningPhysician", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FEE EXAM", "feeExam", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".09", "EXAM PLACE", "examPlace", "SET_OF_CODES", "0", "9", "", List.of("C:CLINIC", "F:FEE LOCATION", "O:OTHER STATION"), false));
    list.add(new FileManDD.FieldSpec(".1", "DOCTOR'S ELECTRONIC SIGNATURE", "doctorSElectronicSignature", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INSUFFICIENT REASON", "insufficientReason", "POINTER", "0", "11", "396.94", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ORIGINAL PROVIDER", "originalProvider", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CAPRI TEMPLATE ID", "capriTemplateId", "POINTER", "2", "1", "396.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CANCELLATION DATE/TIME", "cancellationDateTime", "DATE_FM", "CAN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CANCELED BY", "canceledBy", "POINTER", "CAN", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CANCELLATION REASON", "cancellationReason", "POINTER", "CAN", "3", "396.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CANCELLATION COMMENTS", "cancellationComments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DATE TRANSFERRED OUT", "dateTransferredOut", "DATE_FM", "TRAN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TRANSFERRED OUT BY", "transferredOutBy", "STRING", "TRAN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "TRANSFERRED OUT TO", "transferredOutTo", "POINTER", "TRAN", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "DATE TRANSFERRED IN", "dateTransferredIn", "DATE_FM", "TRAN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DATE RETURNED TO OWNER SITE", "dateReturnedToOwnerSite", "DATE_FM", "TRAN", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "EXAM RESULTS", "examResults", "WORD_PROCESSING", "RES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "EXAM RESULTS RTF", "examResultsRtf", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "EXAM RESULTS XML", "examResultsXml", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "XML DAS CONFIRMATION", "xmlDasConfirmation", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "XML TRANSMISSION DATE/TIME", "xmlTransmissionDateTime", "DATE_FM", "TRAN", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TIU DOCUMENT ID", "tiuDocumentId", "POINTER", "0", "13", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "INSUFFICIENT REMARKS", "insufficientRemarks", "WORD_PROCESSING", "INREM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "DATE TRANSCRIPTION COMPLETE", "dateTranscriptionComplete", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CONTRACTOR", "contractor", "POINTER", "CNTRCTR", "1", "396.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "DATE TRANSFERRED TO CONTRACTOR", "dateTransferredToContractor", "DATE_FM", "CNTRCTR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DATE RECEIVED FROM CONTRACTOR", "dateReceivedFromContractor", "DATE_FM", "CNTRCTR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "REMARKS SENT TO CONTRACTOR", "remarksSentToContractor", "WORD_PROCESSING", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_396_4_0(list);
    return new FileManDD.FileSchema("396.4", "2507 EXAM", "^DVB(396.4,", List.copyOf(list));
  }

  private static void addFields_396_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("0:INACTIVE", "1:ACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1", "*SEQUENCE", "sequence", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_396_5_0(list);
    return new FileManDD.FileSchema("396.5", "2507 CANCELLATION REASON", "^DVB(396.5,", List.copyOf(list));
  }

  private static void addFields_396_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "AMIE WORKSHEET #", "amieWorksheet", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "BODY SYSTEM", "bodySystem", "POINTER", "0", "3", "396.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PRINT NAME", "printName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "REPORTING PROGRAM NAME", "reportingProgramName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*RELATED DISABILITIES", "relatedDisabilities", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_396_6_0(list);
    return new FileManDD.FileSchema("396.6", "AMIE EXAM", "^DVB(396.6,", List.copyOf(list));
  }

  private static void addFields_396_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "*RELATED DISABILITIES", "relatedDisabilities", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_396_7_0(list);
    return new FileManDD.FileSchema("396.7", "2507 BODY SYSTEM", "^DVB(396.7,", List.copyOf(list));
  }

  private static void addFields_396_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSUFFICIENT REASON", "insufficientReason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INSUFFICIENT CODE", "insufficientCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INSUFFICIENT REASON (REPORT)", "insufficientReasonReport", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_396_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_396_94_0(list);
    return new FileManDD.FileSchema("396.94", "2507 INSUFFICIENT REASONS", "^DVB(396.94,", List.copyOf(list));
  }

  private static void addFields_396_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INITIAL APPT DATE", "initialApptDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ORIGINAL APPT DATE", "originalApptDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CURRENT APPT DATE", "currentApptDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "VETERAN CANCELLATION", "veteranCancellation", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".05", "VETERAN REQ APPT DATE", "veteranReqApptDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "2507 REQUEST", "f_06_2507Request", "POINTER", "0", "6", "396.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "APPOINTMENT STATUS", "appointmentStatus", "SET_OF_CODES", "0", "7", "", List.of("1:ACTIVE", "0:CANCELLED"), true));
    list.add(new FileManDD.FieldSpec(".08", "DATE APPT CANCELLED", "dateApptCancelled", "DATE_FM", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_396_95_0(list);
    return new FileManDD.FileSchema("396.95", "AMIE C&P EXAM TRACKING", "^DVB(396.95,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(31) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbreviation,
      Double dxCode,
      String sensitiveConditionPrintName,
      Double number,
      String longDescription,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "31",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (dxCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(dxCode));
      if (sensitiveConditionPrintName != null && !sensitiveConditionPrintName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, sensitiveConditionPrintName);
      if (longDescription != null && !longDescription.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, longDescription);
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
      return new State(id, "DVBA", 173, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvba-173-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvba-173-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvba-173-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVBA173Entity(EventSourcedEntityContext context) {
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

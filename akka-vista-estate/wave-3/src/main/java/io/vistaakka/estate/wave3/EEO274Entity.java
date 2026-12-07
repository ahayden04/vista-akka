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
 *   Prefix: EEO | Name: EEO COMPLAINT TRACKING | ^DIC(9.4) IEN: 274 | Wave: 3
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 137 total ^DD fields) | Primary File: #786 (^EEO(786,)
 *   Mapped RPCs: 0 | MUMPS Routines: 28
 */
@Component(id = "vista-eeo-274")
public class EEO274Entity extends EventSourcedEntity<EEO274Entity.State, EEO274Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("785:^EEO(785,", "785.1:^EEO(785.1,", "785.2:^EEO(785.2,", "785.5:^EEO(785.5,", "786:^EEO(786,", "787.5:^EEO(787.5,", "789.5:^EEO(789.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "786";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 137;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("785", buildSchema_785());
    map.put("785.1", buildSchema_785_1());
    map.put("785.2", buildSchema_785_2());
    map.put("785.5", buildSchema_785_5());
    map.put("786", buildSchema_786());
    map.put("787.5", buildSchema_787_5());
    map.put("789.5", buildSchema_789_5());
    return Map.copyOf(map);
  }

  private static void addFields_785_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPLAINANT", "complainant", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STREET ADDRESS", "streetAddress", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CITY", "city", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATE", "state", "POINTER", "5", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".091", "ZIP CODE", "zipCode", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "CASE", "caseVal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "OEO NUMBER", "oeoNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "CASE NO.", "caseNo", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATION NO.", "stationNo", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATION GROUP", "stationGroup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERVICE", "service", "POINTER", "0", "4", "730", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "POSITION/GRADE", "positionGrade", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "JOB TITLE", "jobTitle", "STRING", "5", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REP'S NAME", "repSName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REP'S PHONE NO.", "repSPhoneNo", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REP'S STREET ADDR.", "repSStreetAddr", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REP'S CITY ADDR.", "repSCityAddr", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REP'S STATE ADDR.", "repSStateAddr", "POINTER", "0", "11", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REP'S ZIP CODE", "repSZipCode", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COUNSELOR'S NAME", "counselorSName", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "TOTAL COUNSELOR DAYS", "totalCounselorDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "DATE OF INCIDENT", "dateOfIncident", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.7", "DATE INITIAL CONTACT/INTERVIEW", "dateInitialContactInterview", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE NOTICE OF FINAL INTERVIEW", "dateNoticeOfFinalInterview", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.3", "DATE REQUEST FOR ADD'L INFO", "dateRequestForAddLInfo", "DATE_FM", "5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.4", "DATE ADDITIONAL INFO. RECEIVED", "dateAdditionalInfoReceived", "DATE_FM", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "DATE OF INFORMAL RESOLUTION", "dateOfInformalResolution", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.7", "DATE EXTENSION REQUESTED", "dateExtensionRequested", "DATE_FM", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.9", "LENGTH OF EXTENSION GRANTED", "lengthOfExtensionGranted", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DATE FORMAL COMPLAINT FILED", "dateFormalComplaintFiled", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.05", "DATE UNION GRIEVANCE FILED", "dateUnionGrievanceFiled", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.07", "DATE MSPB APPEAL FILED", "dateMspbAppealFiled", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "OFFICE COMPLAINT FILED WITH", "officeComplaintFiledWith", "SET_OF_CODES", "5", "14", "", List.of("OEO:Office of Equal Opportunity", "CO:Central Office", "STN:Station", "SEC:Secretary of Veteran Affairs"), false));
    list.add(new FileManDD.FieldSpec("16.5", "DATE COUNS. INFORMED OF F.C.", "dateCounsInformedOfFC", "DATE_FM", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "DATE COUNSELOR FILED REPORT", "dateCounselorFiledReport", "DATE_FM", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.75", "DATE COMP REC'D BY EEO OFF.", "dateCompRecDByEeoOff", "DATE_FM", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "ISSUE CODES", "issueCodes", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "BASIS", "basis", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ISSUE CODE COMMENTS", "issueCodeComments", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATE OF LETTER OF ACKNOW.", "dateOfLetterOfAcknow", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE TO OGC FOR ACC/REJ", "dateToOgcForAccRej", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE ACCEPTED BY OGC", "dateAcceptedByOgc", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.3", "DATE DISMISSED BY OGC", "dateDismissedByOgc", "DATE_FM", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "TOTAL DAYS OGC ACC/REJ", "totalDaysOgcAccRej", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "DATE TO OGC FOR FINAL DECISION", "dateToOgcForFinalDecision", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.6", "TOTAL DAYS/OGC FINAL DECISION", "totalDaysOgcFinalDecision", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DATE COMPLAINT ACCEPTED BY STN", "dateComplaintAcceptedByStn", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "TOTAL DAYS ACCEPTANCE", "totalDaysAcceptance", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DATE INVESTIGATOR REQUESTED", "dateInvestigatorRequested", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.5", "INVESTIGATOR'S NAME", "investigatorSName", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "INITIAL INV DATE ASSIGNED", "initialInvDateAssigned", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "INV REPORT RECEIVED DATE", "invReportReceivedDate", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TOTAL INVESTIGATION DAYS", "totalInvestigationDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.5", "DATE COMP RECEIVED ADV/RIGHTS", "dateCompReceivedAdvRights", "DATE_FM", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.6", "DATE COMP MAKES ELECTION", "dateCompMakesElection", "DATE_FM", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "DATE COMP SENT ADV/RIGHTS", "dateCompSentAdvRights", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TOTAL DAYS ASSIGN INV.", "totalDaysAssignInv", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DATE EEOC HEARING REQUESTED", "dateEeocHearingRequested", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DATE EEOC HEARING CONDUCTED", "dateEeocHearingConducted", "DATE_FM", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "TOTAL DAYS FOR EEOC HEARING", "totalDaysForEeocHearing", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.2", "EEOC APPEAL", "eeocAppeal", "DATE_FM", "5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.4", "EEOC APPEAL #2", "eeocAppeal2", "DATE_FM", "5", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.5", "DATE FINAL AGENCY DEC. ISSUED", "dateFinalAgencyDecIssued", "DATE_FM", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DATE CIVIL ACTION FILED", "dateCivilActionFiled", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "DATE CLOSED", "dateClosed", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48.5", "DELETED", "deleted", "SET_OF_CODES", "12", "2", "", List.of("D:DELETED"), false));
    list.add(new FileManDD.FieldSpec("49", "REASON CLOSED", "reasonClosed", "SET_OF_CODES", "4", "2", "", List.of("1:SETTLEMENT", "2:AGENCY DECISION", "3:REJECTION BY OGC", "4:CIVIL ACTION FILED", "5:WITHDRAWAL", "6:CANCELLATION", "7:FAILURE TO PROSECUTE", "8:OTHER"), false));
    list.add(new FileManDD.FieldSpec("50", "TOTAL PROCESSING DAYS", "totalProcessingDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "TOTAL COUNSELOR REPORT DAYS", "totalCounselorReportDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "TOTAL DAYS FOR ADVISE/RIGHTS", "totalDaysForAdviseRights", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "TOTAL DAYS TO REQ EEOC HEARING", "totalDaysToReqEeocHearing", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "TOTAL DAYS TO MAKE ELECTION", "totalDaysToMakeElection", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "TOTAL DAYS FOR FAD DECISION", "totalDaysForFadDecision", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "180 DAYS", "f57_180Days", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "NARRATIVE INFORMATION", "narrativeInformation", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CORRECTIVE ACTION", "correctiveAction", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "TRANSMIT FLAG", "transmitFlag", "STRING", "XMT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "COMPLAINT STATUS", "complaintStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "180 DAYS OFF SITE PROCESSING", "f64_180DaysOffSiteProcessing", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static void addFields_785_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("71", "EEOC APPEAL RESOLUTIONS", "eeocAppealResolutions", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.5", "EEOC APPEAL RESOLUTIONS (#2)", "eeocAppealResolutions2", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "CIVIL ACTION RESOLUTIONS", "civilActionResolutions", "STRING", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "COUNSELOR SECURITY", "counselorSecurity", "STRING", "SEC", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_785() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(84);
    addFields_785_0(list);
    addFields_785_1(list);
    return new FileManDD.FileSchema("785", "EEO COMPLAINTS", "^EEO(785,", List.copyOf(list));
  }

  private static void addFields_785_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_785_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_785_1_0(list);
    return new FileManDD.FileSchema("785.1", "EEO COMPLAINT BASIS", "^EEO(785.1,", List.copyOf(list));
  }

  private static void addFields_785_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CORRECTIVE ACTION", "correctiveAction", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_785_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_785_2_0(list);
    return new FileManDD.FileSchema("785.2", "EEO CORRECTIVE ACTIONS", "^EEO(785.2,", List.copyOf(list));
  }

  private static void addFields_785_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPLAINANT", "complainant", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "STREET ADDRESS", "streetAddress", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CITY", "city", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "STATE", "state", "POINTER", "5", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".091", "ZIP CODE", "zipCode", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "OEO NUMBER", "oeoNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "CASE NO.", "caseNo", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERVICE", "service", "POINTER", "0", "4", "730", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "POSITION/GRADE", "positionGrade", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "JOB TITLE", "jobTitle", "STRING", "5", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REP'S NAME", "repSName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REP'S PHONE NO.", "repSPhoneNo", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REP'S STREET ADDR.", "repSStreetAddr", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REP'S CITY ADDR.", "repSCityAddr", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REP'S STATE ADDR.", "repSStateAddr", "POINTER", "0", "11", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REP'S ZIP CODE", "repSZipCode", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COUNSELOR'S NAME", "counselorSName", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "DATE OF INCIDENT", "dateOfIncident", "DATE_FM", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.7", "DATE INITIAL CONTACT/INTERVIEW", "dateInitialContactInterview", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE NOTICE OF FINAL INTERVIEW", "dateNoticeOfFinalInterview", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "DATE OF INFORMAL RESOLUTION", "dateOfInformalResolution", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.7", "DATE EXTENSION REQUESTED", "dateExtensionRequested", "DATE_FM", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.9", "LENGTH OF EXTENSION GRANTED", "lengthOfExtensionGranted", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DATE FORMAL COMPLAINT FILED", "dateFormalComplaintFiled", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.05", "DATE UNION GRIEVANCE FILED", "dateUnionGrievanceFiled", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.07", "DATE MSPB APPEAL FILED", "dateMspbAppealFiled", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "DATE COUNS. INFORMED OF F.C.", "dateCounsInformedOfFC", "DATE_FM", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "DATE COUNSELOR FILED REPORT", "dateCounselorFiledReport", "DATE_FM", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "ISSUE CODES", "issueCodes", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "BASIS", "basis", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ISSUE CODE COMMENTS", "issueCodeComments", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "NARRATIVE INFORMATION", "narrativeInformation", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CORRECTIVE ACTION", "correctiveAction", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "COUNSELOR SECURITY", "counselorSecurity", "STRING", "SEC", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_785_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_785_5_0(list);
    return new FileManDD.FileSchema("785.5", "EEO INFORMAL COMPLAINTS", "^EEO(785.5,", List.copyOf(list));
  }

  private static void addFields_786_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "LAST XMIT UPDATE", "lastXmitUpdate", "DATE_FM", "XMT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TRANSMIT FLAG", "transmitFlag", "STRING", "XMT", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_786() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_786_0(list);
    return new FileManDD.FileSchema("786", "EEO COMPLAINT ISSUE CODES", "^EEO(786,", List.copyOf(list));
  }

  private static void addFields_787_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATE", "state", "POINTER", "0", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STREET ADDRESS", "streetAddress", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CITY", "city", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INVESTIGATOR STATUS", "investigatorStatus", "SET_OF_CODES", "3", "1", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("99", "LAST XMIT UPDATE", "lastXmitUpdate", "DATE_FM", "XMT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TRANSMIT FLAG", "transmitFlag", "STRING", "XMT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "OLD INVESTIGATOR'S IENS(787)", "oldInvestigatorSIens787", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_787_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_787_5_0(list);
    return new FileManDD.FileSchema("787.5", "EEO CENTRAL INVESTIGATORS", "^EEO(787.5,", List.copyOf(list));
  }

  private static void addFields_789_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVER STATION NUMBER", "serverStationNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOMAIN", "domain", "POINTER", "0", "2", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EEO OFFICER", "eeoOfficer", "POINTER", "1", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_789_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_789_5_0(list);
    return new FileManDD.FileSchema("789.5", "EEO SERVER PARAMETERS", "^EEO(789.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(786) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String lastXmitUpdate,
      String transmitFlag,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "786",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("XMT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("XMT", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (lastXmitUpdate != null && !lastXmitUpdate.isEmpty()) byNode.computeIfAbsent("XMT", k -> new LinkedHashMap<>()).put(1, lastXmitUpdate);
      if (transmitFlag != null && !transmitFlag.isEmpty()) byNode.computeIfAbsent("XMT", k -> new LinkedHashMap<>()).put(2, transmitFlag);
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
      return new State(id, "EEO", 274, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("eeo-274-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("eeo-274-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("eeo-274-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EEO274Entity(EventSourcedEntityContext context) {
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

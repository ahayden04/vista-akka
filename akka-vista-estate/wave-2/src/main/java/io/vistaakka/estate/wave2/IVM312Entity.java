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
 *   Prefix: IVM | Name: INCOME VERIFICATION MATCH | ^DIC(9.4) IEN: 312 | Wave: 2
 *   Owned FileMan Files: 16 (16 with live ^DD schemas, 223 total ^DD fields) | Primary File: #301.62 (^IVM(301.62,)
 *   Mapped RPCs: 0 | MUMPS Routines: 195
 */
@Component(id = "vista-ivm-312")
public class IVM312Entity extends EventSourcedEntity<IVM312Entity.State, IVM312Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("301.5:^IVM(301.5,", "301.6:^IVM(301.6,", "301.61:^IVM(301.61,", "301.62:^IVM(301.62,", "301.63:^IVM(301.63,", "301.7:^IVM(301.7,", "301.9:^IVM(301.9,", "301.91:^IVM(301.91,", "301.92:^IVM(301.92,", "301.93:^IVM(301.93,", "301.94:^IVM(301.94,", "350:^IB(", "408.13:^DGPR(408.13,", "408.31:^DGMT(408.31,", "408.34:^DG(408.34,", "408.41:^DGMT(408.41,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "301.62";
  public static final int DD_FILES_TYPED = 16;
  public static final int DD_FIELDS_TYPED = 223;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("301.5", buildSchema_301_5());
    map.put("301.6", buildSchema_301_6());
    map.put("301.61", buildSchema_301_61());
    map.put("301.62", buildSchema_301_62());
    map.put("301.63", buildSchema_301_63());
    map.put("301.7", buildSchema_301_7());
    map.put("301.9", buildSchema_301_9());
    map.put("301.91", buildSchema_301_91());
    map.put("301.92", buildSchema_301_92());
    map.put("301.93", buildSchema_301_93());
    map.put("301.94", buildSchema_301_94());
    map.put("350", buildSchema_350());
    map.put("408.13", buildSchema_408_13());
    map.put("408.31", buildSchema_408_31());
    map.put("408.34", buildSchema_408_34());
    map.put("408.41", buildSchema_408_41());
    return Map.copyOf(map);
  }

  private static void addFields_301_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INCOME YEAR", "incomeYear", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "0", "3", "", List.of("1:TRANSMITTED", "0:NOT TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec(".04", "STOP FLAG", "stopFlag", "SET_OF_CODES", "0", "4", "", List.of("1:STOP", "0:DON'T STOP"), false));
    list.add(new FileManDD.FieldSpec(".05", "QUERY TRANSMISSION DATE/TIME", "queryTransmissionDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FUTURE MEANS TEST", "futureMeansTest", "POINTER", "0", "6", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FUTURE RX COPAY TEST", "futureRxCopayTest", "POINTER", "0", "7", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MEANS TEST DELETION TEST DATE", "meansTestDeletionTestDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "RX TEST DELETION TEST DATE", "rxTestDeletionTestDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HARDSHIP DELETION TEST DATE", "hardshipDeletionTestDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "LTC COPAY EXMPT TEST DELETE DT", "ltcCopayExmptTestDeleteDt", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "CLOSURE REASON", "closureReason", "POINTER", "1", "1", "301.93", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "CLOSURE SOURCE", "closureSource", "SET_OF_CODES", "1", "2", "", List.of("1:IVM CENTER", "2:DHCP (SYSTEM)"), false));
    list.add(new FileManDD.FieldSpec("1.03", "CLOSURE DATE/TIME", "closureDateTime", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "IVM EVENT", "ivmEvent", "SET_OF_CODES", "E", "1", "", List.of("0:NEVER OCCURRED", "1:IVM EVENT REQUIRES TRANSMISSION", "2:IVM EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("30.02", "DCD EVENT", "dcdEvent", "SET_OF_CODES", "E", "2", "", List.of("0:NEVER OCCURRED", "1:DCD EVENT REQUIRES TRANSMISSION", "2:DCD EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("30.03", "ENROLLMENT EVENT", "enrollmentEvent", "SET_OF_CODES", "E", "3", "", List.of("0:NEVER OCCURRED", "1:ENROLLMENT EVENT REQUIRES TRANSMISSION", "2:ENROLLMENT EVENT WAS TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("50", "INCOMING SEGMENT", "incomingSegment", "MULTIPLE", "IN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_301_5_0(list);
    return new FileManDD.FileSchema("301.5", "IVM PATIENT", "^IVM(301.5,", List.copyOf(list));
  }

  private static void addFields_301_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IVM PATIENT", "ivmPatient", "POINTER", "0", "1", "301.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:RECEIVED", "0:TRANSMITTED", "2:RE-TRANSMITTED", "3:ERROR IN TRANSMITTED RECORD"), false));
    list.add(new FileManDD.FieldSpec(".04", "ERROR MESSAGE", "errorMessage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MESSAGE CONTROL ID", "messageControlId", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME ACK RECEIVED", "dateTimeAckReceived", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ERROR PROCESSING STATUS", "errorProcessingStatus", "SET_OF_CODES", "0", "7", "", List.of("1:NEW", "2:CHECKED"), false));
    list.add(new FileManDD.FieldSpec("1.01", "MEANS TEST STATUS", "meansTestStatus", "POINTER", "1", "1", "408.32", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.02", "INSURANCE STATUS", "insuranceStatus", "SET_OF_CODES", "1", "2", "", List.of("1:HAS ACTIVE INSURANCE", "0:DOES NOT HAVE ACTIVE INSURANCE"), true));
    list.add(new FileManDD.FieldSpec("30.01", "IVM EVENT", "ivmEvent", "SET_OF_CODES", "E", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.02", "DCD EVENT", "dcdEvent", "SET_OF_CODES", "E", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.03", "ENROLLMENT EVENT", "enrollmentEvent", "SET_OF_CODES", "E", "3", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_301_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_301_6_0(list);
    return new FileManDD.FileSchema("301.6", "IVM TRANSMISSION LOG", "^IVM(301.6,", List.copyOf(list));
  }

  private static void addFields_301_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CLASSIFICATION", "classification", "SET_OF_CODES", "0", "3", "", List.of("1:INPATIENT", "2:OUTPATIENT", "3:PHARMACY REFILL", "4:PROSTHETICS"), false));
    list.add(new FileManDD.FieldSpec(".04", "BILL TYPE", "billType", "SET_OF_CODES", "0", "4", "", List.of("1:INS CLAIM", "2:COPAYMENT", "3:PER DIEM"), false));
    list.add(new FileManDD.FieldSpec(".05", "BILL FROM", "billFrom", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BILL TO", "billTo", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE BILL CREATED", "dateBillCreated", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "AMOUNT BILLED", "amountBilled", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "AMOUNT COLLECTED", "amountCollected", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DATE BILL CLOSED", "dateBillClosed", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "BILL CANCELLED", "billCancelled", "SET_OF_CODES", "0", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".12", "TRANSMIT BILL", "transmitBill", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "STOP TRANSMISSIONS", "stopTransmissions", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "USER UPDATING ENTRY", "userUpdatingEntry", "POINTER", "1", "4", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_301_61_0(list);
    return new FileManDD.FileSchema("301.61", "IVM BILLING TRANSMISSION", "^IVM(301.61,", List.copyOf(list));
  }

  private static void addFields_301_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "QUERY TRANSMISSION DATE/TIME", "queryTransmissionDateTime", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "QUERY STATUS", "queryStatus", "SET_OF_CODES", "0", "3", "", List.of("0:TRANSMITTED", "1:CLOSED"), false));
    list.add(new FileManDD.FieldSpec(".04", "TRANSMITTED BY", "transmittedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "HL7 MESSAGE CONTROL ID", "hl7MessageControlId", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "QUERY RESPONSE REC'D DATE/TIME", "queryResponseRecDDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DHCP OPTION", "dhcpOption", "POINTER", "0", "7", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "NOTIFY FLAG", "notifyFlag", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "CLOSURE REASON", "closureReason", "POINTER", "1", "1", "301.94", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "CLOSURE DATE/TIME", "closureDateTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "CLOSURE SOURCE", "closureSource", "SET_OF_CODES", "1", "3", "", List.of("1:HEC (DCD)", "2:DHCP (SYSTEM)"), false));
  }

  private static FileManDD.FileSchema buildSchema_301_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_301_62_0(list);
    return new FileManDD.FileSchema("301.62", "IVM FINANCIAL QUERY LOG", "^IVM(301.62,", List.copyOf(list));
  }

  private static void addFields_301_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOST FILE NAME", "hostFileName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DIRECTORY", "directory", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "# OF PATIENTS PROCESSED", "ofPatientsProcessed", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TASK NUMBER", "taskNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME JOB STARTED", "dateTimeJobStarted", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME JOB STOPPED", "dateTimeJobStopped", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TERMINATED JOB (Y/N)?", "terminatedJobYN", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "LAST PATIENT PROCESSED", "lastPatientProcessed", "POINTER", "0", "8", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROJECTED COMPLETION DATE/TIME", "projectedCompletionDateTime", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "# OF PATIENTS EXTRACTED", "ofPatientsExtracted", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF HOST FILES", "numberOfHostFiles", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ERROR", "error", "STRING", "10", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_301_63_0(list);
    return new FileManDD.FileSchema("301.63", "IVM EXTRACT MANAGEMENT", "^IVM(301.63,", List.copyOf(list));
  }

  private static void addFields_301_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ADDRESS CHANGE DT/TM", "addressChangeDtTm", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ADDRESS CHANGE USER", "addressChangeUser", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADDRESS CHANGE SOURCE", "addressChangeSource", "SET_OF_CODES", "0", "4", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "NCOA:NCOA", "BVA:BVA", "VAIN:VAINS", "USPS:USPS", "VET360:VET360"), false));
    list.add(new FileManDD.FieldSpec("3.5", "ADDRESS CHANGE SITE", "addressChangeSite", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIOR ADDRESS CHANGE DT/TM", "priorAddressChangeDtTm", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRIOR ADDRESS CHANGE USER", "priorAddressChangeUser", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRIOR ADDRESS CHANGE SITE", "priorAddressChangeSite", "POINTER", "1", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRIOR ADDRESS CHANGE SOURCE", "priorAddressChangeSource", "SET_OF_CODES", "1", "4", "", List.of("HEC:HEC", "VAMC:VAMC", "HBSC:HBSC", "NCOA:NCOA", "BVA:BVA", "VAIN:VAINS", "USPS:USPS"), false));
    list.add(new FileManDD.FieldSpec("8", "PRIOR PHONE NUMBER [RESIDENCE]", "priorPhoneNumberResidence", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRIOR STREET ADDRESS [LINE 1]", "priorStreetAddressLine1", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRIOR STREET ADDRESS [LINE 2]", "priorStreetAddressLine2", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRIOR CITY", "priorCity", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PRIOR COUNTY", "priorCounty", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRIOR STATE", "priorState", "POINTER", "1", "10", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRIOR ZIP+4", "priorZip4", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRIOR PROVINCE", "priorProvince", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRIOR POSTAL CODE", "priorPostalCode", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PRIOR COUNTRY", "priorCountry", "POINTER", "1", "14", "779.004", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PRIOR BAD ADDRESS INDICATOR", "priorBadAddressIndicator", "SET_OF_CODES", "1", "15", "", List.of("1:UNDELIVERABLE", "2:HOMELESS", "3:OTHER", "4:ADDRESS NOT FOUND"), false));
    list.add(new FileManDD.FieldSpec("19", "PRIOR STREET ADDRESS [LINE 3]", "priorStreetAddressLine3", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_301_7_0(list);
    return new FileManDD.FileSchema("301.7", "IVM ADDRESS CHANGE LOG", "^IVM(301.7,", List.copyOf(list));
  }

  private static void addFields_301_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NUMBER", "stationNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IVM MESSAGES MAIL GROUP", "ivmMessagesMailGroup", "POINTER", "0", "2", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SUPPRESS SSN UPLOAD MESSAGE", "suppressSsnUploadMessage", "SET_OF_CODES", "0", "3", "", List.of("1:SUPPRESS MESSAGE", "0:DON'T SUPPRESS MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".05", "SUPPRESS DEMOGRAPHIC MESSAGE", "suppressDemographicMessage", "SET_OF_CODES", "0", "5", "", List.of("1:SUPPRESS MESSAGE", "0:DON'T SUPPRESS MESSAGE"), false));
    list.add(new FileManDD.FieldSpec(".06", "VERSION 2.0 INSTALL DATE", "version20InstallDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TRANSMIT ENROLLMENT EVENTS?", "transmitEnrollmentEvents", "SET_OF_CODES", "0", "8", "", List.of("0:DO NOT TRANSMIT", "1:TRANSMIT"), false));
    list.add(new FileManDD.FieldSpec(".09", "ENROLLMENT ALERT MAIL GROUP", "enrollmentAlertMailGroup", "POINTER", "0", "9", "3.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ENROLLMENT ALERT REMOTE MAIL GROUP", "enrollmentAlertRemoteMailGroup", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "QUERY INCOME YEAR", "queryIncomeYear", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ENROLLMENT QUERY ACTIVE?", "enrollmentQueryActive", "SET_OF_CODES", "15", "1", "", List.of("0:NOT ACTIVE", "1:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("20", "DCD MESSAGING ACTIVE?", "dcdMessagingActive", "SET_OF_CODES", "20", "1", "", List.of("0:NOT ACTIVE", "1:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_301_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_301_9_0(list);
    return new FileManDD.FileSchema("301.9", "IVM SITE PARAMETER", "^IVM(301.9,", List.copyOf(list));
  }

  private static void addFields_301_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON CODE", "reasonCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REASON DESCRIPTION", "reasonDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_301_91_0(list);
    return new FileManDD.FileSchema("301.91", "IVM REASONS FOR NOT UPLOADING INSURANCE", "^IVM(301.91,", List.copyOf(list));
  }

  private static void addFields_301_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DHCP FIELD NAME", "dhcpFieldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HL7 LOCATION", "hl7Location", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "UPLOADABLE DEMOGRAPHIC FIELD", "uploadableDemographicField", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec(".04", "DHCP FILE", "dhcpFile", "POINTER", "0", "4", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DHCP FIELD NUMBER", "dhcpFieldNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TRANSFORM IVM DATA", "transformIvmData", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TRANSFORM DHCP DATA", "transformDhcpData", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "ADDRESS FIELD?", "addressField", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "DHCP LOCATION LOGIC", "dhcpLocationLogic", "STRING", "1", "E1,245", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DHCP OUTPUT LOGIC", "dhcpOutputLogic", "STRING", "2", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_301_92_0(list);
    return new FileManDD.FileSchema("301.92", "IVM DEMOGRAPHIC UPLOAD FIELDS", "^IVM(301.92,", List.copyOf(list));
  }

  private static void addFields_301_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLOSURE REASON", "closureReason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_301_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_301_93_0(list);
    return new FileManDD.FileSchema("301.93", "IVM CASE CLOSURE REASON", "^IVM(301.93,", List.copyOf(list));
  }

  private static void addFields_301_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLOSURE REASON", "closureReason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CLOSURE CODE", "closureCode", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_301_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_301_94_0(list);
    return new FileManDD.FileSchema("301.94", "IVM FINANCIAL QUERY CLOSURE REASON", "^IVM(301.94,", List.copyOf(list));
  }

  private static void addFields_350_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REFERENCE NUMBER", "referenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTION TYPE", "actionType", "POINTER", "0", "3", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "RESULTING FROM", "resultingFrom", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "POINTER", "0", "5", "350.21", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "UNITS", "units", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL CHARGE", "totalCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PARENT CHARGE", "parentCharge", "POINTER", "0", "9", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCELLATION REASON", "cancellationReason", "POINTER", "0", "10", "350.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "AR BILL NUMBER", "arBillNumber", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "AR TRANSACTION NUMBER", "arTransactionNumber", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "INSTITUTION", "institution", "POINTER", "0", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE BILLED FROM", "dateBilledFrom", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "DATE BILLED TO", "dateBilledTo", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "PARENT EVENT", "parentEvent", "POINTER", "0", "16", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "EVENT DATE", "eventDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DATE LAST BILLED", "dateLastBilled", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "IB COPAY TRANSACTION NUMBER", "ibCopayTransactionNumber", "POINTER", "0", "19", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "CLINIC STOP", "clinicStop", "POINTER", "0", "20", "352.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "GMT RELATED", "gmtRelated", "SET_OF_CODES", "0", "21", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "COPAYMENT TIER", "copaymentTier", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER LAST UPDATING", "userLastUpdating", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DATE LAST UPDATED", "dateLastUpdated", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHAMPVA ADM DATE", "champvaAdmDate", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ON HOLD DATE", "onHoldDate", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "HOLD-REVIEW DATE", "holdReviewDate", "DATE_FM", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_350() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_350_0(list);
    return new FileManDD.FileSchema("350", "INTEGRATED BILLING ACTION", "^IB(", List.copyOf(list));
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

  private static void addFields_408_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TEST IS EDITABLE?", "testIsEditable", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "DESC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_408_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_408_34_0(list);
    return new FileManDD.FileSchema("408.34", "SOURCE OF INCOME TEST", "^DG(408.34,", List.copyOf(list));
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(301.62) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patient,
      String queryTransmissionDateTime,
      String queryStatus,
      String transmittedBy,
      String hl7MessageControlId,
      String queryResponseRecDDateTime,
      String dhcpOption,
      String notifyFlag,
      String closureReason,
      String closureDateTime,
      String closureSource,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "301.62",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patient);
      if (queryTransmissionDateTime != null && !queryTransmissionDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, queryTransmissionDateTime);
      if (queryStatus != null && !queryStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, queryStatus);
      if (transmittedBy != null && !transmittedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, transmittedBy);
      if (hl7MessageControlId != null && !hl7MessageControlId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, hl7MessageControlId);
      if (queryResponseRecDDateTime != null && !queryResponseRecDDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, queryResponseRecDDateTime);
      if (dhcpOption != null && !dhcpOption.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dhcpOption);
      if (notifyFlag != null && !notifyFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, notifyFlag);
      if (closureReason != null && !closureReason.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, closureReason);
      if (closureDateTime != null && !closureDateTime.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, closureDateTime);
      if (closureSource != null && !closureSource.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, closureSource);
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
      return new State(id, "IVM", 312, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ivm-312-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ivm-312-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ivm-312-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IVM312Entity(EventSourcedEntityContext context) {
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

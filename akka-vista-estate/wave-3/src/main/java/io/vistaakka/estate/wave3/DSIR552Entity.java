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
 *   Prefix: DSIR | Name: RELEASE OF INFORMATION - DSSI | ^DIC(9.4) IEN: 552 | Wave: 3
 *   Owned FileMan Files: 28 (28 with live ^DD schemas, 682 total ^DD fields) | Primary File: #19620.87 (^DSIR(19620.87,)
 *   Mapped RPCs: 134 | MUMPS Routines: 29
 */
@Component(id = "vista-dsir-552")
public class DSIR552Entity extends EventSourcedEntity<DSIR552Entity.State, DSIR552Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("19620:^DSIR(19620,", "19620.1:^DSIR(19620.1,", "19620.12:^DSIR(19620.12,", "19620.13:^DSIR(19620.13,", "19620.14:^DSIR(19620.14,", "19620.2:^DSIR(19620.2,", "19620.21:^DSIR(19620.21,", "19620.29:^DSIR(19620.29,", "19620.3:^DSIR(19620.3,", "19620.31:^DSIR(19620.31,", "19620.35:^DSIR(19620.35,", "19620.4:^DSIR(19620.4,", "19620.41:^DSIR(19620.41,", "19620.5:^DSIR(19620.5,", "19620.51:^DSIR(19620.51,", "19620.6:^DSIR(19620.6,");
  public static final List<String> MAPPED_RPCS = List.of("DSIR GET STATUS CODES", "DSIR GET PATIENT DISC HIST", "DSIR GET AOD", "DSIR GET CLERK REQUESTS", "DSIR DELIVERY TYPE SUMMARY RPT", "DSIROI GETCMTS GET COMMENTS", "DSIROI1 QUEUELBL QUEUE A LABEL", "DSIROI1 PRINTLBL PRINT LABELS", "DSIROI1 PURGELBL PURGE LABELS", "DSIROI1 DEL1LBL DELETE 1 LABEL", "DSIROIU LSTIN GET LAST INSTALL", "DSIR REQUESTS BY DATE", "DSIR ADD DOCUMENT", "DSIR GET DOCUMENTS", "DSIR CLEANUP", "DSIR SET FOLLOWUP DATE");
  public static final String PRIMARY_FILE_NUM = "19620.87";
  public static final int DD_FILES_TYPED = 28;
  public static final int DD_FIELDS_TYPED = 682;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("19620", buildSchema_19620());
    map.put("19620.1", buildSchema_19620_1());
    map.put("19620.12", buildSchema_19620_12());
    map.put("19620.13", buildSchema_19620_13());
    map.put("19620.14", buildSchema_19620_14());
    map.put("19620.2", buildSchema_19620_2());
    map.put("19620.21", buildSchema_19620_21());
    map.put("19620.29", buildSchema_19620_29());
    map.put("19620.3", buildSchema_19620_3());
    map.put("19620.31", buildSchema_19620_31());
    map.put("19620.35", buildSchema_19620_35());
    map.put("19620.4", buildSchema_19620_4());
    map.put("19620.41", buildSchema_19620_41());
    map.put("19620.5", buildSchema_19620_5());
    map.put("19620.51", buildSchema_19620_51());
    map.put("19620.6", buildSchema_19620_6());
    map.put("19620.61", buildSchema_19620_61());
    map.put("19620.7", buildSchema_19620_7());
    map.put("19620.71", buildSchema_19620_71());
    map.put("19620.8", buildSchema_19620_8());
    map.put("19620.87", buildSchema_19620_87());
    map.put("19620.871", buildSchema_19620_871());
    map.put("19620.91", buildSchema_19620_91());
    map.put("19620.92", buildSchema_19620_92());
    map.put("19620.94", buildSchema_19620_94());
    map.put("19620.95", buildSchema_19620_95());
    map.put("19620.96", buildSchema_19620_96());
    map.put("19620.98", buildSchema_19620_98());
    return Map.copyOf(map);
  }

  private static void addFields_19620_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT/FOIA", "patientFoia", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "*PURPOSE", "purpose", "POINTER", "0", "2", "19620.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ROI_CLERK", "roiClerk", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "EXPEDITE REQUESTED", "expediteRequested", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "EXPEDITE GRANTED", "expediteGranted", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "EXPEDITE REQUESTED DATE", "expediteRequestedDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EXPEDITE ADJUDICATED", "expediteAdjudicated", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "EXPEDITE ADJUDICATED DATE", "expediteAdjudicatedDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "EXPEDITE DAYS TO ADJUDICATE", "expediteDaysToAdjudicate", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "REQUESTOR", "requestor", "POINTER", "1", "1", "19620.12", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "*AUTHORITY", "authority", "POINTER", "1", "2", "19620.5", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "*TYPE", "type", "POINTER", "1", "3", "19620.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "*USE SECONDARY ADDRESS", "useSecondaryAddress", "SET_OF_CODES", "1", "4", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec(".21", "*STATUS", "status", "SET_OF_CODES", "2", "1", "", List.of("O:OPEN", "C:CLOSED", "P:PENDING", "D:DENIED", "X:CANCELLED", "E:ERROR"), true));
    list.add(new FileManDD.FieldSpec(".22", "*RECEIVED DATE", "receivedDate", "DATE_FM", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "*RECIEVED DATE ENTERED", "recievedDateEntered", "DATE_FM", "2", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".24", "*CLOSED DATE", "closedDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "*CLOSED DATE ENTERED", "closedDateEntered", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "FOLLOWUP_LETTER_DATE", "followupLetterDate", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "CHARGES", "charges", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "COMMENTS", "comments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "INTERNAL COMMENTS", "internalComments", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".41", "*MEDS FROM DT", "medsFromDt", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".42", "*MEDS TO DT", "medsToDt", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".43", "*VITALS FROM DT", "vitalsFromDt", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".44", "*VITALS TO DT", "vitalsToDt", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".45", "*RADIOLOGY FROM DT", "radiologyFromDt", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".46", "*RADIOLOGY TO DT", "radiologyToDt", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".47", "*IMMUNIZATIONS FROM DT", "immunizationsFromDt", "DATE_FM", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".48", "*IMMUNIZATIONS TO DT", "immunizationsToDt", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".49", "*CONSULTS FROM DT", "consultsFromDt", "DATE_FM", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".51", "*CONSULTS TO DT", "consultsToDt", "DATE_FM", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".511", "*SURG FROM DT", "surgFromDt", "DATE_FM", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".512", "*SURG TO DT", "surgToDt", "DATE_FM", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".52", "*POSTINGS FROM DT", "postingsFromDt", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".53", "*POSTINGS TO DT", "postingsToDt", "DATE_FM", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".54", "*DIS SUM FROM DT", "disSumFromDt", "DATE_FM", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".55", "*DIS SUM TO DT", "disSumToDt", "DATE_FM", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".56", "*PROG NOTE FROM DT", "progNoteFromDt", "DATE_FM", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".57", "*PROG NOTE TO DT", "progNoteToDt", "DATE_FM", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".58", "*LAB FROM DT", "labFromDt", "DATE_FM", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".59", "*LAB TO DT", "labToDt", "DATE_FM", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "*REQUESTOR_TYPE", "requestorType", "POINTER", "6", "1", "19620.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".62", "FEES_PAID", "feesPaid", "SET_OF_CODES", "6", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".63", "DIVISION", "division", "POINTER", "6", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".64", "SYNC_5572", "sync5572", "SET_OF_CODES", "6", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".65", "SF544", "sf544", "POINTER", "6", "5", "19620.13", List.of(), false));
    list.add(new FileManDD.FieldSpec(".66", "REQUEST_PRIORITY", "requestPriority", "SET_OF_CODES", "6", "6", "", List.of("1:HIGH", "0:NORMAL"), false));
    list.add(new FileManDD.FieldSpec(".71", "DRUG_ABUSE", "drugAbuse", "SET_OF_CODES", "7", "1", "", List.of("0:DON'T RELEASE", "1:RELEASE"), false));
    list.add(new FileManDD.FieldSpec(".72", "ALCOHOLISM", "alcoholism", "SET_OF_CODES", "7", "2", "", List.of("0:DON'T RELEASE", "1:RELEASE"), false));
    list.add(new FileManDD.FieldSpec(".73", "HIV", "hiv", "SET_OF_CODES", "7", "3", "", List.of("0:DON'T RELEASE", "1:RELEASE"), false));
    list.add(new FileManDD.FieldSpec(".74", "SICKLE_CELL_ANEMIA", "sickleCellAnemia", "SET_OF_CODES", "7", "4", "", List.of("0:DON'T RELEASE", "1:RELEASE"), false));
    list.add(new FileManDD.FieldSpec(".75", "INFO_REQ_HOSPITAL_SUMMARY", "infoReqHospitalSummary", "SET_OF_CODES", "7", "5", "", List.of("0:NOT_REQUESTED", "1:REQUESTED"), false));
    list.add(new FileManDD.FieldSpec(".76", "INFO_REQ_OUTPATIENT_NOTES", "infoReqOutpatientNotes", "SET_OF_CODES", "7", "6", "", List.of("0:NOT_REQUESTED", "1:REQUESTED"), false));
    list.add(new FileManDD.FieldSpec(".77", "INFO_REQ_OTHER", "infoReqOther", "SET_OF_CODES", "7", "7", "", List.of("0:NOT_REQUESTED", "1:REQUESTED"), false));
    list.add(new FileManDD.FieldSpec(".81", "MAIL TO ADDRESS", "mailToAddress", "POINTER", "8", "1", "19620.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".82", "PATIENT ADDRESS", "patientAddress", "POINTER", "8", "2", "19620.92", List.of(), false));
    list.add(new FileManDD.FieldSpec(".83", "PATIENT ADDRESS TYPE", "patientAddressType", "SET_OF_CODES", "8", "3", "", List.of("0:UNDEFINED", "1:PRIMARY ADDRESS", "2:TEMPORARY ADDRESS", "3:CONFIDENTIAL ADDRESS"), false));
    list.add(new FileManDD.FieldSpec("4.01", "FEE WAIVER REQUESTED", "feeWaiverRequested", "SET_OF_CODES", "4", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.02", "FEE WAIVER REQUESTED DATE", "feeWaiverRequestedDate", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "FEE WAIVER ADJUDICATED", "feeWaiverAdjudicated", "SET_OF_CODES", "4", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.04", "FEE WAIVER ADJUDICATED DATE", "feeWaiverAdjudicatedDate", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "FEE WAIVER GRANTED", "feeWaiverGranted", "SET_OF_CODES", "4", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.06", "FEE WAIVER CLERK", "feeWaiverClerk", "POINTER", "4", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "FEE WAIVER DAYS TO ADJUDICATE", "feeWaiverDaysToAdjudicate", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "DELIVERY TYPE", "deliveryType", "SET_OF_CODES", "6", "7", "", List.of("0:NOT SPECIFIED", "1:IN PERSON", "2:BY MAIL", "3:BY FAX", "4:CD", "5:ELECTRONIC TRANSFER"), false));
    list.add(new FileManDD.FieldSpec("6.08", "RECEIVED TYPE", "receivedType", "SET_OF_CODES", "6", "8", "", List.of("0:NOT SPECIFIED", "1:IN-PERSON", "2:MAIL", "3:FAX", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec("6.09", "HOW CREATED", "howCreated", "SET_OF_CODES", "6", "9", "", List.of("W:NEW REQUEST WIZARD", "P:MULTIPLE PATIENT BATCH", "R:MULTIPLE REQUESTOR BATCH"), false));
    list.add(new FileManDD.FieldSpec("10.01", "TYPE OF REQUEST", "typeOfRequest", "POINTER", "10", "1", "19620.61", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.02", "REASON FOR REQUEST", "reasonForRequest", "POINTER", "10", "2", "19620.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "AUTHORITY FOR REQUEST", "authorityForRequest", "POINTER", "10", "3", "19620.51", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "REQUESTOR TYPE", "requestorType2", "POINTER", "10", "4", "19620.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "CURRENT STATUS", "currentStatus", "SET_OF_CODES", "10", "5", "", List.of("A:APPEALED", "C:CLOSED", "E:ERROR", "N:OTHER NONDISCLOSURE", "O:OPEN", "P:PENDING", "X:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("10.06", "DATE REQUEST RECEIVED", "dateRequestReceived", "DATE_FM", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "DATE REQUEST CLOSED", "dateRequestClosed", "DATE_FM", "10", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "STATUS DISPOSITION", "statusDisposition", "POINTER", "10", "8", "19620.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "PEND4CLR", "pend4clr", "SET_OF_CODES", "10", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.1", "WORKDAYS TO CLOSE", "workdaysToClose", "NUMBER", "10", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "CALENDAR DAYS TO CLOSE", "calendarDaysToClose", "NUMBER", "10", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.12", "PNDPMT", "pndpmt", "SET_OF_CODES", "10", "12", "", List.of("0:NO", "1:YES"), false));
  }

  private static void addFields_19620_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("11.01", "OTHER REASON COMMENT", "otherReasonComment", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "EXEMPTION 1", "exemption1", "SET_OF_CODES", "12", "1", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.02", "EXEMPTION 2", "exemption2", "SET_OF_CODES", "12", "2", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.03", "EXEMPTION 3", "exemption3", "SET_OF_CODES", "12", "3", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.04", "EXEMPTION 4", "exemption4", "SET_OF_CODES", "12", "4", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.05", "EXEMPTION 5", "exemption5", "SET_OF_CODES", "12", "5", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.06", "EXEMPTION 6", "exemption6", "SET_OF_CODES", "12", "6", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.07", "EXEMPTION 7(A)", "exemption7A", "SET_OF_CODES", "12", "7", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.08", "EXEMPTION 7(B)", "exemption7B", "SET_OF_CODES", "12", "8", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.09", "EXEMPTION 7(C)", "exemption7C", "SET_OF_CODES", "12", "9", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.1", "EXEMPTION 7(D)", "exemption7D", "SET_OF_CODES", "12", "10", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.11", "EXEMPTION 7(E)", "exemption7E", "SET_OF_CODES", "12", "11", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.12", "EXEMPTION 7(F)", "exemption7F", "SET_OF_CODES", "12", "12", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.13", "EXEMPTION 8", "exemption8", "SET_OF_CODES", "12", "13", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.14", "EXEMPTION 9", "exemption9", "SET_OF_CODES", "12", "14", "", List.of("0:NOT USED", "1:USED"), false));
    list.add(new FileManDD.FieldSpec("12.5", "NO RECORDS", "noRecords", "SET_OF_CODES", "12.5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12.51", "REFERRAL", "referral", "SET_OF_CODES", "12.5", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12.52", "NOT REASONABLY DESCRIBED", "notReasonablyDescribed", "SET_OF_CODES", "12.5", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12.53", "NOT AN AGENCY RECORD", "notAnAgencyRecord", "SET_OF_CODES", "12.5", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12.54", "DUPLICATE RECORD", "duplicateRecord", "SET_OF_CODES", "12.5", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12.55", "MEDICALLY SENSITIVE", "medicallySensitive", "SET_OF_CODES", "12.5", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.01", "38 USC 5701", "f13_01_38Usc5701", "SET_OF_CODES", "13", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.02", "38 USC 5705", "f13_02_38Usc5705", "SET_OF_CODES", "13", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.03", "35 USC 205", "f13_03_35Usc205", "SET_OF_CODES", "13", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.04", "38 USC 7332", "f13_04_38Usc7332", "SET_OF_CODES", "13", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.05", "EXEMPTION 3 OTHER 1", "exemption3Other1", "STRING", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.06", "EXEMPTION 3 OTHER 2", "exemption3Other2", "STRING", "13", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.07", "EXEMPTION 3 OTHER 3", "exemption3Other3", "STRING", "13", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.08", "EXEMPTION 3 OTHER 4", "exemption3Other4", "STRING", "13", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.09", "EXEMPTION 3 OTHER 5", "exemption3Other5", "STRING", "13", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.1", "EXEMPTION 3 OTHER 6", "exemption3Other6", "STRING", "13", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.11", "41 USC 253B", "f13_11_41Usc253b", "SET_OF_CODES", "13", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.12", "5 USC APP3", "f13_12_5UscApp3", "SET_OF_CODES", "13", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("101", "MEDS FROM", "medsFrom", "DATE_FM", "MED", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "MEDS TO", "medsTo", "DATE_FM", "MED", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "VITALS FROM", "vitalsFrom", "DATE_FM", "VITALS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "VITALS TO", "vitalsTo", "DATE_FM", "VITALS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "RADIOLOGY FROM", "radiologyFrom", "DATE_FM", "RADS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "RADIOLOGY TO", "radiologyTo", "DATE_FM", "RADS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "IMMUNIZATIONS FROM", "immunizationsFrom", "DATE_FM", "IMM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "IMMUNIZATIONS TO", "immunizationsTo", "DATE_FM", "IMM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CONSULTS FROM", "consultsFrom", "DATE_FM", "CONSLT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "CONSULTS TO", "consultsTo", "DATE_FM", "CONSLT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "POSTINGS FROM", "postingsFrom", "DATE_FM", "POSTS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "POSTINGS TO", "postingsTo", "DATE_FM", "POSTS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "DISCHARGE SUMMARIES FROM", "dischargeSummariesFrom", "DATE_FM", "DCGSUM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "DISCHARGE SUMMARIES TO", "dischargeSummariesTo", "DATE_FM", "DCGSUM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PROGRESS NOTES FROM", "progressNotesFrom", "DATE_FM", "PRGNTS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "PROGRESS NOTES TO", "progressNotesTo", "DATE_FM", "PRGNTS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "LABS FROM", "labsFrom", "DATE_FM", "LABS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "LABS TO", "labsTo", "DATE_FM", "LABS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "SURGERY FROM", "surgeryFrom", "DATE_FM", "SURG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "SURGERY TO", "surgeryTo", "DATE_FM", "SURG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "DOCUMENT PRINT ORDER", "documentPrintOrder", "STRING", "DPO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "DOCUMENT PRINT ORDER CONTINUED", "documentPrintOrderContinued", "STRING", "DPOC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "NO EXEMPTION REQUIRED", "noExemptionRequired", "SET_OF_CODES", "202", "1", "", List.of("0:N/A", "1:NO EXEMPTION REQUIRED"), false));
    list.add(new FileManDD.FieldSpec("203", "SSN COMPUTED", "ssnComputed", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "PATIENT TYPE", "patientType", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "LAB RESULTS", "labResults", "NUMBER", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "LAB LIST", "labList", "MULTIPLE", "206", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(140);
    addFields_19620_0(list);
    addFields_19620_1(list);
    return new FileManDD.FileSchema("19620", "DSIR ROI INSTANCE", "^DSIR(19620,", List.copyOf(list));
  }

  private static void addFields_19620_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST_NUMBER", "requestNumber", "POINTER", "0", "1", "19620", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DOCUMENT_TYPE", "documentType", "POINTER", "0", "2", "19620.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DOCUMENT_IEN", "documentIen", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DOCUMENT_MEDIA", "documentMedia", "SET_OF_CODES", "0", "4", "", List.of("0:ELECTRONIC", "1:PAPER"), false));
    list.add(new FileManDD.FieldSpec(".05", "DOCUMENT_CAPTION", "documentCaption", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DOCUMENT_LENGTH", "documentLength", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DOCUMENT_DATE_TIME", "documentDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DOCUMENT_AUTHOR", "documentAuthor", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "RELEASED_BY", "releasedBy", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "INCLUDE IN BILLING", "includeInBilling", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_19620_1_0(list);
    return new FileManDD.FileSchema("19620.1", "DSIR RELEASED DOCUMENT", "^DSIR(19620.1,", List.copyOf(list));
  }

  private static void addFields_19620_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOOKUP_NAME", "lookupName", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "REQUESTOR_TYPE", "requestorType", "POINTER", "0", "2", "19620.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "FIRST_NAME", "firstName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "MIDDLE_NAME", "middleName", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "LAST_NAME", "lastName", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CORPORATE_NAME", "corporateName", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "SALUTATION", "salutation", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "ADDRESS_1", "address1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "ADDRESS_2", "address2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "ADDRESS_3", "address3", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "CITY", "city", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "STATE", "state", "POINTER", "2", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "ZIP", "zip", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "PHONE", "phone", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "SECONDARY_ADDRESS_1", "secondaryAddress1", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "SECONDARY_ADDRESS_2", "secondaryAddress2", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33", "SECONDARY_ADDRESS_3", "secondaryAddress3", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34", "SECONDARY_CITY", "secondaryCity", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".35", "SECONDARY_STATE", "secondaryState", "POINTER", "3", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36", "SECONDARY_ZIP", "secondaryZip", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".37", "SECONDARY_PHONE", "secondaryPhone", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "FAX", "fax", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "EMAIL ADDRESS", "emailAddress", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ADDPTR", "addptr", "POINTER", "5", "1", "19620.92", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_19620_12_0(list);
    return new FileManDD.FileSchema("19620.12", "DSIR NEW REQUESTOR", "^DSIR(19620.12,", List.copyOf(list));
  }

  private static void addFields_19620_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HOSPITALIZATION_FROM", "hospitalizationFrom", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "HOSPITALIZATION_TO", "hospitalizationTo", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "REGISTER_UNIT_OR_CLAIM_NO", "registerUnitOrClaimNo", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OUTPATIENT_FROM", "outpatientFrom", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OUTPATIENT_TO", "outpatientTo", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CHIEF_COMPLAINT", "chiefComplaint", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DIAGNOSIS", "diagnosis", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OPERATIONS", "operations", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REMARKS", "remarks", "WORD_PROCESSING", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_19620_13_0(list);
    return new FileManDD.FileSchema("19620.13", "DSIR SF 544", "^DSIR(19620.13,", List.copyOf(list));
  }

  private static void addFields_19620_14_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLERK", "clerk", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUESTOR", "requestor", "POINTER", "0", "2", "19620.12", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ADDRESS", "address", "POINTER", "0", "3", "19620.92", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE QUEUED", "dateQueued", "DATE_FM", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_19620_14() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_19620_14_0(list);
    return new FileManDD.FileSchema("19620.14", "DSIR LABELS", "^DSIR(19620.14,", List.copyOf(list));
  }

  private static void addFields_19620_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST", "request", "POINTER", "0", "1", "19620", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PAID IN FULL DATE", "paidInFullDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("0:OPEN", "1:PAID IN FULL", "2:WAIVED IN FULL", "3:UNPAID - CLOSED"), false));
    list.add(new FileManDD.FieldSpec(".06", "PHONE", "phone", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADDRESS_3", "address3", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CITY", "city", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "STATE", "state", "POINTER", "1", "2", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "ZIP", "zip", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PHONE", "phone2", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "REQUESTOR_TYPE", "requestorType", "POINTER", "1", "5", "19620.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "BILLED TO", "billedTo", "POINTER", "1", "1", "19620.12", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "BILL SENT TO", "billSentTo", "POINTER", "1", "2", "19620.92", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "TOTAL DUE", "totalDue", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DUE DATE", "dueDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "EMPLOYEE RATE", "employeeRate", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "CURRENT BALANCE DUE", "currentBalanceDue", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "TOTAL PAGES", "totalPages", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "PRINTED PAGES COUNT", "printedPagesCount", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "PRINTED PAGES COST", "printedPagesCost", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "PRINTED PAGES BILLED", "printedPagesBilled", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "X-RAY COUNT", "xRayCount", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "X-RAY COST", "xRayCost", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "SLIDES COUNT", "slidesCount", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.02", "SLIDES COST", "slidesCost", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "VIDEO TAPE COUNT", "videoTapeCount", "NUMBER", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "VIDEO TAPE COST", "videoTapeCost", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "MICRO-FILM COUNT", "microFilmCount", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "MICRO-FILE COST", "microFileCost", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.01", "CD ROM COUNT", "cdRomCount", "NUMBER", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "CD ROM COST", "cdRomCost", "NUMBER", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.01", "DISKS COUNT", "disksCount", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "DISKS COST", "disksCost", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "ABSTRACTS COUNTS", "abstractsCounts", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "ABSTRACTS COST", "abstractsCost", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.01", "ATTESTATION COUNT", "attestationCount", "NUMBER", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "ATTESTATION COST", "attestationCost", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "COMPUTER FILES COUNT", "computerFilesCount", "NUMBER", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "COMPUTER FILES COST", "computerFilesCost", "NUMBER", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.01", "TISSUE SAMPLES COUNT", "tissueSamplesCount", "NUMBER", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.02", "TISSUE SAMPLES COST", "tissueSamplesCost", "NUMBER", "14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.01", "FLUID SAMPLES COUNT", "fluidSamplesCount", "NUMBER", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.02", "FLUID SAMPLES COST", "fluidSamplesCost", "NUMBER", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.01", "PHOTO COPY COUNT", "photoCopyCount", "NUMBER", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.02", "PHOTO COPY COST", "photoCopyCost", "NUMBER", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.03", "PHOTO COPY BILLED", "photoCopyBilled", "NUMBER", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "OTHER COSTS", "otherCosts", "NUMBER", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.01", "MANUAL SEARCH COUNT", "manualSearchCount", "NUMBER", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.02", "MANUAL SEARCH COST", "manualSearchCost", "NUMBER", "18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.03", "MANUAL SEARCH BILLED", "manualSearchBilled", "NUMBER", "18", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "ELECTRONIC SEARCH COUNT", "electronicSearchCount", "NUMBER", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.02", "ELECTRONIC SEARCH COST", "electronicSearchCost", "NUMBER", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.03", "ELECTRONIC SEARCH BILLED", "electronicSearchBilled", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "DOCUMENT REVIEW COUNT", "documentReviewCount", "NUMBER", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "DOCUMENT REVIEW COST", "documentReviewCost", "NUMBER", "20", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "DOCUMENT REVIEW BILLED", "documentReviewBilled", "NUMBER", "20", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(57);
    addFields_19620_2_0(list);
    return new FileManDD.FileSchema("19620.2", "DSIR BILLS", "^DSIR(19620.2,", List.copyOf(list));
  }

  private static void addFields_19620_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL", "bill", "POINTER", "0", "1", "19620.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AMOUNT RECEIVED", "amountReceived", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "RECEIVED BY", "receivedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FEES WAIVED", "feesWaived", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".06", "PAYMENT RECEIVED DATE", "paymentReceivedDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ALLOWANCE", "allowance", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.01", "COMMENTS", "comments", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_19620_21_0(list);
    return new FileManDD.FileSchema("19620.21", "DSIR BILL TRACKING", "^DSIR(19620.21,", List.copyOf(list));
  }

  private static void addFields_19620_29_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BILL", "bill", "POINTER", "0", "1", "19620.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE MODIFIED", "dateModified", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "EDITED BY", "editedBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MODIFIED FIELD", "modifiedField", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OLD VALUE", "oldValue", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "NEW VALUE", "newValue", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_29() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_19620_29_0(list);
    return new FileManDD.FileSchema("19620.29", "DSIR BILLS HISTORY", "^DSIR(19620.29,", List.copyOf(list));
  }

  private static void addFields_19620_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FISCAL YEAR END DATE", "fiscalYearEndDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "FISCAL YEAR START DATE", "fiscalYearStartDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FOIA LOCKED", "foiaLocked", "SET_OF_CODES", "0", "3", "", List.of("0:UNLOCKED", "1:LOCKED"), false));
    list.add(new FileManDD.FieldSpec(".04", "ENTERED BY", "enteredBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ENTERED ON", "enteredOn", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "LOCKED BY", "lockedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "LOCKED ON", "lockedOn", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DIVISION", "division", "POINTER", "0", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "*IVA5701", "iva5701", "SET_OF_CODES", "1", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.02", "*IVA5705", "iva5705", "SET_OF_CODES", "1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.03", "*IVA205", "iva205", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.04", "*IVA7332", "iva7332", "SET_OF_CODES", "1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.05", "*IVA253B", "iva253b", "SET_OF_CODES", "1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.06", "*IVAAPP3", "ivaapp3", "SET_OF_CODES", "1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.01", "IVA5701 REPORT", "iva5701Report", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "IVA5701 MANUAL", "iva5701Manual", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "IVA5705 REPORT", "iva5705Report", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "IVA5705 MANUAL", "iva5705Manual", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "IVA7332 REPORT", "iva7332Report", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "IVA7332 MANUAL", "iva7332Manual", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "IVA253B REPORT", "iva253bReport", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "IVA253B MANUAL", "iva253bManual", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "IVAAPP3 REPORT", "ivaapp3Report", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "IVAAPP3 MANUAL", "ivaapp3Manual", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EX3OTHER", "ex3other", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "VA1 REPORT", "va1Report", "NUMBER", "VA1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.02", "VA1 MANUAL", "va1Manual", "NUMBER", "VA1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.01", "VA2 REPORT", "va2Report", "NUMBER", "VA2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101.02", "VA2 MANUAL", "va2Manual", "NUMBER", "VA2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.01", "VA3 REPORT", "va3Report", "NUMBER", "VA3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.02", "VA3 MANUAL", "va3Manual", "NUMBER", "VA3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.01", "VA4 REPORT", "va4Report", "NUMBER", "VA4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103.02", "VA4 MANUAL", "va4Manual", "NUMBER", "VA4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104.01", "VB1 REPORT", "vb1Report", "NUMBER", "VB1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104.02", "VB1 MANUAL", "vb1Manual", "NUMBER", "VB1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.01", "VB2 REPORT", "vb2Report", "NUMBER", "VB2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.02", "VB2 MANUAL", "vb2Manual", "NUMBER", "VB2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.01", "VB3 REPORT", "vb3Report", "NUMBER", "VB3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.02", "VB3 MANUAL", "vb3Manual", "NUMBER", "VB3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.01", "VB3A1 REPORT", "vb3a1Report", "NUMBER", "VB3A1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.02", "VB3A1 MANUAL", "vb3a1Manual", "NUMBER", "VB3A1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108.01", "VB3A2 REPORT", "vb3a2Report", "NUMBER", "VB3A2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108.02", "VB3A2 MANUAL", "vb3a2Manual", "NUMBER", "VB3A2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109.01", "VB3A3 REPORT", "vb3a3Report", "NUMBER", "VB3A3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109.02", "VB3A3 MANUAL", "vb3a3Manual", "NUMBER", "VB3A3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.01", "VB3A4 REPORT", "vb3a4Report", "NUMBER", "VB3A4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.02", "VB3A4 MANUAL", "vb3a4Manual", "NUMBER", "VB3A4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111.01", "VB3A5 REPORT", "vb3a5Report", "NUMBER", "VB3A5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111.02", "VB3A5 MANUAL", "vb3a5Manual", "NUMBER", "VB3A5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112.01", "VB3A6 REPORT", "vb3a6Report", "NUMBER", "VB3A6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112.02", "VB3A6 MANUAL", "vb3a6Manual", "NUMBER", "VB3A6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.01", "VB3A7 REPORT", "vb3a7Report", "NUMBER", "VB3A7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.02", "VB3A7 MANUAL", "vb3a7Manual", "NUMBER", "VB3A7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.01", "VB3A8 REPORT", "vb3a8Report", "NUMBER", "VB3A8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.02", "VB3A8 MANUAL", "vb3a8Manual", "NUMBER", "VB3A8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.01", "VB3A9 REPORT", "vb3a9Report", "NUMBER", "VB3A9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.02", "VB3A9 MANUAL", "vb3a9Manual", "NUMBER", "VB3A9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.01", "VB3A10 REPORT", "vb3a10Report", "NUMBER", "VB3A10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.02", "VB3A10 MANUAL", "vb3a10Manual", "NUMBER", "VB3A10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.01", "VB3A11 REPORT", "vb3a11Report", "NUMBER", "VB3A11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117.02", "VB3A11 MANUAL", "vb3a11Manual", "NUMBER", "VB3A11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118.01", "VB3A12 REPORT", "vb3a12Report", "NUMBER", "VB3A12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118.02", "VB3A12 MANUAL", "vb3a12Manual", "NUMBER", "VB3A12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119.01", "VB3A13 REPORT", "vb3a13Report", "NUMBER", "VB3A13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119.02", "VB3A13 MANUAL", "vb3a13Manual", "NUMBER", "VB3A13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.01", "VB3A14 REPORT", "vb3a14Report", "NUMBER", "VB3A14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.02", "VB3A14 MANUAL", "vb3a14Manual", "NUMBER", "VB3A14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121.01", "VB4 REPORT", "vb4Report", "NUMBER", "VB4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121.02", "VB4 MANUAL", "vb4Manual", "NUMBER", "VB4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122.01", "VB4A REPORT", "vb4aReport", "NUMBER", "VB4A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122.02", "VB4A MANUAL", "vb4aManual", "NUMBER", "VB4A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.01", "VB4B REPORT", "vb4bReport", "NUMBER", "VB4B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.02", "VB4B MANUAL", "vb4bManual", "NUMBER", "VB4B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124.01", "VB4C REPORT", "vb4cReport", "NUMBER", "VB4C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124.02", "VB4C MANUAL", "vb4cManual", "NUMBER", "VB4C", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125.01", "VB4D REPORT", "vb4dReport", "NUMBER", "VB4D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125.02", "VB4D MANUAL", "vb4dManual", "NUMBER", "VB4D", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126.01", "VB4E REPORT", "vb4eReport", "NUMBER", "VB4E", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126.02", "VB4E MANUAL", "vb4eManual", "NUMBER", "VB4E", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127.01", "VB4F REPORT", "vb4fReport", "NUMBER", "VB4F", "1", "", List.of(), false));
  }

  private static void addFields_19620_3_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("127.02", "VB4F MANUAL", "vb4fManual", "NUMBER", "VB4F", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128.01", "VB4G REPORT", "vb4gReport", "NUMBER", "VB4G", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128.02", "VB4G MANUAL", "vb4gManual", "NUMBER", "VB4G", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129.01", "VB4H REPORT", "vb4hReport", "NUMBER", "VB4H", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129.02", "VB4H MANUAL", "vb4hManual", "NUMBER", "VB4H", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.01", "VB4I REPORT", "vb4iReport", "NUMBER", "VB4I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130.02", "VB4I MANUAL", "vb4iManual", "NUMBER", "VB4I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131.01", "VIIA2A REPORT", "viia2aReport", "NUMBER", "VIIA2A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131.02", "VIIA2A MANUAL", "viia2aManual", "NUMBER", "VIIA2A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132.01", "VIIA2B REPORT", "viia2bReport", "NUMBER", "VIIA2B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132.02", "VIIA2B MANUAL", "viia2bManual", "NUMBER", "VIIA2B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133.01", "VIIA3A REPORT", "viia3aReport", "NUMBER", "VIIA3A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133.02", "VIIA3A MANUAL", "viia3aManual", "NUMBER", "VIIA3A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134.01", "VIIA3B REPORT", "viia3bReport", "NUMBER", "VIIA3B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134.02", "VIIA3B MANUAL", "viia3bManual", "NUMBER", "VIIA3B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.01", "VIIB1 REPORT", "viib1Report", "NUMBER", "VIIB1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.02", "VIIB1 MANUAL", "viib1Manual", "NUMBER", "VIIB1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136.01", "VIIB2 REPORT", "viib2Report", "NUMBER", "VIIB2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136.02", "VIIB2 MANUAL", "viib2Manual", "NUMBER", "VIIB2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137.01", "VIII1 REPORT", "viii1Report", "NUMBER", "VIII1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137.02", "VIII1 MANUAL", "viii1Manual", "NUMBER", "VIII1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.01", "VB5 REPORT", "vb5Report", "NUMBER", "VB5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138.02", "VB5 MANUAL", "vb5Manual", "NUMBER", "VB5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139.01", "VIIA2C REPORT", "viia2cReport", "NUMBER", "VIIA2C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140.01", "VIIA2D", "viia2d", "NUMBER", "VIIA2D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141.01", "VIIA2E", "viia2e", "NUMBER", "VIIA2E", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142.01", "VIIA3C", "viia3c", "NUMBER", "VIIA3C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143.01", "VIIA3D", "viia3d", "NUMBER", "VIIA3D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144.01", "VIIA3E", "viia3e", "NUMBER", "VIIA3E", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145.01", "EX35705 REPORT", "ex35705Report", "NUMBER", "EX35705", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145.02", "EX35705 MANUAL", "ex35705Manual", "NUMBER", "EX35705", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146.01", "EX37332 REPORT", "ex37332Report", "NUMBER", "EX37332", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146.02", "EX37332 MANUAL", "ex37332Manual", "NUMBER", "EX37332", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147.01", "EX35701 REPORT", "ex35701Report", "NUMBER", "EX35701", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147.02", "EX35701 MANUAL", "ex35701Manual", "NUMBER", "EX35701", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148.01", "EX3253B REPORT", "ex3253bReport", "NUMBER", "EX3253B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148.02", "EX3253B MANUAL", "ex3253bManual", "NUMBER", "EX3253B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("149.01", "EX3APP3 REPORT", "ex3app3Report", "NUMBER", "EX3APP3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("149.02", "EX3APP3 MANUAL", "ex3app3Manual", "NUMBER", "EX3APP3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.01", "EX3205 REPORT", "ex3205Report", "NUMBER", "EX3205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.02", "EX3205 MANUAL", "ex3205Manual", "NUMBER", "EX3205", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151.01", "NBRPROCD REPORT", "nbrprocdReport", "NUMBER", "NBRPROCD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151.02", "NBRPROCD MANUAL", "nbrprocdManual", "NUMBER", "NBRPROCD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152.01", "NBRPNDST REPORT", "nbrpndstReport", "NUMBER", "NBRPNDST", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152.02", "NBRPNDST MANUAL", "nbrpndstManual", "NUMBER", "NBRPNDST", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153.01", "NBRRECVD REPORT", "nbrrecvdReport", "NUMBER", "NBRRECVD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153.02", "NBRRECVD MANUAL", "nbrrecvdManual", "NUMBER", "NBRRECVD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154.01", "BACKLGCT REPORT", "backlgctReport", "NUMBER", "BACKLGCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154.02", "BACKLGCT MANUAL", "backlgctManual", "NUMBER", "BACKLGCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155.01", "NBRPNDED REPORT", "nbrpndedReport", "NUMBER", "NBRPNDED", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155.02", "NBRPNDED MANUAL", "nbrpndedManual", "NUMBER", "NBRPNDED", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156.01", "NBRGRNDS REPORT", "nbrgrndsReport", "NUMBER", "NBRGRNTS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156.02", "NBRGRNTS MANUAL", "nbrgrntsManual", "NUMBER", "NBRGRNTS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157.01", "NBRPARTS REPORT", "nbrpartsReport", "NUMBER", "NBRPARTS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157.02", "NBRPARTS MANUAL", "nbrpartsManual", "NUMBER", "NBRPARTS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.01", "NBRDENY REPORT", "nbrdenyReport", "NUMBER", "NBRDENY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.02", "NBRDENY MANUAL", "nbrdenyManual", "NUMBER", "NBRDENY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.01", "EXEMP1 REPORT", "exemp1Report", "NUMBER", "EXEMP1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.02", "EXEMP1 MANUAL", "exemp1Manual", "NUMBER", "EXEMP1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160.01", "EXEMP2 REPORT", "exemp2Report", "NUMBER", "EXEMP2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160.02", "EXEMP2 REPORT", "exemp2Report2", "NUMBER", "EXEMP2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161.01", "EXEMP3 REPORT", "exemp3Report", "NUMBER", "EXEMP3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161.02", "EXEMP3 MANUAL", "exemp3Manual", "NUMBER", "EXEMP3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162.01", "EXEMP4 REPORT", "exemp4Report", "NUMBER", "EXEMP4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162.02", "EXEMP4 MANUAL", "exemp4Manual", "NUMBER", "EXEMP4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163.01", "EXEMP5 REPORT", "exemp5Report", "NUMBER", "EXEMP5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163.02", "EXEMP5 MANUAL", "exemp5Manual", "NUMBER", "EXEMP5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164.01", "EXEMP6 REPORT", "exemp6Report", "NUMBER", "EXEMP6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164.02", "EXEMP6 MANUAL", "exemp6Manual", "NUMBER", "EXEMP6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165.01", "EXEMP7A REPORT", "exemp7aReport", "NUMBER", "EXEMP7A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165.02", "EXEMP7A MANUAL", "exemp7aManual", "NUMBER", "EXEMP7A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166.01", "EXEMP7B REPORT", "exemp7bReport", "NUMBER", "EXEMP7B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166.02", "EXEMP7B MANUAL", "exemp7bManual", "NUMBER", "EXEMP7B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167.01", "EXEMP7C REPORT", "exemp7cReport", "NUMBER", "EXEMP7C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167.02", "EXEMP7C MANUAL", "exemp7cManual", "NUMBER", "EXEMP7C", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168.01", "EXEMP7D REPORT", "exemp7dReport", "NUMBER", "EXEMP7D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168.02", "EXEMP7D MANUAL", "exemp7dManual", "NUMBER", "EXEMP7D", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.01", "EXEMP7E REPORT", "exemp7eReport", "NUMBER", "EXEMP7E", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169.02", "EXEMP7E MANUAL", "exemp7eManual", "NUMBER", "EXEMP7E", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170.01", "EXEMP7F REPORT", "exemp7fReport", "NUMBER", "EXEMP7F", "1", "", List.of(), false));
  }

  private static void addFields_19620_3_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("170.02", "EXEMP7F MANUAL", "exemp7fManual", "NUMBER", "EXEMP7F", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171.01", "EXEMP8 REPORT", "exemp8Report", "NUMBER", "EXEMP8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171.02", "EXEMP8 MANUAL", "exemp8Manual", "NUMBER", "EXEMP8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172.01", "EXEMP9 REPORT", "exemp9Report", "NUMBER", "EXEMP9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172.02", "EXEMP9 MANUAL", "exemp9Manual", "NUMBER", "EXEMP9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174.01", "ORNDA REPORT", "orndaReport", "NUMBER", "ORNDA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174.02", "ORNDA MANUAL", "orndaManual", "NUMBER", "ORNDA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175.01", "ORNDB REPORT", "orndbReport", "NUMBER", "ORNDB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175.02", "ORNDB MANUAL", "orndbManual", "NUMBER", "ORNDB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176.01", "ORNDC REPORT", "orndcReport", "NUMBER", "ORNDC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176.02", "ORNDC MANUAL", "orndcManual", "NUMBER", "ORNDC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177.01", "ORNDD REPORT", "ornddReport", "NUMBER", "ORNDD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177.02", "ORNDD MANUAL", "ornddManual", "NUMBER", "ORNDD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178.01", "ORNDE REPORT", "orndeReport", "NUMBER", "ORNDE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178.02", "ORNDE MANUAL", "orndeManual", "NUMBER", "ORNDE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179.01", "ORNDF REPORT", "orndfReport", "NUMBER", "ORNDF", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179.02", "ORNDF MANUAL", "orndfManual", "NUMBER", "ORNDF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180.01", "ORNDG REPORT", "orndgReport", "NUMBER", "ORNDG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("180.02", "ORNDG MANUAL", "orndgManual", "NUMBER", "ORNDG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181.01", "ORNDH REPORT", "orndhReport", "NUMBER", "ORNDH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181.02", "ORNDH MANUAL", "orndhManual", "NUMBER", "ORNDH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182.01", "ORNDI REPORT", "orndiReport", "NUMBER", "ORNDI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182.02", "ORNDI MANUAL", "orndiManual", "NUMBER", "ORNDI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183.01", "ALLCPXMD REPORT", "allcpxmdReport", "NUMBER", "ALLCPXMD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183.02", "ALLCPXMD MANUAL", "allcpxmdManual", "NUMBER", "ALLCPXMD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184.01", "ALLCPXAV REPORT", "allcpxavReport", "NUMBER", "ALLCPXAV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184.02", "ALLCPXAV MANUAL", "allcpxavManual", "NUMBER", "ALLCPXAV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185.01", "ALLCPXLO REPORT", "allcpxloReport", "NUMBER", "ALLCPXLO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185.02", "ALLCPXLO MANUAL", "allcpxloManual", "NUMBER", "ALLCPXLO", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.01", "ALLCPXHI REPORT", "allcpxhiReport", "NUMBER", "ALLCPXHI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186.02", "ALLCPXHI MANUAL", "allcpxhiManual", "NUMBER", "ALLCPXHI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187.01", "GRTCPXMD REPORT", "grtcpxmdReport", "NUMBER", "GRTCPXMD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187.02", "GRTCPXMD MANUAL", "grtcpxmdManual", "NUMBER", "GRTCPXMD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188.01", "GRTCPXAV REPORT", "grtcpxavReport", "NUMBER", "GRTCPXAV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188.02", "GRTCPXAV MANUAL", "grtcpxavManual", "NUMBER", "GRTCPXAV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189.01", "GRTCPXLO REPORT", "grtcpxloReport", "NUMBER", "GRTCPXLO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189.02", "GRTCPXLO MANUAL", "grtcpxloManual", "NUMBER", "GRTCPXLO", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.01", "GRTCPXHI REPORT", "grtcpxhiReport", "NUMBER", "GRTCPXHI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.02", "GRTCPXHI MANUAL", "grtcpxhiManual", "NUMBER", "GRTCPXHI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191.01", "RSPTM020 REPORT", "rsptm020Report", "NUMBER", "RSPTM020", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191.02", "RSPTM020 MANUAL", "rsptm020Manual", "NUMBER", "RSPTM020", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.01", "RSPTM040 REPORT", "rsptm040Report", "NUMBER", "RSPTM040", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.02", "RSPTM040 MANUAL", "rsptm040Manual", "NUMBER", "RSPTM040", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193.01", "RSPTM060 REPORT", "rsptm060Report", "NUMBER", "RSPTM060", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193.02", "RSPTM060 MANUAL", "rsptm060Manual", "NUMBER", "RSPTM060", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194.01", "RSPTM080 REPORT", "rsptm080Report", "NUMBER", "RSPTM080", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194.02", "RSPTM080 MANUAL", "rsptm080Manual", "NUMBER", "RSPTM080", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195.01", "RSPTM100 REPORT", "rsptm100Report", "NUMBER", "RSPTM100", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195.02", "RSPTM100 MANUAL", "rsptm100Manual", "NUMBER", "RSPTM100", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196.01", "RSPTM120 REPORT", "rsptm120Report", "NUMBER", "RSPTM120", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196.02", "RSPTM120 MANUAL", "rsptm120Manual", "NUMBER", "RSPTM120", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197.01", "RSPTM140 REPORT", "rsptm140Report", "NUMBER", "RSPTM140", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197.02", "RSPTM140 MANUAL", "rsptm140Manual", "NUMBER", "RSPTM140", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198.01", "RSPTM160 REPORT", "rsptm160Report", "NUMBER", "RSPTM160", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198.02", "RSPTM160 MANUAL", "rsptm160Manual", "NUMBER", "RSPTM160", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("199.01", "RSPTM180 REPORT", "rsptm180Report", "NUMBER", "RSPTM180", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("199.02", "RSPTM180 MANUAL", "rsptm180Manual", "NUMBER", "RSPTM180", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.01", "RSPTM200 REPORT", "rsptm200Report", "NUMBER", "RSPTM200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200.02", "RSPTM200 MANUAL", "rsptm200Manual", "NUMBER", "RSPTM200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.01", "RSPTM300 REPORT", "rsptm300Report", "NUMBER", "RSPTM300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201.02", "RSPTM300 MANUAL", "rsptm300Manual", "NUMBER", "RSPTM300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.01", "RSPTM400 REPORT", "rsptm400Report", "NUMBER", "RSPTM400", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202.02", "RSPTM400 MANUAL", "rsptm400Manual", "NUMBER", "RSPTM400", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203.01", "RSPTMUNL REPORT", "rsptmunlReport", "NUMBER", "RSPTMUNL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203.02", "RSPTMUNL MANUAL", "rsptmunlManual", "NUMBER", "RSPTMUNL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204.01", "PNDPRFMD REPORT", "pndprfmdReport", "NUMBER", "PNDPRFMD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204.02", "PNDPRFMD MANUAL", "pndprfmdManual", "NUMBER", "PNDPRFMD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.01", "PNDPRFAV REPORT", "pndprfavReport", "NUMBER", "PNDPRFAV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205.02", "PNDPRFAV MANUAL", "pndprfavManual", "NUMBER", "PNDPRFAV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206.01", "EXRQSDCT REPORT", "exrqsdctReport", "NUMBER", "EXRQSDCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206.02", "EXRQSDCT MANUAL", "exrqsdctManual", "NUMBER", "EXRQSDCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207.01", "EXPRGRNT REPORT", "exprgrntReport", "NUMBER", "EXPRGRNT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207.02", "EXPRGRNT MANUAL", "exprgrntManual", "NUMBER", "EXPRGRNT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208.01", "EXPRDENY REOPRT", "exprdenyReoprt", "NUMBER", "EXPRDENY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208.02", "EXPRDENY MANUAL", "exprdenyManual", "NUMBER", "EXPRDENY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209.01", "EXPADJMD REPORT", "expadjmdReport", "NUMBER", "EXPADJMD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209.02", "EXPADJMD MANUAL", "expadjmdManual", "NUMBER", "EXPADJMD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210.01", "EXPADJAV REPORT", "expadjavReport", "NUMBER", "EXPADJAV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210.02", "EXPADJAV MANUAL", "expadjavManual", "NUMBER", "EXPADJAV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211.01", "EXPADJ10 REPORT", "expadj10Report", "NUMBER", "EXPADJ10", "1", "", List.of(), false));
  }

  private static void addFields_19620_3_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("211.02", "EXPADJ10 MANUAL", "expadj10Manual", "NUMBER", "EXPADJ10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.01", "FWRQSDCT REPORT", "fwrqsdctReport", "NUMBER", "FWRQSDCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.02", "FWRQSDCT MANUAL", "fwrqsdctManual", "NUMBER", "FWRQSDCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213.01", "FWGRANT REPORT", "fwgrantReport", "NUMBER", "FWGRANT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213.02", "FWGRANT MANUAL", "fwgrantManual", "NUMBER", "FWGRANT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214.01", "FWDENY REPORT", "fwdenyReport", "NUMBER", "FWDENY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214.02", "FWDENY MANUAL", "fwdenyManual", "NUMBER", "FWDENY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215.01", "FWADJMED REPORT", "fwadjmedReport", "NUMBER", "FWADJMED", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215.02", "FWADJMED MANUAL", "fwadjmedManual", "NUMBER", "FWADJMED", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216.01", "FWADJAVG REPORT", "fwadjavgReport", "NUMBER", "FWADJAVG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216.02", "FWADJAVG MANUAL", "fwadjavgManual", "NUMBER", "FWADJAVG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217.01", "PNDPRFCT REPORT", "pndprfctReport", "NUMBER", "PNDPRFCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217.02", "PNDPRFCT MANUAL", "pndprfctManual", "NUMBER", "PNDPRFCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.01", "ALLCPXCT REPORT", "allcpxctReport", "NUMBER", "ALLCPXCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.02", "ALLCPXCT MANUAL", "allcpxctManual", "NUMBER", "ALLCPXCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219.01", "GRTCPXCT REPORT", "grtcpxctReport", "NUMBER", "GRTCPXCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219.02", "GRTCPXCT MANUAL", "grtcpxctManual", "NUMBER", "GRTCPXCT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220.01", "ORNDJ REPORT", "orndjReport", "NUMBER", "ORNDJ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220.02", "ORNDJ MANUAL", "orndjManual", "NUMBER", "ORNDJ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.01", "ORNDK REPORT", "orndkReport", "NUMBER", "ORNDK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.02", "ORNDK MANUAL", "orndkManual", "NUMBER", "ORNDK", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.01", "ORNDL REPORT", "orndlReport", "NUMBER", "ORNDL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.02", "ORNDL MANUAL", "orndlManual", "NUMBER", "ORNDL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223.01", "ORNDM REPORT", "orndmReport", "NUMBER", "ORNDM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223.02", "ORNDM MANUAL", "orndmManual", "NUMBER", "ORNDM", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224.01", "ORNDN REPORT", "orndnReport", "NUMBER", "ORNDN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224.02", "ORNDN MANUAL", "orndnManual", "NUMBER", "ORNDN", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(267);
    addFields_19620_3_0(list);
    addFields_19620_3_1(list);
    addFields_19620_3_2(list);
    addFields_19620_3_3(list);
    return new FileManDD.FileSchema("19620.3", "DSIR FINAL FOIA NUMBERS", "^DSIR(19620.3,", List.copyOf(list));
  }

  private static void addFields_19620_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("B:BOTH", "F:FOIA ONLY", "P:PRIVACY ACT ONLY"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_31_0(list);
    return new FileManDD.FileSchema("19620.31", "DSIR REQUEST REASON", "^DSIR(19620.31,", List.copyOf(list));
  }

  private static void addFields_19620_35_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLERK", "clerk", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT NAME", "reportName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORT STATUS", "reportStatus", "SET_OF_CODES", "0", "3", "", List.of("Q:QUEUED", "R:RUNNING", "C:COMPLETED"), false));
    list.add(new FileManDD.FieldSpec(".04", "SCHEDULE TIME", "scheduleTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RUN TIME", "runTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPLETION TIME", "completionTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "KILL DATE", "killDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TASK NUMBER", "taskNumber", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PARAMETERS", "parameters", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATA", "data", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_35() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_19620_35_0(list);
    return new FileManDD.FileSchema("19620.35", "DSIR SCHEDULED REPORTS", "^DSIR(19620.35,", List.copyOf(list));
  }

  private static void addFields_19620_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOCUMENT_TYPE", "documentType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("B:BOTH", "F:FOIA ONLY", "P:PRIVACY ACT ONLY"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_4_0(list);
    return new FileManDD.FileSchema("19620.4", "DSIR DOCUMENT TYPE", "^DSIR(19620.4,", List.copyOf(list));
  }

  private static void addFields_19620_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS CODE", "statusCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS DESCRIPTION", "statusDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "SEQUENCE", "sequence", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_19620_41_0(list);
    return new FileManDD.FileSchema("19620.41", "DSIR STATUS CODES", "^DSIR(19620.41,", List.copyOf(list));
  }

  private static void addFields_19620_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUTHORITY", "authority", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.01", "CONVERSION POINTER", "conversionPointer", "POINTER", "CNV", "1", "19620.51", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_5_0(list);
    return new FileManDD.FileSchema("19620.5", "*VEJD ROI AUTHORITY", "^DSIR(19620.5,", List.copyOf(list));
  }

  private static void addFields_19620_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("B:BOTH", "F:FOIA ONLY", "P:PRIVACY ACT ONLY"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_51_0(list);
    return new FileManDD.FileSchema("19620.51", "DSIR AUTHORITY FOR REQUEST", "^DSIR(19620.51,", List.copyOf(list));
  }

  private static void addFields_19620_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE", "type", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.01", "CONVERSION POINTER", "conversionPointer", "POINTER", "CNV", "1", "19620.61", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_6_0(list);
    return new FileManDD.FileSchema("19620.6", "*VEJD ROI TYPE", "^DSIR(19620.6,", List.copyOf(list));
  }

  private static void addFields_19620_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("B:BOTH", "F:FOIA ONLY", "P:PRIVACY ACT ONLY"), false));
    list.add(new FileManDD.FieldSpec("1.01", "SHORT DESCRIPTION", "shortDescription", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_19620_61_0(list);
    return new FileManDD.FileSchema("19620.61", "DSIR TYPE OF REQUEST", "^DSIR(19620.61,", List.copyOf(list));
  }

  private static void addFields_19620_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.01", "CONVERSION POINTER", "conversionPointer", "POINTER", "CNV", "1", "19620.71", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_7_0(list);
    return new FileManDD.FileSchema("19620.7", "*VEJD ROI REQUESTOR TYPE", "^DSIR(19620.7,", List.copyOf(list));
  }

  private static void addFields_19620_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "2", "", List.of("B:BOTH", "F:FOIA ONLY", "P:PRIVACY ACT ONLY"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_71_0(list);
    return new FileManDD.FileSchema("19620.71", "DSIR REQUESTOR TYPE", "^DSIR(19620.71,", List.copyOf(list));
  }

  private static void addFields_19620_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUESTOR_TYPE", "requestorType", "POINTER", "0", "1", "19620.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NUM_FREE_REQUESTS", "numFreeRequests", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FREE_PAGES_PER_REQ", "freePagesPerReq", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COST_PER_PAGE", "costPerPage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROCESSING_FEE", "processingFee", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLERK_COST", "clerkCost", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "MINIMUM_CHARGE", "minimumCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ALWAYS_CHARGE_MINIMUM", "alwaysChargeMinimum", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_19620_8_0(list);
    return new FileManDD.FileSchema("19620.8", "DSIR BILLING TYPE", "^DSIR(19620.8,", List.copyOf(list));
  }

  private static void addFields_19620_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIELD NAME", "fieldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "SELECTIONS", "selections", "SET_OF_CODES", "1", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE RANGES", "dateRanges", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.03", "PRINT FIELDS", "printFields", "SET_OF_CODES", "1", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.04", "SORT BY", "sortBy", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.05", "SORT RANKING", "sortRanking", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "IS DATE", "isDate", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2.01", "SOURCE GLOBAL", "sourceGlobal", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "SOURCE FIELD", "sourceField", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "FIELD INDEX", "fieldIndex", "STRING", "2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_19620_87_0(list);
    return new FileManDD.FileSchema("19620.87", "DSIR AD HOC SETUP DATA", "^DSIR(19620.87,", List.copyOf(list));
  }

  private static void addFields_19620_871_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPORT NAME", "reportName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REPORT AUTHOR", "reportAuthor", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "REPORT CREATION DATE", "reportCreationDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "REPORT LAST UPDATED", "reportLastUpdated", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REPORT SELECTION FIELD 1", "reportSelectionField1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "REPORT SELECTION VALUE 1", "reportSelectionValue1", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "REPORT SELECTION FIELD 2", "reportSelectionField2", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "REPORT SELECTION VALUE 2", "reportSelectionValue2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "REPORT SELECTION FIELD 3", "reportSelectionField3", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "REPORT SELECTION VALUE 3", "reportSelectionValue3", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "REPORT DATE RANGE FIELD 1", "reportDateRangeField1", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "REPORT DATE RANGE FROM 1", "reportDateRangeFrom1", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "REPORT DATE RANGE TO 1", "reportDateRangeTo1", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "REPORT DATE RANGE FIELD 2", "reportDateRangeField2", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "REPORT DATE RANGE FROM 2", "reportDateRangeFrom2", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "REPORT DATE RANGE TO 2", "reportDateRangeTo2", "DATE_FM", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "REPORT SORT BY FIELD 1", "reportSortByField1", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "REPORT SORT ASCENDING 1", "reportSortAscending1", "SET_OF_CODES", "7", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7.03", "REPORT SORT GROUP 1", "reportSortGroup1", "SET_OF_CODES", "7", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7.04", "REPORT SORT COUNT 1", "reportSortCount1", "SET_OF_CODES", "7", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7.05", "REPORT SORT SUM 1", "reportSortSum1", "SET_OF_CODES", "7", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.01", "REPORT SORT BY FIELD 2", "reportSortByField2", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "REPORT SORT ASCENDING 2", "reportSortAscending2", "SET_OF_CODES", "8", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.03", "REPORT SORT GROUP 2", "reportSortGroup2", "SET_OF_CODES", "8", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.04", "REPORT SORT COUNT 2", "reportSortCount2", "SET_OF_CODES", "8", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.05", "REPORT SORT SUM 2", "reportSortSum2", "SET_OF_CODES", "8", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9.01", "REPORT SORT BY FIELD 3", "reportSortByField3", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.02", "REPORT SORT ASCENDING 3", "reportSortAscending3", "SET_OF_CODES", "9", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9.03", "REPORT SORT GROUP 3", "reportSortGroup3", "SET_OF_CODES", "9", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9.04", "REPORT SORT COUNT 3", "reportSortCount3", "SET_OF_CODES", "9", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9.05", "REPORT SORT SUM 3", "reportSortSum3", "SET_OF_CODES", "9", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10.01", "REPORT TITLE", "reportTitle", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "REPORT TITLE REPEAT", "reportTitleRepeat", "SET_OF_CODES", "10", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10.03", "REPORT TITLE FONT", "reportTitleFont", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "REPORT TITLE SIZE", "reportTitleSize", "NUMBER", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "REPORT TITLE BOLD", "reportTitleBold", "SET_OF_CODES", "10", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10.06", "REPORT TITLE ITALICS", "reportTitleItalics", "SET_OF_CODES", "10", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10.07", "REPORT TITLE UNDERLN", "reportTitleUnderln", "SET_OF_CODES", "10", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11.01", "REPORT SUB TITLE", "reportSubTitle", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "REPORT SUB TITLE REPEAT", "reportSubTitleRepeat", "SET_OF_CODES", "11", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11.03", "REPORT SUB TITLE FONT", "reportSubTitleFont", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "REPORT SUB TITLE SIZE", "reportSubTitleSize", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.05", "REPORT SUB TITLE BOLD", "reportSubTitleBold", "SET_OF_CODES", "11", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11.06", "REPORT SUB TITLE ITALICS", "reportSubTitleItalics", "SET_OF_CODES", "11", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11.07", "REPORT SUB TITLE UNDERLN", "reportSubTitleUnderln", "SET_OF_CODES", "11", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.01", "REPORT FOOTER", "reportFooter", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.02", "REPORT FOOTER REPEAT", "reportFooterRepeat", "SET_OF_CODES", "12", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.03", "REPORT FOOTER FONT", "reportFooterFont", "STRING", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.04", "REPORT FOOTER SIZE", "reportFooterSize", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.05", "REPORT FOOTER BOLD", "reportFooterBold", "SET_OF_CODES", "12", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.06", "REPORT FOOTER ITALICS", "reportFooterItalics", "SET_OF_CODES", "12", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.07", "REPORT FOOTER UNDERLN", "reportFooterUnderln", "SET_OF_CODES", "12", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13.01", "REPORT GROUP TITLE 1", "reportGroupTitle1", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "REPORT GROUP TITLE REPEAT", "reportGroupTitleRepeat", "SET_OF_CODES", "13", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13.03", "REPORT GROUP TITLE FONT", "reportGroupTitleFont", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.04", "REPORT GROUP TITLE SIZE", "reportGroupTitleSize", "NUMBER", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.05", "REPORT GROUP TITLE BOLD", "reportGroupTitleBold", "SET_OF_CODES", "13", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13.06", "REPORT GROUP TITLE ITALICS", "reportGroupTitleItalics", "SET_OF_CODES", "13", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13.07", "REPORT GROUP TITLE UNDERLN", "reportGroupTitleUnderln", "SET_OF_CODES", "13", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14.01", "REPORT GROUP FOOTER", "reportGroupFooter", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.03", "REPORT GROUP FOOTER FONT", "reportGroupFooterFont", "STRING", "20", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.04", "REPORT GROUP FOOTER SIZE", "reportGroupFooterSize", "NUMBER", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.05", "REPORT GROUP FOOTER BOLD", "reportGroupFooterBold", "SET_OF_CODES", "14", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14.06", "REPORT GROUP FOOTER ITALACS", "reportGroupFooterItalacs", "SET_OF_CODES", "14", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14.07", "REPORT GROUP FOOTER UNDERLINE", "reportGroupFooterUnderline", "SET_OF_CODES", "14", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15.01", "REPORT GROUP TITLE 2", "reportGroupTitle2", "STRING", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.01", "REPORT GROUP TITLE 3", "reportGroupTitle3", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "REPORT ORIENTATION", "reportOrientation", "SET_OF_CODES", "19", "1", "", List.of("P:PROTRAIT", "L:LANDSCAPE", "A:AUTOMATIC"), false));
    list.add(new FileManDD.FieldSpec("20.01", "REPORT BODY", "reportBody", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "REPORT BODY MULTI LINE", "reportBodyMultiLine", "SET_OF_CODES", "20", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("20.03", "REPORT BODY FONT", "reportBodyFont", "STRING", "20", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "REPORT BODY SIZE", "reportBodySize", "NUMBER", "20", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.05", "REPORT BODY BOLD", "reportBodyBold", "SET_OF_CODES", "20", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("20.06", "REPORT BODY ITALICS", "reportBodyItalics", "SET_OF_CODES", "20", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("20.07", "REPORT BODY UNDERLN", "reportBodyUnderln", "SET_OF_CODES", "20", "7", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_871() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(75);
    addFields_19620_871_0(list);
    return new FileManDD.FileSchema("19620.871", "DSIR SAVED AD HOC REPORTS", "^DSIR(19620.871,", List.copyOf(list));
  }

  private static void addFields_19620_91_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST", "request", "POINTER", "0", "1", "19620", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS CODE", "statusCode", "SET_OF_CODES", "0", "2", "", List.of("O:OPEN", "C:CLOSED", "P:PENDING", "N:OTHER NONDISCLOSURE", "X:CANCELLED", "E:ERROR", "A:APPEALED"), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS DATE", "statusDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CLERK", "clerk", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLOSED DISPOSITION", "closedDisposition", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PENDING PAYMENT", "pendingPayment", "SET_OF_CODES", "0", "7", "", List.of("P:PAYMENT"), false));
    list.add(new FileManDD.FieldSpec(".08", "FULL STATUS CODE", "fullStatusCode", "POINTER", "0", "8", "19620.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "OTHER REMARKS", "otherRemarks", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_91() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_19620_91_0(list);
    return new FileManDD.FileSchema("19620.91", "DSIR STATUS HISTORY", "^DSIR(19620.91,", List.copyOf(list));
  }

  private static void addFields_19620_92_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST PATIENT", "requestPatient", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STREET", "street", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STREET LINE 2", "streetLine2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CITY", "city", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATE", "state", "POINTER", "0", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ADDRESS HOLDER", "addressHolder", "SET_OF_CODES", "0", "7", "", List.of("P:PATIENT", "R:REQUESTOR", "N:Non-Computerized Patient"), false));
    list.add(new FileManDD.FieldSpec(".08", "HOLDER", "holder", "POINTER", "0", "8", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "BEGIN DATE", "beginDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "END DATE", "endDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "STREET LINE 3", "streetLine3", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "INACTIVE", "inactive", "SET_OF_CODES", "0", "12", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("1.01", "PHONE", "phone", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "FAX", "fax", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_92() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_19620_92_0(list);
    return new FileManDD.FileSchema("19620.92", "DSIR REQUEST ADDRESS", "^DSIR(19620.92,", List.copyOf(list));
  }

  private static void addFields_19620_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_19620_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_19620_94_0(list);
    return new FileManDD.FileSchema("19620.94", "DSIR SENSITIVE PROVIDERS", "^DSIR(19620.94,", List.copyOf(list));
  }

  private static void addFields_19620_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_19620_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_19620_95_0(list);
    return new FileManDD.FileSchema("19620.95", "DSIR FOIA INDICATOR", "^DSIR(19620.95,", List.copyOf(list));
  }

  private static void addFields_19620_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_19620_96_0(list);
    return new FileManDD.FileSchema("19620.96", "DSIR NON-COMPUTERIZED RECORDS PATIENTS", "^DSIR(19620.96,", List.copyOf(list));
  }

  private static void addFields_19620_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19620_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_19620_98_0(list);
    return new FileManDD.FileSchema("19620.98", "DSIR DISCLOSURE ALERTS", "^DSIR(19620.98,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(19620.87) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String fieldName,
      String selections,
      String dateRanges,
      String printFields,
      String sortBy,
      Double sortRanking,
      String isDate,
      String sourceGlobal,
      String sourceField,
      String fieldIndex,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "19620.87",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fieldName != null && !fieldName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, fieldName);
      if (selections != null && !selections.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, selections);
      if (dateRanges != null && !dateRanges.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, dateRanges);
      if (printFields != null && !printFields.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, printFields);
      if (sortBy != null && !sortBy.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, sortBy);
      if (sortRanking != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, String.valueOf(sortRanking));
      if (isDate != null && !isDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, isDate);
      if (sourceGlobal != null && !sourceGlobal.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, sourceGlobal);
      if (sourceField != null && !sourceField.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, sourceField);
      if (fieldIndex != null && !fieldIndex.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, fieldIndex);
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
      return new State(id, "DSIR", 552, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dsir-552-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dsir-552-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dsir-552-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DSIR552Entity(EventSourcedEntityContext context) {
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

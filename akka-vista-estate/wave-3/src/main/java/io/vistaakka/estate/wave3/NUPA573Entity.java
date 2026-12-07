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
 *   Prefix: NUPA | Name: PATIENT ASSESSMENT DOCUM | ^DIC(9.4) IEN: 573 | Wave: 3
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 382 total ^DD fields) | Primary File: #1927.24 (^NUPA(1927.24,)
 *   Mapped RPCs: 36 | MUMPS Routines: 8
 */
@Component(id = "vista-nupa-573")
public class NUPA573Entity extends EventSourcedEntity<NUPA573Entity.State, NUPA573Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("1927.09:^NUPA(1927.09,", "1927.2:^NUPA(1927.2,", "1927.23:^NUPA(1927.23,", "1927.24:^NUPA(1927.24,", "1927.3:^NUPA(1927.3,", "1927.32:^NUPA(1927.32,", "1927.4:^NUPA(1927.4,", "1927.401:^NUPA(1927.401,", "1927.4011:^NUPA(1927.4011,", "1927.402:^NUPA(1927.402,", "1927.403:^NUPA(1927.403,", "1927.41:^NUPA(1927.41,", "1927.5:^NUPA(1927.5,", "1927.6:^NUPA(1927.6,");
  public static final List<String> MAPPED_RPCS = List.of("NUPA PAST/FUTURE DATE", "NUPA GET CAREPLAN DA", "NUPA CAREPLAN PROBS", "NUPA SET PU AND ALT", "NUPA WP GET", "NUPA WP SET", "NUPA RUN OBJECT (>1 LINE)", "NUPA USER CLASS", "NUPA SCREEN", "NUPA DLOOK", "NUPA LIST", "NUPA LIST2", "NUPA REMINDERS COLLECT", "NUPA REMINDERS GET", "NUPA REMINDERS MANUAL", "NUPA FILE");
  public static final String PRIMARY_FILE_NUM = "1927.24";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 382;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("1927.09", buildSchema_1927_09());
    map.put("1927.2", buildSchema_1927_2());
    map.put("1927.23", buildSchema_1927_23());
    map.put("1927.24", buildSchema_1927_24());
    map.put("1927.3", buildSchema_1927_3());
    map.put("1927.32", buildSchema_1927_32());
    map.put("1927.4", buildSchema_1927_4());
    map.put("1927.401", buildSchema_1927_401());
    map.put("1927.4011", buildSchema_1927_4011());
    map.put("1927.402", buildSchema_1927_402());
    map.put("1927.403", buildSchema_1927_403());
    map.put("1927.41", buildSchema_1927_41());
    map.put("1927.5", buildSchema_1927_5());
    map.put("1927.6", buildSchema_1927_6());
    return Map.copyOf(map);
  }

  private static void addFields_1927_09_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NOTE", "note", "POINTER", "0", "2", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME", "dateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_09() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1927_09_0(list);
    return new FileManDD.FileSchema("1927.09", "NUPA SAVED NOTES", "^NUPA(1927.09,", List.copyOf(list));
  }

  private static void addFields_1927_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROBLEM", "problem", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PLAN", "plan", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESIRED OUTCOME", "desiredOutcome", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION ONLY", "descriptionOnly", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "TAB", "tab", "POINTER", "0", "3", "1927.23", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_1927_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_1927_2_0(list);
    return new FileManDD.FileSchema("1927.2", "NUPA ASSESSMENT PROBLEMS", "^NUPA(1927.2,", List.copyOf(list));
  }

  private static void addFields_1927_23_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TAB", "tab", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY TEXT", "displayText", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_23() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1927_23_0(list);
    return new FileManDD.FileSchema("1927.23", "NUPA PLAN DESCRIPTION TABS", "^NUPA(1927.23,", List.copyOf(list));
  }

  private static void addFields_1927_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROBLEM", "problem", "POINTER", "0", "2", "1927.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DISPLAY ORDER", "displayOrder", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_1927_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_1927_24_0(list);
    return new FileManDD.FileSchema("1927.24", "NUPA ASSESSMENT INTERVENTIONS", "^NUPA(1927.24,", List.copyOf(list));
  }

  private static void addFields_1927_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1927_3_0(list);
    return new FileManDD.FileSchema("1927.3", "NUPA ASSESSMENT DESCRIPTIONS", "^NUPA(1927.3,", List.copyOf(list));
  }

  private static void addFields_1927_32_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("H:HEALTH FACTOR", "R:REMINDER"), false));
    list.add(new FileManDD.FieldSpec("2", "ASK HAD", "askHad", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "HAD HEALTH FACTOR", "hadHealthFactor", "POINTER", "0", "4", "9999999.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HAD EDUCATION TOPIC", "hadEducationTopic", "POINTER", "0", "5", "9999999.09", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ASK RECEIVED PREVIOUSLY", "askReceivedPreviously", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "RECEIVED PREV HEALTH FACTOR", "receivedPrevHealthFactor", "POINTER", "0", "7", "9999999.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "RECEIVED PREV EDUCATION TOPIC", "receivedPrevEducationTopic", "POINTER", "0", "8", "9999999.09", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RECEIVED PREV ASK DATE", "receivedPrevAskDate", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "RECEIVED PREV ASK LOC", "receivedPrevAskLoc", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "ASK DECLINED", "askDeclined", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "DECLINED HEALTH FACTOR", "declinedHealthFactor", "POINTER", "1", "2", "9999999.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DECLINED EDUCATION TOPIC", "declinedEducationTopic", "POINTER", "1", "3", "9999999.09", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ASK N/A", "askNA", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "N/A HEALTH FACTOR", "nAHealthFactor", "POINTER", "1", "5", "9999999.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "N/A EDUCATION TOPIC", "nAEducationTopic", "POINTER", "1", "6", "9999999.09", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "QUESTION TEXT", "questionText", "STRING", "1", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_32() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_1927_32_0(list);
    return new FileManDD.FileSchema("1927.32", "NUPA PCE INFO", "^NUPA(1927.32,", List.copyOf(list));
  }

  private static void addFields_1927_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GUARDIAN NAME", "guardianName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIMARY LANGUAGE", "primaryLanguage", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "ACCOMPLISH BY THIS HOSP", "accomplishByThisHosp", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CULTURAL PRACTICES", "culturalPractices", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.1", "CULTURAL PRACTICES DESCRIPTION", "culturalPracticesDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BLOOD TRANSFUSION CONCERNS", "bloodTransfusionConcerns", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6.1", "BLOOD TRANSFUSION DESCRIPTION", "bloodTransfusionDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ADVANCE DIRECTIVE", "advanceDirective", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7.1", "ADVANCE DIRECTIVE LOCATION", "advanceDirectiveLocation", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SPECIAL DIET NEEDS", "specialDietNeeds", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8.1", "SPECIAL DIET NEEDS DESCRIPTION", "specialDietNeedsDescription", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUSPECTED VICTIM OF ABUSE/NEGL", "suspectedVictimOfAbuseNegl", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "ORGAN DONOR", "organDonor", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "ALLERGY POINTER", "allergyPointer", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRECAUTIONS", "precautions", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LEVEL OF UNDERSTANDING", "levelOfUnderstanding", "POINTER", "0", "15", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PRECAUTIONS (FLAGS)", "precautionsFlags", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LATEST DNR NOTE", "latestDnrNote", "POINTER", "0", "12", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "WARD", "ward", "POINTER", "0", "13", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ORIENTED", "oriented", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ABLE TO ASSESS EDUCATION", "ableToAssessEducation", "SET_OF_CODES", "10", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "LEARNS BEST BY", "learnsBestBy", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "EDUCATION PREFERRED", "educationPreferred", "STRING", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "READINESS TO LEARN", "readinessToLearn", "POINTER", "10", "5", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "BARRIERS TO LEARNING", "barriersToLearning", "STRING", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "BARRIERS TO LEARNING DESCRIP", "barriersToLearningDescrip", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "KNOWLEDGE OF CURRENT ILLNESS", "knowledgeOfCurrentIllness", "SET_OF_CODES", "10", "7", "", List.of("0:NONE", "1:LIMITED", "2:EXTENSIVE"), false));
    list.add(new FileManDD.FieldSpec("27", "EDUCATIONAL INFO PROVIDED", "educationalInfoProvided", "STRING", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INTERVENTIONS", "interventions", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PROBLEMS", "problems", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PROBLEM COMMENTS", "problemComments", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DISCH TO HOME WO ADD SERVICES", "dischToHomeWoAddServices", "SET_OF_CODES", "30", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "DP GOALS", "dpGoals", "STRING", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.1", "DP GOALS OTHER 1", "dpGoalsOther1", "STRING", "41", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.2", "DP GOALS OTHER 2", "dpGoalsOther2", "STRING", "41", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.3", "DP GOALS OTHER 3", "dpGoalsOther3", "STRING", "41", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "BRADEN SCORE", "bradenScore", "NUMBER", "30", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42.5", "BRADEN SCORE DATE", "bradenScoreDate", "DATE_FM", "30", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "MORSE SCORE", "morseScore", "NUMBER", "30", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.5", "MORSE SCORE DATE", "morseScoreDate", "DATE_FM", "30", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FAMILY SUPPORT INVOLVED IN DP", "familySupportInvolvedInDp", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DP OBSERVATIONS/COMMENTS", "dpObservationsComments", "WORD_PROCESSING", "31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "GENERAL OBSERVATIONS/COMMENTS", "generalObservationsComments", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PROBLEM EVALUATIONS", "problemEvaluations", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "INTERVENTION EVALUATION", "interventionEvaluation", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "BED TO CHAIR", "bedToChair", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70.5", "BED TO CHAIR STAFF", "bedToChairStaff", "NUMBER", "14", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "BED TO STRETCHER", "bedToStretcher", "STRING", "14", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.5", "BED TO STRETCHER STAFF", "bedToStretcherStaff", "NUMBER", "14", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "CHAIR TO STRETCHER", "chairToStretcher", "STRING", "14", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.5", "CHAIR TO STRETCHER STAFF", "chairToStretcherStaff", "NUMBER", "14", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "REPOS IN BED", "reposInBed", "STRING", "14", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73.5", "REPOS IN BED STAFF", "reposInBedStaff", "NUMBER", "14", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "REPOS IN CHAIR", "reposInChair", "STRING", "14", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74.5", "REPOS IN CHAIR STAFF", "reposInChairStaff", "NUMBER", "14", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TRANSFER FROM FLOOR", "transferFromFloor", "STRING", "14", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.5", "TRANSFER FROM FLOOR STAFF", "transferFromFloorStaff", "NUMBER", "14", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "SLING TYPE", "slingType", "POINTER", "14", "13", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "SLING SIZE", "slingSize", "POINTER", "14", "14", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "GEN INFO DONE", "genInfoDone", "SET_OF_CODES", "100", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("102", "RESP DONE", "respDone", "SET_OF_CODES", "100", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("103", "CV DONE", "cvDone", "SET_OF_CODES", "100", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("104", "NEURO DONE", "neuroDone", "SET_OF_CODES", "100", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("105", "GI DONE", "giDone", "SET_OF_CODES", "100", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "GU DONE", "guDone", "SET_OF_CODES", "100", "7", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("107", "MS DONE", "msDone", "SET_OF_CODES", "100", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("108", "SKIN DONE", "skinDone", "SET_OF_CODES", "100", "9", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("109", "PS DONE", "psDone", "SET_OF_CODES", "100", "10", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("110", "MH DONE", "mhDone", "SET_OF_CODES", "100", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("111", "FUNC DONE", "funcDone", "SET_OF_CODES", "100", "12", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "DP DONE", "dpDone", "SET_OF_CODES", "100", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("113", "REL PRACTICES FOR CHAPLAIN", "relPracticesForChaplain", "SET_OF_CODES", "100", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("114", "IMMEDIATE CHAPLAIN VISIT", "immediateChaplainVisit", "SET_OF_CODES", "100", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("114.1", "SHOULD CLERGY BE NOTIFIED", "shouldClergyBeNotified", "SET_OF_CODES", "100", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("115", "RECV INFO ON AD", "recvInfoOnAd", "SET_OF_CODES", "100", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("116", "INITIATE OR CHANGE AD", "initiateOrChangeAd", "SET_OF_CODES", "100", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("117", "TEST FOR MRSA BROCHURE GIVEN", "testForMrsaBrochureGiven", "SET_OF_CODES", "100", "18", "", List.of("1:YES", "0:NO"), false));
  }

  private static void addFields_1927_4_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("117.1", "PATIENT AUTHORIZE NARES", "patientAuthorizeNares", "SET_OF_CODES", "100", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("117.2", "NARES PREFORMED", "naresPreformed", "SET_OF_CODES", "100", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("118", "INFECTION CONTROL ED PROVIDED", "infectionControlEdProvided", "SET_OF_CODES", "100", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("120", "PAIN LOCATION 1", "painLocation1", "STRING", "101", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "PAIN TYPE 1", "painType1", "NUMBER", "101", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "ONSET OF PAIN 1", "onsetOfPain1", "STRING", "101", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "PAIN WORSE 1", "painWorse1", "STRING", "101", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "PAIN BETTER 1", "painBetter1", "STRING", "101", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "AREAS OF LIFE 1", "areasOfLife1", "STRING", "101", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "PAIN GOAL 1", "painGoal1", "NUMBER", "101", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "OTHER PAIN REGION 1", "otherPainRegion1", "WORD_PROCESSING", "127", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "PAIN LOCATION 2", "painLocation2", "STRING", "102", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "PAIN TYPE 2", "painType2", "NUMBER", "102", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "ONSET OF PAIN 2", "onsetOfPain2", "STRING", "102", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "PAIN WORSE 2", "painWorse2", "STRING", "102", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "PAIN BETTER 2", "painBetter2", "STRING", "102", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "AREAS OF LIFE 2", "areasOfLife2", "STRING", "102", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "PAIN GOAL 2", "painGoal2", "NUMBER", "102", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "OTHER PAIN REGION 2", "otherPainRegion2", "WORD_PROCESSING", "137", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "PAIN LOCATION 3", "painLocation3", "STRING", "103", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "PAIN TYPE 3", "painType3", "NUMBER", "103", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "ONSET OF PAIN 3", "onsetOfPain3", "STRING", "103", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "PAIN WORSE 3", "painWorse3", "STRING", "103", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "PAIN BETTER 3", "painBetter3", "STRING", "103", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "AREAS OF LIFE 3", "areasOfLife3", "STRING", "103", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "PAIN GOAL 3", "painGoal3", "NUMBER", "103", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147", "OTHER PAIN REGION 3", "otherPainRegion3", "WORD_PROCESSING", "147", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "PAIN LOCATION 4", "painLocation4", "STRING", "104", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "PAIN TYPE 4", "painType4", "NUMBER", "104", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "ONSET OF PAIN 4", "onsetOfPain4", "STRING", "104", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "PAIN WORSE 4", "painWorse4", "STRING", "104", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "PAIN BETTER 4", "painBetter4", "STRING", "104", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "AREAS OF LIFE 4", "areasOfLife4", "STRING", "104", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "PAIN GOAL 4", "painGoal4", "NUMBER", "104", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "OTHER PAIN REGION 4", "otherPainRegion4", "WORD_PROCESSING", "157", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "PAIN LOCATION 5", "painLocation5", "STRING", "105", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "PAIN TYPE 5", "painType5", "NUMBER", "105", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "ONSET OF PAIN 5", "onsetOfPain5", "STRING", "105", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "PAIN WORSE 5", "painWorse5", "STRING", "105", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "PAIN BETTER 5", "painBetter5", "STRING", "105", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "AREAS OF LIFE 5", "areasOfLife5", "STRING", "105", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "PAIN GOAL 5", "painGoal5", "NUMBER", "105", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "OTHER PAIN REGION 5", "otherPainRegion5", "WORD_PROCESSING", "167", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "ABILITY TO READ", "abilityToRead", "SET_OF_CODES", "170", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("171", "ABILITY TO WRITE", "abilityToWrite", "SET_OF_CODES", "170", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("172", "EDUCATIONAL LEVEL", "educationalLevel", "POINTER", "170", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "PERIPHERAL LINE 1 LOCATION", "peripheralLine1Location", "STRING", "180", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "PERIPHERAL LINE 1 SIZE", "peripheralLine1Size", "SET_OF_CODES", "180", "2", "", List.of("16:16 Gauge", "18:18 Gauge", "20:20 Gauge", "22:22 Gauge", "O:Other"), false));
    list.add(new FileManDD.FieldSpec("182", "PERIPHERAL LINE 1 DATE INS", "peripheralLine1DateIns", "DATE_FM", "180", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183", "PERIPHERAL LINE 2 LOCATION", "peripheralLine2Location", "STRING", "180", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184", "PERIPHERAL LINE 2 SIZE", "peripheralLine2Size", "SET_OF_CODES", "180", "5", "", List.of("16:16 Gauge", "18:18 Gauge", "20:20 Gauge", "22:22 Gauge", "O:Other"), false));
    list.add(new FileManDD.FieldSpec("185", "PERIPHERAL LINE 2 DATE INS", "peripheralLine2DateIns", "DATE_FM", "180", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186", "PERIPHERAL LINE 3 LOCATION", "peripheralLine3Location", "STRING", "180", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "PERIPHERAL LINE 3 SIZE", "peripheralLine3Size", "SET_OF_CODES", "180", "8", "", List.of("16:16 Gauge", "18:18 Gauge", "20:20 Gauge", "22:22 Gauge", "O:Other"), false));
    list.add(new FileManDD.FieldSpec("188", "PERIPHERAL LINE 3 DATE INS", "peripheralLine3DateIns", "DATE_FM", "180", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "CENTRAL LINE 1 TYPE", "centralLine1Type", "STRING", "190", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.5", "CENTRAL LINE 1 LOCATION", "centralLine1Location", "STRING", "190", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191", "CENTRAL LINE 1 DATE INS", "centralLine1DateIns", "DATE_FM", "190", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192", "CENTRAL LINE 1 IMPREG", "centralLine1Impreg", "SET_OF_CODES", "190", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("192.5", "CENTRAL LINE 1 POWER INJ", "centralLine1PowerInj", "SET_OF_CODES", "190", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("193", "CENTRAL LINE 2 TYPE", "centralLine2Type", "STRING", "190", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193.5", "CENTRAL LINE 2 LOCATION", "centralLine2Location", "STRING", "190", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194", "CENTRAL LINE 2 DATE INS", "centralLine2DateIns", "DATE_FM", "190", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195", "CENTRAL LINE 2 IMPREG", "centralLine2Impreg", "SET_OF_CODES", "190", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("195.5", "CENTRAL LINE 2 POWER INJ", "centralLine2PowerInj", "SET_OF_CODES", "190", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("196", "CENTRAL LINE 3 TYPE", "centralLine3Type", "STRING", "191", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196.5", "CENTRAL LINE 3 LOCATION", "centralLine3Location", "STRING", "191", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197", "CENTRAL LINE 3 DATE INS", "centralLine3DateIns", "DATE_FM", "191", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198", "CENTRAL LINE 3 IMPREG", "centralLine3Impreg", "SET_OF_CODES", "191", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("198.5", "CENTRAL LINE 3 POWER INJ", "centralLine3PowerInj", "SET_OF_CODES", "191", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("200", "TRACH TYPE", "trachType", "POINTER", "200", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "OTHER TRACH TYPE", "otherTrachType", "WORD_PROCESSING", "201", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "TRACH SIZE", "trachSize", "WORD_PROCESSING", "202", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "TOBACCO SCREEN", "tobaccoScreen", "POINTER", "200", "11", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "RESP HISTORY", "respHistory", "STRING", "200", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "PRODUCTIVE COUGH", "productiveCough", "SET_OF_CODES", "200", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("206", "CHEST TUBE 1 LOCATION", "chestTube1Location", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206.5", "CHEST TUBE 1 DATE INSERTED", "chestTube1DateInserted", "DATE_FM", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "CHEST TUBE 2 LOCATION", "chestTube2Location", "STRING", "200", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207.5", "CHEST TUBE 2 DATE INSERTED", "chestTube2DateInserted", "DATE_FM", "200", "6", "", List.of(), false));
  }

  private static void addFields_1927_4_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("208", "CHEST TUBE 3 LOCATION", "chestTube3Location", "STRING", "200", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208.5", "CHEST TUBE 3 DATE INSERTED", "chestTube3DateInserted", "DATE_FM", "200", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "CHEST TUBE 4 LOCATION", "chestTube4Location", "STRING", "200", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209.5", "CHEST TUBE 4 DATE INSERTED", "chestTube4DateInserted", "DATE_FM", "200", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "EDEMA-RIGHT ARM", "edemaRightArm", "POINTER", "210", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("210.5", "EDEMA-LEFT ARM", "edemaLeftArm", "POINTER", "210", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "EDEMA-RIGHT HAND", "edemaRightHand", "POINTER", "210", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("211.5", "EDEMA-LEFT HAND", "edemaLeftHand", "POINTER", "210", "4", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "EDEMA-RIGHT LEG", "edemaRightLeg", "POINTER", "210", "5", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.5", "EDEMA-LEFT LEG", "edemaLeftLeg", "POINTER", "210", "6", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "EDEMA-PEDAL RIGHT", "edemaPedalRight", "POINTER", "210", "7", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("213.5", "EDEMA-PEDAL LEFT", "edemaPedalLeft", "POINTER", "210", "8", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "EDEMA-FACIAL", "edemaFacial", "POINTER", "210", "9", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "EDEMA-PERIORBITAL", "edemaPeriorbital", "POINTER", "210", "10", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "EDEMA-SACRAL", "edemaSacral", "POINTER", "210", "11", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("216.1", "EDEMA-RIGHT HIP", "edemaRightHip", "POINTER", "210.1", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("216.2", "EDEMA-LEFT HIP", "edemaLeftHip", "POINTER", "210.1", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "EXTREMITIES", "extremities", "STRING", "210", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217.1", "EXTREMITIES COMMENTS", "extremitiesComments", "WORD_PROCESSING", "217.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "JUGULAR VENEOUS DISTORTION", "jugularVeneousDistortion", "SET_OF_CODES", "210", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("218.1", "HOMAN'S SIGN", "homanSSign", "STRING", "210", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.2", "CARDIAC MONITOR", "cardiacMonitor", "SET_OF_CODES", "210", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("219", "CARDIAC RHYTHMS", "cardiacRhythms", "POINTER", "210", "16", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("219.5", "CV HISTORY", "cvHistory", "STRING", "210", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219.6", "OTHER CV HISTORY", "otherCvHistory", "WORD_PROCESSING", "219.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "AUTONOMIC DYSREFLEXIA", "autonomicDysreflexia", "SET_OF_CODES", "220", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("221", "ORIENTATION (MENTATION)", "orientationMentation", "STRING", "220", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "GLASGOW COMA SCALE SCORE", "glasgowComaScaleScore", "NUMBER", "220", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "MOTOR-RIGHT ARM", "motorRightArm", "POINTER", "220", "4", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("223.1", "MOTOR-LEFT ARM", "motorLeftArm", "POINTER", "220", "5", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("223.2", "MOTOR-RIGHT LEG", "motorRightLeg", "POINTER", "220", "6", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("223.3", "MOTOR-LEFT LEG", "motorLeftLeg", "POINTER", "220", "7", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "PUPIL SIZE", "pupilSize", "POINTER", "220", "8", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("224.1", "RIGHT EYE REACTIVITY", "rightEyeReactivity", "POINTER", "220", "9", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("224.2", "LEFT EYE REACTIVITY", "leftEyeReactivity", "POINTER", "220", "10", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "SPEECH/LANGUAGE", "speechLanguage", "POINTER", "220", "11", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("226", "SENSATIONS", "sensations", "SET_OF_CODES", "220", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("226.5", "PRIOR SENSATIONS", "priorSensations", "WORD_PROCESSING", "226", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "REQ ASSISTIVE COMM DEVICES", "reqAssistiveCommDevices", "SET_OF_CODES", "220", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("227.5", "PRIOR COMMUNICATION DEVICES", "priorCommunicationDevices", "WORD_PROCESSING", "227", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("228", "LENS IMPLANTS", "lensImplants", "SET_OF_CODES", "220", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("229", "NEURO HISTORY", "neuroHistory", "STRING", "220", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "INDWELLING CATHETER SIZE", "indwellingCatheterSize", "STRING", "230", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230.5", "INDWELLING CATHETER DATE INS", "indwellingCatheterDateIns", "DATE_FM", "230", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "ABNORMAL DISCHARGE", "abnormalDischarge", "POINTER", "230", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "PRIOR PREGNANCY", "priorPregnancy", "STRING", "230", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "GU HISTORY", "guHistory", "STRING", "230", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "ATTITUDE", "attitude", "POINTER", "240", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("240.5", "BEHAVIOR", "behavior", "POINTER", "240", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "VERBAL ABUSE", "verbalAbuse", "SET_OF_CODES", "240", "3", "", List.of("1:YES", "0:NO", "2:DECLINES TO ANSWER"), false));
    list.add(new FileManDD.FieldSpec("241.1", "PHYSICAL ABUSE", "physicalAbuse", "SET_OF_CODES", "240", "4", "", List.of("1:YES", "0:NO", "2:DECLINES TO ANSWER"), false));
    list.add(new FileManDD.FieldSpec("241.2", "FINANCIAL ABUSE", "financialAbuse", "SET_OF_CODES", "240", "5", "", List.of("1:YES", "0:NO", "2:DECLINES TO ANSWER"), false));
    list.add(new FileManDD.FieldSpec("241.3", "RAPE OR SEXUAL ABUSE", "rapeOrSexualAbuse", "SET_OF_CODES", "240", "6", "", List.of("1:YES", "0:NO", "2:DECLINES TO ANSWER"), false));
    list.add(new FileManDD.FieldSpec("241.4", "NEGLECT", "neglect", "SET_OF_CODES", "240", "7", "", List.of("1:YES", "0:NO", "2:DECLINES TO ANSWER"), false));
    list.add(new FileManDD.FieldSpec("241.5", "NA VERBAL ABUSE", "naVerbalAbuse", "SET_OF_CODES", "241", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("241.6", "NA PHYSICAL ABUSE", "naPhysicalAbuse", "SET_OF_CODES", "241", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("241.7", "NA NEGLECT", "naNeglect", "SET_OF_CODES", "241", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("241.8", "NA HOUSEHOLD VICTIMS", "naHouseholdVictims", "SET_OF_CODES", "241", "14", "", List.of("1:YES", "0:NO", "2:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("242", "THOUGHTS OF HARMING YOURSELF", "thoughtsOfHarmingYourself", "POINTER", "240", "8", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.1", "PLAN", "plan", "POINTER", "240", "9", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.11", "PLAN DESCRIPTION", "planDescription", "WORD_PROCESSING", "242.11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.2", "MEANS AVAILABLE", "meansAvailable", "POINTER", "240", "10", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.21", "MEANS DESCRIPTION", "meansDescription", "WORD_PROCESSING", "242.21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.3", "REHEARSED OR PRACTICED", "rehearsedOrPracticed", "POINTER", "240", "11", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.4", "HEARD VOICES", "heardVoices", "POINTER", "240", "12", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.5", "TRIED TO HURT YOURSELF", "triedToHurtYourself", "POINTER", "240", "13", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("242.6", "FEELING HOPELESS", "feelingHopeless", "POINTER", "240", "14", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "HAS GUARDIAN", "hasGuardian", "SET_OF_CODES", "241", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.01", "GUARDIAN NAME", "guardianName2", "WORD_PROCESSING", "243.01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243.1", "LEGALLY COMMITTED", "legallyCommitted", "SET_OF_CODES", "241", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.2", "DANGER TO THEMSELF", "dangerToThemself", "SET_OF_CODES", "241", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.3", "ON LEGAL OBSERVATION", "onLegalObservation", "SET_OF_CODES", "241", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.4", "LACKS COGNITIVE ABILITY", "lacksCognitiveAbility", "SET_OF_CODES", "241", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.5", "HISTORY OF ESCAPE", "historyOfEscape", "SET_OF_CODES", "241", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("243.51", "HISTORY OF ESCAPE FROM WHERE", "historyOfEscapeFromWhere", "WORD_PROCESSING", "243.51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "ALCOHOL USE", "alcoholUse", "POINTER", "241", "7", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "USE RECREATIONAL DRUGS", "useRecreationalDrugs", "POINTER", "241", "8", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "MEDICAL MARIJUANA CARD", "medicalMarijuanaCard", "SET_OF_CODES", "241", "9", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("247", "CONTRABAND", "contraband", "SET_OF_CODES", "241", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("248", "PSYCHOSOCIAL HISTORY", "psychosocialHistory", "STRING", "240", "15", "", List.of(), false));
  }

  private static void addFields_1927_4_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("250", "WHAT MAKES PATIENT UPSET", "whatMakesPatientUpset", "STRING", "250", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250.01", "OTHER MAKES PATIENT UPSET", "otherMakesPatientUpset", "WORD_PROCESSING", "250.01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250.1", "HOW ACT WHEN LOSE CONTROL", "howActWhenLoseControl", "STRING", "250", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250.11", "OTHER LOSE CONTROL", "otherLoseControl", "WORD_PROCESSING", "250.11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250.2", "PATIENT CALM THEMSELF", "patientCalmThemself", "STRING", "250", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250.21", "OTHER CALM THEMSELVES", "otherCalmThemselves", "WORD_PROCESSING", "250.21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "MOOD", "mood", "STRING", "251", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251.01", "OTHER MOOD", "otherMood", "WORD_PROCESSING", "251.01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251.1", "AFFECT", "affect", "STRING", "251", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251.11", "OTHER AFFECT", "otherAffect", "WORD_PROCESSING", "251.11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251.2", "BEHAVIOR", "behavior2", "STRING", "251", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251.21", "OTHER BEHAVIOR", "otherBehavior", "WORD_PROCESSING", "251.21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "BEHAVIORAL HEALTH ADVANCED DIR", "behavioralHealthAdvancedDir", "STRING", "251", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "NOTIFY IF PLACED IN RESTRAINTS", "notifyIfPlacedInRestraints", "SET_OF_CODES", "250", "4", "", List.of("1:YES", "0:NO", "2:Patient declines to answer", "3:Patient unable to answer"), false));
    list.add(new FileManDD.FieldSpec("253.1", "WHO TO NOTIFY IF PLACED IN RES", "whoToNotifyIfPlacedInRes", "WORD_PROCESSING", "253.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "MH HISTORY", "mhHistory", "STRING", "254", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254.1", "OTHER MH HISTORY", "otherMhHistory", "WORD_PROCESSING", "254.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "SO ANGRY TO LOSE CONTROL", "soAngryToLoseControl", "POINTER", "254", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "CALM THEMSELF", "calmThemself", "POINTER", "254", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "LEVEL OF ASSISTANCE", "levelOfAssistance", "POINTER", "260", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "LEVEL OF COOPERATION", "levelOfCooperation", "POINTER", "260", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "WEIGHT BEARING CAPABILITY", "weightBearingCapability", "POINTER", "260", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "BILATERAL UPPER EXT STRENGTH", "bilateralUpperExtStrength", "SET_OF_CODES", "260", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("264", "APPLIC COND TO AFFECT TRANSFER", "applicCondToAffectTransfer", "STRING", "260", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "KATZ SCORE", "katzScore", "NUMBER", "260", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "DECREASE IN INDEPENDENCE", "decreaseInIndependence", "POINTER", "260", "7", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("267", "ASSIST PATIENT WITH", "assistPatientWith", "STRING", "260", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "BOWEL PATTERN", "bowelPattern", "POINTER", "270", "1", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "GI DEVICE TYPES", "giDeviceTypes", "STRING", "270", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272", "SPECIAL FOOD PREFERENCES", "specialFoodPreferences", "SET_OF_CODES", "270", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("273", "NUTRITION DESCRIPTION", "nutritionDescription", "POINTER", "270", "4", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "APPETITE", "appetite", "STRING", "270", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "DYSPHAGIA SCREEN", "dysphagiaScreen", "POINTER", "270", "6", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("275.1", "TBI", "tbi", "SET_OF_CODES", "270", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("275.2", "MODIFIED TEXTURE DIET", "modifiedTextureDiet", "SET_OF_CODES", "270", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("275.3", "UNABLE TO FOLLOW COMMANDS", "unableToFollowCommands", "SET_OF_CODES", "270", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("275.4", "WET GURGLY VOICE", "wetGurglyVoice", "SET_OF_CODES", "270", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("275.5", "DROOLING WHILE AWAKE", "droolingWhileAwake", "SET_OF_CODES", "270", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("275.6", "TONGUE DEVIATION FROM MIDLINE", "tongueDeviationFromMidline", "SET_OF_CODES", "270", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("276", "UNINTENTIONAL WEIGHT LOSS/GAIN", "unintentionalWeightLossGain", "SET_OF_CODES", "270", "13", "", List.of("1:YES", "0:NO", "2:Unknown"), false));
    list.add(new FileManDD.FieldSpec("277", "GI HISTORY", "giHistory", "STRING", "270", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("277.1", "GI OTHER HISTORY", "giOtherHistory", "WORD_PROCESSING", "277.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "ABDOMINAL ASSESSMENT", "abdominalAssessment", "STRING", "271", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278.1", "OTHER ABDOMINAL ASSESSMENT", "otherAbdominalAssessment", "WORD_PROCESSING", "278.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "MUSC HISTORY", "muscHistory", "STRING", "280", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280.1", "OTHER MUSC HISTORY", "otherMuscHistory", "WORD_PROCESSING", "280.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "RANGE OF MOTION", "rangeOfMotion", "STRING", "280", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "SKIN HISTORY", "skinHistory", "STRING", "290", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "SKIN RISK FACTORS", "skinRiskFactors", "STRING", "290", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "SKIN PATIENT ED PROVIDED", "skinPatientEdProvided", "STRING", "290", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("293", "SKIN BREAKDOWN FACTORS", "skinBreakdownFactors", "STRING", "290", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "RESPIRATORY PATTERN", "respiratoryPattern", "STRING", "300", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "WORK OF BREATHING", "workOfBreathing", "STRING", "300", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "CRACKELS/RALES", "crackelsRales", "STRING", "300", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302.1", "DIMINISHED/DECRASED", "diminishedDecrased", "STRING", "300", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302.2", "RHONCHI", "rhonchi", "STRING", "300", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "SPUTUM AMOUNT", "sputumAmount", "POINTER", "300", "6", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("303.1", "SPUTUM COLOR", "sputumColor", "STRING", "300", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303.2", "SPUTUM CONSISTENCY", "sputumConsistency", "STRING", "300", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "CHAPLAIN CONSULT SENT", "chaplainConsultSent", "SET_OF_CODES", "304", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("304.1", "DP CONSULT SENT", "dpConsultSent", "SET_OF_CODES", "304", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("304.2", "NUTRITION CONSULT SENT", "nutritionConsultSent", "SET_OF_CODES", "304", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("304.3", "SPEECH CONSULT SENT", "speechConsultSent", "SET_OF_CODES", "304", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("304.4", "SOCIAL WORK CONSULT SENT", "socialWorkConsultSent", "SET_OF_CODES", "304", "5", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(304);
    addFields_1927_4_0(list);
    addFields_1927_4_1(list);
    addFields_1927_4_2(list);
    addFields_1927_4_3(list);
    return new FileManDD.FileSchema("1927.4", "NUPA CARE PLANS", "^NUPA(1927.4,", List.copyOf(list));
  }

  private static void addFields_1927_401_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE PLAN", "carePlan", "POINTER", "0", "1", "1927.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "POINTER", "0", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STAGE", "stage", "POINTER", "0", "3", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "POINTER", "0", "4", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "POINTER", "0", "5", "1927.4011", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SIZE", "size", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HEALED", "healed", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_401() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_1927_401_0(list);
    return new FileManDD.FileSchema("1927.401", "NUPA CARE PLAN PRESSURE ULCERS", "^NUPA(1927.401,", List.copyOf(list));
  }

  private static void addFields_1927_4011_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_4011() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1927_4011_0(list);
    return new FileManDD.FileSchema("1927.4011", "NUPA CARE PLAN SKIN ALT TYPES", "^NUPA(1927.4011,", List.copyOf(list));
  }

  private static void addFields_1927_402_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE PLAN", "carePlan", "POINTER", "0", "1", "1927.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "POINTER", "0", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OTHER LOCATION", "otherLocation", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME INSERTED", "dateTimeInserted", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SIZE", "size", "POINTER", "0", "4", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "OTHER SIZE", "otherSize", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IV DISCONTINUE DATE/TIME", "ivDiscontinueDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DRESSING CHANGE DATE/TIME", "dressingChangeDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TUBING CHANGE DATE/TIME", "tubingChangeDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TYPE", "type", "SET_OF_CODES", "3", "1", "", List.of("C:CENTRAL", "P:PERIPHERAL", "D:DIALYSIS"), false));
    list.add(new FileManDD.FieldSpec("11", "LINE TYPE", "lineType", "POINTER", "3", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "IMPREGNATED WITH ANTISEPTIC", "impregnatedWithAntiseptic", "SET_OF_CODES", "3", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "POWER INJECTABLE", "powerInjectable", "SET_OF_CODES", "3", "4", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_402() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_1927_402_0(list);
    return new FileManDD.FileSchema("1927.402", "NUPA CARE PLAN IVS", "^NUPA(1927.402,", List.copyOf(list));
  }

  private static void addFields_1927_403_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE PLAN", "carePlan", "POINTER", "0", "1", "1927.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DEVICE TYPE", "deviceType", "POINTER", "0", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME INSERTED", "dateTimeInserted", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME REMOVED", "dateTimeRemoved", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("GI:GI", "GU:GU"), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_403() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_1927_403_0(list);
    return new FileManDD.FileSchema("1927.403", "NUPA CARE PLAN GI/GU DEVICES", "^NUPA(1927.403,", List.copyOf(list));
  }

  private static void addFields_1927_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COMPONENT", "component", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_1927_41_0(list);
    return new FileManDD.FileSchema("1927.41", "NUPA COMPONENT ITEMS", "^NUPA(1927.41,", List.copyOf(list));
  }

  private static void addFields_1927_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE PLAN", "carePlan", "POINTER", "0", "1", "1927.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FIELD NUMBER", "fieldNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME OF CHANGE", "dateTimeOfChange", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OLD DATA", "oldData", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NEW DATA", "newData", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_1927_5_0(list);
    return new FileManDD.FileSchema("1927.5", "NUPA CARE PLAN TEXT CHANGE LOG", "^NUPA(1927.5,", List.copyOf(list));
  }

  private static void addFields_1927_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CARE PLAN", "carePlan", "POINTER", "0", "1", "1927.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISCHARGE PLANNING ISSUE", "dischargePlanningIssue", "POINTER", "0", "2", "1927.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER ENTERING", "userEntering", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_1927_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_1927_6_0(list);
    return new FileManDD.FileSchema("1927.6", "NUPA DISCHARGE PLANNING GOAL COMMENTS", "^NUPA(1927.6,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(1927.24) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String problem,
      Double displayOrder,
      String active,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "1927.24",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (problem != null && !problem.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, problem);
      if (displayOrder != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(displayOrder));
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, active);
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
      return new State(id, "NUPA", 573, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("nupa-573-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("nupa-573-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("nupa-573-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public NUPA573Entity(EventSourcedEntityContext context) {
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

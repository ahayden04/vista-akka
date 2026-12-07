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
 *   Prefix: PRCN | Name: EQUIPMENT/TURN-IN REQUIEST | ^DIC(9.4) IEN: 508 | Wave: 3
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 122 total ^DD fields) | Primary File: #413.5 (^PRCN(413.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 61
 */
@Component(id = "vista-prcn-508")
public class PRCN508Entity extends EventSourcedEntity<PRCN508Entity.State, PRCN508Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("413:^PRCN(413,", "413.1:^PRCN(413.1,", "413.2:^PRCN(413.2,", "413.3:^PRCN(413.3,", "413.4:^PRCN(413.4,", "413.5:^PRCN(413.5,", "413.7:^PRCN(413.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "413.5";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 122;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("413", buildSchema_413());
    map.put("413.1", buildSchema_413_1());
    map.put("413.2", buildSchema_413_2());
    map.put("413.3", buildSchema_413_3());
    map.put("413.4", buildSchema_413_4());
    map.put("413.5", buildSchema_413_5());
    map.put("413.7", buildSchema_413_7());
    return Map.copyOf(map);
  }

  private static void addFields_413_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUESTOR", "requestor", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REQUESTING SERVICE", "requestingService", "POINTER", "0", "3", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REQUEST DATE/TIME", "requestDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATION NUMBER", "stationNumber", "POINTER", "0", "5", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "CMR", "cmr", "POINTER", "0", "16", "6914.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CMR RESPONSIBLE OFFICIAL", "cmrResponsibleOfficial", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEST STATUS", "requestStatus", "POINTER", "0", "7", "413.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATUS DATE", "statusDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "9", "", List.of("A:ADDITIONAL", "R:REPLACEMENT", "I:INITIAL"), true));
    list.add(new FileManDD.FieldSpec("9", "PROJECT NUMBER", "projectNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "PROJECT MANAGER", "projectManager", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TURN-IN REQUEST", "turnInRequest", "POINTER", "0", "11", "413.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REQUESTOR PHONE", "requestorPhone", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DATE REQUIRED BY", "dateRequiredBy", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "SORT", "sort", "POINTER", "0", "14", "410.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CLASSIFICATION", "classification", "POINTER", "0", "15", "410.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LINE ITEM NUMBER", "lineItemNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CHANGE IN PERSONNEL", "changeInPersonnel", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("17", "JCAHO,CAP,SAFETY DEFICIENCY", "jcahoCapSafetyDeficiency", "SET_OF_CODES", "2", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("18", "CHANGE IN RECURRING COSTS", "changeInRecurringCosts", "SET_OF_CODES", "2", "3", "", List.of("I:INCREASE", "D:DECREASE", "N:NO CHANGE"), true));
    list.add(new FileManDD.FieldSpec("19", "SUFFICIENT FUNDS BUDGETED?", "sufficientFundsBudgeted", "SET_OF_CODES", "2", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("20", "ANNUAL RECURRING SUPPLY COST", "annualRecurringSupplyCost", "NUMBER", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "TRAINING NEEDED?", "trainingNeeded", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("22", "EST. TRAINING COST", "estTrainingCost", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "MAINT. CONTRACT RECOMMENDED", "maintContractRecommended", "SET_OF_CODES", "2", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("24", "MAINT. CONTRACT COST", "maintContractCost", "NUMBER", "2", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "SPACE AVAILABLE?", "spaceAvailable", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("26", "LOCATION", "location", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.5", "SPACE FILE PTR.", "spaceFilePtr", "POINTER", "2", "19", "6928", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "INSTALLATION NEEDED?", "installationNeeded", "SET_OF_CODES", "2", "12", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("28", "UTILITIES REQUIRED", "utilitiesRequired", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "OTHER UTILITIES", "otherUtilities", "STRING", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SERVICE CONTACT", "serviceContact", "POINTER", "2", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SERVICE CONTACT PHONE", "serviceContactPhone", "STRING", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CMR OFFICIAL APPROVAL", "cmrOfficialApproval", "SET_OF_CODES", "2", "16", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("33", "CHIEF SUPPLY APPROVAL", "chiefSupplyApproval", "SET_OF_CODES", "8", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "CMR PRIORITY", "cmrPriority", "NUMBER", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "NX EQUIPMENT?", "nxEquipment", "SET_OF_CODES", "4", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("36", "CONTROLLED ITEM?", "controlledItem", "SET_OF_CODES", "4", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("37", "SHORT DESCRIPTION", "shortDescription", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "CONCURRENCE NEEDED?", "concurrenceNeeded", "SET_OF_CODES", "4", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("46", "CONCURRING OFFICIALS", "concurringOfficials", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "EQUIPMENT COMMITTEE STATUS", "equipmentCommitteeStatus", "SET_OF_CODES", "6", "1", "", List.of("DD:Disapproved", "DF:Deferred", "AP:Approved-Pending Funds", "AF:Approved-Funded"), false));
    list.add(new FileManDD.FieldSpec("48", "EQUIP. COMMITTEE STATUS DATE", "equipCommitteeStatusDate", "DATE_FM", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "EQUIPMENT COMMITTEE RANKING", "equipmentCommitteeRanking", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "2237 NUMBER", "f50_2237Number", "POINTER", "6", "4", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "ENG. MAINTENANCE TRAINING", "engMaintenanceTraining", "SET_OF_CODES", "7", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("53", "ENG. TRAINING TUITION", "engTrainingTuition", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ENG. TRAINING TRAVEL COST", "engTrainingTravelCost", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ENG. TRAINING VENDOR", "engTrainingVendor", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.5", "ENG TRAIN VENDOR PTR", "engTrainVendorPtr", "POINTER", "7", "16", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "ENG. TRAINING LOCATION", "engTrainingLocation", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "CONSTRUCTION/RENOVATION", "constructionRenovation", "SET_OF_CODES", "7", "6", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("58", "PROJECT NEEDED?", "projectNeeded", "SET_OF_CODES", "7", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "ENG. PROJECT #", "engProject", "STRING", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CONSTRUCTION/RENOVATION COST", "constructionRenovationCost", "NUMBER", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CONSTRUCTION/RENOVATION TIME", "constructionRenovationTime", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SPECIAL INSTALLATION", "specialInstallation", "SET_OF_CODES", "7", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("63", "SPECIAL INSTALLATION COST", "specialInstallationCost", "NUMBER", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ADDITIONAL TEST EQUIP.", "additionalTestEquip", "SET_OF_CODES", "7", "13", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("65", "ADDITIONAL TEST EQUIP. COST", "additionalTestEquipCost", "NUMBER", "7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "MAINTENANCE IMPACT COST", "maintenanceImpactCost", "NUMBER", "7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "ENGINEERING CONTACT", "engineeringContact", "POINTER", "8", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "ENGINEERING CONTACT PHONE", "engineeringContactPhone", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "TOTAL ENGINEERING EST. COST", "totalEngineeringEstCost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "ENG. MAINTENANCE CONTRACT", "engMaintenanceContract", "SET_OF_CODES", "8", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "ENG. MAINT. CONTRACT TYPE", "engMaintContractType", "SET_OF_CODES", "8", "2", "", List.of("1:Full Maintenance", "2:PM", "3:Parts Only", "4:Screening Contract", "5:Other"), false));
    list.add(new FileManDD.FieldSpec("72", "ENG. MAINT. OTHER CONTRACT", "engMaintOtherContract", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "SETS MAINTENANCE MANUALS", "setsMaintenanceManuals", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "CMR OFFICIAL FINAL APPROVAL", "cmrOfficialFinalApproval", "SET_OF_CODES", "2", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "RESUBMIT STATUS", "resubmitStatus", "POINTER", "8", "9", "413.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CHANGE IN PERSONNEL EXPLAIN", "changeInPersonnelExplain", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "DEFICIENCY EXPLANATION", "deficiencyExplanation", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "CHANGE RECUR COST EXPLAIN", "changeRecurCostExplain", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "TRAINING EXPLANATION", "trainingExplanation", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "MAINT. CONTRACT JUSTIFICATION", "maintContractJustification", "WORD_PROCESSING", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "CMR APPROVAL EXPLANATION", "cmrApprovalExplanation", "WORD_PROCESSING", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "CONSTRUCT/RENOV DESCRIPTION", "constructRenovDescription", "WORD_PROCESSING", "27", "0", "", List.of(), false));
  }

  private static void addFields_413_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("118", "SPECIAL INSTALL DESCRIPTION", "specialInstallDescription", "WORD_PROCESSING", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "ADDITIONAL TEST EQUIP EXPLAIN", "additionalTestEquipExplain", "WORD_PROCESSING", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "ENG. REMARKS", "engRemarks", "WORD_PROCESSING", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "NX EQUIP EXPLANATION", "nxEquipExplanation", "WORD_PROCESSING", "31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "ESTIMATED SAVINGS", "estimatedSavings", "WORD_PROCESSING", "33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "ADDITIONAL EQUIPMENT", "additionalEquipment", "WORD_PROCESSING", "34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "REPLACEMENT EQUIPMENT", "replacementEquipment", "WORD_PROCESSING", "35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "JUSTIFICATION", "justification", "WORD_PROCESSING", "36", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "REASON CANCELLED", "reasonCancelled", "WORD_PROCESSING", "37", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "EQUIP COMM EXPLANATION", "equipCommExplanation", "WORD_PROCESSING", "38", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "CHIEF SUPPLY EXPLANATION", "chiefSupplyExplanation", "WORD_PROCESSING", "39", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(91);
    addFields_413_0(list);
    addFields_413_1(list);
    return new FileManDD.FileSchema("413", "EQUIPMENT REQUEST", "^PRCN(413,", List.copyOf(list));
  }

  private static void addFields_413_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION CODE", "transactionCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUESTOR", "requestor", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "REQUESTOR PHONE #", "requestorPhone", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REQUESTING SERVICE", "requestingService", "POINTER", "0", "3", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REQUEST DATE/TIME", "requestDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATION NUMBER", "stationNumber", "POINTER", "0", "5", "411", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CMR RESPONSIBLE OFFICIAL", "cmrResponsibleOfficial", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEST STATUS", "requestStatus", "POINTER", "0", "7", "413.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATUS DATE", "statusDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EQUIP REQUEST", "equipRequest", "POINTER", "0", "9", "413", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CMR OFFICIAL APPROVAL", "cmrOfficialApproval", "SET_OF_CODES", "0", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("11", "CMR OFFICIAL EXPLANATION", "cmrOfficialExplanation", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "UTILITY DISCONNECT?", "utilityDisconnect", "SET_OF_CODES", "0", "12", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("13", "ENGINEER. WORK ORDER", "engineerWorkOrder", "POINTER", "0", "13", "6920", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CMR", "cmr", "POINTER", "0", "16", "6914.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "WAREHOUSE OFFICIAL", "warehouseOfficial", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "TURN-IN LINE ITEM", "turnInLineItem", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_413_1_0(list);
    return new FileManDD.FileSchema("413.1", "TURN-IN REQUEST", "^PRCN(413.1,", List.copyOf(list));
  }

  private static void addFields_413_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MEMBER NAME", "memberName", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEMBER TYPE", "memberType", "SET_OF_CODES", "0", "2", "", List.of("C:CHAIRPERSON", "M:MEMBER"), true));
    list.add(new FileManDD.FieldSpec("2", "SIGNATURE REQUIRED", "signatureRequired", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("3", "SCHEDULED MEETINGS", "scheduledMeetings", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_413_2_0(list);
    return new FileManDD.FileSchema("413.2", "EQUIPMENT COMMITTEE", "^PRCN(413.2,", List.copyOf(list));
  }

  private static void addFields_413_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TITLE", "title", "POINTER", "0", "2", "3.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_413_3_0(list);
    return new FileManDD.FileSchema("413.3", "CONCURRING OFFICIALS", "^PRCN(413.3,", List.copyOf(list));
  }

  private static void addFields_413_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_413_4_0(list);
    return new FileManDD.FileSchema("413.4", "SPECIAL HANDLING CODES", "^PRCN(413.4,", List.copyOf(list));
  }

  private static void addFields_413_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MODULE", "module", "SET_OF_CODES", "0", "2", "", List.of("E:EQUIPMENT REQUEST", "T:TURN-IN", "B:BOTH"), false));
  }

  private static FileManDD.FileSchema buildSchema_413_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_413_5_0(list);
    return new FileManDD.FileSchema("413.5", "NX STATUS", "^PRCN(413.5,", List.copyOf(list));
  }

  private static void addFields_413_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST NUMBER USED", "lastNumberUsed", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_413_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_413_7_0(list);
    return new FileManDD.FileSchema("413.7", "COUNTER", "^PRCN(413.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(413.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String status,
      String module,
      Double number,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "413.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, status);
      if (module != null && !module.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, module);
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
      return new State(id, "PRCN", 508, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("prcn-508-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("prcn-508-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("prcn-508-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PRCN508Entity(EventSourcedEntityContext context) {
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

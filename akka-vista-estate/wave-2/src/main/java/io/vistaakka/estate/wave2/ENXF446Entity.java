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
 *   Prefix: ENXF | Name: ENXF | ^DIC(9.4) IEN: 446 | Wave: 2
 *   Owned FileMan Files: 8 (8 with live ^DD schemas, 470 total ^DD fields) | Primary File: #7336.6 (^OFM(7336.6,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-enxf-446")
public class ENXF446Entity extends EventSourcedEntity<ENXF446Entity.State, ENXF446Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6910:^DIC(6910,", "6910.3:^ENG(6910.3,", "6925:^ENG(\"PROJ\",", "6925.2:^ENG(6925.2,", "6925.3:^ENG(6925.3,", "7336.6:^OFM(7336.6,", "7336.8:^OFM(7336.8,", "7336.9:^OFM(7336.9,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "7336.6";
  public static final int DD_FILES_TYPED = 8;
  public static final int DD_FIELDS_TYPED = 470;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6910", buildSchema_6910());
    map.put("6910.3", buildSchema_6910_3());
    map.put("6925", buildSchema_6925());
    map.put("6925.2", buildSchema_6925_2());
    map.put("6925.3", buildSchema_6925_3());
    map.put("7336.6", buildSchema_7336_6());
    map.put("7336.8", buildSchema_7336_8());
    map.put("7336.9", buildSchema_7336_9());
    return Map.copyOf(map);
  }

  private static void addFields_6910_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION NAME", "stationName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF 2237 FORM", "typeOf2237Form", "SET_OF_CODES", "0", "3", "", List.of("O:OLD SINGLE SHEET FORM (8 X 10 1/2)", "N:NEW SINGLE SHEET FORM (8 1/2 X 11)", "P:PIN-FEED FORM (8 1/2 X 11)", "M:MADE-TO-ORDER PIN-FEED FORM (8 X 11)"), false));
    list.add(new FileManDD.FieldSpec("3", "PM HOURLY LABOR COST", "pmHourlyLaborCost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DELETE PM WORK ORDERS?", "deletePmWorkOrders", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "TEMPORARY WORK ORDER SECTION", "temporaryWorkOrderSection", "POINTER", "0", "6", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "INCOMING INSPECTION SECTION", "incomingInspectionSection", "POINTER", "0", "13", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REGION", "region", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EQPT CAT ON BAR CODE LABEL?", "eqptCatOnBarCodeLabel", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "EQPT LABEL PRINT FIELD", "eqptLabelPrintField", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "COMP LIST PRINT FIELD", "compListPrintField", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SPACE FUNCT ON LOCATION LABEL?", "spaceFunctOnLocationLabel", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "MULTI-DIVISION (Y/N)", "multiDivisionYN", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "ALTERNATE STATION NUMBER", "alternateStationNumber", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VISN", "visn", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NETWORK", "network", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "EQUIPMENT TURN-IN SECTION", "equipmentTurnInSection", "POINTER", "20", "1", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "WORK ORDER MESSAGE TEXT", "workOrderMessageText", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PROJECT PLANNING ROLLUP DOMAIN", "projectPlanningRollupDomain", "POINTER", "9", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROJECT TRACKING ROLLUP DOMAIN", "projectTrackingRollupDomain", "POINTER", "9", "2", "4.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6910() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_6910_0(list);
    return new FileManDD.FileSchema("6910", "ENG INIT PARAMETERS", "^DIC(6910,", List.copyOf(list));
  }

  private static void addFields_6910_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_6910_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_6910_3_0(list);
    return new FileManDD.FileSchema("6910.3", "DIVISION", "^ENG(6910.3,", List.copyOf(list));
  }

  private static void addFields_6925_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROJECT NUMBER", "projectNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "FMS #", "fms", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "REPORTING PERIOD (Month/Year)", "reportingPeriodMonthYear", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROJECT TITLE", "projectTitle", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "MONTHLY UPDATES", "monthlyUpdates", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "MEDICAL CENTER", "medicalCenter", "POINTER", "0", "4", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.45", "FUNDING YEAR  - A/E", "fundingYearAE", "NUMBER", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "FUNDING YEAR - CONST", "fundingYearConst", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.6", "*APPROVAL LEVEL", "approvalLevel", "SET_OF_CODES", "0", "8", "", List.of("CA:CASCA", "RD:RDAP", "CO:COAP", "OT:OTHER"), false));
    list.add(new FileManDD.FieldSpec("4", "APPROVED CONSTRUCTION", "approvedConstruction", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "APPROVED A/E FUNDING", "approvedAEFunding", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "TOTAL FUNDS APPROVED", "totalFundsApproved", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "POINTER", "1", "3", "6925.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DESIGN METHOD", "designMethod", "SET_OF_CODES", "1", "4", "", List.of("1:A/E", "2:SBA 8(a)", "3:VAMC"), false));
    list.add(new FileManDD.FieldSpec("8", "CONSTR. METHOD", "constrMethod", "SET_OF_CODES", "1", "5", "", List.of("1:CONTRACT", "2:P&H", "3:STATION LABOR", "4:SBA 8(a)", "5:DESIGN/BUILD", "6:LEASE"), false));
    list.add(new FileManDD.FieldSpec("8.5", "GROSS SQUARE FEET", "grossSquareFeet", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "% SCHEMATICS COMPLETE", "schematicsComplete", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "% CONST DOCS. COMPL", "constDocsCompl", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "% CONSTRUCTION COMPLETE", "constructionComplete", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "% DESIGN DEV. COMPL", "designDevCompl", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "% DESIGN PROGRAM COMPL", "designProgramCompl", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OLD REPORTING PERIOD", "oldReportingPeriod", "DATE_FM", "60", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.1", "OLD PROJECT TITLE", "oldProjectTitle", "STRING", "60", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.2", "OLD MONTHLY UPDATE", "oldMonthlyUpdate", "SET_OF_CODES", "60", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15.3", "OLD MEDICAL CENTER", "oldMedicalCenter", "POINTER", "60", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.4", "OLD FUNDING YEAR (A/E)", "oldFundingYearAE", "NUMBER", "64", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "OLD FUNDING YEAR CONST.", "oldFundingYearConst", "NUMBER", "60", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.6", "OLD APPROVED CONST. FUNDING", "oldApprovedConstFunding", "NUMBER", "60", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.7", "OLD APPROVED A/E FUNDING", "oldApprovedAEFunding", "NUMBER", "64", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.8", "OLD STATUS", "oldStatus", "POINTER", "60", "13", "6925.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.9", "OLD DESIGN METHOD", "oldDesignMethod", "SET_OF_CODES", "60", "14", "", List.of("1:A/E", "2:SBA 8(a)", "3:VAMC"), false));
    list.add(new FileManDD.FieldSpec("16", "OLD CONSTRUCTION METHOD", "oldConstructionMethod", "SET_OF_CODES", "60", "15", "", List.of("1:CONTRACT", "2:P&H", "3:STATION LABOR", "4:SBA 8(a)", "5:DESIGN/BUILD", "6:LEASE"), false));
    list.add(new FileManDD.FieldSpec("16.1", "OLD GROSS SQUARE FEET", "oldGrossSquareFeet", "NUMBER", "60", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.2", "OLD % SCHEMATICS COMPLETE", "oldSchematicsComplete", "NUMBER", "60", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "OLD % CD COMPLETE", "oldCdComplete", "NUMBER", "60", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.4", "OLD % CONSTRUCTION COMPLETE", "oldConstructionComplete", "NUMBER", "60", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "OLD % DD COMPLETE", "oldDdComplete", "NUMBER", "60", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.6", "OLD % DESIGN PROGRAM COMPLETE", "oldDesignProgramComplete", "NUMBER", "60", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DESIGN PROGRAM START (PLANNED)", "designProgramStartPlanned", "DATE_FM", "50", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "DESIGN PROGRAM COMP. (PLANNED)", "designProgramCompPlanned", "DATE_FM", "50", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.3", "ADVERTISE FOR A/E (PLANNED)", "advertiseForAEPlanned", "DATE_FM", "50", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.4", "SELECT A/E (PLANNED)", "selectAEPlanned", "DATE_FM", "50", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "A/E AWARD (PLANNED)", "aEAwardPlanned", "DATE_FM", "50", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "START SCHEMATICS (PLANNED)", "startSchematicsPlanned", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "COMPLETE SCHEMATICS (PLANNED)", "completeSchematicsPlanned", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "START DESIGN DEV. (PLANNED)", "startDesignDevPlanned", "DATE_FM", "50", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.6", "COMPL. DESIGN DEV. (PLANNED)", "complDesignDevPlanned", "DATE_FM", "50", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "START/AWARD CD (PLANNED)", "startAwardCdPlanned", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "COMPL. CONST. DOCS. (PLANNED)", "complConstDocsPlanned", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.4", "START L/T REVIEW (PLANNED)", "startLTReviewPlanned", "DATE_FM", "56", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.6", "START AUDIT REVIEW (PLANNED)", "startAuditReviewPlanned", "DATE_FM", "56", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ISSUE IFB/SBA (PLANNED)", "issueIfbSbaPlanned", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.4", "COMPL. L/T REVIEW (PLANNED)", "complLTReviewPlanned", "DATE_FM", "56", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.6", "COMPL. AUDIT REVIEW (PLANNED)", "complAuditReviewPlanned", "DATE_FM", "56", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BID OPEN/NEGOTIATION (PLANNED)", "bidOpenNegotiationPlanned", "DATE_FM", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CONSTRUCTION AWARD (PLANNED)", "constructionAwardPlanned", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CONSTRUCTION START (PLANNED)", "constructionStartPlanned", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "CONST. COMPLETE (PLANNED)", "constCompletePlanned", "DATE_FM", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ACTIVATION (PLANNED)", "activationPlanned", "DATE_FM", "50", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "OLD DESIGN PROGRAM START (PL)", "oldDesignProgramStartPl", "DATE_FM", "66", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "OLD DESIGN PROGRAM COMP. (PL)", "oldDesignProgramCompPl", "DATE_FM", "66", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.3", "OLD ADVERTISE FOR A/E (PL)", "oldAdvertiseForAEPl", "DATE_FM", "66", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.4", "OLD SELECT A/E (PL)", "oldSelectAEPl", "DATE_FM", "66", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.5", "OLD A/E AWARD (PL)", "oldAEAwardPl", "DATE_FM", "66", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.6", "OLD START SCHEMATICS (PL)", "oldStartSchematicsPl", "DATE_FM", "61", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.7", "OLD COMPLETE SCHEMATICS (PL)", "oldCompleteSchematicsPl", "DATE_FM", "61", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.8", "OLD START DD (PL)", "oldStartDdPl", "DATE_FM", "66", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.9", "OLD COMPLETE DD (PL)", "oldCompleteDdPl", "DATE_FM", "66", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OLD START CD (PL)", "oldStartCdPl", "DATE_FM", "61", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.1", "OLD COMPLETE CD (PL)", "oldCompleteCdPl", "DATE_FM", "61", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.14", "OLD START L/T REVIEW (PL)", "oldStartLTReviewPl", "DATE_FM", "69", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.16", "OLD START AUDIT REVIEW (PL)", "oldStartAuditReviewPl", "DATE_FM", "69", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.2", "OLD ISSUE IFB (PL)", "oldIssueIfbPl", "DATE_FM", "61", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.24", "OLD COMPL. L/T REVIEW (PL)", "oldComplLTReviewPl", "DATE_FM", "69", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.26", "OLD COMPL. AUDIT REVIEW (PL)", "oldComplAuditReviewPl", "DATE_FM", "69", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.3", "OLD BID OPEN (PL)", "oldBidOpenPl", "DATE_FM", "61", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.4", "OLD CONSTRUCTION AWARD (PL)", "oldConstructionAwardPl", "DATE_FM", "61", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.5", "OLD CONSTRUCTION START (PL)", "oldConstructionStartPl", "DATE_FM", "61", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.6", "OLD CONST. COMPLETE (PL)", "oldConstCompletePl", "DATE_FM", "61", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.7", "OLD ACTIVATION (PL)", "oldActivationPl", "DATE_FM", "66", "4", "", List.of(), false));
  }

  private static void addFields_6925_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("34", "DESIGN PROGRAM START (REVISED)", "designProgramStartRevised", "DATE_FM", "50", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "DESIGN PROGRAM COMP. (REVISED)", "designProgramCompRevised", "DATE_FM", "50", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.3", "ADVERTISE FOR A/E (REVISED)", "advertiseForAERevised", "DATE_FM", "50", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.4", "SELECT A/E (REVISED)", "selectAERevised", "DATE_FM", "50", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.5", "A/E AWARD (REVISED)", "aEAwardRevised", "DATE_FM", "50", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "START SCHEMATICS (REVISED)", "startSchematicsRevised", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "COMPLETE SCHEMATICS (REVISED)", "completeSchematicsRevised", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.1", "START DESIGN DEV. (REVISED)", "startDesignDevRevised", "DATE_FM", "50", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.2", "COMPL. DESIGN DEV. (REVISED)", "complDesignDevRevised", "DATE_FM", "50", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "START/AWARD CD (REVISED)", "startAwardCdRevised", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "COMPL. CONST. DOCS. (REVISED)", "complConstDocsRevised", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.4", "START L/T REVIEW (REVISED)", "startLTReviewRevised", "DATE_FM", "56", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.6", "START AUDIT REVIEW (REVISED)", "startAuditReviewRevised", "DATE_FM", "56", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "ISSUE IFB/SBA (REVISED)", "issueIfbSbaRevised", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.4", "COMPL. L/T REVIEW (REVISED)", "complLTReviewRevised", "DATE_FM", "56", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.6", "COMPL. AUDIT REVIEW (REVISED)", "complAuditReviewRevised", "DATE_FM", "56", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "BID OPEN/NEGOTIATION (REVISED)", "bidOpenNegotiationRevised", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CONSTRUCTION AWARD (REVISED)", "constructionAwardRevised", "DATE_FM", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CONSTRUCTION START (REVISED)", "constructionStartRevised", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CONST. COMPLETE (REVISED)", "constCompleteRevised", "DATE_FM", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ACTIVATION (REVISED)", "activationRevised", "DATE_FM", "50", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "OLD DESIGN PROGRAM START (REV)", "oldDesignProgramStartRev", "DATE_FM", "66", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.1", "OLD DESIGN PROGRAM COMP. (REV)", "oldDesignProgramCompRev", "DATE_FM", "66", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.2", "OLD AUTHR. LTR. REC'D. (REV)", "oldAuthrLtrRecDRev", "DATE_FM", "66", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.3", "OLD ADVERTISE FOR A/E (REV)", "oldAdvertiseForAERev", "DATE_FM", "66", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.4", "OLD SELECT A/E (REV)", "oldSelectAERev", "DATE_FM", "66", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.5", "OLD A/E AWARD (REV)", "oldAEAwardRev", "DATE_FM", "66", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.6", "OLD START SCHEMATICS (REV)", "oldStartSchematicsRev", "DATE_FM", "62", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.7", "OLD COMPLETE SCHEMATICS (REV)", "oldCompleteSchematicsRev", "DATE_FM", "62", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.8", "OLD START DD (REV)", "oldStartDdRev", "DATE_FM", "66", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46.9", "OLD COMPLETE DD (REV)", "oldCompleteDdRev", "DATE_FM", "66", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "OLD START CD (REV)", "oldStartCdRev", "DATE_FM", "62", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.1", "OLD COMPLETE CD (REV)", "oldCompleteCdRev", "DATE_FM", "62", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.14", "OLD START L/T REVIEW (REV)", "oldStartLTReviewRev", "DATE_FM", "69", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.16", "OLD START AUDIT REVIEW (REV)", "oldStartAuditReviewRev", "DATE_FM", "69", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.2", "OLD ISSUE IFB (REV)", "oldIssueIfbRev", "DATE_FM", "62", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.24", "OLD COMPL. L/T REVIEW (REV)", "oldComplLTReviewRev", "DATE_FM", "69", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.26", "OLD COMPL. AUDIT REVIEW (REV)", "oldComplAuditReviewRev", "DATE_FM", "69", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.3", "OLD BID OPEN (REV)", "oldBidOpenRev", "DATE_FM", "62", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.4", "OLD CONSTRUCTION AWARD (REV)", "oldConstructionAwardRev", "DATE_FM", "62", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.5", "OLD CONSTRUCTION START (REV)", "oldConstructionStartRev", "DATE_FM", "62", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.6", "OLD CONSTRUCTION COMP. (REV)", "oldConstructionCompRev", "DATE_FM", "62", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47.7", "OLD ACTIVATION (REV)", "oldActivationRev", "DATE_FM", "66", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "DESIGN PROGRAM START (ACTUAL)", "designProgramStartActual", "DATE_FM", "51", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49.1", "DESIGN PROGRAM COMPL. (ACTUAL)", "designProgramComplActual", "DATE_FM", "51", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AUTHORIZED (ACTUAL)", "authorizedActual", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ADVERTISE FOR A/E (ACTUAL)", "advertiseForAEActual", "DATE_FM", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "SELECT A/E (ACTUAL)", "selectAEActual", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "A/E AWARD (ACTUAL)", "aEAwardActual", "DATE_FM", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "START SCHEMATICS (ACTUAL)", "startSchematicsActual", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "COMPLETE SCHEMATICS (ACTUAL)", "completeSchematicsActual", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.5", "START DESIGN DEV. (ACTUAL)", "startDesignDevActual", "DATE_FM", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55.6", "COMPL. DESIGN DEV. (ACTUAL)", "complDesignDevActual", "DATE_FM", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "START/AWARD CD (ACTUAL)", "startAwardCdActual", "DATE_FM", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "COMPL. CONST. DOCS. (ACTUAL)", "complConstDocsActual", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.4", "START L/T REVIEW (ACTUAL)", "startLTReviewActual", "DATE_FM", "56", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.6", "START AUDIT REVIEW (ACTUAL)", "startAuditReviewActual", "DATE_FM", "56", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ISSUE IFB/SBA (ACTUAL)", "issueIfbSbaActual", "DATE_FM", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.4", "COMPL. L/T REVIEW (ACTUAL)", "complLTReviewActual", "DATE_FM", "56", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58.6", "COMPL. AUDIT REVIEW (ACTUAL)", "complAuditReviewActual", "DATE_FM", "56", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "BID OPEN/NEGOTIATION (ACTUAL)", "bidOpenNegotiationActual", "DATE_FM", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CONSTRUCTION AWARD (ACTUAL)", "constructionAwardActual", "DATE_FM", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "CONSTRUCTION START (ACTUAL)", "constructionStartActual", "DATE_FM", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "CONST. COMPLETE (ACTUAL)", "constCompleteActual", "DATE_FM", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ACTIVATION (ACTUAL)", "activationActual", "DATE_FM", "51", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "OLD DESIGN PROGRAM START (ACT)", "oldDesignProgramStartAct", "DATE_FM", "67", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.1", "OLD DESIGN PROGRAM COMP. (ACT)", "oldDesignProgramCompAct", "DATE_FM", "67", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.2", "OLD AUTHORIZED (ACT)", "oldAuthorizedAct", "DATE_FM", "63", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.3", "OLD ADVERTISE FOR A/E (ACT)", "oldAdvertiseForAEAct", "DATE_FM", "63", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.4", "OLD SELECT A/E (ACT)", "oldSelectAEAct", "DATE_FM", "63", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.5", "OLD A/E AWARD (ACT)", "oldAEAwardAct", "DATE_FM", "63", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.6", "OLD START SCHEMATICS (ACT)", "oldStartSchematicsAct", "DATE_FM", "63", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.7", "OLD COMPL. SCHEMATICS (ACT)", "oldComplSchematicsAct", "DATE_FM", "63", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.8", "OLD START CD (ACT)", "oldStartCdAct", "DATE_FM", "63", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.9", "OLD COMPLETE CD (ACT)", "oldCompleteCdAct", "DATE_FM", "63", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.94", "OLD START L/T REVIEW (ACT)", "oldStartLTReviewAct", "DATE_FM", "69", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65.96", "OLD START AUDIT REVIEW (ACT)", "oldStartAuditReviewAct", "DATE_FM", "69", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "OLD ISSUE IFB (ACT)", "oldIssueIfbAct", "DATE_FM", "63", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.04", "OLD COMPL. L/T REVIEW (ACT)", "oldComplLTReviewAct", "DATE_FM", "69", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.06", "OLD COMPL. AUDIT REVIEW (ACT)", "oldComplAuditReviewAct", "DATE_FM", "69", "12", "", List.of(), false));
  }

  private static void addFields_6925_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("66.1", "OLD BID OPEN (ACT)", "oldBidOpenAct", "DATE_FM", "63", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.2", "OLD CONSTRUCTION AWARD (ACT)", "oldConstructionAwardAct", "DATE_FM", "63", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.3", "OLD CONSTRUCTION START (ACT)", "oldConstructionStartAct", "DATE_FM", "63", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.4", "OLD CONST. COMPLETE (ACT)", "oldConstCompleteAct", "DATE_FM", "63", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.5", "OLD ACTIVATION (ACT)", "oldActivationAct", "DATE_FM", "67", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.6", "OLD START DD (ACT)", "oldStartDdAct", "DATE_FM", "63", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.7", "OLD COMPLETE DD (ACT)", "oldCompleteDdAct", "DATE_FM", "63", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "A/E CONTRACT #", "aEContract", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "A/E FUND. AVAIL.", "aEFundAvail", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.5", "A/E FUND CONTROL POINT", "aEFundControlPoint", "STRING", "51", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.6", "A/E AWARD AMOUNT", "aEAwardAmount", "NUMBER", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71.7", "A/E STUDY", "aEStudy", "NUMBER", "51", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "A/E SCHEMATICS", "aESchematics", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.3", "A/E SITE SURVEY", "aESiteSurvey", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.5", "A/E DESIGN DEVELOPMENT", "aEDesignDevelopment", "NUMBER", "51", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "A/E CONST DOCUMENTS", "aEConstDocuments", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "A/E SITE VISITS", "aESiteVisits", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "A/E CONST PER SERVCS", "aEConstPerServcs", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.5", "A/E OTHER SERVICES", "aEOtherServices", "NUMBER", "51", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "A/E SUBTOTAL", "aESubtotal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "A/E SA ADDITIONS (#)", "aESaAdditions", "NUMBER", "51", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "A/E SA ADDITIONS ($)", "aESaAdditions2", "NUMBER", "51", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "A/E SA DEDUCTIONS (#)", "aESaDeductions", "NUMBER", "51", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "A/E SA DEDUCTIONS ($)", "aESaDeductions2", "NUMBER", "51", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "A/E SA NET ($)", "aESaNet", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "A/E OBLIGATED", "aEObligated", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "A/E NAME", "aEName", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "A/E ADDR1", "aEAddr1", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "A/E ADDR2", "aEAddr2", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "OLD A/E CONTRACT #", "oldAEContract", "STRING", "64", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.2", "OLD FCP (A/E)", "oldFcpAE", "STRING", "67", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.25", "OLD A/E AWARD AMOUNT", "oldAEAwardAmount", "NUMBER", "64", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.3", "OLD A/E OBLIG. (STUDY)", "oldAEObligStudy", "NUMBER", "67", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.4", "OLD A/E OBLIG. (SCHEMATICS)", "oldAEObligSchematics", "NUMBER", "64", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.45", "OLD A/E OBLIG. (SITE SURVEY)", "oldAEObligSiteSurvey", "NUMBER", "64", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.5", "OLD A/E OBLIG. (DD)", "oldAEObligDd", "NUMBER", "67", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.6", "OLD A/E OBLIG. (CD)", "oldAEObligCd", "NUMBER", "64", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.7", "OLD A/E OBLIG. (SITE VISIT)", "oldAEObligSiteVisit", "NUMBER", "64", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.8", "OLD A/E OBLIG (CONST PER SRVC)", "oldAEObligConstPerSrvc", "NUMBER", "64", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.9", "OLD A/E OBLIG. (OTHER)", "oldAEObligOther", "NUMBER", "67", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "OLD A/E SA ADDITIONS (#)", "oldAESaAdditions", "NUMBER", "67", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.1", "OLD A/E SA ADDITIONS ($)", "oldAESaAdditions2", "NUMBER", "67", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.2", "OLD A/E SA DEDUCTIONS (#)", "oldAESaDeductions", "NUMBER", "67", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91.3", "OLD A/E SA DEDUCTIONS ($)", "oldAESaDeductions2", "NUMBER", "67", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "*INIT. NOTIFICATION - SBA", "initNotificationSba", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "*WD & SPECIFICATIONS - SBA", "wdSpecificationsSba", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "*CONTR INIT PROP - SBA", "contrInitPropSba", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "*REQ FOR PRE-AWARD - SBA", "reqForPreAwardSba", "DATE_FM", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "*COMPL OF PRE-AWARD - SBA", "complOfPreAwardSba", "DATE_FM", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "CONST. CONTRACT #", "constContract", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105.5", "CONST FUND CONTROL PT", "constFundControlPt", "STRING", "51", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "CONSTRUCTION AWARD", "constructionAward", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "P&H LABOR TO DATE", "pHLaborToDate", "NUMBER", "53", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "P&H MATERIALS TO DATE", "pHMaterialsToDate", "NUMBER", "53", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "TOTAL P&H", "totalPH", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "OLD CONST. CONTRACT #", "oldConstContract", "STRING", "64", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.2", "OLD FCP (CONST.)", "oldFcpConst", "STRING", "67", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.3", "OLD ORIG. CONSTRUCTION AWARD", "oldOrigConstructionAward", "NUMBER", "64", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.4", "OLD P&H LABOR TO DATE", "oldPHLaborToDate", "NUMBER", "68", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110.5", "OLD P&H MATERIAL TO DATE", "oldPHMaterialToDate", "NUMBER", "68", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "CONTR. NAME", "contrName", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "CONTR. ADDR1", "contrAddr1", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "CONTR. ADDR2", "contrAddr2", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "CONST SA ADDITIONS (#)", "constSaAdditions", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "CONST SA ADDITIONS ($)", "constSaAdditions2", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "CONST SA DEDUCTIONS (#)", "constSaDeductions", "NUMBER", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "CONST SA DEDUCTIONS ($)", "constSaDeductions2", "NUMBER", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128.2", "CONST SUPPL (NET $)", "constSupplNet", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "TOTAL CONST OBLIGATION", "totalConstObligation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129.1", "TIME EXTENSION (DAYS)", "timeExtensionDays", "NUMBER", "53", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "TOTAL PROJ OBLIGATION", "totalProjObligation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "OLD CONST. ADD. (#)", "oldConstAdd", "NUMBER", "64", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.1", "OLD CONST. ADD. ($)", "oldConstAdd2", "NUMBER", "64", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.2", "OLD CONST. DED. (#)", "oldConstDed", "NUMBER", "64", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.3", "OLD CONST. DED. ($)", "oldConstDed2", "NUMBER", "64", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135.4", "OLD TIME EXTENSION (DAYS)", "oldTimeExtensionDays", "NUMBER", "68", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "MAN-HRS", "manHrs", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "WAGES", "wages", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "REMARKS", "remarks", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "PROGRESS NOTE", "progressNote", "STRING", "13", "1", "", List.of(), false));
  }

  private static void addFields_6925_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("146.1", "OLD PROGRESS NOTE", "oldProgressNote", "STRING", "65", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "DATE OF LAST ELECT. 10-0051", "dateOfLastElect100051", "DATE_FM", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "LAST REPORTING PERIOD", "lastReportingPeriod", "DATE_FM", "50", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "*SCOPE REDUCED", "scopeReduced", "SET_OF_CODES", "8", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("154", "*CURRENT A/E ESTIMATE", "currentAEEstimate", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "PROGRAM", "program", "SET_OF_CODES", "0", "6", "", List.of("MA:MAJOR", "MI:MINOR", "MM:MINOR MISC.", "NR:NRM", "OT:OTHER", "LE:LEASE", "SL:STATION LEVEL"), true));
    list.add(new FileManDD.FieldSpec("156", "APPROVAL LEVEL", "approvalLevel2", "SET_OF_CODES", "0", "8", "", List.of("CA:CASCA", "RD:RDAP", "CO:COAP", "OT:OTHER"), false));
    list.add(new FileManDD.FieldSpec("157.5", "*AVG. WORK FORCE (P&H)", "avgWorkForcePH", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157.6", "*MAN HOURS (P&H)", "manHoursPH", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157.7", "WAGES (P&H)", "wagesPH", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "FACILITY TYPE", "facilityType", "SET_OF_CODES", "52", "6", "", List.of("VHA:VETERANS HEALTH ADMIN", "VBA:VETERANS BENEFITS ADMIN", "NCS:NATIONAL CEMETERY SERVICE"), true));
    list.add(new FileManDD.FieldSpec("158.1", "PROJECT CATEGORY", "projectCategory", "POINTER", "52", "1", "7336.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("158.2", "BUDGET CATEGORY", "budgetCategory", "POINTER", "52", "2", "7336.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("158.3", "NHCU BEDS (NEW)", "nhcuBedsNew", "NUMBER", "52", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.4", "NHCU BEDS (RENOVATED)", "nhcuBedsRenovated", "NUMBER", "52", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.5", "NHCU BEDS (CONVERTED)", "nhcuBedsConverted", "NUMBER", "52", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.6", "EPA REPORTABLE", "epaReportable", "SET_OF_CODES", "52", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("158.7", "EPA REPORTING CATEGORY", "epaReportingCategory", "POINTER", "52", "8", "6925.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.8", "BONUS CATEGORY", "bonusCategory", "POINTER", "52", "9", "7336.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("158.9", "AMBULATORY CARE PERCENTAGE", "ambulatoryCarePercentage", "NUMBER", "52", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "OLD PROGRAM", "oldProgram", "SET_OF_CODES", "60", "6", "", List.of("MA:MAJOR", "MI:MINOR", "MM:MINOR MISC", "NR:NRM", "OT:OTHER"), false));
    list.add(new FileManDD.FieldSpec("159.1", "OLD FACILITY TYPE", "oldFacilityType", "SET_OF_CODES", "68", "6", "", List.of("VHA:VET HEALTH ADMIN", "VBA:VET BENEFITS ADMIN", "NCS:NATIONAL CEMETERY SERVICE"), false));
    list.add(new FileManDD.FieldSpec("159.15", "OLD DIVISION", "oldDivision", "POINTER", "70", "1", "6910.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.2", "OLD PROJECT CATEGORY", "oldProjectCategory", "POINTER", "68", "1", "7336.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.3", "OLD BUDGET CATEGORY", "oldBudgetCategory", "POINTER", "68", "2", "7336.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.4", "OLD NHCU BEDS (NEW)", "oldNhcuBedsNew", "NUMBER", "68", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.5", "OLD NHCU BEDS (RENOVATED)", "oldNhcuBedsRenovated", "NUMBER", "68", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.6", "OLD NHCU BEDS (CONVERTED)", "oldNhcuBedsConverted", "NUMBER", "68", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.7", "OLD EPA REPORTABLE", "oldEpaReportable", "SET_OF_CODES", "68", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("159.8", "OLD EPA REPORTING CATEGORY", "oldEpaReportingCategory", "POINTER", "68", "8", "6925.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("159.9", "OLD BONUS CATEGORY", "oldBonusCategory", "POINTER", "68", "9", "7336.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "EMERGENCY/INTERIM APPLICATION", "emergencyInterimApplication", "SET_OF_CODES", "15", "13", "", List.of("E:EMERGENCY", "I:INTERIM"), false));
    list.add(new FileManDD.FieldSpec("162", "EQPMT OVER $250K APPLICATION", "eqpmtOver250kApplication", "SET_OF_CODES", "15", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("163", "CAPITAL LEASE PROGRAM", "capitalLeaseProgram", "SET_OF_CODES", "15", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("164", "CITATIONS", "citations", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "PROJ CATEGORY >75% SCOPE", "projCategory75Scope", "SET_OF_CODES", "18", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("165.1", "NHCU AUTHORIZED BEDS", "nhcuAuthorizedBeds", "NUMBER", "53", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "NHCU CONVERSION", "nhcuConversion", "MULTIPLE", "57", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176", "DIVISION", "division", "POINTER", "15", "1", "6910.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("177", "BUILDING NUMBER", "buildingNumber", "MULTIPLE", "34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "BLDG DISPLAY", "bldgDisplay", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179", "BLDG OCCUPANCY", "bldgOccupancy", "SET_OF_CODES", "15", "4", "", List.of("1:PATIENT", "2:ADMINISTRATIVE", "3:QUARTERS", "4:AMBULATORY CARE", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec("180", "H089", "h089", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "5 YR FACILITY PLAN FY", "f181_5YrFacilityPlanFy", "NUMBER", "15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181.1", "FIVE YR PLAN STATUS", "fiveYrPlanStatus", "SET_OF_CODES", "15", "16", "", List.of("0:NOT EVALUATED", "1:RETURNED TO SITE", "2:DISAPPROVED", "3:REGION APPROVED"), false));
    list.add(new FileManDD.FieldSpec("181.2", "5 YR PLAN STATUS DATE", "f181_2_5YrPlanStatusDate", "DATE_FM", "15", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182", "PLANNED CONSTRUCTION METHOD", "plannedConstructionMethod", "SET_OF_CODES", "15", "7", "", List.of("1:CONTRACT", "2:P&H", "3:STATION LABOR", "4:SBA 8(a)", "5:DESIGN/BUILD", "6:LEASE"), false));
    list.add(new FileManDD.FieldSpec("185.1", "OLD NHCU AUTHORIZED BEDS", "oldNhcuAuthorizedBeds", "NUMBER", "68", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186", "OLD NHCU CONVERSION", "oldNhcuConversion", "MULTIPLE", "58", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "ENVIRONMENTAL ASSESSMENT REQD", "environmentalAssessmentReqd", "SET_OF_CODES", "15", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("187.5", "ACTIVATION RESOURCES REQ IN FY", "activationResourcesReqInFy", "NUMBER", "24", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188", "RECURRING ALL OTHER $", "recurringAllOther", "NUMBER", "24", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189", "ADDITIONAL FTEE", "additionalFtee", "NUMBER", "24", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "RECURRING PS", "recurringPs", "NUMBER", "24", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.2", "EQUIPMENT $", "equipment", "NUMBER", "24", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.3", "NONRECURRING ALL OTHER", "nonrecurringAllOther", "NUMBER", "24", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.4", "TRAVEL .007", "travel007", "NUMBER", "24", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190.6", "EQUIPMENT OVER $250K", "equipmentOver250k", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("191", "NET BED CHANGE", "netBedChange", "NUMBER", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192", "PROJECT DESCRIPTION (SHORT)", "projectDescriptionShort", "WORD_PROCESSING", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.3", "JUSTIFICATION (SHORT)", "justificationShort", "WORD_PROCESSING", "26", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192.6", "WORKLOAD", "workload", "WORD_PROCESSING", "27", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193", "ENVIRONMENT IMPACT STMT REQD", "environmentImpactStmtReqd", "SET_OF_CODES", "16", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("194", "ADDITIONAL DOCUMENTATION REQD", "additionalDocumentationReqd", "SET_OF_CODES", "16", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("194.5", "FURTHER REQD ACTION", "furtherReqdAction", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194.6", "EVALUATOR", "evaluator", "STRING", "16", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194.7", "DATE OF EVALUATION", "dateOfEvaluation", "DATE_FM", "16", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195", "ACQUIRES OR DISPOSES LAND", "acquiresOrDisposesLand", "SET_OF_CODES", "16", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("195.1", "A1 LAND USE TEXT", "a1LandUseText", "STRING", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("196", "AFFECTS WETLANDS/FLOOD PLAINS", "affectsWetlandsFloodPlains", "SET_OF_CODES", "16", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("196.1", "A2 LAND USE TEXT", "a2LandUseText", "STRING", "42", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("197", "INVOLVES STORM WATER RUNOFF", "involvesStormWaterRunoff", "SET_OF_CODES", "16", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("197.1", "A3 LAND USE TEXT", "a3LandUseText", "STRING", "42", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("198", "CONFLICTS W LOCAL ZONING", "conflictsWLocalZoning", "SET_OF_CODES", "16", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("198.1", "A4 LAND USE TEXT", "a4LandUseText", "STRING", "42", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("199", "DISLOCATES PEOPLE/RESIDENCES", "dislocatesPeopleResidences", "SET_OF_CODES", "16", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("199.1", "A5 LAND USE TEXT", "a5LandUseText", "STRING", "43", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "AFFECTS PROTECTED FAUNA/FLORA", "affectsProtectedFaunaFlora", "SET_OF_CODES", "16", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("200.1", "A6 LAND USE TEXT", "a6LandUseText", "STRING", "43", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "OUTSIDE CONST GT 10000 SQ FT", "outsideConstGt10000SqFt", "SET_OF_CODES", "16", "13", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_6925_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("201.1", "B1 CONSTRUCTION TEXT", "b1ConstructionText", "STRING", "44", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "INCREASE OFF SITE TRAFFIC >10%", "increaseOffSiteTraffic10", "SET_OF_CODES", "16", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("202.1", "B2 CONSTRUCTION TEXT", "b2ConstructionText", "STRING", "44", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "SIGNIF ALTER OFF SITE TRAFFIC", "signifAlterOffSiteTraffic", "SET_OF_CODES", "16", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("203.1", "B3 CONSTRUCTION TEXT", "b3ConstructionText", "STRING", "44", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "INVOLVE HISTORIC AREA/BLDGS", "involveHistoricAreaBldgs", "SET_OF_CODES", "16", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("204.1", "B4 CONSTRUCTION TEXT", "b4ConstructionText", "STRING", "44", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "EMISSION/WATER QUALITY PROBLEM", "emissionWaterQualityProblem", "SET_OF_CODES", "16", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("205.1", "C1 EMISSION/TOXINS TEXT", "c1EmissionToxinsText", "STRING", "45", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "PUBLIC CONTROVERSY", "publicControversy", "SET_OF_CODES", "16", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("206.1", "D1 PUBLIC CONTROVERSY TEXT", "d1PublicControversyText", "STRING", "45", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "CONFLICT LOCAL/STATE REGS", "conflictLocalStateRegs", "SET_OF_CODES", "16", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("207.1", "D2 PUBLIC CONTROVERSY TEXT", "d2PublicControversyText", "STRING", "45", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "OVERLOAD UTILITY SYS CAPACITY", "overloadUtilitySysCapacity", "SET_OF_CODES", "16", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("208.1", "D3 UTLITY OVERLOAD TEXT", "d3UtlityOverloadText", "STRING", "45", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "VAMC PRIORITY", "vamcPriority", "NUMBER", "15", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209.1", "MCPS SCORE", "mcpsScore", "NUMBER", "24", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "REGIONAL PRIORITY", "regionalPriority", "NUMBER", "15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "ESTIMATED COST FOR 5 YR PLAN", "estimatedCostFor5YrPlan", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.1", "ESTIMATED A/E COST (FYFP)", "estimatedAECostFyfp", "NUMBER", "19", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.2", "ESTIMATED CONST COST (FYFP)", "estimatedConstCostFyfp", "NUMBER", "19", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "TOTAL M AND R COSTS", "totalMAndRCosts", "NUMBER", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "TOTAL BSEA COSTS", "totalBseaCosts", "NUMBER", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "TOTAL BSER COSTS", "totalBserCosts", "NUMBER", "19", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "TOTAL MI COSTS", "totalMiCosts", "NUMBER", "19", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "NRM TOTAL COST", "nrmTotalCost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "*CONTINGENCY PCT MI/MA", "contingencyPctMiMa", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.1", "CONTINGENCY DOLLARS", "contingencyDollars", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.2", "NRM CONTINGENCY PCT", "nrmContingencyPct", "NUMBER", "19", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218.3", "MI/MA CONTINGENCY PCT", "miMaContingencyPct", "NUMBER", "19", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "IMPACT COST", "impactCost", "NUMBER", "19", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "TECHNICAL SERVICES PCT", "technicalServicesPct", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220.1", "TECHNICAL SERVICES $", "technicalServices", "NUMBER", "19", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "MINOR/MAJOR CONST COSTS", "minorMajorConstCosts", "NUMBER", "19", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "TOTAL PROJECT COST", "totalProjectCost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "NET PARKING CHANGE", "netParkingChange", "NUMBER", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "DOMINOS", "dominos", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "FDP UPDATE COMPLETED", "fdpUpdateCompleted", "SET_OF_CODES", "15", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("233", "VAMC MINOR/MINOR MISC SCORE", "vamcMinorMinorMiscScore", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233.1", "MI/MM CITATION POINTS", "miMmCitationPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233.2", "MI/MM SPACE POINTS", "miMmSpacePoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233.3", "MI/MM ENERGY POINTS", "miMmEnergyPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233.4", "MI/MM CATEGORY POINTS", "miMmCategoryPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233.5", "MI/MM VAMC PRIORITY POINTS", "miMmVamcPriorityPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("234", "REGION SCORE", "regionScore", "NUMBER", "24", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "TOTAL PROJECT SCORE", "totalProjectScore", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236", "SIR RATING", "sirRating", "NUMBER", "15", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236.1", "ENERGY CONSERVATION PROJECT", "energyConservationProject", "SET_OF_CODES", "15", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("236.2", "APPROVED IN 5YR ENERGY PLAN", "approvedIn5yrEnergyPlan", "SET_OF_CODES", "15", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("237", "SITE ISSUES", "siteIssues", "STRING", "29", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "HISTORICAL ISSUES", "historicalIssues", "STRING", "29", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238.5", "ENVIRONMENTAL ISSUES", "environmentalIssues", "STRING", "32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("239", "SEISMIC ISSUES", "seismicIssues", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "HAZARDOUS MATERIALS ISSUES", "hazardousMaterialsIssues", "STRING", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "TRANSPORT ISSUES", "transportIssues", "STRING", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "PARKING ISSUES", "parkingIssues", "STRING", "31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "*IMPACT ISSUES", "impactIssues", "STRING", "32", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "CHIEF ENGINEER APPROVED", "chiefEngineerApproved", "SET_OF_CODES", "33", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("245", "CHIEF ENGINEER NAME", "chiefEngineerName", "POINTER", "33", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "CHIEF ENG SIGN DATE", "chiefEngSignDate", "DATE_FM", "33", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "VAMC DIRECTOR APPROVED", "vamcDirectorApproved", "SET_OF_CODES", "33", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("248", "VAMC DIRECTOR/DESIGNEE NAME", "vamcDirectorDesigneeName", "POINTER", "33", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("249", "VAMC DIRECTOR SIGN DATE", "vamcDirectorSignDate", "DATE_FM", "33", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "PROJ APPLICATION STATUS", "projApplicationStatus", "SET_OF_CODES", "49", "4", "", List.of("0:NOT EVALUATED", "1:RETURNED TO SITE", "3:REGION APPROVED", "4:VIABLE", "5:NON-VIABLE", "6:AUTHORIZED"), false));
    list.add(new FileManDD.FieldSpec("261", "TOTAL FACTORED SQUARE FOOTAGE", "totalFactoredSquareFootage", "NUMBER", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.1", "NRM FACILITY PRIORITY POINTS", "nrmFacilityPriorityPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.2", "NRM FACTORED SQ FOOTAGE POINTS", "nrmFactoredSqFootagePoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.3", "NRM CATEGORY POINTS", "nrmCategoryPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.4", "NRM CITATION POINTS", "nrmCitationPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.5", "NRM ENERGY POINTS", "nrmEnergyPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.6", "NRM CONSTRUCTION COST", "nrmConstructionCost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262.7", "NRM BONUS POINTS", "nrmBonusPoints", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "NRM VAMC SCORE", "nrmVamcScore", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "SPACE USE FOR PRIORITIZATION", "spaceUseForPrioritization", "POINTER", "18", "2", "7336.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "SEISMIC AREA", "seismicArea", "SET_OF_CODES", "18", "3", "", List.of("1:CAT I", "2:CAT II", "3:CAT III"), false));
    list.add(new FileManDD.FieldSpec("277", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "46", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "LONG JUSTIFICATION", "longJustification", "WORD_PROCESSING", "47", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "DATE TRANSMIT IN 5YR PLAN", "dateTransmitIn5yrPlan", "DATE_FM", "33", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279.1", "TRANSMITTER 5YR PLAN", "transmitter5yrPlan", "POINTER", "33", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("279.2", "DATE TRANSMIT PROJ APPLICATION", "dateTransmitProjApplication", "DATE_FM", "33", "9", "", List.of(), false));
  }

  private static void addFields_6925_5(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("279.3", "TRANSMITTER PROJ APPLICATION", "transmitterProjApplication", "POINTER", "33", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("282", "IMPACT JUSTIFICATION", "impactJustification", "WORD_PROCESSING", "54", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("285", "LEASE TYPE", "leaseType", "SET_OF_CODES", "55", "1", "", List.of("NN:NEW LEASE/NEW PRESENCE", "NE:NEW LEASE/EXISTING PRESENCE", "SU:SUCCEEDING", "EX:EXPEDITED", "EU:ENHANCED USE"), false));
    list.add(new FileManDD.FieldSpec("286", "FY AWARD LEASE", "fyAwardLease", "NUMBER", "55", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("287", "FY RENT STARTS", "fyRentStarts", "NUMBER", "55", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("288", "ESTIMATED LUMP SUM COST", "estimatedLumpSumCost", "NUMBER", "55", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("289", "ESTIMATED ANNUAL RENT COST", "estimatedAnnualRentCost", "NUMBER", "55", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "PROPOSED LEASE TERM", "proposedLeaseTerm", "NUMBER", "55", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "RENTABLE SQ FT", "rentableSqFt", "NUMBER", "55", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "EXISTING SPACE ANNUAL RENT", "existingSpaceAnnualRent", "NUMBER", "55", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("293", "EXISTING SPACE RENTABLE SQ FT", "existingSpaceRentableSqFt", "NUMBER", "55", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "COMMUNICATION LOG", "communicationLog", "WORD_PROCESSING", "80", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6925() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(412);
    addFields_6925_0(list);
    addFields_6925_1(list);
    addFields_6925_2(list);
    addFields_6925_3(list);
    addFields_6925_4(list);
    addFields_6925_5(list);
    return new FileManDD.FileSchema("6925", "CONSTRUCTION PROJECT", "^ENG(\"PROJ\",", List.copyOf(list));
  }

  private static void addFields_6925_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FUNDED", "funded", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "SORT ORDER", "sortOrder", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "APPLICABLE PROGRAMS", "applicablePrograms", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6925_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_6925_2_0(list);
    return new FileManDD.FileSchema("6925.2", "PROJECT STATUS", "^ENG(6925.2,", List.copyOf(list));
  }

  private static void addFields_6925_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GROUP", "group", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "A-106 LAW/REG CODE", "a106LawRegCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "A-106 CATEGORY CODE", "a106CategoryCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RELATED PROJECT CATEGORY", "relatedProjectCategory", "POINTER", "0", "5", "7336.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6925_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_6925_3_0(list);
    return new FileManDD.FileSchema("6925.3", "PROJECT EPA CATEGORY", "^ENG(6925.3,", List.copyOf(list));
  }

  private static void addFields_7336_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "GROUP", "group", "SET_OF_CODES", "0", "3", "", List.of("BU:BED UNITS", "OP:OUTPATIENT TREATMENT", "CS:CLINICAL SUPPORT SERVICES", "NC:NATIONAL CEMETERY SYSTEM", "VB:VETERANS BENEFITS ADMINISTRATION"), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("4", "FACILITY TYPE", "facilityType", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7336_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_7336_6_0(list);
    return new FileManDD.FileSchema("7336.6", "OFM H089 CHAPTERS", "^OFM(7336.6,", List.copyOf(list));
  }

  private static void addFields_7336_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLICABLE PROGRAMS", "applicablePrograms", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NRM CATEGORY GROUP", "nrmCategoryGroup", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MINOR & MINOR MISC CATEGORY GR", "minorMinorMiscCategoryGr", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAJOR CATEGORY GROUP", "majorCategoryGroup", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FACILITY TYPE SELECTABLE", "facilityTypeSelectable", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "VBA CATEGORY GROUP", "vbaCategoryGroup", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NCS CATEGORY GROUP", "ncsCategoryGroup", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "FMS CODE (VHA)", "fmsCodeVha", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MA BUDGET CATEGORY", "maBudgetCategory", "POINTER", "1", "1", "7336.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MI BUDGET CATEGORY", "miBudgetCategory", "POINTER", "1", "2", "7336.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MM BUDGET CATEGORY", "mmBudgetCategory", "POINTER", "1", "3", "7336.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NRM BUDGET CATEGORY", "nrmBudgetCategory", "POINTER", "1", "4", "7336.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "NRM PRIORITY POINTS", "nrmPriorityPoints", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MINOR PRIORITY POINTS", "minorPriorityPoints", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MINOR MISC PRIORITY POINT", "minorMiscPriorityPoint", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LEASE PRIORITY POINTS", "leasePriorityPoints", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "NRM BONUS CATEGORY", "nrmBonusCategory", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "NRM BONUS CATEGORY POINTS", "nrmBonusCategoryPoints", "NUMBER", "2", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_7336_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_7336_8_0(list);
    return new FileManDD.FileSchema("7336.8", "OFM PROJ CATEGORY", "^OFM(7336.8,", List.copyOf(list));
  }

  private static void addFields_7336_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLICABLE PROGRAMS", "applicablePrograms", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FACILITY TYPE SELECTABLE", "facilityTypeSelectable", "STRING", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_7336_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_7336_9_0(list);
    return new FileManDD.FileSchema("7336.9", "OFM BUDGET CATEGORY", "^OFM(7336.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(7336.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String code,
      String group,
      String inactiveFlag,
      String facilityType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "7336.6",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, code);
      if (group != null && !group.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, group);
      if (inactiveFlag != null && !inactiveFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactiveFlag);
      if (facilityType != null && !facilityType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, facilityType);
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
      return new State(id, "ENXF", 446, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enxf-446-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enxf-446-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enxf-446-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENXF446Entity(EventSourcedEntityContext context) {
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

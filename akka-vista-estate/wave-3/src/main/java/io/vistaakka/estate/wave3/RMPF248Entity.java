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
 *   Prefix: RMPF | Name: REMOTE ORDER/ENTRY SYSTEM | ^DIC(9.4) IEN: 248 | Wave: 3
 *   Owned FileMan Files: 14 (14 with live ^DD schemas, 159 total ^DD fields) | Primary File: #791811 (^RMPF(791811,)
 *   Mapped RPCs: 1 | MUMPS Routines: 95
 */
@Component(id = "vista-rmpf-248")
public class RMPF248Entity extends EventSourcedEntity<RMPF248Entity.State, RMPF248Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("791810:^RMPF(791810,", "791810.1:^RMPF(791810.1,", "791810.2:^RMPF(791810.2,", "791810.3:^RMPF(791810.3,", "791810.4:^RMPF(791810.4,", "791810.5:^RMPF(791810.5,", "791810.6:^RMPF(791810.6,", "791811:^RMPF(791811,", "791811.1:^RMPF(791811.1,", "791811.2:^RMPF(791811.2,", "791811.3:^RMPF(791811.3,", "791811.4:^RMPF(791811.4,", "791812:^RMPF(791812,", "791813:^RMPF(791813,");
  public static final List<String> MAPPED_RPCS = List.of("RMPFDEMOG");
  public static final String PRIMARY_FILE_NUM = "791811";
  public static final int DD_FILES_TYPED = 14;
  public static final int DD_FIELDS_TYPED = 159;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("791810", buildSchema_791810());
    map.put("791810.1", buildSchema_791810_1());
    map.put("791810.2", buildSchema_791810_2());
    map.put("791810.3", buildSchema_791810_3());
    map.put("791810.4", buildSchema_791810_4());
    map.put("791810.5", buildSchema_791810_5());
    map.put("791810.6", buildSchema_791810_6());
    map.put("791811", buildSchema_791811());
    map.put("791811.1", buildSchema_791811_1());
    map.put("791811.2", buildSchema_791811_2());
    map.put("791811.3", buildSchema_791811_3());
    map.put("791811.4", buildSchema_791811_4());
    map.put("791812", buildSchema_791812());
    map.put("791813", buildSchema_791813());
    return Map.copyOf(map);
  }

  private static void addFields_791810_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORDER DATE/TIME", "orderDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE OF ORDER", "typeOfOrder", "POINTER", "0", "2", "791810.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATUS OF ORDER", "statusOfOrder", "POINTER", "0", "3", "791810.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ENTERING USER", "enteringUser", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "STATUS DATE", "statusDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ORDERED/REQUESTED BY", "orderedRequestedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ORDER/REQUEST DATE", "orderRequestDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "APPROVED BY", "approvedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "APPROVAL DATE", "approvalDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "TRANSMISSION BATCH", "transmissionBatch", "POINTER", "0", "12", "791812", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CONTRACTOR'S INVOICE NUMBER", "contractorSInvoiceNumber", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DATE RETURNED TO CONTRACTOR", "dateReturnedToContractor", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ENTERED FROM THIS MENU", "enteredFromThisMenu", "POINTER", "0", "15", "791810.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ADDRESS LINE 1", "addressLine1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ADDRESS LINE 2", "addressLine2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "ADDRESS LINE 3", "addressLine3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "CITY", "city", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "STATE", "state", "POINTER", "1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "ZIP CODE", "zipCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "BEGIN DATE", "beginDate", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "END DATE", "endDate", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DISABILITY CODE", "disabilityCode", "POINTER", "2", "1", "662", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "ELIGIBILITY", "eligibility", "POINTER", "2", "2", "791810.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "ELIGIBILITY ENTERED BY", "eligibilityEnteredBy", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "ELIGIBILITY ENTERED BY USER?", "eligibilityEnteredByUser", "SET_OF_CODES", "2", "4", "", List.of("0:NOT ENTERED BY USER", "1:ENTERED BY USER"), false));
    list.add(new FileManDD.FieldSpec("2.05", "DATE ELIGIBILITY ENTERED", "dateEligibilityEntered", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "PROPOSED ELIGIBILITY", "proposedEligibility", "POINTER", "2", "6", "791810.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "PE ENTERED BY", "peEnteredBy", "POINTER", "2", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "PE ENTRY DATE/TIME", "peEntryDateTime", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "ELIGIBILITY COMMENT", "eligibilityComment", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "SENSITIVE PATIENT RECORD", "sensitivePatientRecord", "SET_OF_CODES", "2", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10.01", "REMARKS", "remarks", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "DISAPPROVAL REASON", "disapprovalReason", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "CANCEL REASON", "cancelReason", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "DATE PATIENT REQUESTED CARE", "datePatientRequestedCare", "DATE_FM", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "DELIVERY CATEGORY", "deliveryCategory", "SET_OF_CODES", "10", "5", "", List.of("R:routine (Shipped within 6 days)", "P:priority (Shipped within 24 hours)", "E:emergency (Received by patient within 24 hours)"), false));
    list.add(new FileManDD.FieldSpec("10.06", "RELEASED BY", "releasedBy", "POINTER", "10", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "RELEASE DATE", "releaseDate", "DATE_FM", "10", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "AUDIOLOGICAL ASSESSMENT DATE", "audiologicalAssessmentDate", "DATE_FM", "10", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "TYPE OF HEARING AID FITTING", "typeOfHearingAidFitting", "SET_OF_CODES", "11", "1", "", List.of("M:monaural", "B:binaural", "C:cros", "BC:bi-cros"), false));
    list.add(new FileManDD.FieldSpec("11.02", "AUTHORIZED USAGE", "authorizedUsage", "SET_OF_CODES", "11", "2", "", List.of("M:monaural wearer", "B:binaural wearer"), false));
    list.add(new FileManDD.FieldSpec("11.03", "ITEM TO BE REPLACED BY DDC?", "itemToBeReplacedByDdc", "SET_OF_CODES", "11", "3", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.04", "PROSTHETICS ORDER", "prostheticsOrder", "POINTER", "11", "4", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "LINE ITEM", "lineItem", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "MESSAGE DATE/TIME", "messageDateTime", "MULTIPLE", "201", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "AUTHORIZED HEARING AIDS", "authorizedHearingAids", "MULTIPLE", "301", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "STATION NUMBER-NAME", "stationNumberName", "STRING", "STA", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791810() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_791810_0(list);
    return new FileManDD.FileSchema("791810", "STATION ORDER", "^RMPF(791810,", List.copyOf(list));
  }

  private static void addFields_791810_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE ABBREVIATION", "typeAbbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT OR STATION", "patientOrStation", "SET_OF_CODES", "0", "3", "", List.of("P:PATIENT", "S:STATION"), false));
    list.add(new FileManDD.FieldSpec(".04", "MAXIMUM NUMBER OF ITEMS", "maximumNumberOfItems", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ORDER MESSAGE", "orderMessage", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISPLAY COSTS?", "displayCosts", "SET_OF_CODES", "0", "6", "", List.of("0:DO NOT DISPLAY COSTS", "1:DISPLAY COSTS"), false));
    list.add(new FileManDD.FieldSpec(".07", "INACTIVE", "inactive", "SET_OF_CODES", "0", "7", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".08", "SHORT NAME", "shortName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "NON-CONTRACT ITEMS", "nonContractItems", "SET_OF_CODES", "0", "9", "", List.of("0:DO NOT ALLOW NON-CONTRACT ITEMS", "1:ALLOW NON-CONTRACT ITEMS", "2:ASSUME NON-CONTRACT ITEMS"), false));
    list.add(new FileManDD.FieldSpec(".1", "ASK TO VIEW ADDRESS", "askToViewAddress", "SET_OF_CODES", "0", "10", "", List.of("0:ASK TO VIEW ADDRESS", "1:DO NOT ASK TO VIEW ADDRESS"), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM EDIT STRING", "itemEditString", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ITEM REQUIREMENTS STRING", "itemRequirementsString", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "SPECIAL REQUIREMENTS MODULE", "specialRequirementsModule", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EDIT FIELDS", "editFields", "MULTIPLE", "100", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PRODUCT GROUP(S)", "productGroupS", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "AVAILABLE TO ROES MENU #", "availableToRoesMenu", "MULTIPLE", "102", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "DISABILITIES ALLOWED", "disabilitiesAllowed", "MULTIPLE", "103", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791810_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_791810_1_0(list);
    return new FileManDD.FileSchema("791810.1", "ORDER TYPE", "^RMPF(791810.1,", List.copyOf(list));
  }

  private static void addFields_791810_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS NAME", "statusName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "INACTIVE STATUS", "inactiveStatus", "SET_OF_CODES", "0", "3", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".04", "SHORT NAME", "shortName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS CATEGORY", "statusCategory", "SET_OF_CODES", "0", "5", "", List.of("E:EDITABLE", "C:COMPLETE", "P:BEING PROCESSED"), false));
    list.add(new FileManDD.FieldSpec(".06", "SPECIAL STATUS EVALUATION", "specialStatusEvaluation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "NUMERIC CODE", "numericCode", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "PROCESSING ORDER", "processingOrder", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "APPLY TO PSAS?", "applyToPsas", "SET_OF_CODES", "0", "10", "", List.of("0:APPLIES TO PSAS", "1:DOES NOT APPLY TO PSAS"), false));
    list.add(new FileManDD.FieldSpec("101", "ACTION TO TRIGGER STATUS", "actionToTriggerStatus", "MULTIPLE", "101", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791810_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_791810_2_0(list);
    return new FileManDD.FileSchema("791810.2", "ORDER STATUS", "^RMPF(791810.2,", List.copyOf(list));
  }

  private static void addFields_791810_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISABILITY DX CODE", "disabilityDxCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "PRODUCT GROUP", "productGroup", "MULTIPLE", "101", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791810_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_791810_3_0(list);
    return new FileManDD.FileSchema("791810.3", "DISABILITY", "^RMPF(791810.3,", List.copyOf(list));
  }

  private static void addFields_791810_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DETERMINED BY PSAS", "determinedByPsas", "SET_OF_CODES", "0", "3", "", List.of("0:NOT DETERMINED BY PSAS", "1:DETERMINED BY PSAS"), false));
  }

  private static FileManDD.FileSchema buildSchema_791810_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_791810_4_0(list);
    return new FileManDD.FileSchema("791810.4", "ROES ELIGIBILITY", "^RMPF(791810.4,", List.copyOf(list));
  }

  private static void addFields_791810_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MENU DESIGNATION", "menuDesignation", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "OPTION FILE MENU", "optionFileMenu", "POINTER", "0", "3", "19", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791810_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_791810_5_0(list);
    return new FileManDD.FileSchema("791810.5", "ROES MENU", "^RMPF(791810.5,", List.copyOf(list));
  }

  private static void addFields_791810_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_791810_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_791810_6_0(list);
    return new FileManDD.FileSchema("791810.6", "ORDER DELAY REASONS", "^RMPF(791810.6,", List.copyOf(list));
  }

  private static void addFields_791811_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM NAME", "itemName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAKE", "make", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRODUCT GROUP", "productGroup", "POINTER", "0", "3", "791811.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "COST", "cost", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NSN", "nsn", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CURRENT MARKUP", "currentMarkup", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REQUIRES SECOND BATTERY TYPE", "requiresSecondBatteryType", "SET_OF_CODES", "0", "7", "", List.of("0:TWO BATTERY TYPES NOT ALLOWED", "1:TWO BATTERY TYPES ALLOWED"), false));
    list.add(new FileManDD.FieldSpec(".08", "UNIT OF ISSUE", "unitOfIssue", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "AMIS CODE FOR PROSTHETICS", "amisCodeForProsthetics", "SET_OF_CODES", "0", "9", "", List.of("01 A:AIDS FOR THE BLIND UNDER $5000", "01 B:AIDS FOR THE BLIND OVER $5000", "08:FLEX-ORTHO", "20:PROSTHETIC SOCKS & HOSE", "14 C:SCROTAL SUPPORT", "13 K:EQUIPMENT, ALL OTHER"), false));
    list.add(new FileManDD.FieldSpec("101", "COMPONENT", "component", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "BATTERY TYPE", "batteryType", "MULTIPLE", "102", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "INACTIVE", "inactive", "SET_OF_CODES", "I", "1", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_791811_0(list);
    return new FileManDD.FileSchema("791811", "REMOTE INVENTORY PRODUCT", "^RMPF(791811,", List.copyOf(list));
  }

  private static void addFields_791811_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRODUCT GROUP", "productGroup", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAY USE BATTERIES", "mayUseBatteries", "SET_OF_CODES", "0", "3", "", List.of("0:MAY NOT USE BATTERIES", "1:MAY USE BATTERIES"), false));
    list.add(new FileManDD.FieldSpec("101", "ROES MENUS ALLOWED", "roesMenusAllowed", "MULTIPLE", "101", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_791811_1_0(list);
    return new FileManDD.FileSchema("791811.1", "REMOTE PRODUCT GROUP", "^RMPF(791811.1,", List.copyOf(list));
  }

  private static void addFields_791811_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPONENT NAME", "componentName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ORDER CODE", "orderCode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "AVAILABLE W/BUNDLED PRICING", "availableWBundledPricing", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "AVAIL WITH EXTRA COMP ORDER", "availWithExtraCompOrder", "SET_OF_CODES", "0", "5", "", List.of("1:NO", "0:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_791811_2_0(list);
    return new FileManDD.FileSchema("791811.2", "HEARING AID COMPONENTS", "^RMPF(791811.2,", List.copyOf(list));
  }

  private static void addFields_791811_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATTERY NAME", "batteryName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_791811_3_0(list);
    return new FileManDD.FileSchema("791811.3", "BATTERY", "^RMPF(791811.3,", List.copyOf(list));
  }

  private static void addFields_791811_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791811_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_791811_4_0(list);
    return new FileManDD.FileSchema("791811.4", "REMOTE PROSTHETIC ITEM BRANDS", "^RMPF(791811.4,", List.copyOf(list));
  }

  private static void addFields_791812_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY DATE/TIME", "entryDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS OF BATCH", "statusOfBatch", "SET_OF_CODES", "0", "2", "", List.of("1:OPEN", "2:CLOSED", "3:TRANSMITTED", "4:QUEUED FOR TRANSMISSION"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE/TIME CLOSED", "dateTimeClosed", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "# ACTIVE IN BATCH", "activeInBatch", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CLOSED BY", "closedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TRANSMISSION MESSAGE", "transmissionMessage", "POINTER", "0", "6", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TRANSMISSION DATE/TIME", "transmissionDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "STATION NUMBER", "stationNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ALLOCIATED MENU", "allociatedMenu", "POINTER", "0", "9", "791810.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TASK NUMBER OF AUTO-QUEUE", "taskNumberOfAutoQueue", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ORDER", "order", "MULTIPLE", "101", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791812() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_791812_0(list);
    return new FileManDD.FileSchema("791812", "TRANSMISSION BATCH", "^RMPF(791812,", List.copyOf(list));
  }

  private static void addFields_791813_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATION", "station", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ALLOW FREE TEXT ADDRESS", "allowFreeTextAddress", "SET_OF_CODES", "0", "2", "", List.of("1:ALLOW FREE TEXT ADDRESS", "0:DON'T ALLOW FREE TEXT ADDRESS"), false));
    list.add(new FileManDD.FieldSpec(".03", "TRANSMISSION QUEUE OPTIONS", "transmissionQueueOptions", "SET_OF_CODES", "0", "3", "", List.of("I:immediate queue of batch", "S:standard queue time for batch", "C:choose queue time for batch", "A:auto-queue batch"), false));
    list.add(new FileManDD.FieldSpec(".04", "STANDARD QUEUE TIME FOR BATCH", "standardQueueTimeForBatch", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MULTIPLE STATION ORDERS", "multipleStationOrders", "SET_OF_CODES", "0", "5", "", List.of("1:MULTIPLE STATIONS", "0:ONE STATION"), false));
    list.add(new FileManDD.FieldSpec(".06", "ALLOW MULTIPLE APPROVAL", "allowMultipleApproval", "SET_OF_CODES", "0", "6", "", List.of("1:ALLOW MULTIPLE APPROVAL", "0:DO NOT ALLOW MULTIPLE APPROVAL"), false));
    list.add(new FileManDD.FieldSpec(".07", "APPROVAL PROCESS", "approvalProcess", "SET_OF_CODES", "0", "7", "", List.of("S:supervisors only", "A:audiologists and supervisors"), false));
    list.add(new FileManDD.FieldSpec(".08", "ELIGIBILITY EDIT CAPABILITY", "eligibilityEditCapability", "SET_OF_CODES", "0", "8", "", List.of("0:NO EDIT OF DHCP ELIGIBILITY", "1:EDIT OF DHCP ELIGIBILITY BY SUPERVISOR", "2:EDIT OF DHCP ELIGIBILITY BY ANYONE"), false));
    list.add(new FileManDD.FieldSpec(".09", "DISPLAY ERRORS ON MENU ENTRY", "displayErrorsOnMenuEntry", "SET_OF_CODES", "0", "9", "", List.of("0:DO NOT DISPLAY ERRORS", "1:DISPLAY ERRORS"), false));
    list.add(new FileManDD.FieldSpec(".1", "ORDER DELIVERY ROUTING", "orderDeliveryRouting", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "CERTIFICATION APPROVAL", "certificationApproval", "SET_OF_CODES", "0", "11", "", List.of("0:ANY USER CAN CERTIFY", "1:AUDIOLOGISTS & SUPERVISORS", "2:SUPERVISORS ONLY"), false));
    list.add(new FileManDD.FieldSpec(".12", "ISSUE APPROVAL", "issueApproval", "SET_OF_CODES", "0", "12", "", List.of("0:ANY USER CAN ISSUE", "1:AUDIOLOGISTS & SUPERVISORS", "2:SUPERVISORS ONLY"), false));
    list.add(new FileManDD.FieldSpec(".13", "PSAS ELIGIBILITY DETERMINATION", "psasEligibilityDetermination", "SET_OF_CODES", "0", "13", "", List.of("0:ALLOW REQUESTS TO PSAS", "1:DO NOT ALLOW REQUESTS TO PSAS"), false));
    list.add(new FileManDD.FieldSpec("1.01", "# OF DAYS TO SAVE INCOMPLETE", "ofDaysToSaveIncomplete", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "# OF DAYS TO SAVE DISAPPROVED", "ofDaysToSaveDisapproved", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "# OF DAYS TO SAVE ERRORS", "ofDaysToSaveErrors", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "# OF DAYS TO SAVE COMPLETE", "ofDaysToSaveComplete", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "# OF DAYS TO SAVE REJECTS", "ofDaysToSaveRejects", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "# OF DAYS TO SAVE CANCELS", "ofDaysToSaveCancels", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "EXTENDED CLINIC", "extendedClinic", "POINTER", "2", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "EXTENDED CLINIC ROUTING", "extendedClinicRouting", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "LAST USER TO RUN PURGE", "lastUserToRunPurge", "POINTER", "2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "LAST DATE PURGE WAS RUN", "lastDatePurgeWasRun", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "ALLOW FREE TEXT ADDRESS", "allowFreeTextAddress2", "SET_OF_CODES", "10", "2", "", List.of("1:ALLOW FREE TEXT ADDRESS", "0:DON'T ALLOW FREE TEXT ADDRESS"), false));
    list.add(new FileManDD.FieldSpec("10.03", "TRANSMISSION QUEUE OPTIONS", "transmissionQueueOptions2", "SET_OF_CODES", "10", "3", "", List.of("I:immediate queue of batch", "S:standard queue time for batch", "C:choose queue time for batch", "A:auto-queue of batch"), false));
    list.add(new FileManDD.FieldSpec("10.04", "STANDARD QUEUE TIME FOR BATCH", "standardQueueTimeForBatch2", "DATE_FM", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "MULTIPLE STATION ORDERS", "multipleStationOrders2", "SET_OF_CODES", "10", "5", "", List.of("1:MULITPLE STATIONS", "0:ONE STATION"), false));
    list.add(new FileManDD.FieldSpec("10.06", "ALLOW MULTIPLE APPROVAL", "allowMultipleApproval2", "SET_OF_CODES", "10", "6", "", List.of("0:DO NOT REQUIRE APPROVAL OF ORDERS", "1:REQUIRE APPROVAL OF ORDERS", "2:REQUIRE APPROVAL AND ALLOW MULTIPLE APPROVAL"), false));
    list.add(new FileManDD.FieldSpec("10.07", "APPROVAL PROCESS", "approvalProcess2", "SET_OF_CODES", "10", "7", "", List.of("S:supervisors only", "A:all PSAS staff", "N:no approval required"), false));
    list.add(new FileManDD.FieldSpec("10.08", "ELIGIBILITY EDIT CAPABILITY", "eligibilityEditCapability2", "SET_OF_CODES", "10", "8", "", List.of("0:NO EDIT OF DHCP ELIGIBILITY", "1:EDIT OF DHPC ELIGIBILITY BY SUPERVISOR", "2:EDIT OF DHCP ELIGIBILITY BY ANYONE"), false));
    list.add(new FileManDD.FieldSpec("10.09", "DISPLAY ERRORS ON MENU ENTRY", "displayErrorsOnMenuEntry2", "SET_OF_CODES", "10", "9", "", List.of("0:DO NOT DISPLAY ERRORS", "1:DISPLAY ERRORS"), false));
    list.add(new FileManDD.FieldSpec("10.1", "ORDER DELIVERY ROUTING", "orderDeliveryRouting2", "STRING", "10", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.01", "# OF DAYS TO SAVE INCOMPLETE", "ofDaysToSaveIncomplete2", "NUMBER", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.02", "# OF DAYS TO SAVE DISAPPROVED", "ofDaysToSaveDisapproved2", "NUMBER", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.03", "# OF DAYS TO SAVE ERRORS", "ofDaysToSaveErrors2", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.04", "# OF DAYS TO SAVE COMPLETE", "ofDaysToSaveComplete2", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.05", "# OF DAYS TO SAVE REJECTS", "ofDaysToSaveRejects2", "NUMBER", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.06", "# OF DAYS TO SAVE CANCELS", "ofDaysToSaveCancels2", "NUMBER", "11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "STAFF DESIGNATION", "staffDesignation", "MULTIPLE", "101", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_791813() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(39);
    addFields_791813_0(list);
    return new FileManDD.FileSchema("791813", "REMOTE ORDER/ENTRY PARAMETER", "^RMPF(791813,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(791811) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String itemName,
      String make,
      String productGroup,
      Double cost,
      String nsn,
      Double currentMarkup,
      String requiresSecondBatteryType,
      Double unitOfIssue,
      String amisCodeForProsthetics,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "791811",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (itemName != null && !itemName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, itemName);
      if (make != null && !make.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, make);
      if (productGroup != null && !productGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, productGroup);
      if (cost != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(cost));
      if (nsn != null && !nsn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, nsn);
      if (currentMarkup != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(currentMarkup));
      if (requiresSecondBatteryType != null && !requiresSecondBatteryType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, requiresSecondBatteryType);
      if (unitOfIssue != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(unitOfIssue));
      if (amisCodeForProsthetics != null && !amisCodeForProsthetics.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, amisCodeForProsthetics);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("I", k -> new LinkedHashMap<>()).put(1, inactive);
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
      return new State(id, "RMPF", 248, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rmpf-248-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rmpf-248-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rmpf-248-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RMPF248Entity(EventSourcedEntityContext context) {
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

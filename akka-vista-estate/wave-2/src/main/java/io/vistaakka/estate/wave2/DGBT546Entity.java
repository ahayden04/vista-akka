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
 *   Prefix: DGBT | Name: BENEFICIARY TRAVEL | ^DIC(9.4) IEN: 546 | Wave: 2
 *   Owned FileMan Files: 16 (16 with live ^DD schemas, 357 total ^DD fields) | Primary File: #392 (^DGBT(392,)
 *   Mapped RPCs: 1 | MUMPS Routines: 67
 */
@Component(id = "vista-dgbt-546")
public class DGBT546Entity extends EventSourcedEntity<DGBT546Entity.State, DGBT546Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("392:^DGBT(392,", "392.1:^DGBT(392.1,", "392.2:^DGBT(392.2,", "392.3:^DGBT(392.3,", "392.31:^DGBT(392.31,", "392.4:^DGBT(392.4,", "392.41:^DGBT(392.41,", "392.42:^DGBT(392.42,", "392.43:^DGBT(392.43,", "392.51:^DGBT(392.51,", "392.6:^DGBT(392.6,", "392.7:^DGBT(392.7,", "392.8:^DGBT(392.8,", "392.9:^DGBT(392.9,", "43:^DG(43,", "43.1:^DG(43.1,");
  public static final List<String> MAPPED_RPCS = List.of("DGBT CLAIM DEDUCTIBLE PAID");
  public static final String PRIMARY_FILE_NUM = "392";
  public static final int DD_FILES_TYPED = 16;
  public static final int DD_FIELDS_TYPED = 357;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("392", buildSchema_392());
    map.put("392.1", buildSchema_392_1());
    map.put("392.2", buildSchema_392_2());
    map.put("392.3", buildSchema_392_3());
    map.put("392.31", buildSchema_392_31());
    map.put("392.4", buildSchema_392_4());
    map.put("392.41", buildSchema_392_41());
    map.put("392.42", buildSchema_392_42());
    map.put("392.43", buildSchema_392_43());
    map.put("392.51", buildSchema_392_51());
    map.put("392.6", buildSchema_392_6());
    map.put("392.7", buildSchema_392_7());
    map.put("392.8", buildSchema_392_8());
    map.put("392.9", buildSchema_392_9());
    map.put("43", buildSchema_43());
    map.put("43.1", buildSchema_43_1());
    return Map.copyOf(map);
  }

  private static void addFields_392_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Claim DATE/TIME", "claimDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ELIGIBILITY", "eligibility", "POINTER", "0", "3", "8", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SC PERCENTAGE", "scPercentage", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CERTIFICATION DATE", "certificationDate", "POINTER", "0", "5", "392.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACCOUNT", "account", "POINTER", "0", "6", "392.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "CARRIER", "carrier", "POINTER", "0", "7", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "MOST ECON. COST", "mostEconCost", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEDUCTIBLE AMOUNT", "deductibleAmount", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AMOUNT PAYABLE", "amountPayable", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DIVISION", "division", "POINTER", "0", "11", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "WHO ENTERED INTO FILE", "whoEnteredIntoFile", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE ENTERED INTO THE FILE", "dateEnteredIntoTheFile", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COREFLS CARRIER", "coreflsCarrier", "POINTER", "0", "14", "392.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PLACE OF DEPARTURE [LINE 1]", "placeOfDepartureLine1", "STRING", "D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PLACE OF DEPARTURE [LINE 2]", "placeOfDepartureLine2", "STRING", "D", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PLACE OF DEPARTURE [LINE 3]", "placeOfDepartureLine3", "STRING", "D", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CITY OF DEPARTURE", "cityOfDeparture", "STRING", "D", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.1", "STATE OF DEPARTURE", "stateOfDeparture", "POINTER", "D", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.2", "ZIP CODE/DEPARTURE", "zipCodeDeparture", "STRING", "D", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESTINATION [LINE 1]", "destinationLine1", "STRING", "T", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DESTINATION [LINE 2]", "destinationLine2", "STRING", "T", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DESTINATION [LINE 3]", "destinationLine3", "STRING", "T", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CITY OF DESTINATION", "cityOfDestination", "STRING", "T", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.1", "STATE OF DESTINATION", "stateOfDestination", "POINTER", "T", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.2", "ZIP CODE/DESTINATION", "zipCodeDestination", "STRING", "T", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ONE WAY/ROUND TRIP", "oneWayRoundTrip", "SET_OF_CODES", "M", "1", "", List.of("1:ONE WAY", "2:ROUND TRIP"), true));
    list.add(new FileManDD.FieldSpec("32", "MILEAGE/ONE WAY", "mileageOneWay", "NUMBER", "M", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("33", "TOTAL MILEAGE AMOUNT", "totalMileageAmount", "NUMBER", "M", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MEALS & LODGING", "mealsLodging", "NUMBER", "M", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "FERRY, BRIDGES, ETC.", "ferryBridgesEtc", "NUMBER", "M", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "AUTHORIZING PERSON", "authorizingPerson", "POINTER", "A", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "ATTENDANT/PAYEE", "attendantPayee", "STRING", "A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "C&P REVIEW VISIT", "cPReviewVisit", "SET_OF_CODES", "A", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43.1", "BT CLAIM ELIGIBILITY CODE", "btClaimEligibilityCode", "POINTER", "1", "2", "392.41", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.2", "BT CLAIM ELIGIBILITY ADDITION", "btClaimEligibilityAddition", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43.4", "SC APPOINTMENT", "scAppointment", "SET_OF_CODES", "A", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43.5", "QUALIFIED APPOINTMENT", "qualifiedAppointment", "SET_OF_CODES", "A", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("44", "MODE OF TRANSPORTATION", "modeOfTransportation", "POINTER", "A", "4", "392.43", List.of(), true));
    list.add(new FileManDD.FieldSpec("45", "DENIAL LETTER ISSUED", "denialLetterIssued", "SET_OF_CODES", "A", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("45.1", "DENIAL LETTER ISSUED DATE", "denialLetterIssuedDate", "DATE_FM", "A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.2", "CLAIM DENIED", "claimDenied", "SET_OF_CODES", "A", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("45.3", "DATE CLAIM DENIED", "dateClaimDenied", "DATE_FM", "A", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.4", "CLAIM DENIED REASON", "claimDeniedReason", "POINTER", "A", "10", "392.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REMARKS", "remarks", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "BUS PASS OR TICKET", "busPassOrTicket", "SET_OF_CODES", "B", "1", "", List.of("P:PASS", "T:TICKET"), false));
    list.add(new FileManDD.FieldSpec("53", "BUS PASS EXPIRATION DATE", "busPassExpirationDate", "DATE_FM", "B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "COMMON CARRIER DATE REIMBURSED", "commonCarrierDateReimbursed", "DATE_FM", "C", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55", "COMMON CARRIER FEE", "commonCarrierFee", "NUMBER", "C", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("55.1", "COMMON CARRIER REQUIRED", "commonCarrierRequired", "SET_OF_CODES", "C", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("56", "TYPE OF CLAIM", "typeOfClaim", "SET_OF_CODES", "0", "15", "", List.of("M:MILEAGE", "S:SPECIAL MODE"), true));
    list.add(new FileManDD.FieldSpec("57", "SPECIAL MODE OF TRANSPORTATION", "specialModeOfTransportation", "POINTER", "SP", "1", "392.42", List.of(), true));
    list.add(new FileManDD.FieldSpec("58", "INVOICE NUMBER", "invoiceNumber", "STRING", "SP", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("59", "DATE INVOICE RECEIVED", "dateInvoiceReceived", "DATE_FM", "SP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "TOTAL INVOICE AMOUNT", "totalInvoiceAmount", "NUMBER", "SP", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("61", "BASE RATE FEE", "baseRateFee", "NUMBER", "SP", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("62", "MILEAGE FEE", "mileageFee", "NUMBER", "SP", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("63", "NO SHOW/NO LOAD FEE", "noShowNoLoadFee", "NUMBER", "SP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "WAIT TIME FEE", "waitTimeFee", "NUMBER", "SP", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "EXTRA CREW FEE", "extraCrewFee", "NUMBER", "SP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "SPECIAL EQUIPMENT FEE", "specialEquipmentFee", "NUMBER", "SP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "SPECIAL MODE RT/ONE-WAY", "specialModeRtOneWay", "SET_OF_CODES", "SP", "11", "", List.of("R:ROUND TRIP", "O:ONE WAY"), true));
    list.add(new FileManDD.FieldSpec("68", "SPECIAL MODE TOTAL MILES", "specialModeTotalMiles", "NUMBER", "SP", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("69", "OTHER SM TRANSPORTATION", "otherSmTransportation", "STRING", "SP", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PRE-AUTHORIZED", "preAuthorized", "SET_OF_CODES", "SP", "13", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("71", "SPECIAL MODE VENDOR", "specialModeVendor", "POINTER", "SP", "14", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("72", "SPECIAL MODE OTHER REMARKS", "specialModeOtherRemarks", "STRING", "SP", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "SP MODE DEPARTURE ADDRESS1", "spModeDepartureAddress1", "STRING", "SPAD", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("74", "SP MODE DEPARTURE ADDRESS2", "spModeDepartureAddress2", "STRING", "SPAD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "SP MODE DEPARTURE CITY", "spModeDepartureCity", "STRING", "SPAD", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("76", "SP MODE DEPARTURE STATE", "spModeDepartureState", "POINTER", "SPAD", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("77", "SP MODE DEPARTURE ZIP CODE", "spModeDepartureZipCode", "STRING", "SPAD", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("78", "SP MODE DESTINATION 1", "spModeDestination1", "STRING", "SPAD", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("79", "SP MODE DESTINATION 2", "spModeDestination2", "STRING", "SPAD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SP MODE DESTINATION 3", "spModeDestination3", "STRING", "SPAD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SP MODE DESTINATION CITY", "spModeDestinationCity", "STRING", "SPAD", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("82", "SP MODE DESTINATION STATE", "spModeDestinationState", "POINTER", "SPAD", "10", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("83", "SP MODE DESTINATION ZIP CODE", "spModeDestinationZipCode", "STRING", "SPAD", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("84", "PRE-AUTHORIZED BY", "preAuthorizedBy", "POINTER", "SP", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "SPECIAL MODE CLAIM AUTHORIZED", "specialModeClaimAuthorized", "SET_OF_CODES", "SP", "15", "", List.of("1:YES", "0:NO"), false));
  }

  private static void addFields_392_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("86", "DATE/TIME AUTHORIZED", "dateTimeAuthorized", "DATE_FM", "SP", "17", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(81);
    addFields_392_0(list);
    addFields_392_1(list);
    return new FileManDD.FileSchema("392", "BENEFICIARY TRAVEL CLAIM", "^DGBT(392,", List.copyOf(list));
  }

  private static void addFields_392_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CITY OR TOWN", "cityOrTown", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATE", "state", "POINTER", "0", "2", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT MILEAGE", "defaultMileage", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ZIP", "zip", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "* ADDITIONAL INFORMATION", "additionalInformation", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "* MOST ECON/PUBLIC TRANS. COST", "mostEconPublicTransCost", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DIVISION MILEAGE", "divisionMileage", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_392_1_0(list);
    return new FileManDD.FileSchema("392.1", "BENEFICIARY TRAVEL DISTANCE", "^DGBT(392.1,", List.copyOf(list));
  }

  private static void addFields_392_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE CERTIFIED", "dateCertified", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ELIGIBLE", "eligible", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("4", "AMOUNT CERTIFIED", "amountCertified", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EDITED BY", "editedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LAST EDITED", "lastEdited", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ADDRESS LINE [1]", "addressLine1", "STRING", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ADDRESS LINE [2]", "addressLine2", "STRING", "A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ADDRESS LINE [3]", "addressLine3", "STRING", "A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CITY", "city", "STRING", "A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATE", "state", "POINTER", "A", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ZIP", "zip", "STRING", "A", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COUNTY CODE", "countyCode", "STRING", "A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MEANS TEST STATUS", "meansTestStatus", "STRING", "A", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PRIMARY ELIGIBILITY", "primaryEligibility", "STRING", "A", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_392_2_0(list);
    return new FileManDD.FileSchema("392.2", "BENEFICIARY TRAVEL CERTIFICATION", "^DGBT(392.2,", List.copyOf(list));
  }

  private static void addFields_392_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCOUNT", "account", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCOUNT NUMBER", "accountNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE DATE", "activeDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACCOUNT TYPE", "accountType", "SET_OF_CODES", "0", "5", "", List.of("1:EMERGENCIES", "2:INTERFACILITY", "3:SPECIAL MODE", "4:ALL OTHER", "5:C&P EXAMS"), true));
  }

  private static FileManDD.FileSchema buildSchema_392_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_392_3_0(list);
    return new FileManDD.FileSchema("392.3", "BENEFICIARY TRAVEL ACCOUNT", "^DGBT(392.3,", List.copyOf(list));
  }

  private static void addFields_392_31_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "VENDOR NUMBER", "vendorNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SITE CODE", "siteCode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TAX ID", "taxId", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "AREA CODE", "areaCode", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PHONE", "phone", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FAX AREA CODE", "faxAreaCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FAX NUMBER", "faxNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ADDRESS 1", "address1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ADDRESS 2", "address2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "ADDRESS 3", "address3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CITY", "city", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "STATE", "state", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "ZIP CODE", "zipCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "LAST UPDATED DATE", "lastUpdatedDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "INACTIVE DATE", "inactiveDate", "DATE_FM", "3", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_31() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_392_31_0(list);
    return new FileManDD.FileSchema("392.31", "LOCAL VENDOR", "^DGBT(392.31,", List.copyOf(list));
  }

  private static void addFields_392_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "MODE OF TRANSPORTATION", "modeOfTransportation", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_392_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_392_4_0(list);
    return new FileManDD.FileSchema("392.4", "BENEFICIARY TRAVEL MODE OF TRANSPORTATION", "^DGBT(392.4,", List.copyOf(list));
  }

  private static void addFields_392_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BT ELIGIBILITY CODE", "btEligibilityCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BT ELIGIBILITY CODE NAME", "btEligibilityCodeName", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_392_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_392_41_0(list);
    return new FileManDD.FileSchema("392.41", "BT CLAIM ELIGIBILITY CODE", "^DGBT(392.41,", List.copyOf(list));
  }

  private static void addFields_392_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_392_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_392_42_0(list);
    return new FileManDD.FileSchema("392.42", "BT SPECIAL MODE OF TRANSPORTATION", "^DGBT(392.42,", List.copyOf(list));
  }

  private static void addFields_392_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODE OF TRANSPORTATION", "modeOfTransportation", "STRING", "0", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_392_43_0(list);
    return new FileManDD.FileSchema("392.43", "BT COMMON CARRIER MODE OF TRANSPORTATION", "^DGBT(392.43,", List.copyOf(list));
  }

  private static void addFields_392_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AUDIT", "audit", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAME", "name", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTION", "action", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_392_51_0(list);
    return new FileManDD.FileSchema("392.51", "BENEFICIARY TRAVEL DASHBOARD AUDIT", "^DGBT(392.51,", List.copyOf(list));
  }

  private static void addFields_392_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MILEAGE LETTER TEXT PART 1", "mileageLetterTextPart1", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MILEAGE LETTER TEXT PART 2", "mileageLetterTextPart2", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SP MODE LETTER TEXT PART 1", "spModeLetterTextPart1", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SP MODE LETTER TEXT PART 2", "spModeLetterTextPart2", "WORD_PROCESSING", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_392_6_0(list);
    return new FileManDD.FileSchema("392.6", "BENEFICIARY TRAVEL DENIAL LETTERS", "^DGBT(392.6,", List.copyOf(list));
  }

  private static void addFields_392_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WAIVER REQUEST DATE AND TIME", "waiverRequestDateAndTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "WAIVER STATUS", "waiverStatus", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("4", "GRANTED/DENIED BY", "grantedDeniedBy", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "WAIVER APPROVAL/DENIAL DATE", "waiverApprovalDenialDate", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "WAIVER ENTERED BY", "waiverEnteredBy", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "WAIVER REMARKS", "waiverRemarks", "STRING", "RMK", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "DELETION DATE", "deletionDate", "DATE_FM", "DEL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "WAIVER DELETED BY", "waiverDeletedBy", "POINTER", "DEL", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "DELETION REMARKS", "deletionRemarks", "STRING", "DEL", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_392_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_392_7_0(list);
    return new FileManDD.FileSchema("392.7", "BENEFICIARY TRAVEL MANUAL DEDUCTIBLE WAIVER", "^DGBT(392.7,", List.copyOf(list));
  }

  private static void addFields_392_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DENIAL REASON", "denialReason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_392_8_0(list);
    return new FileManDD.FileSchema("392.8", "BENEFICIARY TRAVEL DENIAL REASONS", "^DGBT(392.8,", List.copyOf(list));
  }

  private static void addFields_392_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BT PATIENT", "btPatient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ALTERNATE INCOME", "alternateIncome", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_392_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_392_9_0(list);
    return new FileManDD.FileSchema("392.9", "BT PATIENT ALTERNATE INCOME", "^DGBT(392.9,", List.copyOf(list));
  }

  private static void addFields_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HEMODIALYSIS WARD", "hemodialysisWard", "POINTER", "0", "4", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SYSTEM TIMEOUT", "systemTimeout", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DAYS TO MAINTAIN G&L CORR", "daysToMaintainGLCorr", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TIME FOR LATE DISPOSITION", "timeForLateDisposition", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPPLEMENTAL 10/10", "supplemental1010", "SET_OF_CODES", "0", "8", "", List.of("1:DO NOT PRINT WITH 10 10", "0:PRINT WITH 10 10"), false));
    list.add(new FileManDD.FieldSpec("8", "PRINT DRUG PROFILES WITH 10-10", "printDrugProfilesWith1010", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT PTF MESSAGE PRINTER", "defaultPtfMessagePrinter", "STRING", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "PRINT PTF MESSAGES?", "printPtfMessages", "SET_OF_CODES", "0", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9.6", "AUTOMATIC PTF MESSAGES?", "automaticPtfMessages", "SET_OF_CODES", "0", "40", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLIEST DATE FOR G&L", "earliestDateForGL", "DATE_FM", "GL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MULTIDIVISION MED CENTER?", "multidivisionMedCenter", "SET_OF_CODES", "GL", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("12", "MEDICAL CENTER NAME", "medicalCenterName", "POINTER", "GL", "3", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "AFFILIATED", "affiliated", "SET_OF_CODES", "GL", "4", "", List.of("0:NO", "1:YES", "2:INTERMEDIATE"), true));
    list.add(new FileManDD.FieldSpec("14", "*HONEYWELL SITE", "honeywellSite", "SET_OF_CODES", "H", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "NURSING HOME WARDS?", "nursingHomeWards", "SET_OF_CODES", "0", "20", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "DOMICILIARY WARDS?", "domiciliaryWards", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "USE HINQ INQUIRY?", "useHinqInquiry", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "EMBOSSERS ON-LINE", "embossersOnLine", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "USE CLOSEST PRINTER", "useClosestPrinter", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "DEFAULT CODE SHEET PRINTER", "defaultCodeSheetPrinter", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "VIEW CHECK OUT INFO DEFAULT", "viewCheckOutInfoDefault", "SET_OF_CODES", "0", "32", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("33", "DAYS TO MAINTAIN SENSITIVITY", "daysToMaintainSensitivity", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SHOW STATUS SCREEN", "showStatusScreen", "SET_OF_CODES", "0", "34", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("37", "CONSISTENCY CHECKER ON?", "consistencyCheckerOn", "SET_OF_CODES", "0", "37", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("38", "ABBREVIATED PATIENT INQUIRY?", "abbreviatedPatientInquiry", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "ASK DEVICE IN REGISTRATION", "askDeviceInRegistration", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "RUN CO-PAY SOFTWARE?", "runCoPaySoftware", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("42", "PRINT HEALTH SUMMARY?", "printHealthSummary", "SET_OF_CODES", "0", "42", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("43", "DEFAULT HEALTH SUMMARY", "defaultHealthSummary", "POINTER", "0", "43", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "CHOICE OF DRUG PROFILE TYPE?", "choiceOfDrugProfileType", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEFAULT TYPE OF DRUG PROFILE", "defaultTypeOfDrugProfile", "SET_OF_CODES", "0", "45", "", List.of("A:ACTION", "I:INFORMATIONAL"), false));
    list.add(new FileManDD.FieldSpec("46", "DAYS TO UPDATE MEDICAID", "daysToUpdateMedicaid", "NUMBER", "0", "46", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PRINT ENCOUNTER FORM AT REG.", "printEncounterFormAtReg", "SET_OF_CODES", "0", "47", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("48", "DEFAULT EF PRINTER", "defaultEfPrinter", "STRING", "0", "48", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "G&L STARTED", "gLStarted", "DATE_FM", "GLS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "RECALC STARTED", "recalcStarted", "DATE_FM", "GLS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "RECALC UP TO", "recalcUpTo", "DATE_FM", "GLS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ZTSK(RECALC)", "ztskRecalc", "NUMBER", "GLS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SCHEDULED(RECALC)", "scheduledRecalc", "DATE_FM", "GLS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "CPU(RECALC)", "cpuRecalc", "STRING", "GLS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTO RECALC LAST STARTED", "autoRecalcLastStarted", "DATE_FM", "GLS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "CPU(AUTO RECALC)", "cpuAutoRecalc", "STRING", "GLS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTO RECALC FINISHED", "autoRecalcFinished", "DATE_FM", "GLS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTO RECALC BACK TO", "autoRecalcBackTo", "DATE_FM", "GLS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "G&L LAST RUN", "gLLastRun", "DATE_FM", "GLS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "REGISTRATION TEMPLATE (LOCAL)", "registrationTemplateLocal", "POINTER", "0", "35", ".402", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "USE HIGH INTENSITY ON SCREENS?", "useHighIntensityOnScreens", "SET_OF_CODES", "0", "36", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "EXCLUDE WHICH TERMINAL TYPES?", "excludeWhichTerminalTypes", "MULTIPLE", "TERM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "CONSISTENCY PURGE STARTED", "consistencyPurgeStarted", "DATE_FM", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "CONSISTENCY PURGE LAST RAN", "consistencyPurgeLastRan", "DATE_FM", "CON", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "CONSISTENCY REBUILD STARTED", "consistencyRebuildStarted", "DATE_FM", "CON", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CONSISTENCY REBUILD LAST RAN", "consistencyRebuildLastRan", "DATE_FM", "CON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "CONSISTENCY UPDATE STARTED", "consistencyUpdateStarted", "DATE_FM", "CON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CONSISTENCY UPDATE LAST RAN", "consistencyUpdateLastRan", "DATE_FM", "CON", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "OVERDUE ABSENCE SEARCH DATE", "overdueAbsenceSearchDate", "DATE_FM", "CON", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("90", "PROVIDER CONVERSION", "providerConversion", "MULTIPLE", "PCON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "PROVIDER CONVERSION LOG", "providerConversionLog", "WORD_PROCESSING", "PCL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "NETWORK DAY", "networkDay", "DATE_FM", "HQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST NET-WORKDAY", "lastNetWorkday", "DATE_FM", "HQ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "GMT OFFSET", "gmtOffset", "NUMBER", "HQ", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NETWORK ENABLED", "networkEnabled", "SET_OF_CODES", "HQ", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("105", "BATCH PROCESSING ENABLED", "batchProcessingEnabled", "SET_OF_CODES", "HQ", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SUSPENSE FILE PENDING", "suspenseFilePending", "SET_OF_CODES", "HQ", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "AUTO-REQUEUE OF PROCESSING", "autoRequeueOfProcessing", "SET_OF_CODES", "HQ", "7", "", List.of("1:YES REQUEUE", "0:NO REQUEUEING"), false));
    list.add(new FileManDD.FieldSpec("108", "AUTO-REQUEUE LIMIT", "autoRequeueLimit", "NUMBER", "HQ", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "REQUEUE COUNTER", "requeueCounter", "NUMBER", "HQ", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "*TARGET ROUTING SYMBOL", "targetRoutingSymbol", "SET_OF_CODES", "HQ", "10", "", List.of("TGE:TGE (Philly)", "TGC:TGC (Hines)", "TGW:TGW (Austin)"), false));
    list.add(new FileManDD.FieldSpec("111", "MAILMAN INTERFACE", "mailmanInterface", "SET_OF_CODES", "HQ", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("112", "RDPC Time Difference", "rdpcTimeDifference", "NUMBER", "HQ", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASK MEDICAL CENTER DIVISION", "askMedicalCenterDivision", "SET_OF_CODES", "HQ", "14", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("140", "VADATS CODE", "vadatsCode", "MULTIPLE", "HQVD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "HINQ MAIL GROUP", "hinqMailGroup", "MULTIPLE", "HQMG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "HINQ NOMAIL GROUP", "hinqNomailGroup", "POINTER", "HQNMG", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "SCHEDULING VERSION", "schedulingVersion", "NUMBER", "SCLR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "SCHEDULING ARCHIVE DATE", "schedulingArchiveDate", "MULTIPLE", "SDAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "APPT SEARCH THRESHOLD", "apptSearchThreshold", "NUMBER", "SCLR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "PATIENT OR CLINIC", "patientOrClinic", "POINTER", "SCLR", "13", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "APPT. UPDATE MAIL GROUP", "apptUpdateMailGroup", "POINTER", "SCLR", "15", "3.8", List.of(), false));
  }

  private static void addFields_43_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("216", "NPCDB MAIL GROUP", "npcdbMailGroup", "POINTER", "SCLR", "16", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "LATE ACTIVITY MAIL GROUP", "lateActivityMailGroup", "POINTER", "SCLR", "17", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE CHECK OUT REQUIRED", "dateCheckOutRequired", "DATE_FM", "SCLR", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("224", "ALLOW UP-ARROW OUT OF CLASS.", "allowUpArrowOutOfClass", "SET_OF_CODES", "SCLR", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("226", "API ERRORS MAIL GROUP", "apiErrorsMailGroup", "POINTER", "SCLR", "26", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "API NOTIFICATIONS TO PROCESS", "apiNotificationsToProcess", "SET_OF_CODES", "SCLR", "27", "", List.of("E:ERRORS ONLY", "WE:WARNINGS & ERRORS", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("250", "MEANS TEST DATA", "meansTestData", "MULTIPLE", "MT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "*CARE COSTS", "careCosts", "MULTIPLE", "MT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "FISCAL YEAR", "fiscalYear", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.701", "CURRENT PIVOT ENTRY", "currentPivotEntry", "NUMBER", "HL7", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("391.7012", "SEND PIMS HL7 V2.2 MESSAGES", "sendPimsHl7V22Messages", "SET_OF_CODES", "HL7", "2", "", List.of("1:SEND", "0:STOP"), false));
    list.add(new FileManDD.FieldSpec("391.7013", "SEND PIMS HL7 V2.3 MESSAGES", "sendPimsHl7V23Messages", "SET_OF_CODES", "HL7", "3", "", List.of("1:SEND", "0:STOP", "2:SUSPEND"), false));
    list.add(new FileManDD.FieldSpec("391.7014", "CREATE MFU FOR RAI MDS", "createMfuForRaiMds", "SET_OF_CODES", "HL7", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("391.702", "PIVOT FILE DAYS TO RETAIN", "pivotFileDaysToRetain", "NUMBER", "HL7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("391.705", "RAI INTEGRATED SITE", "raiIntegratedSite", "SET_OF_CODES", "HL7", "5", "", List.of("0:NOT INTEGRATED", "1:INTEGRATED, SINGLE DB", "2:INTEGRATED, MULTIPLE DB"), false));
    list.add(new FileManDD.FieldSpec("401", "IRT BACKGROUND JOB LAST RUN", "irtBackgroundJobLastRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "DEATH GROUP", "deathGroup", "POINTER", "NOT", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("501", "NEW PATIENT GROUP", "newPatientGroup", "POINTER", "NOT", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "NAME CHANGE GROUP", "nameChangeGroup", "POINTER", "NOT", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("503", "SSN CHANGE GROUP", "ssnChangeGroup", "POINTER", "NOT", "4", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("504", "UNVERIFIED ADMIT GROUP", "unverifiedAdmitGroup", "POINTER", "NOT", "5", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "INCONSISTENCY EDIT GROUP", "inconsistencyEditGroup", "POINTER", "NOT", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("506", "NON-VETERAN ADMIT GROUP", "nonVeteranAdmitGroup", "POINTER", "NOT", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "OVERDUE ABSENCES GROUP", "overdueAbsencesGroup", "POINTER", "NOT", "8", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "PATIENT DELETED GROUP", "patientDeletedGroup", "POINTER", "NOT", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "SENSITIVE REC ACCESSED GROUP", "sensitiveRecAccessedGroup", "POINTER", "NOT", "10", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "SENSITIVITY REMOVED GROUP", "sensitivityRemovedGroup", "POINTER", "NOT", "11", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "AUTO RECALC GROUP", "autoRecalcGroup", "POINTER", "NOT", "12", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "MEANS TEST REQUIRED GROUP", "meansTestRequiredGroup", "POINTER", "NOT", "13", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "IRT SHORT FORM LIST GROUP", "irtShortFormListGroup", "POINTER", "NOT", "14", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "AMIS 420 STARTED", "amis420Started", "DATE_FM", "AMIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "AMIS 420 LAST COMPLETED", "amis420LastCompleted", "DATE_FM", "AMIS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("602", "AMIS 420 TASK NUMBER", "amis420TaskNumber", "NUMBER", "AMIS", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("603", "AMIS 420 STARTED BY", "amis420StartedBy", "POINTER", "AMIS", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("604", "AMIS 420 RUNNING", "amis420Running", "SET_OF_CODES", "AMIS", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("605", "PERIOD CHECKED", "periodChecked", "STRING", "AMIS", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "RUG BACKGROUND JOB LAST RUN", "rugBackgroundJobLastRun", "DATE_FM", "RUG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("701", "RUG17 CONVERSION DATE", "rug17ConversionDate", "DATE_FM", "RUG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "BT CERTIFYING OFFICIAL", "btCertifyingOfficial", "POINTER", "BT", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "BT OTHER EXPENSES ASKED", "btOtherExpensesAsked", "SET_OF_CODES", "BT", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("722", "USE TEMPORARY ADDRESS", "useTemporaryAddress", "SET_OF_CODES", "BT", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("723", "COREFLS ACTIVE", "coreflsActive", "SET_OF_CODES", "BT", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("800", "ROUTINE", "routine", "MULTIPLE", "ROU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*NAME OF UB82 SIGNER", "nameOfUb82Signer", "STRING", "UB82", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "*TITLE OF UB82 SIGNER", "titleOfUb82Signer", "STRING", "UB82", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "*CAN REVIEWER AUTHORIZE?", "canReviewerAuthorize", "SET_OF_CODES", "UB82", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("903", "*REMARK TO APPEAR ON EACH UB82", "remarkToAppearOnEachUb82", "STRING", "UB82", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "*FEDERAL TAX NUMBER", "federalTaxNumber", "STRING", "UB82", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("905", "*BLUE CROSS/SHIELD PROVIDER #", "blueCrossShieldProvider", "STRING", "UB82", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("906", "*UB82 CANCELLATION MAILGROUP", "ub82CancellationMailgroup", "POINTER", "UB82", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "*BILLING SUPERVISOR NAME", "billingSupervisorName", "POINTER", "UB82", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("908", "*UB82 DISAPPROVED MAILGROUP", "ub82DisapprovedMailgroup", "POINTER", "UB82", "9", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("909", "*PRINT '001' FOR TOTAL CHARGES", "print001ForTotalCharges", "SET_OF_CODES", "UB82", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("910", "*CAN INITIATOR REVIEW?", "canInitiatorReview", "SET_OF_CODES", "UB82", "11", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("911", "*AGENT CASHIER MAIL SYMBOL", "agentCashierMailSymbol", "STRING", "UB82-1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("912", "*AGENT CASHIER STREET ADDRESS", "agentCashierStreetAddress", "STRING", "UB82-1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "*AGENT CASHIER CITY", "agentCashierCity", "STRING", "UB82-1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914", "*AGENT CASHIER STATE", "agentCashierState", "POINTER", "UB82-1", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("915", "*AGENT CASHIER ZIP CODE", "agentCashierZipCode", "STRING", "UB82-1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916", "*AGENT CASHIER PHONE NUMBER", "agentCashierPhoneNumber", "STRING", "UB82-1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("917", "*UB-82 INITIALIZATION NUMBER", "ub82InitializationNumber", "STRING", "UB82", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("918", "*UB-82 BILL NUMBER ASSIGNMENT", "ub82BillNumberAssignment", "STRING", "UB82", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("919", "*MAS SERVICE POINTER", "masServicePointer", "POINTER", "UB82", "14", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("920", "*CANCELLATION REMARK FOR FISCA", "cancellationRemarkForFisca", "STRING", "UB82-1", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("921", "*CAN CLERK ENTER NON-PTF CODES", "canClerkEnterNonPtfCodes", "SET_OF_CODES", "UB82", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("922", "*ASK HINQ IN MCCR", "askHinqInMccr", "SET_OF_CODES", "UB82", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("923", "*USE OP CPT SCREEN", "useOpCptScreen", "SET_OF_CODES", "UB82", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("926", "*LAST MEANS TEST CONVERTED", "lastMeansTestConverted", "NUMBER", "MTC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("927", "*DATE MT CONVERSION STARTED", "dateMtConversionStarted", "DATE_FM", "MTC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("928", "*DATE MT CONVERSION COMPLETED", "dateMtConversionCompleted", "DATE_FM", "MTC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("999", "VERSION", "version", "NUMBER", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000.01", "G&L INITIALIZATION DATE", "gLInitializationDate", "DATE_FM", "G", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.02", "SSN FORMAT", "ssnFormat", "SET_OF_CODES", "G", "2", "", List.of("1:WHOLE SSN", "6:LAST FOUR"), true));
    list.add(new FileManDD.FieldSpec("1000.03", "MEANS TEST DISPLAY", "meansTestDisplay", "SET_OF_CODES", "G", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.04", "PATIENT'S TREATING SPECIALTY", "patientSTreatingSpecialty", "SET_OF_CODES", "G", "4", "", List.of("1:SHOW", "0:DON'T SHOW"), true));
    list.add(new FileManDD.FieldSpec("1000.05", "TWO/THREE COLUMN DISPLAY", "twoThreeColumnDisplay", "SET_OF_CODES", "G", "5", "", List.of("2:TWO", "3:THREE"), true));
    list.add(new FileManDD.FieldSpec("1000.06", "SHOW NON-MOVEMENTS ON G&L", "showNonMovementsOnGL", "SET_OF_CODES", "G", "6", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.07", "RECALCULATE FROM", "recalculateFrom", "DATE_FM", "G", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.08", "COUNT VIETNAM VETS REMAINING", "countVietnamVetsRemaining", "SET_OF_CODES", "G", "8", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1000.09", "COUNT OVER 65'S REMAINING", "countOver65SRemaining", "SET_OF_CODES", "G", "9", "", List.of("1:YES", "0:NO"), true));
  }

  private static void addFields_43_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1000.1", "DEFAULT TREATING SPECIALTY", "defaultTreatingSpecialty", "POINTER", "G", "10", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("1000.11", "TSR INITIALIZATION DATE", "tsrInitializationDate", "DATE_FM", "G", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.01", "PRE-REGISTRATION SORT", "preRegistrationSort", "SET_OF_CODES", "DGPRE", "1", "", List.of("P:PATIENT NAME", "S:MEDICAL SERVICE"), false));
    list.add(new FileManDD.FieldSpec("1100.02", "DAYS BETWEEN CALLS", "daysBetweenCalls", "NUMBER", "DGPRE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.03", "BACKGROUND JOB FUNCTION", "backgroundJobFunction", "SET_OF_CODES", "DGPRE", "3", "", List.of("D:DELETE ALL ENTRIES", "P:DELETE CALLED PATIENTS", "DA:DELETE ENTRIES AND ADD NEW", "PA:DELETE CALLED PATIENTS AND ADD NEW", "AO:ADD NEW ENTRIES ONLY", "N:NOTHING"), false));
    list.add(new FileManDD.FieldSpec("1100.04", "DAYS TO MAINTAIN LOG", "daysToMaintainLog", "NUMBER", "DGPRE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.05", "DAYS TO PULL APPOINTMENT", "daysToPullAppointment", "NUMBER", "DGPRE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1100.06", "RUN FOR WEEKEND", "runForWeekend", "SET_OF_CODES", "DGPRE", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1100.07", "Enable My HealtheVet Prompts?", "enableMyHealthevetPrompts", "SET_OF_CODES", "DGPRE", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1110", "CLINIC EXCLUSION", "clinicExclusion", "MULTIPLE", "DGPREC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1120", "ELIGIBILITY EXCLUSION", "eligibilityExclusion", "MULTIPLE", "DGPREE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1200", "INTEGRATED NAME", "integratedName", "STRING", "INTEG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1201", "RESTRICT PATIENT RECORD ACCESS", "restrictPatientRecordAccess", "SET_OF_CODES", "REC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1202", "PURPLE HEART SORT", "purpleHeartSort", "SET_OF_CODES", "PH", "1", "", List.of("A:ASCENDING", "D:DESCENDING"), false));
    list.add(new FileManDD.FieldSpec("1203", "NET WORTH CALCULATION", "netWorthCalculation", "SET_OF_CODES", "GMT", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1205", "VFA START DATE", "vfaStartDate", "DATE_FM", "VFA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1301", "AO STA EXP DATE", "aoStaExpDate", "DATE_FM", "ENR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1302", "SWAC STA EXP DATE", "swacStaExpDate", "DATE_FM", "ENR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1401", "PROCESS MVI DOD UPDATE?", "processMviDodUpdate", "SET_OF_CODES", "MVI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1402", "BWN ACTIVE DATE", "bwnActiveDate", "DATE_FM", "BWN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1403", "ENABLE REALTIME ADDRESS UPDATE", "enableRealtimeAddressUpdate", "SET_OF_CODES", "RTAU", "1", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(181);
    addFields_43_0(list);
    addFields_43_1(list);
    addFields_43_2(list);
    return new FileManDD.FileSchema("43", "MAS PARAMETERS", "^DG(43,", List.copyOf(list));
  }

  private static void addFields_43_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.01", "OPT FEE", "optFee", "NUMBER", "MT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.02", "MEDICINE (1-DAY)", "medicine1Day", "NUMBER", "MT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.03", "SURGERY (1-DAY)", "surgery1Day", "NUMBER", "MT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.04", "SPINAL CORD INJURY (1-DAY)", "spinalCordInjury1Day", "NUMBER", "MT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.05", "PSYCHIATRY (1-DAY)", "psychiatry1Day", "NUMBER", "MT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.06", "VA NHCU (1-DAY)", "vaNhcu1Day", "NUMBER", "MT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.07", "INTERMEDIATE CARE (1-DAY)", "intermediateCare1Day", "NUMBER", "MT", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.08", "REHAB. MEDICINE (1-DAY)", "rehabMedicine1Day", "NUMBER", "MT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.09", "BLIND REHAB (1-DAY)", "blindRehab1Day", "NUMBER", "MT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "NEUROLOGY (1-DAY)", "neurology1Day", "NUMBER", "MT", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.11", "ALCOHOL/DRUG TREATMENT (1-DAY)", "alcoholDrugTreatment1Day", "NUMBER", "MT", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.01", "$ PER WWU", "perWwu", "NUMBER", "PT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.02", "COST FOR 1-DAY LOS", "costFor1DayLos", "NUMBER", "PT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.03", "CENSUS PER DIEM COST", "censusPerDiemCost", "NUMBER", "PT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.04", "HIGH OUTLIER COST PER DAY", "highOutlierCostPerDay", "NUMBER", "PT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "DEDUCTIBLE/VISIT", "deductibleVisit", "NUMBER", "BT", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "DEDUCTIBLE/MONTH", "deductibleMonth", "NUMBER", "BT", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.03", "MILEAGE RATE", "mileageRate", "NUMBER", "BT", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.04", "FISCAL SYMBOLS", "fiscalSymbols", "STRING", "BT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.05", "C&P REVIEW VISIT MILEAGE RATE", "cPReviewVisitMileageRate", "NUMBER", "BT", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "MONETARY AWARD(S)", "monetaryAwardS", "MULTIPLE", "MA", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_43_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_43_1_0(list);
    return new FileManDD.FileSchema("43.1", "MAS EVENT RATES", "^DG(43.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(392) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String claimDateTime,
      String name,
      String eligibility,
      Double scPercentage,
      String certificationDate,
      String account,
      String carrier,
      Double mostEconCost,
      Double deductibleAmount,
      Double amountPayable,
      String division,
      String whoEnteredIntoFile,
      String dateEnteredIntoTheFile,
      String coreflsCarrier,
      String typeOfClaim,
      String placeOfDepartureLine1,
      String placeOfDepartureLine2,
      String placeOfDepartureLine3,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "392",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("D", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (claimDateTime != null && !claimDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, claimDateTime);
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, name);
      if (eligibility != null && !eligibility.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, eligibility);
      if (scPercentage != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(scPercentage));
      if (certificationDate != null && !certificationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, certificationDate);
      if (account != null && !account.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, account);
      if (carrier != null && !carrier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, carrier);
      if (mostEconCost != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(mostEconCost));
      if (deductibleAmount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(deductibleAmount));
      if (amountPayable != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(amountPayable));
      if (division != null && !division.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, division);
      if (whoEnteredIntoFile != null && !whoEnteredIntoFile.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, whoEnteredIntoFile);
      if (dateEnteredIntoTheFile != null && !dateEnteredIntoTheFile.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, dateEnteredIntoTheFile);
      if (coreflsCarrier != null && !coreflsCarrier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, coreflsCarrier);
      if (typeOfClaim != null && !typeOfClaim.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, typeOfClaim);
      if (placeOfDepartureLine1 != null && !placeOfDepartureLine1.isEmpty()) byNode.computeIfAbsent("D", k -> new LinkedHashMap<>()).put(1, placeOfDepartureLine1);
      if (placeOfDepartureLine2 != null && !placeOfDepartureLine2.isEmpty()) byNode.computeIfAbsent("D", k -> new LinkedHashMap<>()).put(2, placeOfDepartureLine2);
      if (placeOfDepartureLine3 != null && !placeOfDepartureLine3.isEmpty()) byNode.computeIfAbsent("D", k -> new LinkedHashMap<>()).put(3, placeOfDepartureLine3);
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
      return new State(id, "DGBT", 546, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgbt-546-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgbt-546-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgbt-546-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGBT546Entity(EventSourcedEntityContext context) {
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

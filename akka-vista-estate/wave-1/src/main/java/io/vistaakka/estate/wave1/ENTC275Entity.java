package io.vistaakka.estate.wave1;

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
 *   Prefix: ENTC | Name: ENGINEERING TRAINING | ^DIC(9.4) IEN: 275 | Wave: 1
 *   Owned FileMan Files: 12 (12 with live ^DD schemas, 327 total ^DD fields) | Primary File: #440 (^PRC(440,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-entc-275")
public class ENTC275Entity extends EventSourcedEntity<ENTC275Entity.State, ENTC275Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("420.8:^PRCD(420.8,", "440:^PRC(440,", "49:^DIC(49,", "6910.9:^ENG(6910.9,", "6911:^ENG(6911,", "6914:^ENG(6914,", "6914.1:^ENG(6914.1,", "6914.2:^ENG(6914.2,", "6922:^DIC(6922,", "6928:^ENG(\"SP\",", "6928.3:^ENG(6928.3,", "6929:^ENG(\"EMP\",");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "440";
  public static final int DD_FILES_TYPED = 12;
  public static final int DD_FIELDS_TYPED = 327;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("420.8", buildSchema_420_8());
    map.put("440", buildSchema_440());
    map.put("49", buildSchema_49());
    map.put("6910.9", buildSchema_6910_9());
    map.put("6911", buildSchema_6911());
    map.put("6914", buildSchema_6914());
    map.put("6914.1", buildSchema_6914_1());
    map.put("6914.2", buildSchema_6914_2());
    map.put("6922", buildSchema_6922());
    map.put("6928", buildSchema_6928());
    map.put("6928.3", buildSchema_6928_3());
    map.put("6929", buildSchema_6929());
    return Map.copyOf(map);
  }

  private static void addFields_420_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FISCAL EQUIV.", "fiscalEquiv", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AGENCY CODE", "agencyCode", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_420_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_420_8_0(list);
    return new FileManDD.FileSchema("420.8", "SOURCE CODE", "^PRCD(420.8,", List.copyOf(list));
  }

  private static void addFields_440_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SUPPLY WHSE. INDICATOR", "supplyWhseIndicator", "SET_OF_CODES", "0", "11", "", List.of("S:SUPPLY WAREHOUSE"), false));
    list.add(new FileManDD.FieldSpec(".06", "FEDERAL SOURCE", "federalSource", "POINTER", "2", "2", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "EDI VENDOR?", "ediVendor", "SET_OF_CODES", "3", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec(".4", "VENDOR ID NUMBER", "vendorIdNumber", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORDERING ADDRESS1", "orderingAddress1", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ORDERING ADDRESS2", "orderingAddress2", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDERING ADDRESS3", "orderingAddress3", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORDERING ADDRESS4", "orderingAddress4", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "ORDERING CITY", "orderingCity", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "ORDERING STATE", "orderingState", "POINTER", "0", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "ORDERING ZIP CODE", "orderingZipCode", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "COUNTY", "county", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "PROCUREMENT CONTACT PERSON", "procurementContactPerson", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "VENDOR PHONE NUMBER", "vendorPhoneNumber", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "ACCOUNT NO.", "accountNo", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "GUARANTEED DELIVERY VENDOR?", "guaranteedDeliveryVendor", "SET_OF_CODES", "2", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "CONTRACT/BOA NUMBER", "contractBoaNumber", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LABOR SURPLUS AREA?", "laborSurplusArea", "SET_OF_CODES", "2", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8.2", "BUSINESS TYPE (FPDS-88)", "businessTypeFpds88", "SET_OF_CODES", "2", "6", "", List.of("1:SMALL", "2:LARGE", "3:OTHER ENTITIES", "4:OUTSIDE U.S.", "5:FEDERAL GOVT. SOURCE"), true));
    list.add(new FileManDD.FieldSpec("8.3", "BUSINESS TYPE (FPDS)", "businessTypeFpds", "SET_OF_CODES", "2", "3", "", List.of("1:SMALL", "2:LARGE", "3:OUTSIDE U.S.", "4:OTHER ENTITIES"), true));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF OWNERSHIP (FY88)", "typeOfOwnershipFy88", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SOCIOECONOMIC GROUP (FPDS)", "socioeconomicGroupFpds", "MULTIPLE", "1.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SPECIAL FACTORS", "specialFactors", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "AUSTIN DELETED?", "austinDeleted", "SET_OF_CODES", "2", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12.5", "FEE VENDOR", "feeVendor", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "IS A SF129 ON FILE?", "isASf129OnFile", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("14", "DATE OF SF129", "dateOfSf129", "DATE_FM", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "REPLACEMENT VENDOR", "replacementVendor", "POINTER", "9", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SERVICE/RETURN ADDRESS1", "serviceReturnAddress1", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.1", "SERVICE/RETURN ADDRESS2", "serviceReturnAddress2", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.2", "SERVICE/RETURN ADDRESS3", "serviceReturnAddress3", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.3", "SERVICE/RETURN ADDRESS4", "serviceReturnAddress4", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.4", "SERVICE/RETURN CITY", "serviceReturnCity", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "SERVICE/RETURN STATE", "serviceReturnState", "POINTER", "6", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.6", "SERVICE/RETURN ZIP CODE", "serviceReturnZipCode", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.7", "SERVICE CONTACT PERSON", "serviceContactPerson", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.8", "SERVICE PHONE NO.", "servicePhoneNo", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PAYMENT CONTACT PERSON", "paymentContactPerson", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "PAYMENT PHONE NO.", "paymentPhoneNo", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "PAYMENT ADDRESS1", "paymentAddress1", "STRING", "7", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.4", "PAYMENT ADDRESS2", "paymentAddress2", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "PAYMENT ADDRESS3", "paymentAddress3", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "PAYMENT ADDRESS4", "paymentAddress4", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.7", "PAYMENT CITY", "paymentCity", "STRING", "7", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.8", "PAYMENT STATE", "paymentState", "POINTER", "7", "8", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("17.9", "PAYMENT ZIP CODE", "paymentZipCode", "STRING", "7", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "CALM ID NUMBER", "calmIdNumber", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.2", "CALM STUB NAME", "calmStubName", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.3", "DUN & BRADSTREET #", "dunBradstreet", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SYNONYM", "synonym", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMARKS", "remarks", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "BILLING ADDRESS1", "billingAddress1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "BILLING ADDRESS2", "billingAddress2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.3", "BILLING ADDRESS3", "billingAddress3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.4", "BILLING CITY", "billingCity", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "BILLING STATE", "billingState", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.6", "BILLING ZIP CODE", "billingZipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.7", "BILLING PHONE NUMBER", "billingPhoneNumber", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DATE VENDOR CREATED", "dateVendorCreated", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "CREATED BY", "createdBy", "POINTER", "10", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "INACTIVATED VENDOR", "inactivatedVendor", "SET_OF_CODES", "10", "5", "", List.of("1:INACTIVATED"), false));
    list.add(new FileManDD.FieldSpec("32", "DATE INACTIVATED", "dateInactivated", "DATE_FM", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "INACTIVATED BY", "inactivatedBy", "POINTER", "10", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "FMS VENDOR CODE", "fmsVendorCode", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.5", "FMS VENDOR NAME", "fmsVendorName", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "ALT-ADDR-IND", "altAddrInd", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NON-RECURRING/RECURRING VENDOR", "nonRecurringRecurringVendor", "SET_OF_CODES", "3", "6", "", List.of("N:NON-RECURRING VENDOR", "R:RECURRING"), false));
    list.add(new FileManDD.FieldSpec("38", "TAX ID/SSN", "taxIdSsn", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "SSN/TAX ID INDICATOR", "ssnTaxIdIndicator", "SET_OF_CODES", "3", "9", "", List.of("S:SOCIAL SECURITY NUMBER", "T:TAX IDENTIFICATION NUMBER"), false));
    list.add(new FileManDD.FieldSpec("40", "PAYMENT HOLD INDICATOR", "paymentHoldIndicator", "SET_OF_CODES", "3", "10", "", List.of("N:NO", "Y:YES", "C:CORRESPONDENCE"), false));
    list.add(new FileManDD.FieldSpec("41", "1099 VENDOR INDICATOR", "f41_1099VendorIndicator", "SET_OF_CODES", "3", "11", "", List.of("N:NO", "Y:YES"), true));
    list.add(new FileManDD.FieldSpec("42", "PENDING FLAG", "pendingFlag", "SET_OF_CODES", "3", "12", "", List.of("P:PENDING APPROVAL", "C:CONFIRMATION OF APPROVAL"), false));
    list.add(new FileManDD.FieldSpec("43", "CENTRAL REMIT", "centralRemit", "SET_OF_CODES", "3", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "VENDOR TYPE", "vendorType", "SET_OF_CODES", "3", "14", "", List.of("A:AGENT CASHIER", "C:COMMERCIAL", "E:EMPLOYEE", "F:FEDERAL GOVERNMENT", "G:GSA", "I:INDIVIDUALS-OTHER", "O:OTHER COUNTRIES", "R:COMMERCIAL-RECURRING PMTS", "U:UTILITY COMPANIES", "V:VETERANS", "K:CANTEEN"), true));
    list.add(new FileManDD.FieldSpec("45", "MTI ACTION", "mtiAction", "SET_OF_CODES", "3", "15", "", List.of("A:ADD", "F:ADD IFCAP ONLY", "C:CHANGE", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec("46", "FAX #", "fax", "STRING", "10", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "UEI", "uei", "STRING", "3", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_440() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(79);
    addFields_440_0(list);
    return new FileManDD.FileSchema("440", "VENDOR", "^PRC(440,", List.copyOf(list));
  }

  private static void addFields_49_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "MAIL SYMBOL", "mailSymbol", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "PARENT SERVICE", "parentService", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "TYPE OF SERVICE", "typeOfService", "SET_OF_CODES", "0", "9", "", List.of("C:PATIENT CARE", "A:ADMINISTRATIVE"), false));
    list.add(new FileManDD.FieldSpec("2", "CHIEF", "chief", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CHIEF PHONE", "chiefPhone", "MULTIPLE", "PH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ASST CHIEF", "asstChief", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ASST CHIEF PHONE", "asstChiefPhone", "MULTIPLE", "APH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCATION", "location", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MIS COSTING CODE", "misCostingCode", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TYPE OF COSTING SECTION", "typeOfCostingSection", "SET_OF_CODES", "2", "3", "", List.of("A:ADMINISTRATIVE", "S:SUB-SPECIALTY ADMINISTRATIVE", "O:OFF-STATION", "N:NON-ADMINISTRATIVE"), false));
    list.add(new FileManDD.FieldSpec("12", "AMBULATORY CARE FLAG", "ambulatoryCareFlag", "SET_OF_CODES", "2", "4", "", List.of("Y:AMBULATORY CARE", "N:NOT AMBULATORY CARE"), false));
    list.add(new FileManDD.FieldSpec("13", "DATE CLOSED", "dateClosed", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("730", "NATIONAL SERVICE", "nationalService", "POINTER", "730", "1", "730", List.of(), false));
    list.add(new FileManDD.FieldSpec("16000", "COORDINATOR (IRM)", "coordinatorIrm", "POINTER", "16000", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_49() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_49_0(list);
    return new FileManDD.FileSchema("49", "SERVICE/SECTION", "^DIC(49,", List.copyOf(list));
  }

  private static void addFields_6910_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY DEFINITIONS", "entryDefinitions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FILE LEVEL", "fileLevel", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HIGHEST NUMBER USED", "highestNumberUsed", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6910_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_6910_9_0(list);
    return new FileManDD.FileSchema("6910.9", "ENG DJ SCREEN", "^ENG(6910.9,", List.copyOf(list));
  }

  private static void addFields_6911_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESPONSIBLE SHOP", "responsibleShop", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCKOUT REQUIRED?", "lockoutRequired", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "JCAHO", "jcaho", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_6911() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_6911_0(list);
    return new FileManDD.FileSchema("6911", "EQUIPMENT CATEGORY", "^ENG(6911,", List.copyOf(list));
  }

  private static void addFields_6914_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "ENTERED BY", "enteredBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MANUFACTURER", "manufacturer", "POINTER", "1", "4", "6912", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PARENT SYSTEM", "parentSystem", "POINTER", "0", "3", "6914", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MFGR. EQUIPMENT NAME", "mfgrEquipmentName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MODEL", "model", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "MODEL(C)", "modelC", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SERIAL #", "serial", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "SERIAL #(C)", "serialC", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EQUIPMENT CATEGORY", "equipmentCategory", "POINTER", "1", "1", "6911", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE OF ENTRY", "typeOfEntry", "SET_OF_CODES", "0", "4", "", List.of("NX:NON-EXPENDABLE EQPT", "BSE:BUILDING SERVICE EQPT", "EXP:EXPENDABLE EQPT"), false));
    list.add(new FileManDD.FieldSpec("8", "*FEDERAL SUPPLY CLASSIFICATION", "federalSupplyClassification", "POINTER", "2", "11", "441.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LOCKOUT REQUIRED?", "lockoutRequired", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "VENDOR POINTER", "vendorPointer", "POINTER", "2", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PURCHASE ORDER #", "purchaseOrder", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TOTAL ASSET VALUE", "totalAssetValue", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "LEASE COST", "leaseCost", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACQUISITION DATE", "acquisitionDate", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "ACQUISITION SOURCE", "acquisitionSource", "POINTER", "2", "14", "420.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "WARRANTY EXP. DATE", "warrantyExpDate", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LIFE EXPECTANCY", "lifeExpectancy", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REPLACEMENT DATE", "replacementDate", "DATE_FM", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NXRN #", "nxrn", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CATEGORY STOCK NUMBER", "categoryStockNumber", "POINTER", "2", "8", "6917", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CMR", "cmr", "POINTER", "2", "9", "6914.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "SERVICE CONTRACT", "serviceContract", "SET_OF_CODES", "7", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("19.6", "SERVICE CONTRACT COST", "serviceContractCost", "NUMBER", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "USE STATUS", "useStatus", "SET_OF_CODES", "3", "1", "", List.of("1:IN USE", "2:OUT OF SERVICE", "3:LOANED OUT", "4:TURNED IN", "5:LOST OR STOLEN"), false));
    list.add(new FileManDD.FieldSpec("20.1", "ACQUISITION METHOD", "acquisitionMethod", "SET_OF_CODES", "3", "4", "", List.of("C:CONSTRUCTED", "G:GIFT/BEQUEST/DONATION", "L:LEASED", "M:CAPITAL LEASE", "O:OTHER", "P:PURCHASED", "R:TRANSFERRED", "T:TRADED", "X:EXCESS", "1:ON LOAN TO VAMC"), false));
    list.add(new FileManDD.FieldSpec("20.5", "TURN-IN DATE", "turnInDate", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SERVICE POINTER", "servicePointer", "POINTER", "3", "2", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DISPOSITION DATE", "dispositionDate", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PHYSICAL INVENTORY DATE", "physicalInventoryDate", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LOCATION", "location", "POINTER", "3", "5", "6928", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "PREVIOUS LOCATION", "previousLocation", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "VA PM NUMBER", "vaPmNumber", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LOCAL IDENTIFIER", "localIdentifier", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "JCAHO", "jcaho", "SET_OF_CODES", "3", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "BAR CODE LABEL DATE", "barCodeLabelDate", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28.2", "ORIGINAL BAR CODE ID", "originalBarCodeId", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SECOND PREVIOUS LOCATION", "secondPreviousLocation", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.1", "THIRD PREVIOUS LOCATION", "thirdPreviousLocation", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.2", "FOURTH PREVIOUS LOCATION", "fourthPreviousLocation", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.3", "FIFTH PREVIOUS LOCATION", "fifthPreviousLocation", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RESPONSIBLE SHOP", "responsibleShop", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DISPOSITION METHOD", "dispositionMethod", "POINTER", "3", "12", "6914.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "ORIGINAL ASSET VALUE", "originalAssetValue", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DISPOSITION VALUE", "dispositionValue", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "CONTROLLED ITEM?", "controlledItem", "SET_OF_CODES", "8", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "INVESTMENT CATEGORY", "investmentCategory", "SET_OF_CODES", "8", "2", "", List.of("1:CAPITALIZED/ACCOUNTABLE", "A:NOT CAPITALIZED/ACCOUNTABLE", "0:EXPENSED/OPTIONALLY ACCOUNTABLE"), false));
    list.add(new FileManDD.FieldSpec("35", "FUND CONTROL POINT", "fundControlPoint", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "*COST CENTER", "costCenter", "POINTER", "8", "4", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "*SUBACCOUNT", "subaccount", "POINTER", "8", "5", "420.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "STANDARD GENERAL LEDGER", "standardGeneralLedger", "POINTER", "8", "6", "6914.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "*YALD CODE", "yaldCode", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMENTS", "comments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "EQUIPMENT HISTORY", "equipmentHistory", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REPLACING (ENTRY NUMBER)", "replacingEntryNumber", "POINTER", "8", "8", "6914", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "REPLACEMENT UPDATE CODE", "replacementUpdateCode", "SET_OF_CODES", "8", "9", "", List.of("4:NOT TO BE REPLACED", "5:TO BE REPLACED UNDER ACTIVATION PROJECT", "6:ON ORDER"), false));
    list.add(new FileManDD.FieldSpec("53", "CONDITION CODE", "conditionCode", "SET_OF_CODES", "3", "16", "", List.of("1:LIKE NEW", "2:GOOD", "3:POOR"), false));
    list.add(new FileManDD.FieldSpec("60", "STATION NUMBER", "stationNumber", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "BUDGET OBJECT CODE", "budgetObjectCode", "POINTER", "9", "6", "6914.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "FUND", "fund", "POINTER", "9", "7", "6914.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ADMINISTRATION/OFFICE", "administrationOffice", "POINTER", "9", "8", "6914.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "EQUITY ACCOUNT", "equityAccount", "SET_OF_CODES", "9", "9", "", List.of("3299:MEDICAL", "3210:NON-MEDICAL", "3402:DONATED"), false));
    list.add(new FileManDD.FieldSpec("65", "DATE OF FAP CONVERSION", "dateOfFapConversion", "DATE_FM", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "REPORTED TO FAP", "reportedToFap", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "SPEX", "spex", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "Y2K CATEGORY", "y2kCategory", "SET_OF_CODES", "11", "1", "", List.of("FC:FULLY COMPLIANT", "CC:CONDITIONALLY COMPLIANT", "NC:NON-COMPLIANT", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("71.5", "SOURCE OF Y2K CATEGORY", "sourceOfY2kCategory", "SET_OF_CODES", "11", "11", "", List.of("VA:VA WEB SITE", "MAN:MANUFACTURER WEB SITE OR LETTER", "LOC:LOCAL ASSESSMENT"), true));
    list.add(new FileManDD.FieldSpec("72", "ESTIMATED Y2K COMPLIANCE DATE", "estimatedY2kComplianceDate", "DATE_FM", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.1", "ACTUAL Y2K COMPLIANCE DATE", "actualY2kComplianceDate", "DATE_FM", "11", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "ESTIMATED Y2K COMPLIANCE COST", "estimatedY2kComplianceCost", "NUMBER", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ACTUAL Y2K COMPLIANCE COST", "actualY2kComplianceCost", "NUMBER", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "Y2K TECHNICIAN", "y2kTechnician", "POINTER", "11", "5", "6929", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "Y2K ACTION", "y2kAction", "SET_OF_CODES", "11", "6", "", List.of("RET:Retire", "REP:Replace", "USE:Use Without an Update"), false));
    list.add(new FileManDD.FieldSpec("76.1", "Y2K ESTIMATED REPLACEMENT DATE", "y2kEstimatedReplacementDate", "DATE_FM", "11", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "Y2K ASSIGNED SHOP", "y2kAssignedShop", "POINTER", "11", "7", "6922", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "Y2K COMPLIANCE WORK ORDER (POINTER)", "y2kComplianceWorkOrderPointer", "POINTER", "11", "8", "6920", List.of(), false));
  }

  private static void addFields_6914_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("79", "Y2K COMPLIANCE WORK ORDER (TEXT)", "y2kComplianceWorkOrderText", "STRING", "11", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "Y2K NOTES", "y2kNotes", "STRING", "11", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "Y2K FUNCTIONAL CLASSIFICATION", "y2kFunctionalClassification", "SET_OF_CODES", "9", "11", "", List.of("PC:General purpose workstation", "MED:Medical device", "FS:Facility equipment", "TEL:Telecommunications equipment"), false));
    list.add(new FileManDD.FieldSpec("82", "Y2K UTILITY SYSTEM", "y2kUtilitySystem", "POINTER", "9", "12", "6918.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "NON-SPACE FILE LOCATION", "nonSpaceFileLocation", "STRING", "NSP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.1", "NON-SPACE FILE PERSON", "nonSpaceFilePerson", "POINTER", "NSP", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("90.2", "NON-SPACE FILE DATE/TIME", "nonSpaceFileDateTime", "DATE_FM", "NSP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "IT REMOTE LOCATION", "itRemoteLocation", "STRING", "ITR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "IT COMMENTS", "itComments", "WORD_PROCESSING", "ITC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "REMAIN CAPITALIZED SET BY", "remainCapitalizedSetBy", "POINTER", "RC", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_6914_0(list);
    addFields_6914_1(list);
    return new FileManDD.FileSchema("6914", "EQUIPMENT INV.", "^ENG(6914,", List.copyOf(list));
  }

  private static void addFields_6914_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SERVICE", "service", "POINTER", "0", "5", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESPONSIBLE OFFICIAL", "responsibleOfficial", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PHONE (RESP OFFICIAL)", "phoneRespOfficial", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST RECONCILED", "lastReconciled", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESEARCH?", "research", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IT TRACKING", "itTracking", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ALTERNATE RESPONSIBLE OFFICIAL", "alternateResponsibleOfficial", "POINTER", "20", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DAYS BETWEEN RETURNS", "daysBetweenReturns", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOAN FORM PHONE", "loanFormPhone", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_6914_1_0(list);
    return new FileManDD.FileSchema("6914.1", "CMR", "^ENG(6914.1,", List.copyOf(list));
  }

  private static void addFields_6914_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PM REFERENCE", "pmReference", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE TITLE", "procedureTitle", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SOURCE", "source", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TEXT", "text", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_6914_2_0(list);
    return new FileManDD.FileSchema("6914.2", "PM PROCEDURES", "^ENG(6914.2,", List.copyOf(list));
  }

  private static void addFields_6922_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "SECTION NUMBER", "sectionNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ENGINEERING SECTION", "engineeringSection", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DEVICE", "device", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PM MONTH", "pmMonth", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ASK CONDITION CODE", "askConditionCode", "SET_OF_CODES", "0", "4", "", List.of("0:NEVER", "1:WHEN VALUE > $4999.99", "2:ALWAYS"), false));
    list.add(new FileManDD.FieldSpec("5", "EXPANDED WORK ORDER CLOSEOUT", "expandedWorkOrderCloseout", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_6922() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_6922_0(list);
    return new FileManDD.FileSchema("6922", "ENGINEERING SECTION LIST", "^DIC(6922,", List.copyOf(list));
  }

  private static void addFields_6928_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ROOM NUMBER", "roomNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "BUILDING NUMBER", "buildingNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".51", "BUILDING FILE POINTER", "buildingFilePointer", "POINTER", "0", "14", "6928.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "DIVISION", "division", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "LESSOR", "lessor", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "WING", "wing", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "SERVICE", "service", "POINTER", "0", "4", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "KEY", "key", "POINTER", "0", "5", "6927", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "OTHER KEY", "otherKey", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "FUNCTION(FREE TEXT)", "functionFreeText", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "FUNCTION", "function", "POINTER", "4", "1", "6928.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LENGTH IN FT.", "lengthInFt", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "WIDTH IN FT.", "widthInFt", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "CEILING HT", "ceilingHt", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMPUTED SQ.FT.", "computedSqFt", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "NET SQ.FT.", "netSqFt", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "SPACE GUIDE", "spaceGuide", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.9", "H-08-9 CRITERIA", "h089Criteria", "POINTER", "9", "2", "7336.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BEDS", "beds", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "BED TYPE", "bedType", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SPECIAL CHARACTERISTICS", "specialCharacteristics", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WALL", "wall", "SET_OF_CODES", "2", "4", "", List.of("VP:VINYL PAPER", "CT:CERAMIC TILE", "PT:PAINT", "WP:WOOD PANELLING", "BL:BLOCK", "PL:PLASTER", "OT:OTHER"), false));
    list.add(new FileManDD.FieldSpec("7.2", "WALL FINISH DESCRIPTION", "wallFinishDescription", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "WALL REPLACEMENT DATE", "wallReplacementDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FLOOR", "floor", "SET_OF_CODES", "2", "5", "", List.of("CP:CARPET", "TL:TILE", "CT:CERAMIC TILE", "CE:CONCRETE", "SV:SHEET VINYL", "CF:CONDUCTIVE FLOORING", "TE:TERRAZZO"), false));
    list.add(new FileManDD.FieldSpec("8.2", "FLOOR FINISH DESCRIPTION", "floorFinishDescription", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "FLOOR REPLACEMENT DATE", "floorReplacementDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CEILING", "ceiling", "SET_OF_CODES", "2", "6", "", List.of("G:GRID", "P:PLASTER", "C:CONCRETE", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("9.2", "CEILING FINISH DESCRIPTION", "ceilingFinishDescription", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "CEILING REPLACEMENT DATE", "ceilingReplacementDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LIGHTING", "lighting", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "WINDOWS", "windows", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "WINDOW TYPE", "windowType", "SET_OF_CODES", "0", "16", "", List.of("SS:SINGLE HUNG/SINGLE GLAZED", "SD:SINGLE HUNG/DOUBLE GLAZED", "DS:DOUBLE HUNG/SINGLE GLAZED", "DD:DOUBLE HUNG/DOUBLE GLAZED", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("12", "DRAPES", "drapes", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CUB. CTNS.", "cubCtns", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "DOORS", "doors", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "UTILITIES", "utilities", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BLDG MNGT AMIS CLASS", "bldgMngtAmisClass", "SET_OF_CODES", "4", "3", "", List.of("1:PSYCHIATRY", "2:INTERMEDIATE", "3:MEDICINE", "4:NEUROLOGY", "5:R.M.S.", "6:S.C.I.", "7:SURGERY", "8:N.H.C.U.", "9:DOMICILIARY", "10:CLINICS", "11:DENTAL", "12:RESEARCH"), false));
    list.add(new FileManDD.FieldSpec("16", "RCS 10-0141(14-4)", "rcs100141144", "SET_OF_CODES", "2", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "COMMENTS", "comments", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SYNONYM", "synonym", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "INVERSE LOCATION", "inverseLocation", "STRING", "9", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6928() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(42);
    addFields_6928_0(list);
    return new FileManDD.FileSchema("6928", "ENG SPACE", "^ENG(\"SP\",", List.copyOf(list));
  }

  private static void addFields_6928_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "DIVISION", "division", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "OWNERSHIP", "ownership", "SET_OF_CODES", "0", "15", "", List.of("V:VAMC", "L:LEASED", "P:PLANNED", "VBA:VET BENEFITS ADM", "NCS:NAT CEMETERY SERV", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1", "OWNER", "owner", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OWNER ADDRESS1", "ownerAddress1", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OWNER ADDRESS2", "ownerAddress2", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OWNER CITY", "ownerCity", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "OWNER STATE", "ownerState", "POINTER", "0", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "OWNER ZIP CODE", "ownerZipCode", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "PROPERTY ADDRESS1", "propertyAddress1", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.4", "PROPERTY ADDRESS2", "propertyAddress2", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "PROPERTY CITY", "propertyCity", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "PROPERTY STATE", "propertyState", "POINTER", "3", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "PROPERTY ZIP CODE", "propertyZipCode", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CONTRACT #", "contract", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LEASE TYPE", "leaseType", "SET_OF_CODES", "0", "8", "", List.of("C:CAPITAL", "O:OPERATING", "OTHER:OTHER"), false));
    list.add(new FileManDD.FieldSpec("7.1", "LEASE CONTACT PERSON", "leaseContactPerson", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "CONTACT PHONE NUMBER", "contactPhoneNumber", "STRING", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.3", "LEASE PROPERTY/SITE NAME", "leasePropertySiteName", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BASE TERM (MONTHS)", "baseTermMonths", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RENEWAL TERM (MONTHS)", "renewalTermMonths", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE SIGNED", "dateSigned", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "BEGINNING DATE", "beginningDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ENDING DATE", "endingDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NET USABLE SQUARE FEET", "netUsableSquareFeet", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "GROSS SQUARE FEET", "grossSquareFeet", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TOTAL RENT (INCLUDE UTILITIES)", "totalRentIncludeUtilities", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ACTIVATION COSTS", "activationCosts", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SPEC. PURPOSE ALTERATION COST", "specPurposeAlterationCost", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PERSONNEL ASSIGNED", "personnelAssigned", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ANCILARY COSTS", "ancilaryCosts", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FUNDING SOURCE", "fundingSource", "SET_OF_CODES", "1", "7", "", List.of("VACO:VACO REAL ESTATE", "VAMC:MEDICAL CENTER", "REG:REGION", "OTHER:OTHER"), false));
    list.add(new FileManDD.FieldSpec("20", "PROJECT NO.", "projectNo", "POINTER", "1", "8", "6925", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "REMARKS", "remarks", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6928_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_6928_3_0(list);
    return new FileManDD.FileSchema("6928.3", "ENG BUILDING", "^ENG(6928.3,", List.copyOf(list));
  }

  private static void addFields_6929_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "ORGANIZATIONAL TITLE", "organizationalTitle", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "SHOP", "shop", "POINTER", "0", "10", "6922", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "HOME STREET ADDRESS", "homeStreetAddress", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "HOME CITY, STATE ZIP", "homeCityStateZip", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "HOME PHONE", "homePhone", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "GRADE/STEP", "gradeStep", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WAGE", "wage", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.1", "OT RATE", "otRate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "STATION", "station", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACTIVITY", "activity", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ID#", "id", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "COST CENTER", "costCenter", "POINTER", "0", "6", "420.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("T:TEMP", "P:PERM", "V:VACATED"), false));
    list.add(new FileManDD.FieldSpec("8", "HOURLYRATE", "hourlyrate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "ANNUALIZED ESTIMATE", "annualizedEstimate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "CLASSIFICATION SERIES", "classificationSeries", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "POS. #", "pos", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CLASSIFICATION TITLE", "classificationTitle", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "HOSP.TELE.EXT.", "hospTeleExt", "STRING", "0", "13", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6929() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_6929_0(list);
    return new FileManDD.FileSchema("6929", "ENG EMPLOYEE", "^ENG(\"EMP\",", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(440) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String orderingAddress1,
      String orderingAddress2,
      String orderingAddress3,
      String orderingAddress4,
      String orderingCity,
      String orderingState,
      String orderingZipCode,
      String procurementContactPerson,
      String vendorPhoneNumber,
      String supplyWhseIndicator,
      Double number,
      String federalSource,
      String ediVendor,
      String vendorIdNumber,
      String county,
      String accountNo,
      String guaranteedDeliveryVendor,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "440",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "11"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (orderingAddress1 != null && !orderingAddress1.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, orderingAddress1);
      if (orderingAddress2 != null && !orderingAddress2.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, orderingAddress2);
      if (orderingAddress3 != null && !orderingAddress3.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, orderingAddress3);
      if (orderingAddress4 != null && !orderingAddress4.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, orderingAddress4);
      if (orderingCity != null && !orderingCity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, orderingCity);
      if (orderingState != null && !orderingState.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, orderingState);
      if (orderingZipCode != null && !orderingZipCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, orderingZipCode);
      if (procurementContactPerson != null && !procurementContactPerson.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, procurementContactPerson);
      if (vendorPhoneNumber != null && !vendorPhoneNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, vendorPhoneNumber);
      if (supplyWhseIndicator != null && !supplyWhseIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, supplyWhseIndicator);
      if (federalSource != null && !federalSource.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, federalSource);
      if (ediVendor != null && !ediVendor.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(2, ediVendor);
      if (vendorIdNumber != null && !vendorIdNumber.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(3, vendorIdNumber);
      if (county != null && !county.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, county);
      if (accountNo != null && !accountNo.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, accountNo);
      if (guaranteedDeliveryVendor != null && !guaranteedDeliveryVendor.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(11, guaranteedDeliveryVendor);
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
      return new State(id, "ENTC", 275, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("entc-275-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("entc-275-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("entc-275-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENTC275Entity(EventSourcedEntityContext context) {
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

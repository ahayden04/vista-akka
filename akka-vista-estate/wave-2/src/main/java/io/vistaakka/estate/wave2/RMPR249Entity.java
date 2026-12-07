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
 *   Prefix: RMPR | Name: PROSTHETICS | ^DIC(9.4) IEN: 249 | Wave: 2
 *   Owned FileMan Files: 37 (37 with live ^DD schemas, 632 total ^DD fields) | Primary File: #661.1 (^RMPR(661.1,)
 *   Mapped RPCs: 58 | MUMPS Routines: 488
 */
@Component(id = "vista-rmpr-249")
public class RMPR249Entity extends EventSourcedEntity<RMPR249Entity.State, RMPR249Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("660:^RMPR(660,", "660.1:^RMPR(660.1,", "661:^RMPR(661,", "661.1:^RMPR(661.1,", "661.11:^RMPR(661.11,", "661.2:^RMPR(661.2,", "661.3:^RMPR(661.3,", "661.4:^RMPR(661.4,", "661.41:^RMPR(661.41,", "661.5:^RMPR(661.5,", "661.6:^RMPR(661.6,", "661.63:^RMPR(661.63,", "661.69:^RMPR(661.69,", "661.7:^RMPR(661.7,", "661.8:^RMPR(661.8,", "661.9:^RMPR(661.9,");
  public static final List<String> MAPPED_RPCS = List.of("RMPR NPPD LIST", "RMPR TRANS LIST", "RMPR PT DEM", "RMPR PT ADD", "RMPR TRANS HISA", "RMPR TRANS HOME O2", "RMPR CRITICAL COM", "RMPR DIS LIST", "RMPR ADD ITEM", "RMPR LAST PT MOVEMENTS", "RMPR VEN ADDRESS", "RMPR CLINIC ENROLLMENT", "RMPR CPRS DISPLAY", "RMPR CLINIC LETTER LIST", "RMPR PENDING APPOINTMENTS", "RMPR IFCAP CHECK AUTH");
  public static final String PRIMARY_FILE_NUM = "661.1";
  public static final int DD_FILES_TYPED = 37;
  public static final int DD_FIELDS_TYPED = 632;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("660", buildSchema_660());
    map.put("660.1", buildSchema_660_1());
    map.put("661", buildSchema_661());
    map.put("661.1", buildSchema_661_1());
    map.put("661.11", buildSchema_661_11());
    map.put("661.2", buildSchema_661_2());
    map.put("661.3", buildSchema_661_3());
    map.put("661.4", buildSchema_661_4());
    map.put("661.41", buildSchema_661_41());
    map.put("661.5", buildSchema_661_5());
    map.put("661.6", buildSchema_661_6());
    map.put("661.63", buildSchema_661_63());
    map.put("661.69", buildSchema_661_69());
    map.put("661.7", buildSchema_661_7());
    map.put("661.8", buildSchema_661_8());
    map.put("661.9", buildSchema_661_9());
    map.put("662", buildSchema_662());
    map.put("663", buildSchema_663());
    map.put("663.2", buildSchema_663_2());
    map.put("663.3", buildSchema_663_3());
    map.put("663.4", buildSchema_663_4());
    map.put("664", buildSchema_664());
    map.put("664.1", buildSchema_664_1());
    map.put("664.2", buildSchema_664_2());
    map.put("664.3", buildSchema_664_3());
    map.put("664.4", buildSchema_664_4());
    map.put("665", buildSchema_665());
    map.put("665.1", buildSchema_665_1());
    map.put("665.2", buildSchema_665_2());
    map.put("665.4", buildSchema_665_4());
    map.put("665.72", buildSchema_665_72());
    map.put("667", buildSchema_667());
    map.put("667.1", buildSchema_667_1());
    map.put("667.2", buildSchema_667_2());
    map.put("667.3", buildSchema_667_3());
    map.put("668", buildSchema_668());
    map.put("669.1", buildSchema_669_1());
    return Map.copyOf(map);
  }

  private static void addFields_660_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY DATE", "entryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "665", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUEST DATE", "requestDate", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "4", "", List.of("I:INITIAL ISSUE", "R:REPLACE", "S:SPARE", "X:REPAIR", "5:RENTAL"), true));
    list.add(new FileManDD.FieldSpec("4", "ITEM", "item", "POINTER", "0", "6", "661", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.1", "HCPCS", "hcpcs", "POINTER", "0", "22", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.2", "VENDOR TRACKING NUMBER", "vendorTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.3", "BANK AUTHORIZATION NUMBER", "bankAuthorizationNumber", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "PSAS HCPCS", "psasHcpcs", "POINTER", "1", "4", "661.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.6", "STOCK ISSUE", "stockIssue", "POINTER", "1", "5", "661.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.7", "CPT MODIFIER", "cptModifier", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.8", "DATE CPT MODIFIER EXTRACTED", "dateCptModifierExtracted", "DATE_FM", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.9", "HCPCS-ICD9 CODING FLAG", "hcpcsIcd9CodingFlag", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.91", "CODING FLAG DATE", "codingFlagDate", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.92", "HIGH TECH ITEM", "highTechItem", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SHIP/DEL", "shipDel", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "PICKUP/DEL", "pickupDel", "SET_OF_CODES", "0", "26", "", List.of("P:PICKUP", "D:DELIVERY"), false));
    list.add(new FileManDD.FieldSpec("7", "VENDOR", "vendor", "POINTER", "0", "9", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "STATION", "station", "POINTER", "0", "10", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "SUSPENSE DATE", "suspenseDate", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.11", "SUSPENSE STATION", "suspenseStation", "POINTER", "10", "11", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.12", "PCE", "pce", "POINTER", "10", "12", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.13", "DATE SENT TO PCE", "dateSentToPce", "DATE_FM", "10", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "SUSPENSE STATUS", "suspenseStatus", "SET_OF_CODES", "10", "14", "", List.of("0:INCOMPLETE", "1:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("8.2", "DATE RX WRITTEN", "dateRxWritten", "DATE_FM", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.3", "INITIAL ACTION DATE", "initialActionDate", "DATE_FM", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.4", "COMPLETION DATE", "completionDate", "DATE_FM", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "TYPE OF REQUEST", "typeOfRequest", "STRING", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "SUSPENSE REQUESTOR", "suspenseRequestor", "POINTER", "10", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.61", "CONSULT REQUEST SERVICE", "consultRequestService", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "PROVISIONAL DIAGNOSIS", "provisionalDiagnosis", "STRING", "10", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.8", "SUSPENSE ICD", "suspenseIcd", "POINTER", "10", "8", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.9", "CONSULT", "consult", "POINTER", "10", "9", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERIAL NBR", "serialNbr", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "PRODUCT DESCRIPTION", "productDescription", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "PRODUCT MODEL", "productModel", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DELIVERY DATE", "deliveryDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FORM REQUESTED ON", "formRequestedOn", "SET_OF_CODES", "0", "13", "", List.of("1:PSC", "2:2421", "3:2237", "4:2529-3", "5:2529-7", "6:2474", "7:2431", "8:2914", "9:OTHER", "10:2520", "11:STOCK ISSUE", "12:INVENTORY ISSUE"), false));
    list.add(new FileManDD.FieldSpec("12", "SOURCE", "source", "SET_OF_CODES", "0", "14", "", List.of("V:VA", "C:COMMERCIAL"), true));
    list.add(new FileManDD.FieldSpec("13", "ACTION", "action", "SET_OF_CODES", "0", "5", "", List.of("1:LOAN", "2:CONDEMNED", "3:RETURNED", "4:INACTIVE", "5:LOST"), false));
    list.add(new FileManDD.FieldSpec("14", "TOTAL COST", "totalCost", "NUMBER", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "HISTORICAL DATA", "historicalData", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REMARKS", "remarks", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "RETURNED STATUS", "returnedStatus", "SET_OF_CODES", "0", "19", "", List.of("1:RETURNED", "2:CONDEMNED", "3:CANCELLED", "4:TURNED-IN", "5:LOST", "6:BROKEN"), false));
    list.add(new FileManDD.FieldSpec("17.5", "RETURN STATUS DATE", "returnStatusDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "*STATUS FLAG", "statusFlag", "SET_OF_CODES", "0", "21", "", List.of("D:DECEASED", "T:TRANSFERRED", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("19", "PATIENT NOTIFICATION FLAG", "patientNotificationFlag", "SET_OF_CODES", "3", "3", "", List.of("1:RE-SEND"), false));
    list.add(new FileManDD.FieldSpec("20", "DELIVERY VERIFICATION DATE", "deliveryVerificationDate", "DATE_FM", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.1", "DELIVERY VERIFICATION STATUS", "deliveryVerificationStatus", "SET_OF_CODES", "6", "2", "", List.of("1:RECEIVED", "2:NOT RECEIVED", "3:DAMAGED or INCOMPLETE", "4:RECEIVED not as ORDERED", "5:RECEIVED in ERROR"), false));
    list.add(new FileManDD.FieldSpec("21", "LOT NUMBER", "lotNumber", "STRING", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "*PRODUCT LINE", "productLine", "SET_OF_CODES", "0", "25", "", List.of("1:HEARING AIDS", "2:BATTERIES", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("23", "TRANSACTION", "transaction", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DESCRIPTION", "description", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DELIVER TO", "deliverTo", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "DATE REQUIRED", "dateRequired", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "INITIATOR", "initiator", "POINTER", "0", "27", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "EXTENDED DESCRIPTION", "extendedDescription", "WORD_PROCESSING", "DES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "INVENTORY POINT", "inventoryPoint", "POINTER", "1", "3", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PRIMARY ICD DIAGNOSIS CODE", "primaryIcdDiagnosisCode", "POINTER", "BA1", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "PRIMARY AGENT ORANGE EXPOSURE", "primaryAgentOrangeExposure", "SET_OF_CODES", "BA1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.2", "PRIMARY IONIZED RADIATION", "primaryIonizedRadiation", "SET_OF_CODES", "BA1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.3", "PRIMARY SERVICE-CONNECTED", "primaryServiceConnected", "SET_OF_CODES", "BA1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.4", "PRIMARY ENVIRONMENTAL CONT.", "primaryEnvironmentalCont", "SET_OF_CODES", "BA1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.5", "PRIMARY MST", "primaryMst", "SET_OF_CODES", "BA1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.6", "PRIMARY HEAD/NECK CANCER", "primaryHeadNeckCancer", "SET_OF_CODES", "BA1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.7", "PRIMARY COMBAT VET", "primaryCombatVet", "SET_OF_CODES", "BA1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31", "SECONDARY ICD DIAGNOSIS CODE 1", "secondaryIcdDiagnosisCode1", "POINTER", "BA2", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "SECONDARY AGENT ORANGE 1", "secondaryAgentOrange1", "SET_OF_CODES", "BA2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.2", "SECONDARY IONIZED RADIATION 1", "secondaryIonizedRadiation1", "SET_OF_CODES", "BA2", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.3", "SECONDARY SERVICE-CONNECTED 1", "secondaryServiceConnected1", "SET_OF_CODES", "BA2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.4", "SECONDARY ENVIRONMENTAL CONT 1", "secondaryEnvironmentalCont1", "SET_OF_CODES", "BA2", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.5", "SECONDARY MST 1", "secondaryMst1", "SET_OF_CODES", "BA2", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.6", "SECONDARY HEAD/NECK CANCER 1", "secondaryHeadNeckCancer1", "SET_OF_CODES", "BA2", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.7", "SECONDARY COMBAT VET 1", "secondaryCombatVet1", "SET_OF_CODES", "BA2", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "SECONDARY ICD DIAGNOSIS 2", "secondaryIcdDiagnosis2", "POINTER", "BA3", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "SECONDARY AGENT ORANGE 2", "secondaryAgentOrange2", "SET_OF_CODES", "BA3", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.2", "SECONDARY IONIZED RADIATION 2", "secondaryIonizedRadiation2", "SET_OF_CODES", "BA3", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.3", "SECONDARY SERVICE-CONNECTED 2", "secondaryServiceConnected2", "SET_OF_CODES", "BA3", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.4", "SECONDARY ENVIR. CONT. 2", "secondaryEnvirCont2", "SET_OF_CODES", "BA3", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static void addFields_660_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("32.5", "SECONDARY MST 2", "secondaryMst2", "SET_OF_CODES", "BA3", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.6", "SECONDARY HEAD/NECK CANCER 2", "secondaryHeadNeckCancer2", "SET_OF_CODES", "BA3", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.7", "SECONDARY COMBAT VET 2", "secondaryCombatVet2", "SET_OF_CODES", "BA3", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "SECONDARY ICD DIAGNOSIS 3", "secondaryIcdDiagnosis3", "POINTER", "BA4", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.1", "SECONDARY AGENT ORANGE 3", "secondaryAgentOrange3", "SET_OF_CODES", "BA4", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.2", "SECONDARY IONIZED RADIATION 3", "secondaryIonizedRadiation3", "SET_OF_CODES", "BA4", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.3", "SECONDARY SERVICE-CONNECTED 3", "secondaryServiceConnected3", "SET_OF_CODES", "BA4", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.4", "SECONDARY ENVIRON. CONT. 3", "secondaryEnvironCont3", "SET_OF_CODES", "BA4", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.5", "SECONDARY MST 3", "secondaryMst3", "SET_OF_CODES", "BA4", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.6", "SECONDARY HEAD/NECK CANCER 3", "secondaryHeadNeckCancer3", "SET_OF_CODES", "BA4", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.7", "SECONDARY COMBAT VET 3", "secondaryCombatVet3", "SET_OF_CODES", "BA4", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "OIF/OEF", "oifOef", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("35", "USER WHO EDIT", "userWhoEdit", "POINTER", "1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DATE EDITED", "dateEdited", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "HCPCS/ITEM", "hcpcsItem", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "HCPCS/ITEM DESCRIPTION", "hcpcsItemDescription", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.1", "EXCLUDE/WAIVER", "excludeWaiver", "SET_OF_CODES", "2", "3", "", List.of("E:EXCLUDED", "W:WAIVER"), false));
    list.add(new FileManDD.FieldSpec("38.7", "CONTRACT #", "contract", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.8", "NUMBER OF BIDS", "numberOfBids", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "DATE OF SERVICE", "dateOfService", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REQUESTING STATION", "requestingStation", "POINTER", "LB", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "ECMS ACTIONUID", "ecmsActionuid", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "UNIQUE ITEM ID", "uniqueItemId", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "TOTAL LABOR HOURS", "totalLaborHours", "NUMBER", "LB", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "TOTAL LABOR COST", "totalLaborCost", "NUMBER", "LB", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TOTAL MATERIAL COST", "totalMaterialCost", "NUMBER", "LB", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "TOTAL LAB COST", "totalLabCost", "NUMBER", "LB", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "COMPLETION DATE", "completionDate2", "DATE_FM", "LB", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LAB REMARKS", "labRemarks", "STRING", "LB", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "AMIS NEW CODE", "amisNewCode", "POINTER", "AM", "9", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AMIS DATE", "amisDate", "DATE_FM", "AM", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "AM", "3", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("63", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "AM", "4", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC", "4:ELIGIBILITY REFORM"), false));
    list.add(new FileManDD.FieldSpec("64", "ADMIN REPAIR AMIS CODE", "adminRepairAmisCode", "POINTER", "AM", "5", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "AMIS GROUPER", "amisGrouper", "NUMBER", "AMS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "SOURCE OF PROCUREMENT", "sourceOfProcurement", "SET_OF_CODES", "LB", "3", "", List.of("O:ORTHOTIC LAB", "R:RESTORATION LAB", "S:SHOE LAST CLINIC", "W:WHEELCHAIR REPAIR SHOP", "N:NATIONAL FOOT CENTER", "D:DENVER DISTRIBUTION CENTER"), false));
    list.add(new FileManDD.FieldSpec("70", "RECEIVING STATION", "receivingStation", "POINTER", "LB", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "WORK ORDER NUMBER", "workOrderNumber", "POINTER", "LB", "5", "664.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "2529-3", "f72_25293", "POINTER", "LB", "10", "664.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("72.5", "FREE TEXT WO #", "freeTextWo", "STRING", "LB", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "LAB AMIS DATE", "labAmisDate", "DATE_FM", "LBA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "ORTHOTICS LAB CODE", "orthoticsLabCode", "POINTER", "LBA", "2", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "ORTHOTICS LAB REPAIR CODE", "orthoticsLabRepairCode", "POINTER", "LBA", "3", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "RESTORATION LAB CODE", "restorationLabCode", "POINTER", "LBA", "4", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "RESTORATIONS LAB REPAIR CODE", "restorationsLabRepairCode", "POINTER", "LBA", "5", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "0", "8", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "AMIS FLAG", "amisFlag", "SET_OF_CODES", "AM", "6", "", List.of("1:NO ADMIN COUNT"), false));
    list.add(new FileManDD.FieldSpec("80", "WORK FOR OTHER STATION", "workForOtherStation", "SET_OF_CODES", "LB", "13", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("81", "NO ADMIN COUNT", "noAdminCount", "SET_OF_CODES", "AM", "2", "", List.of("1:NO COUNT"), false));
    list.add(new FileManDD.FieldSpec("82", "NO LAB COUNT", "noLabCount", "SET_OF_CODES", "LB", "14", "", List.of("1:NO COUNT"), false));
    list.add(new FileManDD.FieldSpec("83", "BACKLOG DATE", "backlogDate", "DATE_FM", "LBA", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "HISTORICAL ITEM", "historicalItem", "STRING", "HST", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.1", "DALC REFERENCE NUMBER", "dalcReferenceNumber", "STRING", "HSTV1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.2", "DALC BILL DATE", "dalcBillDate", "DATE_FM", "HSTV1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89.3", "DALC ORDERING STATION", "dalcOrderingStation", "STRING", "HSTV1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "HISTORICAL STATION", "historicalStation", "STRING", "HST", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "HISTORICAL VENDOR", "historicalVendor", "STRING", "HST", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "HISTORICAL VENDOR PHONE", "historicalVendorPhone", "STRING", "HSTV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "HISTORICAL STREET ADD", "historicalStreetAdd", "STRING", "HSTV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "HISTORICAL CITY", "historicalCity", "STRING", "HSTV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "HISTORICAL STATE", "historicalState", "STRING", "HSTV1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "HISTORICAL ZIP", "historicalZip", "STRING", "HSTV1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "HISTORICAL RECORD", "historicalRecord", "NUMBER", "HST", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "PFSS", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PFSS CHARGE ID", "pfssChargeId", "NUMBER", "PFSS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LATEST PSAS HCPCS", "latestPsasHcpcs", "POINTER", "PFSS", "3", "661.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "LATEST QTY", "latestQty", "NUMBER", "PFSS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "LATEST TOTAL COST", "latestTotalCost", "NUMBER", "PFSS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "LATEST ORDERING PROVIDER", "latestOrderingProvider", "POINTER", "PFSS", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "PFSS ACCOUNT FLAG", "pfssAccountFlag", "SET_OF_CODES", "PFSS", "7", "", List.of("1:READY TO PROCESS"), false));
    list.add(new FileManDD.FieldSpec("107", "PFSS CHARGE FLAG", "pfssChargeFlag", "SET_OF_CODES", "PFSS", "8", "", List.of("1:READY TO PROCESS"), false));
  }

  private static FileManDD.FileSchema buildSchema_660() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(151);
    addFields_660_0(list);
    addFields_660_1(list);
    return new FileManDD.FileSchema("660", "RECORD OF PROS APPLIANCE/REPAIR", "^RMPR(660,", List.copyOf(list));
  }

  private static void addFields_660_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ITEM", "item", "POINTER", "0", "3", "661", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QUANTITY", "quantity", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "COST", "cost", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SERIAL NUMBER", "serialNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE OF RETURN", "dateOfReturn", "DATE_FM", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "INVENTORY POINT", "inventoryPoint", "POINTER", "0", "12", "445", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "APPLIANCE REPAIR", "applianceRepair", "POINTER", "0", "16", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RETURNED STATUS", "returnedStatus", "SET_OF_CODES", "0", "14", "", List.of("1:RETURNED", "2:CONDEMNED", "3:TURNED-IN", "4:LOST", "5:BROKEN"), true));
    list.add(new FileManDD.FieldSpec("14", "STATION", "station", "POINTER", "0", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "OBLIGATION NUMBER", "obligationNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "AUTO-ADAPTIVE ITEM", "autoAdaptiveItem", "POINTER", "0", "21", "667.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "AUTO-ADAPTIVE TRANSACTION", "autoAdaptiveTransaction", "POINTER", "0", "22", "667.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_660_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_660_1_0(list);
    return new FileManDD.FileSchema("660.1", "PROS RETURNED/CONDEMNED", "^RMPR(660.1,", List.copyOf(list));
  }

  private static void addFields_661_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "441", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AMIS ADMIN NEW CODE", "amisAdminNewCode", "POINTER", "0", "3", "663", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "AMIS ADMIN REPAIR CODE", "amisAdminRepairCode", "POINTER", "0", "4", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AMIS ORTHOTIC NEW CODE", "amisOrthoticNewCode", "POINTER", "0", "5", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AMIS ORTHOTICS REPAIR CODE", "amisOrthoticsRepairCode", "POINTER", "0", "6", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AMIS RESTORATION NEW CODE", "amisRestorationNewCode", "POINTER", "0", "7", "663", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "AMIS RESTORATIONS REPAIR CODE", "amisRestorationsRepairCode", "POINTER", "0", "8", "663", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_661_0(list);
    return new FileManDD.FileSchema("661", "PROS ITEM MASTER", "^RMPR(661,", List.copyOf(list));
  }

  private static void addFields_661_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HCPCS", "hcpcs", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CPT MODIFIER", "cptModifier", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "NON-BILLABLE FLAG", "nonBillableFlag", "SET_OF_CODES", "4", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "NEW HCPC CODE", "newHcpcCode", "POINTER", "0", "3", "661.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "DATE/TIME LAST UPDATE", "dateTimeLastUpdate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "LAST UPDATE", "lastUpdate", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "VERSION DATE", "versionDate", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CPT", "cpt", "POINTER", "0", "4", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("4", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NPPD REPAIR CODE", "nppdRepairCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "NPPD NEW CODE", "nppdNewCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DESCRIPTION", "description", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CALCULATION FLAG", "calculationFlag", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INVENTORY FLAG", "inventoryFlag", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "PRE-DETERMINED LAB TIME", "preDeterminedLabTime", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ITEM", "item", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RENTAL FLAG", "rentalFlag", "SET_OF_CODES", "5", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_661_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_661_1_0(list);
    return new FileManDD.FileSchema("661.1", "PROSTHETIC HCPCS", "^RMPR(661.1,", List.copyOf(list));
  }

  private static void addFields_661_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HCPCS", "hcpcs", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATION", "station", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SOURCE", "source", "SET_OF_CODES", "0", "5", "", List.of("V:VA", "C:COMMERCIAL"), false));
    list.add(new FileManDD.FieldSpec("5", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "0", "6", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PSAS ITEM", "psasItem", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "ITEM MASTER", "itemMaster", "POINTER", "0", "8", "661", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:ACTIVE", "1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("9", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_661_11_0(list);
    return new FileManDD.FileSchema("661.11", "PROSTHETICS HCPCS ITEM MASTER FILE", "^RMPR(661.11,", List.copyOf(list));
  }

  private static void addFields_661_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SOURCE", "source", "SET_OF_CODES", "0", "3", "", List.of("V:VA", "C:COMMERCIAL"), false));
    list.add(new FileManDD.FieldSpec("3", "HCPCS", "hcpcs", "POINTER", "0", "4", "661.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "0", "5", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER", "user", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QTY", "qty", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HCPCS/ITEM", "hcpcsItem", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QTY ORDERED", "qtyOrdered", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "QTY RECEIVED", "qtyReceived", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CURRENT BALANCE", "currentBalance", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMMENT", "comment", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CURRENT TOTAL COST", "currentTotalCost", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SERIAL NUMBER", "serialNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STATION", "station", "POINTER", "0", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LOCATION", "location", "POINTER", "0", "16", "661.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "AVERAGE COST", "averageCost", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LAB HOUR", "labHour", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LABOR COST", "laborCost", "NUMBER", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_661_2_0(list);
    return new FileManDD.FileSchema("661.2", "PROS STOCK ITEM RECORD", "^RMPR(661.2,", List.copyOf(list));
  }

  private static void addFields_661_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ADDRESS", "address", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "STATION", "station", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HCPCS", "hcpcs", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_661_3_0(list);
    return new FileManDD.FileSchema("661.3", "PROS ITEM LOCATION", "^RMPR(661.3,", List.copyOf(list));
  }

  private static void addFields_661_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HCPCS", "hcpcs", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATION", "station", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "RE-ORDER QUANTITY", "reOrderQuantity", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUANTITY ON ORDER", "quantityOnOrder", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LOCATION", "location", "POINTER", "0", "7", "661.5", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_661_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_661_4_0(list);
    return new FileManDD.FileSchema("661.4", "HCPCS INVENTORY", "^RMPR(661.4,", List.copyOf(list));
  }

  private static void addFields_661_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE ORDERED", "dateOrdered", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VENDOR", "vendor", "POINTER", "0", "5", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HCPCS", "hcpcs", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE RECIEVED", "dateRecieved", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTY ORDERED", "qtyOrdered", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QTY RECIEVED", "qtyRecieved", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "COMMENTS", "comments", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("C:CANCELLED", "O:OPEN", "R:RECEIVED"), false));
  }

  private static FileManDD.FileSchema buildSchema_661_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_661_41_0(list);
    return new FileManDD.FileSchema("661.41", "HCPCS INVENTORY ORDER AND REORDER", "^RMPR(661.41,", List.copyOf(list));
  }

  private static void addFields_661_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADDRESS", "address", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS CHANGE DATE", "statusChangeDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "USER", "user", "POINTER", "0", "6", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_661_5_0(list);
    return new FileManDD.FileSchema("661.5", "PROSTHETIC STOCK LOCATION", "^RMPR(661.5,", List.copyOf(list));
  }

  private static void addFields_661_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HCPCS", "hcpcs", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE&TIME STAMP", "dateTimeStamp", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SEQUENCE", "sequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "4", "", List.of("1:RECEIPT", "2:ORDER", "3:PATIENT ISSUE", "4:ISSUE TO LAB", "5:RETURN TO VENDOR", "6:WRITE OFF", "7:TRANSFER", "8:RETURN IN", "9:RECONCILE"), false));
    list.add(new FileManDD.FieldSpec("5", "QUANTITY", "quantity", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VALUE", "value", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COMMENT", "comment", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "USER", "user", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "VENDOR", "vendor", "POINTER", "0", "12", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STATION", "station", "POINTER", "0", "13", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LOCATION", "location", "POINTER", "0", "14", "661.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_661_6_0(list);
    return new FileManDD.FileSchema("661.6", "PROSTHETIC INVENTORY TRANSACTION", "^RMPR(661.6,", List.copyOf(list));
  }

  private static void addFields_661_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INVENTORY TRANSACTION", "inventoryTransaction", "POINTER", "0", "1", "661.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT TRANSACTION", "patientTransaction", "POINTER", "0", "2", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONVERSION POINTER", "conversionPointer", "POINTER", "0", "3", "661.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HCPCS", "hcpcs", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE&TIME", "dateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STATION", "station", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LOCATION", "location", "POINTER", "0", "8", "661.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VENDOR", "vendor", "POINTER", "0", "9", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COST", "cost", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "0", "11", "420.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "QUANTITY", "quantity", "NUMBER", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_661_63_0(list);
    return new FileManDD.FileSchema("661.63", "PROSTHETIC TRANSACTION PATIENT ISSUE", "^RMPR(661.63,", List.copyOf(list));
  }

  private static void addFields_661_69_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION POINTER", "transactionPointer", "POINTER", "0", "1", "661.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "GAIN/LOSS", "gainLoss", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GAIN/LOSS VALUE", "gainLossValue", "NUMBER", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_69() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_661_69_0(list);
    return new FileManDD.FileSchema("661.69", "PROSTHETIC INVENTORY GAIN/LOSS", "^RMPR(661.69,", List.copyOf(list));
  }

  private static void addFields_661_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HCPCS", "hcpcs", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE&TIME STAMP", "dateTimeStamp", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SEQUENCE", "sequence", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATION", "station", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LOCATION", "location", "POINTER", "0", "6", "661.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QUANTITY", "quantity", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VALUE", "value", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "UNIT OF ISSUE", "unitOfIssue", "POINTER", "0", "9", "420.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_661_7_0(list);
    return new FileManDD.FileSchema("661.7", "PROSTHETIC CURRENT STOCK", "^RMPR(661.7,", List.copyOf(list));
  }

  private static void addFields_661_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VENDOR UCC CODE", "vendorUccCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRODUCT UCC CODE", "productUccCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VENDOR VA CODE", "vendorVaCode", "POINTER", "0", "3", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HCPCS CODE", "hcpcsCode", "POINTER", "0", "4", "661.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HCPCS ITEM", "hcpcsItem", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_661_8_0(list);
    return new FileManDD.FileSchema("661.8", "VENDOR PRODUCT HCPCS MAP", "^RMPR(661.8,", List.copyOf(list));
  }

  private static void addFields_661_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HCPCS", "hcpcs", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HCPCS ITEM", "hcpcsItem", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "STATION", "station", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TOTAL QUANTITY", "totalQuantity", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TOTAL VALUE", "totalValue", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_661_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_661_9_0(list);
    return new FileManDD.FileSchema("661.9", "PROSTHETICS HCPCS RUNNING BALANCE", "^RMPR(661.9,", List.copyOf(list));
  }

  private static void addFields_662_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ARABIC DISABILITY NAME", "arabicDisabilityName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MAJOR DISABILITY CODE SYMBOLS", "majorDisabilityCodeSymbols", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "GROUP EXTENT OF DISABILITY", "groupExtentOfDisability", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "DISABILITY GROUPING", "disabilityGrouping", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CORRESPONDING MAS DISABILITY", "correspondingMasDisability", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_662() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_662_0(list);
    return new FileManDD.FileSchema("662", "PROS DISABILITY CODE", "^RMPR(662,", List.copyOf(list));
  }

  private static void addFields_663_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RATIO", "ratio", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LINE DESCRIPTION", "lineDescription", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ISSUE/REPAIR CODE", "issueRepairCode", "SET_OF_CODES", "0", "4", "", List.of("A:ADMINISTRATIVE ISSUE", "AR:ADMINISTRATIVE REPAIR", "O:ORTHOTIC LAB", "R:RESTORATION LAB", "OR:ORTHOTIC LAB REPAIR", "RR:RESTORATION LAB REPAIR"), false));
    list.add(new FileManDD.FieldSpec("3.5", "AMIS SEGMENT NO", "amisSegmentNo", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_663() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_663_0(list);
    return new FileManDD.FileSchema("663", "PROS AMIS CODES", "^RMPR(663,", List.copyOf(list));
  }

  private static void addFields_663_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DAY OF AMIS RUN", "dayOfAmisRun", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TRANSMISSION", "transmission", "SET_OF_CODES", "0", "2", "", List.of("1:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("1", "NEW AMIS CATEGORY", "newAmisCategory", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPAIR AMIS CATEGORY", "repairAmisCategory", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "START DATE", "startDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STOP DATE", "stopDate", "DATE_FM", "3", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_663_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_663_2_0(list);
    return new FileManDD.FileSchema("663.2", "ACTIVITIES NEW/REPAIR WORKSHEET TOTALS", "^RMPRA(663.2,", List.copyOf(list));
  }

  private static void addFields_663_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SC VIETNAM 1ST QTR", "scVietnam1stQtr", "NUMBER", "1ST", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ALL OTHER SC 1ST QTR", "allOtherSc1stQtr", "NUMBER", "1ST", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NSC A&A 1ST QTR", "nscAA1stQtr", "NUMBER", "1ST", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OTHERS ELIGIBLE 1ST QTR", "othersEligible1stQtr", "NUMBER", "1ST", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SC VIETNAM 2ND QTR", "scVietnam2ndQtr", "NUMBER", "2ND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ALL OTHER SC 2ND QTR", "allOtherSc2ndQtr", "NUMBER", "2ND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NSC A&A 2ND QTR", "nscAA2ndQtr", "NUMBER", "2ND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OTHERS ELIGIBLE 2ND QTR", "othersEligible2ndQtr", "NUMBER", "2ND", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SC VIETNAM 3RD QTR", "scVietnam3rdQtr", "NUMBER", "3RD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ALL OTHER SC 3RD QTR", "allOtherSc3rdQtr", "NUMBER", "3RD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NSC A&A 3RD QTR", "nscAA3rdQtr", "NUMBER", "3RD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OTHERS ELIGIBLE 3RD QTR", "othersEligible3rdQtr", "NUMBER", "3RD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SC VIETNAM 4TH QTR", "scVietnam4thQtr", "NUMBER", "4TH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ALL OTHER SC 4TH QTR", "allOtherSc4thQtr", "NUMBER", "4TH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NSC A&A 4TH QTR", "nscAA4thQtr", "NUMBER", "4TH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "OTHERS ELIGIBLE 4TH QTR", "othersEligible4thQtr", "NUMBER", "4TH", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SC ADD", "scAdd", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "SC DEL", "scDel", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SC NEW", "scNew", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AO ADD", "aoAdd", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "AO DEL", "aoDel", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "AO NEW", "aoNew", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "NSC ADD", "nscAdd", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "NSC DEL", "nscDel", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "NSC NEW", "nscNew", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "OT ADD", "otAdd", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "OT DEL", "otDel", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OT NEW", "otNew", "NUMBER", "0", "13", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_663_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_663_3_0(list);
    return new FileManDD.FileSchema("663.3", "PROSTHETIC DISABILITY WORKSHEET", "^RMPRA(663.3,", List.copyOf(list));
  }

  private static void addFields_663_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPOINTMENT DATE/TIME", "appointmentDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LENGTH OF APP'T", "lengthOfAppT", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPOINTMENT CANCELLED", "appointmentCancelled", "SET_OF_CODES", "0", "4", "", List.of("C:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("4", "REFERRING STATION", "referringStation", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REASON FOR REFERRAL", "reasonForReferral", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACTION", "action", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CHECK-IN", "checkIn", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLINIC", "clinic", "POINTER", "0", "9", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CLOSED DATE/TIME", "closedDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS", "status", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_663_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_663_4_0(list);
    return new FileManDD.FileSchema("663.4", "PROSTHETIC APPOINTMENT WORKSHEET", "^RMPRA(663.4,", List.copyOf(list));
  }

  private static void addFields_664_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "OBLIGATION NUMBER", "obligationNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BILLING ITEM", "billingItem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "CANCELLATION REMARKS", "cancellationRemarks", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.2", "CANCELLED BY", "cancelledBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VENDOR", "vendor", "POINTER", "0", "4", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "C.P.", "cP", "POINTER", "0", "6", "410", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "REFERENCE", "reference", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.1", "IFCAP ORDER", "ifcapOrder", "POINTER", "4", "6", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "PURCHASE CARD REFERENCE", "purchaseCardReference", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLOSE OUT DATE", "closeOutDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "CLOSE-OUT REMARKS", "closeOutRemarks", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "CLOSED BY", "closedBy", "POINTER", "2", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "LAST IFCAP AMEND BY", "lastIfcapAmendBy", "POINTER", "2", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "LAST AMEND TOTAL", "lastAmendTotal", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.8", "LAST AMEND REPRINT OK", "lastAmendReprintOk", "SET_OF_CODES", "2", "10", "", List.of("1:Y"), false));
    list.add(new FileManDD.FieldSpec("10", "INITIATOR", "initiator", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EST. SHIPPING CHARGE", "estShippingCharge", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACT. SHIPPING CHARGE", "actShippingCharge", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SHIPPING ENTRY", "shippingEntry", "POINTER", "0", "12", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PICKUP/DELIVERY REMARKS", "pickupDeliveryRemarks", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FORM TYPE", "formType", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PSC CATEGORY", "pscCategory", "SET_OF_CODES", "2", "5", "", List.of("W:WHEELCHAIR", "O:BRACE", "B:BLIND AIDS", "A:ART. LIMBS"), false));
    list.add(new FileManDD.FieldSpec("17", "PERCENT DISCOUNT", "percentDiscount", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "STATION NAME", "stationName", "POINTER", "0", "14", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DELIVER TO", "deliverTo", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATE REQUIRED", "dateRequired", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DELIVERY TIME", "deliveryTime", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "DELIVER TO ATTENTION", "deliverToAttention", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "WORK ORDER NUMBER", "workOrderNumber", "POINTER", "0", "15", "664.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LAB TECHNICIAN", "labTechnician", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "2529-3", "f24_25293", "POINTER", "0", "17", "664.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PURCHASE CARD NUMBER", "purchaseCardNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BANK AUTHORIZATION NUMBER", "bankAuthorizationNumber", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "EST AMOUNT", "estAmount", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CLOSE-OUT AMOUNT", "closeOutAmount", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "NEW PURCHASE CARD NUMBER", "newPurchaseCardNumber", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUDIT REPAIR", "auditRepair", "POINTER", "4", "8", "440.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "AUDIT DATE", "auditDate", "DATE_FM", "4", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(41);
    addFields_664_0(list);
    return new FileManDD.FileSchema("664", "PROSTHETICS 1358", "^RMPR(664,", List.copyOf(list));
  }

  private static void addFields_664_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "STATION", "station", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "REQUESTING STATION", "requestingStation", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SUSPENSE RECORD", "suspenseRecord", "POINTER", "0", "8", "668", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ELIGIBILITY STATUS", "eligibilityStatus", "SET_OF_CODES", "0", "6", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), false));
    list.add(new FileManDD.FieldSpec(".07", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "0", "22", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC"), false));
    list.add(new FileManDD.FieldSpec(".081", "OTHER DESCRIPTION", "otherDescription", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE REQUIRED", "dateRequired", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "RECEIVING STATION", "receivingStation", "POINTER", "0", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "10", "", List.of("I:INITIAL", "X:REPAIR", "S:SPARE", "R:REPLACE"), false));
    list.add(new FileManDD.FieldSpec("2", "SOURCE OF PROCUREMENT", "sourceOfProcurement", "SET_OF_CODES", "0", "11", "", List.of("O:ORTHOTICS/PROSTHETICS", "R:RESTORATION LAB", "S:SHOE LAST CLINIC", "W:WHEELCHAIR REPAIR SHOP", "N:NATIONAL FOOT CENTER", "D:DDC", "E:EYEGLASS"), false));
    list.add(new FileManDD.FieldSpec("4", "WORK ORDER NUMBER", "workOrderNumber", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DISABILITY CODE", "disabilityCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ITEM", "item", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CANCELLED BY", "cancelledBy", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CANCEL DATE", "cancelDate", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RETURNED BY", "returnedBy", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RETURN DATE", "returnDate", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CANCELLATION REMARKS", "cancellationRemarks", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "RETURN TO LAB REASON", "returnToLabReason", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "WARD LOCATION", "wardLocation", "POINTER", "CDR", "1", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.1", "PHYSICIAN", "physician", "POINTER", "CDR", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.2", "DIAGNOSIS", "diagnosis", "STRING", "CDR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.3", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "CDR", "4", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.4", "PHYSICIAN EXTENSION", "physicianExtension", "STRING", "CDR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REQUESTING OFFICIAL", "requestingOfficial", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "APPROVING OFFICIAL", "approvingOfficial", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TECHNICIAN", "technician", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STATUS", "status", "SET_OF_CODES", "0", "17", "", List.of("P:PENDING ASSIGNMENT", "A:ASSIGNED TO TECHNICIAN", "C:COMPLETED", "CA:CANCELLED", "R:RETURNED TO TECHNICIAN", "PC:PENDING COMPLETION", "D:DELETED", "I:INCOMPLETE", "S:STOCK ISSUE"), false));
    list.add(new FileManDD.FieldSpec("17", "REQUESTOR DATE", "requestorDate", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "APPROVING DATE", "approvingDate", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DATE ASSIGNED", "dateAssigned", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATE DELIVERED", "dateDelivered", "DATE_FM", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INSPECTING OFFICIAL", "inspectingOfficial", "POINTER", "0", "21", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "COMPLETED BY", "completedBy", "POINTER", "0", "25", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CLOSE-OUT DATE", "closeOutDate", "DATE_FM", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DELIVERY STATUS", "deliveryStatus", "SET_OF_CODES", "0", "27", "", List.of("1:ISSUED TO VETERAN", "2:DELIVERED TO VETERAN", "3:AWAITING VETERAN PICKUP"), false));
    list.add(new FileManDD.FieldSpec("25", "TOTAL MATERIALS COST", "totalMaterialsCost", "NUMBER", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TOTAL COST", "totalCost", "NUMBER", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ASSIGNED BY", "assignedBy", "POINTER", "7", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NO ADMIN COUNT", "noAdminCount", "SET_OF_CODES", "0", "23", "", List.of("1:NO COUNT"), false));
    list.add(new FileManDD.FieldSpec("29", "AUDIT DATE", "auditDate", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "JOB # COUNT", "jobCount", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "AMIS GROUPER", "amisGrouper", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NO LAB COUNT", "noLabCount", "SET_OF_CODES", "0", "20", "", List.of("1:NO COUNT"), false));
    list.add(new FileManDD.FieldSpec("33", "DATE ITEM RECEIVED", "dateItemReceived", "DATE_FM", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "NO COUNT WORK ORDER", "noCountWorkOrder", "POINTER", "0", "12", "664.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_664_1_0(list);
    return new FileManDD.FileSchema("664.1", "PROSTHETIC 2529-3", "^RMPR(664.1,", List.copyOf(list));
  }

  private static void addFields_664_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORK ORDER NUMBER", "workOrderNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLIANCE/REPAIR", "applianceRepair", "POINTER", "0", "2", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "STATION", "station", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "JOB NUMBER", "jobNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.8", "DATE", "date", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MATERIALS USED", "materialsUsed", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EST. SHIPPING CHARGE", "estShippingCharge", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACTUAL SHIPPING CHARGE", "actualShippingCharge", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REFERRAL STATION", "referralStation", "POINTER", "0", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WORK FOR OTHER STATION", "workForOtherStation", "SET_OF_CODES", "0", "9", "", List.of("1:OTHER STATION"), false));
    list.add(new FileManDD.FieldSpec("8", "DATE COMPLETED", "dateCompleted", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "COMPLETED BY", "completedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DATE MEASURED", "dateMeasured", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CHECKED BY", "checkedBy", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REMARKS", "remarks", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_664_2_0(list);
    return new FileManDD.FileSchema("664.2", "PROSTHETIC WORK ORDER", "^RMPR(664.2,", List.copyOf(list));
  }

  private static void addFields_664_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "APPLIANCE/REPAIR", "applianceRepair", "POINTER", "0", "2", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TECHNICIAN", "technician", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_664_3_0(list);
    return new FileManDD.FileSchema("664.3", "PROSTHETIC LAB HOURS DATE", "^RMPR(664.3,", List.copyOf(list));
  }

  private static void addFields_664_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE RECEIVED", "dateReceived", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WORK ORDER NUMBER", "workOrderNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORDERING STATION", "orderingStation", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NUMBER ITEMS COMPLETED", "numberItemsCompleted", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SC PATIENTS SERVED", "scPatientsServed", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NSC PATIENTS SERVED", "nscPatientsServed", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MATERIAL COST", "materialCost", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LABOR HOURS", "laborHours", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LABOR MINUTES", "laborMinutes", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TOTAL LABOR COST", "totalLaborCost", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "BACKLOG NUMBER ITEMS", "backlogNumberItems", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "BACKLOG LABOR HOURS", "backlogLaborHours", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "BACKLOG LABOR MINUTES", "backlogLaborMinutes", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COST CHARGED", "costCharged", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AMIS STATION", "amisStation", "POINTER", "0", "15", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "SEGMENT NUMBER", "segmentNumber", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "AMIS CODE", "amisCode", "POINTER", "0", "17", "663", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_664_4_0(list);
    return new FileManDD.FileSchema("664.4", "PROS LABORATORY/RESTORATIONS WORKSHEET", "^RMPRA(664.4,", List.copyOf(list));
  }

  private static void addFields_665_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.5", "DATE OF CLOTHING ALLOWANCE", "dateOfClothingAllowance", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PROSTHETIC DISABILITY CODE", "prostheticDisabilityCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PSC ISSUE CARD", "pscIssueCard", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*AUTOMOBILE ACQUISITION", "automobileAcquisition", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "OTHER DATA", "otherData", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.1", "HOME OXYGEN ELIGIBILITY", "homeOxygenEligibility", "SET_OF_CODES", "RMPOA", "1", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("19.11", "SPECIAL NSC/OP CATEGORY", "specialNscOpCategory", "SET_OF_CODES", "RMPOA", "5", "", List.of("1:SPECIAL LEGISLATION", "2:A & A", "3:PHC", "4:ELIGIBILITY REFORM"), false));
    list.add(new FileManDD.FieldSpec("19.12", "HOME OXYGEN CONTRACT LOCATION", "homeOxygenContractLocation", "POINTER", "RMPOA", "7", "669.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.13", "HOME OXYGEN LETTER TO BE SENT", "homeOxygenLetterToBeSent", "POINTER", "RMPOA", "8", "665.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.14", "HO LETTER 1 DATE", "hoLetter1Date", "DATE_FM", "RMPOA", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.15", "HO LETTER 1 CODE", "hoLetter1Code", "SET_OF_CODES", "RMPOA", "10", "", List.of("P:PRINTED", "D:DELETED"), false));
    list.add(new FileManDD.FieldSpec("19.16", "HO LETTER 2 DATE", "hoLetter2Date", "DATE_FM", "RMPOA", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.17", "HO LETTER 2 CODE", "hoLetter2Code", "SET_OF_CODES", "RMPOA", "12", "", List.of("P:PRINTED", "D:DELETED"), false));
    list.add(new FileManDD.FieldSpec("19.18", "HO LETTER 3 DATE", "hoLetter3Date", "DATE_FM", "RMPOA", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.19", "HO LETTER 3 CODE", "hoLetter3Code", "SET_OF_CODES", "RMPOA", "14", "", List.of("P:PRINTED", "D:DELETED"), false));
    list.add(new FileManDD.FieldSpec("19.2", "HOME OXYGEN ACTIVATION DATE", "homeOxygenActivationDate", "DATE_FM", "RMPOA", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19.3", "HOME OXYGEN PRESCRIPTION", "homeOxygenPrescription", "MULTIPLE", "RMPOB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.4", "HOME OXYGEN ITEM", "homeOxygenItem", "MULTIPLE", "RMPOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "HOME OXYGEN INACTIVATION DATE", "homeOxygenInactivationDate", "DATE_FM", "RMPOA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.6", "HOME OXYGEN INACTIVAT. REASON", "homeOxygenInactivatReason", "SET_OF_CODES", "RMPOA", "4", "", List.of("D:DISCONTINUED BY PATIENT", "R:Rx EXPIRED", "M:MD DISCONTINUED", "P:PATIENT DECEASED", "I:INPATIENT STATUS", "E:ENTERED IN ERROR"), false));
    list.add(new FileManDD.FieldSpec("19.7", "HOME OXYGEN INACTIVATED BY", "homeOxygenInactivatedBy", "POINTER", "RMPOA", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "HEIGHT (INCHES)", "heightInches", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "WEIGHT (POUNDS)", "weightPounds", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "EYE COLOR", "eyeColor", "SET_OF_CODES", "10", "3", "", List.of("B:BLACK", "BL:BLUE", "GR:GREEN", "GY:GRAY", "BR:BROWN", "H:HAZEL", "W:WHITE", "P:PINK"), false));
    list.add(new FileManDD.FieldSpec("23", "HAIR COLOR", "hairColor", "SET_OF_CODES", "10", "4", "", List.of("B:BLACK", "BR:BROWN", "A:AUBURN", "GY:GRAY", "W:WHITE", "BL:BLONDE", "R:RED"), false));
    list.add(new FileManDD.FieldSpec("30", "CRITICAL COMMENTS", "criticalComments", "WORD_PROCESSING", "8", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_665() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_665_0(list);
    return new FileManDD.FileSchema("665", "PROSTHETICS PATIENT", "^RMPR(665,", List.copyOf(list));
  }

  private static void addFields_665_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE VISIT OPENED", "dateVisitOpened", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME/INSTITUTION", "patientNameInstitution", "POINTER", "0", "2", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF VISIT", "typeOfVisit", "SET_OF_CODES", "0", "3", "", List.of("H:HOME", "L:LIAISON"), true));
    list.add(new FileManDD.FieldSpec("3", "VISITOR", "visitor", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE VISIT CLOSED", "dateVisitClosed", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "TOTAL HOURS", "totalHours", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REASON FOR VISIT", "reasonForVisit", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATION", "station", "POINTER", "0", "7", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_665_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_665_1_0(list);
    return new FileManDD.FileSchema("665.1", "PROSTHETIC HOME/LIAISON VISITS", "^RMPR(665.1,", List.copyOf(list));
  }

  private static void addFields_665_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LETTER TEXT", "letterText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DENIAL FLAG", "denialFlag", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "ADP FL 10-90 FLAG", "adpFl1090Flag", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "NON EDITABLE LETTER", "nonEditableLetter", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_665_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_665_2_0(list);
    return new FileManDD.FileSchema("665.2", "PROS LETTER", "^RMPR(665.2,", List.copyOf(list));
  }

  private static void addFields_665_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "LETTER TO:", "letterTo", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LETTER TYPE", "letterType", "POINTER", "0", "2", "665.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINTED DATE", "printedDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LETTER", "letter", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EMPLOYEE", "employee", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DENIAL FLAG", "denialFlag", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "STATION", "station", "POINTER", "0", "6", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VENDOR", "vendor", "POINTER", "2", "1", "440", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ITEM", "item", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SIGNED BY", "signedBy", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SIGNER'S TITLE", "signerSTitle", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NON-AMIS GENERATION DATE", "nonAmisGenerationDate", "DATE_FM", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_665_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_665_4_0(list);
    return new FileManDD.FileSchema("665.4", "PROS LETTER TRANSACTION FILE", "^RMPR(665.4,", List.copyOf(list));
  }

  private static void addFields_665_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "669.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BILLING MONTH", "billingMonth", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_665_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_665_72_0(list);
    return new FileManDD.FileSchema("665.72", "HOME OXYGEN TRANSACTIONS FILE", "^RMPO(665.72,", List.copyOf(list));
  }

  private static void addFields_667_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VEHICLE ID#", "vehicleId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "665", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VAF21-4502 DATE", "vaf214502Date", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "ANKYLOSIS OR VOC REHAB", "ankylosisOrVocRehab", "SET_OF_CODES", "0", "9", "", List.of("A:ANKYLOSIS", "V:VOC REHAB"), false));
    list.add(new FileManDD.FieldSpec("2.2", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "2", "2", "", List.of("I:INITIAL ISSUE", "R:REPLACE", "S:SPARE", "X:REPAIR"), true));
    list.add(new FileManDD.FieldSpec("2.3", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "2", "3", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("2.4", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "2", "4", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC"), false));
    list.add(new FileManDD.FieldSpec("3", "DATE PURCHASED", "datePurchased", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "YEAR", "year", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "MAKE", "make", "POINTER", "0", "6", "667.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "MODEL", "model", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "EXCEPTION FLAG", "exceptionFlag", "SET_OF_CODES", "2", "1", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("10", "EXCEPTION RULE COMMENTS", "exceptionRuleComments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STATION NAME", "stationName", "POINTER", "0", "10", "4", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_667() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_667_0(list);
    return new FileManDD.FileSchema("667", "VEHICLE OF RECORD", "^RMPR(667,", List.copyOf(list));
  }

  private static void addFields_667_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_667_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_667_1_0(list);
    return new FileManDD.FileSchema("667.1", "PROS AUTO-ADAPTIVE EQUIP", "^RMPR(667.1,", List.copyOf(list));
  }

  private static void addFields_667_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_667_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_667_2_0(list);
    return new FileManDD.FileSchema("667.2", "AUTO-ADAPTIVE MANUFACTURER", "^RMPR(667.2,", List.copyOf(list));
  }

  private static void addFields_667_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VEHICLE ID#", "vehicleId", "POINTER", "0", "2", "667", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ITEM", "item", "POINTER", "0", "3", "667.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "COST", "cost", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "AMIS CODE", "amisCode", "SET_OF_CODES", "0", "5", "", List.of("21B:A", "21A:V", "R16:R"), true));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SERIAL NUMBER", "serialNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AMIS", "amis", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "8", "", List.of("I:INITIAL ISSUE", "R:REPLACE", "S:SPARE", "X:REPAIR"), true));
    list.add(new FileManDD.FieldSpec("9", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "0", "9", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("10", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "0", "10", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC"), false));
    list.add(new FileManDD.FieldSpec("11", "SOURCE", "source", "SET_OF_CODES", "0", "11", "", List.of("V:VA", "C:COMMERCIAL"), true));
    list.add(new FileManDD.FieldSpec("12", "STATION NAME", "stationName", "POINTER", "2", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER", "user", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RETURN DATE", "returnDate", "DATE_FM", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_667_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_667_3_0(list);
    return new FileManDD.FileSchema("667.3", "V.O.R. TRANSACTION", "^RMPR(667.3,", List.copyOf(list));
  }

  private static void addFields_668_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUSPENSE DATE", "suspenseDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VETERAN", "veteran", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "PROVISIONAL DIAGNOSIS", "provisionalDiagnosis", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.6", "ICD", "icd", "POINTER", "8", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATION", "station", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "REQUESTING FACILITY", "requestingFacility", "POINTER", "8", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "URGENCY", "urgency", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUSPENSE FORM", "suspenseForm", "SET_OF_CODES", "0", "3", "", List.of("1:PSC", "2:2421", "3:2237", "4:2529-3", "5:2529-7", "6:2474", "7:2431", "8:2914", "9:OTHER", "10:2520", "11:STOCK ISSUE"), true));
    list.add(new FileManDD.FieldSpec("4", "DESCRIPTION OF ITEM/SERVICES", "descriptionOfItemServices", "WORD_PROCESSING", "2", "0", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COMPLETION DATE", "completionDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COMPLETED BY", "completedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INITIAL ACTION NOTE", "initialActionNote", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SUSPENDED BY", "suspendedBy", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "PATIENT 2319", "patient2319", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "AMIS GROUPER", "amisGrouper", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TYPE OF REQUEST", "typeOfRequest", "SET_OF_CODES", "0", "8", "", List.of("1:ROUTINE PROSTHETICS", "2:EYEGLASS", "3:CONTACT LENS", "4:OXYGEN", "5:MANUAL  NON CPRS", "6:CLOTHING ALLOWANCE", "7:CLONE", "8:AUTO ADAPTIVE", "9:PROSTHETICS IFC", "10:DISCONTINUED", "11:LAB"), false));
    list.add(new FileManDD.FieldSpec("10", "INITIAL ACTION DATE", "initialActionDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ACTION DATE", "actionDate", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COMPLETION NOTE", "completionNote", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REQUESTOR", "requestor", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "STATUS", "status", "SET_OF_CODES", "0", "10", "", List.of("O:OPEN", "P:PENDING", "C:CLOSED", "X:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("15", "OIF/OEF", "oifOef", "SET_OF_CODES", "7", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "INITIAL ACTION BY", "initialActionBy", "POINTER", "0", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CANCELLED BY", "cancelledBy", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CANCEL DATE", "cancelDate", "DATE_FM", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ORDER", "order", "POINTER", "0", "14", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CONSULT", "consult", "POINTER", "0", "15", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CANCEL NOTE", "cancelNote", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE RX WRITTEN", "dateRxWritten", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CONSULT REQUEST SERVICE", "consultRequestService", "POINTER", "8", "6", "123.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "FORWARDED BY", "forwardedBy", "POINTER", "8", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ORDERING PROVIDER", "orderingProvider", "STRING", "IFC1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PRIMARY ICD DIAGNOSIS CODE", "primaryIcdDiagnosisCode", "POINTER", "BA1", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "PRIMARY AGENT ORANGE", "primaryAgentOrange", "SET_OF_CODES", "BA1", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.2", "PRIMARY IONIZED RADIATION", "primaryIonizedRadiation", "SET_OF_CODES", "BA1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.3", "PRIMARY SERVICE-CONNECTED", "primaryServiceConnected", "SET_OF_CODES", "BA1", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.4", "PRIMARY ENVIRONMENTAL CONT.", "primaryEnvironmentalCont", "SET_OF_CODES", "BA1", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.5", "PRIMARY MST", "primaryMst", "SET_OF_CODES", "BA1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.6", "PRIMARY HEAD/NECK CANCER", "primaryHeadNeckCancer", "SET_OF_CODES", "BA1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("30.7", "PRIMARY COMBAT VET", "primaryCombatVet", "SET_OF_CODES", "BA1", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31", "SECONDARY ICD DIAGNOSIS 1", "secondaryIcdDiagnosis1", "POINTER", "BA2", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "SECONDARY AGENT ORANGE 1", "secondaryAgentOrange1", "SET_OF_CODES", "BA2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.2", "SECONDARY IONIZED RADIATION 1", "secondaryIonizedRadiation1", "SET_OF_CODES", "BA2", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.3", "SECONDARY SERVICE-CONNECTED 1", "secondaryServiceConnected1", "SET_OF_CODES", "BA2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.4", "SECONDARY ENVIRON. CONT. 1", "secondaryEnvironCont1", "SET_OF_CODES", "BA2", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.5", "SECONDARY MST 1", "secondaryMst1", "SET_OF_CODES", "BA2", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.6", "SECONDARY HEAD/NECK CANCER 1", "secondaryHeadNeckCancer1", "SET_OF_CODES", "BA2", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("31.7", "SECONDARY COMBAT VET 1", "secondaryCombatVet1", "SET_OF_CODES", "BA2", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32", "SECONDARY ICD DIAGNOSIS 2", "secondaryIcdDiagnosis2", "POINTER", "BA3", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "SECONDARY AGENT ORANGE 2", "secondaryAgentOrange2", "SET_OF_CODES", "BA3", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.2", "SECONDARY IONIZED RADIATION 2", "secondaryIonizedRadiation2", "SET_OF_CODES", "BA3", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.3", "SECONDARY SERVICE-CONNECTED 2", "secondaryServiceConnected2", "SET_OF_CODES", "BA3", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.4", "SECONDARY ENVIRON. CONT. 2", "secondaryEnvironCont2", "SET_OF_CODES", "BA3", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.5", "SECONDARY MST 2", "secondaryMst2", "SET_OF_CODES", "BA3", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.6", "SECONDARY HEAD/NECK CANCER 2", "secondaryHeadNeckCancer2", "SET_OF_CODES", "BA3", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("32.7", "SECONDARY COMBAT VET 2", "secondaryCombatVet2", "SET_OF_CODES", "BA3", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "SECONDARY ICD DIAGNOSIS 3", "secondaryIcdDiagnosis3", "POINTER", "BA4", "1", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.1", "SECONDARY AGENT ORANGE 3", "secondaryAgentOrange3", "SET_OF_CODES", "BA4", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.2", "SECONDARY IONIZED RADIATION 3", "secondaryIonizedRadiation3", "SET_OF_CODES", "BA4", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.3", "SECONDARY SERVICE-CONNECTED 3", "secondaryServiceConnected3", "SET_OF_CODES", "BA4", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.4", "SECONDARY ENVIRON. CONT. 3", "secondaryEnvironCont3", "SET_OF_CODES", "BA4", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.5", "SECONDARY MST 3", "secondaryMst3", "SET_OF_CODES", "BA4", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.6", "SECONDARY HEAD/NECK CANCER 3", "secondaryHeadNeckCancer3", "SET_OF_CODES", "BA4", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33.7", "SECONDARY COMBAT VET 3", "secondaryCombatVet3", "SET_OF_CODES", "BA4", "8", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_668() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(64);
    addFields_668_0(list);
    return new FileManDD.FileSchema("668", "PROSTHETIC SUSPENSE", "^RMPR(668,", List.copyOf(list));
  }

  private static void addFields_669_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST NUMBER USED", "lastNumberUsed", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_669_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_669_1_0(list);
    return new FileManDD.FileSchema("669.1", "PROSTHETIC LAB W.O #", "^RMPR(669.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(661.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String hcpcs,
      String shortName,
      String newHcpcCode,
      String cpt,
      String status,
      String nppdRepairCode,
      String nppdNewCode,
      String calculationFlag,
      String inventoryFlag,
      Double preDeterminedLabTime,
      String dateTimeLastUpdate,
      String lastUpdate,
      String cptModifier,
      String nonBillableFlag,
      String versionDate,
      String rentalFlag,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "661.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (hcpcs != null && !hcpcs.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, hcpcs);
      if (shortName != null && !shortName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, shortName);
      if (newHcpcCode != null && !newHcpcCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, newHcpcCode);
      if (cpt != null && !cpt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, cpt);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, status);
      if (nppdRepairCode != null && !nppdRepairCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, nppdRepairCode);
      if (nppdNewCode != null && !nppdNewCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, nppdNewCode);
      if (calculationFlag != null && !calculationFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, calculationFlag);
      if (inventoryFlag != null && !inventoryFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, inventoryFlag);
      if (preDeterminedLabTime != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(preDeterminedLabTime));
      if (dateTimeLastUpdate != null && !dateTimeLastUpdate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dateTimeLastUpdate);
      if (lastUpdate != null && !lastUpdate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, lastUpdate);
      if (cptModifier != null && !cptModifier.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(1, cptModifier);
      if (nonBillableFlag != null && !nonBillableFlag.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(2, nonBillableFlag);
      if (versionDate != null && !versionDate.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(2, versionDate);
      if (rentalFlag != null && !rentalFlag.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, rentalFlag);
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
      return new State(id, "RMPR", 249, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rmpr-249-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rmpr-249-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rmpr-249-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RMPR249Entity(EventSourcedEntityContext context) {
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

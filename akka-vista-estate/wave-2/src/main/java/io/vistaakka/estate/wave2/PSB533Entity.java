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
 *   Prefix: PSB | Name: BAR CODE MED ADMIN | ^DIC(9.4) IEN: 533 | Wave: 2
 *   Owned FileMan Files: 6 (6 with live ^DD schemas, 133 total ^DD fields) | Primary File: #53.79 (^PSB(53.79,)
 *   Mapped RPCs: 44 | MUMPS Routines: 103
 */
@Component(id = "vista-psb-533")
public class PSB533Entity extends EventSourcedEntity<PSB533Entity.State, PSB533Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("53.66:^PSB(53.66,", "53.68:^PSB(53.68,", "53.69:^PSB(53.69,", "53.77:^PSB(53.77,", "53.78:^PSB(53.78,", "53.79:^PSB(53.79,");
  public static final List<String> MAPPED_RPCS = List.of("PSB SCANPT", "PSB INSTRUCTOR", "PSB USERLOAD", "PSB USERSAVE", "PSB FMDATE", "PSB SCANMED", "PSB PARAMETER", "PSB TRANSACTION", "PSB VALIDATE ORDER", "PSB SERVER CLOCK VARIANCE", "PSB MEDICATION HISTORY", "PSB GETPRNS", "PSB REPORT", "PSB SUBMIT MISSING DOSE", "PSB VALIDATE ESIG", "PSB LOCK");
  public static final String PRIMARY_FILE_NUM = "53.79";
  public static final int DD_FILES_TYPED = 6;
  public static final int DD_FIELDS_TYPED = 133;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("53.66", buildSchema_53_66());
    map.put("53.68", buildSchema_53_68());
    map.put("53.69", buildSchema_53_69());
    map.put("53.77", buildSchema_53_77());
    map.put("53.78", buildSchema_53_78());
    map.put("53.79", buildSchema_53_79());
    return Map.copyOf(map);
  }

  private static void addFields_53_66_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WARD", "ward", "POINTER", "0", "1", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "INSTITUTION", "institution", "POINTER", "0", "2", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "IV TYPE", "ivType", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_66() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_53_66_0(list);
    return new FileManDD.FileSchema("53.66", "BCMA IV PARAMETERS", "^PSB(53.66,", List.copyOf(list));
  }

  private static void addFields_53_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST NUMBER", "requestNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DIVISION", "division", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "SENT TO MAILGROUP", "sentToMailgroup", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "PRINTED ON DEVICE", "printedOnDevice", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "STATUS", "status", "SET_OF_CODES", "0", "7", "", List.of("0:CLOSED", "1:UNRESOLVED"), false));
    list.add(new FileManDD.FieldSpec(".11", "PATIENT", "patient", "POINTER", ".1", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "WARD LOCATION", "wardLocation", "POINTER", ".1", "2", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "DRUG REQUESTED", "drugRequested", "POINTER", ".1", "3", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "DOSE NEEDED", "doseNeeded", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "REASON NEEDED", "reasonNeeded", "SET_OF_CODES", ".1", "5", "", List.of("1:DROPPED", "2:EMPTY PACKAGE", "3:NOT AVAILABLE", "4:WRONG DOSE/DRUG DELIVERED", "5:PACKAGE CONTENTS DAMAGED", "6:PACKAGE INTEGRITY DAMAGED", "7:BARCODE/IEN ILLEGIBLE"), false));
    list.add(new FileManDD.FieldSpec(".16", "ADMINISTRATION DATE/TIME", "administrationDateTime", "DATE_FM", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "NEEDED BY DATE/TIME", "neededByDateTime", "DATE_FM", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "ROOM/BED", "roomBed", "POINTER", ".1", "8", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "SCHEDULE", "schedule", "STRING", ".1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "DOSE DELIVERED", "doseDelivered", "SET_OF_CODES", ".2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".22", "DOSE DELIVERED BY", "doseDeliveredBy", "POINTER", ".2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "DELIVERY TIME", "deliveryTime", "DATE_FM", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "PHARMACY REASON NEEDED", "pharmacyReasonNeeded", "SET_OF_CODES", ".2", "4", "", List.of("1:WS/FILL ON REQUEST", "2:FOUND IN DRAWER", "3:PHARMACIST ERROR", "4:EXPIRED/NO ORDER", "5:ATC ERROR", "6:NOT ENOUGH PRNS", "7:TECHNICIAN ERROR", "8:ON PRE-EXCHANGE/PICK LIST", "9:PATIENT TRANSFERRED", "10:NURSE ADMIN ERROR"), false));
    list.add(new FileManDD.FieldSpec(".25", "UNIQUE ID", "uniqueId", "STRING", ".1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "ADDITIVES", "additives", "MULTIPLE", ".6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "SOLUTIONS", "solutions", "MULTIPLE", ".7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CLINIC", "clinic", "POINTER", "1", "1", "44", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_53_68_0(list);
    return new FileManDD.FileSchema("53.68", "BCMA MISSING DOSE REQUEST", "^PSB(53.68,", List.copyOf(list));
  }

  private static void addFields_53_69_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST NUMBER", "requestNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DIVISION", "division", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "TYPE OF REQUEST", "typeOfRequest", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OUTPUT DEVICE", "outputDevice", "POINTER", "0", "6", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DEQUEUE TIME", "dequeueTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ZTSK", "ztsk", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ORDER/ORDERABLE ITEM NUMBER", "orderOrderableItemNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "SORT BY", "sortBy", "SET_OF_CODES", ".1", "1", "", List.of("P:Patient", "W:Ward", "C:Clinic"), false));
    list.add(new FileManDD.FieldSpec(".12", "PATIENT", "patient", "POINTER", ".1", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".121", "PATIENT SSN (C)", "patientSsnC", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "PATIENT WARD LOCATION (C)", "patientWardLocationC", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "WARD", "ward", "POINTER", ".1", "3", "211.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TEAM", "team", "STRING", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "SORT BY PATIENT OR BED", "sortByPatientOrBed", "SET_OF_CODES", ".1", "5", "", List.of("P:Patient", "B:Room-Bed"), false));
    list.add(new FileManDD.FieldSpec(".16", "START DATE", "startDate", "DATE_FM", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "START TIME", "startTime", "NUMBER", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "STOP DATE", "stopDate", "DATE_FM", ".1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "STOP TIME", "stopTime", "NUMBER", ".1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "[DL] INCLUDE CONTINUOUS MEDS", "dlIncludeContinuousMeds", "SET_OF_CODES", ".2", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".22", "[DL] INCLUDE PRN MEDS", "dlIncludePrnMeds", "SET_OF_CODES", ".2", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".23", "[DL] INCLUDE ON-CALL MEDS", "dlIncludeOnCallMeds", "SET_OF_CODES", ".2", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".24", "[DL] INCLUDE ONE-TIME MEDS", "dlIncludeOneTimeMeds", "SET_OF_CODES", ".2", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".25", "[DL] INCLUDE BLANKS", "dlIncludeBlanks", "SET_OF_CODES", ".2", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".26", "[DL] INLCUDE IV MEDS", "dlInlcudeIvMeds", "SET_OF_CODES", ".2", "6", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".27", "[DL] INCLUDE UNIT DOSE MEDS", "dlIncludeUnitDoseMeds", "SET_OF_CODES", ".2", "7", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".28", "[ML] INCLUDE COMMENTS", "mlIncludeComments", "SET_OF_CODES", ".2", "8", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".29", "[ML] INCLUDE AUDITS", "mlIncludeAudits", "SET_OF_CODES", ".2", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".31", "[BL] DRUG", "blDrug", "STRING", ".3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "[BL] LOT NUMBER", "blLotNumber", "STRING", ".3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33", "[BL] EXPIRATION DATE", "blExpirationDate", "DATE_FM", ".3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34", "[BL] MANUFACTURER", "blManufacturer", "STRING", ".3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".35", "[BL] QUANTITY", "blQuantity", "NUMBER", ".3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".36", "[BL] FILLED BY", "blFilledBy", "STRING", ".3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".37", "[BL] CHECKED BY", "blCheckedBy", "STRING", ".3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".38", "[BL] NUMBER OF LABELS", "blNumberOfLabels", "NUMBER", ".3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".39", "[BL] DOSAGE", "blDosage", "STRING", ".3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".41", "[DL] INCLUDE FUTURE ORDERS", "dlIncludeFutureOrders", "SET_OF_CODES", ".4", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec(".51", "[SF] SORT BY FIELD", "sfSortByField", "SET_OF_CODES", ".5", "1", "", List.of("1:PATIENT'S NAME", "2:EVENT Dt/Tm (ascending)", "3:LOCATION WARD/RmBd", "4:TYPE", "5:DRUG ITEM (ID)", "6:USER'S NAME", "7:REASON UNABLE TO SCAN", "-2:EVENT Dt/Tm (descending)"), false));
    list.add(new FileManDD.FieldSpec(".52", "PSBPST", "psbpst", "STRING", ".5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "CRITERIA", "criteria", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INPUT LIST", "inputList", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PSBTR", "psbtr", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INCLUDE SPECIAL INSTRUCTIONS", "includeSpecialInstructions", "SET_OF_CODES", "4", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("4", "ORDERS TYPE MODE C/I", "ordersTypeModeCI", "SET_OF_CODES", "4", "2", "", List.of("C:Clinic orders", "I:Inpatient orders"), false));
    list.add(new FileManDD.FieldSpec("5", "CLINIC TO PRINT", "clinicToPrint", "POINTER", "4", "3", "44", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_69() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_53_69_0(list);
    return new FileManDD.FileSchema("53.69", "BCMA REPORT REQUEST", "^PSB(53.69,", List.copyOf(list));
  }

  private static void addFields_53_77_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "USER ID", "userId", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT ID", "patientId", "POINTER", "0", "2", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "UAS EVENT LOCATION", "uasEventLocation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "UAS EVENT DATE/TIME", "uasEventDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "UAS TYPE", "uasType", "SET_OF_CODES", "0", "5", "", List.of("MUAS:MEDICATION UNABLE TO SCAN", "WUAS:WRISTBAND UNABLE TO SCAN", "MKEY:MEDICATION KEYED ENTRY", "WKEY:WRISTBAND KEYED ENTRY", "MMME:MEDICATION MAN MED ENTRY", "MSCN:MEDICATION VIA SCANNER", "WSCN:WRISTBAND VIA SCANNER"), true));
    list.add(new FileManDD.FieldSpec(".06", "UAS REASON", "uasReason", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "UAS E-MESSAGE ID", "uasEMessageId", "POINTER", "0", "7", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ORDER NUMBER", "orderNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ENTERED COMMENT", "enteredComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DISPENSE DRUG", "dispenseDrug", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ADDITIVE", "additive", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SOLUTIONS", "solutions", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "UNIQUE ITEM ID", "uniqueItemId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "IV ORDERABLE ITEM", "ivOrderableItem", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ORDERABLE ITEM NAME", "orderableItemName", "STRING", "5", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_77() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_53_77_0(list);
    return new FileManDD.FileSchema("53.77", "BCMA UNABLE TO SCAN LOG", "^PSB(53.77,", List.copyOf(list));
  }

  private static void addFields_53_78_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ROOM AND BED", "roomAndBed", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME OF OCCURRENCE", "dateTimeOfOccurrence", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "EVENT", "event", "SET_OF_CODES", "0", "5", "", List.of("1:WRONG MED", "2:EARLY/LATE DOSE", "3:LATE PRN EFFECT", "4:EARLY/LATE REMOVE"), false));
    list.add(new FileManDD.FieldSpec(".06", "ADMINISTRATION TIME VARIANCE", "administrationTimeVariance", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DRUG SCANNED", "drugScanned", "POINTER", "0", "7", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MED LOG PTR", "medLogPtr", "POINTER", "0", "8", "53.79", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "WARD LOCATION", "wardLocation", "POINTER", "0", "9", "42", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_78() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_53_78_0(list);
    return new FileManDD.FileSchema("53.78", "BCMA MEDICATION VARIANCE LOG", "^PSB(53.78,", List.copyOf(list));
  }

  private static void addFields_53_79_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT LOCATION", "patientLocation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT DIVISION", "patientDivision", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "ENTERED DATE/TIME", "enteredDateTime", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ENTERED BY", "enteredBy", "POINTER", "0", "5", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ACTION DATE/TIME", "actionDateTime", "DATE_FM", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ACTION BY", "actionBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ADMINISTRATION MEDICATION", "administrationMedication", "POINTER", "0", "8", "50.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "ACTION STATUS", "actionStatus", "SET_OF_CODES", "0", "9", "", List.of("G:GIVEN", "H:HELD", "R:REFUSED", "N:NOT GIVEN", "RM:REMOVED", "I:INFUSING", "S:STOPPED", "C:COMPLETED", "M:MISSING DOSE"), true));
    list.add(new FileManDD.FieldSpec(".11", "ORDER REFERENCE NUMBER", "orderReferenceNumber", "STRING", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "ORDER SCHEDULE", "orderSchedule", "SET_OF_CODES", ".1", "2", "", List.of("C:CONTINUOUS", "P:PRN", "O:ONE-TIME", "OC:ON-CALL"), false));
    list.add(new FileManDD.FieldSpec(".13", "SCHEDULED ADMINISTRATION TIME", "scheduledAdministrationTime", "DATE_FM", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ORDER ADMINISTRATION VARIANCE", "orderAdministrationVariance", "NUMBER", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "ORDER DOSAGE", "orderDosage", "STRING", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "INJECTION SITE", "injectionSite", "STRING", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "SCHEDULED REMOVAL TIME", "scheduledRemovalTime", "DATE_FM", ".1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "DERMAL SITE", "dermalSite", "STRING", ".1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "PRN REASON", "prnReason", "STRING", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "PRN EFFECTIVENESS", "prnEffectiveness", "STRING", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "PRN EFFECTIVENESS ENTERED BY", "prnEffectivenessEnteredBy", "POINTER", ".2", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "PRN EFFECTIVENESS ENTERED AT", "prnEffectivenessEnteredAt", "DATE_FM", ".2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "PRN EFFECTIVENESS MINUTES", "prnEffectivenessMinutes", "NUMBER", ".2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".26", "IV UNIQUE ID", "ivUniqueId", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "PRN REASON FLAG", "prnReasonFlag", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "WITNESS DATE/TIME", "witnessDateTime", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "ADMIN WITNESSED BY", "adminWitnessedBy", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3", "COMMENT", "comment", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "WITNESS COMMENT", "witnessComment", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "WITNESS HR ORDER CODE", "witnessHrOrderCode", "SET_OF_CODES", "1", "2", "", List.of("0:NOT HIGH RISK/ALERT", "1:HIGH RISK/ALERT-NO WITNESS REQUIRED IN BCMA", "2:RECOMMEND WITNESS IN BCMA-HIGH RISK/ALERT", "3:WITNESS REQUIRED IN BCMA-HIGH RISK/ALERT"), false));
    list.add(new FileManDD.FieldSpec(".33", "WITNESSED?", "witnessed", "SET_OF_CODES", "1", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".35", "INFUSION RATE", "infusionRate", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".5", "DISPENSE DRUG", "dispenseDrug", "MULTIPLE", ".5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "ADDITIVES", "additives", "MULTIPLE", ".6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".7", "SOLUTIONS", "solutions", "MULTIPLE", ".7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "AUDIT LOG", "auditLog", "MULTIPLE", ".9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_53_79() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_53_79_0(list);
    return new FileManDD.FileSchema("53.79", "BCMA MEDICATION LOG", "^PSB(53.79,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(53.79) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String patientName,
      String patientLocation,
      String patientDivision,
      String enteredDateTime,
      String enteredBy,
      String actionDateTime,
      String actionBy,
      String administrationMedication,
      String actionStatus,
      String ivUniqueId,
      String infusionRate,
      Double prnReasonFlag,
      String witnessDateTime,
      String adminWitnessedBy,
      String orderReferenceNumber,
      String orderSchedule,
      String scheduledAdministrationTime,
      Double orderAdministrationVariance,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "53.79",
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
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "4")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, patientName);
      if (patientLocation != null && !patientLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patientLocation);
      if (patientDivision != null && !patientDivision.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patientDivision);
      if (enteredDateTime != null && !enteredDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, enteredDateTime);
      if (enteredBy != null && !enteredBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, enteredBy);
      if (actionDateTime != null && !actionDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, actionDateTime);
      if (actionBy != null && !actionBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, actionBy);
      if (administrationMedication != null && !administrationMedication.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, administrationMedication);
      if (actionStatus != null && !actionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, actionStatus);
      if (ivUniqueId != null && !ivUniqueId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, ivUniqueId);
      if (infusionRate != null && !infusionRate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, infusionRate);
      if (prnReasonFlag != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(prnReasonFlag));
      if (witnessDateTime != null && !witnessDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, witnessDateTime);
      if (adminWitnessedBy != null && !adminWitnessedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, adminWitnessedBy);
      if (orderReferenceNumber != null && !orderReferenceNumber.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(1, orderReferenceNumber);
      if (orderSchedule != null && !orderSchedule.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(2, orderSchedule);
      if (scheduledAdministrationTime != null && !scheduledAdministrationTime.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(3, scheduledAdministrationTime);
      if (orderAdministrationVariance != null) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(4, String.valueOf(orderAdministrationVariance));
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
      return new State(id, "PSB", 533, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psb-533-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psb-533-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psb-533-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSB533Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: A1B2 | Name: OPERATION DESERT SHIELD | ^DIC(9.4) IEN: 187 | Wave: 2
 *   Owned FileMan Files: 12 (12 with live ^DD schemas, 168 total ^DD fields) | Primary File: #25002.1 (^DIC(25002.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 30
 */
@Component(id = "vista-a1b2-187")
public class A1B2187Entity extends EventSourcedEntity<A1B2187Entity.State, A1B2187Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("11500.1:^A1B2(11500.1,", "11500.2:^A1B2(11500.2,", "11500.3:^A1B2(11500.3,", "11500.4:^A1B2(11500.4,", "11500.5:^A1B2(11500.5,", "11500.61:^A1B2(11500.61,", "11500.62:^A1B2(11500.62,", "11500.63:^A1B2(11500.63,", "11500.64:^A1B2(11500.64,", "25002.1:^DIC(25002.1,", "405.2:^DG(405.2,", "405.3:^DG(405.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "25002.1";
  public static final int DD_FILES_TYPED = 12;
  public static final int DD_FIELDS_TYPED = 168;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("11500.1", buildSchema_11500_1());
    map.put("11500.2", buildSchema_11500_2());
    map.put("11500.3", buildSchema_11500_3());
    map.put("11500.4", buildSchema_11500_4());
    map.put("11500.5", buildSchema_11500_5());
    map.put("11500.61", buildSchema_11500_61());
    map.put("11500.62", buildSchema_11500_62());
    map.put("11500.63", buildSchema_11500_63());
    map.put("11500.64", buildSchema_11500_64());
    map.put("25002.1", buildSchema_25002_1());
    map.put("405.2", buildSchema_405_2());
    map.put("405.3", buildSchema_405_3());
    return Map.copyOf(map);
  }

  private static void addFields_11500_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SSN", "ssn", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "BRANCH OF SERVICE", "branchOfService", "POINTER", "0", "4", "23", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RANK/RATE", "rankRate", "POINTER", "0", "5", "25002.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "RECALLED TO ACTIVE DUTY", "recalledToActiveDuty", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:NATIONAL GUARD", "2:RESERVES"), false));
    list.add(new FileManDD.FieldSpec(".07", "CONDITION", "condition", "SET_OF_CODES", "0", "7", "", List.of("S:SERIOUSLY ILL"), false));
    list.add(new FileManDD.FieldSpec(".08", "ODS PATIENT?", "odsPatient", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".111", "STREET ADDRESS [LINE 1]", "streetAddressLine1", "STRING", ".11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "STREET ADDRESS [LINE 2]", "streetAddressLine2", "STRING", ".11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".113", "STREET ADDRESS [LINE 3]", "streetAddressLine3", "STRING", ".11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".114", "CITY", "city", "STRING", ".11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".115", "STATE", "state", "POINTER", ".11", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".116", "ZIP CODE", "zipCode", "STRING", ".11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".117", "COUNTY NAME", "countyName", "STRING", ".11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT ENTRY", "localPatientEntry", "POINTER", "0", "12", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "NETWORK DATA", "networkData", "MULTIPLE", "NET", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_11500_1_0(list);
    return new FileManDD.FileSchema("11500.1", "ODS PATIENT", "^A1B2(11500.1,", List.copyOf(list));
  }

  private static void addFields_11500_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ADMISSION DATE/TIME", "admissionDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS PATIENT", "odsPatient", "POINTER", "0", "2", "11500.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "ADMITTING SPECIALTY", "admittingSpecialty", "POINTER", "0", "3", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISCHARGE TYPE", "dischargeType", "POINTER", "0", "5", "405.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TRANSFERRED TO", "transferredTo", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "FACILITY TYPE TRANSFERRED TO", "facilityTypeTransferredTo", "SET_OF_CODES", "0", "11", "", List.of("1:NON-VAMC", "0:VAMC"), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".2", "LOCAL PTF NUMBER", "localPtfNumber", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "PTF CLOSE OUT DATE", "ptfCloseOutDate", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_11500_2_0(list);
    return new FileManDD.FileSchema("11500.2", "ODS ADMISSIONS", "^A1B2(11500.2,", List.copyOf(list));
  }

  private static void addFields_11500_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISCHARGE DATE/TIME", "dischargeDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS PATIENT", "odsPatient", "POINTER", "0", "2", "11500.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TRAVEL COSTS", "travelCosts", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "TRANSFERRED TO", "transferredTo", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "FACILITY TYPE TRANSFERRED TO", "facilityTypeTransferredTo", "SET_OF_CODES", "0", "11", "", List.of("1:NON-VAMC", "0:VAMC"), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_11500_3_0(list);
    return new FileManDD.FileSchema("11500.3", "DISPLACED PATIENT", "^A1B2(11500.3,", List.copyOf(list));
  }

  private static void addFields_11500_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REGISTRATION DATE/TIME", "registrationDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS PATIENT", "odsPatient", "POINTER", "0", "2", "11500.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DISPOSITION TYPE", "dispositionType", "POINTER", "0", "5", "37", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_11500_4_0(list);
    return new FileManDD.FileSchema("11500.4", "ODS REGISTRATIONS", "^A1B2(11500.4,", List.copyOf(list));
  }

  private static void addFields_11500_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVATE ODS SOFTWARE?", "activateOdsSoftware", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATE SOFTWARE ACTIVATED", "dateSoftwareActivated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME OF LAST ROLLUP", "dateTimeOfLastRollup", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "LAST ROLLUP STATUS", "lastRollupStatus", "SET_OF_CODES", "0", "5", "", List.of("1:ADDTIONS ONLY", "2:CORRECTIONS ONLY", "3:ADDITIONS & CORRECTIONS", "9:NOTHING TO REPORT"), false));
    list.add(new FileManDD.FieldSpec(".06", "NETWORK DATABASE DOMAIN", "networkDatabaseDomain", "POINTER", "0", "6", "4.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_11500_5_0(list);
    return new FileManDD.FileSchema("11500.5", "ODS PARAMETER", "^A1B2(11500.5,", List.copyOf(list));
  }

  private static void addFields_11500_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SPECIALTY", "specialty", "POINTER", "0", "1", "399.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS ADMISSION", "odsAdmission", "POINTER", "0", "2", "11500.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LOS", "los", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".16", "ADMISSION CONTROL NUMBER", "admissionControlNumber", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_11500_61_0(list);
    return new FileManDD.FileSchema("11500.61", "ODS BILLING SPECIALTY", "^A1B2(11500.61,", List.copyOf(list));
  }

  private static void addFields_11500_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "POINTER", "0", "1", "80.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS ADMISSION", "odsAdmission", "POINTER", "0", "2", "11500.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF PROCEDURE", "dateOfProcedure", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".16", "ADMISSION CONTROL NUMBER", "admissionControlNumber", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "OPERATION/PROCEDURE NAME", "operationProcedureName", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_11500_62_0(list);
    return new FileManDD.FileSchema("11500.62", "ODS PROCEDURES", "^A1B2(11500.62,", List.copyOf(list));
  }

  private static void addFields_11500_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS ADMISSION", "odsAdmission", "POINTER", "0", "2", "11500.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DXLS", "dxls", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".16", "ADMISSION CONTROL NUMBER", "admissionControlNumber", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "DIAGNOSIS NAME", "diagnosisName", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_11500_63_0(list);
    return new FileManDD.FileSchema("11500.63", "ODS DIAGNOSES", "^A1B2(11500.63,", List.copyOf(list));
  }

  private static void addFields_11500_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME INCURRED", "dateTimeIncurred", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ODS ADMISSION", "odsAdmission", "POINTER", "0", "2", "11500.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("1:PROSTHETICS", "2:TRAVEL", "3:MISC"), true));
    list.add(new FileManDD.FieldSpec(".04", "AMOUNT", "amount", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DESCRIPTION", "description", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FACILITY NAME", "facilityName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "REGION", "region", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "LOCAL PATIENT DFN", "localPatientDfn", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "CONTROL NUMBER", "controlNumber", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "RECORD STATUS", "recordStatus", "SET_OF_CODES", "0", "15", "", List.of("1:ACTIVE", "0:INACTIVE"), true));
    list.add(new FileManDD.FieldSpec(".16", "ADMISSION CONTROL NUMBER", "admissionControlNumber", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "TRANSMISSION STATUS", "transmissionStatus", "SET_OF_CODES", "1", "1", "", List.of("1:TRANSMITTED", "2:NEVER TRANSMITTED", "3:RE-TRANSMIT", "0:PENDING"), false));
    list.add(new FileManDD.FieldSpec("1.02", "DATE INITIALLY TRANSMITTED", "dateInitiallyTransmitted", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "DATE LAST TRANSMITTED", "dateLastTransmitted", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "DATE ENTRY ADDED", "dateEntryAdded", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "USER ADDING ENTRY", "userAddingEntry", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "LAST MESSAGE NUMBER", "lastMessageNumber", "POINTER", "1", "6", "3.9", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_11500_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_11500_64_0(list);
    return new FileManDD.FileSchema("11500.64", "ODS ASSOCIATED COSTS", "^A1B2(11500.64,", List.copyOf(list));
  }

  private static void addFields_25002_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("f:FEDERAL EMPLOYEE", "e:ENLISTED MEMBER", "c:COMMISSIONED OFFICER"), false));
    list.add(new FileManDD.FieldSpec(".03", "ALSO CALLED", "alsoCalled", "POINTER", "0", "3", "25002.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_25002_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_25002_1_0(list);
    return new FileManDD.FileSchema("25002.1", "FEDERAL GRADES/RANKS", "^DIC(25002.1,", List.copyOf(list));
  }

  private static void addFields_405_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ENTRY NUMBER", "entryNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION TYPE", "transactionType", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ASK SPECIALTY AT MOVEMENT?", "askSpecialtyAtMovement", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".06", "ASK FACILITY ON MOVEMENT?", "askFacilityOnMovement", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".07", "MODULE GENERATED/SELECTABLE?", "moduleGeneratedSelectable", "SET_OF_CODES", "0", "7", "", List.of("0:MODULE GENERATED", "1:SELECTABLE"), true));
    list.add(new FileManDD.FieldSpec(".08", "PTF DISCHARGE CODE", "ptfDischargeCode", "SET_OF_CODES", "0", "8", "", List.of("1:REGULAR", "2:NBC OR WHILE ASIH", "3:EXPIRATION 6 MONTH LIMIT", "4:IRREGULAR", "5:TRANSFER", "6:DEATH WITH AUTOPSY", "7:DEATH WITHOUT AUTOPSY"), true));
    list.add(new FileManDD.FieldSpec("10", "CAN ONLY FOLLOW MOVEMENT(S)", "canOnlyFollowMovementS", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DESCRIPTION", "description", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50.01", "ABSENCE MOVEMENT?", "absenceMovement", "SET_OF_CODES", "E", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.02", "CAN MOVEMENT FOLLOW ADMISSION?", "canMovementFollowAdmission", "SET_OF_CODES", "E", "2", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("50.03", "ASIH MOVEMENT?", "asihMovement", "SET_OF_CODES", "E", "3", "", List.of("1:YES", "0:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_405_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_405_2_0(list);
    return new FileManDD.FileSchema("405.2", "MAS MOVEMENT TYPE", "^DG(405.2,", List.copyOf(list));
  }

  private static void addFields_405_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_405_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_405_3_0(list);
    return new FileManDD.FileSchema("405.3", "MAS MOVEMENT TRANSACTION TYPE", "^DG(405.3,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(25002.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String type,
      String alsoCalled,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "25002.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, type);
      if (alsoCalled != null && !alsoCalled.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, alsoCalled);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactive);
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
      return new State(id, "A1B2", 187, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("a1b2-187-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("a1b2-187-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("a1b2-187-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public A1B2187Entity(EventSourcedEntityContext context) {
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

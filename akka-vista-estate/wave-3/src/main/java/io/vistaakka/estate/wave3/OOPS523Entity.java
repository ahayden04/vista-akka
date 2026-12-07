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
 *   Prefix: OOPS | Name: ASISTS | ^DIC(9.4) IEN: 523 | Wave: 3
 *   Owned FileMan Files: 32 (32 with live ^DD schemas, 471 total ^DD fields) | Primary File: #2263.6 (^OOPS(2263.6,)
 *   Mapped RPCs: 65 | MUMPS Routines: 89
 */
@Component(id = "vista-oops-523")
public class OOPS523Entity extends EventSourcedEntity<OOPS523Entity.State, OOPS523Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2260:^OOPS(2260,", "2261:^OOPS(2261,", "2261.1:^OOPS(2261.1,", "2261.2:^OOPS(2261.2,", "2261.21:^OOPS(2261.21,", "2261.22:^OOPS(2261.22,", "2261.24:^OOPS(2261.24,", "2261.3:^OOPS(2261.3,", "2261.4:^OOPS(2261.4,", "2261.5:^OOPS(2261.5,", "2261.6:^OOPS(2261.6,", "2261.7:^OOPS(2261.7,", "2261.8:^OOPS(2261.8,", "2261.9:^OOPS(2261.9,", "2262:^OOPS(2262,", "2262.1:^OOPS(2262.1,");
  public static final List<String> MAPPED_RPCS = List.of("OOPS REMOTE GET USER OPTIONS", "OOPS GET POINTED TO", "OOPS GET BODY PART", "OOPS GET CASE NUMBERS", "OOPS GET DUPLICATES", "OOPS LOAD OOPS", "OOPS EMPLOYEE DATA", "OOPS NEW PERSON DATA", "OOPS GET 2260 DATA", "OOPS REPLACE DATE/TIME", "OOPS GET CKRANGE", "OOPS GET WITNESSES", "OOPS GET DEFAULT MD", "OOPS GET SUPERVISOR", "OOPS CREATE AMENDMENT", "OOPS EDIT 2260");
  public static final String PRIMARY_FILE_NUM = "2263.6";
  public static final int DD_FILES_TYPED = 32;
  public static final int DD_FIELDS_TYPED = 471;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2260", buildSchema_2260());
    map.put("2261", buildSchema_2261());
    map.put("2261.1", buildSchema_2261_1());
    map.put("2261.2", buildSchema_2261_2());
    map.put("2261.21", buildSchema_2261_21());
    map.put("2261.22", buildSchema_2261_22());
    map.put("2261.24", buildSchema_2261_24());
    map.put("2261.3", buildSchema_2261_3());
    map.put("2261.4", buildSchema_2261_4());
    map.put("2261.5", buildSchema_2261_5());
    map.put("2261.6", buildSchema_2261_6());
    map.put("2261.7", buildSchema_2261_7());
    map.put("2261.8", buildSchema_2261_8());
    map.put("2261.9", buildSchema_2261_9());
    map.put("2262", buildSchema_2262());
    map.put("2262.1", buildSchema_2262_1());
    map.put("2262.2", buildSchema_2262_2());
    map.put("2262.3", buildSchema_2262_3());
    map.put("2262.4", buildSchema_2262_4());
    map.put("2262.5", buildSchema_2262_5());
    map.put("2262.6", buildSchema_2262_6());
    map.put("2262.7", buildSchema_2262_7());
    map.put("2262.8", buildSchema_2262_8());
    map.put("2263", buildSchema_2263());
    map.put("2263.1", buildSchema_2263_1());
    map.put("2263.2", buildSchema_2263_2());
    map.put("2263.3", buildSchema_2263_3());
    map.put("2263.5", buildSchema_2263_5());
    map.put("2263.6", buildSchema_2263_6());
    map.put("2263.7", buildSchema_2263_7());
    map.put("2263.8", buildSchema_2263_8());
    map.put("2264", buildSchema_2264());
    return Map.copyOf(map);
  }

  private static void addFields_2260_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CASE NUMBER", "caseNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PERSON INVOLVED", "personInvolved", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PERSONNEL STATUS", "personnelStatus", "SET_OF_CODES", "0", "3", "", List.of("1:Employee", "2:Volunteer", "3:Contractor", "4:Visitor", "5:Other", "6:Non-PAID Employee", "7:Medical Student", "8:Nursing Student", "9:Other Student", "10:Resident Physician"), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF INCIDENT", "typeOfIncident", "POINTER", "0", "4", "2261.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME OF OCCURRENCE", "dateTimeOfOccurrence", "DATE_FM", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SSN", "ssn", "STRING", "2162A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "2162A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SEX", "sex", "SET_OF_CODES", "2162A", "3", "", List.of("1:Male", "2:Female"), false));
    list.add(new FileManDD.FieldSpec("8", "HOME STREET ADDRESS", "homeStreetAddress", "STRING", "2162A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CITY", "city", "STRING", "2162A", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATE", "state", "POINTER", "2162A", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ZIP CODE", "zipCode", "STRING", "2162A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "HOME PHONE NUMBER", "homePhoneNumber", "STRING", "2162A", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STATION NUMBER", "stationNumber", "POINTER", "2162A", "9", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "COST CENTER/ORGANIZATION", "costCenterOrganization", "STRING", "2162A", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "OCCUPATION", "occupation", "STRING", "2162A", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "GRADE", "grade", "STRING", "2162A", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "STEP", "step", "STRING", "2162A", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "EDUCATION", "education", "STRING", "2162A", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "HEPATITIS B", "hepatitisB", "SET_OF_CODES", "2162A", "15", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("20", "HEPATITIS C", "hepatitisC", "SET_OF_CODES", "2162A", "16", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("21", "HIV", "hiv", "SET_OF_CODES", "2162A", "17", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("22", "OTHER", "other", "SET_OF_CODES", "2162A", "18", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("23", "DATE ORDERED", "dateOrdered", "DATE_FM", "2162A", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DATE DRAWN", "dateDrawn", "DATE_FM", "2162A", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FOLLOW-UP DATE", "followUpDate", "DATE_FM", "2162A", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "GENERAL SETTING OF INCIDENT", "generalSettingOfIncident", "SET_OF_CODES", "2162B", "1", "", List.of("P:Patient care setting", "N:Non-patient care setting", "U:Unknown"), true));
    list.add(new FileManDD.FieldSpec("27", "LOCATION OF INJURY", "locationOfInjury", "POINTER", "2162B", "2", "2261.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("28", "DESCRIPTION OF INCIDENT", "descriptionOfIncident", "WORD_PROCESSING", "2162C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "CHARACTERIZATION OF INJURY", "characterizationOfInjury", "POINTER", "2162B", "3", "2261", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.5", "MEDICAL EMERGENCY", "medicalEmergency", "SET_OF_CODES", "2162B", "9", "", List.of("1:Normal Operations (No Emergency)", "2:Medical Emergency", "3:Clean-up Following Medical Emergency"), false));
    list.add(new FileManDD.FieldSpec("30", "BODY PART MOST AFFECTED", "bodyPartMostAffected", "POINTER", "2162B", "4", "2261.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "ADDITIONAL BODY PART AFFECTED", "additionalBodyPartAffected", "POINTER", "2162B", "8", "2261.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SIDE OF BODY AFFECTED", "sideOfBodyAffected", "SET_OF_CODES", "2162B", "5", "", List.of("L:Left", "R:Right", "B:Both", "N:NA"), false));
    list.add(new FileManDD.FieldSpec("32", "DUTY RETURNED TO", "dutyReturnedTo", "SET_OF_CODES", "2162B", "6", "", List.of("F:Full duty", "L:Light duty"), false));
    list.add(new FileManDD.FieldSpec("33", "LOST TIME", "lostTime", "SET_OF_CODES", "2162B", "7", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("34", "PATIENT SOURCE", "patientSource", "SET_OF_CODES", "2162D", "1", "", List.of("I:Identifiable", "U:Unidentifiable", "N:NA"), false));
    list.add(new FileManDD.FieldSpec("35", "CONTAMINATION", "contamination", "SET_OF_CODES", "2162D", "2", "", List.of("Y:Yes", "N:No", "U:Unknown"), false));
    list.add(new FileManDD.FieldSpec("36", "PURPOSE OF SHARP OBJECT", "purposeOfSharpObject", "POINTER", "2162D", "3", "2261.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ACTIVITY AT TIME OF INJURY", "activityAtTimeOfInjury", "POINTER", "2162D", "4", "2261.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "OBJECT CAUSING INJURY", "objectCausingInjury", "POINTER", "2162D", "5", "2261.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "AREA EXPOSED TO BODILY FLUID", "areaExposedToBodilyFluid", "MULTIPLE", "2162E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PERSONAL PROTECTIVE EQUIPMENT", "personalProtectiveEquipment", "MULTIPLE", "2162F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BODILY FLUID EXPOSURE SOURCE", "bodilyFluidExposureSource", "POINTER", "2162D", "6", "2261.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "EQUIPMENT/DEVICE FAILURE", "equipmentDeviceFailure", "STRING", "2162D", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42.5", "EQUIP/DEVICE FAILURE OCCURRED", "equipDeviceFailureOccurred", "SET_OF_CODES", "2162D", "9", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("43", "SAFETY DESIGN DEVICE USED", "safetyDesignDeviceUsed", "SET_OF_CODES", "2162D", "8", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("44", "SUPERVISOR", "supervisor", "POINTER", "2162ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "SUPERVISOR ELECTRONIC SIG", "supervisorElectronicSig", "STRING", "2162ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "SUPERVISOR SIGNATURE DATE", "supervisorSignatureDate", "DATE_FM", "2162ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "CORRECTIVE ACTION", "correctiveAction", "WORD_PROCESSING", "2162G", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "SAFETY OFFICER NAME", "safetyOfficerName", "POINTER", "2162ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SAFETY OFF. ELECT. SIGNATURE", "safetyOffElectSignature", "STRING", "2162ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "SAFETY OFF. DATE SIGNED", "safetyOffDateSigned", "DATE_FM", "2162ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CASE STATUS", "caseStatus", "SET_OF_CODES", "0", "6", "", List.of("0:Open", "1:Closed", "2:Deleted", "3:Replaced by amendment"), false));
    list.add(new FileManDD.FieldSpec("52", "INJURY/ILLNESS", "injuryIllness", "SET_OF_CODES", "0", "7", "", List.of("1:Injury", "2:Illness/disease"), true));
    list.add(new FileManDD.FieldSpec("53", "SUPERVISOR", "supervisor2", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("53.1", "SECONDARY SUPERVISOR", "secondarySupervisor", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "NEEDS XMIT TO NDB", "needsXmitToNdb", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "SAFETY OFF. COMMENTS", "safetyOffComments", "WORD_PROCESSING", "2162H", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PERSON ENTERING STUB RECORD", "personEnteringStubRecord", "POINTER", "0", "10", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("57", "DATE TRANSMITTED TO NDB", "dateTransmittedToNdb", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REASON FOR DELETION", "reasonForDeletion", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "TRANSMITTED TO NDB", "transmittedToNdb", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "EMP RETIREMENT COVERAGE", "empRetirementCoverage", "SET_OF_CODES", "CA", "4", "", List.of("1:CSRS", "2:FERS", "3:OTHER"), true));
    list.add(new FileManDD.FieldSpec("61", "EMP RETIREMENT COVERAGE DESC", "empRetirementCoverageDesc", "STRING", "CA", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "NOI CODE", "noiCode", "POINTER", "CA", "3", "2263.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PAY PLAN", "payPlan", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "DATE TRANSMITTED TO WCMIS", "dateTransmittedToWcmis", "DATE_FM", "CA", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "TRANSMIT TO WCMIS", "transmitToWcmis", "POINTER", "WCES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "WC ELECTRONIC SIGNATURE", "wcElectronicSignature", "STRING", "WCES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "WC DATE OF SIGNATURE", "wcDateOfSignature", "DATE_FM", "WCES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "OWCP CHARGEBACK CODE", "owcpChargebackCode", "POINTER", "CA", "2", "2263.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "EMPLOYEE BILL OF RIGHTS OK", "employeeBillOfRightsOk", "SET_OF_CODES", "0", "14", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("72", "EMPLOYEE CONSENT", "employeeConsent", "SET_OF_CODES", "0", "15", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("73", "OWCP DISTRICT OFFICE", "owcpDistrictOffice", "POINTER", "0", "16", "2262.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "VALIDATION CODE", "validationCode", "NUMBER", "CA", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "VALIDATION VERSION", "validationVersion", "NUMBER", "CA", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "NAME OF SAFETY OFFICER", "nameOfSafetyOfficer", "POINTER", "WCSE", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "SAFETY OFFICER ELEC. SIGN", "safetyOfficerElecSign", "STRING", "WCSE", "2", "", List.of(), false));
  }

  private static void addFields_2260_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("78", "SAFETY OFF. ELEC. SIGN DATE", "safetyOffElecSignDate", "DATE_FM", "WCSE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "EMPLOYEE HEALTH NAME", "employeeHealthName", "POINTER", "WCSE", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "EMP HEALTH ELECT. SIGNATURE", "empHealthElectSignature", "STRING", "WCSE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "EMP HEALTH ELECT SIGN DATE", "empHealthElectSignDate", "DATE_FM", "WCSE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "BRAND", "brand", "POINTER", "2162B", "10", "2262.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "DEVICE SIZE", "deviceSize", "POINTER", "2162B", "11", "2262.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "SAFETY CHARACTERISTICS", "safetyCharacteristics", "POINTER", "2162B", "12", "2261.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "SAFETY DEVICE NOT USED", "safetyDeviceNotUsed", "STRING", "2162S", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "SERVICE", "service", "POINTER", "0", "17", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "INJ PRIOR TO SAFE DEV ENGAGED", "injPriorToSafeDevEngaged", "SET_OF_CODES", "2162B", "13", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("88", "INCLUDE ON OSHA LOG", "includeOnOshaLog", "SET_OF_CODES", "2162B", "14", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("89", "FATALITY", "fatality", "SET_OF_CODES", "2162A", "22", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("90", "DATE/TIME STUB CREATED", "dateTimeStubCreated", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "INCIDENT OUTCOME", "incidentOutcome", "MULTIPLE", "OUTC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "HOME PHONE NUMBER", "homePhoneNumber2", "STRING", "CA1A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "GRADE/LEVEL DATE OF INJURY", "gradeLevelDateOfInjury", "STRING", "CA1A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "STEP AS OF DATE OF INJURY", "stepAsOfDateOfInjury", "STRING", "CA1A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "EMPLOYEE STREET ADDRESS", "employeeStreetAddress", "STRING", "CA1A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "EMPLOYEE CITY ADDRESS", "employeeCityAddress", "STRING", "CA1A", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "EMPLOYEE STATE ADDRESS", "employeeStateAddress", "POINTER", "CA1A", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "EMPLOYEE ZIP CODE", "employeeZipCode", "STRING", "CA1A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "DEPENDENTS", "dependents", "SET_OF_CODES", "CA1A", "8", "", List.of("1:Wife, Husband", "2:Children under 18", "3:Other", "4:Wife, Husband + Children under 18", "5:Wife, Husband + Other", "6:Children under 18 + Other", "7:Wife, Husband + Children under 18 + Other"), false));
    list.add(new FileManDD.FieldSpec("108", "PLACE WHERE INJURY OCCURRED", "placeWhereInjuryOccurred", "STRING", "CA1A", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "DATE/TIME INJURY OCCURRED", "dateTimeInjuryOccurred", "DATE_FM", "CA1A", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "DATE OF THIS NOTICE", "dateOfThisNotice", "DATE_FM", "CA1A", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "OCCUPATION", "occupation2", "STRING", "CA1A", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "CAUSE OF INJURY", "causeOfInjury", "STRING", "CA1B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "NATURE OF INJURY", "natureOfInjury", "STRING", "CA1C", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "REQUEST PAY OR LEAVE", "requestPayOrLeave", "SET_OF_CODES", "CA1A", "13", "", List.of("COP:Continuation of regular pay", "L:Sick and/or annual leave"), false));
    list.add(new FileManDD.FieldSpec("115", "NAME OF WITNESS", "nameOfWitness", "STRING", "CA1D", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "WITNESS ADDRESS", "witnessAddress", "STRING", "CA1D", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.1", "WITNESS CITY", "witnessCity", "STRING", "CA1D", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.2", "WITNESS STATE", "witnessState", "POINTER", "CA1D", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("116.3", "WITNESS ZIP CODE", "witnessZipCode", "STRING", "CA1D", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "DATE OF WITNESS SIGNATURE", "dateOfWitnessSignature", "DATE_FM", "CA1D", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "STATEMENT OF WITNESS", "statementOfWitness", "WORD_PROCESSING", "CA1E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "NAME OF EMPLOYEE", "nameOfEmployee", "POINTER", "CA1ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "EMPLOYEE ELECT. SIGNATURE", "employeeElectSignature", "STRING", "CA1ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "EMPLOYEE DATE OF SIGNATURE", "employeeDateOfSignature", "DATE_FM", "CA1ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "OCCUPATION CODE", "occupationCode", "STRING", "CA1B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "TYPE CODE", "typeCode", "POINTER", "CA1B", "3", "2263", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "SOURCE CODE", "sourceCode", "POINTER", "CA1B", "4", "2263.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "WITNESS NAME", "witnessName", "MULTIPLE", "CA1W", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "CAUSE OF INJURY CODE", "causeOfInjuryCode", "POINTER", "CA", "1", "2263.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "AGENCY NAME", "agencyName", "STRING", "CA1F", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "AGENCY ADDRESS", "agencyAddress", "STRING", "CA1F", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "AGENCY CITY", "agencyCity", "STRING", "CA1F", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "AGENCY STATE", "agencyState", "POINTER", "CA1F", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "AGENCY ZIP CODE", "agencyZipCode", "STRING", "CA1F", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "OWCP CODE", "owcpCode", "STRING", "CA1F", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "OSHA SITE CODE", "oshaSiteCode", "STRING", "CA1F", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "REGULAR HRS FROM TIME", "regularHrsFromTime", "STRING", "CA1F", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "REGULAR HRS TO TIME", "regularHrsToTime", "STRING", "CA1F", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "REGULAR WORK SCHEDULE", "regularWorkSchedule", "STRING", "CA1F", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "DATE OF INJURY", "dateOfInjury", "DATE_FM", "CA1F", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "DATE/TIME WORK STOPPED", "dateTimeWorkStopped", "DATE_FM", "CA1F", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "DATE PAY STOPPED", "datePayStopped", "DATE_FM", "CA1G", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "DATE 45 DAY PERIOD BEGAN", "date45DayPeriodBegan", "DATE_FM", "CA1G", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "DATE/TIME RETURNED TO WORK", "dateTimeReturnedToWork", "DATE_FM", "CA1G", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "INJURED PERFORMING DUTY", "injuredPerformingDuty", "SET_OF_CODES", "CA1G", "4", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("147", "NOT INJURED PERFORMING JOB", "notInjuredPerformingJob", "STRING", "CA1G", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "INJURY CAUSED BY EMPLOYEE", "injuryCausedByEmployee", "SET_OF_CODES", "CA1G", "6", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("149", "CAUSED BY EMPLOYEE EXPLAIN", "causedByEmployeeExplain", "STRING", "CA1G", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "INJURY CAUSED BY 3RD PARTY", "injuryCausedBy3rdParty", "SET_OF_CODES", "CA1G", "8", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("151", "3RD PARTY NAME", "f151_3rdPartyName", "STRING", "CA1H", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "3RD PARTY ADDRESS", "f152_3rdPartyAddress", "STRING", "CA1H", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "3RD PARTY CITY", "f153_3rdPartyCity", "STRING", "CA1H", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "3RD PARTY STATE", "f154_3rdPartyState", "POINTER", "CA1H", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "3RD PARTY ZIP CODE", "f155_3rdPartyZipCode", "STRING", "CA1H", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "PHYSICIAN NAME", "physicianName", "STRING", "CA1I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "PHYSICIAN ADDRESS", "physicianAddress", "STRING", "CA1I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "PHYSICIAN CITY", "physicianCity", "STRING", "CA1I", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "PHYSICIAN STATE", "physicianState", "POINTER", "CA1I", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("160", "PHYSICIAN ZIP CODE", "physicianZipCode", "STRING", "CA1I", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("161", "FIRST DATE MEDICAL CARE", "firstDateMedicalCare", "DATE_FM", "CA1I", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("162", "DISABLED FOR WORK", "disabledForWork", "SET_OF_CODES", "CA1I", "7", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("163", "SUPERVISOR AGREE/DISAGREE", "supervisorAgreeDisagree", "SET_OF_CODES", "CA1I", "8", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("164", "SUPERVISOR NOT AGREE EXPLAIN", "supervisorNotAgreeExplain", "WORD_PROCESSING", "CA1J", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "REASON AGENCY CONTROVERTS COP", "reasonAgencyControvertsCop", "WORD_PROCESSING", "CA1K", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165.1", "AGENCY CONTROVERT", "agencyControvert", "SET_OF_CODES", "CA1I", "10", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_2260_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("165.2", "AGENCY DISPUTE", "agencyDispute", "SET_OF_CODES", "CA1I", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("166", "PAY RATE DOLLAR", "payRateDollar", "NUMBER", "CA1L", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "PAY RATE PER", "payRatePer", "SET_OF_CODES", "CA1L", "2", "", List.of("1:WEEKLY", "2:BI-WEEKLY", "6:DAILY", "H:HOURLY", "A:ANNUAL"), false));
    list.add(new FileManDD.FieldSpec("168", "SUPERVISOR EXCEPTIONS", "supervisorExceptions", "STRING", "CA1L", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "NAME OF SUPERVISOR", "nameOfSupervisor", "POINTER", "CA1ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "SUPERVISOR ELECT. SIGNATURE", "supervisorElectSignature", "STRING", "CA1ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "SUPERVISOR DATE OF SIGNATURE", "supervisorDateOfSignature", "DATE_FM", "CA1ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("172", "SUPERVISOR TITLE", "supervisorTitle", "STRING", "CA1L", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173", "SUPERVISOR OFFICE PHONE", "supervisorOfficePhone", "STRING", "CA1L", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("173.1", "SUPERVISOR PHONE EXT", "supervisorPhoneExt", "STRING", "CA1L", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174", "FILING INSTRUCTIONS", "filingInstructions", "SET_OF_CODES", "CA1L", "6", "", List.of("1:No lost time and no medical expenses", "2:No lost time, medical expenses incurred", "3:Lost time covered by leave LWOP or COP", "4:First aid injury"), false));
    list.add(new FileManDD.FieldSpec("175", "DATE NOTICE RECEIVED", "dateNoticeReceived", "DATE_FM", "CA1L", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("176", "EMPLOYEE DUTY STATION", "employeeDutyStation", "STRING", "CA1M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("177", "DUTY STATION ADDRESS", "dutyStationAddress", "STRING", "CA1M", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "DUTY STATION CITY", "dutyStationCity", "STRING", "CA1M", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("179", "DUTY STATION STATE", "dutyStationState", "POINTER", "CA1M", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("180", "DUTY STATION ZIP CODE", "dutyStationZipCode", "STRING", "CA1M", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "ZIP CODE WHERE INJURY OCCURRED", "zipCodeWhereInjuryOccurred", "STRING", "CA1A", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182", "PHYSICIAN TITLE", "physicianTitle", "POINTER", "CA1I", "9", "2263.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("183", "INJURY OCCURRED ADDRESS", "injuryOccurredAddress", "STRING", "CA1N", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184", "INJURY OCCURRED CITY", "injuryOccurredCity", "STRING", "CA1N", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185", "INJURY OCCURRED STATE", "injuryOccurredState", "POINTER", "CA1N", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("199", "WORKER'S COMP EDIT", "workerSCompEdit", "SET_OF_CODES", "CA", "8", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("200", "HOME PHONE NUMBER", "homePhoneNumber3", "STRING", "CA2A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "GRADE AS OF LAST EXPOSURE", "gradeAsOfLastExposure", "STRING", "CA2A", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "STEP AS OF DATE OF ILL.", "stepAsOfDateOfIll", "STRING", "CA2A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "EMPLOYEE STREET ADDRESS", "employeeStreetAddress2", "STRING", "CA2A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "EMPLOYEE CITY ADDRESS", "employeeCityAddress2", "STRING", "CA2A", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "EMPLOYEE STATE ADDRESS", "employeeStateAddress2", "POINTER", "CA2A", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "EMPLOYEE ZIP CODE", "employeeZipCode2", "STRING", "CA2A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "DEPENDENTS", "dependents2", "SET_OF_CODES", "CA2A", "8", "", List.of("1:Wife, Husband", "2:Children under 18", "3:Other", "4:Wife, Husband + Children under 18", "5:Wife, Husband + Other", "6:Children under 18 + Other", "7:Wife, Husband + Children under 18 + Other"), false));
    list.add(new FileManDD.FieldSpec("208", "EMPLOYEE OCCUPATION", "employeeOccupation", "STRING", "CA2A", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "ILLNESS OCCURRED (LOCATION)", "illnessOccurredLocation", "STRING", "CA2B", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "ILLNESS OCCURRED ADDRESS", "illnessOccurredAddress", "STRING", "CA2B", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("211", "ILLNESS OCCURRED CITY", "illnessOccurredCity", "STRING", "CA2B", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "ILLNESS OCCURRED STATE", "illnessOccurredState", "POINTER", "CA2B", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "ILLNESS OCCURRED ZIP CODE", "illnessOccurredZipCode", "STRING", "CA2B", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "DATE FIRST AWARE OF ILLNESS", "dateFirstAwareOfIllness", "DATE_FM", "CA2B", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "DATE FIRST REALIZED CAUSE", "dateFirstRealizedCause", "DATE_FM", "CA2B", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("216", "RELATIONSHIP OF ILLNESS TO EMP", "relationshipOfIllnessToEmp", "WORD_PROCESSING", "CA2C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("217", "NATURE OF DISEASE/ILLNESS", "natureOfDiseaseIllness", "WORD_PROCESSING", "CA2D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("218", "CLAIM NOT FILED", "claimNotFiled", "WORD_PROCESSING", "CA2E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("219", "EMPLOYEE STATEMENT DELAYED", "employeeStatementDelayed", "WORD_PROCESSING", "CA2F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "MEDICAL REPORT DELAYED", "medicalReportDelayed", "WORD_PROCESSING", "CA2G", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "NAME OF EMPLOYEE", "nameOfEmployee2", "POINTER", "CA2ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "EMPLOYEE ELECT. SIGNATURE", "employeeElectSignature2", "STRING", "CA2ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "DATE OF EMPLOYEE SIGNATURE", "dateOfEmployeeSignature", "DATE_FM", "CA2ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "OCCUPATION", "occupation3", "STRING", "CA2B", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "OWCP USE NOI CODE", "owcpUseNoiCode", "STRING", "CA2B", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("226", "TYPE CODE", "typeCode2", "POINTER", "CA2B", "10", "2263", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "SOURCE CODE", "sourceCode2", "POINTER", "CA2B", "11", "2263.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "AGENCY NAME", "agencyName2", "STRING", "CA2H", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "AGENCY ADDRESS", "agencyAddress2", "STRING", "CA2H", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "AGENCY CITY", "agencyCity2", "STRING", "CA2H", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "AGENCY STATE", "agencyState2", "POINTER", "CA2H", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("234", "AGENCY ZIP CODE", "agencyZipCode2", "STRING", "CA2H", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "OWCP AGENCY CODE", "owcpAgencyCode", "STRING", "CA2H", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236", "OSHA SITE CODE", "oshaSiteCode2", "STRING", "CA2H", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("237", "EMPLOYEE DUTY STATION", "employeeDutyStation2", "STRING", "CA2I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("238", "DUTY STATION ADDRESS", "dutyStationAddress2", "STRING", "CA2I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("239", "DUTY STATION CITY", "dutyStationCity2", "STRING", "CA2I", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "DUTY STATION STATE", "dutyStationState2", "POINTER", "CA2I", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("241", "DUTY STATION ZIP CODE", "dutyStationZipCode2", "STRING", "CA2I", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("242", "REGULAR HRS FROM TIME", "regularHrsFromTime2", "STRING", "CA2I", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("243", "REGULAR HRS TO TIME", "regularHrsToTime2", "STRING", "CA2I", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("244", "REGULAR WORK SCHEDULE", "regularWorkSchedule2", "STRING", "CA2I", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("245", "NAME OF PHYSICIAN", "nameOfPhysician", "STRING", "CA2J", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("246", "PHYSICIAN ADDRESS", "physicianAddress2", "STRING", "CA2J", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("247", "PHYSICIAN CITY", "physicianCity2", "STRING", "CA2J", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "PHYSICIAN STATE", "physicianState2", "POINTER", "CA2J", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("249", "PHYSICIAN ZIP CODE", "physicianZipCode2", "STRING", "CA2J", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "FIRST DATE MEDICAL CARE", "firstDateMedicalCare2", "DATE_FM", "CA2J", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "DISABLED FOR WORK", "disabledForWork2", "SET_OF_CODES", "CA2J", "7", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("252", "DATE NOTICE RECEIVED", "dateNoticeReceived2", "DATE_FM", "CA2J", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "DATE/TIME WORK STOPPED", "dateTimeWorkStopped2", "DATE_FM", "CA2J", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "DATE/TIME PAY STOPPED", "dateTimePayStopped", "DATE_FM", "CA2J", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "DATE OF LAST EXPOSURE", "dateOfLastExposure", "DATE_FM", "CA2J", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "DATE/TIME RETURNED TO WORK", "dateTimeReturnedToWork2", "DATE_FM", "CA2J", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("257", "WORK DUTY CHANGED", "workDutyChanged", "WORD_PROCESSING", "CA2K", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("258", "INJURY CAUSED BY 3RD PARTY", "injuryCausedBy3rdParty2", "SET_OF_CODES", "CA2L", "1", "", List.of("N:No", "Y:Yes"), false));
  }

  private static void addFields_2260_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("259", "3RD PARTY NAME", "f259_3rdPartyName", "STRING", "CA2L", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "3RD PARTY ADDRESS", "f260_3rdPartyAddress", "STRING", "CA2L", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "3RD PARTY CITY", "f261_3rdPartyCity", "STRING", "CA2L", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("262", "3RD PARTY STATE", "f262_3rdPartyState", "POINTER", "CA2L", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("263", "3RD PARTY ZIP CODE", "f263_3rdPartyZipCode", "STRING", "CA2L", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("264", "SUPERVISOR EXCEPTION", "supervisorException", "STRING", "CA2L", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("265", "NAME OF SUPERVISOR", "nameOfSupervisor2", "POINTER", "CA2ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("266", "SUPERVISOR ELECT. SIGNATURE", "supervisorElectSignature2", "STRING", "CA2ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("267", "SUPERVISOR DATE OF SIGNATURE", "supervisorDateOfSignature2", "DATE_FM", "CA2ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("268", "SUPERVISOR TITLE", "supervisorTitle2", "STRING", "CA2H", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269", "SUPERVISOR PHONE", "supervisorPhone", "STRING", "CA2H", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("269.1", "SUPERVISOR PHONE EXT", "supervisorPhoneExt2", "STRING", "CA2H", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "PHYSICIAN TITLE", "physicianTitle2", "POINTER", "CA2J", "13", "2263.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "VETERAN", "veteran", "SET_OF_CODES", "DUAL", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("304", "RECEIVE VETERAN BENEFITS", "receiveVeteranBenefits", "SET_OF_CODES", "DUAL", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("305", "PENDING DISABILITY CLAIM", "pendingDisabilityClaim", "SET_OF_CODES", "DUAL", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("306", "VBA NUMBER", "vbaNumber", "STRING", "DUAL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "MILITARY CLAIM BODY PARTS", "militaryClaimBodyParts", "STRING", "DUAL1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "CONDITION ACCEPTED IN CLAIM", "conditionAcceptedInClaim", "STRING", "DUAL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "EMP NAME OF DUAL BENEFIT", "empNameOfDualBenefit", "POINTER", "DUAL", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "EMP DUAL BENEFITS E-SIGNATURE", "empDualBenefitsESignature", "STRING", "DUAL", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "EMP DUAL BENEFIT SIGN DATE", "empDualBenefitSignDate", "DATE_FM", "DUAL", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "WC NAME FOR DUAL BENEFIT", "wcNameForDualBenefit", "POINTER", "DUAL", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("313", "WC DUAL BENEFITS E-SIGNATURE", "wcDualBenefitsESignature", "STRING", "DUAL", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314", "WC DUAL BENEFITS SIGN DATE", "wcDualBenefitsSignDate", "DATE_FM", "DUAL", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("330", "OWCP SUFFIX", "owcpSuffix", "STRING", "CA", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("331", "OWCP CODE (6 CHARACTER)", "owcpCode6Character", "STRING", "CA", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("332", "AGENCY CONTROVERTS CODE", "agencyControvertsCode", "POINTER", "CA1I", "12", "2262.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("333", "DATE OF DEATH", "dateOfDeath", "DATE_FM", "2162A", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("334", "ILLNESS TYPE", "illnessType", "SET_OF_CODES", "2162B", "15", "", List.of("2:Skin disorder", "3:Respiratory condition", "4:Poisoning", "5:Hearing loss", "6:All other illnesses"), false));
    list.add(new FileManDD.FieldSpec("335", "TIME WORK BEGAN", "timeWorkBegan", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("336", "HIRE DATE", "hireDate", "DATE_FM", "2162A", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("337", "PRIVACY CASE", "privacyCase", "SET_OF_CODES", "2162D", "10", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("338", "NON VA ER TREATMENT RCVD", "nonVaErTreatmentRcvd", "SET_OF_CODES", "2162D", "11", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("339", "HOSPITALIZED AS INPATIENT", "hospitalizedAsInpatient", "SET_OF_CODES", "2162D", "12", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("340", "TREATING PHYSICIAN", "treatingPhysician", "STRING", "2162D", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("341", "TREATED AT DIFFERENT FACILITY", "treatedAtDifferentFacility", "SET_OF_CODES", "2162L", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("342", "OTHER FACILITY NAME", "otherFacilityName", "STRING", "2162L", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("343", "OTHER FACILITY STREET", "otherFacilityStreet", "STRING", "2162L", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("344", "OTHER FACILITY CITY", "otherFacilityCity", "STRING", "2162L", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("345", "OTHER FACILITY STATE", "otherFacilityState", "POINTER", "2162L", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("346", "OTHER FACILITY ZIP", "otherFacilityZip", "STRING", "2162L", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("347", "REASON FOR DISPUTE CODE", "reasonForDisputeCode", "POINTER", "CA1I", "13", "2262.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("348", "LOCATION DETAIL", "locationDetail", "STRING", "2162B", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("349", "LOSS OF CONSCIOUSNESS", "lossOfConsciousness", "SET_OF_CODES", "2162L", "7", "", List.of("Y:Yes", "N:No"), true));
    list.add(new FileManDD.FieldSpec("350", "PRESCRIPTION STRGTH MEDS GIVEN", "prescriptionStrgthMedsGiven", "SET_OF_CODES", "2162L", "8", "", List.of("Y:Yes", "N:No", "U:Unknown"), true));
    list.add(new FileManDD.FieldSpec("351", "NON-SCRIPT MEDS AT SCRIPT DOSE", "nonScriptMedsAtScriptDose", "SET_OF_CODES", "2162L", "9", "", List.of("Y:Yes", "N:No", "U:Unknown"), true));
    list.add(new FileManDD.FieldSpec("352", "INITIAL RETURN TO WORK STATUS", "initialReturnToWorkStatus", "SET_OF_CODES", "2162L", "10", "", List.of("F:FULL DUTY", "A:DAYS AWAY WORK", "J:Job Transfer/Restriction"), false));
    list.add(new FileManDD.FieldSpec("353", "DUAL REFUSED", "dualRefused", "SET_OF_CODES", "DUAL", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("354", "WEATHER FACTOR", "weatherFactor", "POINTER", "2162M", "1", "2261.21", List.of(), false));
    list.add(new FileManDD.FieldSpec("355", "SOURCE OF INCIDENT", "sourceOfIncident", "POINTER", "2162M", "2", "2261.22", List.of(), false));
    list.add(new FileManDD.FieldSpec("356", "CAUSE OF INCIDENT", "causeOfIncident", "SET_OF_CODES", "2162M", "3", "", List.of("AA:Equipment or Environment", "BA:Person", "CA:Nature", "FA:Cause Unknown"), false));
    list.add(new FileManDD.FieldSpec("357", "ADDITIONAL CAUSE OF INCIDENT", "additionalCauseOfIncident", "SET_OF_CODES", "2162M", "4", "", List.of("AA:Equipment or Environment", "BA:Person", "CA:Nature", "ZZ:No additional Cause"), false));
    list.add(new FileManDD.FieldSpec("358", "PREVENTIVE METHOD", "preventiveMethod", "POINTER", "2162M", "5", "2261.24", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "STATUS OF CORRECTIVE ACTION", "statusOfCorrectiveAction", "SET_OF_CODES", "2162M", "6", "", List.of("A:Taken", "B:Requested and Anticipated", "C:Requested", "D:None"), false));
    list.add(new FileManDD.FieldSpec("360", "SEVERITY OF INJURY", "severityOfInjury", "SET_OF_CODES", "2162M", "7", "", List.of("1:No Treatment Required", "2:First Aid Only", "3:Medical Treatment", "4:Disabling Injury", "5:Fatality"), false));
    list.add(new FileManDD.FieldSpec("384", "OSHA 300 COLUMN F", "osha300ColumnF", "STRING", "2162R", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2260() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(297);
    addFields_2260_0(list);
    addFields_2260_1(list);
    addFields_2260_2(list);
    addFields_2260_3(list);
    return new FileManDD.FileSchema("2260", "ASISTS ACCIDENT REPORTING", "^OOPS(2260,", List.copyOf(list));
  }

  private static void addFields_2261_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_0(list);
    return new FileManDD.FileSchema("2261", "ASISTS CHARACTERIZATION OF INJURY", "^OOPS(2261,", List.copyOf(list));
  }

  private static void addFields_2261_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BODY PART GROUP", "bodyPartGroup", "POINTER", "0", "3", "2263.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2261_1_0(list);
    return new FileManDD.FileSchema("2261.1", "ASISTS DOL ANATOMICAL LOCATION CODES", "^OOPS(2261.1,", List.copyOf(list));
  }

  private static void addFields_2261_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CASE", "caseVal", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_2_0(list);
    return new FileManDD.FileSchema("2261.2", "ASISTS CRITICAL TRACKING ISSUES", "^OOPS(2261.2,", List.copyOf(list));
  }

  private static void addFields_2261_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WEATHER FACTOR", "weatherFactor", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "WEATHER FACTOR CODE", "weatherFactorCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2261_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_21_0(list);
    return new FileManDD.FileSchema("2261.21", "ASISTS INCIDENT WEATHER FACTORS", "^OOPS(2261.21,", List.copyOf(list));
  }

  private static void addFields_2261_22_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOURCE OF INCIDENT", "sourceOfIncident", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INCIDENT SOURCE CODE", "incidentSourceCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2261_22() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_22_0(list);
    return new FileManDD.FileSchema("2261.22", "ASISTS INCIDENT SOURCE", "^OOPS(2261.22,", List.copyOf(list));
  }

  private static void addFields_2261_24_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PREVENTION METHOD", "preventionMethod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PREVENTION CODE", "preventionCode", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2261_24() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_24_0(list);
    return new FileManDD.FileSchema("2261.24", "ASISTS PREVENTION METHODS", "^OOPS(2261.24,", List.copyOf(list));
  }

  private static void addFields_2261_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2261_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2261_3_0(list);
    return new FileManDD.FileSchema("2261.3", "ASISTS PERSONAL PROTECTIVE EQUIPMENT", "^OOPS(2261.3,", List.copyOf(list));
  }

  private static void addFields_2261_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF AREA", "typeOfArea", "SET_OF_CODES", "0", "3", "", List.of("P:PATIENT CARE", "N:NON-PATIENT"), true));
    list.add(new FileManDD.FieldSpec("3", "STATION", "station", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2261_4_0(list);
    return new FileManDD.FileSchema("2261.4", "ASISTS SETTING OF INJURY", "^OOPS(2261.4,", List.copyOf(list));
  }

  private static void addFields_2261_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_5_0(list);
    return new FileManDD.FileSchema("2261.5", "ASISTS PURPOSE FOR USING SHARPS", "^OOPS(2261.5,", List.copyOf(list));
  }

  private static void addFields_2261_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_6_0(list);
    return new FileManDD.FileSchema("2261.6", "ASISTS OCCURRENCE OF SHARPS INJURY", "^OOPS(2261.6,", List.copyOf(list));
  }

  private static void addFields_2261_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("S:Sharp", "N:Needlestick"), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2261_7_0(list);
    return new FileManDD.FileSchema("2261.7", "ASISTS DEVICE/EQUIPMENT", "^OOPS(2261.7,", List.copyOf(list));
  }

  private static void addFields_2261_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2261_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_8_0(list);
    return new FileManDD.FileSchema("2261.8", "ASISTS RESULTS", "^OOPS(2261.8,", List.copyOf(list));
  }

  private static void addFields_2261_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2261_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2261_9_0(list);
    return new FileManDD.FileSchema("2261.9", "ASISTS SAFETY CHARACTERISTICS", "^OOPS(2261.9,", List.copyOf(list));
  }

  private static void addFields_2262_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OWCP AGENCY CODE", "owcpAgencyCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OWCP DISTRICT CODE", "owcpDistrictCode", "POINTER", "0", "3", "2262.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATION", "station", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2262() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2262_0(list);
    return new FileManDD.FileSchema("2262", "ASISTS SITE PARAMETER", "^OOPS(2262,", List.copyOf(list));
  }

  private static void addFields_2262_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2262_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_1_0(list);
    return new FileManDD.FileSchema("2262.1", "ASISTS DOL DISTRICT OFFICE", "^OOPS(2262.1,", List.copyOf(list));
  }

  private static void addFields_2262_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("N:Needle", "S:Syringe", "NS:Needle or Syringe"), true));
  }

  private static FileManDD.FileSchema buildSchema_2262_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_2_0(list);
    return new FileManDD.FileSchema("2262.2", "ASISTS DEVICE SIZE", "^OOPS(2262.2,", List.copyOf(list));
  }

  private static void addFields_2262_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BRAND NAME", "brandName", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2262_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2262_3_0(list);
    return new FileManDD.FileSchema("2262.3", "ASISTS NEEDLESTICK BRANDS", "^OOPS(2262.3,", List.copyOf(list));
  }

  private static void addFields_2262_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON FOR CONTROVERT CODE", "reasonForControvertCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON DESCRIPTION", "reasonDescription", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2262_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_4_0(list);
    return new FileManDD.FileSchema("2262.4", "ASISTS REASON FOR CONTROVERT", "^OOPS(2262.4,", List.copyOf(list));
  }

  private static void addFields_2262_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAY TYPE CODE", "payTypeCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PAY TYPE DESCRIPTION", "payTypeDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2262_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_5_0(list);
    return new FileManDD.FileSchema("2262.5", "ASISTS ADDITIONAL PAY TYPES", "^OOPS(2262.5,", List.copyOf(list));
  }

  private static void addFields_2262_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SIC NUMBER", "sicNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SIC DESCRIPTION", "sicDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2262_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_6_0(list);
    return new FileManDD.FileSchema("2262.6", "ASISTS STANDARD INDUSTRIAL CLASS. (SIC)", "^OOPS(2262.6,", List.copyOf(list));
  }

  private static void addFields_2262_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAICS NUMBER", "naicsNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NAICS DESCRIPTION", "naicsDescription", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2262_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_7_0(list);
    return new FileManDD.FileSchema("2262.7", "ASISTS N.A. INDUSTRIAL CLASSIFICATION (NAICS)", "^OOPS(2262.7,", List.copyOf(list));
  }

  private static void addFields_2262_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON FOR DISPUTE CODE", "reasonForDisputeCode", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2262_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2262_8_0(list);
    return new FileManDD.FileSchema("2262.8", "ASISTS REASON FOR DISPUTE CODES", "^OOPS(2262.8,", List.copyOf(list));
  }

  private static void addFields_2263_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_0(list);
    return new FileManDD.FileSchema("2263", "ASISTS DOL TYPE OF INJURY CODES", "^OOPS(2263,", List.copyOf(list));
  }

  private static void addFields_2263_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_1_0(list);
    return new FileManDD.FileSchema("2263.1", "ASISTS DOL SOURCE OF INJURY CODES", "^OOPS(2263.1,", List.copyOf(list));
  }

  private static void addFields_2263_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_2_0(list);
    return new FileManDD.FileSchema("2263.2", "ASISTS DOL CAUSE OF INJURY CODES", "^OOPS(2263.2,", List.copyOf(list));
  }

  private static void addFields_2263_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_3_0(list);
    return new FileManDD.FileSchema("2263.3", "ASISTS DOL NATURE OF INJURY CODES", "^OOPS(2263.3,", List.copyOf(list));
  }

  private static void addFields_2263_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TITLE", "title", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_5_0(list);
    return new FileManDD.FileSchema("2263.5", "ASISTS DOL PROVIDER TITLE", "^OOPS(2263.5,", List.copyOf(list));
  }

  private static void addFields_2263_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OWCP CHARGEBACK CODE", "owcpChargebackCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VA STATION NAME", "vaStationName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VA STATION NUMBER", "vaStationNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VA REGION", "vaRegion", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VA ORGANIZATION", "vaOrganization", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2263_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2263_6_0(list);
    return new FileManDD.FileSchema("2263.6", "ASISTS OWCP CHARGEBACK CODES", "^OOPS(2263.6,", List.copyOf(list));
  }

  private static void addFields_2263_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UNION NAME", "unionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UNION ACRONYM", "unionAcronym", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UNION REPRESENTATIVE", "unionRepresentative", "POINTER", "0", "3", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2263_7_0(list);
    return new FileManDD.FileSchema("2263.7", "ASISTS UNION INFORMATION", "^OOPS(2263.7,", List.copyOf(list));
  }

  private static void addFields_2263_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BODY PART GROUP NAME", "bodyPartGroupName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BODY PART GROUP ABBREVIATION", "bodyPartGroupAbbreviation", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2263_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2263_8_0(list);
    return new FileManDD.FileSchema("2263.8", "ASISTS BODY PART GROUPINGS", "^OOPS(2263.8,", List.copyOf(list));
  }

  private static void addFields_2264_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CA7 CASE NUMBER", "ca7CaseNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".3", "DATE CA7 CREATED", "dateCa7Created", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "PERSON THAT CREATED CA7", "personThatCreatedCa7", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".7", "ASISTS RECORD", "asistsRecord", "POINTER", "0", "5", "2260", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "EMPLOYEE SSN", "employeeSsn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "EMPLOYEE NAME", "employeeName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "OWCP FILE NUMBER", "owcpFileNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MAILING STREET ADD", "mailingStreetAdd", "STRING", "CA7S1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MAILING CITY ADD", "mailingCityAdd", "STRING", "CA7S1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAILING STATE ADD", "mailingStateAdd", "POINTER", "CA7S1", "3", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MAILING ZIPCODE ADD", "mailingZipcodeAdd", "STRING", "CA7S1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EMPLOYEE EMAIL", "employeeEmail", "STRING", "CA7S1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE OF INJURY", "dateOfInjury", "DATE_FM", "CA7S1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EMPLOYEE PHONE NUMBER", "employeePhoneNumber", "STRING", "CA7S1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EMPLOYEE FAX NUMBER", "employeeFaxNumber", "STRING", "CA7S1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TYPE COMPENSATION", "typeCompensation", "SET_OF_CODES", "CA7S2", "1", "", List.of("1:Leave without pay", "2:Leave buy back", "3:Other wage loss", "4:Schedule Award"), false));
    list.add(new FileManDD.FieldSpec("11", "CLAIM START DATE", "claimStartDate", "DATE_FM", "CA7S2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CLAIM END DATE", "claimEndDate", "DATE_FM", "CA7S2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CLAIM INTERMITTENT", "claimIntermittent", "SET_OF_CODES", "CA7S2", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("14", "OTHER WAGE TYPE", "otherWageType", "STRING", "CA7S2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "EXTERNALLY WORKED", "externallyWorked", "SET_OF_CODES", "CA7S3", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("16", "BUSINESS NAME", "businessName", "STRING", "CA7S3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "BUSINESS STREET ADD", "businessStreetAdd", "STRING", "CA7S3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "BUSINESS CITY ADD", "businessCityAdd", "STRING", "CA7S3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "BUSINESS STATE ADD", "businessStateAdd", "POINTER", "CA7S3", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BUSINESS ZIPCODE ADD", "businessZipcodeAdd", "STRING", "CA7S3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE BEGAN OUTSIDE WORK", "dateBeganOutsideWork", "DATE_FM", "CA7S3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE END OUTSIDE WORK", "dateEndOutsideWork", "DATE_FM", "CA7S3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "OUTSIDE WORK DESCRIPTION", "outsideWorkDescription", "STRING", "CA7S3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "1ST CLAIM FILED FOR INCIDENT", "f24_1stClaimFiledForIncident", "SET_OF_CODES", "CA7S4", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("25", "CHANGES SINCE LAST CLAIM", "changesSinceLastClaim", "SET_OF_CODES", "CA7S4", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("26", "DEPENDENT INFORMATION", "dependentInformation", "MULTIPLE", "CA7S5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DEP SUPPORT PAYMENT", "depSupportPayment", "SET_OF_CODES", "CA7S5A", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("28", "DEP SUPPORT COURT ORDERED", "depSupportCourtOrdered", "SET_OF_CODES", "CA7S5A", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("29", "SUPPORT PAY RECIPIENT", "supportPayRecipient", "STRING", "CA7S5A", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SUPPORT PAY STREET ADD", "supportPayStreetAdd", "STRING", "CA7S5A", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SUPPORT PAY CITY ADD", "supportPayCityAdd", "STRING", "CA7S5A", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUPPORT PAY STATE ADD", "supportPayStateAdd", "POINTER", "CA7S5A", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SUPPORT PAY ZIPCODE ADD", "supportPayZipcodeAdd", "STRING", "CA7S5A", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "THIRD PARTY CLAIM", "thirdPartyClaim", "SET_OF_CODES", "CA7S6", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("35", "PRIOR VA DISABILITY BENEFIT", "priorVaDisabilityBenefit", "SET_OF_CODES", "CA7S6", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("36", "PRIOR DISABILITY CLAIM NUMBER", "priorDisabilityClaimNumber", "NUMBER", "CA7S6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PRIOR DISABILITY VA OFFICE", "priorDisabilityVaOffice", "STRING", "CA7S6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PRIOR DISABILITY STREET ADD", "priorDisabilityStreetAdd", "STRING", "CA7S6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PRIOR DISABILITY CITY ADD", "priorDisabilityCityAdd", "STRING", "CA7S6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PRIOR DISABILITY STATE ADD", "priorDisabilityStateAdd", "POINTER", "CA7S6", "7", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "PRIOR DISABILITY ZIPCODE ADD", "priorDisabilityZipcodeAdd", "STRING", "CA7S6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.3", "PRIOR DISABILITY DESCRIPTION", "priorDisabilityDescription", "STRING", "CA7S6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.6", "PRIOR DISABILITY MONTHLY AMT", "priorDisabilityMonthlyAmt", "NUMBER", "CA7S6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PREV BEN FED RET/DISA LAW", "prevBenFedRetDisaLaw", "SET_OF_CODES", "CA7S6", "9", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("43", "PREV BEN FED CLAIM NUMBER", "prevBenFedClaimNumber", "STRING", "CA7S6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PREV BEN FED ANNUITY START DTE", "prevBenFedAnnuityStartDte", "DATE_FM", "CA7S6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PREV BEN FED PAY AMOUNT", "prevBenFedPayAmount", "NUMBER", "CA7S6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PREV BEN FED RETIREMENT SYS", "prevBenFedRetirementSys", "STRING", "CA7S6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "EMP NAME FOR CA7", "empNameForCa7", "POINTER", "CA7S7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "EMP CA7 SIGNATURE BLOCK", "empCa7SignatureBlock", "STRING", "CA7S7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "EMP CA7 DATE OF SIGNATURE", "empCa7DateOfSignature", "DATE_FM", "CA7S7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DATE OF INJURY (PAGE 2)", "dateOfInjuryPage2", "DATE_FM", "CA7S8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "BASE PAY TIME OF INCIDENT", "basePayTimeOfIncident", "NUMBER", "CA7S8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PAY RATE TIME OF INCIDENT", "payRateTimeOfIncident", "SET_OF_CODES", "CA7S8", "3", "", List.of("H:Hourly", "A:Annum"), false));
    list.add(new FileManDD.FieldSpec("53", "GRADE AT TIME OF INCIDENT", "gradeAtTimeOfIncident", "NUMBER", "CA7S8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "STEP AT TIME OF INCIDENT", "stepAtTimeOfIncident", "NUMBER", "CA7S8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ADD PAY TYPE", "addPayType", "MULTIPLE", "CA7S8A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "DATE EMPLOYEE STOPPED WORK", "dateEmployeeStoppedWork", "DATE_FM", "CA7S8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "BASE PAY WHEN STOPPED WORK", "basePayWhenStoppedWork", "NUMBER", "CA7S8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PAY RATE WHEN STOPPED WORK", "payRateWhenStoppedWork", "SET_OF_CODES", "CA7S8", "8", "", List.of("H:Hourly", "A:Annum"), false));
    list.add(new FileManDD.FieldSpec("59", "GRADE WHEN STOPPED WORK", "gradeWhenStoppedWork", "NUMBER", "CA7S8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "STEP WHEN STOPPED WORK", "stepWhenStoppedWork", "NUMBER", "CA7S8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ADD PAY WHEN WORK STOPPED", "addPayWhenWorkStopped", "MULTIPLE", "CA7S8B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "REGULAR WKLY 40 HR SCHEDULE", "regularWkly40HrSchedule", "SET_OF_CODES", "CA7S9", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("63", "REGULAR WORK SCHEDULE", "regularWorkSchedule", "STRING", "CA7S9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "LENGTH TIME IN POSITION", "lengthTimeInPosition", "SET_OF_CODES", "CA7S9", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("65", "POSITION AVAILABLE", "positionAvailable", "SET_OF_CODES", "CA7S9", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("66", "IRREGULAR WORK SCHEDULE", "irregularWorkSchedule", "MULTIPLE", "CA7S9A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "HLTH BENEFITS WHEN PAY STOPPED", "hlthBenefitsWhenPayStopped", "SET_OF_CODES", "CA7S10", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("68", "HLTH BENEFITS CODE", "hlthBenefitsCode", "STRING", "CA7S10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "BASIC LIFE INSURANCE", "basicLifeInsurance", "SET_OF_CODES", "CA7S10", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("70", "OPTIONAL LIFE INSURANCE", "optionalLifeInsurance", "SET_OF_CODES", "CA7S10", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("71", "OPT LIFE INSURANCE CLASS", "optLifeInsuranceClass", "STRING", "CA7S10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "RETIREMENT SYSTEM", "retirementSystem", "SET_OF_CODES", "CA7S10", "6", "", List.of("Y:Yes", "N:No"), false));
  }

  private static void addFields_2264_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("73", "RETIREMENT SYSTEM PLAN", "retirementSystemPlan", "SET_OF_CODES", "CA7S10", "7", "", List.of("1:CSRS", "2:FERS", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("74", "COP RECEIVED START DATE", "copReceivedStartDate", "DATE_FM", "CA7S11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "COP RECEIVED END DATE", "copReceivedEndDate", "DATE_FM", "CA7S11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "COP INTERMITTENT", "copIntermittent", "SET_OF_CODES", "CA7S11", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("77", "PAY STATUS DURING CLAIM", "payStatusDuringClaim", "MULTIPLE", "CA7S12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "EMPLOYEE RETURNED TO WORK", "employeeReturnedToWork", "SET_OF_CODES", "CA7S13", "1", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("79", "DATE EMPLOYEE RETURNED TO WORK", "dateEmployeeReturnedToWork", "DATE_FM", "CA7S13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "RETURNED TO PRE-INJURY JOB", "returnedToPreInjuryJob", "SET_OF_CODES", "CA7S13", "3", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("81", "REASON NOT RETURN TO JOB", "reasonNotReturnToJob", "STRING", "CA7S13A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "REMARKS", "remarks", "STRING", "CA7S14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "WC NAME FOR CA7", "wcNameForCa7", "POINTER", "CA7S15", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "WC CA7 ELECTRONIC SIGNATURE", "wcCa7ElectronicSignature", "STRING", "CA7S15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "WC CA7 DATE OF SIGNATURE", "wcCa7DateOfSignature", "DATE_FM", "CA7S15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "WC CA7 TITLE", "wcCa7Title", "STRING", "CA7S15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "AGENCY NAME", "agencyName", "STRING", "CA7S15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "OWCP CONTACT NAME", "owcpContactName", "STRING", "CA7S15", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("89", "OWCP CONTACT TITLE", "owcpContactTitle", "STRING", "CA7S15", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "OWCP CONTACT PHONE", "owcpContactPhone", "STRING", "CA7S15", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "OWCP CONTACT FAX", "owcpContactFax", "STRING", "CA7S15", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "OWCP CONTACT EMAIL", "owcpContactEmail", "STRING", "CA7S15", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "WEEK WORK STOPPED", "weekWorkStopped", "NUMBER", "CA7S9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "DAY OF WEEK WORK STOPPED", "dayOfWeekWorkStopped", "NUMBER", "CA7S9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "EMP VALIDATION CODE", "empValidationCode", "NUMBER", "CA7S7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "VALIDATION VERSION", "validationVersion", "NUMBER", "CA7S7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "WC VALIDATION CODE", "wcValidationCode", "NUMBER", "CA7S15", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "DATE CA7 RCVD FROM EMP", "dateCa7RcvdFromEmp", "DATE_FM", "CA7S15A", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2264() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(106);
    addFields_2264_0(list);
    addFields_2264_1(list);
    return new FileManDD.FileSchema("2264", "ASISTS COMPENSATION CLAIM (CA7)", "^OOPS(2264,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(2263.6) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double owcpChargebackCode,
      String vaStationName,
      String vaStationNumber,
      String vaRegion,
      String vaOrganization,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "2263.6",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (owcpChargebackCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(owcpChargebackCode));
      if (vaStationName != null && !vaStationName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, vaStationName);
      if (vaStationNumber != null && !vaStationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, vaStationNumber);
      if (vaRegion != null && !vaRegion.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, vaRegion);
      if (vaOrganization != null && !vaOrganization.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, vaOrganization);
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
      return new State(id, "OOPS", 523, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("oops-523-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("oops-523-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("oops-523-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public OOPS523Entity(EventSourcedEntityContext context) {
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

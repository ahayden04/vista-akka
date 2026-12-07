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
 *   Prefix: ZZLL | Name: LINDA'S SPECIAL | ^DIC(9.4) IEN: 442 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 110 total ^DD fields) | Primary File: #44 (^SC()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-zzll-442")
public class ZZLL442Entity extends EventSourcedEntity<ZZLL442Entity.State, ZZLL442Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("44:^SC(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "44";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 110;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("44", buildSchema_44());
    return Map.copyOf(map);
  }

  private static void addFields_44_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("C:CLINIC", "M:MODULE", "W:WARD", "Z:OTHER LOCATION", "N:NON-CLINIC STOP", "F:FILE AREA", "I:IMAGING", "OR:OPERATING ROOM"), true));
    list.add(new FileManDD.FieldSpec("2.1", "TYPE EXTENSION", "typeExtension", "POINTER", "0", "22", "40.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DIVISION", "division", "POINTER", "0", "15", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "MODULE", "module", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT DEVICE", "defaultDevice", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DISPOSITION ACTION", "dispositionAction", "SET_OF_CODES", "0", "10", "", List.of("0:NONE", "1:APPOINTMENT REC REQ", "2:SCHEDULING"), false));
    list.add(new FileManDD.FieldSpec("7", "VISIT LOCATION", "visitLocation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STOP CODE NUMBER", "stopCodeNumber", "POINTER", "0", "7", "40.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "PRV. YEAR STOP CODE", "prvYearStopCode", "POINTER", "OC", "1", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERVICE", "service", "SET_OF_CODES", "0", "8", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "R:REHAB MEDICINE", "N:NEUROLOGY", "0:NONE", "D:DENTAL"), true));
    list.add(new FileManDD.FieldSpec("9.1", "IS THIS A PBSP CLINIC?", "isThisAPbspClinic", "SET_OF_CODES", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "TREATING SPECIALTY", "treatingSpecialty", "POINTER", "0", "20", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "PHYSICAL LOCATION", "physicalLocation", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*OKC A", "okcA", "STRING", ".901", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*OKC B", "okcB", "STRING", ".901", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "SPECIAL AMIS STOP", "specialAmisStop", "SET_OF_CODES", "0", "12", "", List.of("10:MENTAL HYGEINE", "11:DAY TREATMENT", "12:DAY HOSPITAL", "13:DRUG DEPENDANCE", "14:ALCOHOL TREATMENT", "15:EMERGENCY UNIT", "16:EMPLOYEE HEALTH"), false));
    list.add(new FileManDD.FieldSpec("15", "CATEGORY OF VISIT", "categoryOfVisit", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DEFAULT PROVIDER", "defaultProvider", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROHIBITED TERMINAL", "prohibitedTerminal", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "E-CHECKIN ALLOWED", "eCheckinAllowed", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("21", "PRE-CHECKIN ALLOWED", "preCheckinAllowed", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("23", "AGENCY", "agency", "POINTER", "0", "23", "4.11", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ASK FOR CHECK IN/OUT TIME", "askForCheckInOutTime", "SET_OF_CODES", "0", "24", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("29", "*CLINIC SERVICES RESOURCE", "clinicServicesResource", "STRING", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "WORKLOAD VALIDATION AT CHK OUT", "workloadValidationAtChkOut", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "CLINIC GROUP (REPORTS)", "clinicGroupReports", "POINTER", "0", "31", "409.67", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "WARD LOCATION FILE POINTER", "wardLocationFilePointer", "POINTER", "42", "1", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.01", "OCCASION OF SERVICE CLINIC?", "occasionOfServiceClinic", "SET_OF_CODES", "OOS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50.02", "OOS CALLING PACKAGE", "oosCallingPackage", "POINTER", "OOS", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PATIENT FRIENDLY NAME", "patientFriendlyName", "STRING", "PA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DIRECT PATIENT SCHEDULING?", "directPatientScheduling", "SET_OF_CODES", "PA", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("62", "DISPLAY CLIN APPT TO PATIENTS?", "displayClinApptToPatients", "SET_OF_CODES", "PA", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("63", "VETERAN SELF-CANCEL?", "veteranSelfCancel", "SET_OF_CODES", "PA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "TELEPHONE", "telephone", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.1", "TELEPHONE EXTENSION", "telephoneExtension", "STRING", "99.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "EAS TRACKING NUMBER", "easTrackingNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "EAS RPC", "easRpc", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "EAS APPID", "easAppid", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ASSOCIATED LOCATION TYPES", "associatedLocationTypes", "MULTIPLE", "LOC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "PBSP ID", "pbspId", "STRING", "PBSP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "SECONDARY SUBSPECIALTY", "secondarySubspecialty", "MULTIPLE", "301", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "TERTIARY SUBSPECIALTY", "tertiarySubspecialty", "MULTIPLE", "302", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1900", "APPOINTMENT", "appointment", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "CANCEL DATE/TIME BEGIN", "cancelDateTimeBegin", "MULTIPLE", "SDCAN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1902", "FULL DAY CANCEL", "fullDayCancel", "MULTIPLE", "FULL DAY CANCEL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1906", "CHART CHECK", "chartCheck", "MULTIPLE", "C", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1910", "SPECIAL INSTRUCTIONS", "specialInstructions", "MULTIPLE", "SI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1912", "LENGTH OF APP'T", "lengthOfAppT", "NUMBER", "SL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1913", "VARIABLE APP'NTMENT LENGTH", "variableAppNtmentLength", "SET_OF_CODES", "SL", "2", "", List.of("V:YES, VARIABLE LENGTH"), false));
    list.add(new FileManDD.FieldSpec("1914", "HOUR CLINIC DISPLAY BEGINS", "hourClinicDisplayBegins", "NUMBER", "SL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1915", "HOLD SC SLOTS UNTIL # OF DAYS", "holdScSlotsUntilOfDays", "NUMBER", "SL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1916", "PRINCIPAL CLINIC", "principalClinic", "POINTER", "SL", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1917", "DISPLAY INCREMENTS PER HOUR", "displayIncrementsPerHour", "SET_OF_CODES", "SL", "6", "", List.of("1:60-MIN", "2:30-MIN", "4:15-MIN", "3:20-MIN", "6:10-MIN"), true));
    list.add(new FileManDD.FieldSpec("1918", "OVERBOOKS/DAY MAXIMUM", "overbooksDayMaximum", "NUMBER", "SL", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1918.5", "SCHEDULE ON HOLIDAYS?", "scheduleOnHolidays", "SET_OF_CODES", "SL", "8", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("1919", "COPIES", "copies", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920", "AVAILABILITY", "availability", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1920.9", "AVAILABILITY FLAG", "availabilityFlag", "DATE_FM", "STT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921", "PATTERN", "pattern", "MULTIPLE", "ST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1921.5", "SPECIAL PATTERN", "specialPattern", "MULTIPLE", "OST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1922", "SUNDAY TEMPLATE", "sundayTemplate", "MULTIPLE", "T0", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1923", "MONDAY TEMPLATE", "mondayTemplate", "MULTIPLE", "T1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1924", "TUESDAY TEMPLATE", "tuesdayTemplate", "MULTIPLE", "T2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1925", "WEDNESDAY TEMPLATE", "wednesdayTemplate", "MULTIPLE", "T3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1926", "THURSDAY TEMPLATE", "thursdayTemplate", "MULTIPLE", "T4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1927", "FRIDAY TEMPLATE", "fridayTemplate", "MULTIPLE", "T5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1928", "SATURDAY TEMPLATE", "saturdayTemplate", "MULTIPLE", "T6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2000", "REQUIRE X-RAY FILMS?", "requireXRayFilms", "SET_OF_CODES", "RAD", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2000.5", "REQUIRE ACTION PROFILES?", "requireActionProfiles", "SET_OF_CODES", "PS", "1", "", List.of("0:YES", "1:NO"), true));
    list.add(new FileManDD.FieldSpec("2001", "ALLOWABLE CONSECUTIVE NO-SHOWS", "allowableConsecutiveNoShows", "NUMBER", "SDP", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "MAX # DAYS FOR FUTURE BOOKING", "maxDaysForFutureBooking", "NUMBER", "SDP", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "START TIME FOR AUTO REBOOK", "startTimeForAutoRebook", "NUMBER", "SDP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2004", "COLLATERAL VISITS? (Y OR N)", "collateralVisitsYOrN", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2005", "MAX # DAYS FOR AUTO-REBOOK", "maxDaysForAutoRebook", "NUMBER", "SDP", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2006", "*RECORD TRACKING COMMUNICATION", "recordTrackingCommunication", "SET_OF_CODES", "R", "1", "", List.of("M:MESSAGE", "N:NOTICE"), false));
    list.add(new FileManDD.FieldSpec("2007", "*COMMUNICATION FORMAT", "communicationFormat", "STRING", "R", "2", "", List.of(), false));
  }

  private static void addFields_44_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2008", "*RECORD REQUEST DEVICE", "recordRequestDevice", "STRING", "R", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "*RT AT HOME RETREIVER", "rtAtHomeRetreiver", "POINTER", "R", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2010", "*RT NOT AT HOME RETREIVER", "rtNotAtHomeRetreiver", "POINTER", "R", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("2011", "*RECORD REQUEST PRIORITY", "recordRequestPriority", "NUMBER", "DT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2012", "*RECORD APPOINTMENT STATUS", "recordAppointmentStatus", "SET_OF_CODES", "DT", "2", "", List.of("1:ASK APPOINTMENT DATE", "0:DON'T ASK APPOINTMENT DATE"), false));
    list.add(new FileManDD.FieldSpec("2500", "PROHIBIT ACCESS TO CLINIC?", "prohibitAccessToClinic", "SET_OF_CODES", "SDPROT", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2501", "PRIVILEGED USER", "privilegedUser", "MULTIPLE", "SDPRIV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2502", "NON-COUNT CLINIC? (Y OR N)", "nonCountClinicYOrN", "SET_OF_CODES", "0", "17", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("2502.5", "INCLUDE ON FILE ROOM LISTS?", "includeOnFileRoomLists", "SET_OF_CODES", "0", "21", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("2503", "CREDIT STOP CODE", "creditStopCode", "POINTER", "0", "18", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2503.1", "PRV. YEAR CREDIT STOP CODE", "prvYearCreditStopCode", "POINTER", "OC", "2", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("2504", "CLINIC MEETS AT THIS FACILITY?", "clinicMeetsAtThisFacility", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2505", "INACTIVATE DATE", "inactivateDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2506", "REACTIVATE DATE", "reactivateDate", "DATE_FM", "I", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2507", "DEFAULT APPOINTMENT TYPE", "defaultAppointmentType", "POINTER", "AT", "1", "409.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2508", "NO SHOW LETTER", "noShowLetter", "POINTER", "LTR", "1", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2509", "PRE-APPOINTMENT LETTER", "preAppointmentLetter", "POINTER", "LTR", "2", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2510", "CLINIC CANCELLATION LETTER", "clinicCancellationLetter", "POINTER", "LTR", "3", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2511", "APPT. CANCELLATION LETTER", "apptCancellationLetter", "POINTER", "LTR", "4", "407.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("2600", "PROVIDER", "provider", "MULTIPLE", "PR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2700", "DIAGNOSIS", "diagnosis", "MULTIPLE", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2800", "TEAM POSITIONS", "teamPositions", "MULTIPLE", "PCMM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2801", "DEFAULT TO PC PRACTITIONER?", "defaultToPcPractitioner", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2802", "ADMINISTER INPATIENT MEDS?", "administerInpatientMeds", "SET_OF_CODES", "0", "25", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2900", "CLINIC HASH", "clinicHash", "STRING", "HASH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2901", "CLINIC HASH DATE/TIME", "clinicHashDateTime", "DATE_FM", "HASH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22900", "AUTOFINISH RX SITE", "autofinishRxSite", "POINTER", "AFRXSITE", "1", "59", List.of(), false));
    list.add(new FileManDD.FieldSpec("22901", "AUTOFINISH CLINIC PRINTER", "autofinishClinicPrinter", "POINTER", "AFRXCLINPRNT", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("648009", "EXCLUDE ON INELIGIBLE SCREEN?", "excludeOnIneligibleScreen", "SET_OF_CODES", "648009", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("999999", "ON MUMPS TALK SYSTEM?", "onMumpsTalkSystem", "SET_OF_CODES", "0", "30", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_44() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(110);
    addFields_44_0(list);
    addFields_44_1(list);
    return new FileManDD.FileSchema("44", "HOSPITAL LOCATION", "^SC(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(44) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbreviation,
      String type,
      String institution,
      String module,
      String visitLocation,
      String stopCodeNumber,
      String service,
      String categoryOfVisit,
      String dispositionAction,
      String physicalLocation,
      String specialAmisStop,
      String defaultProvider,
      Double copies,
      String division,
      String collateralVisitsYOrN,
      String nonCountClinicYOrN,
      String creditStopCode,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "44",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, type);
      if (institution != null && !institution.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, institution);
      if (module != null && !module.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, module);
      if (visitLocation != null && !visitLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, visitLocation);
      if (stopCodeNumber != null && !stopCodeNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, stopCodeNumber);
      if (service != null && !service.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, service);
      if (categoryOfVisit != null && !categoryOfVisit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, categoryOfVisit);
      if (dispositionAction != null && !dispositionAction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, dispositionAction);
      if (physicalLocation != null && !physicalLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, physicalLocation);
      if (specialAmisStop != null && !specialAmisStop.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, specialAmisStop);
      if (defaultProvider != null && !defaultProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, defaultProvider);
      if (copies != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, String.valueOf(copies));
      if (division != null && !division.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, division);
      if (collateralVisitsYOrN != null && !collateralVisitsYOrN.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, collateralVisitsYOrN);
      if (nonCountClinicYOrN != null && !nonCountClinicYOrN.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, nonCountClinicYOrN);
      if (creditStopCode != null && !creditStopCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, creditStopCode);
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
      return new State(id, "ZZLL", 442, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("zzll-442-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("zzll-442-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("zzll-442-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ZZLL442Entity(EventSourcedEntityContext context) {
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

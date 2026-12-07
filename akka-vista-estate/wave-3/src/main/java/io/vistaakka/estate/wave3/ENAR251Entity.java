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
 *   Prefix: ENAR | Name: ENGINEERING ARCHIVING | ^DIC(9.4) IEN: 251 | Wave: 3
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 112 total ^DD fields) | Primary File: #6910.9 (^ENG(6910.9,)
 *   Mapped RPCs: 0 | MUMPS Routines: 28
 */
@Component(id = "vista-enar-251")
public class ENAR251Entity extends EventSourcedEntity<ENAR251Entity.State, ENAR251Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6910.9:^ENG(6910.9,", "6919:^ENG(6919,", "6919.1:^ENAR(6919.1,", "6919.2:^ENAR(6919.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6910.9";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 112;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6910.9", buildSchema_6910_9());
    map.put("6919", buildSchema_6919());
    map.put("6919.1", buildSchema_6919_1());
    map.put("6919.2", buildSchema_6919_2());
    return Map.copyOf(map);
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

  private static void addFields_6919_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARCHIVE I.D.", "archiveID", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECORDS TYPE", "recordsType", "SET_OF_CODES", "1", "1", "", List.of("1:ENG. WORK ORDERS", "2:2162 ACCIDENT REPORTS", "3:EQUIPMENT INVENTORY", "4:PROJECTS", "5:CONTROL POINT TRANSACTIOONS"), true));
    list.add(new FileManDD.FieldSpec("2", "RECORDS START DATE", "recordsStartDate", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RECORDS STOP DATE", "recordsStopDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPT. SEARCH PARAMS.", "optSearchParams", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NO. RECORDS SAVED", "noRecordsSaved", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PHYS. LOCATION", "physLocation", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TAPE DESCRIPTION", "tapeDescription", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILE TYPE VERSION", "fileTypeVersion", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ACTIVITY LOG", "activityLog", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "EQUIPMENT INV. ENTRY #", "equipmentInvEntry", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6919() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_6919_0(list);
    return new FileManDD.FileSchema("6919", "ENG ARCHIVE LOG", "^ENG(6919,", List.copyOf(list));
  }

  private static void addFields_6919_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "WORK ORDER #", "workOrder", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REQUEST DATE", "requestDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REQUEST MODE", "requestMode", "SET_OF_CODES", "1", "2", "", List.of("P:PHONE", "W:WRITTEN", "D:DELIVERED", "V:VERBAL"), false));
    list.add(new FileManDD.FieldSpec("3", "WORK LOCATION", "workLocation", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ROOM/BED", "roomBed", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEVICE/WORK DESCRIPTION", "deviceWorkDescription", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUESTING PERSON", "requestingPerson", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PHONE", "phone", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REQUESTING DEPARTMENT", "requestingDepartment", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ACTIVITY CODE", "activityCode", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RESPONSIBLE EMPLOYEE", "responsibleEmployee", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRIORITY", "priority", "SET_OF_CODES", "1", "11", "", List.of("E:EMERGEMCY", "H:HIGH", "A:AVERAGE", "L:LOW", "M:MODIFICATION"), false));
    list.add(new FileManDD.FieldSpec("12", "DATE ASSIGNED", "dateAssigned", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PMI NUMBER", "pmiNumber", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DEVICE NAME", "deviceName", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DEVICE MANUFACTURER", "deviceManufacturer", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "MODEL", "model", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SERIAL NUMBER", "serialNumber", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LOCAL IDENTIFIER", "localIdentifier", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "EMPLOYEES ASSIGNED", "employeesAssigned", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "WORK ACTION", "workAction", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "WORK CENTER CODE", "workCenterCode", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PARTS ORDERED ACCT. #", "partsOrderedAcct", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "TOTAL HOURS", "totalHours", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "TOTAL MATERIAL COST", "totalMaterialCost", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "TOTAL LABOR COST", "totalLaborCost", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TOTAL VENDOR COST", "totalVendorCost", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "DATE COMPLETE", "dateComplete", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "COMMENTS", "comments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6919_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(29);
    addFields_6919_1_0(list);
    return new FileManDD.FileSchema("6919.1", "WO ARCHIVE", "^ENAR(6919.1,", List.copyOf(list));
  }

  private static void addFields_6919_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCAL ENGINEERING #", "localEngineering", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CASE NUMBER", "caseNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REPORT TYPE", "reportType", "SET_OF_CODES", "0", "3", "", List.of("I:INITIAL", "S:SUPPLEMENTAL", "C:CORRECTED"), false));
    list.add(new FileManDD.FieldSpec("3", "RESULT", "result", "SET_OF_CODES", "0", "4", "", List.of("P:PROPERTY ONLY", "I:INJURY or ILLNESS", "B:BOTH"), false));
    list.add(new FileManDD.FieldSpec("4", "ACCIDENT CLASS", "accidentClass", "SET_OF_CODES", "0", "5", "", List.of("A:MOTOR VEHICLE", "B:LABORATORY", "C:OFFICE", "G:ASSEMBLY", "J:PATIENT CARE", "L:STORAGE", "M:GROUNDS", "N:DIETETICS", "Z:OTHER"), false));
    list.add(new FileManDD.FieldSpec("5", "OCCURRENCE DATE", "occurrenceDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "OCCURRENCE TIME", "occurrenceTime", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SITE", "site", "SET_OF_CODES", "0", "8", "", List.of("A:ON REPORTING ACTIVITY PROPERTY", "B:OFF REPORTING ACTIVITY PROPERTY"), false));
    list.add(new FileManDD.FieldSpec("7.5", "SPECIFIC LOCATION", "specificLocation", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TORT CLAIM", "tortClaim", "SET_OF_CODES", "0", "10", "", List.of("Y:YES, IS POSSIBLE", "N:NO, NOT POSSIBLE"), false));
    list.add(new FileManDD.FieldSpec("9", "LAST NAME OF INVOLVED", "lastNameOfInvolved", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FIRST/MIDDLE INITIALS", "firstMiddleInitials", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SSN", "ssn", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SEX", "sex", "SET_OF_CODES", "1", "4", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("13", "PERSONNEL STATUS", "personnelStatus", "SET_OF_CODES", "1", "5", "", List.of("A:EMPLOYEE", "B:VOLUNTEER", "C:CONTRACTOR", "D:INPATIENT", "E:OUTPATIENT", "F:STUDENT", "G:VISITOR", "Z:PERSON N.E.C."), false));
    list.add(new FileManDD.FieldSpec("14", "AGE", "age", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PAY PLAN", "payPlan", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "OCCUPATIONAL CODE", "occupationalCode", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "GRADE", "grade", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "HOME ADDRESS", "homeAddress", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "HOME PHONE #", "homePhone", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "WORK PHONE #", "workPhone", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CA1/CA2", "ca1Ca2", "SET_OF_CODES", "3", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "TIME ON DUTY", "timeOnDuty", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DUTY STATUS", "dutyStatus", "SET_OF_CODES", "3", "5", "", List.of("A:FULL TIME EMPL ON DUTY", "B:TEMP EMPLOYEE ON DUTY", "C:PART TIME EMPL ON DUTY", "D:NON-PAID EMPL ON DUTY", "Z:STATUS N.E.C."), false));
    list.add(new FileManDD.FieldSpec("24", "ACCIDENT ACTIVITY", "accidentActivity", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SERVICE/DIVISION #", "serviceDivision", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.1", "SERVICE/DIV. NAME", "serviceDivName", "STRING", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SEVERITY OF INJURY", "severityOfInjury", "SET_OF_CODES", "4", "1", "", List.of("1:NO TREATMENT REQUIRED", "2:FIRST AID ONLY", "3:MEDICAL TREATMENT ONLY", "4:DIAGNOSIS OF ILLNESS", "5:DISABLING", "8:FATALITY"), false));
    list.add(new FileManDD.FieldSpec("27", "CULMINATION", "culmination", "SET_OF_CODES", "4", "2", "", List.of("1:NO RESTRICTION", "2:RESTRICTED", "4:PERMANENT TRANSFER", "5:TERMINATED"), false));
    list.add(new FileManDD.FieldSpec("28", "RESTRICTED WORK DAYS", "restrictedWorkDays", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LOST WORK DAYS", "lostWorkDays", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INJURY/ILLNESS NATURE", "injuryIllnessNature", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "BODY PART AFFECTED", "bodyPartAffected", "SET_OF_CODES", "4", "6", "", List.of("01:HEAD", "16:CHEAS OR ABDOMEN", "45:BACK", "46:SHOULDER, ARM, HAND", "61:HIP, LEG, FOOT"), false));
    list.add(new FileManDD.FieldSpec("32", "CAUSE OF INJURY", "causeOfInjury", "SET_OF_CODES", "4", "7", "", List.of("A:STRUCK AGAINST", "B:STRUCK BY", "D:SLIP,TRIP,FALL", "F:CAUGHT IN, UNDER OR BETWEEN", "I:ILLNESS", "J:OVER EXERTION", "K:ELECTRIC CURRENT", "L:EXTREME TEMPERATURE", "M:CHEMICALS", "O:RADIATION", "T:ASSULT", "X:CAUSE N.E.C."), false));
    list.add(new FileManDD.FieldSpec("32.5", "NEEDLE STICK?", "needleStick", "SET_OF_CODES", "4", "8", "", List.of("Y:YES, INJURY INVOLVED A NEEDLE", "N:NO, INJURY DIDN'T INVOLVE NEEDLE"), false));
    list.add(new FileManDD.FieldSpec("33", "PROPERTY OWNERSHIP", "propertyOwnership", "SET_OF_CODES", "5", "1", "", List.of("A:VETERANS ADMINISTRATION", "C:OTHER FEDERAL AGENCY", "H:PRIVATE", "L:OWNERSHIP N.E.C."), false));
    list.add(new FileManDD.FieldSpec("34", "AMOUNT OF DAMAGE", "amountOfDamage", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PROPERTY DAMAGED", "propertyDamaged", "SET_OF_CODES", "5", "3", "", List.of("AA:MOTOR VEHICLE", "AG:OTHER VEHICLE", "EA:BLDG./STRUCTURE", "FA:EQUIPMENT", "GA:SUPPLIES", "IA:FURNITURE", "JA:RECORDS", "KA:TREES/GRASS/PLANTS", "BA:BEDDING/CLOTHES", "CA:INTERIOR FINISH", "HA:TRASH/RUBBISH", "ZA:PROPERTY N.E.C."), false));
    list.add(new FileManDD.FieldSpec("36", "YEAR MANUFACTURED", "yearManufactured", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "WEATHER FACTOR", "weatherFactor", "SET_OF_CODES", "6", "1", "", List.of("A:SNOW/ICE", "B:DUST STORM", "C:LIGHTNING", "D:HIGH TEMPERATURE", "E:LOW TEMPERATURE", "F:HUMIDITY", "H:FOG", "J:RAIN", "N:WIND STORM", "P:WEATHER N.E.C.", "Z:WEATHER NOT A FACTOR"), false));
    list.add(new FileManDD.FieldSpec("38", "SOURCE OF ACCIDENT", "sourceOfAccident", "SET_OF_CODES", "6", "2", "", List.of("01AA:UNPOWERED EQUIP/FURNISHINGS/SUPPLIES", "11AA:POWERED EQUIP/APPLIANCES/MACHINES", "33AA:BLDG MATERIAL, FEATURE OR CONDITION", "44AA:TOXIC SUBSTANCE/RADIATION EXPOSURE", "77AA:VEHICLE", "81AA:PERSON", "82ZZ:SOURCE N.E.C."), false));
    list.add(new FileManDD.FieldSpec("39", "CAUSE OF ACCIDENT", "causeOfAccident", "SET_OF_CODES", "6", "3", "", List.of("AA:EQUIPMENT OR ENVIRONMENT", "BA:PERSON", "CA:NATURE", "FA:CAUSE UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("40", "ADDITIONAL CAUSE", "additionalCause", "SET_OF_CODES", "6", "4", "", List.of("AA:EQUIPMENT OR ENVIRONMENT", "BA:PERSON", "CA:NATURE", "ZZ:NO ADDITIONAL CAUSE"), false));
    list.add(new FileManDD.FieldSpec("41", "FIRE-FORM OF IGNITION", "fireFormOfIgnition", "SET_OF_CODES", "6", "5", "", List.of("21:ELECTRICAL ARC", "31:SMOKING MATERIAL (CIGARETTES,ETC)", "61:SOURCE N.E.C.", "71:SOURCE UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("42", "FIRE..MATERIAL BURNED", "fireMaterialBurned", "SET_OF_CODES", "6", "6", "", List.of("11:GAS", "21:LIQUID", "31:SOLID", "41:LIQUID & GAS", "71:SOLID & GAS", "81:SOLID & LIQUID"), false));
    list.add(new FileManDD.FieldSpec("43", "FIRE..MATERIAL FORM", "fireMaterialForm", "SET_OF_CODES", "6", "7", "", List.of("GZ:ALL FIRES"), false));
    list.add(new FileManDD.FieldSpec("44", "BEST PREVENTATIVE", "bestPreventative", "SET_OF_CODES", "6", "8", "", List.of("A:TRAINING", "B:MORE STAFF", "C:MOTIVATION", "D:BETTER EQUIPMENT/MATERIAL", "E:BETTER PLANNING & COORDINATION", "F:IMPROVED WRITTEN PROCEEDURES", "G:MORE FUNDS FOR HAZARD ELIMINATION", "H:PERSONNEL ACTION", "I:PREVENTATIVE N.E.C.", "Z:NONE"), false));
    list.add(new FileManDD.FieldSpec("45", "CORRECTIVE ACTION", "correctiveAction", "SET_OF_CODES", "6", "9", "", List.of("A:TAKEN", "B:REQUIRED & ANTICIPATED", "C:REQUESTED", "D:NONE"), false));
    list.add(new FileManDD.FieldSpec("46", "ACCIDENT NARRATIVE", "accidentNarrative", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "WITNESSES", "witnesses", "STRING", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "CORRECTIVE NARRATION", "correctiveNarration", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "INITATOR NAME", "initatorName", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "INITIATOR TITLE", "initiatorTitle", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "INITIATOR DATE SIGNED", "initiatorDateSigned", "DATE_FM", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "INITIATOR PHONE #", "initiatorPhone", "STRING", "9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "REVIEW AUTHORITY NAME", "reviewAuthorityName", "STRING", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "REVIEW AUTHORITY TITLE", "reviewAuthorityTitle", "STRING", "9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "REVIEW AUTHORITY DATE", "reviewAuthorityDate", "DATE_FM", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "REVIEW AUTHORITY PHONE", "reviewAuthorityPhone", "STRING", "9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "EVALUATION OF REPORT", "evaluationOfReport", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57.5", "REPORT STATUS", "reportStatus", "SET_OF_CODES", "9", "9", "", List.of("Y:YES, 2162 REPORT COMPLETED", "N:NO 2162 REPORT NOT COMPLETED"), false));
  }

  private static FileManDD.FileSchema buildSchema_6919_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(62);
    addFields_6919_2_0(list);
    return new FileManDD.FileSchema("6919.2", "2162 ACCIDENT ARCHIVE", "^ENAR(6919.2,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6910.9) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double maxline,
      String previous,
      String security,
      String rightlinked,
      Double ddNumber,
      String description,
      Double fileLevel,
      Double highestNumberUsed,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6910.9",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (maxline != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(maxline));
      if (previous != null && !previous.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, previous);
      if (security != null && !security.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, security);
      if (rightlinked != null && !rightlinked.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, rightlinked);
      if (ddNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(ddNumber));
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, description);
      if (fileLevel != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(fileLevel));
      if (highestNumberUsed != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(highestNumberUsed));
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
      return new State(id, "ENAR", 251, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enar-251-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enar-251-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enar-251-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENAR251Entity(EventSourcedEntityContext context) {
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

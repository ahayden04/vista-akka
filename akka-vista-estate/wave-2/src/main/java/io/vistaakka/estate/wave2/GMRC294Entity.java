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
 *   Prefix: GMRC | Name: CONSULT/REQUEST TRACKING | ^DIC(9.4) IEN: 294 | Wave: 2
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 104 total ^DD fields) | Primary File: #123 (^GMR(123,)
 *   Mapped RPCs: 3 | MUMPS Routines: 227
 */
@Component(id = "vista-gmrc-294")
public class GMRC294Entity extends EventSourcedEntity<GMRC294Entity.State, GMRC294Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("123:^GMR(123,", "123.1:^GMR(123.1,", "123.5:^GMR(123.5,");
  public static final List<String> MAPPED_RPCS = List.of("GMRC LIST CONSULT REQUESTS", "GMRCSTLM SERVICE AND STATUS", "GMRCSTU COMPLETION STATISTICS");
  public static final String PRIMARY_FILE_NUM = "123";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 104;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("123", buildSchema_123());
    map.put("123.1", buildSchema_123_1());
    map.put("123.5", buildSchema_123_5());
    return Map.copyOf(map);
  }

  private static void addFields_123_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FILE ENTRY DATE", "fileEntryDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "OE/RR FILE NUMBER", "oeRrFileNumber", "POINTER", "0", "3", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT LOCATION", "patientLocation", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ORDERING FACILITY", "orderingFacility", "POINTER", "0", "21", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "REMOTE CONSULT FILE ENTRY", "remoteConsultFileEntry", "STRING", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ROUTING FACILITY", "routingFacility", "POINTER", "0", "23", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DISPLAY TEXT OF ITEM ORDERED", "displayTextOfItemOrdered", "STRING", "1.11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "IFC ROLE", "ifcRole", "SET_OF_CODES", "12", "5", "", List.of("P:PLACER", "F:FILLER"), false));
    list.add(new FileManDD.FieldSpec(".126", "REMOTE ORDERING PROVIDER", "remoteOrderingProvider", "STRING", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "IFC REMOTE SERVICE NAME", "ifcRemoteServiceName", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".132", "REMOTE REQUESTOR PHONE", "remoteRequestorPhone", "STRING", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".133", "REMOTE REQUESTOR DIG PAGER", "remoteRequestorDigPager", "STRING", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TO SERVICE", "toService", "POINTER", "0", "5", "123.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "CLINICAL PROCEDURE", "clinicalProcedure", "POINTER", "1", "1", "702.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FROM", "from", "POINTER", "0", "6", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE OF REQUEST", "dateOfRequest", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROCEDURE/REQUEST TYPE", "procedureRequestType", "POINTER", "0", "8", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "URGENCY", "urgency", "POINTER", "0", "9", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PLACE OF CONSULTATION", "placeOfConsultation", "POINTER", "0", "10", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ATTENTION", "attention", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CPRS STATUS", "cprsStatus", "POINTER", "0", "12", "100.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST ACTION TAKEN", "lastActionTaken", "POINTER", "0", "13", "123.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SENDING PROVIDER", "sendingProvider", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RESULT", "result", "POINTER", "0", "15", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MODE OF ENTRY", "modeOfEntry", "SET_OF_CODES", "0", "16", "", List.of("1:SERVICE FORCED ENTRY"), false));
    list.add(new FileManDD.FieldSpec("13", "REQUEST TYPE", "requestType", "SET_OF_CODES", "0", "17", "", List.of("C:Consult", "P:Procedure"), true));
    list.add(new FileManDD.FieldSpec("14", "SERVICE RENDERED AS IN OR OUT", "serviceRenderedAsInOrOut", "SET_OF_CODES", "0", "18", "", List.of("I:inpatient", "O:outpatient"), false));
    list.add(new FileManDD.FieldSpec("15", "SIGNIFICANT FINDINGS", "significantFindings", "SET_OF_CODES", "0", "19", "", List.of("Y:yes", "N:no", "U:unknown"), false));
    list.add(new FileManDD.FieldSpec("16", "TIU RESULT NARRATIVE", "tiuResultNarrative", "POINTER", "0", "20", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CLINICALLY INDICATED DATE", "clinicallyIndicatedDate", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "REASON FOR REQUEST", "reasonForRequest", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PROVISIONAL DIAGNOSIS", "provisionalDiagnosis", "STRING", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "PROVISIONAL DIAGNOSIS CODE", "provisionalDiagnosisCode", "STRING", "30.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "PROVISIONAL DIAGNOSIS DATE", "provisionalDiagnosisDate", "DATE_FM", "30.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.3", "PROVISIONAL DIAGNOSIS SYSTEM", "provisionalDiagnosisSystem", "STRING", "30.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REQUEST PROCESSING ACTIVITY", "requestProcessingActivity", "MULTIPLE", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ASSOCIATED RESULTS", "associatedResults", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REMOTE RESULTS", "remoteResults", "MULTIPLE", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "ADMINISTRATIVE", "administrative", "SET_OF_CODES", "70", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "UNIQUE CONSULT ID ", "uniqueConsultId", "STRING", "UCID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DIVISION ID OF ENTERING PERSON", "divisionIdOfEnteringPerson", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "DECISION SUPPORT TOOL ID", "decisionSupportToolId", "STRING", "75", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "Patient Account Number", "patientAccountNumber", "STRING", "CERNER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507", "Cerner Ordering Provider", "cernerOrderingProvider", "STRING", "CERNER1", "E1,255", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "Cerner Placer Field 2", "cernerPlacerField2", "STRING", "CERNER2", "E1,255", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("511", "OPT IN FOR FINAL STATUS", "optInForFinalStatus", "STRING", "CERNER", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "PERFORMED DATE/TIME", "performedDateTime", "STRING", "CERNER", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_123() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_123_0(list);
    return new FileManDD.FileSchema("123", "REQUEST/CONSULTATION", "^GMR(123,", List.copyOf(list));
  }

  private static void addFields_123_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ACTION TYPE", "actionType", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RELATED OE/RR STATUS", "relatedOeRrStatus", "POINTER", "0", "2", "100.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLED MESSAGE", "disabledMessage", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HL7 CONTROL CODE FROM CONSULTS", "hl7ControlCodeFromConsults", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HL7 CONTROL CODE FROM CPRS", "hl7ControlCodeFromCprs", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HL7 TABLE 38 ORDER STATUS", "hl7Table38OrderStatus", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ACTION PRINT NAME", "actionPrintName", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_123_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_123_1_0(list);
    return new FileManDD.FileSchema("123.1", "REQUEST ACTION TYPES", "^GMR(123.1,", List.copyOf(list));
  }

  private static void addFields_123_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE NAME", "serviceName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "UNRESTRICTED ACCESS", "unrestrictedAccess", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "PROCESS PARENTS FOR UPDATES", "processParentsForUpdates", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "PROCESS PARENTS FOR NOTIFS", "processParentsForNotifs", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "PROVISIONAL DX PROMPT", "provisionalDxPrompt", "SET_OF_CODES", "1", "1", "", List.of("O:OPTIONAL", "R:REQUIRE", "S:SUPPRESS"), false));
    list.add(new FileManDD.FieldSpec("1.02", "PROVISIONAL DX INPUT", "provisionalDxInput", "SET_OF_CODES", "1", "2", "", List.of("F:FREE TEXT", "L:LEXICON"), false));
    list.add(new FileManDD.FieldSpec("1.03", "RESTRICT DEFAULT REASON EDIT", "restrictDefaultReasonEdit", "SET_OF_CODES", "1", "3", "", List.of("0:UNRESTRICTED", "1:ASK ON EDIT ONLY", "2:NO EDITING"), false));
    list.add(new FileManDD.FieldSpec("1.04", "NOTIFY SERVICE ON DC", "notifyServiceOnDc", "SET_OF_CODES", "1", "4", "", List.of("0:ALWAYS", "1:REQUESTOR ACTION", "2:NEVER"), false));
    list.add(new FileManDD.FieldSpec("1.05", "REPRINT 513 ON DC", "reprint513OnDc", "SET_OF_CODES", "1", "5", "", List.of("0:ALWAYS", "1:REQUESTOR ACTION", "2:NEVER"), false));
    list.add(new FileManDD.FieldSpec("1.06", "RESULT MGMT USER CLASS", "resultMgmtUserClass", "POINTER", "1", "6", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRINT NAME", "printName", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE USAGE", "serviceUsage", "SET_OF_CODES", "0", "2", "", List.of("1:GROUPER ONLY", "2:TRACKING ONLY", "9:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLE MESSAGE", "disableMessage", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUB-SERVICE", "subService", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INTERNAL NAME", "internalName", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROCEDURE TYPE", "procedureType", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.01", "OE/RR DISPLAY GROUP", "oeRrDisplayGroup", "POINTER", "123", "1", "100.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.011", "SERVICE UPDATE OPTION", "serviceUpdateOption", "POINTER", "123", "10", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.02", "PROTOCOL MENU OF REQUEST ITEMS", "protocolMenuOfRequestItems", "POINTER", "123", "2", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.03", "PROTOCOL ACTION MENU BY USERS", "protocolActionMenuByUsers", "POINTER", "123", "3", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.04", "PROTOCOL ACTION MENU BY OPTION", "protocolActionMenuByOption", "POINTER", "123", "4", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.06", "RELATED TREATING SPECIALTY", "relatedTreatingSpecialty", "POINTER", "123", "6", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.07", "RELATED SERVICE/SECTION", "relatedServiceSection", "POINTER", "123", "7", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.08", "SERVICE INDIVIDUAL TO NOTIFY", "serviceIndividualToNotify", "POINTER", "123", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.09", "SERVICE PRINTER", "servicePrinter", "POINTER", "123", "9", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.1", "SERVICE TEAM(S) TO NOTIFY", "serviceTeamSToNotify", "MULTIPLE", "123.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.2", "NOTIFICATION BY PT LOCATION", "notificationByPtLocation", "MULTIPLE", "123.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.3", "UPDATE USERS W/O NOTIFICATIONS", "updateUsersWONotifications", "MULTIPLE", "123.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.31", "UPDATE TEAMS W/O NOTIFICATIONS", "updateTeamsWONotifications", "MULTIPLE", "123.31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.33", "ADMINISTRATIVE UPDATE USERS", "administrativeUpdateUsers", "MULTIPLE", "123.33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.34", "ADMINISTRATIVE UPDATE TEAMS", "administrativeUpdateTeams", "MULTIPLE", "123.34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.35", "UPDATE USER CLASSES W/O NOTIFS", "updateUserClassesWONotifs", "MULTIPLE", "123.35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.4", "RELATED HOSPITAL LOCATION", "relatedHospitalLocation", "MULTIPLE", "123.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.5", "SPECIAL UPDATES INDIVIDUAL", "specialUpdatesIndividual", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DEFAULT REASON FOR REQUEST", "defaultReasonForRequest", "WORD_PROCESSING", "124", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PREREQUISITE", "prerequisite", "WORD_PROCESSING", "125", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "PROSTHETICS SERVICE", "prostheticsService", "SET_OF_CODES", "INT", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("132", "IFC ROUTING SITE", "ifcRoutingSite", "POINTER", "IFC", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "IFC REMOTE NAME", "ifcRemoteName", "STRING", "IFC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "IFC SENDING FACILITY", "ifcSendingFacility", "MULTIPLE", "IFCS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "IFC COORDINATOR", "ifcCoordinator", "POINTER", "IFC", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "ADMINISTRATIVE", "administrative", "SET_OF_CODES", "30", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("688", "ASSOCIATED STOP CODE", "associatedStopCode", "MULTIPLE", "688", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("689", "SECONDARY PRINTER", "secondaryPrinter", "POINTER", "3", "1", "3.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_123_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_123_5_0(list);
    return new FileManDD.FileSchema("123.5", "REQUEST SERVICES", "^GMR(123.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(123) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String fileEntryDate,
      String patientName,
      String oeRrFileNumber,
      String patientLocation,
      String toService,
      String from,
      String dateOfRequest,
      String procedureRequestType,
      String urgency,
      String placeOfConsultation,
      String attention,
      String cprsStatus,
      String lastActionTaken,
      String sendingProvider,
      String result,
      String modeOfEntry,
      String requestType,
      String serviceRenderedAsInOrOut,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "123",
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fileEntryDate != null && !fileEntryDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, fileEntryDate);
      if (patientName != null && !patientName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patientName);
      if (oeRrFileNumber != null && !oeRrFileNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, oeRrFileNumber);
      if (patientLocation != null && !patientLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, patientLocation);
      if (toService != null && !toService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, toService);
      if (from != null && !from.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, from);
      if (dateOfRequest != null && !dateOfRequest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dateOfRequest);
      if (procedureRequestType != null && !procedureRequestType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, procedureRequestType);
      if (urgency != null && !urgency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, urgency);
      if (placeOfConsultation != null && !placeOfConsultation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, placeOfConsultation);
      if (attention != null && !attention.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, attention);
      if (cprsStatus != null && !cprsStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, cprsStatus);
      if (lastActionTaken != null && !lastActionTaken.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, lastActionTaken);
      if (sendingProvider != null && !sendingProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, sendingProvider);
      if (result != null && !result.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, result);
      if (modeOfEntry != null && !modeOfEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, modeOfEntry);
      if (requestType != null && !requestType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, requestType);
      if (serviceRenderedAsInOrOut != null && !serviceRenderedAsInOrOut.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, serviceRenderedAsInOrOut);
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
      return new State(id, "GMRC", 294, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmrc-294-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmrc-294-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmrc-294-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMRC294Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: DGYS | Name: DGYS - FOR PATCH DG*5.3*54 | ^DIC(9.4) IEN: 425 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 83 total ^DD fields) | Primary File: #405 (^DGPM()
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-dgys-425")
public class DGYS425Entity extends EventSourcedEntity<DGYS425Entity.State, DGYS425Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("405:^DGPM(", "42:^DIC(42,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "405";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 83;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("405", buildSchema_405());
    map.put("42", buildSchema_42());
    return Map.copyOf(map);
  }

  private static void addFields_405_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRANSACTION", "transaction", "POINTER", "0", "2", "405.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "0", "4", "405.1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "TRANSFER FACILITY", "transferFacility", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "WARD LOCATION", "wardLocation", "POINTER", "0", "6", "42", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ROOM-BED", "roomBed", "POINTER", "0", "7", "405.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PRIMARY PHYSICIAN", "primaryPhysician", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "FACILITY TREATING SPECIALTY", "facilityTreatingSpecialty", "POINTER", "0", "9", "45.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "DIAGNOSIS [SHORT]", "diagnosisShort", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "ADMITTED FOR SC CONDITION?", "admittedForScCondition", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "ADMITTING REGULATION", "admittingRegulation", "POINTER", "0", "12", "43.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".13", "ABSENCE RETURN DATE", "absenceReturnDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "ADMISSION/CHECK-IN MOVEMENT", "admissionCheckInMovement", "POINTER", "0", "14", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "ASIH ADMISSION", "asihAdmission", "POINTER", "0", "15", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".16", "PTF ENTRY", "ptfEntry", "POINTER", "0", "16", "45", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "DISCHARGE/CHECK-OUT MOVEMENT", "dischargeCheckOutMovement", "POINTER", "0", "17", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "MAS MOVEMENT TYPE", "masMovementType", "POINTER", "0", "18", "405.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".19", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "0", "19", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".2", "ADMITTING ELIGIBILITY", "admittingEligibility", "POINTER", "0", "20", "8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".21", "ASIH TRANSFER", "asihTransfer", "POINTER", "0", "21", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec(".22", "ASIH SEQUENCE", "asihSequence", "NUMBER", "0", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "DMMS EPISODE NUMBER", "dmmsEpisodeNumber", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "RELATED PHYSICAL MOVEMENT", "relatedPhysicalMovement", "POINTER", "0", "24", "405", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "SCHEDULED ADMISSION?", "scheduledAdmission", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".26", "PTF PURGE STATUS", "ptfPurgeStatus", "SET_OF_CODES", "0", "26", "", List.of("1:PURGED", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec(".27", "VISIT FILE ENTRY", "visitFileEntry", "POINTER", "0", "27", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "REASON FOR LODGING", "reasonForLodging", "POINTER", "LD", "1", "406.41", List.of(), true));
    list.add(new FileManDD.FieldSpec("30.02", "LODGING COMMENTS", "lodgingComments", "STRING", "LD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "DISPOSITION", "disposition", "SET_OF_CODES", "LD", "3", "", List.of("a:ADMITTED", "d:DISMISSED"), true));
    list.add(new FileManDD.FieldSpec("40", "EXCLUDE FROM FACILITY DIR", "excludeFromFacilityDir", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FACILITY DIRECTORY EXCLUSION", "facilityDirectoryExclusion", "SET_OF_CODES", "DIR", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("42", "FACILITY DIRECTORY TIME STAMP", "facilityDirectoryTimeStamp", "DATE_FM", "DIR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FACILITY DIRECTORY USER", "facilityDirectoryUser", "POINTER", "DIR", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SOURCE OF ADMISSION", "sourceOfAdmission", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PTF MOVEMENT NUMBER", "ptfMovementNumber", "NUMBER", "PTF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NEXT PTF MOVEMENT", "nextPtfMovement", "NUMBER", "PTF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "ADMITTING CATEGORY", "admittingCategory", "POINTER", "PTF", "4", "35.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ELIGIBILITY", "eligibility", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.01", "IRT BACKGROUND JOB RUN", "irtBackgroundJobRun", "DATE_FM", "IRT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "DIAGNOSIS", "diagnosis", "WORD_PROCESSING", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ENTERED BY", "enteredBy", "POINTER", "USR", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "ENTERED ON", "enteredOn", "DATE_FM", "USR", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "LAST EDITED BY", "lastEditedBy", "POINTER", "USR", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST EDITED ON", "lastEditedOn", "DATE_FM", "USR", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("200", "WARD AT DISCHARGE", "wardAtDischarge", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "LENGTH OF STAY", "lengthOfStay", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "PASS DAYS", "passDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "DAYS ABSENT", "daysAbsent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "ASIH DAYS", "asihDays", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ORIGINAL ADMISSION DATE", "originalAdmissionDate", "DATE_FM", "ORG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.01", "ODS AT ADMISSION", "odsAtAdmission", "SET_OF_CODES", "ODS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.02", "NON-VA FACILITY?", "nonVaFacility", "SET_OF_CODES", "ODS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.03", "AT VA EXPENSE?", "atVaExpense", "SET_OF_CODES", "ODS", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.04", "ODS ADMISSION ENTRY", "odsAdmissionEntry", "POINTER", "ODS", "4", "11500.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.05", "DISPLACED FOR ODS PATIENT?", "displacedForOdsPatient", "SET_OF_CODES", "ODS", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11500.06", "VA COST TO TRAVEL", "vaCostToTravel", "NUMBER", "ODS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11500.07", "DISPLACED PATIENT", "displacedPatient", "POINTER", "ODS", "7", "11500.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_405() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(58);
    addFields_405_0(list);
    return new FileManDD.FileSchema("405", "PATIENT MOVEMENT", "^DGPM(", List.copyOf(list));
  }

  private static void addFields_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".015", "DIVISION", "division", "POINTER", "0", "11", "40.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".017", "SPECIALTY", "specialty", "POINTER", "0", "12", "42.4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BEDSECTION", "bedsection", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMEDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILIARY", "B:BLIND REHAB", "NC:NON-COUNT"), true));
    list.add(new FileManDD.FieldSpec(".035", "RAI/MDS WARD", "raiMdsWard", "SET_OF_CODES", "0", "16", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".04", "PRINT WARD ON WRISTBAND", "printWardOnWristband", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "FY TARGET", "fyTarget", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SERIOUSLY ILL", "seriouslyIll", "SET_OF_CODES", "0", "14", "", List.of("1:INCLUDE ON SERIOUSLY ILL LIST"), false));
    list.add(new FileManDD.FieldSpec(".1", "TERMINAL", "terminal", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "PRIMARY LOCATION", "primaryLocation", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "INTERMEDIATE MEDICINE - LTC", "intermediateMedicineLtc", "SET_OF_CODES", "0", "17", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".2", "CURRENTLY OUT-OF-SERVICE?", "currentlyOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "BEDS OUT-OF-SERVICE", "bedsOutOfService", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "AUTHORIZED BEDS", "authorizedBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "OPERATING BEDS", "operatingBeds", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "MULTIPLE", ".01", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "HOSPITAL LOCATION FILE POINTER", "hospitalLocationFilePointer", "POINTER", "44", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "AUTHORIZED BEDS DATE", "authorizedBedsDate", "MULTIPLE", "AUTH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "OUT-OF-SERVICE DATE", "outOfServiceDate", "MULTIPLE", "OOS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "G&L ORDER", "gLOrder", "NUMBER", "ORDER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "TOTALS", "totals", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("804", "G&L HEADER", "gLHeader", "STRING", "HEADER", "E1,89", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1490", "*ACUITY CLASS", "acuityClass", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1491", "*NSERV", "nserv", "SET_OF_CODES", "0", "7", "", List.of("1:MED", "2:SUR", "3:ICU", "4:PSY"), true));
  }

  private static FileManDD.FileSchema buildSchema_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_42_0(list);
    return new FileManDD.FileSchema("42", "WARD LOCATION", "^DIC(42,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(405) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String dateTime,
      String transaction,
      String patient,
      String typeOfMovement,
      String transferFacility,
      String wardLocation,
      String roomBed,
      String primaryPhysician,
      String facilityTreatingSpecialty,
      String diagnosisShort,
      String admittedForScCondition,
      String admittingRegulation,
      String absenceReturnDate,
      String admissionCheckInMovement,
      String asihAdmission,
      String ptfEntry,
      String dischargeCheckOutMovement,
      String masMovementType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "405",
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
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, dateTime);
      if (transaction != null && !transaction.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, transaction);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patient);
      if (typeOfMovement != null && !typeOfMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, typeOfMovement);
      if (transferFacility != null && !transferFacility.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, transferFacility);
      if (wardLocation != null && !wardLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, wardLocation);
      if (roomBed != null && !roomBed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, roomBed);
      if (primaryPhysician != null && !primaryPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, primaryPhysician);
      if (facilityTreatingSpecialty != null && !facilityTreatingSpecialty.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, facilityTreatingSpecialty);
      if (diagnosisShort != null && !diagnosisShort.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, diagnosisShort);
      if (admittedForScCondition != null && !admittedForScCondition.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, admittedForScCondition);
      if (admittingRegulation != null && !admittingRegulation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, admittingRegulation);
      if (absenceReturnDate != null && !absenceReturnDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, absenceReturnDate);
      if (admissionCheckInMovement != null && !admissionCheckInMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, admissionCheckInMovement);
      if (asihAdmission != null && !asihAdmission.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, asihAdmission);
      if (ptfEntry != null && !ptfEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, ptfEntry);
      if (dischargeCheckOutMovement != null && !dischargeCheckOutMovement.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, dischargeCheckOutMovement);
      if (masMovementType != null && !masMovementType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, masMovementType);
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
      return new State(id, "DGYS", 425, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgys-425-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgys-425-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgys-425-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYS425Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: EC | Name: EVENT CAPTURE | ^DIC(9.4) IEN: 499 | Wave: 2
 *   Owned FileMan Files: 9 (9 with live ^DD schemas, 89 total ^DD fields) | Primary File: #725 (^EC(725,)
 *   Mapped RPCs: 46 | MUMPS Routines: 353
 */
@Component(id = "vista-ec-499")
public class EC499Entity extends EventSourcedEntity<EC499Entity.State, EC499Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("720.1:^EC(720.1,", "720.3:^ECJ(", "720.4:^ECR(", "720.5:^ECL(", "721:^ECH(", "722:^EC(722,", "724:^ECD(", "725:^EC(725,", "726:^EC(726,");
  public static final List<String> MAPPED_RPCS = List.of("EC GETDSSUNITUSRS", "EC GETECSCREEN", "EC GETPXREASON", "EC GETECSDETAIL", "EC GETPATPROCS", "EC GETSCNHELP", "EC GETECLOC", "EC GETUSRDSSUNIT", "EC GETCPTLST", "EC GETECSPROCS", "EC GETECSCATS", "EC GETBATPROCS", "EC REPORTS", "EC GETIEN", "EC GETPATINFO", "EC GETPXMODIFIER");
  public static final String PRIMARY_FILE_NUM = "725";
  public static final int DD_FILES_TYPED = 9;
  public static final int DD_FIELDS_TYPED = 89;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("720.1", buildSchema_720_1());
    map.put("720.3", buildSchema_720_3());
    map.put("720.4", buildSchema_720_4());
    map.put("720.5", buildSchema_720_5());
    map.put("721", buildSchema_721());
    map.put("722", buildSchema_722());
    map.put("724", buildSchema_724());
    map.put("725", buildSchema_725());
    map.put("726", buildSchema_726());
    return Map.copyOf(map);
  }

  private static void addFields_720_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONVERSION (V.2.0) DATE/TIME", "conversionV20DateTime", "DATE_FM", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_720_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_720_1_0(list);
    return new FileManDD.FileSchema("720.1", "EVENT CAPTURE LOG", "^EC(720.1,", List.copyOf(list));
  }

  private static void addFields_720_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT CODE", "eventCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CREATION DATE", "creationDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "PROCEDURE", "procedure", "POINTER", "PRO", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "SYNONYM", "synonym", "STRING", "PRO", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "VOLUME", "volume", "NUMBER", "PRO", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ASSOCIATED CLINIC", "associatedClinic", "POINTER", "PRO", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PROCEDURE REASONS INDICATOR", "procedureReasonsIndicator", "SET_OF_CODES", "PRO", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99", "CHARGE CAPTURE CODE", "chargeCaptureCode", "STRING", "WB", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_720_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_720_3_0(list);
    return new FileManDD.FileSchema("720.3", "EC EVENT CODE SCREENS", "^ECJ(", List.copyOf(list));
  }

  private static void addFields_720_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE REASON", "procedureReason", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE?", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_720_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_720_4_0(list);
    return new FileManDD.FileSchema("720.4", "EC PROCEDURE REASON", "^ECR(", List.copyOf(list));
  }

  private static void addFields_720_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE REASON", "procedureReason", "POINTER", "0", "1", "720.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "EVENT CODE SCREEN", "eventCodeScreen", "POINTER", "0", "2", "720.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_720_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_720_5_0(list);
    return new FileManDD.FileSchema("720.5", "EC EVENT CODE SCREENS/PROC REASON LINK", "^ECL(", List.copyOf(list));
  }

  private static void addFields_721_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RECORD NUMBER", "recordNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME OF PROCEDURE", "dateTimeOfProcedure", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LOCATION", "location", "POINTER", "0", "4", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SERVICE", "service", "POINTER", "0", "5", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SECTION", "section", "POINTER", "0", "6", "723", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "DSS UNIT", "dssUnit", "POINTER", "0", "7", "724", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "CATEGORY", "category", "POINTER", "0", "8", "726", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROCEDURE", "procedure", "POINTER", "0", "9", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "VOLUME", "volume", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "*PROVIDER", "provider", "POINTER", "0", "11", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "ORDERING SECTION", "orderingSection", "POINTER", "0", "12", "723", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "ENTERED/EDITED BY", "enteredEditedBy", "POINTER", "0", "13", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "*PROVIDER TYPE", "providerType", "POINTER", "0", "14", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "*PROVIDER #2", "provider2", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "*PROVIDER #2 TYPE", "provider2Type", "POINTER", "0", "16", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "*PROVIDER #3", "provider3", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "*PROVIDER #3 TYPE", "provider3Type", "POINTER", "0", "18", "7", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PCE CPT CODE", "pceCptCode", "POINTER", "P", "1", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PRIMARY ICD CODE", "primaryIcdCode", "POINTER", "P", "2", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "AGENT ORANGE", "agentOrange", "SET_OF_CODES", "P", "3", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("22", "RADIATION EXPOSURE", "radiationExposure", "SET_OF_CODES", "P", "4", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("23", "SW ASIA CONDITIONS", "swAsiaConditions", "SET_OF_CODES", "P", "5", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("24", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "P", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "SENT TO PCE", "sentToPce", "SET_OF_CODES", "P", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "ASSOCIATED CLINIC", "associatedClinic", "POINTER", "0", "19", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "DSS ID", "dssId", "POINTER", "0", "20", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "VISIT", "visit", "POINTER", "0", "21", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "IN/OUTPATIENT", "inOutpatient", "SET_OF_CODES", "0", "22", "", List.of("I:INPATIENT", "O:OUTPATIENT"), true));
    list.add(new FileManDD.FieldSpec("30", "PCE DATA FEED", "pceDataFeed", "STRING", "PCE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SEND TO PCE", "sendToPce", "DATE_FM", "SEND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "CHECKOUT D/T", "checkoutDT", "DATE_FM", "P", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REASON", "reason", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "PROCEDURE REASON", "procedureReason", "POINTER", "0", "23", "720.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "P", "9", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("36", "CPT MODIFIER", "cptModifier", "MULTIPLE", "MOD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PCE CPT MODIFIER", "pceCptModifier", "STRING", "PCE1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "SECONDARY ICD CODE", "secondaryIcdCode", "MULTIPLE", "DX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "HEAD/NECK CANCER", "headNeckCancer", "SET_OF_CODES", "P", "10", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("40", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "P", "11", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("41", "PROJECT 112/SHAD", "project112Shad", "SET_OF_CODES", "P", "12", "", List.of("Y:YES", "N:NO", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("42", "PROVIDER MULTIPLE", "providerMultiple", "MULTIPLE", "PRV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROCEDURE REASON #2", "procedureReason2", "POINTER", "0", "24", "720.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PROCEDURE REASON #3", "procedureReason3", "POINTER", "1", "1", "720.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "SOURCE", "source", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ENTRY STATUS", "entryStatus", "SET_OF_CODES", "2", "2", "", List.of("L:LATE", "C:LATE CORRECTED"), false));
    list.add(new FileManDD.FieldSpec("47", "DATE/TIME IMPORTED", "dateTimeImported", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "SSID", "ssid", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "STATE HOME NAME", "stateHomeName", "STRING", "2", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_721() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_721_0(list);
    return new FileManDD.FileSchema("721", "EVENT CAPTURE PATIENT", "^ECH(", List.copyOf(list));
  }

  private static void addFields_722_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_722() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_722_0(list);
    return new FileManDD.FileSchema("722", "EVENT CAPTURE PROVIDER", "^EC(722,", List.copyOf(list));
  }

  private static void addFields_724_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SERVICE", "service", "POINTER", "0", "2", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MEDICAL SPECIALTY", "medicalSpecialty", "POINTER", "0", "3", "723", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "COST CENTER", "costCenter", "POINTER", "0", "4", "420.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "UNIT NUMBER", "unitNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVE (Y/N)", "inactiveYN", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "*OLD NUMBER", "oldNumber", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USE FOR EVENT CAPTURE", "useForEventCapture", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "*USE FOR IFCAP", "useForIfcap", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "ASSOCIATED STOP CODE", "associatedStopCode", "POINTER", "0", "10", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CATEGORY (Y/N)", "categoryYN", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("11", "DATA ENTRY DATE/TIME DEFAULT", "dataEntryDateTimeDefault", "SET_OF_CODES", "0", "12", "", List.of("N:NOW", "X:NONE"), false));
    list.add(new FileManDD.FieldSpec("13", "SEND TO PCE", "sendToPce", "SET_OF_CODES", "0", "14", "", List.of("A:Send All Records", "N:Send No Records", "OOS:Send OOS Records"), false));
    list.add(new FileManDD.FieldSpec("14", "CREDIT STOP", "creditStop", "POINTER", "0", "13", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CHAR4", "char4", "POINTER", "0", "15", "728.441", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ALLOW DUPLICATES", "allowDuplicates", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_724() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_724_0(list);
    return new FileManDD.FileSchema("724", "DSS UNIT", "^ECD(", List.copyOf(list));
  }

  private static void addFields_725_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NATIONAL NUMBER", "nationalNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CPT", "cpt", "POINTER", "0", "5", "81", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_725() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_725_0(list);
    return new FileManDD.FileSchema("725", "EC NATIONAL PROCEDURE", "^EC(725,", List.copyOf(list));
  }

  private static void addFields_726_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DT CREATE", "dtCreate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DT INACTIVE", "dtInactive", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_726() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_726_0(list);
    return new FileManDD.FileSchema("726", "EVENT CAPTURE CATEGORY", "^EC(726,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(725) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String nationalNumber,
      String inactiveDate,
      String synonym,
      String cpt,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "725",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (nationalNumber != null && !nationalNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, nationalNumber);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, inactiveDate);
      if (synonym != null && !synonym.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, synonym);
      if (cpt != null && !cpt.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, cpt);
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
      return new State(id, "EC", 499, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ec-499-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ec-499-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ec-499-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public EC499Entity(EventSourcedEntityContext context) {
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

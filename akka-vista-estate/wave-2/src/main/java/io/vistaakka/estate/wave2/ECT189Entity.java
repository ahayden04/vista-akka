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
 *   Prefix: ECT | Name: INTERIM MANAGEMENT SUPPORT | ^DIC(9.4) IEN: 189 | Wave: 2
 *   Owned FileMan Files: 5 (5 with live ^DD schemas, 46 total ^DD fields) | Primary File: #49 (^DIC(49,)
 *   Mapped RPCs: 0 | MUMPS Routines: 49
 */
@Component(id = "vista-ect-189")
public class ECT189Entity extends EventSourcedEntity<ECT189Entity.State, ECT189Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("49:^DIC(49,", "730:^ECC(730,", "731:^ECT(731,", "731.5:^ECT(731.5,", "731.7:^ECT(731.7,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "49";
  public static final int DD_FILES_TYPED = 5;
  public static final int DD_FIELDS_TYPED = 46;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("49", buildSchema_49());
    map.put("730", buildSchema_730());
    map.put("731", buildSchema_731());
    map.put("731.5", buildSchema_731_5());
    map.put("731.7", buildSchema_731_7());
    return Map.copyOf(map);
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

  private static void addFields_730_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ROUTING SYMBOL", "routingSymbol", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCAL SERVICE?", "localService", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "DSS SERVICE CODE", "dssServiceCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VA COST CENTER", "vaCostCenter", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "T&L UNIT", "tLUnit", "MULTIPLE", "TL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747", "GENERAL PRIVILEGE", "generalPrivilege", "WORD_PROCESSING", "QAR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_730() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_730_0(list);
    return new FileManDD.FileSchema("730", "NATIONAL SERVICE", "^ECC(730,", List.copyOf(list));
  }

  private static void addFields_731_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FISCAL YEAR", "fiscalYear", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TOTAL ASSIGNED FTEE", "totalAssignedFtee", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SERVICE", "service", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CONTRACT", "contract", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "INPATIENT WORKLOAD", "inpatientWorkload", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "OUTPATIENT WORKLOAD", "outpatientWorkload", "MULTIPLE", "40", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_731() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_731_0(list);
    return new FileManDD.FileSchema("731", "VAMC MANAGEMENT", "^ECT(731,", List.copyOf(list));
  }

  private static void addFields_731_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM NAME", "itemName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SERVICE", "service", "POINTER", "0", "2", "730", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HIGH TECH EQT ITEM?", "highTechEqtItem", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("3", "ADP EQT ITEM?", "adpEqtItem", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("4", "ADDITIONAL/REPLACEMENT?", "additionalReplacement", "SET_OF_CODES", "0", "5", "", List.of("A:ADDITIONAL", "R:REPLACEMENT"), true));
    list.add(new FileManDD.FieldSpec("5", "PRIORITY", "priority", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COST", "cost", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "REQUEST DATE", "requestDate", "DATE_FM", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "DATE APPROVED", "dateApproved", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DATE PROCURED", "dateProcured", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "STATUS", "status", "SET_OF_CODES", "1", "4", "", List.of("A:APPROVED TO BE PURCHASED", "P:APPROVED AND PURCHASED", "N:NOT YET APPROVED OR PURCHASED"), true));
    list.add(new FileManDD.FieldSpec("30", "JUSTIFICATION", "justification", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_731_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_731_5_0(list);
    return new FileManDD.FileSchema("731.5", "VAMC PLANNED EQUIPMENT", "^ECT(731.5,", List.copyOf(list));
  }

  private static void addFields_731_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PAY PERIOD", "payPeriod", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE ENDING", "dateEnding", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SERVICE", "service", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_731_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_731_7_0(list);
    return new FileManDD.FileSchema("731.7", "VAMC STAFFING", "^ECT(731.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(49) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbreviation,
      String chief,
      String parentService,
      String asstChief,
      String location,
      String mailSymbol,
      String typeOfService,
      String misCostingCode,
      String costCenter,
      String typeOfCostingSection,
      String ambulatoryCareFlag,
      String nationalService,
      String coordinatorIrm,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "49",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("730", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("16000", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbreviation);
      if (chief != null && !chief.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, chief);
      if (parentService != null && !parentService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, parentService);
      if (asstChief != null && !asstChief.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, asstChief);
      if (location != null && !location.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, location);
      if (mailSymbol != null && !mailSymbol.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, mailSymbol);
      if (typeOfService != null && !typeOfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, typeOfService);
      if (misCostingCode != null && !misCostingCode.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, misCostingCode);
      if (costCenter != null && !costCenter.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, costCenter);
      if (typeOfCostingSection != null && !typeOfCostingSection.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, typeOfCostingSection);
      if (ambulatoryCareFlag != null && !ambulatoryCareFlag.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(4, ambulatoryCareFlag);
      if (nationalService != null && !nationalService.isEmpty()) byNode.computeIfAbsent("730", k -> new LinkedHashMap<>()).put(1, nationalService);
      if (coordinatorIrm != null && !coordinatorIrm.isEmpty()) byNode.computeIfAbsent("16000", k -> new LinkedHashMap<>()).put(1, coordinatorIrm);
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
      return new State(id, "ECT", 189, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ect-189-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ect-189-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ect-189-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ECT189Entity(EventSourcedEntityContext context) {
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

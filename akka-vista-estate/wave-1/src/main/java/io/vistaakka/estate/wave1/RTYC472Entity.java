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
 *   Prefix: RTYC | Name: RTYC INIT FOR RT*2*22 | ^DIC(9.4) IEN: 472 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 27 total ^DD fields) | Primary File: #190 (^RT()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-rtyc-472")
public class RTYC472Entity extends EventSourcedEntity<RTYC472Entity.State, RTYC472Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("190:^RT(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "190";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 27;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("190", buildSchema_190());
    return Map.copyOf(map);
  }

  private static void addFields_190_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "RECORD NUMBER", "recordNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ASSOCIATED ENTITY OR ITEM", "associatedEntityOrItem", "POINTER", "0", "1", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SITE NUMBER", "siteNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF RECORD", "typeOfRecord", "POINTER", "0", "3", "195.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "APPLICATION", "application", "POINTER", "0", "4", "195.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PARENT RECORD", "parentRecord", "POINTER", "0", "5", "190", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HOME LOCATION", "homeLocation", "POINTER", "0", "6", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "VOLUME NUMBER", "volumeNumber", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "BARCODE LAST PRINTED", "barcodeLastPrinted", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PATIENT FILE POINTER", "patientFilePointer", "POINTER", "0", "9", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REASON NOT TO RETIRE RECORD", "reasonNotToRetireRecord", "SET_OF_CODES", "0", "11", "", List.of("t:TEACHING", "r:TUMOR REGISTRY", "o:OK TO RETIRE"), false));
    list.add(new FileManDD.FieldSpec("12", "CONTENT DESCRIPTOR", "contentDescriptor", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOOSE FILING INDICATOR", "looseFilingIndicator", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TEMPORARY COMMENT", "temporaryComment", "STRING", "COMMENT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ASSOCIATED REQUEST", "associatedRequest", "POINTER", "CL", "1", "190.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "ASSOCIATED MOVEMENT", "associatedMovement", "POINTER", "CL", "2", "190.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "CURRENT BORROWER/FILE ROOM", "currentBorrowerFileRoom", "POINTER", "CL", "5", "195.9", List.of(), true));
    list.add(new FileManDD.FieldSpec("106", "DATE/TIME CHARGED TO BORROWER", "dateTimeChargedToBorrower", "DATE_FM", "CL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "USER THAT CHARGED RECORD", "userThatChargedRecord", "POINTER", "CL", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "TYPE OF MOVEMENT", "typeOfMovement", "POINTER", "CL", "8", "195.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "ASSOCIATED BORROWER", "associatedBorrower", "POINTER", "CL", "14", "195.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "LAST TIME SELECTED BY BARCODE?", "lastTimeSelectedByBarcode", "SET_OF_CODES", "CL", "15", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("200", "# DAYS CHARGED TO BORROWER", "daysChargedToBorrower", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "DAYS OVERDUE", "daysOverdue", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "NUMBER OF MOVEMENTS ON FILE", "numberOfMovementsOnFile", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "OLD BARCODE", "oldBarcode", "STRING", "OLDBC", "E1,45", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_190() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_190_0(list);
    return new FileManDD.FileSchema("190", "RECORDS", "^RT(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(190) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String associatedEntityOrItem,
      String siteNumber,
      String typeOfRecord,
      String application,
      String parentRecord,
      String homeLocation,
      Double volumeNumber,
      String barcodeLastPrinted,
      String patientFilePointer,
      String reasonNotToRetireRecord,
      String contentDescriptor,
      String looseFilingIndicator,
      Double recordNumber,
      String inactivationDate,
      String temporaryComment,
      String associatedRequest,
      String associatedMovement,
      String currentBorrowerFileRoom,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "190",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("COMMENT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CL", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CL", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CL", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (associatedEntityOrItem != null && !associatedEntityOrItem.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, associatedEntityOrItem);
      if (siteNumber != null && !siteNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, siteNumber);
      if (typeOfRecord != null && !typeOfRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, typeOfRecord);
      if (application != null && !application.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, application);
      if (parentRecord != null && !parentRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, parentRecord);
      if (homeLocation != null && !homeLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, homeLocation);
      if (volumeNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(volumeNumber));
      if (barcodeLastPrinted != null && !barcodeLastPrinted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, barcodeLastPrinted);
      if (patientFilePointer != null && !patientFilePointer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, patientFilePointer);
      if (reasonNotToRetireRecord != null && !reasonNotToRetireRecord.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, reasonNotToRetireRecord);
      if (contentDescriptor != null && !contentDescriptor.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, contentDescriptor);
      if (looseFilingIndicator != null && !looseFilingIndicator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, looseFilingIndicator);
      if (inactivationDate != null && !inactivationDate.isEmpty()) byNode.computeIfAbsent("I", k -> new LinkedHashMap<>()).put(1, inactivationDate);
      if (temporaryComment != null && !temporaryComment.isEmpty()) byNode.computeIfAbsent("COMMENT", k -> new LinkedHashMap<>()).put(1, temporaryComment);
      if (associatedRequest != null && !associatedRequest.isEmpty()) byNode.computeIfAbsent("CL", k -> new LinkedHashMap<>()).put(1, associatedRequest);
      if (associatedMovement != null && !associatedMovement.isEmpty()) byNode.computeIfAbsent("CL", k -> new LinkedHashMap<>()).put(2, associatedMovement);
      if (currentBorrowerFileRoom != null && !currentBorrowerFileRoom.isEmpty()) byNode.computeIfAbsent("CL", k -> new LinkedHashMap<>()).put(5, currentBorrowerFileRoom);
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
      return new State(id, "RTYC", 472, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rtyc-472-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rtyc-472-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rtyc-472-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RTYC472Entity(EventSourcedEntityContext context) {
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

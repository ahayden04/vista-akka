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
 *   Prefix: PSD1 | Name: CONTROLLED SUBSTANCES PATCH | ^DIC(9.4) IEN: 302 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 96 total ^DD fields) | Primary File: #58.81 (^PSD(58.81,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psd1-302")
public class PSD1302Entity extends EventSourcedEntity<PSD1302Entity.State, PSD1302Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("58.81:^PSD(58.81,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "58.81";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 96;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("58.81", buildSchema_58_81());
    return Map.copyOf(map);
  }

  private static void addFields_58_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION NUMBER", "transactionNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "POINTER", "0", "2", "58.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PHARMACY LOCATION", "pharmacyLocation", "POINTER", "0", "3", "58.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATE/TIME", "dateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DRUG", "drug", "POINTER", "0", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUANTITY", "quantity", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRANSACTOR", "transactor", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "CONTROL POINT ACTIVITY", "controlPointActivity", "POINTER", "0", "8", "410", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PURCHASE ORDER NUMBER", "purchaseOrderNumber", "POINTER", "0", "9", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "BALANCE FORWARD", "balanceForward", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ORDER STATUS", "orderStatus", "POINTER", "0", "11", "58.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMPLETION STATUS", "completionStatus", "POINTER", "0", "12", "58.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MANUFACTURER", "manufacturer", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOT #", "lot", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REASON", "reason", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PHARMACY DISPENSING #", "pharmacyDispensing", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "NAOU", "naou", "POINTER", "0", "18", "58.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DISPENSED BY", "dispensedBy", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "PROCESSED DATE/TIME", "processedDateTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ORDER RECEIVED BY", "orderReceivedBy", "POINTER", "1", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "RECEIPT DATE/TIME", "receiptDateTime", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "COMPLETION DATE/TIME", "completionDateTime", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FILLED BY", "filledBy", "POINTER", "1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "REQUEST DATE/TIME", "requestDateTime", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ORDERED BY", "orderedBy", "POINTER", "1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("25.5", "ORDERED BY PHARMACY", "orderedByPharmacy", "POINTER", "1.5", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COMMENTS", "comments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "QUANTITY RECEIVED", "quantityReceived", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "DISCREPANCY UNRESOLVED", "discrepancyUnresolved", "SET_OF_CODES", "1", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "COMPLETED BY NURSE", "completedByNurse", "POINTER", "1", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.5", "COMP BY NURSE DATE/TIME", "compByNurseDateTime", "DATE_FM", "1.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.6", "D/T PLACED ON INSP HOLD", "dTPlacedOnInspHold", "DATE_FM", "1.5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.7", "D/T INSP HOLD REMOVED", "dTInspHoldRemoved", "DATE_FM", "1.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29.8", "HOLD REMARKS", "holdRemarks", "STRING", "1.6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RECEIVED BY TECH", "receivedByTech", "POINTER", "1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PICK UP DATE/TIME", "pickUpDateTime", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PICKED UP BY", "pickedUpBy", "POINTER", "1", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "COMPLETED BY PHARMACIST", "completedByPharmacist", "POINTER", "1", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE/TIME RET TO STOCK", "dateTimeRetToStock", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "QUANTITY RET TO STOCK", "quantityRetToStock", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "REASON RETURNED TO STOCK", "reasonReturnedToStock", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "DATE/TIME TURN IN DESTROY", "dateTimeTurnInDestroy", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "QUANTITY TURN IN FOR DESTROY", "quantityTurnInForDestroy", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "REASON TURN IN FOR DESTROY", "reasonTurnInForDestroy", "STRING", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "REQUEST #", "request", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BALANCE FWD RET/STK", "balanceFwdRetStk", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DEST HOLDING #", "destHolding", "POINTER", "3", "8", "58.86", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "EDIT VERIFIED ORDER DATE/TIME", "editVerifiedOrderDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PHARMACIST EDITING", "pharmacistEditing", "POINTER", "4", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "NEW QUANTITY", "newQuantity", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ADJUSTED BY QUANTITY", "adjustedByQuantity", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "EDIT MFG/LOT/EXP.DATE", "editMfgLotExpDate", "SET_OF_CODES", "4", "5", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec("53", "REASON EDITED", "reasonEdited", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "BAL FWD EDIT VERIFIED ORDER", "balFwdEditVerifiedOrder", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "CANCEL VERIFIED ORD DATE/TIME", "cancelVerifiedOrdDateTime", "DATE_FM", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PHARMACIST CANCELLING", "pharmacistCancelling", "POINTER", "5", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ADJUSTMENT QUANTITY", "adjustmentQuantity", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REASON CANCELLED", "reasonCancelled", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "BAL FWD CANCEL VERIFIED ORD", "balFwdCancelVerifiedOrd", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "RX #", "rx", "POINTER", "6", "1", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "REFILL #", "refill", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PRESCRIPTION DATE", "prescriptionDate", "DATE_FM", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PARTIAL #", "partial", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.5", "OUTPATIENT RX #", "outpatientRx", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.6", "RELEASING PHARMACIST", "releasingPharmacist", "POINTER", "6", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "TRANSFER FROM NAOU DATE/TIME", "transferFromNaouDateTime", "DATE_FM", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "TRANSFER FROM NAOU NURSE", "transferFromNaouNurse", "POINTER", "7", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "TRANSFER TO NAOU", "transferToNaou", "POINTER", "7", "3", "58.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "TRANSFER TO NAOU DATE/TIME", "transferToNaouDateTime", "DATE_FM", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "TRANSFER TO NAOU NURSE", "transferToNaouNurse", "POINTER", "7", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PREVIOUS TRANSACTION #", "previousTransaction", "POINTER", "7", "6", "58.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "QUANTITY TRANSFERRED", "quantityTransferred", "NUMBER", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "PRIME VENDOR INVOICE", "primeVendorInvoice", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "REFERRED REASON", "referredReason", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "PATIENT", "patient", "POINTER", "9", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("73.5", "FROM PATIENT ID LIST?", "fromPatientIdList", "SET_OF_CODES", "9.5", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("74", "NURSE ID", "nurseId", "POINTER", "9", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "ORIGINAL COUNT", "originalCount", "NUMBER", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "WASTED QUANTITY", "wastedQuantity", "NUMBER", "9", "4", "", List.of(), false));
  }

  private static void addFields_58_81_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("77", "LIQUID AMOUNT", "liquidAmount", "NUMBER", "9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "SECOND NURSE ID", "secondNurseId", "POINTER", "9", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "CORRECT COUNT", "correctCount", "NUMBER", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "PHARMACIST ID", "pharmacistId", "POINTER", "9", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "SECOND PHARMACIST ID", "secondPharmacistId", "POINTER", "9", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "ACTUAL DATE/TIME", "actualDateTime", "DATE_FM", "9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "CS INSPECTOR", "csInspector", "POINTER", "9", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "SECOND CS INSPECTOR", "secondCsInspector", "POINTER", "9", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "EMERGENCY", "emergency", "SET_OF_CODES", "CS", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "CS TRANSACTION", "csTransaction", "SET_OF_CODES", "CS", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("101", "PRINTED 2320", "printed2320", "SET_OF_CODES", "CS", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "PRINTED 2321", "printed2321", "DATE_FM", "CS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "PRINTED 2638", "printed2638", "SET_OF_CODES", "CS", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("104", "PRINTED LABEL", "printedLabel", "DATE_FM", "CS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "SPECIALTY", "specialty", "POINTER", "9", "13", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "PRIME VENDOR ORDER NUMBER", "primeVendorOrderNumber", "STRING", "8", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(96);
    addFields_58_81_0(list);
    addFields_58_81_1(list);
    return new FileManDD.FileSchema("58.81", "DRUG ACCOUNTABILITY TRANSACTION", "^PSD(58.81,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(58.81) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double transactionNumber,
      String type,
      String pharmacyLocation,
      String dateTime,
      String drug,
      Double quantity,
      String transactor,
      String controlPointActivity,
      String purchaseOrderNumber,
      Double balanceForward,
      String orderStatus,
      String completionStatus,
      String manufacturer,
      String lot,
      String expirationDate,
      String reason,
      String pharmacyDispensing,
      String naou,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "58.81",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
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
      if (transactionNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(transactionNumber));
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, type);
      if (pharmacyLocation != null && !pharmacyLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, pharmacyLocation);
      if (dateTime != null && !dateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dateTime);
      if (drug != null && !drug.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, drug);
      if (quantity != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(quantity));
      if (transactor != null && !transactor.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, transactor);
      if (controlPointActivity != null && !controlPointActivity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, controlPointActivity);
      if (purchaseOrderNumber != null && !purchaseOrderNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, purchaseOrderNumber);
      if (balanceForward != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(balanceForward));
      if (orderStatus != null && !orderStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, orderStatus);
      if (completionStatus != null && !completionStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, completionStatus);
      if (manufacturer != null && !manufacturer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, manufacturer);
      if (lot != null && !lot.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, lot);
      if (expirationDate != null && !expirationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, expirationDate);
      if (reason != null && !reason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, reason);
      if (pharmacyDispensing != null && !pharmacyDispensing.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, pharmacyDispensing);
      if (naou != null && !naou.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, naou);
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
      return new State(id, "PSD1", 302, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psd1-302-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psd1-302-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psd1-302-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSD1302Entity(EventSourcedEntityContext context) {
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

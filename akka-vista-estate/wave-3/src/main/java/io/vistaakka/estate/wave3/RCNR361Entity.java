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
 *   Prefix: RCNR | Name: AR NATIONAL DATABASE | ^DIC(9.4) IEN: 361 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 21 total ^DD fields) | Primary File: #344.1 (^RCY(344.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 7
 */
@Component(id = "vista-rcnr-361")
public class RCNR361Entity extends EventSourcedEntity<RCNR361Entity.State, RCNR361Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("344.1:^RCY(344.1,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "344.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 21;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("344.1", buildSchema_344_1());
    return Map.copyOf(map);
  }

  private static void addFields_344_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TICKET #", "ticket", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "*DATE PRESENTED TO BANK", "datePresentedToBank", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "BANK DEPOSIT DATE", "bankDepositDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "AMOUNT OF DEPOSIT", "amountOfDeposit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "BANK TRACE NUMBER", "bankTraceNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "OPENED BY", "openedBy", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "DATE/TIME OPENED", "dateTimeOpened", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "*DEPOSITED BY", "depositedBy", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "*DATE/TIME DEPOSITED", "dateTimeDeposited", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "CONFIRMED BY", "confirmedBy", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DATE/TIME CONFIRMED", "dateTimeConfirmed", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "STATUS", "status", "SET_OF_CODES", "0", "12", "", List.of("1:OPEN", "2:DEPOSITED(not used)", "3:CONFIRMED", "4:PROCESSED(not used)", "5:VOID(not used)"), false));
    list.add(new FileManDD.FieldSpec(".13", "BANK", "bank", "POINTER", "0", "13", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "AGENCY LOCATION CODE", "agencyLocationCode", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "*START DATE/TIME", "startDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "*END DATE/TIME", "endDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "AGENCY TITLE", "agencyTitle", "POINTER", "0", "17", "342.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "TOTAL AMOUNT OF RECEIPTS", "totalAmountOfReceipts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "COMMENTS", "comments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "TOTAL RECEIPTS", "totalReceipts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FMS DOCUMENT NUMBER", "fmsDocumentNumber", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_344_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_344_1_0(list);
    return new FileManDD.FileSchema("344.1", "AR DEPOSIT", "^RCY(344.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(344.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String ticket,
      String datePresentedToBank,
      String bankDepositDate,
      Double amountOfDeposit,
      String bankTraceNumber,
      String openedBy,
      String dateTimeOpened,
      String depositedBy,
      String dateTimeDeposited,
      String confirmedBy,
      String dateTimeConfirmed,
      String status,
      String bank,
      String agencyLocationCode,
      String startDateTime,
      String endDateTime,
      String agencyTitle,
      String fmsDocumentNumber,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "344.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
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
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (ticket != null && !ticket.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, ticket);
      if (datePresentedToBank != null && !datePresentedToBank.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, datePresentedToBank);
      if (bankDepositDate != null && !bankDepositDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, bankDepositDate);
      if (amountOfDeposit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(amountOfDeposit));
      if (bankTraceNumber != null && !bankTraceNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, bankTraceNumber);
      if (openedBy != null && !openedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, openedBy);
      if (dateTimeOpened != null && !dateTimeOpened.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, dateTimeOpened);
      if (depositedBy != null && !depositedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, depositedBy);
      if (dateTimeDeposited != null && !dateTimeDeposited.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, dateTimeDeposited);
      if (confirmedBy != null && !confirmedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, confirmedBy);
      if (dateTimeConfirmed != null && !dateTimeConfirmed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dateTimeConfirmed);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, status);
      if (bank != null && !bank.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, bank);
      if (agencyLocationCode != null && !agencyLocationCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, agencyLocationCode);
      if (startDateTime != null && !startDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, startDateTime);
      if (endDateTime != null && !endDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, endDateTime);
      if (agencyTitle != null && !agencyTitle.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, agencyTitle);
      if (fmsDocumentNumber != null && !fmsDocumentNumber.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, fmsDocumentNumber);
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
      return new State(id, "RCNR", 361, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rcnr-361-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rcnr-361-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rcnr-361-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RCNR361Entity(EventSourcedEntityContext context) {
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

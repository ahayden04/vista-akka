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
 *   Prefix: ENXC | Name: ENXC | ^DIC(9.4) IEN: 408 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 13 total ^DD fields) | Primary File: #6914.1 (^ENG(6914.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-enxc-408")
public class ENXC408Entity extends EventSourcedEntity<ENXC408Entity.State, ENXC408Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("6914.1:^ENG(6914.1,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "6914.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 13;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("6914.1", buildSchema_6914_1());
    return Map.copyOf(map);
  }

  private static void addFields_6914_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SERVICE", "service", "POINTER", "0", "5", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec(".6", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "RESPONSIBLE OFFICIAL", "responsibleOfficial", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PHONE (RESP OFFICIAL)", "phoneRespOfficial", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST RECONCILED", "lastReconciled", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESEARCH?", "research", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "STATION NUMBER", "stationNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IT TRACKING", "itTracking", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "COST CENTER", "costCenter", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ALTERNATE RESPONSIBLE OFFICIAL", "alternateResponsibleOfficial", "POINTER", "20", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DAYS BETWEEN RETURNS", "daysBetweenReturns", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LOAN FORM PHONE", "loanFormPhone", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_6914_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_6914_1_0(list);
    return new FileManDD.FileSchema("6914.1", "CMR", "^ENG(6914.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(6914.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String responsibleOfficial,
      String phoneRespOfficial,
      String lastReconciled,
      String service,
      String research,
      String stationNumber,
      String briefDescription,
      String itTracking,
      String alternateResponsibleOfficial,
      Double daysBetweenReturns,
      String loanFormPhone,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "6914.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("20", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (responsibleOfficial != null && !responsibleOfficial.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, responsibleOfficial);
      if (phoneRespOfficial != null && !phoneRespOfficial.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, phoneRespOfficial);
      if (lastReconciled != null && !lastReconciled.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, lastReconciled);
      if (service != null && !service.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, service);
      if (research != null && !research.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, research);
      if (stationNumber != null && !stationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, stationNumber);
      if (briefDescription != null && !briefDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, briefDescription);
      if (itTracking != null && !itTracking.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, itTracking);
      if (alternateResponsibleOfficial != null && !alternateResponsibleOfficial.isEmpty()) byNode.computeIfAbsent("20", k -> new LinkedHashMap<>()).put(1, alternateResponsibleOfficial);
      if (daysBetweenReturns != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, String.valueOf(daysBetweenReturns));
      if (loanFormPhone != null && !loanFormPhone.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, loanFormPhone);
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
      return new State(id, "ENXC", 408, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("enxc-408-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("enxc-408-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("enxc-408-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ENXC408Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: PSW1 | Name: PSW1 (PSGW*2.3*3) | ^DIC(9.4) IEN: 372 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 10 total ^DD fields) | Primary File: #58.1 (^PSI(58.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psw1-372")
public class PSW1372Entity extends EventSourcedEntity<PSW1372Entity.State, PSW1372Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("58.1:^PSI(58.1,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "58.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 10;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("58.1", buildSchema_58_1());
    return Map.copyOf(map);
  }

  private static void addFields_58_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AREA OF USE (AOU)", "areaOfUseAou", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "RETURNS CREDITED TO", "returnsCreditedTo", "SET_OF_CODES", "0", "2", "", List.of("A:AUTOMATIC REPLENISHMENT", "W:WARD STOCK - ON DEMAND"), false));
    list.add(new FileManDD.FieldSpec(".75", "COUNT ON AMIS?", "countOnAmis", "SET_OF_CODES", "0", "3", "", List.of("0:YES", "1:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WARD/LOCATION (FOR PERCENTAGE)", "wardLocationForPercentage", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INPATIENT SITE", "inpatientSite", "POINTER", "SITE", "1", "59.4", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ASK EXPIRATION DATE?", "askExpirationDate", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "CRASH CART FLAG", "crashCartFlag", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "CRASH CART LOCATION", "crashCartLocation", "POINTER", "0", "6", "44", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_58_1_0(list);
    return new FileManDD.FileSchema("58.1", "PHARMACY AOU STOCK", "^PSI(58.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(58.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String areaOfUseAou,
      String returnsCreditedTo,
      String countOnAmis,
      String askExpirationDate,
      String crashCartFlag,
      String crashCartLocation,
      String inactiveDate,
      String inpatientSite,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "58.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("I", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SITE", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (areaOfUseAou != null && !areaOfUseAou.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, areaOfUseAou);
      if (returnsCreditedTo != null && !returnsCreditedTo.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, returnsCreditedTo);
      if (countOnAmis != null && !countOnAmis.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, countOnAmis);
      if (askExpirationDate != null && !askExpirationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, askExpirationDate);
      if (crashCartFlag != null && !crashCartFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, crashCartFlag);
      if (crashCartLocation != null && !crashCartLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, crashCartLocation);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("I", k -> new LinkedHashMap<>()).put(1, inactiveDate);
      if (inpatientSite != null && !inpatientSite.isEmpty()) byNode.computeIfAbsent("SITE", k -> new LinkedHashMap<>()).put(1, inpatientSite);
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
      return new State(id, "PSW1", 372, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psw1-372-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psw1-372-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psw1-372-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSW1372Entity(EventSourcedEntityContext context) {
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

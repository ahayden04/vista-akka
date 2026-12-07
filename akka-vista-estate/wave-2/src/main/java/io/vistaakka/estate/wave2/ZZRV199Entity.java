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
 *   Prefix: ZZRV | Name: ZZVITALS | ^DIC(9.4) IEN: 199 | Wave: 2
 *   Owned FileMan Files: 6 (6 with live ^DD schemas, 62 total ^DD fields) | Primary File: #120.52 (^GMRD(120.52,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-zzrv-199")
public class ZZRV199Entity extends EventSourcedEntity<ZZRV199Entity.State, ZZRV199Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("120.5:^GMR(120.5,", "120.51:^GMRD(120.51,", "120.52:^GMRD(120.52,", "120.53:^GMRD(120.53,", "120.55:^GMR(120.55,", "120.57:^GMRD(120.57,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "120.52";
  public static final int DD_FILES_TYPED = 6;
  public static final int DD_FIELDS_TYPED = 62;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("120.5", buildSchema_120_5());
    map.put("120.51", buildSchema_120_51());
    map.put("120.52", buildSchema_120_52());
    map.put("120.53", buildSchema_120_53());
    map.put("120.55", buildSchema_120_55());
    map.put("120.57", buildSchema_120_57());
    return Map.copyOf(map);
  }

  private static void addFields_120_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME VITALS TAKEN", "dateTimeVitalsTaken", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "VITAL TYPE", "vitalType", "POINTER", "0", "3", "120.51", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DATE/TIME VITALS ENTERED", "dateTimeVitalsEntered", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "5", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "ENTERED BY", "enteredBy", "POINTER", "0", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.2", "RATE", "rate", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.4", "SUPPLEMENTAL O2", "supplementalO2", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ENTERED IN ERROR", "enteredInError", "SET_OF_CODES", "2", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "ERROR ENTERED BY", "errorEnteredBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REASON ENTERED IN ERROR", "reasonEnteredInError", "MULTIPLE", "2.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUALIFIER", "qualifier", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_120_5_0(list);
    return new FileManDD.FileSchema("120.5", "GMRV VITAL MEASUREMENT", "^GMR(120.5,", List.copyOf(list));
  }

  private static void addFields_120_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "RATE", "rate", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "RATE INPUT TRANSFORM", "rateInputTransform", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RATE HELP", "rateHelp", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PCE ABBREVIATION", "pceAbbreviation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CODING SYSTEM", "codingSystem", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_120_51_0(list);
    return new FileManDD.FileSchema("120.51", "GMRV VITAL TYPE", "^GMRD(120.51,", List.copyOf(list));
  }

  private static void addFields_120_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUALIFIER", "qualifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "VITAL TYPE", "vitalType", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODING SYSTEM", "codingSystem", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_120_52_0(list);
    return new FileManDD.FileSchema("120.52", "GMRV VITAL QUALIFIER", "^GMRD(120.52,", List.copyOf(list));
  }

  private static void addFields_120_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VITAL TYPE", "vitalType", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODING SYSTEM", "codingSystem", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_120_53_0(list);
    return new FileManDD.FileSchema("120.53", "GMRV VITAL CATEGORY", "^GMRD(120.53,", List.copyOf(list));
  }

  private static void addFields_120_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "100", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMINISTRATION SCHEDULE", "administrationSchedule", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ADMINISTRATION TIMES", "administrationTimes", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FREQUENCY", "frequency", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OTHER INFORMATION", "otherInformation", "STRING", "O", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_120_55_0(list);
    return new FileManDD.FileSchema("120.55", "GMRV ORDERS", "^GMR(120.55,", List.copyOf(list));
  }

  private static void addFields_120_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUICK ORDER PROTOCOL COUNTER", "quickOrderProtocolCounter", "NUMBER", "Q0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "GMRV INITIALIZATION SWITCH", "gmrvInitializationSwitch", "NUMBER", "INIT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STOP DATE DEFAULT", "stopDateDefault", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CANCEL ON WARD TRANSFER", "cancelOnWardTransfer", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "CANCEL ON SERVICE TRANSFER", "cancelOnServiceTransfer", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.1", "ABNORMAL TEMPERATURE - HIGH", "abnormalTemperatureHigh", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.2", "ABNORMAL TEMPERATURE - LOW", "abnormalTemperatureLow", "NUMBER", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.3", "ABNORMAL PULSE - HIGH", "abnormalPulseHigh", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.4", "ABNORMAL PULSE - LOW", "abnormalPulseLow", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "ABNORMAL RESPIRATION - HIGH", "abnormalRespirationHigh", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.6", "ABNORMAL RESPIRATION - LOW", "abnormalRespirationLow", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "ABNORMAL SYSTOLIC - HIGH", "abnormalSystolicHigh", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.71", "ABNORMAL DIASTOLIC - HIGH", "abnormalDiastolicHigh", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.8", "ABNORMAL SYSTOLIC - LOW", "abnormalSystolicLow", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.81", "ABNORMAL DIASTOLIC - LOW", "abnormalDiastolicLow", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "ABNORMAL CVP - HIGH", "abnormalCvpHigh", "NUMBER", "1", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.2", "ABNORMAL CVP - LOW", "abnormalCvpLow", "NUMBER", "1", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.3", "ABNORMAL O2 SATURATION - LOW", "abnormalO2SaturationLow", "NUMBER", "1", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("999", "PHASE I COMPLETED", "phaseICompleted", "SET_OF_CODES", "PHASEI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("999.1", "PHASE II COMPLETED", "phaseIiCompleted", "SET_OF_CODES", "PHASEII", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("999.2", "PHASE II LAST RECORD", "phaseIiLastRecord", "NUMBER", "PHASEII", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_120_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_120_57_0(list);
    return new FileManDD.FileSchema("120.57", "GMRV VITALS PARAMETERS", "^GMRD(120.57,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(120.52) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String qualifier,
      String synonym,
      String masterEntryForVuid,
      String vuid,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "120.52",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("VUID", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (qualifier != null && !qualifier.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, qualifier);
      if (synonym != null && !synonym.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, synonym);
      if (masterEntryForVuid != null && !masterEntryForVuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(2, masterEntryForVuid);
      if (vuid != null && !vuid.isEmpty()) byNode.computeIfAbsent("VUID", k -> new LinkedHashMap<>()).put(1, vuid);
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
      return new State(id, "ZZRV", 199, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("zzrv-199-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("zzrv-199-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("zzrv-199-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ZZRV199Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: IBY6 | Name: IB PATCH 18 | ^DIC(9.4) IEN: 385 | Wave: 3
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 39 total ^DD fields) | Primary File: #357 (^IBE(357,)
 *   Mapped RPCs: 0 | MUMPS Routines: 19
 */
@Component(id = "vista-iby6-385")
public class IBY6385Entity extends EventSourcedEntity<IBY6385Entity.State, IBY6385Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("357:^IBE(357,", "357.94:^IBE(357.94,", "409.95:^SD(409.95,", "409.96:^SD(409.96,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "357";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 39;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("357", buildSchema_357());
    map.put("357.94", buildSchema_357_94());
    map.put("409.95", buildSchema_409_95());
    map.put("409.96", buildSchema_409_96());
    return Map.copyOf(map);
  }

  private static void addFields_357_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SIMPLEX/DUPLEX", "simplexDuplex", "SET_OF_CODES", "0", "2", "", List.of("0:SIMPLEX", "1:DUPLEX,LONG-EDGE BINDING", "2:DUPLEX,SHORT-EDGE BINDING"), false));
    list.add(new FileManDD.FieldSpec(".03", "BRIEF DESCRIPTION", "briefDescription", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "TYPE OF USE", "typeOfUse", "SET_OF_CODES", "0", "4", "", List.of("0:RESERVED FOR UTILITY", "1:OUTPATIENT ENCOUNTER FORM"), true));
    list.add(new FileManDD.FieldSpec(".05", "COMPILED?", "compiled", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES", "F:COMPILATION FAILED"), false));
    list.add(new FileManDD.FieldSpec(".06", "USE ICR?", "useIcr", "SET_OF_CODES", "0", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "TOOLKIT", "toolkit", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec(".09", "RIGHT MARGIN", "rightMargin", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "PAGE LENGTH", "pageLength", "NUMBER", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".12", "SCANNED/MANUAL DATA ENTRY", "scannedManualDataEntry", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".13", "FORM TYPE ID", "formTypeId", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PAPER SIZE", "paperSize", "SET_OF_CODES", "0", "14", "", List.of("1:LETTER (8 1/2 x 11)"), false));
    list.add(new FileManDD.FieldSpec(".15", "ORIENTATION", "orientation", "SET_OF_CODES", "0", "15", "", List.of("p:PORTRAIT"), false));
    list.add(new FileManDD.FieldSpec(".16", "TEXT SIZE", "textSize", "SET_OF_CODES", "0", "16", "", List.of("1:133 COLUMNS x 80 LINES", "2:96 COLUMNS x 72 LINES", "3:80 COLUMNS x 60 LINES"), true));
    list.add(new FileManDD.FieldSpec(".17", "VERSION", "version", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PAGE INFORMATION", "pageInformation", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODING SYSTEM UPDATES", "codingSystemUpdates", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_357_0(list);
    return new FileManDD.FileSchema("357", "ENCOUNTER FORM", "^IBE(357,", List.copyOf(list));
  }

  private static void addFields_357_94_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TERMINAL TYPE", "terminalType", "POINTER", "0", "1", "3.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINTER LANGUAGE TYPE", "printerLanguageType", "SET_OF_CODES", "0", "2", "", List.of("1:PCL5"), false));
    list.add(new FileManDD.FieldSpec(".03", "SIMPLEX", "simplex", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DUPLEX, LONG-EDGE BINDING", "duplexLongEdgeBinding", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DUPLEX, SHORT-EDGE BINDING", "duplexShortEdgeBinding", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "TCP PRINTER", "tcpPrinter", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".07", "RESET EXECUTE CODE", "resetExecuteCode", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_357_94() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_357_94_0(list);
    return new FileManDD.FileSchema("357.94", "ENCOUNTER FORM PRINTERS", "^IBE(357.94,", List.copyOf(list));
  }

  private static void addFields_409_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CLINIC", "clinic", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "BASIC DEFAULT ENCOUNTER FORM", "basicDefaultEncounterForm", "POINTER", "0", "2", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUPPLMNTL FORM - ESTBLSHED PT.", "supplmntlFormEstblshedPt", "POINTER", "0", "3", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SUPPLMNTL FORM - FIRST VISIT", "supplmntlFormFirstVisit", "POINTER", "0", "4", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "FORM W/O PATIENT DATA", "formWOPatientData", "POINTER", "0", "5", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SUPPLMNTL FORM #1 ALL PATIENTS", "supplmntlForm1AllPatients", "POINTER", "0", "6", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "RESERVED FOR FUTURE USE", "reservedForFutureUse", "POINTER", "0", "7", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SUPPLMNTL FORM #2 ALL PATIENTS", "supplmntlForm2AllPatients", "POINTER", "0", "8", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SUPPLMNTL FORM #3 ALL PATIENTS", "supplmntlForm3AllPatients", "POINTER", "0", "9", "357", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DON'T USE PCMM PROVIDERS", "donTUsePcmmProviders", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EXCLUDED REPORT", "excludedReport", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_409_95_0(list);
    return new FileManDD.FileSchema("409.95", "PRINT MANAGER CLINIC SETUP", "^SD(409.95,", List.copyOf(list));
  }

  private static void addFields_409_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "40.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REPORT", "report", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_409_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_409_96_0(list);
    return new FileManDD.FileSchema("409.96", "PRINT MANAGER DIVISION SETUP", "^SD(409.96,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(357) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String simplexDuplex,
      String briefDescription,
      String typeOfUse,
      String compiled,
      String useIcr,
      String toolkit,
      Double rightMargin,
      Double pageLength,
      Double numberOfPages,
      String scannedManualDataEntry,
      Double formTypeId,
      String paperSize,
      String orientation,
      String textSize,
      Double version,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "357",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (simplexDuplex != null && !simplexDuplex.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, simplexDuplex);
      if (briefDescription != null && !briefDescription.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, briefDescription);
      if (typeOfUse != null && !typeOfUse.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, typeOfUse);
      if (compiled != null && !compiled.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, compiled);
      if (useIcr != null && !useIcr.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, useIcr);
      if (toolkit != null && !toolkit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, toolkit);
      if (rightMargin != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(rightMargin));
      if (pageLength != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(pageLength));
      if (numberOfPages != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(numberOfPages));
      if (scannedManualDataEntry != null && !scannedManualDataEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, scannedManualDataEntry);
      if (formTypeId != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(formTypeId));
      if (paperSize != null && !paperSize.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, paperSize);
      if (orientation != null && !orientation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, orientation);
      if (textSize != null && !textSize.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, textSize);
      if (version != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(version));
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
      return new State(id, "IBY6", 385, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("iby6-385-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("iby6-385-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("iby6-385-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBY6385Entity(EventSourcedEntityContext context) {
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

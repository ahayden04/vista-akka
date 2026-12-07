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
 *   Prefix: IC | Name: PTF/DRG | ^DIC(9.4) IEN: 107 | Wave: 2
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 63 total ^DD fields) | Primary File: #80 (^ICD9()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-ic-107")
public class IC107Entity extends EventSourcedEntity<IC107Entity.State, IC107Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("80:^ICD9(", "80.1:^ICD0(", "80.2:^ICD(", "80.3:^ICM(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "80";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 63;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("80", buildSchema_80());
    map.put("80.1", buildSchema_80_1());
    map.put("80.2", buildSchema_80_2());
    map.put("80.3", buildSchema_80_3());
    return Map.copyOf(map);
  }

  private static void addFields_80_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "CODING SYSTEM", "codingSystem", "POINTER", "1", "1", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PDX EXCLUSION CODE", "pdxExclusionCode", "POINTER", "1", "11", "82.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "IDENTIFIER", "identifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "UNACCEPTABLE AS PRINCIPAL DX", "unacceptableAsPrincipalDx", "SET_OF_CODES", "1", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.4", "MDC13", "mdc13", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "MDC24", "mdc24", "SET_OF_CODES", "1", "5", "", List.of("0:PRINCIPAL DX", "1:HEAD", "2:CHEST", "3:ABDOMEN", "4:KIDNEY", "5:URINARY", "6:PELVIS", "7:UPPER LIMB", "8:LOWER LIMB"), false));
    list.add(new FileManDD.FieldSpec("1.6", "MDC25", "mdc25", "SET_OF_CODES", "1", "6", "", List.of("1:HIV INFECTION", "2:MAJOR HIV CONDITION", "3:NON-MAJOR HIV CONDITION"), false));
    list.add(new FileManDD.FieldSpec("1.7", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.8", "EXCLUDE FROM LOOKUP", "excludeFromLookup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "POA EXEMPT", "poaExempt", "SET_OF_CODES", "1", "9", "", List.of("0:Not POA Exempt", "1:POA Exempt"), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AGE LOW", "ageLow", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "AGE HIGH", "ageHigh", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ICD CODES NOT TO USE WITH", "icdCodesNotToUseWith", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ICD CODES REQUIRED WITH", "icdCodesRequiredWith", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ICD CODES NOT CC WITH", "icdCodesNotCcWith", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "STATUS", "status", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "DIAGNOSIS", "diagnosis", "MULTIPLE", "67", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION", "description", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DRG GROUPER", "drgGrouper", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "MAJOR DIAGNOSTIC CATEGORY", "majorDiagnosticCategory", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DRG DIAGNOSIS IDENTIFIER CODES", "drgDiagnosisIdentifierCodes", "MULTIPLE", "73", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "COMPLICATION/COMORBIDITY", "complicationComorbidity", "MULTIPLE", "69", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_80_0(list);
    return new FileManDD.FileSchema("80", "ICD DIAGNOSIS", "^ICD9(", List.copyOf(list));
  }

  private static void addFields_80_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "CODING SYSTEM", "codingSystem", "POINTER", "1", "1", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "IDENTIFIER", "identifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "MDC24", "mdc24", "SET_OF_CODES", "1", "5", "", List.of("1:CRANIAL", "2:LIMB", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1.7", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.8", "EXCLUDE FROM LOOKUP", "excludeFromLookup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MAJOR O.R. PROC", "majorORProc", "STRING", "M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "STATUS", "status", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "OPERATION/PROCEDURE", "operationProcedure", "MULTIPLE", "67", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION", "description", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DRG GROUPER", "drgGrouper", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DRG PROCEDURE IDENTIFIER CODES", "drgProcedureIdentifierCodes", "MULTIPLE", "73", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_80_1_0(list);
    return new FileManDD.FileSchema("80.1", "ICD OPERATION/PROCEDURE", "^ICD0(", List.copyOf(list));
  }

  private static void addFields_80_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "*SURGERY", "surgery", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "*DESCRIPTION", "description", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*WEIGHT", "weight", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*LOW TRIM(days)", "lowTrimDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "*HIGH TRIM(days)", "highTrimDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "*MDC#", "mdc", "POINTER", "0", "5", "80.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "*WEIGHT(nonAffil)", "weightNonaffil", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "*WEIGHT(IntAffil)", "weightIntaffil", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*AVG LENGTH OF STAY(days)", "avgLengthOfStayDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*LOCAL LOW TRIM(Days)", "localLowTrimDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*LOCAL HIGH TRIM(Days)", "localHighTrimDays", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*LOCAL BREAKEVEN", "localBreakeven", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "*ACTIVATION DATE", "activationDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "*INACTIVE", "inactive", "SET_OF_CODES", "0", "14", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("16", "*INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FISCAL YEAR WEIGHTS&TRIMS", "fiscalYearWeightsTrims", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "*BREAKEVEN FISCAL YEAR/QUARTER", "breakevenFiscalYearQuarter", "MULTIPLE", "BE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION (VERSIONED)", "descriptionVersioned", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "*DRG GROUPER EFFECIVE DATE", "drgGrouperEffeciveDate", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*REFERENCE", "reference", "STRING", "MC1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_80_2_0(list);
    return new FileManDD.FileSchema("80.2", "DRG", "^ICD(", List.copyOf(list));
  }

  private static void addFields_80_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISORDER/PROCEDURE", "disorderProcedure", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_80_3_0(list);
    return new FileManDD.FileSchema("80.3", "MAJOR DIAGNOSTIC CATEGORY", "^ICM(", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(80) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String codeNumber,
      String codingSystem,
      String pdxExclusionCode,
      String identifier,
      String unacceptableAsPrincipalDx,
      Double mdc13,
      String mdc24,
      String mdc25,
      String icdExpanded,
      String poaExempt,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "80",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "9"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (codeNumber != null && !codeNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, codeNumber);
      if (codingSystem != null && !codingSystem.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, codingSystem);
      if (pdxExclusionCode != null && !pdxExclusionCode.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(11, pdxExclusionCode);
      if (identifier != null && !identifier.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, identifier);
      if (unacceptableAsPrincipalDx != null && !unacceptableAsPrincipalDx.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, unacceptableAsPrincipalDx);
      if (mdc13 != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, String.valueOf(mdc13));
      if (mdc24 != null && !mdc24.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, mdc24);
      if (mdc25 != null && !mdc25.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, mdc25);
      if (icdExpanded != null && !icdExpanded.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, icdExpanded);
      if (poaExempt != null && !poaExempt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(9, poaExempt);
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
      return new State(id, "IC", 107, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ic-107-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ic-107-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ic-107-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IC107Entity(EventSourcedEntityContext context) {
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

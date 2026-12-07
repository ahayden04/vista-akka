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
 *   Prefix: DGYP | Name: PIMS V5.3 PRE-PACKET | ^DIC(9.4) IEN: 307 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 40 total ^DD fields) | Primary File: #40.8 (^DG(40.8,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-dgyp-307")
public class DGYP307Entity extends EventSourcedEntity<DGYP307Entity.State, DGYP307Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("40.8:^DG(40.8,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "40.8";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 40;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("40.8", buildSchema_40_8());
    return Map.copyOf(map);
  }

  private static void addFields_40_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUM", "num", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "INSTITUTION FILE POINTER", "institutionFilePointer", "POINTER", "0", "7", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "PRINT WRISTBANDS", "printWristbands", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EMPLOYEE HEALTH COUNTS", "employeeHealthCounts", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OUTPATIENT ONLY", "outpatientOnly", "SET_OF_CODES", "0", "3", "", List.of("1:OUTPATIENT ONLY"), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT 'AA'<96' ON G&L", "printAa96OnGL", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT 'AA' ON G&L", "printAaOnGL", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "NHCU/DOM/HOSP G&L", "nhcuDomHospGL", "SET_OF_CODES", "0", "6", "", List.of("0:COMBINED", "1:SEPARATE"), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT 1010 PRINTER", "default1010Printer", "STRING", "DEV", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DEFAULT DRUG PROFILE PRINTER", "defaultDrugProfilePrinter", "STRING", "DEV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT ROUTING SLIP PRINTER", "defaultRoutingSlipPrinter", "STRING", "DEV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "DIVISION PTF PRINTER", "divisionPtfPrinter", "STRING", "DEV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CENSUS DATE", "censusDate", "MULTIPLE", "CEN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.01", "PRF ASSIGNMENT OWNERSHIP", "prfAssignmentOwnership", "SET_OF_CODES", "PRF", "1", "", List.of("1:ENABLED", "0:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("26.02", "PRF OWNERSHIP EDITED", "prfOwnershipEdited", "DATE_FM", "PRF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.03", "PRF OWNERSHIP EDITED BY", "prfOwnershipEditedBy", "POINTER", "PRF", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.01", "ADDRESS LOCATION ON LETTERS", "addressLocationOnLetters", "SET_OF_CODES", "LTR", "1", "", List.of("1:BOTTOM", "0:TOP"), false));
    list.add(new FileManDD.FieldSpec("30.02", "OP LAB TEST START TIME", "opLabTestStartTime", "STRING", "LTR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.03", "OP EKG START TIME", "opEkgStartTime", "STRING", "LTR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.04", "OP X-RAY START TIME", "opXRayStartTime", "STRING", "LTR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.01", "DISPLAY MEANS TEST REQUIRED", "displayMeansTestRequired", "SET_OF_CODES", "MT", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35.02", "MEANS TEST TEXT", "meansTestText", "STRING", "MT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.03", "DISPLAY MEANS TEST REQ IF GUI", "displayMeansTestReqIfGui", "SET_OF_CODES", "MT", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "OP VISIT DATE", "opVisitDate", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "TREATING SPECIALTY", "treatingSpecialty", "MULTIPLE", "TS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.01", "TRACK INCOMPLETE SUMMARIES?", "trackIncompleteSummaries", "SET_OF_CODES", "DT", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.02", "DEFAULT PRIMARY PHYSICIAN", "defaultPrimaryPhysician", "SET_OF_CODES", "DT", "2", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.03", "ARE REPORTS REVIEWED?", "areReportsReviewed", "SET_OF_CODES", "DT", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.04", "DEFAULT REVIEWING PHYSICIAN", "defaultReviewingPhysician", "SET_OF_CODES", "DT", "4", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.05", "TRACK OUTPATIENT OP REPORTS?", "trackOutpatientOpReports", "SET_OF_CODES", "DT", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("100.06", "DAYS FOR DICTATION", "daysForDictation", "NUMBER", "DT", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.07", "DAYS FOR SIGNATURE", "daysForSignature", "NUMBER", "DT", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100.08", "DAYS FOR REVIEW", "daysForReview", "NUMBER", "DT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.09", "INCOMPLETE SUMMARIES MESSAGE", "incompleteSummariesMessage", "STRING", "DT", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "DEFAULT PHYS. FOR SIGNATURE", "defaultPhysForSignature", "SET_OF_CODES", "DT", "10", "", List.of("P:PRIMARY CARE PHYSICIAN", "A:ATTENDING PHYSICIAN"), true));
    list.add(new FileManDD.FieldSpec("100.2", "STD. DEFIC. FOR SHORT FORMS?", "stdDeficForShortForms", "SET_OF_CODES", "DT", "11", "", List.of("1:YES", "0:N"), true));
    list.add(new FileManDD.FieldSpec("100.3", "DEFAULT MEDICAL RECORD TYPE", "defaultMedicalRecordType", "POINTER", "DT", "12", "195.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("900.01", "RAI SUBSCRIPTION NUMBER", "raiSubscriptionNumber", "POINTER", "RAI", "1", "774", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_40_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_40_8_0(list);
    return new FileManDD.FileSchema("40.8", "MEDICAL CENTER DIVISION", "^DG(40.8,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(40.8) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String facilityNumber,
      String outpatientOnly,
      String printAa96OnGL,
      String printAaOnGL,
      String nhcuDomHospGL,
      String institutionFilePointer,
      String printWristbands,
      Double num,
      String default1010Printer,
      String defaultDrugProfilePrinter,
      String defaultRoutingSlipPrinter,
      String divisionPtfPrinter,
      String prfAssignmentOwnership,
      String prfOwnershipEdited,
      String prfOwnershipEditedBy,
      String addressLocationOnLetters,
      String opLabTestStartTime,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "40.8",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("DEV", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("DEV", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("DEV", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("DEV", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PRF", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PRF", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PRF", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("LTR", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("LTR", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (facilityNumber != null && !facilityNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, facilityNumber);
      if (outpatientOnly != null && !outpatientOnly.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, outpatientOnly);
      if (printAa96OnGL != null && !printAa96OnGL.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, printAa96OnGL);
      if (printAaOnGL != null && !printAaOnGL.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, printAaOnGL);
      if (nhcuDomHospGL != null && !nhcuDomHospGL.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, nhcuDomHospGL);
      if (institutionFilePointer != null && !institutionFilePointer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, institutionFilePointer);
      if (printWristbands != null && !printWristbands.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, printWristbands);
      if (default1010Printer != null && !default1010Printer.isEmpty()) byNode.computeIfAbsent("DEV", k -> new LinkedHashMap<>()).put(1, default1010Printer);
      if (defaultDrugProfilePrinter != null && !defaultDrugProfilePrinter.isEmpty()) byNode.computeIfAbsent("DEV", k -> new LinkedHashMap<>()).put(2, defaultDrugProfilePrinter);
      if (defaultRoutingSlipPrinter != null && !defaultRoutingSlipPrinter.isEmpty()) byNode.computeIfAbsent("DEV", k -> new LinkedHashMap<>()).put(3, defaultRoutingSlipPrinter);
      if (divisionPtfPrinter != null && !divisionPtfPrinter.isEmpty()) byNode.computeIfAbsent("DEV", k -> new LinkedHashMap<>()).put(4, divisionPtfPrinter);
      if (prfAssignmentOwnership != null && !prfAssignmentOwnership.isEmpty()) byNode.computeIfAbsent("PRF", k -> new LinkedHashMap<>()).put(1, prfAssignmentOwnership);
      if (prfOwnershipEdited != null && !prfOwnershipEdited.isEmpty()) byNode.computeIfAbsent("PRF", k -> new LinkedHashMap<>()).put(2, prfOwnershipEdited);
      if (prfOwnershipEditedBy != null && !prfOwnershipEditedBy.isEmpty()) byNode.computeIfAbsent("PRF", k -> new LinkedHashMap<>()).put(3, prfOwnershipEditedBy);
      if (addressLocationOnLetters != null && !addressLocationOnLetters.isEmpty()) byNode.computeIfAbsent("LTR", k -> new LinkedHashMap<>()).put(1, addressLocationOnLetters);
      if (opLabTestStartTime != null && !opLabTestStartTime.isEmpty()) byNode.computeIfAbsent("LTR", k -> new LinkedHashMap<>()).put(2, opLabTestStartTime);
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
      return new State(id, "DGYP", 307, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyp-307-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyp-307-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyp-307-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYP307Entity(EventSourcedEntityContext context) {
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

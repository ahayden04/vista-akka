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
 *   Prefix: XQAQ | Name: ZQUALITY ASSURANCE | ^DIC(9.4) IEN: 177 | Wave: 3
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 70 total ^DD fields) | Primary File: #740 (^QA(740,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-xqaq-177")
public class XQAQ177Entity extends EventSourcedEntity<XQAQ177Entity.State, XQAQ177Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("740:^QA(740,", "740.5:^QA(740.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "740";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 70;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("740", buildSchema_740());
    map.put("740.5", buildSchema_740_5());
    return Map.copyOf(map);
  }

  private static void addFields_740_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.01", "EWS MAIL GROUP/SERVER", "ewsMailGroupServer", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.02", "EWS DOMAIN", "ewsDomain", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.03", "NQADB MAIL GROUP/SERVER", "nqadbMailGroupServer", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.04", "NQADB DOMAIN", "nqadbDomain", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.05", "EWS LOCAL MAIL GROUP", "ewsLocalMailGroup", "POINTER", "0", "6", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.06", "MAIL GROUP (IRM)", "mailGroupIrm", "POINTER", "0", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("740.07", "IRM MAIL GROUP SWITCH", "irmMailGroupSwitch", "SET_OF_CODES", "0", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("740.99", "VERSION (QAQ)", "versionQaq", "STRING", "VER", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.01", "PEER REVIEW DAYS", "peerReviewDays", "NUMBER", "OS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.02", "MANAGEMENT REVIEW DAYS", "managementReviewDays", "NUMBER", "OS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.03", "CLINICAL WORKSHEET PART 1", "clinicalWorksheetPart1", "SET_OF_CODES", "OS", "3", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("741.04", "AUTO-PRINT CLINICAL WORKSHEET", "autoPrintClinicalWorksheet", "SET_OF_CODES", "OS", "4", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("741.05", "DEFAULT OS DEVICE", "defaultOsDevice", "STRING", "OS", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("741.06", "MIN TIME BETWEEN LOGOUT & ADM", "minTimeBetweenLogoutAdm", "NUMBER", "OS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.07", "SCHEDULED ADMISSION CLINIC", "scheduledAdmissionClinic", "MULTIPLE", "OS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.08", "SURGERY PACKAGE INSTALLED", "surgeryPackageInstalled", "SET_OF_CODES", "OS", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("741.09", "ALLOW MULT PATIENT SELECTION", "allowMultPatientSelection", "SET_OF_CODES", "OS", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("741.1", "MULTI-DIVISIONAL OS FACILITY", "multiDivisionalOsFacility", "SET_OF_CODES", "OS", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("741.11", "OS HOSPITAL DIVISION", "osHospitalDivision", "MULTIPLE", "OS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.97", "*SCREEN FILE CONVERSION DATE", "screenFileConversionDate", "DATE_FM", "QAO", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.98", "*SEVERITY CONVERSION DATE", "severityConversionDate", "DATE_FM", "QAO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("741.99", "VERSION (QAO)", "versionQao", "STRING", "VER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("742.01", "MAIL GROUP (QAN)", "mailGroupQan", "POINTER", "QAN", "1", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("742.02", "BULLETIN SENT (QAN)", "bulletinSentQan", "SET_OF_CODES", "QAN", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("742.03", "RESPONSIBLE PERSON SWITCH", "responsiblePersonSwitch", "SET_OF_CODES", "QAN", "3", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("742.04", "QM TIME FRAME", "qmTimeFrame", "NUMBER", "QAN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("742.99", "VERSION (QAN)", "versionQan", "STRING", "VER", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743.01", "DAY WEEKLY TIME FRAME BEGINS", "dayWeeklyTimeFrameBegins", "SET_OF_CODES", "QAM", "1", "", List.of("0:Sunday", "1:Monday", "2:Tuesday", "3:Wednesday", "4:Thursday", "5:Friday", "6:Saturday"), false));
    list.add(new FileManDD.FieldSpec("743.02", "MONITORING SYSTEM DEVICE", "monitoringSystemDevice", "STRING", "QAM", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("743.03", "MAX DAYS PER MANUAL AUTO RUN", "maxDaysPerManualAutoRun", "NUMBER", "QAM", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743.04", "TIME BETWEEN MANUAL AUTO RUNS", "timeBetweenManualAutoRuns", "NUMBER", "QAM", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743.05", "MANUAL AUTO RUN ALLOWED TIMES", "manualAutoRunAllowedTimes", "STRING", "QAM", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743.06", "ALLOW USE OF `[' IN GROUP EDIT", "allowUseOfInGroupEdit", "SET_OF_CODES", "QAM", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("743.99", "VERSION (QAM)", "versionQam", "STRING", "VER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("745.01", "DISPLAY ISSUE CODES?", "displayIssueCodes", "SET_OF_CODES", "QAC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("745.02", "AUTOMATIC ROC ALERT", "automaticRocAlert", "SET_OF_CODES", "QAC", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("745.99", "VERSION (QAC)", "versionQac", "STRING", "VER", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.01", "1ST ADDRESS LINE", "f747_01_1stAddressLine", "STRING", "RC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.02", "2ND ADDRESS LINE", "f747_02_2ndAddressLine", "STRING", "RC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.03", "CITY", "city", "STRING", "RC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.04", "STATE", "state", "POINTER", "RC", "4", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.05", "ZIP ", "zip", "STRING", "RC", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.06", "MAIN TELE. NO.", "mainTeleNo", "STRING", "RC", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.07", "COORD. SEC. NAME", "coordSecName", "STRING", "RC", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.08", "COORDINATOR", "coordinator", "STRING", "RC", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.09", "COORD. TELE.", "coordTele", "STRING", "RC", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.1", "PERSONNEL CHIEF", "personnelChief", "STRING", "RC", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.11", "DIRECTOR NAME", "directorName", "STRING", "RC1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.12", "APPLICANT NAME", "applicantName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.13", "PERSONNEL ROUTING SYM", "personnelRoutingSym", "STRING", "RC1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.14", "COORD. ROUTING SYM", "coordRoutingSym", "STRING", "RC1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.15", "COORD. TITLE", "coordTitle", "STRING", "RC1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.16", "FSMB DOMAIN", "fsmbDomain", "STRING", "RC1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.2", "CHIEF OF STAFF", "chiefOfStaff", "STRING", "RC1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.21", "C.O.S TELE.#", "cOSTele", "STRING", "RC1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.23", "C.O.S. ROUTING SYM", "cOSRoutingSym", "STRING", "RC1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.99", "VERSION (QAR)", "versionQar", "STRING", "VER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("748.99", "VERSION (QAP)", "versionQap", "STRING", "VER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("749", "MULTI-DIVISIONAL PAT REP FACILITY", "multiDivisionalPatRepFacility", "SET_OF_CODES", "QAC", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("750", "PAT REP HOSPITAL DIVISION", "patRepHospitalDivision", "MULTIPLE", "QAC2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("751", "MULTI-DIVISIONAL INCID REP FACILITY", "multiDivisionalIncidRepFacility", "SET_OF_CODES", "QAN", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("752", "IR HOSPITAL DIVISION", "irHospitalDivision", "MULTIPLE", "QAN2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("753", "QAC LAST RECORD", "qacLastRecord", "NUMBER", "QAC", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("754", "QAC ROLLUP TASK", "qacRollupTask", "NUMBER", "QAC", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("755", "QAN TIME REQUIRED", "qanTimeRequired", "SET_OF_CODES", "QAN", "6", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_740() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_740_0(list);
    return new FileManDD.FileSchema("740", "QUALITY ASSURANCE SITE PARAMETERS", "^QA(740,", List.copyOf(list));
  }

  private static void addFields_740_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "1", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ENTRY", "entry", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AUDIT TRAIL", "auditTrail", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_740_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_740_5_0(list);
    return new FileManDD.FileSchema("740.5", "QA AUDIT", "^QA(740.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(740) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String ewsMailGroupServer,
      String ewsDomain,
      String nqadbMailGroupServer,
      String nqadbDomain,
      String ewsLocalMailGroup,
      String mailGroupIrm,
      String irmMailGroupSwitch,
      Double number,
      String versionQaq,
      Double peerReviewDays,
      Double managementReviewDays,
      String clinicalWorksheetPart1,
      String autoPrintClinicalWorksheet,
      String defaultOsDevice,
      Double minTimeBetweenLogoutAdm,
      String surgeryPackageInstalled,
      String allowMultPatientSelection,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "740",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("VER", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("OS", ""), "8"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (ewsMailGroupServer != null && !ewsMailGroupServer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, ewsMailGroupServer);
      if (ewsDomain != null && !ewsDomain.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, ewsDomain);
      if (nqadbMailGroupServer != null && !nqadbMailGroupServer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, nqadbMailGroupServer);
      if (nqadbDomain != null && !nqadbDomain.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, nqadbDomain);
      if (ewsLocalMailGroup != null && !ewsLocalMailGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, ewsLocalMailGroup);
      if (mailGroupIrm != null && !mailGroupIrm.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, mailGroupIrm);
      if (irmMailGroupSwitch != null && !irmMailGroupSwitch.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, irmMailGroupSwitch);
      if (versionQaq != null && !versionQaq.isEmpty()) byNode.computeIfAbsent("VER", k -> new LinkedHashMap<>()).put(5, versionQaq);
      if (peerReviewDays != null) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(1, String.valueOf(peerReviewDays));
      if (managementReviewDays != null) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(2, String.valueOf(managementReviewDays));
      if (clinicalWorksheetPart1 != null && !clinicalWorksheetPart1.isEmpty()) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(3, clinicalWorksheetPart1);
      if (autoPrintClinicalWorksheet != null && !autoPrintClinicalWorksheet.isEmpty()) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(4, autoPrintClinicalWorksheet);
      if (defaultOsDevice != null && !defaultOsDevice.isEmpty()) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(5, defaultOsDevice);
      if (minTimeBetweenLogoutAdm != null) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(6, String.valueOf(minTimeBetweenLogoutAdm));
      if (surgeryPackageInstalled != null && !surgeryPackageInstalled.isEmpty()) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(7, surgeryPackageInstalled);
      if (allowMultPatientSelection != null && !allowMultPatientSelection.isEmpty()) byNode.computeIfAbsent("OS", k -> new LinkedHashMap<>()).put(8, allowMultPatientSelection);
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
      return new State(id, "XQAQ", 177, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("xqaq-177-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("xqaq-177-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("xqaq-177-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public XQAQ177Entity(EventSourcedEntityContext context) {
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

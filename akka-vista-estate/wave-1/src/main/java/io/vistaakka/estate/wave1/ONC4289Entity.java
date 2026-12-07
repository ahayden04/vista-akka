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
 *   Prefix: ONC4 | Name: ONC*2*4 PATCH INITS | ^DIC(9.4) IEN: 289 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 84 total ^DD fields) | Primary File: #160.2 (^ONCO(160.2,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-onc4-289")
public class ONC4289Entity extends EventSourcedEntity<ONC4289Entity.State, ONC4289Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("160.1:^ONCO(160.1,", "160.2:^ONCO(160.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "160.2";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 84;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("160.1", buildSchema_160_1());
    map.put("160.2", buildSchema_160_2());
    return Map.copyOf(map);
  }

  private static void addFields_160_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSPITAL NAME", "hospitalName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "C. HOSPITAL NAME", "cHospitalName", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "STREET ADDRESS", "streetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".021", "C. STREET ADDRESS", "cStreetAddress", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ZIPCODE", "zipcode", "POINTER", "0", "3", "5.11", List.of(), false));
    list.add(new FileManDD.FieldSpec(".031", "CITY,ST ZIP", "cityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".032", "C. CITY,ST ZIP", "cCityStZip", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "TR REFERENCE DATE", "trReferenceDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".041", "YEARS OF REGISTRY", "yearsOfRegistry", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "TUMOR REGISTRAR", "tumorRegistrar", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.01", "C. TUMOR REGISTRAR", "cTumorRegistrar", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.011", "TITLE-TR", "titleTr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.0111", "C. TITLE TR", "cTitleTr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "PHONE NUMBER", "phoneNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "STATE HOSPITAL NUMBER", "stateHospitalNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BASAL CELL INDICATOR", "basalCellIndicator", "SET_OF_CODES", "2", "1", "", List.of("Y:Yes - Eliminate Basal Cells", "N:No - DO NOT Eliminate Basal Cells"), false));
    list.add(new FileManDD.FieldSpec("3", "GOVERNMENT AGENCY", "governmentAgency", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LABORATORY CASEFINDING DATE", "laboratoryCasefindingDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "AUTHORIZED QA USER", "authorizedQaUser", "MULTIPLE", "QAU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DIVISION", "division", "POINTER", "1", "8", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "VISN", "visn", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "AFFILIATED DIVISION", "affiliatedDivision", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STATION NUMBER", "stationNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RADIOLOGY CASEFINDING DATE", "radiologyCasefindingDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "START DATE", "startDate", "DATE_FM", "QA", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "END DATE", "endDate", "DATE_FM", "QA", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "TOTAL CASES", "totalCases", "NUMBER", "QA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ID1", "id1", "STRING", "QA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ID2", "id2", "STRING", "QA", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ID3", "id3", "STRING", "QA", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ID4", "id4", "STRING", "QA", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PTF CASEFINDING DATE", "ptfCasefindingDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "COLLABORATIVE STAGING URL", "collaborativeStagingUrl", "STRING", "CS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NEG-REPORT", "negReport", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ID5", "id5", "STRING", "QA", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ID6", "id6", "STRING", "QA", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ID7", "id7", "STRING", "QA", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ID8", "id8", "STRING", "QA", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ID9", "id9", "STRING", "QA", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ID10", "id10", "STRING", "QA", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "FACILITY ID #", "facilityId", "POINTER", "1", "4", "160.19", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CENTRAL REGISTRY #", "centralRegistry", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "CLINICAL INDICATOR", "clinicalIndicator", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "YEAR START AJCC 4TH EDITION", "yearStartAjcc4thEdition", "SET_OF_CODES", "5", "1", "", List.of("92:1992", "93:1993"), true));
    list.add(new FileManDD.FieldSpec("40", "TOTAL#", "total", "NUMBER", "FR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BENIGN", "benign", "NUMBER", "FR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CERVIX", "cervix", "NUMBER", "FR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "LOCAL BASAL", "localBasal", "NUMBER", "FR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FOREIGN", "foreign", "NUMBER", "FR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "NONANALYTIC", "nonanalytic", "NUMBER", "FR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ANALYTIC", "analytic", "NUMBER", "FR", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "DEAD", "dead", "NUMBER", "FR", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "LIVING", "living", "NUMBER", "FR", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "%LIVING", "living2", "NUMBER", "FR", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "%DEAD", "dead2", "NUMBER", "FR", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CURRENT", "current", "NUMBER", "FR", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "%CURRENT-TOTAL", "currentTotal", "NUMBER", "FR", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "LTF", "ltf", "NUMBER", "FR", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "%LTF-TOTAL", "ltfTotal", "NUMBER", "FR", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "%CURRENT-ALIVE", "currentAlive", "NUMBER", "FR", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "%LTF-ALIVE", "ltfAlive", "NUMBER", "FR", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "SFC", "sfc", "NUMBER", "FR", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "%SFC", "sfc2", "NUMBER", "FR", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "EXTENDED VA DATASET", "extendedVaDataset", "SET_OF_CODES", "2", "2", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("60", "CC", "cc", "NUMBER", "FR", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "VACCR CASE COMPL END DATE", "vaccrCaseComplEndDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "STATE CASE COMPL END DATE", "stateCaseComplEndDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "VACCR LAST CHANGED END DATE", "vaccrLastChangedEndDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "STATE LAST CHANGED END DATE", "stateLastChangedEndDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "POSTAL CODE CONVERSION FLAG", "postalCodeConversionFlag", "SET_OF_CODES", "7", "1", "", List.of("1:Converted"), false));
    list.add(new FileManDD.FieldSpec("66", "CITY", "city", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "STATE", "state", "POINTER", "0", "13", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "COC ACCREDITATION", "cocAccreditation", "SET_OF_CODES", "7", "2", "", List.of("00:Not accredited", "01:CoC accredited"), false));
    list.add(new FileManDD.FieldSpec("69", "P100", "p100", "NUMBER", "FR", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COC ACCREDITATION TEXT", "cocAccreditationText", "WORD_PROCESSING", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "COC ACCREDITATION DATE", "cocAccreditationDate", "DATE_FM", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MAIL SERVER USER", "mailServerUser", "MULTIPLE", "SEU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "ABSTRACTOR/REGISTRAR", "abstractorRegistrar", "MULTIPLE", "REG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "MIGRATION ACCESS KEY", "migrationAccessKey", "STRING", "ACCESSKEY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "MIGRATION SERVER PATH", "migrationServerPath", "STRING", "SVPATH", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(80);
    addFields_160_1_0(list);
    return new FileManDD.FileSchema("160.1", "ONCOLOGY SITE PARAMETERS", "^ONCO(160.1,", List.copyOf(list));
  }

  private static void addFields_160_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROTECTION", "protection", "SET_OF_CODES", "0", "3", "", List.of("Y:PROTECT ENTRY FROM DELETION", "N:DO NOT PROTECT ENTRY"), true));
    list.add(new FileManDD.FieldSpec("1", "MAIN FORM BODY", "mainFormBody", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION", "description", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_160_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_160_2_0(list);
    return new FileManDD.FileSchema("160.2", "FORMS/INSTRUCTIONS", "^ONCO(160.2,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(160.2) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String protection,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "160.2",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (protection != null && !protection.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, protection);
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
      return new State(id, "ONC4", 289, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("onc4-289-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("onc4-289-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("onc4-289-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ONC4289Entity(EventSourcedEntityContext context) {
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

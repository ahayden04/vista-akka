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
 *   Prefix: PSOC | Name: OUTPATIENT PATCH (PSO*6*148) | ^DIC(9.4) IEN: 473 | Wave: 1
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 95 total ^DD fields) | Primary File: #50 (^PSDRUG()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psoc-473")
public class PSOC473Entity extends EventSourcedEntity<PSOC473Entity.State, PSOC473Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("50:^PSDRUG(", "54:^PS(54,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "50";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 95;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("50", buildSchema_50());
    map.put("54", buildSchema_54());
    return Map.copyOf(map);
  }

  private static void addFields_50_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "GENERIC NAME", "genericName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AHFS NUMBER", "ahfsNumber", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VA CLASSIFICATION", "vaClassification", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "2", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEA, SPECIAL HDLG", "deaSpecialHdlg", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAXIMUM DOSE PER DAY", "maximumDosePerDay", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STANDARD SIG", "standardSig", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FSN", "fsn", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WARNING LABEL", "warningLabel", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "NEW WARNING LABEL LIST", "newWarningLabelList", "STRING", "WARN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "GENDER SPECIFIC LBLS ON ALL RX", "genderSpecificLblsOnAllRx", "SET_OF_CODES", "WARN", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REORDER LEVEL", "reorderLevel", "NUMBER", "660", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ORDER UNIT", "orderUnit", "POINTER", "660", "2", "51.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRICE PER ORDER UNIT", "pricePerOrderUnit", "NUMBER", "660", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "NORMAL AMOUNT TO ORDER", "normalAmountToOrder", "NUMBER", "660", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "DISPENSE UNIT", "dispenseUnit", "STRING", "660", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DISPENSE UNITS PER ORDER UNIT", "dispenseUnitsPerOrderUnit", "NUMBER", "660", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRICE PER DISPENSE UNIT", "pricePerDispenseUnit", "NUMBER", "660", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SOURCE OF SUPPLY", "sourceOfSupply", "STRING", "660", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.1", "EXPIRATION DATE", "expirationDate", "DATE_FM", "660", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "LAB TEST MONITOR", "labTestMonitor", "POINTER", "CLOZ", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "MONITOR MAX DAYS", "monitorMaxDays", "NUMBER", "CLOZ", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.4", "SPECIMEN TYPE", "specimenType", "POINTER", "CLOZ", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "MONITOR ROUTINE", "monitorRoutine", "STRING", "CLOZ1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.6", "LAB MONITOR MARK", "labMonitorMark", "SET_OF_CODES", "CLOZ1", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17.7", "CLOZAPINE LAB TEST", "clozapineLabTest", "MULTIPLE", "CLOZ2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "INV ORDER UNITS", "invOrderUnits", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NATIONAL DRUG FILE ENTRY", "nationalDrugFileEntry", "POINTER", "ND", "1", "50.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "VA PRODUCT NAME", "vaProductName", "STRING", "ND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PSNDF VA PRODUCT NAME ENTRY", "psndfVaProductNameEntry", "POINTER", "ND", "3", "50.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PACKAGE SIZE", "packageSize", "POINTER", "ND", "4", "50.609", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PACKAGE TYPE", "packageType", "POINTER", "ND", "5", "50.608", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "NATIONAL DRUG CLASS", "nationalDrugClass", "POINTER", "ND", "6", "50.605", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VA DRUG CLASS CODE", "vaDrugClassCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CMOP ID", "cmopId", "STRING", "ND", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "OP EXTERNAL DISPENSE", "opExternalDispense", "SET_OF_CODES", "6", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "NATIONAL FORMULARY INDICATOR", "nationalFormularyIndicator", "SET_OF_CODES", "ND", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "NDC", "ndc", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NDC BY OUTPATIENT SITE", "ndcByOutpatientSite", "MULTIPLE", "NDCOP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "DRUG TEXT ENTRY", "drugTextEntry", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTION PROFILE MESSAGE (OP)", "actionProfileMessageOp", "STRING", "PSO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CURRENT INVENTORY", "currentInventory", "NUMBER", "660.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.095", "DT/TM DISP UNIT PRICE CHANGED", "dtTmDispUnitPriceChanged", "MULTIPLE", "950", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LOCAL NON-FORMULARY", "localNonFormulary", "SET_OF_CODES", "0", "9", "", List.of("1:N/F"), false));
    list.add(new FileManDD.FieldSpec("52", "VISN NON-FORMULARY", "visnNonFormulary", "SET_OF_CODES", "0", "11", "", List.of("1:V-N/F"), false));
    list.add(new FileManDD.FieldSpec("62.01", "DAY (nD) or DOSE (nL) LIMIT", "dayNdOrDoseNlLimit", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UNIT DOSE MED ROUTE", "unitDoseMedRoute", "POINTER", "8", "2", "51.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UNIT DOSE SCHEDULE TYPE", "unitDoseScheduleType", "SET_OF_CODES", "8", "3", "", List.of("OC:ON CALL", "O:ONE TIME", "P:PRN", "R:FILL on REQUEST"), false));
    list.add(new FileManDD.FieldSpec("62.04", "UNIT DOSE SCHEDULE", "unitDoseSchedule", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "CORRESPONDING OUTPATIENT DRUG", "correspondingOutpatientDrug", "POINTER", "8", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "APPLICATION PACKAGES' USE", "applicationPackagesUse", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "*PRIMARY DRUG", "primaryDrug", "POINTER", "2", "6", "50.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FORMULARY ALTERNATIVE", "formularyAlternative", "MULTIPLE", "65", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "MAXIMUM DAYS SUPPLY", "maximumDaysSupply", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "NUMBER", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "NCPDP DISPENSE UNIT", "ncpdpDispenseUnit", "SET_OF_CODES", "EPH", "2", "", List.of("EA:EACH", "GM:GRAMS", "ML:MILLILITERS"), true));
    list.add(new FileManDD.FieldSpec("83", "NCPDP QUANTITY MULTIPLIER", "ncpdpQuantityMultiplier", "NUMBER", "EPH", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("84", "EPHARMACY BILLABLE", "epharmacyBillable", "SET_OF_CODES", "EPH", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("85", "EPHARMACY BILLABLE (TRICARE)", "epharmacyBillableTricare", "SET_OF_CODES", "EPH", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY BILLABLE (CHAMPVA)", "epharmacyBillableChampva", "SET_OF_CODES", "EPH", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("87", "SENSITIVE DIAGNOSIS DRUG", "sensitiveDiagnosisDrug", "SET_OF_CODES", "EPH", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "MESSAGE", "message", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "RESTRICTION", "restriction", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212", "ATC CANISTER", "atcCanister", "MULTIPLE", "212", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.1", "*ATC CANISTER", "atcCanister2", "NUMBER", "8.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("212.2", "ATC MNEMONIC", "atcMnemonic", "STRING", "8.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "CMOP DISPENSE", "cmopDispense", "SET_OF_CODES", "3", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("214", "ACTIVITY LOG", "activityLog", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "QUANTITY DISPENSE MESSAGE", "quantityDispenseMessage", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "INPATIENT PHARMACY LOCATION", "inpatientPharmacyLocation", "STRING", "PSG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "AR/WS AMIS CATEGORY", "arWsAmisCategory", "SET_OF_CODES", "PSG", "2", "", List.of("0:Field 03 or 04 - Doses by Type", "1:Field 06 or 07 - Units of Issue", "2:Field 17 - Fluids and Admin Sets", "3:Field 22 - Blood Products"), false));
    list.add(new FileManDD.FieldSpec("302", "AR/WS AMIS CONVERSION NUMBER", "arWsAmisConversionNumber", "NUMBER", "PSG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "SERVICE CODE", "serviceCode", "NUMBER", "PFS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "IFCAP ITEM NUMBER", "ifcapItemNumber", "MULTIPLE", "441", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "OLD NAMES", "oldNames", "MULTIPLE", "900", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "STRENGTH", "strength", "NUMBER", "DOS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("902", "UNIT", "unit", "POINTER", "DOS", "2", "50.607", List.of(), false));
  }

  private static void addFields_50_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("903", "POSSIBLE DOSAGES", "possibleDosages", "MULTIPLE", "DOS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("904", "LOCAL POSSIBLE DOSAGE", "localPossibleDosage", "MULTIPLE", "DOS2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "CORRESPONDING INPATIENT DRUG", "correspondingInpatientDrug", "POINTER", "8", "6", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("906", "OPAI", "opai", "MULTIPLE", "OPAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("907", "RESTRICT FOR ONEVA PHARMACY", "restrictForOnevaPharmacy", "SET_OF_CODES", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608009", "MAN FINAL NODE", "manFinalNode", "MULTIPLE", "608009", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623002", "*LAB TEST MONITOR", "labTestMonitor2", "POINTER", "623002", "1", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("623003", "*MONITOR MAX DAYS", "monitorMaxDays2", "NUMBER", "623002", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623004", "*SPECIMEN TYPE", "specimenType2", "POINTER", "623002", "3", "61", List.of(), false));
    list.add(new FileManDD.FieldSpec("623008", "*MONITOR ROUTINE", "monitorRoutine2", "STRING", "623008", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_50() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(90);
    addFields_50_0(list);
    addFields_50_1(list);
    return new FileManDD.FileSchema("50", "DRUG", "^PSDRUG(", List.copyOf(list));
  }

  private static void addFields_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TEXT", "text", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WARNING MAPPING", "warningMapping", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPANISH TRANSLATION", "spanishTranslation", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_54_0(list);
    return new FileManDD.FileSchema("54", "RX CONSULT", "^PS(54,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(50) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String genericName,
      String vaClassification,
      String deaSpecialHdlg,
      Double maximumDosePerDay,
      String standardSig,
      String fsn,
      String warningLabel,
      String localNonFormulary,
      String message,
      String visnNonFormulary,
      Double number,
      String pharmacyOrderableItem,
      String newWarningLabelList,
      String genderSpecificLblsOnAllRx,
      Double reorderLevel,
      String orderUnit,
      Double pricePerOrderUnit,
      Double normalAmountToOrder,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "50",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("WARN", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("WARN", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("660", ""), "4")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (genericName != null && !genericName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, genericName);
      if (vaClassification != null && !vaClassification.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, vaClassification);
      if (deaSpecialHdlg != null && !deaSpecialHdlg.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, deaSpecialHdlg);
      if (maximumDosePerDay != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(maximumDosePerDay));
      if (standardSig != null && !standardSig.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, standardSig);
      if (fsn != null && !fsn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, fsn);
      if (warningLabel != null && !warningLabel.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, warningLabel);
      if (localNonFormulary != null && !localNonFormulary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, localNonFormulary);
      if (message != null && !message.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, message);
      if (visnNonFormulary != null && !visnNonFormulary.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, visnNonFormulary);
      if (pharmacyOrderableItem != null && !pharmacyOrderableItem.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, pharmacyOrderableItem);
      if (newWarningLabelList != null && !newWarningLabelList.isEmpty()) byNode.computeIfAbsent("WARN", k -> new LinkedHashMap<>()).put(1, newWarningLabelList);
      if (genderSpecificLblsOnAllRx != null && !genderSpecificLblsOnAllRx.isEmpty()) byNode.computeIfAbsent("WARN", k -> new LinkedHashMap<>()).put(2, genderSpecificLblsOnAllRx);
      if (reorderLevel != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(1, String.valueOf(reorderLevel));
      if (orderUnit != null && !orderUnit.isEmpty()) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(2, orderUnit);
      if (pricePerOrderUnit != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(3, String.valueOf(pricePerOrderUnit));
      if (normalAmountToOrder != null) byNode.computeIfAbsent("660", k -> new LinkedHashMap<>()).put(4, String.valueOf(normalAmountToOrder));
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
      return new State(id, "PSOC", 473, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psoc-473-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psoc-473-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psoc-473-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOC473Entity(EventSourcedEntityContext context) {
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

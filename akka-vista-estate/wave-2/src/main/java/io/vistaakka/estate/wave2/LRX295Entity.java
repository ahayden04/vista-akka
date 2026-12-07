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
 *   Prefix: LRX | Name: LAB ORDER ENTRY | ^DIC(9.4) IEN: 295 | Wave: 2
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 92 total ^DD fields) | Primary File: #69.9 (^LAB(69.9,)
 *   Mapped RPCs: 0 | MUMPS Routines: 5
 */
@Component(id = "vista-lrx-295")
public class LRX295Entity extends EventSourcedEntity<LRX295Entity.State, LRX295Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("69.9:^LAB(69.9,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "69.9";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 92;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("69.9", buildSchema_69_9());
    return Map.copyOf(map);
  }

  private static void addFields_69_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".18", "BLOOD DONOR UNIT ID PREFIX", "bloodDonorUnitIdPrefix", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "DEFAULT LAB OOS LOCATION", "defaultLabOosLocation", "POINTER", ".8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT INSTITUTION", "defaultInstitution", "POINTER", "10", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "IMMED LAB COLLECT DIV.", "immedLabCollectDiv", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BLOOD BANK DEFAULTS", "bloodBankDefaults", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "BLOOD BANK DIVISION", "bloodBankDivision", "MULTIPLE", "8.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOSPITAL SITE", "hospitalSite", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*ASK PROVIDER", "askProvider", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "QUE CH,HE,etc VERIFIED TEST(S)", "queChHeEtcVerifiedTestS", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11.1", "ASK FROZEN SECTION", "askFrozenSection", "SET_OF_CODES", "11", "1", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.2", "ASK SURG PATH DIAGNOSIS", "askSurgPathDiagnosis", "SET_OF_CODES", "11", "2", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.3", "ASK CYTOPATH DIAGNOSIS", "askCytopathDiagnosis", "SET_OF_CODES", "11", "3", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.4", "ASK EM DIAGNOSIS", "askEmDiagnosis", "SET_OF_CODES", "11", "4", "", List.of("1:YES", "0:NO", "1:yes", "0:no"), false));
    list.add(new FileManDD.FieldSpec("11.5", "QUE MICRO VERIFIED TESTS(S)", "queMicroVerifiedTestsS", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PRINT LABELS", "printLabels", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "ALLOW LAB TO ADD PATIENTS", "allowLabToAddPatients", "SET_OF_CODES", "0", "6", "", List.of("0:NO"), true));
    list.add(new FileManDD.FieldSpec("14", "CHOICE OF ACCESSION NUMBERS", "choiceOfAccessionNumbers", "SET_OF_CODES", "0", "8", "", List.of("1:ALLOWED", "0:NOT ALLOWED"), false));
    list.add(new FileManDD.FieldSpec("15", "GRACE PERIOD FOR ORDERS", "gracePeriodForOrders", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "GRACE PERIOD FOR CUMULATIVE", "gracePeriodForCumulative", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "WKLD STATS ON", "wkldStatsOn", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17.1", "*AMIS/CAP DEFAULT", "amisCapDefault", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "*GRACE PERIOD FOR STATISTICS", "gracePeriodForStatistics", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "GRACE PERIOD FOR INACTIVITY", "gracePeriodForInactivity", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DAYS BACK FOR DELTA CHECKS", "daysBackForDeltaChecks", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.913", "LAST IEN PROCESSED", "lastIenProcessed", "NUMBER", "64.9103", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.914", "LAST DATE PROCESSED", "lastDateProcessed", "DATE_FM", "64.9103", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.915", "PENDING ORDER OBS DATE", "pendingOrderObsDate", "DATE_FM", "64.9104", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.3", "LOINC HISTORICAL MAPPING DATE", "loincHistoricalMappingDate", "DATE_FM", "95", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95.31", "LOINC HISTORICAL LAST LRDFN", "loincHistoricalLastLrdfn", "NUMBER", "95", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DEFAULT BLOOD SPECIMEN", "defaultBloodSpecimen", "POINTER", "1", "1", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "DEFAULT URINE SPECIMEN", "defaultUrineSpecimen", "POINTER", "1", "2", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "DEFAULT SERUM SPECIMEN", "defaultSerumSpecimen", "POINTER", "1", "3", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "DEFAULT PLASMA SPECIMEN", "defaultPlasmaSpecimen", "POINTER", "1", "4", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "DEFAULT UNKNOWN SPECIMEN", "defaultUnknownSpecimen", "POINTER", "1", "5", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("150.1", "DEFAULT NATURE OF ORDER", "defaultNatureOfOrder", "POINTER", "OR", "1", "100.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.2", "DEFAULT DC REASON", "defaultDcReason", "POINTER", "OR", "2", "100.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("150.3", "CANCEL ON ADMIT", "cancelOnAdmit", "SET_OF_CODES", "OR", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("150.4", "CANCEL ON DISCHARGE", "cancelOnDischarge", "SET_OF_CODES", "OR", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("150.5", "CANCEL ON SPECIALTY TRANSFER", "cancelOnSpecialtyTransfer", "SET_OF_CODES", "OR", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "MICRO SURVEY REPORT DEFAULTS", "microSurveyReportDefaults", "MULTIPLE", "MIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "MICRO TREND REPORT DEFAULTS", "microTrendReportDefaults", "MULTIPLE", "MIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "MICRO REPORT FORMAT", "microReportFormat", "SET_OF_CODES", "0", "11", "", List.of("I:INTERPRETATION ONLY", "R:RESULT ONLY", "B:BOTH INTERPRETATION AND RESULT"), false));
    list.add(new FileManDD.FieldSpec("203", "MICRO DEFAULT TEMPLATE", "microDefaultTemplate", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "MICRO OTHER TEMPLATE", "microOtherTemplate", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "DOWNLOAD FULL DATA", "downloadFullData", "SET_OF_CODES", "1", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("300", "HOLD-OVER SORT URGENCY", "holdOverSortUrgency", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("301", "DEFAULT URGENCY", "defaultUrgency", "POINTER", "3", "2", "62.05", List.of(), true));
    list.add(new FileManDD.FieldSpec("302", "LABEL TYPE", "labelType", "SET_OF_CODES", "3", "3", "", List.of("1:2X5 UNEVEN", "2:ORDER # FIRST", "3:MEDLAB", "4:SITE FILE", "5:SITE DEVELOPED (VAF 10-1392)", "6:INTERMEC 1X3", "7:INTERMEC 2X1"), false));
    list.add(new FileManDD.FieldSpec("303", "LOG PRINTER FOR ROUTINE LC", "logPrinterForRoutineLc", "POINTER", "3", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "RESERVED FIELD #1", "reservedField1", "SET_OF_CODES", "3", "5", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("350", "PRINTER DIVISION", "printerDivision", "MULTIPLE", "3.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "LABEL DEVICE", "labelDevice", "MULTIPLE", "3.6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "PHLEBOTOMY ORDER CUT-OFF TIME", "phlebotomyOrderCutOffTime", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COLLECT THURSDAY ORDERS IN ", "collectThursdayOrdersIn", "NUMBER", "5", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("501", "COLLECT FRIDAYS ORDERS IN", "collectFridaysOrdersIn", "NUMBER", "5", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("502", "COLLECT SATURDAYS ORDERS IN", "collectSaturdaysOrdersIn", "NUMBER", "5", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("503", "COLLECT SUNDAYS ORDERS IN", "collectSundaysOrdersIn", "NUMBER", "5", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("504", "COLLECT MONDAYS ORDERS IN", "collectMondaysOrdersIn", "NUMBER", "5", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("505", "COLLECT TUESDAYS ORDERS IN", "collectTuesdaysOrdersIn", "NUMBER", "5", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("506", "COLLECT WEDNESDAYS ORDERS IN", "collectWednesdaysOrdersIn", "NUMBER", "5", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("507", "IGNORE HOLIDAYS", "ignoreHolidays", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("509", "EXCEPTED LOCATIONS", "exceptedLocations", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("510", "BUILDING COLLECTION LIST", "buildingCollectionList", "SET_OF_CODES", "5", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("511", "COLLECTION LIST BUILD $H", "collectionListBuildH", "STRING", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("512", "COLLECTION LIST BUILDER (DUZ)", "collectionListBuilderDuz", "NUMBER", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("513", "COLLECTION LIST TIME", "collectionListTime", "DATE_FM", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("514", "COLLECTION LIST PRINT COUNT", "collectionListPrintCount", "NUMBER", "5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("520", "DATE ROLLOVER LAST RUN", "dateRolloverLastRun", "STRING", "RO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521", "ROLLOVER RUNNING", "rolloverRunning", "SET_OF_CODES", "RO", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("530", "STANDARD LOCATIONS ONLY", "standardLocationsOnly", "SET_OF_CODES", "1", "8", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("600", "ARCHIVE DATA", "archiveData", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("601", "DEFAULT PROVIDER", "defaultProvider", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("602", "COMBINE TEST DURING ORDER", "combineTestDuringOrder", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("603", "LAST LRDFN ARCHIVE SEARCH", "lastLrdfnArchiveSearch", "NUMBER", "LRDFN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("604", "LAST PURGED LRDFN FROM ARCHIVE", "lastPurgedLrdfnFromArchive", "NUMBER", "PURGE LRDFN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("605", "TAPE NUMBER", "tapeNumber", "NUMBER", "TAPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("606", "# OF DAYS FOR ERRORS", "ofDaysForErrors", "NUMBER", "ER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("607", "DEFAULT OPT TREATING SP. ", "defaultOptTreatingSp", "POINTER", "0", "19", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("608", "LRNIGHT", "lrnight", "STRING", "NITE", "1", "", List.of(), false));
  }

  private static void addFields_69_9_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("609", "PHLEB/STOP CODE RUNNING", "phlebStopCodeRunning", "DATE_FM", "NITE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("611", "CLINIC STOP CODE", "clinicStopCode", "POINTER", "NITE", "3", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("612", "COUNTING BB WORKLOAD", "countingBbWorkload", "STRING", "NITE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("613", "URGENCY ALERT", "urgencyAlert", "POINTER", "0", "20", "62.05", List.of(), false));
    list.add(new FileManDD.FieldSpec("614", "*TRAMSMIT CLINIC STOP CODES", "tramsmitClinicStopCodes", "SET_OF_CODES", "NITE", "5", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("615", "PCE/VSIT ON", "pceVsitOn", "SET_OF_CODES", "VSIT", "1", "", List.of("0:OFF", "1:PCE/VSIT ONLY", "2:BOTH PCE/VSIT AND STOP CODES"), false));
    list.add(new FileManDD.FieldSpec("616", "COLLECT WKLD LOG FILE DATA", "collectWkldLogFileData", "SET_OF_CODES", "NITE", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("617", "PCE DEFAULT PROVIDER", "pceDefaultProvider", "POINTER", "12", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("618", "DIVISION PARAMETERS", "divisionParameters", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("619", "AP ESIG ON", "apEsigOn", "SET_OF_CODES", "15", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("620", "PANEL PROCESS DATE", "panelProcessDate", "DATE_FM", "VSIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21661", "CPRS AP DIALOG ON", "cprsApDialogOn", "SET_OF_CODES", "21661", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_69_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(92);
    addFields_69_9_0(list);
    addFields_69_9_1(list);
    return new FileManDD.FileSchema("69.9", "LABORATORY SITE", "^LAB(69.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(69.9) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String siteName,
      String askProvider,
      String queChHeEtcVerifiedTestS,
      String printLabels,
      String queMicroVerifiedTestsS,
      String allowLabToAddPatients,
      Double daysBackForDeltaChecks,
      String choiceOfAccessionNumbers,
      Double gracePeriodForOrders,
      String ignoreHolidays,
      String microReportFormat,
      Double gracePeriodForCumulative,
      Double gracePeriodForInactivity,
      String wkldStatsOn,
      String amisCapDefault,
      String defaultProvider,
      String combineTestDuringOrder,
      Double bloodDonorUnitIdPrefix,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "69.9",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (siteName != null && !siteName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, siteName);
      if (askProvider != null && !askProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, askProvider);
      if (queChHeEtcVerifiedTestS != null && !queChHeEtcVerifiedTestS.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, queChHeEtcVerifiedTestS);
      if (printLabels != null && !printLabels.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, printLabels);
      if (queMicroVerifiedTestsS != null && !queMicroVerifiedTestsS.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, queMicroVerifiedTestsS);
      if (allowLabToAddPatients != null && !allowLabToAddPatients.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, allowLabToAddPatients);
      if (daysBackForDeltaChecks != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(daysBackForDeltaChecks));
      if (choiceOfAccessionNumbers != null && !choiceOfAccessionNumbers.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, choiceOfAccessionNumbers);
      if (gracePeriodForOrders != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(gracePeriodForOrders));
      if (ignoreHolidays != null && !ignoreHolidays.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, ignoreHolidays);
      if (microReportFormat != null && !microReportFormat.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, microReportFormat);
      if (gracePeriodForCumulative != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(gracePeriodForCumulative));
      if (gracePeriodForInactivity != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(gracePeriodForInactivity));
      if (wkldStatsOn != null && !wkldStatsOn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, wkldStatsOn);
      if (amisCapDefault != null && !amisCapDefault.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, amisCapDefault);
      if (defaultProvider != null && !defaultProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, defaultProvider);
      if (combineTestDuringOrder != null && !combineTestDuringOrder.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, combineTestDuringOrder);
      if (bloodDonorUnitIdPrefix != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(bloodDonorUnitIdPrefix));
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
      return new State(id, "LRX", 295, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("lrx-295-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("lrx-295-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("lrx-295-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public LRX295Entity(EventSourcedEntityContext context) {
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

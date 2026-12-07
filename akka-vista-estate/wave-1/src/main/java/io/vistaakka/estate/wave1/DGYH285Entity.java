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
 *   Prefix: DGYH | Name: DGYH | ^DIC(9.4) IEN: 285 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 49 total ^DD fields) | Primary File: #408.21 (^DGMT(408.21,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-dgyh-285")
public class DGYH285Entity extends EventSourcedEntity<DGYH285Entity.State, DGYH285Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("408.21:^DGMT(408.21,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "408.21";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 49;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("408.21", buildSchema_408_21());
    return Map.copyOf(map);
  }

  private static void addFields_408_21_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "YEAR", "year", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PATIENT RELATION", "patientRelation", "POINTER", "0", "2", "408.12", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "RETIREMENT AND PENSION", "retirementAndPension", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VA PENSION", "vaPension", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SOCIAL SECURITY (NOT SSI)", "socialSecurityNotSsi", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "U.S. CIVIL SERVICE", "uSCivilService", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "U.S. RAILROAD RETIREMENT", "uSRailroadRetirement", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "MILITARY RETIREMENT", "militaryRetirement", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "UNEMPLOYMENT COMPENSATION", "unemploymentCompensation", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "OTHER RETIREMENT", "otherRetirement", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TOTAL INCOME FROM EMPLOYMENT", "totalIncomeFromEmployment", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "INTEREST, DIVIDEND, OR ANNUITY", "interestDividendOrAnnuity", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "WORKERS COMP. OR BLACK LUNG", "workersCompOrBlackLung", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "ALL OTHER INCOME", "allOtherIncome", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "COPIED DATA", "copiedData", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "SPOUSE VA DISABILITY/COMP", "spouseVaDisabilityComp", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "COURT MANDATED", "courtMandated", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "YEARS ESTIMATED TAXABLE INCOME", "yearsEstimatedTaxableIncome", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "ADJUSTED MEDICAL EXPENSES", "adjustedMedicalExpenses", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "FUNERAL AND BURIAL EXPENSES", "funeralAndBurialExpenses", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "EDUCATIONAL EXPENSES", "educationalExpenses", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "RENT/MORTGAGE", "rentMortgage", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "UTILITIES", "utilities", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "CAR PAYMENT", "carPayment", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "FOOD", "food", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "COURT-ORDERED PAYMENTS", "courtOrderedPayments", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "INSURANCE", "insurance", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "TAXES", "taxes", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "TAXES (PROPERTY,PERSONAL)", "taxesPropertyPersonal", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "GROSS MEDICAL EXPENSES", "grossMedicalExpenses", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CASH, AMOUNTS IN BANK ACCOUNTS", "cashAmountsInBankAccounts", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "STOCKS AND BONDS", "stocksAndBonds", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "REAL PROPERTY", "realProperty", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "OTHER PROPERTY OR ASSETS", "otherPropertyOrAssets", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "DEBTS", "debts", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "RESIDENCE", "residence", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "OTHER RESIDENCES/LAND/FARM", "otherResidencesLandFarm", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "VEHICLE(S)", "vehicleS", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "OTHER LIQUID ASSETS", "otherLiquidAssets", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "*ANNUAL MEANS TEST", "annualMeansTest", "POINTER", "MT", "1", "408.31", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "TOTAL SPOUSE INCOME", "totalSpouseIncome", "NUMBER", "TOT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "TOTAL SPOUSE NET WORTH", "totalSpouseNetWorth", "NUMBER", "TOT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "TOTAL CHILDREN INCOME", "totalChildrenIncome", "NUMBER", "TOT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "TOTAL CHILDREN NET WORTH", "totalChildrenNetWorth", "NUMBER", "TOT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "TOTAL VETERAN STOCKS, BONDS", "totalVeteranStocksBonds", "NUMBER", "TOT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ENTERED BY", "enteredBy", "POINTER", "USR", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "ENTERED ON", "enteredOn", "DATE_FM", "USR", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST EDITED BY", "lastEditedBy", "POINTER", "USR", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("104", "LAST EDITED ON", "lastEditedOn", "DATE_FM", "USR", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_408_21() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(49);
    addFields_408_21_0(list);
    return new FileManDD.FileSchema("408.21", "INDIVIDUAL ANNUAL INCOME", "^DGMT(408.21,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(408.21) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String year,
      String patientRelation,
      Double retirementAndPension,
      Double vaPension,
      Double socialSecurityNotSsi,
      Double uSCivilService,
      Double uSRailroadRetirement,
      Double militaryRetirement,
      Double unemploymentCompensation,
      Double otherRetirement,
      Double totalIncomeFromEmployment,
      Double interestDividendOrAnnuity,
      Double workersCompOrBlackLung,
      Double allOtherIncome,
      String copiedData,
      Double spouseVaDisabilityComp,
      Double courtMandated,
      Double yearsEstimatedTaxableIncome,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "408.21",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "21")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (year != null && !year.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, year);
      if (patientRelation != null && !patientRelation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patientRelation);
      if (retirementAndPension != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(retirementAndPension));
      if (vaPension != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(vaPension));
      if (socialSecurityNotSsi != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(socialSecurityNotSsi));
      if (uSCivilService != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(uSCivilService));
      if (uSRailroadRetirement != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(uSRailroadRetirement));
      if (militaryRetirement != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(militaryRetirement));
      if (unemploymentCompensation != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, String.valueOf(unemploymentCompensation));
      if (otherRetirement != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, String.valueOf(otherRetirement));
      if (totalIncomeFromEmployment != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, String.valueOf(totalIncomeFromEmployment));
      if (interestDividendOrAnnuity != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, String.valueOf(interestDividendOrAnnuity));
      if (workersCompOrBlackLung != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, String.valueOf(workersCompOrBlackLung));
      if (allOtherIncome != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(allOtherIncome));
      if (copiedData != null && !copiedData.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, copiedData);
      if (spouseVaDisabilityComp != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, String.valueOf(spouseVaDisabilityComp));
      if (courtMandated != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, String.valueOf(courtMandated));
      if (yearsEstimatedTaxableIncome != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(21, String.valueOf(yearsEstimatedTaxableIncome));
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
      return new State(id, "DGYH", 285, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dgyh-285-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dgyh-285-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dgyh-285-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DGYH285Entity(EventSourcedEntityContext context) {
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

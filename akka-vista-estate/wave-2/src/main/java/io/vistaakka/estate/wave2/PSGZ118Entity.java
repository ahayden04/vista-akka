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
 *   Prefix: PSGZ | Name: INPATIENT AUTO REPLENISH | ^DIC(9.4) IEN: 118 | Wave: 2
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 61 total ^DD fields) | Primary File: #58.1 (^PSI(58.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psgz-118")
public class PSGZ118Entity extends EventSourcedEntity<PSGZ118Entity.State, PSGZ118Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("58.1:^PSI(58.1,", "58.16:^PSI(58.16,", "58.17:^PSI(58.17,", "58.19:^PSI(58.19,", "58.2:^PSI(58.2,", "58.3:^PSI(58.3,", "59.4:^PS(59.4,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "58.1";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 61;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("58.1", buildSchema_58_1());
    map.put("58.16", buildSchema_58_16());
    map.put("58.17", buildSchema_58_17());
    map.put("58.19", buildSchema_58_19());
    map.put("58.2", buildSchema_58_2());
    map.put("58.3", buildSchema_58_3());
    map.put("59.4", buildSchema_59_4());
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

  private static void addFields_58_16_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE DESCRIPTION", "typeDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_16() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_58_16_0(list);
    return new FileManDD.FileSchema("58.16", "AOU INVENTORY TYPE", "^PSI(58.16,", List.copyOf(list));
  }

  private static void addFields_58_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM ADDRESS CODE", "itemAddressCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "CODE EXPANSION", "codeExpansion", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_58_17_0(list);
    return new FileManDD.FileSchema("58.17", "AOU ITEM LOCATION", "^PSI(58.17,", List.copyOf(list));
  }

  private static void addFields_58_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ID", "id", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME FOR INVENTORY", "dateTimeForInventory", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "AREA OF USE", "areaOfUse", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PERSON DOING INVENTORY", "personDoingInventory", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DAY OF WEEK", "dayOfWeek", "SET_OF_CODES", "0", "2", "", List.of("MON:MONDAY", "TUE:TUESDAY", "WED:WEDNESDAY", "THU:THURSDAY", "FRI:FRIDAY", "SAT:SATURDAY", "SUN:SUNDAY"), false));
    list.add(new FileManDD.FieldSpec("3", "INVENTORY GROUP", "inventoryGroup", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_58_19_0(list);
    return new FileManDD.FileSchema("58.19", "PHARMACY AOU INVENTORY", "^PSI(58.19,", List.copyOf(list));
  }

  private static void addFields_58_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AREA OF USE (AOU)", "areaOfUseAou", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "GROUP DESCRIPTION", "groupDescription", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NARCOTIC AREA OF USE (NAOU)", "narcoticAreaOfUseNaou", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_58_2_0(list);
    return new FileManDD.FileSchema("58.2", "AOU INVENTORY GROUP", "^PSI(58.2,", List.copyOf(list));
  }

  private static void addFields_58_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ITEM", "item", "POINTER", "0", "1", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AOU", "aou", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_58_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_58_3_0(list);
    return new FileManDD.FileSchema("58.3", "PHARMACY BACKORDER", "^PSI(58.3,", List.copyOf(list));
  }

  private static void addFields_59_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*RELATED INSTITUTION", "relatedInstitution", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*DAYS UNTIL STOP DATE/TIME", "daysUntilStopDateTime", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*SAME STOP DATE ON ALL ORDERS", "sameStopDateOnAllOrders", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "MERGE INV. SHEET AND PICK LIST", "mergeInvSheetAndPickList", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.5", "AR/WS AMIS FLAG", "arWsAmisFlag", "SET_OF_CODES", "0", "25", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT RETURN COLUMNS?", "printReturnColumns", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.5", "IS SITE SELECTABLE FOR AR/WS?", "isSiteSelectableForArWs", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.6", "PROMPT FOR BAR CODES?", "promptForBarCodes", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "*TIME OF DAY THAT ORDERS STOP", "timeOfDayThatOrdersStop", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "*START TIME FOR 24 HOUR MAR", "startTimeFor24HourMar", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "*STOP TIME FOR MAR", "stopTimeForMar", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*LABELS", "labels", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "*DAYS NEW LABELS LAST", "daysNewLabelsLast", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*FIRST LABEL FOR NURSING", "firstLabelForNursing", "SET_OF_CODES", "0", "12", "", List.of("0:NOT UNTIL NURSE VERIFICATION", "1:BOTH INSTANCES", "2:AT ORDER ENTRY"), false));
    list.add(new FileManDD.FieldSpec("13", "*CANCEL ON WARD TRANSFER", "cancelOnWardTransfer", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "*CANCEL ON SERVICE TRANSFER", "cancelOnServiceTransfer", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "*AUTO NURSE VERIFY", "autoNurseVerify", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "*AUTO PHARMACIST VERIFY", "autoPharmacistVerify", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "*PICK LIST - ROOM/BED SORT", "pickListRoomBedSort", "SET_OF_CODES", "5", "1", "", List.of("0:ROOM-BED", "1:BED-ROOM"), false));
    list.add(new FileManDD.FieldSpec("18", "*PICK LIST - OMIT WARD SORT", "pickListOmitWardSort", "SET_OF_CODES", "5", "2", "", List.of("0:NO (SORT BY WARD)", "1:YES (DO NOT SORT BY WARD)"), false));
    list.add(new FileManDD.FieldSpec("19", "*PICK LIST - OMIT ROOM-BED SORT", "pickListOmitRoomBedSort", "SET_OF_CODES", "5", "3", "", List.of("1:YES (DO NOT SORT BY ROOM-BED)", "0:NO (SORT BY ROOM-BED)"), false));
    list.add(new FileManDD.FieldSpec("20", "*FIRST LABEL FOR PHARMACY", "firstLabelForPharmacy", "SET_OF_CODES", "0", "16", "", List.of("0:NOT UNTIL PHARMACY VERIFICATION", "2:AT ORDER ENTRY ONLY", "1:BOTH INSTANCES"), false));
    list.add(new FileManDD.FieldSpec("21", "*ORDER ENTRY PROCESS", "orderEntryProcess", "SET_OF_CODES", "0", "21", "", List.of("0:REGULAR", "1:ABBREVIATED", "2:WARD"), false));
    list.add(new FileManDD.FieldSpec("22", "*PICK LIST - FORM FEED/PATIENT", "pickListFormFeedPatient", "SET_OF_CODES", "5", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("23", "*DEFAULT LABEL PRINTER", "defaultLabelPrinter", "STRING", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "*'SELF MED' IN ORDER ENTRY", "selfMedInOrderEntry", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "*PRE-EXCHANGE ENVELOPES", "preExchangeEnvelopes", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "*PICK LIST - FORM FEED/WARD", "pickListFormFeedWard", "SET_OF_CODES", "5", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "*PICK LIST - LINES ON FORM FEED", "pickListLinesOnFormFeed", "SET_OF_CODES", "5", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "*ALLOWABLE CLERK/TECH ACTIONS", "allowableClerkTechActions", "SET_OF_CODES", "0", "28", "", List.of("0:'MARK' ACTIVE ORDERS ONLY", "1:TAKE ACTION ON ACTIVE ORDERS"), false));
    list.add(new FileManDD.FieldSpec("29", "*INPATIENT PROFILE ORDER SORT", "inpatientProfileOrderSort", "SET_OF_CODES", "0", "29", "", List.of("0:MEDICATION NAME", "1:START DATE OF ORDER"), false));
    list.add(new FileManDD.FieldSpec("30", "*PRINT PROFILE IN ORDER ENTRY", "printProfileInOrderEntry", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "IS SITE SELECTABLE FOR CS?", "isSiteSelectableForCs", "SET_OF_CODES", "0", "31", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "DEFAULT WS REQUESTS PRINTER", "defaultWsRequestsPrinter", "POINTER", "0", "32", "3.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_59_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_59_4_0(list);
    return new FileManDD.FileSchema("59.4", "INPATIENT SITE", "^PS(59.4,", List.copyOf(list));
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
      return new State(id, "PSGZ", 118, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psgz-118-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psgz-118-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psgz-118-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSGZ118Entity(EventSourcedEntityContext context) {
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

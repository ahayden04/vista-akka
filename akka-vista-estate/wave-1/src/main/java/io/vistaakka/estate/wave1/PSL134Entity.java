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
 *   Prefix: PSL | Name: OUTPATIENT PHARMACY 4\" LABEL | ^DIC(9.4) IEN: 134 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 83 total ^DD fields) | Primary File: #59 (^PS(59,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psl-134")
public class PSL134Entity extends EventSourcedEntity<PSL134Entity.State, PSL134Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("59:^PS(59,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "59";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 83;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("59", buildSchema_59());
    return Map.copyOf(map);
  }

  private static void addFields_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILING FRANK STREET ADDRESS", "mailingFrankStreetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA CODE", "areaCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PHONE NUMBER", "phoneNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAILING FRANK ZIP+4 CODE", "mailingFrankZip4Code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SITE NUMBER", "siteNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "MAILING FRANK CITY", "mailingFrankCity", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAILING FRANK STATE", "mailingFrankState", "POINTER", "0", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".081", "MAILING COMMENTS", "mailingComments", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HOLD FUNCTION?", "holdFunction", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".091", "SUSPENSE FUNCTION?", "suspenseFunction", "SET_OF_CODES", "1", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCEL DRUG IN SAME CLASS", "cancelDrugInSameClass", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".111", "REFILL INACTIVE DRUG RXS", "refillInactiveDrugRxs", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".112", "ASK METHOD OF PICKUP", "askMethodOfPickup", "SET_OF_CODES", "1", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".113", "PASS MEDS ON PROFILE", "passMedsOnProfile", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".114", "PROFILE `SORT BY' DEFAULT", "profileSortByDefault", "SET_OF_CODES", "1", "14", "", List.of("0:DATE", "1:CLASS", "2:MEDICATION"), false));
    list.add(new FileManDD.FieldSpec(".115", "COPIES ON NEW", "copiesOnNew", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".116", "DRUG CHECK FOR CLERK", "drugCheckForClerk", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".117", "FEE BASIS SUPPORT", "feeBasisSupport", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".118", "MULTI RX REQUEST FORM", "multiRxRequestForm", "SET_OF_CODES", "1", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".119", "BARCODES ON REQUEST FORMS", "barcodesOnRequestForms", "SET_OF_CODES", "1", "19", "", List.of("0:REFILL REQUEST ONLY", "1:MULTI RX REQUEST ONLY", "2:BOTH"), false));
    list.add(new FileManDD.FieldSpec(".1191", "BARCODES ON ACTION PROFILES", "barcodesOnActionProfiles", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "VERIFICATION", "verification", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".121", "DISPLAY GROUP", "displayGroup", "POINTER", "1", "20", "59.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "SCREEN PROFILES", "screenProfiles", "SET_OF_CODES", "1", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".123", "EDIT PATIENT DATA", "editPatientData", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "EDIT DRUG", "editDrug", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "RENEWING RX'S ALLOWED", "renewingRxSAllowed", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "PASS MEDS CANCEL", "passMedsCancel", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO SUSPEND", "autoSuspend", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "SHALL COMPUTER ASSIGN RX #S", "shallComputerAssignRxS", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "PROFILE WITH NEW PRESCRIPTIONS", "profileWithNewPrescriptions", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SLAVED LABEL PRINTING", "slavedLabelPrinting", "SET_OF_CODES", "1", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".51", "METHADONE PROGRAM", "methadoneProgram", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".52", "METHADONE DRUG", "methadoneDrug", "POINTER", "5", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "*SITE DEA NUMBER", "siteDeaNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*SITE (NATIONAL NAME)", "siteNationalName", "POINTER", "SAND", "2", "736", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS TO PULL SUSP LOCAL NON-CS", "daysToPullSuspLocalNonCs", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "DAYS TO PULL SUSP CMOP CS", "daysToPullSuspCmopCs", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "RECENTLY DC'D/EXPIRED DAYS", "recentlyDcDExpiredDays", "NUMBER", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "DAYS TO PULL SUSP LOCAL CS", "daysToPullSuspLocalCs", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "DAYS TO PULL SUSP CMOP NON-CS", "daysToPullSuspCmopNonCs", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NEW LABEL STOCK", "newLabelStock", "SET_OF_CODES", "1", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.2", "PROC TEL REFILLS ALL DIVISIONS", "procTelRefillsAllDivisions", "SET_OF_CODES", "RF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXTERNAL INTERFACE", "externalInterface", "SET_OF_CODES", "1", "30", "", List.of("0:INTERFACE TURNED OFF", "1:SEND ALL ORDERS AND PRINT LABEL", "2:SEND ALL ORDERS AND DON'T PRINT LABEL", "3:SEND MARKED ORDERS AND DON'T PRINT", "4:SEND MARKED ORDERS AND PRINT LABEL"), false));
    list.add(new FileManDD.FieldSpec("6", "BLANK LABEL BETWEEN PATIENTS", "blankLabelBetweenPatients", "SET_OF_CODES", "1", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "VERIFYING PHARMACIST ON LABELS", "verifyingPharmacistOnLabels", "SET_OF_CODES", "1", "32", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "CPRS ORDERING INSTITUTION", "cprsOrderingInstitution", "MULTIPLE", "INI1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ERX CLINIC", "defaultErxClinic", "POINTER", "10", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "ERX DEFAULT LOOKBACK DAYS", "erxDefaultLookbackDays", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "INI", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "NPI INSTITUTION", "npiInstitution", "POINTER", "INI", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "AUTOMATED DISPENSE", "automatedDispense", "SET_OF_CODES", "DISP", "1", "", List.of("0:Less than V2.4", "2.4:HL7 V.2.4"), false));
    list.add(new FileManDD.FieldSpec("105.1", "FILE RELEASE DATE/TIME", "fileReleaseDateTime", "SET_OF_CODES", "DISP", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("105.2", "ENABLE MASTER FILE UPDATE", "enableMasterFileUpdate", "SET_OF_CODES", "DISP", "3", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "SCRIPTALK DEVICE", "scriptalkDevice", "POINTER", "STALK", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.1", "SCRIPTALK AUTO-PRINT SETTINGS", "scriptalkAutoPrintSettings", "SET_OF_CODES", "STALK", "2", "", List.of("A:AUTO PRINT", "M:MANUAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("107.2", "SCRIPTALK PRINTER TYPE", "scriptalkPrinterType", "SET_OF_CODES", "STALK", "3", "", List.of("2:2K LABEL", "10:10K LABEL"), false));
    list.add(new FileManDD.FieldSpec("107.3", "VOID OTHER LABELS", "voidOtherLabels", "SET_OF_CODES", "STALK", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("109", "LABEL/PROFILE MONITOR MAX", "labelProfileMonitorMax", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "FDA MED GUIDE PRINT SERVER URL", "fdaMedGuidePrintServerUrl", "STRING", "FDAS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "FDA MED GUIDE PRINTER", "fdaMedGuidePrinter", "MULTIPLE", "FDA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "NARCOTICS NUMBERED DIFFERENTLY", "narcoticsNumberedDifferently", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1001", "NARCOTIC LOWER BOUND", "narcoticLowerBound", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002", "NARCOTIC UPPER BOUND", "narcoticUpperBound", "NUMBER", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002.1", "LAST NARCOTIC NUMBER ISSUED", "lastNarcoticNumberIssued", "NUMBER", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "IB SERVICE/SECTION", "ibServiceSection", "POINTER", "IB", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "NARRATIVE FOR COPAY DOCUMENT", "narrativeForCopayDocument", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1005", "NARRATIVE REFILLABLE RX", "narrativeRefillableRx", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1006", "NARRATIVE NON-REFILLABLE RX", "narrativeNonRefillableRx", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1007", "CHARGE LOCATION", "chargeLocation", "POINTER", "PFS", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1008", "NCPDP NUMBER", "ncpdpNumber", "STRING", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "PRESCRIPTION # LOWER BOUND", "prescriptionLowerBound", "NUMBER", "8", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "PRESCRIPTION # UPPER BOUND", "prescriptionUpperBound", "NUMBER", "8", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "LAST PRESCRIPTION # ISSUED", "lastPrescriptionIssued", "NUMBER", "8", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2004", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "LOGICAL LINK", "logicalLink", "POINTER", "8", "4", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "DISPENSE DNS NAME", "dispenseDnsName", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2007", "DISPENSE DNS PORT", "dispenseDnsPort", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "DISPENSING SYSTEM PRINTER", "dispensingSystemPrinter", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static void addFields_59_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2030", "PROCESS AUTO REFILLS FOR INPAT", "processAutoRefillsForInpat", "SET_OF_CODES", "RF", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2035", "PROCESS AUTO REFILLS FOR CNH", "processAutoRefillsForCnh", "SET_OF_CODES", "RF", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3001", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "9", "2", "", List.of("1:ON", "0:OFF"), false));
  }

  private static FileManDD.FileSchema buildSchema_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(83);
    addFields_59_0(list);
    addFields_59_1(list);
    return new FileManDD.FileSchema("59", "OUTPATIENT SITE", "^PS(59,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(59) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String mailingFrankStreetAddress,
      Double areaCode,
      String phoneNumber,
      String mailingFrankZip4Code,
      String siteNumber,
      String mailingFrankCity,
      String mailingFrankState,
      Double labelProfileMonitorMax,
      String mailingComments,
      String holdFunction,
      String suspenseFunction,
      String cancelDrugInSameClass,
      String refillInactiveDrugRxs,
      String askMethodOfPickup,
      String passMedsOnProfile,
      String profileSortByDefault,
      String copiesOnNew,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "59",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("9", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "23"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "24"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "15"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (mailingFrankStreetAddress != null && !mailingFrankStreetAddress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, mailingFrankStreetAddress);
      if (areaCode != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(areaCode));
      if (phoneNumber != null && !phoneNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, phoneNumber);
      if (mailingFrankZip4Code != null && !mailingFrankZip4Code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, mailingFrankZip4Code);
      if (siteNumber != null && !siteNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, siteNumber);
      if (mailingFrankCity != null && !mailingFrankCity.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, mailingFrankCity);
      if (mailingFrankState != null && !mailingFrankState.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, mailingFrankState);
      if (labelProfileMonitorMax != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(labelProfileMonitorMax));
      if (mailingComments != null && !mailingComments.isEmpty()) byNode.computeIfAbsent("9", k -> new LinkedHashMap<>()).put(1, mailingComments);
      if (holdFunction != null && !holdFunction.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(23, holdFunction);
      if (suspenseFunction != null && !suspenseFunction.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(24, suspenseFunction);
      if (cancelDrugInSameClass != null && !cancelDrugInSameClass.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(10, cancelDrugInSameClass);
      if (refillInactiveDrugRxs != null && !refillInactiveDrugRxs.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(11, refillInactiveDrugRxs);
      if (askMethodOfPickup != null && !askMethodOfPickup.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(12, askMethodOfPickup);
      if (passMedsOnProfile != null && !passMedsOnProfile.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(13, passMedsOnProfile);
      if (profileSortByDefault != null && !profileSortByDefault.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(14, profileSortByDefault);
      if (copiesOnNew != null && !copiesOnNew.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(15, copiesOnNew);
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
      return new State(id, "PSL", 134, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psl-134-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psl-134-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psl-134-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSL134Entity(EventSourcedEntityContext context) {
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

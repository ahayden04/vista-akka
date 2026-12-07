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
 *   Prefix: PSOA | Name: OUTPATIENT PHARMACY ARCHIVING | ^DIC(9.4) IEN: 116 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 55 total ^DD fields) | Primary File: #55 (^PS(55,)
 *   Mapped RPCs: 0 | MUMPS Routines: 39
 */
@Component(id = "vista-psoa-116")
public class PSOA116Entity extends EventSourcedEntity<PSOA116Entity.State, PSOA116Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("52.8:^PSOARC(", "55:^PS(55,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "55";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 55;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("52.8", buildSchema_52_8());
    map.put("55", buildSchema_55());
    return Map.copyOf(map);
  }

  private static void addFields_52_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "POINTER", "0", "1", "52", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT #", "patient", "POINTER", "0", "2", "2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_52_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_52_8_0(list);
    return new FileManDD.FileSchema("52.8", "PHARMACY ARCHIVE", "^PSOARC(", List.copyOf(list));
  }

  private static void addFields_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CAP", "cap", "SET_OF_CODES", "0", "2", "", List.of("1:NON-SAFETY", "0:SAFETY"), false));
    list.add(new FileManDD.FieldSpec(".03", "MAIL", "mail", "SET_OF_CODES", "0", "3", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR MAIL", "4:LOCAL - CERTIFIED MAIL"), false));
    list.add(new FileManDD.FieldSpec(".04", "DIALYSIS PATIENT", "dialysisPatient", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".05", "MAIL STATUS EXPIRATION DATE", "mailStatusExpirationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "FIRST SERVICE DATE", "firstServiceDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "ACTUAL/HISTORICAL FLAG", "actualHistoricalFlag", "SET_OF_CODES", "0", "8", "", List.of("A:ACTUAL", "H:HISTORICAL"), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "PS", "1", "53", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "COMMUNITY NURSING HOME", "communityNursingHome", "SET_OF_CODES", "40", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.1", "NURSING HOME CONTRACT", "nursingHomeContract", "SET_OF_CODES", "40", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("40.2", "LAST DATE OF CONTRACT", "lastDateOfContract", "DATE_FM", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "RESPITE PATIENT START DATE", "respitePatientStartDate", "DATE_FM", "40", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41.1", "RESPITE PATIENT END DATE", "respitePatientEndDate", "DATE_FM", "40", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ACTIVE SCRIPTS", "activeScripts", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PRESCRIPTION PROFILE", "prescriptionProfile", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.1", "RX UPDATE", "rxUpdate", "SET_OF_CODES", "0", "6", "", List.of("0:Nothing updated", "1:Data movement complete", "2:Backfill complete"), false));
    list.add(new FileManDD.FieldSpec("52.2", "NON-VA MEDS", "nonVaMeds", "MULTIPLE", "NVA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CLOZAPINE REGISTRATION NUMBER", "clozapineRegistrationNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "CLOZAPINE STATUS", "clozapineStatus", "SET_OF_CODES", "SAND", "2", "", List.of("P:PRE-TREATMENT", "A:ACTIVE TREATMENT", "H:TREATMENT ON HOLD", "D:DISCONTINUED"), false));
    list.add(new FileManDD.FieldSpec("55", "DATE OF LAST CLOZAPINE RX", "dateOfLastClozapineRx", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "DEMOGRAPHICS SENT", "demographicsSent", "SET_OF_CODES", "SAND", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "RESPONSIBLE PROVIDER", "responsibleProvider", "POINTER", "SAND", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "REGISTRATION DATE", "registrationDate", "DATE_FM", "SAND", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "UNIT DOSE", "unitDose", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.01", "UD DEFAULT STOP DATE/TIME", "udDefaultStopDateTime", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.02", "UD PROVIDER", "udProvider", "POINTER", "5.1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.03", "UD LAST ADMISSION DATE", "udLastAdmissionDate", "DATE_FM", "5.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.04", "UD LAST TRANSFER DATE", "udLastTransferDate", "DATE_FM", "5.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.05", "UD LAST DISCHARGE DATE", "udLastDischargeDate", "DATE_FM", "5.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.06", "UD EXP UP-DATE", "udExpUpDate", "DATE_FM", "5.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.07", "UD HOLD FLAG", "udHoldFlag", "SET_OF_CODES", "5.1", "7", "", List.of("0:ORDERS NOT ON HOLD", "1:ORDERS ON HOLD", "2:ORDERS AUTOMATICALLY PLACED ON HOLD"), false));
    list.add(new FileManDD.FieldSpec("62.08", "UD DISCHARGE FLAG", "udDischargeFlag", "SET_OF_CODES", "5.1", "8", "", List.of("1:PATIENT HAS BEEN DISCHARGED"), false));
    list.add(new FileManDD.FieldSpec("62.1", "COMMENTS", "comments", "WORD_PROCESSING", "5.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.11", "HOLD REASON", "holdReason", "STRING", "5.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.16", "*LAST UD ORDER CONVERTED TO V4", "lastUdOrderConvertedToV4", "STRING", "5.1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.2", "INPATIENT NARRATIVE", "inpatientNarrative", "STRING", "5.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "*UD STOP DATE", "udStopDate", "DATE_FM", "5.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PATIENT COMMENT", "patientComment", "MULTIPLE", "PC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "*NO. OF IV ORDERS", "noOfIvOrders", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "IV", "iv", "MULTIPLE", "IV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ARCHIVE DATE", "archiveDate", "MULTIPLE", "ARC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "*LAST ADMISSION NUMBER", "lastAdmissionNumber", "STRING", "IVD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "*LAST SERVICE", "lastService", "SET_OF_CODES", "IVD", "2", "", List.of("M:MEDICINE", "S:SURGERY", "P:PSYCHIATRY", "NH:NHCU", "NE:NEUROLOGY", "I:INTERMIDIATE MED", "R:REHAB MEDICINE", "SCI:SPINAL CORD INJURY", "D:DOMICILLARY", "B:BLIND REHAB"), false));
    list.add(new FileManDD.FieldSpec("102.2", "*LAST INTERWARD TRANSFER", "lastInterwardTransfer", "NUMBER", "IVD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "*LAST IV ORDER CONVERTED (4.0)", "lastIvOrderConverted40", "NUMBER", "5.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", " CONVERSION COMPLETED?", "conversionCompleted", "SET_OF_CODES", "5.1", "11", "", List.of("1:VERSION 5", "2:POE", "3:IV VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("105", "BCMA ID", "bcmaId", "MULTIPLE", "IVBCMA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "OTHER LANGUAGE PREFERENCE", "otherLanguagePreference", "SET_OF_CODES", "LAN", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("106.1", "PMI LANGUAGE PREFERENCE", "pmiLanguagePreference", "SET_OF_CODES", "LAN", "2", "", List.of("1:ENGLISH", "2:SPANISH"), false));
    list.add(new FileManDD.FieldSpec("108", "SCRIPTALK ENROLLMENT ACTIVITY", "scriptalkEnrollmentActivity", "MULTIPLE", "SCTALK", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CLINICAL ALERT", "clinicalAlert", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_55_0(list);
    return new FileManDD.FileSchema("55", "PHARMACY PATIENT", "^PS(55,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(55) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String cap,
      String mail,
      String dialysisPatient,
      String mailStatusExpirationDate,
      String rxUpdate,
      String firstServiceDate,
      String actualHistoricalFlag,
      Double number,
      String narrative,
      String patientStatus,
      String communityNursingHome,
      String nursingHomeContract,
      String lastDateOfContract,
      String respitePatientStartDate,
      String respitePatientEndDate,
      String clozapineRegistrationNumber,
      String clozapineStatus,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "55",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("PS", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("40", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("40", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("40", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("40", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("40", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SAND", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SAND", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (cap != null && !cap.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, cap);
      if (mail != null && !mail.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, mail);
      if (dialysisPatient != null && !dialysisPatient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, dialysisPatient);
      if (mailStatusExpirationDate != null && !mailStatusExpirationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, mailStatusExpirationDate);
      if (rxUpdate != null && !rxUpdate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, rxUpdate);
      if (firstServiceDate != null && !firstServiceDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, firstServiceDate);
      if (actualHistoricalFlag != null && !actualHistoricalFlag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, actualHistoricalFlag);
      if (narrative != null && !narrative.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, narrative);
      if (patientStatus != null && !patientStatus.isEmpty()) byNode.computeIfAbsent("PS", k -> new LinkedHashMap<>()).put(1, patientStatus);
      if (communityNursingHome != null && !communityNursingHome.isEmpty()) byNode.computeIfAbsent("40", k -> new LinkedHashMap<>()).put(1, communityNursingHome);
      if (nursingHomeContract != null && !nursingHomeContract.isEmpty()) byNode.computeIfAbsent("40", k -> new LinkedHashMap<>()).put(2, nursingHomeContract);
      if (lastDateOfContract != null && !lastDateOfContract.isEmpty()) byNode.computeIfAbsent("40", k -> new LinkedHashMap<>()).put(3, lastDateOfContract);
      if (respitePatientStartDate != null && !respitePatientStartDate.isEmpty()) byNode.computeIfAbsent("40", k -> new LinkedHashMap<>()).put(4, respitePatientStartDate);
      if (respitePatientEndDate != null && !respitePatientEndDate.isEmpty()) byNode.computeIfAbsent("40", k -> new LinkedHashMap<>()).put(5, respitePatientEndDate);
      if (clozapineRegistrationNumber != null && !clozapineRegistrationNumber.isEmpty()) byNode.computeIfAbsent("SAND", k -> new LinkedHashMap<>()).put(1, clozapineRegistrationNumber);
      if (clozapineStatus != null && !clozapineStatus.isEmpty()) byNode.computeIfAbsent("SAND", k -> new LinkedHashMap<>()).put(2, clozapineStatus);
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
      return new State(id, "PSOA", 116, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psoa-116-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psoa-116-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psoa-116-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOA116Entity(EventSourcedEntityContext context) {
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

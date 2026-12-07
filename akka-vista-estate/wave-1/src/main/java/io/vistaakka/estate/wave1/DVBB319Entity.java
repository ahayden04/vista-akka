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
 *   Prefix: DVBB | Name: DVBB | ^DIC(9.4) IEN: 319 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 34 total ^DD fields) | Primary File: #396.4 (^DVB(396.4,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-dvbb-319")
public class DVBB319Entity extends EventSourcedEntity<DVBB319Entity.State, DVBB319Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("396.4:^DVB(396.4,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "396.4";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 34;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("396.4", buildSchema_396_4());
    return Map.copyOf(map);
  }

  private static void addFields_396_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXAM REFERENCE NUMBER", "examReferenceNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "2507 REQUEST", "f_02_2507Request", "POINTER", "0", "2", "396.3", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EXAM TYPE", "examType", "POINTER", "0", "3", "396.6", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("O:OPEN", "C:COMPLETED", "X:CANCELED BY MAS", "RX:CANCELED BY RO", "T:TRANSFERRED OUT"), false));
    list.add(new FileManDD.FieldSpec(".05", "WORK SHEET PRINTED", "workSheetPrinted", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE OF EXAM", "dateOfExam", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "EXAMINING PHYSICIAN", "examiningPhysician", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "FEE EXAM", "feeExam", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".09", "EXAM PLACE", "examPlace", "SET_OF_CODES", "0", "9", "", List.of("C:CLINIC", "F:FEE LOCATION", "O:OTHER STATION"), false));
    list.add(new FileManDD.FieldSpec(".1", "DOCTOR'S ELECTRONIC SIGNATURE", "doctorSElectronicSignature", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "INSUFFICIENT REASON", "insufficientReason", "POINTER", "0", "11", "396.94", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "ORIGINAL PROVIDER", "originalProvider", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CAPRI TEMPLATE ID", "capriTemplateId", "POINTER", "2", "1", "396.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CANCELLATION DATE/TIME", "cancellationDateTime", "DATE_FM", "CAN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "CANCELED BY", "canceledBy", "POINTER", "CAN", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "CANCELLATION REASON", "cancellationReason", "POINTER", "CAN", "3", "396.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "CANCELLATION COMMENTS", "cancellationComments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DATE TRANSFERRED OUT", "dateTransferredOut", "DATE_FM", "TRAN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "TRANSFERRED OUT BY", "transferredOutBy", "STRING", "TRAN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "TRANSFERRED OUT TO", "transferredOutTo", "POINTER", "TRAN", "3", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "DATE TRANSFERRED IN", "dateTransferredIn", "DATE_FM", "TRAN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DATE RETURNED TO OWNER SITE", "dateReturnedToOwnerSite", "DATE_FM", "TRAN", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "EXAM RESULTS", "examResults", "WORD_PROCESSING", "RES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "EXAM RESULTS RTF", "examResultsRtf", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "EXAM RESULTS XML", "examResultsXml", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "XML DAS CONFIRMATION", "xmlDasConfirmation", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "XML TRANSMISSION DATE/TIME", "xmlTransmissionDateTime", "DATE_FM", "TRAN", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TIU DOCUMENT ID", "tiuDocumentId", "POINTER", "0", "13", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "INSUFFICIENT REMARKS", "insufficientRemarks", "WORD_PROCESSING", "INREM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "DATE TRANSCRIPTION COMPLETE", "dateTranscriptionComplete", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CONTRACTOR", "contractor", "POINTER", "CNTRCTR", "1", "396.45", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "DATE TRANSFERRED TO CONTRACTOR", "dateTransferredToContractor", "DATE_FM", "CNTRCTR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "DATE RECEIVED FROM CONTRACTOR", "dateReceivedFromContractor", "DATE_FM", "CNTRCTR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "REMARKS SENT TO CONTRACTOR", "remarksSentToContractor", "WORD_PROCESSING", "6", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_396_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_396_4_0(list);
    return new FileManDD.FileSchema("396.4", "2507 EXAM", "^DVB(396.4,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(396.4) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double examReferenceNumber,
      String f_02_2507Request,
      String examType,
      String status,
      String workSheetPrinted,
      String dateOfExam,
      String examiningPhysician,
      String feeExam,
      String examPlace,
      String doctorSElectronicSignature,
      String insufficientReason,
      String originalProvider,
      String tiuDocumentId,
      String dateTranscriptionComplete,
      String capriTemplateId,
      String cancellationDateTime,
      String canceledBy,
      String cancellationReason,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "396.4",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CAN", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CAN", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("CAN", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (examReferenceNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(examReferenceNumber));
      if (f_02_2507Request != null && !f_02_2507Request.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, f_02_2507Request);
      if (examType != null && !examType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, examType);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, status);
      if (workSheetPrinted != null && !workSheetPrinted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, workSheetPrinted);
      if (dateOfExam != null && !dateOfExam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, dateOfExam);
      if (examiningPhysician != null && !examiningPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, examiningPhysician);
      if (feeExam != null && !feeExam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, feeExam);
      if (examPlace != null && !examPlace.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, examPlace);
      if (doctorSElectronicSignature != null && !doctorSElectronicSignature.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, doctorSElectronicSignature);
      if (insufficientReason != null && !insufficientReason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, insufficientReason);
      if (originalProvider != null && !originalProvider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, originalProvider);
      if (tiuDocumentId != null && !tiuDocumentId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, tiuDocumentId);
      if (dateTranscriptionComplete != null && !dateTranscriptionComplete.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, dateTranscriptionComplete);
      if (capriTemplateId != null && !capriTemplateId.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, capriTemplateId);
      if (cancellationDateTime != null && !cancellationDateTime.isEmpty()) byNode.computeIfAbsent("CAN", k -> new LinkedHashMap<>()).put(1, cancellationDateTime);
      if (canceledBy != null && !canceledBy.isEmpty()) byNode.computeIfAbsent("CAN", k -> new LinkedHashMap<>()).put(2, canceledBy);
      if (cancellationReason != null && !cancellationReason.isEmpty()) byNode.computeIfAbsent("CAN", k -> new LinkedHashMap<>()).put(3, cancellationReason);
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
      return new State(id, "DVBB", 319, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("dvbb-319-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("dvbb-319-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("dvbb-319-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public DVBB319Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: IBQY | Name: IBQY - PATCH IBQ*1*1 | ^DIC(9.4) IEN: 466 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 34 total ^DD fields) | Primary File: #356.1 (^IBT(356.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-ibqy-466")
public class IBQY466Entity extends EventSourcedEntity<IBQY466Entity.State, IBQY466Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("356.1:^IBT(356.1,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "356.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 34;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("356.1", buildSchema_356_1());
    return Map.copyOf(map);
  }

  private static void addFields_356_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACKING ID", "trackingId", "POINTER", "0", "2", "356", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "DAY FOR REVIEW", "dayForReview", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SEVERITY OF ILLNESS", "severityOfIllness", "POINTER", "0", "4", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INTENSITY OF SERVICE", "intensityOfService", "POINTER", "0", "5", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CRITERIA MET IN 24 HOURS", "criteriaMetIn24Hours", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "SPECIALTY FOR REVIEW", "specialtyForReview", "POINTER", "0", "7", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "SPECIALIZED UNIT SI", "specializedUnitSi", "POINTER", "0", "8", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SPECIALIZED UNIT IS", "specializedUnitIs", "POINTER", "0", "9", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "PROVIDER INTERVIEWED?", "providerInterviewed", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "ADMISSION DECISION INFLUENCED", "admissionDecisionInfluenced", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "D/C SCREENS MET", "dCScreensMet", "POINTER", "0", "12", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "SPECIAL CARE D/C SCREENS MET", "specialCareDCScreensMet", "POINTER", "0", "13", "356.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "SI/IS APPLY ALL DAYS", "siIsApplyAllDays", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".19", "ACTIVE", "active", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "NEXT REVIEW DATE", "nextReviewDate", "DATE_FM", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "REVIEW STATUS", "reviewStatus", "SET_OF_CODES", "0", "21", "", List.of("0:INACTIVE", "1:ENTERED", "2:PENDING", "10:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".22", "TYPE OF REVIEW", "typeOfReview", "POINTER", "0", "22", "356.11", List.of(), true));
    list.add(new FileManDD.FieldSpec(".23", "REVIEW METHODOLOGY", "reviewMethodology", "SET_OF_CODES", "0", "23", "", List.of("1:INTERQUAL", "2:MILLIMAN & ROBERTSON", "999:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".24", "REVIEW COPIED FROM", "reviewCopiedFrom", "POINTER", "0", "24", "356.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "ENTERED BY", "enteredBy", "POINTER", "1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "LAST EDIT ON", "lastEditOn", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "LAST EDITED BY", "lastEditedBy", "POINTER", "1", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "DATE COMPLETED", "dateCompleted", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "COMPLETED BY", "completedBy", "POINTER", "1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "ADD NEXT REVIEW", "addNextReview", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.14", "NEXT REVIEW EXACTLY THE SAME", "nextReviewExactlyTheSame", "SET_OF_CODES", "1", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.15", "ADDITIONAL REVIEWS REQUIRED", "additionalReviewsRequired", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.17", "ACUTE CARE DISCHARGE DATE", "acuteCareDischargeDate", "DATE_FM", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "UTILIZATION REVIEW COMMENTS", "utilizationReviewComments", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REASON FOR NON-ACUTE ADMISSION", "reasonForNonAcuteAdmission", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "REASON FOR NON-ACUTE DAYS", "reasonForNonAcuteDays", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PATIENT", "patient", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_356_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(34);
    addFields_356_1_0(list);
    return new FileManDD.FileSchema("356.1", "HOSPITAL REVIEW", "^IBT(356.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(356.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String reviewDate,
      String trackingId,
      Double dayForReview,
      String severityOfIllness,
      String intensityOfService,
      String criteriaMetIn24Hours,
      String specialtyForReview,
      String specializedUnitSi,
      String specializedUnitIs,
      String providerInterviewed,
      String admissionDecisionInfluenced,
      String dCScreensMet,
      String specialCareDCScreensMet,
      String siIsApplyAllDays,
      String active,
      String nextReviewDate,
      String reviewStatus,
      String typeOfReview,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "356.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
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
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "20"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "21"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "22"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (reviewDate != null && !reviewDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, reviewDate);
      if (trackingId != null && !trackingId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, trackingId);
      if (dayForReview != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(dayForReview));
      if (severityOfIllness != null && !severityOfIllness.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, severityOfIllness);
      if (intensityOfService != null && !intensityOfService.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, intensityOfService);
      if (criteriaMetIn24Hours != null && !criteriaMetIn24Hours.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, criteriaMetIn24Hours);
      if (specialtyForReview != null && !specialtyForReview.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, specialtyForReview);
      if (specializedUnitSi != null && !specializedUnitSi.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, specializedUnitSi);
      if (specializedUnitIs != null && !specializedUnitIs.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, specializedUnitIs);
      if (providerInterviewed != null && !providerInterviewed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, providerInterviewed);
      if (admissionDecisionInfluenced != null && !admissionDecisionInfluenced.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, admissionDecisionInfluenced);
      if (dCScreensMet != null && !dCScreensMet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, dCScreensMet);
      if (specialCareDCScreensMet != null && !specialCareDCScreensMet.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, specialCareDCScreensMet);
      if (siIsApplyAllDays != null && !siIsApplyAllDays.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, siIsApplyAllDays);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, active);
      if (nextReviewDate != null && !nextReviewDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(20, nextReviewDate);
      if (reviewStatus != null && !reviewStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(21, reviewStatus);
      if (typeOfReview != null && !typeOfReview.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(22, typeOfReview);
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
      return new State(id, "IBQY", 466, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ibqy-466-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ibqy-466-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ibqy-466-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public IBQY466Entity(EventSourcedEntityContext context) {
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

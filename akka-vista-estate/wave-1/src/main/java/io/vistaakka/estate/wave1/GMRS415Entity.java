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
 *   Prefix: GMRS | Name: Consult/Request Tracking | ^DIC(9.4) IEN: 415 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 47 total ^DD fields) | Primary File: #123.5 (^GMR(123.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-gmrs-415")
public class GMRS415Entity extends EventSourcedEntity<GMRS415Entity.State, GMRS415Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("123.5:^GMR(123.5,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "123.5";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 47;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("123.5", buildSchema_123_5());
    return Map.copyOf(map);
  }

  private static void addFields_123_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE NAME", "serviceName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "UNRESTRICTED ACCESS", "unrestrictedAccess", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "PROCESS PARENTS FOR UPDATES", "processParentsForUpdates", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "PROCESS PARENTS FOR NOTIFS", "processParentsForNotifs", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "PROVISIONAL DX PROMPT", "provisionalDxPrompt", "SET_OF_CODES", "1", "1", "", List.of("O:OPTIONAL", "R:REQUIRE", "S:SUPPRESS"), false));
    list.add(new FileManDD.FieldSpec("1.02", "PROVISIONAL DX INPUT", "provisionalDxInput", "SET_OF_CODES", "1", "2", "", List.of("F:FREE TEXT", "L:LEXICON"), false));
    list.add(new FileManDD.FieldSpec("1.03", "RESTRICT DEFAULT REASON EDIT", "restrictDefaultReasonEdit", "SET_OF_CODES", "1", "3", "", List.of("0:UNRESTRICTED", "1:ASK ON EDIT ONLY", "2:NO EDITING"), false));
    list.add(new FileManDD.FieldSpec("1.04", "NOTIFY SERVICE ON DC", "notifyServiceOnDc", "SET_OF_CODES", "1", "4", "", List.of("0:ALWAYS", "1:REQUESTOR ACTION", "2:NEVER"), false));
    list.add(new FileManDD.FieldSpec("1.05", "REPRINT 513 ON DC", "reprint513OnDc", "SET_OF_CODES", "1", "5", "", List.of("0:ALWAYS", "1:REQUESTOR ACTION", "2:NEVER"), false));
    list.add(new FileManDD.FieldSpec("1.06", "RESULT MGMT USER CLASS", "resultMgmtUserClass", "POINTER", "1", "6", "8930", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PRINT NAME", "printName", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERVICE USAGE", "serviceUsage", "SET_OF_CODES", "0", "2", "", List.of("1:GROUPER ONLY", "2:TRACKING ONLY", "9:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("3", "DISABLE MESSAGE", "disableMessage", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SUB-SERVICE", "subService", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INTERNAL NAME", "internalName", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PROCEDURE TYPE", "procedureType", "MULTIPLE", "101", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.01", "OE/RR DISPLAY GROUP", "oeRrDisplayGroup", "POINTER", "123", "1", "100.98", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.011", "SERVICE UPDATE OPTION", "serviceUpdateOption", "POINTER", "123", "10", "19", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.02", "PROTOCOL MENU OF REQUEST ITEMS", "protocolMenuOfRequestItems", "POINTER", "123", "2", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.03", "PROTOCOL ACTION MENU BY USERS", "protocolActionMenuByUsers", "POINTER", "123", "3", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.04", "PROTOCOL ACTION MENU BY OPTION", "protocolActionMenuByOption", "POINTER", "123", "4", "101", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.06", "RELATED TREATING SPECIALTY", "relatedTreatingSpecialty", "POINTER", "123", "6", "45.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.07", "RELATED SERVICE/SECTION", "relatedServiceSection", "POINTER", "123", "7", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.08", "SERVICE INDIVIDUAL TO NOTIFY", "serviceIndividualToNotify", "POINTER", "123", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.09", "SERVICE PRINTER", "servicePrinter", "POINTER", "123", "9", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.1", "SERVICE TEAM(S) TO NOTIFY", "serviceTeamSToNotify", "MULTIPLE", "123.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.2", "NOTIFICATION BY PT LOCATION", "notificationByPtLocation", "MULTIPLE", "123.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.3", "UPDATE USERS W/O NOTIFICATIONS", "updateUsersWONotifications", "MULTIPLE", "123.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.31", "UPDATE TEAMS W/O NOTIFICATIONS", "updateTeamsWONotifications", "MULTIPLE", "123.31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.33", "ADMINISTRATIVE UPDATE USERS", "administrativeUpdateUsers", "MULTIPLE", "123.33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.34", "ADMINISTRATIVE UPDATE TEAMS", "administrativeUpdateTeams", "MULTIPLE", "123.34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.35", "UPDATE USER CLASSES W/O NOTIFS", "updateUserClassesWONotifs", "MULTIPLE", "123.35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.4", "RELATED HOSPITAL LOCATION", "relatedHospitalLocation", "MULTIPLE", "123.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123.5", "SPECIAL UPDATES INDIVIDUAL", "specialUpdatesIndividual", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DEFAULT REASON FOR REQUEST", "defaultReasonForRequest", "WORD_PROCESSING", "124", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PREREQUISITE", "prerequisite", "WORD_PROCESSING", "125", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "PROSTHETICS SERVICE", "prostheticsService", "SET_OF_CODES", "INT", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("132", "IFC ROUTING SITE", "ifcRoutingSite", "POINTER", "IFC", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "IFC REMOTE NAME", "ifcRemoteName", "STRING", "IFC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "IFC SENDING FACILITY", "ifcSendingFacility", "MULTIPLE", "IFCS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "IFC COORDINATOR", "ifcCoordinator", "POINTER", "IFC", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "ADMINISTRATIVE", "administrative", "SET_OF_CODES", "30", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("688", "ASSOCIATED STOP CODE", "associatedStopCode", "MULTIPLE", "688", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("689", "SECONDARY PRINTER", "secondaryPrinter", "POINTER", "3", "1", "3.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_123_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_123_5_0(list);
    return new FileManDD.FileSchema("123.5", "REQUEST SERVICES", "^GMR(123.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(123.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String serviceName,
      String serviceUsage,
      String disableMessage,
      String specialUpdatesIndividual,
      String creator,
      String unrestrictedAccess,
      String processParentsForUpdates,
      String processParentsForNotifs,
      String provisionalDxPrompt,
      String provisionalDxInput,
      String restrictDefaultReasonEdit,
      String notifyServiceOnDc,
      String reprint513OnDc,
      String resultMgmtUserClass,
      String printName,
      String internalName,
      String entryAction,
      String oeRrDisplayGroup,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "123.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("11", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("20", ""), "E1,245"),
          FileManDD.extractPiece(rawNodes.getOrDefault("123", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (serviceName != null && !serviceName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, serviceName);
      if (serviceUsage != null && !serviceUsage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, serviceUsage);
      if (disableMessage != null && !disableMessage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, disableMessage);
      if (specialUpdatesIndividual != null && !specialUpdatesIndividual.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, specialUpdatesIndividual);
      if (creator != null && !creator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, creator);
      if (unrestrictedAccess != null && !unrestrictedAccess.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, unrestrictedAccess);
      if (processParentsForUpdates != null && !processParentsForUpdates.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, processParentsForUpdates);
      if (processParentsForNotifs != null && !processParentsForNotifs.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, processParentsForNotifs);
      if (provisionalDxPrompt != null && !provisionalDxPrompt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, provisionalDxPrompt);
      if (provisionalDxInput != null && !provisionalDxInput.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, provisionalDxInput);
      if (restrictDefaultReasonEdit != null && !restrictDefaultReasonEdit.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, restrictDefaultReasonEdit);
      if (notifyServiceOnDc != null && !notifyServiceOnDc.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, notifyServiceOnDc);
      if (reprint513OnDc != null && !reprint513OnDc.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, reprint513OnDc);
      if (resultMgmtUserClass != null && !resultMgmtUserClass.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, resultMgmtUserClass);
      if (printName != null && !printName.isEmpty()) byNode.computeIfAbsent(".1", k -> new LinkedHashMap<>()).put(1, printName);
      if (internalName != null && !internalName.isEmpty()) byNode.computeIfAbsent("11", k -> new LinkedHashMap<>()).put(1, internalName);
      if (oeRrDisplayGroup != null && !oeRrDisplayGroup.isEmpty()) byNode.computeIfAbsent("123", k -> new LinkedHashMap<>()).put(1, oeRrDisplayGroup);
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
      return new State(id, "GMRS", 415, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("gmrs-415-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("gmrs-415-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("gmrs-415-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public GMRS415Entity(EventSourcedEntityContext context) {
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

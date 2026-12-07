package io.vistaakka.estate.wave3;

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
 *   Prefix: QAR | Name: CREDENTIALS TRACKING | ^DIC(9.4) IEN: 208 | Wave: 3
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 82 total ^DD fields) | Primary File: #453 (^PRSP(453,)
 *   Mapped RPCs: 0 | MUMPS Routines: 2
 */
@Component(id = "vista-qar-208")
public class QAR208Entity extends EventSourcedEntity<QAR208Entity.State, QAR208Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("453:^PRSP(453,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "453";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 82;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("453", buildSchema_453());
    return Map.copyOf(map);
  }

  private static void addFields_453_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICANT NAME", "applicantName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SOCIAL SECURITY NUMBER", "socialSecurityNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "DATE OF BIRTH", "dateOfBirth", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STREET ADDRESS", "streetAddress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CITY", "city", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATE", "state", "POINTER", "0", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ZIP CODE", "zipCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HOME TELEPHONE NUMBER", "homeTelephoneNumber", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DAYTIME TELEPHONE NUMBER", "daytimeTelephoneNumber", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CITIZENSHIP", "citizenship", "SET_OF_CODES", "0", "9", "", List.of("1:U.S. CITIZEN", "2:NON-U.S. CITIZEN"), false));
    list.add(new FileManDD.FieldSpec("747.01", "APPOINTMENT DESIRED", "appointmentDesired", "SET_OF_CODES", "QAR", "1", "", List.of("1:FULL-TIME", "2:PART-TIME", "3:CONSULTING", "4:CONTRACT, ON STATION", "5:RESIDENT", "6:FEE BASIS,ON STATION", "7:SPECIALTY FELLOW", "8:WOC", "9:SHARING, ON STATION", "10:INTERMITTENT", "11:OTHER"), false));
    list.add(new FileManDD.FieldSpec("747.02", "REFERENCE A", "referenceA", "STRING", "QAR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.03", "A ADDRESS1", "aAddress1", "STRING", "QAR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.04", "A ADDRESS2", "aAddress2", "STRING", "QAR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.05", "A CITY", "aCity", "STRING", "QAR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.06", "A STATE", "aState", "POINTER", "QAR", "6", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.07", "A ZIP", "aZip", "STRING", "QAR", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.08", "REFERENCE B", "referenceB", "STRING", "QAR21", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.09", "B ADDRESS1", "bAddress1", "STRING", "QAR21", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.1", "B ADDRESS2", "bAddress2", "STRING", "QAR21", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.11", "B CITY", "bCity", "STRING", "QAR21", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.12", "B STATE", "bState", "POINTER", "QAR21", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.13", "B ZIP", "bZip", "STRING", "QAR21", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.14", "REFERENCE C", "referenceC", "STRING", "QAR1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.15", "C ADDRESS1", "cAddress1", "STRING", "QAR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.16", "C ADDRESS2", "cAddress2", "STRING", "QAR1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.17", "C CITY", "cCity", "STRING", "QAR1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.18", "C STATE", "cState", "POINTER", "QAR1", "5", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.19", "C ZIP", "cZip", "STRING", "QAR1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.2", "APP DATE", "appDate", "DATE_FM", "QAR1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.21", "INSURANCE CO", "insuranceCo", "POINTER", "QAR1", "8", "36", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.22", "SPECIALTY", "specialty", "MULTIPLE", "QAR17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.23", "SERVICE", "service", "POINTER", "QAR2", "1", "730", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.24", "MANDATORY TRAINING", "mandatoryTraining", "MULTIPLE", "QAR3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.25", "TYPE OF APPOINTMENT", "typeOfAppointment", "SET_OF_CODES", "QAR2", "2", "", List.of("1:APPOINTMENT (INITIAL/15-DAY BREAK)", "2:REAPPRAISAL"), false));
    list.add(new FileManDD.FieldSpec("747.26", "APPLICATION DATE", "applicationDate", "DATE_FM", "QAR2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.27", "CERTIFICATION", "certification", "MULTIPLE", "QAR4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.28", "PROFESSIONAL ORGANIZATION", "professionalOrganization", "MULTIPLE", "QAR5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.29", "HONORS/OFFICES HELD", "honorsOfficesHeld", "MULTIPLE", "QAR6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.3", "VAF 10-2850 COMPLETE (Y/N)", "vaf102850CompleteYN", "SET_OF_CODES", "QAR2", "4", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.31", "VAF 10-2850 SIGNED/COS (Y/N)", "vaf102850SignedCosYN", "SET_OF_CODES", "QAR2", "5", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.32", "VAF 10-2850 LICENSE DATA (Y/N)", "vaf102850LicenseDataYN", "SET_OF_CODES", "QAR2", "6", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.33", "BOARD ELIGIBLE", "boardEligible", "MULTIPLE", "QAR16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.34", "FSMB MSG. SENT", "fsmbMsgSent", "SET_OF_CODES", "QAR2", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("747.35", "LICENSES", "licenses", "MULTIPLE", "QAR7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.36", "DEA #", "dea", "STRING", "QAR2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.361", "DEA EXPIRATION DATE", "deaExpirationDate", "DATE_FM", "QAR2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.362", "STATE ISSUING DEA NUMBER", "stateIssuingDeaNumber", "POINTER", "QAR2", "16", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.363", "DEA VERIFICATION", "deaVerification", "SET_OF_CODES", "QAR2", "17", "", List.of("1:COPY OF CURRENT CERTIFICATE", "2:WRITTEN VERIFICATION FROM DEA", "3:OTHER METHOD USED TO VERIFY"), false));
    list.add(new FileManDD.FieldSpec("747.364", "DEA CHALLENGES (Y/N)", "deaChallengesYN", "SET_OF_CODES", "QAR2", "26", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.38", "V.A. EMPLOYMENT START DATE", "vAEmploymentStartDate", "DATE_FM", "QAR2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.39", "SERVICE COMPUTATION DATE", "serviceComputationDate", "DATE_FM", "QAR2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.4", "END OF PROBATIONARY PERIOD", "endOfProbationaryPeriod", "DATE_FM", "QAR2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.41", "PRIMARY DEGREE", "primaryDegree", "POINTER", "QAR2", "14", "747.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.42", "SCHOOL ATTENDED", "schoolAttended", "MULTIPLE", "QAR8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.43", "DATE REAPPRAISAL IS DUE", "dateReappraisalIsDue", "DATE_FM", "QAR2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.44", "NAME OF EVALUATOR", "nameOfEvaluator", "POINTER", "QAR2", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.45", "CONTINUING EDUCATION PROGRAM", "continuingEducationProgram", "MULTIPLE", "QAR9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.47", "ALIEN VISA", "alienVisa", "SET_OF_CODES", "QAR2", "18", "", List.of("1:YES", "2:NO", "3:N/A"), false));
    list.add(new FileManDD.FieldSpec("747.48", "FINAL STATUS OF FILE", "finalStatusOfFile", "SET_OF_CODES", "QAR2", "19", "", List.of("A:ACTIVE", "I:INACTIVE", "P:PENDING"), false));
    list.add(new FileManDD.FieldSpec("747.49", "FINAL STATUS COMMENTS", "finalStatusComments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.5", "CLINICAL BACKGROUND", "clinicalBackground", "MULTIPLE", "QAR10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.51", "ECFMG CERT. ISSUED", "ecfmgCertIssued", "DATE_FM", "QAR2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.511", "ECFMG VERIFICATION", "ecfmgVerification", "SET_OF_CODES", "QAR2", "10", "", List.of("1:LETTER FROM ECFMG", "2:ROC WITH ECFMG", "3:NO RESPONSE TO INQUIRY"), false));
    list.add(new FileManDD.FieldSpec("747.512", "ECFMG CERTIFICATE #", "ecfmgCertificate", "STRING", "QAR2", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.52", "FSMB SCREENING REQUEST DATE", "fsmbScreeningRequestDate", "MULTIPLE", "QAR11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.53", "HEALTH STATEMENT,APPLICANT", "healthStatementApplicant", "DATE_FM", "QAR2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.54", "HEALTH STATEMENT,COLLEAGUE", "healthStatementColleague", "MULTIPLE", "QAR12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.55", "DATE REFERENCE RECEIVED", "dateReferenceReceived", "MULTIPLE", "QAR13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.56", "BYLAWS AGREEMENT", "bylawsAgreement", "DATE_FM", "QAR2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.57", "RECOMMENDATION SIGNATURES", "recommendationSignatures", "MULTIPLE", "QAR14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.58", "LICENSURE CHALLENGES ?", "licensureChallenges", "SET_OF_CODES", "QAR2", "23", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.59", "PERTINENT CLINICAL INFORMATION", "pertinentClinicalInformation", "WORD_PROCESSING", "QAR15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.6", "CLIN PRIVILEGES CHALLENGES ?", "clinPrivilegesChallenges", "SET_OF_CODES", "QAR2", "24", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.61", "NPDB QUERIED ?", "npdbQueried", "SET_OF_CODES", "QAR18", "1", "", List.of("1:YES", "2:NO"), false));
    list.add(new FileManDD.FieldSpec("747.62", "DATE SENT TO NPDB ?", "dateSentToNpdb", "DATE_FM", "QAR18", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.621", "DATE REC'D FROM NPDB", "dateRecDFromNpdb", "DATE_FM", "QAR18", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.63", "RESULTS OF QUERY ?", "resultsOfQuery", "SET_OF_CODES", "QAR18", "3", "", List.of("1:RESULTS UNREMARKABLE", "2:RESULTS NEED FURTHER EXPLANATION (PLEASE REFER TO DOCUMENTATION IN FILE)", "3:NO RESPONSE TO INQUIRY"), false));
    list.add(new FileManDD.FieldSpec("747.64", "PLACE OF BIRTH", "placeOfBirth", "STRING", "QAR1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.65", "VA CAUTIONARY LIST CHECKED?", "vaCautionaryListChecked", "SET_OF_CODES", "QAR18", "4", "", List.of("1:YES", "2:NO", "3:N/A"), false));
  }

  private static void addFields_453_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("747.66", "INTERNSHIP/RESIDENCY", "internshipResidency", "MULTIPLE", "QAR19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747.67", "CONTROL/SUBSTANCE CERT (Y/N)", "controlSubstanceCertYN", "MULTIPLE", "QAR20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_453() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(82);
    addFields_453_0(list);
    addFields_453_1(list);
    return new FileManDD.FileSchema("453", "APPLICANT", "^PRSP(453,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(453) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String applicantName,
      String socialSecurityNumber,
      String streetAddress,
      String city,
      String state,
      String zipCode,
      String homeTelephoneNumber,
      String daytimeTelephoneNumber,
      String citizenship,
      String dateOfBirth,
      String appointmentDesired,
      String referenceA,
      String aAddress1,
      String aAddress2,
      String aCity,
      String aState,
      String aZip,
      String referenceB,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "453",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("QAR21", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (applicantName != null && !applicantName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, applicantName);
      if (socialSecurityNumber != null && !socialSecurityNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, socialSecurityNumber);
      if (streetAddress != null && !streetAddress.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, streetAddress);
      if (city != null && !city.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, city);
      if (state != null && !state.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, state);
      if (zipCode != null && !zipCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, zipCode);
      if (homeTelephoneNumber != null && !homeTelephoneNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, homeTelephoneNumber);
      if (daytimeTelephoneNumber != null && !daytimeTelephoneNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, daytimeTelephoneNumber);
      if (citizenship != null && !citizenship.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, citizenship);
      if (dateOfBirth != null && !dateOfBirth.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, dateOfBirth);
      if (appointmentDesired != null && !appointmentDesired.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(1, appointmentDesired);
      if (referenceA != null && !referenceA.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(2, referenceA);
      if (aAddress1 != null && !aAddress1.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(3, aAddress1);
      if (aAddress2 != null && !aAddress2.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(4, aAddress2);
      if (aCity != null && !aCity.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(5, aCity);
      if (aState != null && !aState.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(6, aState);
      if (aZip != null && !aZip.isEmpty()) byNode.computeIfAbsent("QAR", k -> new LinkedHashMap<>()).put(7, aZip);
      if (referenceB != null && !referenceB.isEmpty()) byNode.computeIfAbsent("QAR21", k -> new LinkedHashMap<>()).put(1, referenceB);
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
      return new State(id, "QAR", 208, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("qar-208-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("qar-208-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("qar-208-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public QAR208Entity(EventSourcedEntityContext context) {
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

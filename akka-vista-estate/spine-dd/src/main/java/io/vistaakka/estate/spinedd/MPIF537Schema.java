package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: MPIF | Name: MASTER PATIENT INDEX VISTA | ^DIC(9.4) IEN: 537 | Tier: tier1_clinical_spine
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 47 total ^DD fields)
 */
public final class MPIF537Schema {
  private MPIF537Schema() {}

  public static final String PRIMARY_FILE_NUM = "984.5";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 47;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("984.1", buildSchema_984_1());
    map.put("984.5", buildSchema_984_5());
    map.put("984.8", buildSchema_984_8());
    map.put("984.9", buildSchema_984_9());
    return Map.copyOf(map);
  }

  private static void addFields_984_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE ID NUMBER", "siteIdNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LAST NUMBER USED", "lastNumberUsed", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CHECK SUM FOR LAST NUMBER USED", "checkSumForLastNumberUsed", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NEXT NUMBER TO USE", "nextNumberToUse", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CHECK SUM FOR NEXT", "checkSumForNext", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_984_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_984_1_0(list);
    return new FileManDD.FileSchema("984.1", "MASTER PATIENT INDEX (LOCAL NUMBERS)", "^MPIF(984.1,", List.copyOf(list));
  }

  private static void addFields_984_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STRING", "string", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STRING1", "string1", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STRING2", "string2", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STRING3", "string3", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STRING4", "string4", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STRING5", "string5", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STRING6", "string6", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STRING7", "string7", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STRING8", "string8", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STRING9", "string9", "STRING", "9", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_984_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_984_5_0(list);
    return new FileManDD.FileSchema("984.5", "MPI CHECKDIGIT", "^MPIF(984.5,", List.copyOf(list));
  }

  private static void addFields_984_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ICN ASSIGNMENT STARTED", "icnAssignmentStarted", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ICN ASSIGNMENT ENDED", "icnAssignmentEnded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST PATIENT BUILT", "lastPatientBuilt", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "LAST CMOR COMPLETED", "lastCmorCompleted", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REQUEST TO STOP", "requestToStop", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE ID", "messageId", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE TEXT IEN", "messageTextIen", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COUNTER SEQUENCE", "counterSequence", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STOP WHEN", "stopWhen", "DATE_FM", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_984_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_984_8_0(list);
    return new FileManDD.FileSchema("984.8", "MPI ICN BUILD MANAGEMENT", "^MPIF(984.8,", List.copyOf(list));
  }

  private static void addFields_984_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST NUMBER", "requestNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "REQUESTED BY", "requestedBy", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE REQUESTED", "dateRequested", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "REQUESTOR PHONE NUMBER", "requestorPhoneNumber", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("1:OPEN", "2:REQUESTED", "3:PENDING APPROVAL", "4:APPROVED", "5:DISAPPROVED"), true));
    list.add(new FileManDD.FieldSpec(".07", "SITE", "site", "POINTER", "0", "7", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TYPE OF MESSAGE", "typeOfMessage", "SET_OF_CODES", "0", "8", "", List.of("1:RECEIVED", "2:SENT"), true));
    list.add(new FileManDD.FieldSpec(".09", "CMOR AFTER APPROVAL", "cmorAfterApproval", "POINTER", "0", "9", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "REQUESTOR NAME", "requestorName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "REASON FOR REQUEST", "reasonForRequest", "STRING", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.03", "TYPE OF ACTION", "typeOfAction", "SET_OF_CODES", "1", "3", "", List.of("1:REQUEST SENT TO", "2:REQUEST RECEIVED FROM", "3:PUSH SENT TO", "4:PUSH RECEIVED FROM"), true));
    list.add(new FileManDD.FieldSpec("2.01", "REVIEWED BY", "reviewedBy", "POINTER", "2", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DATE REVIEWED", "dateReviewed", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "REVIEWER PHONE NUMBER", "reviewerPhoneNumber", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "REVIEWER NAME", "reviewerName", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "REVIEWER COMMENTS", "reviewerComments", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DAYS OLD", "daysOld", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "REQUESTOR", "requestor", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "REVIEWER", "reviewer", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_984_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_984_9_0(list);
    return new FileManDD.FileSchema("984.9", "MPIF CMOR REQUEST", "^MPIF(984.9,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String string,
      String string1,
      String string2,
      String string3,
      String string4,
      String string5,
      String string6,
      String string7,
      String string8,
      String string9,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "984.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("4", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("7", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("8", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("9", ""), "2"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (string != null && !string.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, string);
      if (string1 != null && !string1.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, string1);
      if (string2 != null && !string2.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, string2);
      if (string3 != null && !string3.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(2, string3);
      if (string4 != null && !string4.isEmpty()) byNode.computeIfAbsent("4", k -> new LinkedHashMap<>()).put(2, string4);
      if (string5 != null && !string5.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(2, string5);
      if (string6 != null && !string6.isEmpty()) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(2, string6);
      if (string7 != null && !string7.isEmpty()) byNode.computeIfAbsent("7", k -> new LinkedHashMap<>()).put(2, string7);
      if (string8 != null && !string8.isEmpty()) byNode.computeIfAbsent("8", k -> new LinkedHashMap<>()).put(2, string8);
      if (string9 != null && !string9.isEmpty()) byNode.computeIfAbsent("9", k -> new LinkedHashMap<>()).put(2, string9);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

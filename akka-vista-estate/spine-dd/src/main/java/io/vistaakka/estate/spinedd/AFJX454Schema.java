package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: AFJX | Name: NETWORK HEALTH EXCHANGE | ^DIC(9.4) IEN: 454 | Tier: retire
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 25 total ^DD fields)
 */
public final class AFJX454Schema {
  private AFJX454Schema() {}

  public static final String PRIMARY_FILE_NUM = "537015";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 25;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("537000", buildSchema_537000());
    map.put("537010", buildSchema_537010());
    map.put("537015", buildSchema_537015());
    map.put("537025", buildSchema_537025());
    return Map.copyOf(map);
  }

  private static void addFields_537000_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MESSAGE ID", "messageId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME RECEIVED", "dateTimeReceived", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REQUEST TYPE", "requestType", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT SSN", "patientSsn", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUESTOR DUZ", "requestorDuz", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REQUESTOR NAME", "requestorName", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REQUESTING PLACE", "requestingPlace", "POINTER", "1", "1", "4.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PATIENT DATA FOUND?", "patientDataFound", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "SENSITIVE PATIENT?", "sensitivePatient", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "OUTGOING REQUEST?", "outgoingRequest", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "DATE/TIME COMPLETED", "dateTimeCompleted", "DATE_FM", "1", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_537000() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_537000_0(list);
    return new FileManDD.FileSchema("537000", "VAMC NETWORK HEALTH EXCHANGE", "^AFJ(537000,", List.copyOf(list));
  }

  private static void addFields_537010_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "Social Security Number", "socialSecurityNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "Date of Birth", "dateOfBirth", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "Patient Name", "patientName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Records Available At", "recordsAvailableAt", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Date Entered", "dateEntered", "DATE_FM", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_537010() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_537010_0(list);
    return new FileManDD.FileSchema("537010", "VAMC NETWORK PATIENT", "^AFJ(537010,", List.copyOf(list));
  }

  private static void addFields_537015_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_537015() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_537015_0(list);
    return new FileManDD.FileSchema("537015", "VAMC NETWORK HEALTH TYPES", "^AFJ(537015,", List.copyOf(list));
  }

  private static void addFields_537025_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION NUMBER", "stationNumber", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "NICKNAME", "nickname", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INCLUDE IN 'ALL'?", "includeInAll", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "SEND UPDATE TO NETWORK FILE?", "sendUpdateToNetworkFile", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "# DAYS TO KEEP TRACKING DATA?", "daysToKeepTrackingData", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACCEPT NETWORK FILE UPDATE?", "acceptNetworkFileUpdate", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "UPDATE NETWORK IDENTIFIER ?", "updateNetworkIdentifier", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_537025() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_537025_0(list);
    return new FileManDD.FileSchema("537025", "VAMC NETWORK HEALTH AUTHORIZED SITES", "^AFJ(537025,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "537015",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

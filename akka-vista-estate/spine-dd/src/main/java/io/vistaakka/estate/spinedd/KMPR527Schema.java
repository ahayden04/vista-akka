package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: KMPR | Name: CAPACITY MANAGEMENT - RUM | ^DIC(9.4) IEN: 527 | Tier: retire
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 25 total ^DD fields)
 */
public final class KMPR527Schema {
  private KMPR527Schema() {}

  public static final String PRIMARY_FILE_NUM = "8971.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 25;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8971.1", buildSchema_8971_1());
    return Map.copyOf(map);
  }

  private static void addFields_8971_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SENT TO CM NATIONAL DATABASE", "sentToCmNationalDatabase", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "NODE", "node", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "OPTION", "option", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROTOCOL", "protocol", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "NODE TYPE", "nodeType", "SET_OF_CODES", "0", "6", "", List.of("DS:DISK SERVER", "TM:TASKMAN", "US:USER", "UT:USER + TASKMAN"), false));
    list.add(new FileManDD.FieldSpec(".07", "RPC", "rpc", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "RUM DESIGNATION", "rumDesignation", "SET_OF_CODES", "0", "8", "", List.of("1:TASKMAN", "2:USER", "3:BROKER", "4:HL7", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec(".09", "HL7", "hl7", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "CPU TIME (PT)", "cpuTimePt", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "DIO (PT)", "dioPt", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "BIO (PT)", "bioPt", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "PAGE FAULT (PT)", "pageFaultPt", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "M COMMAND (PT)", "mCommandPt", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "GLO (PT)", "gloPt", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "ELAPSED TIME (PT)", "elapsedTimePt", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "OCCURRENCES (PT)", "occurrencesPt", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "CPU TIME (NP)", "cpuTimeNp", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "DIO (NP)", "dioNp", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "BIO (NP)", "bioNp", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "PAGE FAULT (NP)", "pageFaultNp", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "M COMMAND (NP)", "mCommandNp", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "GLO (NP)", "gloNp", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "ELAPSED TIME (NP)", "elapsedTimeNp", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "OCCURRENCES (NP)", "occurrencesNp", "STRING", "2", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8971_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_8971_1_0(list);
    return new FileManDD.FileSchema("8971.1", "RESOURCE USAGE MONITOR", "^KMPR(8971.1,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String date,
      String sentToCmNationalDatabase,
      String node,
      String option,
      String protocol,
      String nodeType,
      String rpc,
      String rumDesignation,
      String hl7,
      String cpuTimePt,
      String dioPt,
      String bioPt,
      String pageFaultPt,
      String mCommandPt,
      String gloPt,
      String elapsedTimePt,
      String occurrencesPt,
      String cpuTimeNp,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8971.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, date);
      if (sentToCmNationalDatabase != null && !sentToCmNationalDatabase.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, sentToCmNationalDatabase);
      if (node != null && !node.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, node);
      if (option != null && !option.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, option);
      if (protocol != null && !protocol.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, protocol);
      if (nodeType != null && !nodeType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, nodeType);
      if (rpc != null && !rpc.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, rpc);
      if (rumDesignation != null && !rumDesignation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, rumDesignation);
      if (hl7 != null && !hl7.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, hl7);
      if (cpuTimePt != null && !cpuTimePt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, cpuTimePt);
      if (dioPt != null && !dioPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, dioPt);
      if (bioPt != null && !bioPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, bioPt);
      if (pageFaultPt != null && !pageFaultPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, pageFaultPt);
      if (mCommandPt != null && !mCommandPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, mCommandPt);
      if (gloPt != null && !gloPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, gloPt);
      if (elapsedTimePt != null && !elapsedTimePt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, elapsedTimePt);
      if (occurrencesPt != null && !occurrencesPt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, occurrencesPt);
      if (cpuTimeNp != null && !cpuTimeNp.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, cpuTimeNp);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

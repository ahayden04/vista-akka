package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: DJ | Name: SCREEN HANDLER FOR FILEMAN | ^DIC(9.4) IEN: 57 | Tier: retire
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 19 total ^DD fields)
 */
public final class DJ57Schema {
  private DJ57Schema() {}

  public static final String PRIMARY_FILE_NUM = "2000";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 19;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2000", buildSchema_2000());
    map.put("2001", buildSchema_2001());
    return Map.copyOf(map);
  }

  private static void addFields_2000_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY DEFINITIONS", "entryDefinitions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FILE LEVEL", "fileLevel", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HIGHEST NUMBER USED", "highestNumberUsed", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2000() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2000_0(list);
    return new FileManDD.FileSchema("2000", "FM SCREEN (USER)", "^DJR(", List.copyOf(list));
  }

  private static void addFields_2001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUM", "num", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY DEFINITIONS", "entryDefinitions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2001_0(list);
    return new FileManDD.FileSchema("2001", "FM SCREEN (DRIVER)", "^DJRM(", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      Double maxline,
      String previous,
      String security,
      String rightlinked,
      Double ddNumber,
      String description,
      Double fileLevel,
      Double highestNumberUsed,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "2000",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (maxline != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(maxline));
      if (previous != null && !previous.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, previous);
      if (security != null && !security.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, security);
      if (rightlinked != null && !rightlinked.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, rightlinked);
      if (ddNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(ddNumber));
      if (description != null && !description.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, description);
      if (fileLevel != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(fileLevel));
      if (highestNumberUsed != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(highestNumberUsed));
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

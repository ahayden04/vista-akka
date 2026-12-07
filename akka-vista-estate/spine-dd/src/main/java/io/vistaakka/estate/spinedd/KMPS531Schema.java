package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: KMPS | Name: SAGG PROJECT | ^DIC(9.4) IEN: 531 | Tier: retire
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 4 total ^DD fields)
 */
public final class KMPS531Schema {
  private KMPS531Schema() {}

  public static final String PRIMARY_FILE_NUM = "8970.1";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 4;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8970.1", buildSchema_8970_1());
    return Map.copyOf(map);
  }

  private static void addFields_8970_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "XTMP GLOBAL LOCATION", "xtmpGlobalLocation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".025", "XTMP GLOBAL UCI", "xtmpGlobalUci", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VOLUME SET TO MONITOR", "volumeSetToMonitor", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8970_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_8970_1_0(list);
    return new FileManDD.FileSchema("8970.1", "SAGG PROJECT", "^KMPS(8970.1,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double one,
      String xtmpGlobalLocation,
      String xtmpGlobalUci,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8970.1",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (one != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(one));
      if (xtmpGlobalLocation != null && !xtmpGlobalLocation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, xtmpGlobalLocation);
      if (xtmpGlobalUci != null && !xtmpGlobalUci.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, xtmpGlobalUci);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

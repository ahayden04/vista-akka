package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XUCS | Name: MSM CAPACITY MANAGEMENT | ^DIC(9.4) IEN: 477 | Tier: retire
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 13 total ^DD fields)
 */
public final class XUCS477Schema {
  private XUCS477Schema() {}

  public static final String PRIMARY_FILE_NUM = "8987.1";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 13;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8987.1", buildSchema_8987_1());
    map.put("8987.2", buildSchema_8987_2());
    return Map.copyOf(map);
  }

  private static void addFields_8987_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SITE NUMBER", "siteNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VOL GROUP (NODE)", "volGroupNode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DAYS TO KEEP DATA", "daysToKeepData", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DFLT ROU NAME LENGTH", "dfltRouNameLength", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.1", "DFLT GBL NAME LENGTH", "dfltGblNameLength", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.2", "<thresh ROU CMDS/SEC", "threshRouCmdsSec", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5.3", "<thresh GBL GREFS/SEC", "threshGblGrefsSec", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "LOCAL CMP RECIPIENTS", "localCmpRecipients", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "REMOTE CMP RECIPIENTS", "remoteCmpRecipients", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8987_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_8987_1_0(list);
    return new FileManDD.FileSchema("8987.1", "MSM RTHIST SITE", "^XUCS(8987.1,", List.copyOf(list));
  }

  private static void addFields_8987_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE_VOL GROUP", "siteVolGroup", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME OF REPORT", "dateTimeOfReport", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYSTEM CONFIG PARMS", "systemConfigParms", "STRING", "2", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8987_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8987_2_0(list);
    return new FileManDD.FileSchema("8987.2", "MSM RTHIST REPORT DATA", "^XUCS(8987.2,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String siteName,
      Double siteNumber,
      Double dfltRouNameLength,
      Double daysToKeepData,
      Double dfltGblNameLength,
      Double threshRouCmdsSec,
      Double threshGblGrefsSec,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8987.1",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (siteName != null && !siteName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, siteName);
      if (siteNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(siteNumber));
      if (dfltRouNameLength != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(dfltRouNameLength));
      if (daysToKeepData != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(daysToKeepData));
      if (dfltGblNameLength != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(dfltGblNameLength));
      if (threshRouCmdsSec != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(threshRouCmdsSec));
      if (threshGblGrefsSec != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(threshGblGrefsSec));
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

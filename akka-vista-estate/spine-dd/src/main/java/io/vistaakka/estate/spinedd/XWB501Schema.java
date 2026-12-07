package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XWB | Name: RPC BROKER | ^DIC(9.4) IEN: 501 | Tier: retire
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 22 total ^DD fields)
 */
public final class XWB501Schema {
  private XWB501Schema() {}

  public static final String PRIMARY_FILE_NUM = "8994";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 22;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8994", buildSchema_8994());
    map.put("8994.1", buildSchema_8994_1());
    map.put("8994.5", buildSchema_8994_5());
    return Map.copyOf(map);
  }

  private static void addFields_8994_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TAG", "tag", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ROUTINE", "routine", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "RETURN VALUE TYPE", "returnValueType", "SET_OF_CODES", "0", "4", "", List.of("1:SINGLE VALUE", "2:ARRAY", "3:WORD PROCESSING", "4:GLOBAL ARRAY", "5:GLOBAL INSTANCE"), true));
    list.add(new FileManDD.FieldSpec(".05", "AVAILABILITY", "availability", "SET_OF_CODES", "0", "5", "", List.of("P:PUBLIC", "S:SUBSCRIPTION", "A:AGREEMENT", "R:RESTRICTED"), false));
    list.add(new FileManDD.FieldSpec(".06", "INACTIVE", "inactive", "SET_OF_CODES", "0", "6", "", List.of("0:ACTIVE", "1:INACTIVE", "2:LOCAL INACTIVE (ACTIVE REMOTELY)", "3:REMOTE INACTIVE (ACTIVE LOCALLY)"), false));
    list.add(new FileManDD.FieldSpec(".07", "CLIENT MANAGER", "clientManager", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".08", "WORD WRAP ON", "wordWrapOn", "SET_OF_CODES", "0", "8", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec(".09", "VERSION", "version", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "APP PROXY ALLOWED", "appProxyAllowed", "SET_OF_CODES", "0", "11", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INPUT PARAMETER", "inputParameter", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RETURN PARAMETER DESCRIPTION", "returnParameterDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8994() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_8994_0(list);
    return new FileManDD.FileSchema("8994", "REMOTE PROCEDURE", "^XWB(8994,", List.copyOf(list));
  }

  private static void addFields_8994_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "POINTER", "0", "1", "4.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MAIL GROUP FOR ALERTS", "mailGroupForAlerts", "POINTER", "0", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LISTENER", "listener", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8994_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_8994_1_0(list);
    return new FileManDD.FileSchema("8994.1", "RPC BROKER SITE PARAMETERS", "^XWB(8994.1,", List.copyOf(list));
  }

  private static void addFields_8994_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CONTEXTOPTION", "contextoption", "POINTER", "0", "2", "19", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "APPLICATIONCODE", "applicationcode", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CAN ADD USERS", "canAddUsers", "SET_OF_CODES", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISABLED", "disabled", "SET_OF_CODES", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "CALLBACKTYPE", "callbacktype", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8994_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_8994_5_0(list);
    return new FileManDD.FileSchema("8994.5", "REMOTE APPLICATION", "^XWB(8994.5,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String tag,
      String routine,
      String returnValueType,
      String availability,
      String inactive,
      String clientManager,
      String wordWrapOn,
      Double version,
      String appProxyAllowed,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8994",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (tag != null && !tag.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, tag);
      if (routine != null && !routine.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, routine);
      if (returnValueType != null && !returnValueType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, returnValueType);
      if (availability != null && !availability.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, availability);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, inactive);
      if (clientManager != null && !clientManager.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, clientManager);
      if (wordWrapOn != null && !wordWrapOn.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, wordWrapOn);
      if (version != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(version));
      if (appProxyAllowed != null && !appProxyAllowed.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, appProxyAllowed);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

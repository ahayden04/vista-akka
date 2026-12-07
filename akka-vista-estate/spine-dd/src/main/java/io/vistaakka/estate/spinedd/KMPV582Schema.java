package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: KMPV | Name: VISTA SYSTEM MONITOR | ^DIC(9.4) IEN: 582 | Tier: retire
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 53 total ^DD fields)
 */
public final class KMPV582Schema {
  private KMPV582Schema() {}

  public static final String PRIMARY_FILE_NUM = "8969";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 53;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8969", buildSchema_8969());
    map.put("8969.02", buildSchema_8969_02());
    map.put("8969.03", buildSchema_8969_03());
    return Map.copyOf(map);
  }

  private static void addFields_8969_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONITOR KEY", "monitorKey", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ONOFF", "onoff", "SET_OF_CODES", "0", "2", "", List.of("1:ON", "0:OFF"), false));
    list.add(new FileManDD.FieldSpec(".03", "FULL NAME", "fullName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "VERSION", "version", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VERSION INSTALL DATE", "versionInstallDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "DAYS TO KEEP DATA", "daysToKeepData", "NUMBER", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.02", "COLLECTION INTERVAL", "collectionInterval", "NUMBER", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.03", "CACHE DAILY TASK", "cacheDailyTask", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "ALLOW TEST SYSTEM", "allowTestSystem", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.05", "HTTP REQUEST MAX LENGTH", "httpRequestMaxLength", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "MONITOR START DELAY", "monitorStartDelay", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "*TASKMAN OPTION", "taskmanOption", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "*START PERFMON", "startPerfmon", "SET_OF_CODES", "1", "8", "", List.of("1:True", "0:False"), false));
    list.add(new FileManDD.FieldSpec("1.09", "ENCRYPT", "encrypt", "SET_OF_CODES", "1", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.1", "COVER SHEET EXPIRATION", "coverSheetExpiration", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "LAST START TIME", "lastStartTime", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "LAST STOP TIME", "lastStopTime", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "LAST RUN TIME", "lastRunTime", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "*NATIONAL DATA EMAIL ADDRESS", "nationalDataEmailAddress", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.02", "NATIONAL SUPPORT EMAIL ADDRESS", "nationalSupportEmailAddress", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.03", "*VSM CFG EMAIL ADDRESS", "vsmCfgEmailAddress", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.04", "LOCAL SUPPORT EMAIL ADDRESS", "localSupportEmailAddress", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "NATIONAL IP ADDRESS", "nationalIpAddress", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "NATIONAL FQDN", "nationalFqdn", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "NATIONAL PORT", "nationalPort", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "APIKEY", "apikey", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "FUTURE TASK CHECK", "futureTaskCheck", "STRING", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8969() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_8969_0(list);
    return new FileManDD.FileSchema("8969", "VSM CONFIGURATION", "^KMPV(8969,", List.copyOf(list));
  }

  private static void addFields_8969_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONITOR KEY", "monitorKey", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DAYS TO KEEP DATA", "daysToKeepData", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "COLLECTION INTERVAL", "collectionInterval", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CACHE DAILY TASK", "cacheDailyTask", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "ALLOW TEST SYSTEM", "allowTestSystem", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "TASKMAN SCHEDULE FREQUENCY", "taskmanScheduleFrequency", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TASKMAN SCHEDULE START", "taskmanScheduleStart", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TASKMAN OPTION", "taskmanOption", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "START PERFMON", "startPerfmon", "SET_OF_CODES", "0", "9", "", List.of("1:True", "0:False"), false));
    list.add(new FileManDD.FieldSpec(".1", "ENCRYPT", "encrypt", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.01", "NATIONAL DATA EMAIL ADDRESS", "nationalDataEmailAddress", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "NATIONAL SUPPORT EMAIL ADDRESS", "nationalSupportEmailAddress", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "VSM CFG EMAIL ADDRESS", "vsmCfgEmailAddress", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "NATIONAL IP ADDRESS", "nationalIpAddress", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "NATIONAL FQDN", "nationalFqdn", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "NATIONAL PORT", "nationalPort", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "APIKEY", "apikey", "STRING", "2", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8969_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_8969_02_0(list);
    return new FileManDD.FileSchema("8969.02", "VSM MONITOR DEFAULTS", "^KMPV(8969.02,", List.copyOf(list));
  }

  private static void addFields_8969_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "NODE", "node", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "VTCM RUNTIME", "vtcmRuntime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "VSTM RUNTIME", "vstmRuntime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "VMCM RUNTIME", "vmcmRuntime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "VBEM RUNTIME", "vbemRuntime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "VCSM RUNTIME", "vcsmRuntime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "VETM RUNTIME", "vetmRuntime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "VHLM RUNTIME", "vhlmRuntime", "DATE_FM", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8969_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_8969_03_0(list);
    return new FileManDD.FileSchema("8969.03", "VSM CACHE TASK LOG", "^KMPV(8969.03,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String monitorKey,
      String onoff,
      String fullName,
      Double version,
      String versionInstallDate,
      Double daysToKeepData,
      Double collectionInterval,
      String cacheDailyTask,
      String allowTestSystem,
      Double httpRequestMaxLength,
      Double monitorStartDelay,
      String taskmanOption,
      String startPerfmon,
      String encrypt,
      Double coverSheetExpiration,
      String lastStartTime,
      String lastStopTime,
      Double lastRunTime,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8969",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "3")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (monitorKey != null && !monitorKey.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, monitorKey);
      if (onoff != null && !onoff.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, onoff);
      if (fullName != null && !fullName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, fullName);
      if (version != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(version));
      if (versionInstallDate != null && !versionInstallDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, versionInstallDate);
      if (daysToKeepData != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, String.valueOf(daysToKeepData));
      if (collectionInterval != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, String.valueOf(collectionInterval));
      if (cacheDailyTask != null && !cacheDailyTask.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, cacheDailyTask);
      if (allowTestSystem != null && !allowTestSystem.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, allowTestSystem);
      if (httpRequestMaxLength != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, String.valueOf(httpRequestMaxLength));
      if (monitorStartDelay != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(6, String.valueOf(monitorStartDelay));
      if (taskmanOption != null && !taskmanOption.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(7, taskmanOption);
      if (startPerfmon != null && !startPerfmon.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, startPerfmon);
      if (encrypt != null && !encrypt.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(9, encrypt);
      if (coverSheetExpiration != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(10, String.valueOf(coverSheetExpiration));
      if (lastStartTime != null && !lastStartTime.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, lastStartTime);
      if (lastStopTime != null && !lastStopTime.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(2, lastStopTime);
      if (lastRunTime != null) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(3, String.valueOf(lastRunTime));
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

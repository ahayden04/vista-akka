package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XPD | Name: KIDS | ^DIC(9.4) IEN: 453 | Tier: retire
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 62 total ^DD fields)
 */
public final class XPD453Schema {
  private XPD453Schema() {}

  public static final String PRIMARY_FILE_NUM = "9.7";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 62;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("9.6", buildSchema_9_6());
    map.put("9.7", buildSchema_9_7());
    return Map.copyOf(map);
  }

  private static void addFields_9_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "DATE DISTRIBUTED", "dateDistributed", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PACKAGE FILE LINK", "packageFileLink", "POINTER", "0", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("0:SINGLE PACKAGE", "1:MULTI-PACKAGE", "2:GLOBAL PACKAGE"), false));
    list.add(new FileManDD.FieldSpec("3", "DESCRIPTION OF ENHANCEMENTS", "descriptionOfEnhancements", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VERSION", "version", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TRACK PACKAGE NATIONALLY", "trackPackageNationally", "SET_OF_CODES", "0", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "FILE", "file", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "BUILD COMPONENTS", "buildComponents", "MULTIPLE", "KRN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MULTIPLE BUILD", "multipleBuild", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REQUIRED BUILD", "requiredBuild", "MULTIPLE", "REQB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ALPHA/BETA TESTING", "alphaBetaTesting", "SET_OF_CODES", "ABPKG", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "INSTALLATION MESSAGE", "installationMessage", "SET_OF_CODES", "ABPKG", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "ADDRESS FOR USAGE REPORTING", "addressForUsageReporting", "STRING", "ABPKG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PACKAGE NAMESPACE OR PREFIX", "packageNamespaceOrPrefix", "MULTIPLE", "ABNS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "GLOBAL", "global", "MULTIPLE", "GLO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "INSTALL QUESTIONS", "installQuestions", "MULTIPLE", "QUES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.01", "XPF1", "xpf1", "SET_OF_CODES", "QDEF", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.03", "XPF2", "xpf2", "SET_OF_CODES", "QDEF", "3", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.05", "XPI1", "xpi1", "SET_OF_CODES", "QDEF", "5", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.07", "XPM1", "xpm1", "SET_OF_CODES", "QDEF", "7", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.09", "XPO1", "xpo1", "SET_OF_CODES", "QDEF", "9", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.11", "XPZ1", "xpz1", "SET_OF_CODES", "QDEF", "11", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("51.13", "XPZ2", "xpz2", "SET_OF_CODES", "QDEF", "13", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "BUILD VERSION#", "buildVersion", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SEQ#", "seq", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "TRANSPORT BUILD NUMBER", "transportBuildNumber", "NUMBER", "6.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PRE-TRANSPORTATION ROUTINE", "preTransportationRoutine", "STRING", "PRET", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913", "ENVIRONMENT CHECK ROUTINE", "environmentCheckRoutine", "STRING", "PRE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("913.1", "DELETE ENV ROUTINE", "deleteEnvRoutine", "SET_OF_CODES", "INID", "1", "", List.of("y:Yes", "n:No"), false));
    list.add(new FileManDD.FieldSpec("914", "POST-INSTALL ROUTINE", "postInstallRoutine", "STRING", "INIT", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("914.1", "DELETE POST-INIT ROUTINE", "deletePostInitRoutine", "SET_OF_CODES", "INID", "2", "", List.of("y:Yes", "n:No"), false));
    list.add(new FileManDD.FieldSpec("916", "PRE-INSTALL ROUTINE", "preInstallRoutine", "STRING", "INI", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("916.1", "DELETE PRE-INIT ROUTINE", "deletePreInitRoutine", "SET_OF_CODES", "INID", "3", "", List.of("y:Yes", "n:No"), false));
    list.add(new FileManDD.FieldSpec("917", "RESTORE ROUTINE", "restoreRoutine", "STRING", "REST", "E1,240", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_9_6_0(list);
    return new FileManDD.FileSchema("9.6", "BUILD", "^XPD(9.6,", List.copyOf(list));
  }

  private static void addFields_9_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "STATUS", "status", "SET_OF_CODES", "0", "9", "", List.of("0:Loaded from Distribution", "1:Queued for Install", "2:Start of Install", "3:Install Completed", "4:De-Installed"), true));
    list.add(new FileManDD.FieldSpec("1", "PACKAGE FILE LINK", "packageFileLink", "POINTER", "0", "2", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE LOADED", "dateLoaded", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STARTING PACKAGE", "startingPackage", "POINTER", "0", "4", "9.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTALL ORDER", "installOrder", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QUEUED TASK NUMBER", "queuedTaskNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FILE COMMENT", "fileComment", "STRING", "2", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "REQUIRED TO CONTINUE", "requiredToContinue", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "SETNAME", "setname", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DISABLE OPTION DELAY", "disableOptionDelay", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "INSTALLED BY", "installedBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "INSTALL START TIME", "installStartTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ROUTINE INSTALL TIME", "routineInstallTime", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRE-INIT CHECK POINTS", "preInitCheckPoints", "MULTIPLE", "INI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FILE", "file", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BUILD COMPONENTS", "buildComponents", "MULTIPLE", "KRN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "POST-INIT CHECK POINTS", "postInitCheckPoints", "MULTIPLE", "INIT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "INSTALL COMPLETE TIME", "installCompleteTime", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "GLOBALS", "globals", "MULTIPLE", "GLO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MESSAGES", "messages", "WORD_PROCESSING", "MES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "VOLUME SET", "volumeSet", "MULTIPLE", "VOL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ROUTINES", "routines", "MULTIPLE", "RTN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "INSTALL ANSWERS", "installAnswers", "MULTIPLE", "QUES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DISTRIBUTION DATE", "distributionDate", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "BUILD VERSION#", "buildVersion", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SEQ#", "seq", "NUMBER", "6", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_9_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(27);
    addFields_9_7_0(list);
    return new FileManDD.FileSchema("9.7", "INSTALL", "^XPD(9.7,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String packageFileLink,
      String dateLoaded,
      String startingPackage,
      Double installOrder,
      Double queuedTaskNumber,
      String requiredToContinue,
      String setname,
      String status,
      Double disableOptionDelay,
      String installedBy,
      String fileComment,
      String installStartTime,
      String routineInstallTime,
      String installCompleteTime,
      String distributionDate,
      Double buildVersion,
      Double seq,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "9.7",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "E1,240"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("6", ""), "2")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (packageFileLink != null && !packageFileLink.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, packageFileLink);
      if (dateLoaded != null && !dateLoaded.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, dateLoaded);
      if (startingPackage != null && !startingPackage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, startingPackage);
      if (installOrder != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(installOrder));
      if (queuedTaskNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, String.valueOf(queuedTaskNumber));
      if (requiredToContinue != null && !requiredToContinue.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, requiredToContinue);
      if (setname != null && !setname.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, setname);
      if (status != null && !status.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, status);
      if (disableOptionDelay != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(disableOptionDelay));
      if (installedBy != null && !installedBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, installedBy);
      if (installStartTime != null && !installStartTime.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, installStartTime);
      if (routineInstallTime != null && !routineInstallTime.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, routineInstallTime);
      if (installCompleteTime != null && !installCompleteTime.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, installCompleteTime);
      if (distributionDate != null && !distributionDate.isEmpty()) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, distributionDate);
      if (buildVersion != null) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(1, String.valueOf(buildVersion));
      if (seq != null) byNode.computeIfAbsent("6", k -> new LinkedHashMap<>()).put(2, String.valueOf(seq));
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

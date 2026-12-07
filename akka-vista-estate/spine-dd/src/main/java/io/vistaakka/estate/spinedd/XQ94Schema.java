package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: XQ | Name: MENU DRIVER | ^DIC(9.4) IEN: 94 | Tier: retire
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 115 total ^DD fields)
 */
public final class XQ94Schema {
  private XQ94Schema() {}

  public static final String PRIMARY_FILE_NUM = "19";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 115;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("19", buildSchema_19());
    map.put("19.1", buildSchema_19_1());
    return Map.copyOf(map);
  }

  private static void addFields_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "X ACTION PRESENT", "xActionPresent", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "REV KEY PRESENT", "revKeyPresent", "SET_OF_CODES", "0", "16", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec(".26", "HEADER PRESENT?", "headerPresent", "SET_OF_CODES", "0", "17", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "MENU TEXT", "menuText", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "UPPERCASE MENU TEXT", "uppercaseMenuText", "STRING", "U", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "OUT OF ORDER MESSAGE", "outOfOrderMessage", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOCK", "lock", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "REVERSE/NEGATIVE LOCK", "reverseNegativeLock", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.6", "CREATOR", "creator", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.7", "HELP FRAME", "helpFrame", "POINTER", "0", "7", "9.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.8", "PRIORITY", "priority", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.9", "PROHIBITED TIMES", "prohibitedTimes", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.91", "TIMES/DAYS PROHIBITED", "timesDaysProhibited", "MULTIPLE", "3.91", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.92", "QUEUING REQUIRED", "queuingRequired", "MULTIPLE", "3.92", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.93", "OUTPUT RESTRICTED?", "outputRestricted", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3.95", "RESTRICT DEVICES?", "restrictDevices", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("3.96", "PERMITTED DEVICE", "permittedDevice", "MULTIPLE", "3.96", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "SET_OF_CODES", "0", "4", "", List.of("A:action", "E:edit", "I:inquire", "M:menu", "P:print", "R:run routine", "O:protocol", "Q:protocol menu", "X:extended action", "S:server", "L:limited", "C:ScreenMan"), true));
    list.add(new FileManDD.FieldSpec("10", "MENU", "menu", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.1", "Short Menu Text", "shortMenuText", "STRING", "10.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISPLAY OPTION?", "displayOption", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PACKAGE", "packageVal", "POINTER", "0", "12", "9.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DELEGABLE", "delegable", "SET_OF_CODES", "0", "13", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "E ACTION PRESENT", "eActionPresent", "SET_OF_CODES", "0", "14", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "EXIT ACTION", "exitAction", "STRING", "15", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ENTRY ACTION", "entryAction", "STRING", "20", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "XQUIT MESSAGE", "xquitMessage", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "XQUIT EXECUTABLE", "xquitExecutable", "STRING", "22", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ROUTINE", "routine", "STRING", "25", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HEADER", "header", "STRING", "26", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DIC {DIC}", "dicDic", "STRING", "30", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "DIC(0)", "dic0", "STRING", "31", "E1,9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DIC(A)", "dicA", "STRING", "32", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DIC(B)", "dicB", "STRING", "33", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DIC(S)", "dicS", "STRING", "34", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "DIC(W)", "dicW", "STRING", "35", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "D.", "d", "STRING", "36", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "DR{DDS}", "drDds", "STRING", "40", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "DDSFILE", "ddsfile", "STRING", "41", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DDSFILE(1)", "ddsfile1", "STRING", "42", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "DDSPAGE", "ddspage", "NUMBER", "43", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "DDSPARM", "ddsparm", "STRING", "43", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIE", "die", "STRING", "50", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DR {DIE}", "drDie", "STRING", "51", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "*DR()", "dr", "STRING", "52", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NO UP-ARROW", "noUpArrow", "SET_OF_CODES", "53", "1", "", List.of("N:NO UP-ARROWING ALLOWED", "OUTOK:UP-ARROW OUT OK, NO BRANCHING", "BACK:BACK JUMPING OK, NO EXIT", "BACKOUTOK:EXIT AND BACK JUMPING OK"), false));
    list.add(new FileManDD.FieldSpec("54", "*DIE(W)", "dieW", "STRING", "54", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DIC {DIP}", "dicDip", "STRING", "60", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PG", "pg", "NUMBER", "61", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "L.", "l", "STRING", "62", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "FLDS", "flds", "STRING", "63", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "BY", "by", "STRING", "64", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "FR", "fr", "STRING", "65", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "TO", "to", "STRING", "66", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "DHD", "dhd", "STRING", "67", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DCOPIES", "dcopies", "NUMBER", "68", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "DIS(0)", "dis0", "STRING", "69", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.1", "DIS(1)", "dis1", "STRING", "69.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.2", "DIS(2)", "dis2", "STRING", "69.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69.3", "DIS(3)", "dis3", "STRING", "69.3", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "IOP", "iop", "STRING", "70", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DHIT", "dhit", "STRING", "71", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "DIOBEG", "diobeg", "STRING", "72", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DIOEND", "dioend", "STRING", "73", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "BY(0)", "by0", "STRING", "76", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.1", "L(0)", "l0", "NUMBER", "79", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.2", "FR(0,N)", "fr0N", "MULTIPLE", "FROM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.3", "TO(0,N)", "to0N", "MULTIPLE", "TO", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76.4", "DISPAR(0,N)", "dispar0N", "MULTIPLE", "SUB", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "DISUPNO", "disupno", "SET_OF_CODES", "79", "2", "", List.of("1:SUPPRESS HEADER IF NO RECORDS"), false));
    list.add(new FileManDD.FieldSpec("78", "DIPCRIT", "dipcrit", "SET_OF_CODES", "79", "3", "", List.of("1:PRINT SEARCH/SORT CRITERIA"), false));
    list.add(new FileManDD.FieldSpec("79", "DIASKHD", "diaskhd", "SET_OF_CODES", "79", "1", "", List.of("0:Do not ask user for a header", "1:Ask user for a header"), false));
    list.add(new FileManDD.FieldSpec("79.5", "DISTEMP", "distemp", "STRING", "79", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "DIC {DIQ}", "dicDiq", "STRING", "80", "E1,64", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DR {DIQ}", "drDiq", "STRING", "81", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "DIQ(0)", "diq0", "SET_OF_CODES", "82", "E1,245", "", List.of("C:Computed Fields", "R:Record Number (IEN)", "B:Both Computed Fields and Record Number (IEN)"), false));
    list.add(new FileManDD.FieldSpec("83", "SUPRESS DEVICE PROMPT", "supressDevicePrompt", "SET_OF_CODES", "83", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "TIMESTAMP", "timestamp", "STRING", "99", "1", "", List.of(), false));
  }

  private static void addFields_19_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("99.1", "TIMESTAMP OF PRIMARY MENU", "timestampOfPrimaryMenu", "STRING", "99.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "*ORDER PRINT ACTION", "orderPrintAction", "STRING", "100", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.1", "*ORDER CANCEL ACTION", "orderCancelAction", "STRING", "100.1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100.2", "*ORDER PURGE ACTION", "orderPurgeAction", "STRING", "100.2", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "INDEPENDENTLY INVOCABLE", "independentlyInvocable", "SET_OF_CODES", "2", "1", "", List.of("n:NO", "y:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "*QUEUED TO RUN AT WHAT TIME", "queuedToRunAtWhatTime", "DATE_FM", "200", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "*DEVICE FOR QUEUED JOB OUTPUT", "deviceForQueuedJobOutput", "STRING", "200", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "*RESCHEDULING FREQUENCY", "reschedulingFrequency", "STRING", "200", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "*QUEUED TO RUN ON VOLUME SET", "queuedToRunOnVolumeSet", "STRING", "200", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "SCHEDULING RECOMMENDED", "schedulingRecommended", "SET_OF_CODES", "200.9", "1", "", List.of("y:YES", "n:NO", "s:STARTUP"), false));
    list.add(new FileManDD.FieldSpec("209.2", "KEEP FROM DELETING", "keepFromDeleting", "SET_OF_CODES", "200.9", "2", "", List.of("y:Yes"), false));
    list.add(new FileManDD.FieldSpec("220", "SERVER BULLETIN", "serverBulletin", "POINTER", "220", "1", "3.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("221", "SERVER ACTION", "serverAction", "SET_OF_CODES", "220", "2", "", List.of("R:RUN IMMEDIATELY", "Q:QUEUE SERVER ROUTINE", "N:NOTIFY MAIL GROUP (DO NOT RUN)", "I:IGNORE REQUESTS"), false));
    list.add(new FileManDD.FieldSpec("222", "SERVER MAIL GROUP", "serverMailGroup", "POINTER", "220", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "SERVER AUDIT", "serverAudit", "SET_OF_CODES", "220", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("224", "SUPRESS BULLETIN", "supressBulletin", "SET_OF_CODES", "220", "5", "", List.of("Y:YES, SUPRESS IT", "N:NO (DEFAULT) SEND A BULLETIN"), false));
    list.add(new FileManDD.FieldSpec("225", "SERVER REPLY", "serverReply", "SET_OF_CODES", "220", "6", "", List.of("N:NO REPLY (DEFAULT)", "E:REPLY ON ERROR ONLY", "R:SEND REPLY IN ALL CASES"), false));
    list.add(new FileManDD.FieldSpec("226", "SAVE REQUEST", "saveRequest", "SET_OF_CODES", "220", "7", "", List.of("0:Do not save request", "1:Save request in Postmaster basket"), false));
    list.add(new FileManDD.FieldSpec("227", "SERVER DEVICE", "serverDevice", "POINTER", "220", "8", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("228", "ZTSK RETENTION DAYS", "ztskRetentionDays", "NUMBER", "220", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ICON", "icon", "STRING", "W", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "TITLE", "title", "STRING", "W", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("320", "RPC", "rpc", "MULTIPLE", "RPC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1613", "PRIMARY MENU", "primaryMenu", "STRING", "1613", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1840", "PROTECTED VARIABLES", "protectedVariables", "STRING", "NOKILL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1916", "*SPECIAL QUEUEING", "specialQueueing", "SET_OF_CODES", "1916", "1", "", List.of("S:STARTUP"), false));
  }

  private static FileManDD.FileSchema buildSchema_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(106);
    addFields_19_0(list);
    addFields_19_1(list);
    return new FileManDD.FileSchema("19", "OPTION", "^DIC(19,", List.copyOf(list));
  }

  private static void addFields_19_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DESCRIPTIVE NAME", "descriptiveName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PERSON LOOKUP", "personLookup", "SET_OF_CODES", "0", "3", "", List.of("l:LOOKUP"), false));
    list.add(new FileManDD.FieldSpec(".04", "KEEP AT TERMINATE", "keepAtTerminate", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "SEND TO J2EE", "sendToJ2ee", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUBORDINATE KEY", "subordinateKey", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "GRANTING CONDITION", "grantingCondition", "STRING", "4", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MUTUALLY EXCLUSIVE KEYS", "mutuallyExclusiveKeys", "MULTIPLE", "5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_19_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_19_1_0(list);
    return new FileManDD.FileSchema("19.1", "SECURITY KEY", "^DIC(19.1,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String menuText,
      String outOfOrderMessage,
      String type,
      String creator,
      String lock,
      String helpFrame,
      Double priority,
      String prohibitedTimes,
      String restrictDevices,
      String displayOption,
      String packageVal,
      String delegable,
      String eActionPresent,
      String xActionPresent,
      String revKeyPresent,
      String headerPresent,
      String outputRestricted,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "19",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (menuText != null && !menuText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, menuText);
      if (outOfOrderMessage != null && !outOfOrderMessage.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, outOfOrderMessage);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, type);
      if (creator != null && !creator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, creator);
      if (lock != null && !lock.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, lock);
      if (helpFrame != null && !helpFrame.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, helpFrame);
      if (priority != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(priority));
      if (prohibitedTimes != null && !prohibitedTimes.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, prohibitedTimes);
      if (restrictDevices != null && !restrictDevices.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, restrictDevices);
      if (displayOption != null && !displayOption.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, displayOption);
      if (packageVal != null && !packageVal.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, packageVal);
      if (delegable != null && !delegable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, delegable);
      if (eActionPresent != null && !eActionPresent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, eActionPresent);
      if (xActionPresent != null && !xActionPresent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, xActionPresent);
      if (revKeyPresent != null && !revKeyPresent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, revKeyPresent);
      if (headerPresent != null && !headerPresent.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, headerPresent);
      if (outputRestricted != null && !outputRestricted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, outputRestricted);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

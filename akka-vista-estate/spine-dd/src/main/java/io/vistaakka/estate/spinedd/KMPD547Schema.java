package io.vistaakka.estate.spinedd;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: KMPD | Name: CAPACITY MANAGEMENT TOOLS | ^DIC(9.4) IEN: 547 | Tier: retire
 *   Owned FileMan Files: 6 (6 with live ^DD schemas, 487 total ^DD fields)
 */
public final class KMPD547Schema {
  private KMPD547Schema() {}

  public static final String PRIMARY_FILE_NUM = "8972.3";
  public static final int DD_FILES_TYPED = 6;
  public static final int DD_FIELDS_TYPED = 487;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("8972.1", buildSchema_8972_1());
    map.put("8972.3", buildSchema_8972_3());
    map.put("8973", buildSchema_8973());
    map.put("8973.1", buildSchema_8973_1());
    map.put("8973.2", buildSchema_8973_2());
    map.put("8973.3", buildSchema_8973_3());
    return Map.copyOf(map);
  }

  private static void addFields_8972_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ENTERED BY", "enteredBy", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CPU TIME", "cpuTime", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DIO REFERENCES", "dioReferences", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "BIO REFERENCES", "bioReferences", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "PAGE FAULTS", "pageFaults", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "M COMMANDS", "mCommands", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "GLOBAL REFERENCES", "globalReferences", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "COUNT", "count", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "ACTIVE", "active", "SET_OF_CODES", "0", "11", "", List.of("0:not active", "1:active"), false));
    list.add(new FileManDD.FieldSpec(".12", "ELAPSED TIME (SECONDS)", "elapsedTimeSeconds", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "BRIEF DESCRIPTION", "briefDescription", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "DATE/TIME LAST EDITED", "dateTimeLastEdited", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "LAST EDITED BY", "lastEditedBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ASSOCIATED ROUTINE", "associatedRoutine", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.04", "AVE CPU TIME", "aveCpuTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.05", "AVE DIO REFERENCES", "aveDioReferences", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.06", "AVE BIO REFERENCES", "aveBioReferences", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.07", "AVE PAGE FAULTS", "avePageFaults", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.08", "AVE M COMMANDS", "aveMCommands", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.09", "AVE GLOBAL REFERENCES", "aveGlobalReferences", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8972_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_8972_1_0(list);
    return new FileManDD.FileSchema("8972.1", "CP CODE EVALUATOR", "^KMPD(8972.1,", List.copyOf(list));
  }

  private static void addFields_8972_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "DATA LOCATION (PIECE)", "dataLocationPiece", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "DISPLAY TEXT", "displayText", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "DISPLAY ON CODE EVALUATOR", "displayOnCodeEvaluator", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8972_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8972_3_0(list);
    return new FileManDD.FileSchema("8972.3", "CP DATA ELEMENTS", "^KMPD(8972.3,", List.copyOf(list));
  }

  private static void addFields_8973_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CM TOOLS CURRENT VERSION", "cmToolsCurrentVersion", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CM TOOLS CURRENT VERSION INST", "cmToolsCurrentVersionInst", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CM TOOLS CURRENT PATCH", "cmToolsCurrentPatch", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "CM TOOLS CURRENT PATCH INST", "cmToolsCurrentPatchInst", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "SAGG CURRENT VERSION", "saggCurrentVersion", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "SAGG CURRENT VERSION INSTALL", "saggCurrentVersionInstall", "DATE_FM", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "SAGG CURRENT PATCH", "saggCurrentPatch", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "SAGG CURRENT PATCH INSTALL", "saggCurrentPatchInstall", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "SAGG DLY BKG START", "saggDlyBkgStart", "DATE_FM", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "SAGG DLY BKG STOP", "saggDlyBkgStop", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "SAGG DLY BKG DELTA", "saggDlyBkgDelta", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "SAGG WKY BKG START", "saggWkyBkgStart", "DATE_FM", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "SAGG WKY BKG STOP", "saggWkyBkgStop", "DATE_FM", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "SAGG WKY BKG DELTA", "saggWkyBkgDelta", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "SAGG WEEKS TO KEEP DATA", "saggWeeksToKeepData", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "SAGG DLY PURGE START", "saggDlyPurgeStart", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "SAGG DLY PURGE STOP", "saggDlyPurgeStop", "DATE_FM", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "SAGG DLY PURGE DELTA", "saggDlyPurgeDelta", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "SAGG WKY PURGE START", "saggWkyPurgeStart", "DATE_FM", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "SAGG WKY PURGE STOP", "saggWkyPurgeStop", "DATE_FM", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "SAGG WKY PURGE DELTA", "saggWkyPurgeDelta", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "RUM CURRENT VERSION", "rumCurrentVersion", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.02", "RUM CURRENT VERSION INSTALL", "rumCurrentVersionInstall", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "RUM CURRENT PATCH", "rumCurrentPatch", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "RUM CURRENT PATCH INSTALL", "rumCurrentPatchInstall", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "RUM DLY BKG START", "rumDlyBkgStart", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "RUM DLY BKG STOP", "rumDlyBkgStop", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "RUM DLY BKG DELTA", "rumDlyBkgDelta", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "RUM WKY BKG START", "rumWkyBkgStart", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "RUM WKY BKG STOP", "rumWkyBkgStop", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "RUM WKY BKG DELTA", "rumWkyBkgDelta", "STRING", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "RUM WEEKS TO KEEP DATA", "rumWeeksToKeepData", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.12", "RUM DLY PURGE START", "rumDlyPurgeStart", "DATE_FM", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.13", "RUM DLY PURGE STOP", "rumDlyPurgeStop", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.14", "RUM DLY PURGE DELTA", "rumDlyPurgeDelta", "STRING", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.15", "RUM WKY PURGE START", "rumWkyPurgeStart", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.16", "RUM WKY PURGE STOP", "rumWkyPurgeStop", "DATE_FM", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.17", "RUM WKY PURGE DELTA", "rumWkyPurgeDelta", "STRING", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.05", "HL7 DLY BKG START", "hl7DlyBkgStart", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.06", "HL7 DLY BKG STOP", "hl7DlyBkgStop", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.07", "HL7 DLY BKG DELTA", "hl7DlyBkgDelta", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.08", "HL7 WKY BKG START", "hl7WkyBkgStart", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.09", "HL7 WKY BKG STOP", "hl7WkyBkgStop", "DATE_FM", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "HL7 WKY BKG DELTA", "hl7WkyBkgDelta", "STRING", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.11", "HL7 WEEKS TO KEEP DATA", "hl7WeeksToKeepData", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.12", "HL7 DLY PURGE START", "hl7DlyPurgeStart", "DATE_FM", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.13", "HL7 DLY PURGE END", "hl7DlyPurgeEnd", "DATE_FM", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.14", "HL7 DLY PURGE DELTA", "hl7DlyPurgeDelta", "STRING", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.15", "HL7 WKY PURGE START", "hl7WkyPurgeStart", "DATE_FM", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.16", "HL7 WKY PURGE END", "hl7WkyPurgeEnd", "DATE_FM", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.17", "HL7 WKY PURGE DELTA", "hl7WkyPurgeDelta", "STRING", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "TIMING DLY BKG START", "timingDlyBkgStart", "DATE_FM", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "TIMING DLY BKG STOP", "timingDlyBkgStop", "DATE_FM", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "TIMING DLY BKG DELTA", "timingDlyBkgDelta", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "TIMING WKY BKG START", "timingWkyBkgStart", "DATE_FM", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "TIMING WKY BKG STOP", "timingWkyBkgStop", "DATE_FM", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "TIMING WKY BKG DELTA", "timingWkyBkgDelta", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "TIMING WEEKS TO KEEP DATA", "timingWeeksToKeepData", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.12", "TIMING DLY PURGE START", "timingDlyPurgeStart", "DATE_FM", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.13", "TIMING DLY PURGE END", "timingDlyPurgeEnd", "DATE_FM", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.14", "TIMING DLY PURGE DELTA", "timingDlyPurgeDelta", "STRING", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.15", "TIMING WKY PURGE START", "timingWkyPurgeStart", "DATE_FM", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.16", "TIMING WKY PURGE END", "timingWkyPurgeEnd", "DATE_FM", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.17", "TIMING WKY PURGE DELTA", "timingWkyPurgeDelta", "STRING", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "SCHEDULED DOWN TIME START", "scheduledDownTimeStart", "DATE_FM", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "SCHEDULED DOWN TIME STOP", "scheduledDownTimeStop", "DATE_FM", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "REASON FOR DOWN TIME", "reasonForDownTime", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.01", "MONITOR UPDATE RATE - MINUTES", "monitorUpdateRateMinutes", "NUMBER", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.02", "MONITOR ALERT - SECONDS", "monitorAlertSeconds", "NUMBER", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CPU", "cpu", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "SAGG TRANSMIT TO", "saggTransmitTo", "MULTIPLE", "21.1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.2", "RUM TRANSMIT TO", "rumTransmitTo", "MULTIPLE", "21.2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.3", "HL7 TRANSMIT TO", "hl7TransmitTo", "MULTIPLE", "21.3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.4", "TIMING TRANSMIT TO", "timingTransmitTo", "MULTIPLE", "21.4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.5", "VISTA MONITOR TRANSMIT TO", "vistaMonitorTransmitTo", "MULTIPLE", "21.5", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8973() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(76);
    addFields_8973_0(list);
    return new FileManDD.FileSchema("8973", "CP PARAMETERS", "^KMPD(8973,", List.copyOf(list));
  }

  private static void addFields_8973_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SENT TO NATIONAL DATABASE", "sentToNationalDatabase", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "NAMESPACE", "namespace", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PROTOCOL", "protocol", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SYNC/ASYNC", "syncAsync", "SET_OF_CODES", "0", "6", "", List.of("1:SYNCHRONOUS", "2:ASYNCHRONOUS"), false));
    list.add(new FileManDD.FieldSpec("1.001", "TRANS TCP TOT CHR (PT)", "transTcpTotChrPt", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.002", "TRANS TCP TOT MESSAGES (PT)", "transTcpTotMessagesPt", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.003", "TRANS TCP TOT SECONDS (PT)", "transTcpTotSecondsPt", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.004", "TRANS MAIL TOT CHR (PT)", "transMailTotChrPt", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.005", "TRANS MAIL TOT MESSAGES (PT)", "transMailTotMessagesPt", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.006", "TRANS MAIL TOT SECONDS (PT)", "transMailTotSecondsPt", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.007", "TRANS UNK TOT CHR (PT)", "transUnkTotChrPt", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.008", "TRANS UNK TOT MESSAGES (PT)", "transUnkTotMessagesPt", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.009", "TRANS UNK TOT SECONDS (PT)", "transUnkTotSecondsPt", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.101", "I/O INCOMING TOT CHR (PT)", "iOIncomingTotChrPt", "STRING", "1.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.102", "I/O INCOMING TOT MESSAGES (PT)", "iOIncomingTotMessagesPt", "STRING", "1.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.103", "I/O INCOMING TOT SECONDS (PT)", "iOIncomingTotSecondsPt", "STRING", "1.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.104", "I/O OUTGOING TOT CHR (PT)", "iOOutgoingTotChrPt", "STRING", "1.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.105", "I/O OUTGOING TOT MESSAGES (PT)", "iOOutgoingTotMessagesPt", "STRING", "1.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.106", "I/O OUTGOING TOT SECONDS (PT)", "iOOutgoingTotSecondsPt", "STRING", "1.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.107", "I/O UNK TOT CHR (PT)", "iOUnkTotChrPt", "STRING", "1.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.108", "I/O UNK TOT MESSAGES (PT)", "iOUnkTotMessagesPt", "STRING", "1.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.109", "I/O UNK TOT SECONDS (PT)", "iOUnkTotSecondsPt", "STRING", "1.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.201", "L/R LOCAL TOT CHR (PT)", "lRLocalTotChrPt", "STRING", "1.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.202", "L/R LOCAL TOT MESSAGES (PT)", "lRLocalTotMessagesPt", "STRING", "1.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.203", "L/R LOCAL TOT SECONDS (PT)", "lRLocalTotSecondsPt", "STRING", "1.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.204", "L/R REMOTE TOT CHR (PT)", "lRRemoteTotChrPt", "STRING", "1.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.205", "L/R REMOTE TOT MESSAGES (PT)", "lRRemoteTotMessagesPt", "STRING", "1.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.206", "L/R REMOTE TOT SECONDS (PT)", "lRRemoteTotSecondsPt", "STRING", "1.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.207", "L/R UNK TOT CHR (PT)", "lRUnkTotChrPt", "STRING", "1.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.208", "L/R UNK TOT MESSAGES (PT)", "lRUnkTotMessagesPt", "STRING", "1.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.209", "L/R UNK TOT SECONDS (PT)", "lRUnkTotSecondsPt", "STRING", "1.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.001", "TRANS TCP TOT CHR (NP)", "transTcpTotChrNp", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.002", "TRANS TCP TOT MESSAGES (NP)", "transTcpTotMessagesNp", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.003", "TRANS TCP TOT SECONDS (NP)", "transTcpTotSecondsNp", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.004", "TRANS MAIL TOT CHR (NP)", "transMailTotChrNp", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.005", "TRANS MAIL TOT MESSAGES (NP)", "transMailTotMessagesNp", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.006", "TRANS MAIL TOT SECONDS (NP)", "transMailTotSecondsNp", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.007", "TRANS UNK TOT CHR (NP)", "transUnkTotChrNp", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.008", "TRANS UNK TOT MESSAGES (NP)", "transUnkTotMessagesNp", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.009", "TRANS UNK TOT SECONDS (NP)", "transUnkTotSecondsNp", "STRING", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.101", "I/O INCOMING TOT CHR (PT)", "iOIncomingTotChrPt2", "STRING", "2.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.102", "I/O INCOMING TOT MESSAGES (NP)", "iOIncomingTotMessagesNp", "STRING", "2.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.103", "I/O INCOMING TOT SECONDS (NP)", "iOIncomingTotSecondsNp", "STRING", "2.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.104", "I/O OUTGOING TOT CHR (NP)", "iOOutgoingTotChrNp", "STRING", "2.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.105", "I/O OUTGOING TOT MESSAGES (NP)", "iOOutgoingTotMessagesNp", "STRING", "2.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.106", "I/O OUTGOING TOT SECONDS (NP)", "iOOutgoingTotSecondsNp", "STRING", "2.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.107", "I/O UNK TOT CHR (NP)", "iOUnkTotChrNp", "STRING", "2.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.108", "I/O UNK TOT MESSAGES (NP)", "iOUnkTotMessagesNp", "STRING", "2.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.109", "I/O UNK TOT SECONDS (NP)", "iOUnkTotSecondsNp", "STRING", "2.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.201", "L/R LOCAL TOT CHR (NP)", "lRLocalTotChrNp", "STRING", "2.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.202", "L/R LOCAL TOT MESSAGES (NP)", "lRLocalTotMessagesNp", "STRING", "2.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.203", "L/R LOCAL TOT SECONDS (NP)", "lRLocalTotSecondsNp", "STRING", "2.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.204", "L/R REMOTE TOT CHR (PT)", "lRRemoteTotChrPt2", "STRING", "2.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.205", "L/R REMOTE TOT MESSAGES (NP)", "lRRemoteTotMessagesNp", "STRING", "2.2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.206", "L/R REMOTE TOT SECONDS (NP)", "lRRemoteTotSecondsNp", "STRING", "2.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.207", "L/R UNK TOT CHR (NP)", "lRUnkTotChrNp", "STRING", "2.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.208", "L/R UNK TOT MESSAGES (NP)", "lRUnkTotMessagesNp", "STRING", "2.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.209", "L/R UNK TOT SECONDS (NP)", "lRUnkTotSecondsNp", "STRING", "2.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.109", "HOUR 8 MSG TO CA CHR (PT)", "hour8MsgToCaChrPt", "STRING", "5.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.11", "HOUR 9 MSG TO CA CHR (PT)", "hour9MsgToCaChrPt", "STRING", "5.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.111", "HOUR 10 MSG TO CA CHR (PT)", "hour10MsgToCaChrPt", "STRING", "5.1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.112", "HOUR 11 MSG TO CA CHR (PT)", "hour11MsgToCaChrPt", "STRING", "5.1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.113", "HOUR 12 MSG TO CA CHR (PT)", "hour12MsgToCaChrPt", "STRING", "5.1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.114", "HOUR 13 MSG TO CA CHR (PT)", "hour13MsgToCaChrPt", "STRING", "5.1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.115", "HOUR 14 MSG TO CA CHR (PT)", "hour14MsgToCaChrPt", "STRING", "5.1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.116", "HOUR 15 MSG TO CA CHR (PT)", "hour15MsgToCaChrPt", "STRING", "5.1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.117", "HOUR 16 MSG TO CA CHR (PT)", "hour16MsgToCaChrPt", "STRING", "5.1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.209", "HOUR 8 MSG TO CA MSGS (PT)", "hour8MsgToCaMsgsPt", "STRING", "5.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.21", "HOUR 9 MSG TO CA MSGS (PT)", "hour9MsgToCaMsgsPt", "STRING", "5.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.211", "HOUR 10 MSG TO CA MSGS (PT)", "hour10MsgToCaMsgsPt", "STRING", "5.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.212", "HOUR 11 MSG TO CA MSGS (PT)", "hour11MsgToCaMsgsPt", "STRING", "5.2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.213", "HOUR 12 MSG TO CA MSGS (PT)", "hour12MsgToCaMsgsPt", "STRING", "5.2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.214", "HOUR 13 MSG TO CA MSGS (PT)", "hour13MsgToCaMsgsPt", "STRING", "5.2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.215", "HOUR 14 MSG TO CA MSGS (PT)", "hour14MsgToCaMsgsPt", "STRING", "5.2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.216", "HOUR 15 MSG TO CA MSGS (PT)", "hour15MsgToCaMsgsPt", "STRING", "5.2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.217", "HOUR 16 MSG TO CA MSGS (PT)", "hour16MsgToCaMsgsPt", "STRING", "5.2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.309", "HOUR 8 MSG TO CA SEC (PT)", "hour8MsgToCaSecPt", "STRING", "5.3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.31", "HOUR 9 MSG TO CA SEC (PT)", "hour9MsgToCaSecPt", "STRING", "5.3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.311", "HOUR 10 MSG TO CA SEC (PT)", "hour10MsgToCaSecPt", "STRING", "5.3", "11", "", List.of(), false));
  }

  private static void addFields_8973_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("5.312", "HOUR 11 MSG TO CA SEC (PT)", "hour11MsgToCaSecPt", "STRING", "5.3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.313", "HOUR 12 MSG TO CA SEC (PT)", "hour12MsgToCaSecPt", "STRING", "5.3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.314", "HOUR 13 MSG TO CA SEC (PT)", "hour13MsgToCaSecPt", "STRING", "5.3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.315", "HOUR 14 MSG TO CA SEC (PT)", "hour14MsgToCaSecPt", "STRING", "5.3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.316", "HOUR 15 MSG TO CA SEC (PT)", "hour15MsgToCaSecPt", "STRING", "5.3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.317", "HOUR 16 MSG TO CA SEC (PT)", "hour16MsgToCaSecPt", "STRING", "5.3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.409", "HOUR 8 PROC TM (CA-AA) (PT)", "hour8ProcTmCaAaPt", "STRING", "5.4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.41", "HOUR 9 PROC TM (CA-AA) (PT)", "hour9ProcTmCaAaPt", "STRING", "5.4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.411", "HOUR 10 PROC TM (CA-AA) (PT)", "hour10ProcTmCaAaPt", "STRING", "5.4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.412", "HOUR 11 PROC TM (CA-AA) (PT)", "hour11ProcTmCaAaPt", "STRING", "5.4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.413", "HOUR 12 PROC TM (CA-AA) (PT)", "hour12ProcTmCaAaPt", "STRING", "5.4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.414", "HOUR 13 PROC TM (CA-AA) (PT)", "hour13ProcTmCaAaPt", "STRING", "5.4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.415", "HOUR 14 PROC TM (CA-AA) (PT)", "hour14ProcTmCaAaPt", "STRING", "5.4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.416", "HOUR 15 PROC TM (CA-AA) (PT)", "hour15ProcTmCaAaPt", "STRING", "5.4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.417", "HOUR 16 PROC TM (CA-AA) (PT)", "hour16ProcTmCaAaPt", "STRING", "5.4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.509", "HOUR 8 PROC CNT (CA-AA) (PT)", "hour8ProcCntCaAaPt", "STRING", "5.5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.51", "HOUR 9 PROC CNT (CA-AA) (PT)", "hour9ProcCntCaAaPt", "STRING", "5.5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.511", "HOUR 10 PROC CNT (CA-AA) (PT)", "hour10ProcCntCaAaPt", "STRING", "5.5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.512", "HOUR 11 PROC CNT (CA-AA) (PT)", "hour11ProcCntCaAaPt", "STRING", "5.5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.513", "HOUR 12 PROC CNT (CA-AA) (PT)", "hour12ProcCntCaAaPt", "STRING", "5.5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.514", "HOUR 13 PROC CNT (CA-AA) (PT)", "hour13ProcCntCaAaPt", "STRING", "5.5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.515", "HOUR 14 PROC CNT (CA-AA) (PT)", "hour14ProcCntCaAaPt", "STRING", "5.5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.516", "HOUR 15 PROC CNT (CA-AA) (PT)", "hour15ProcCntCaAaPt", "STRING", "5.5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.517", "HOUR 16 PROC CNT (CA-AA) (PT)", "hour16ProcCntCaAaPt", "STRING", "5.5", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.709", "HOUR 8 AA TO CA CHR (PT)", "hour8AaToCaChrPt", "STRING", "5.7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.71", "HOUR 9 AA TO CA CHR (PT)", "hour9AaToCaChrPt", "STRING", "5.7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.711", "HOUR 10 AA TO CA CHR (PT)", "hour10AaToCaChrPt", "STRING", "5.7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.712", "HOUR 11 AA TO CA CHR (PT)", "hour11AaToCaChrPt", "STRING", "5.7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.713", "HOUR 12 AA TO CA CHR (PT)", "hour12AaToCaChrPt", "STRING", "5.7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.714", "HOUR 13 AA TO CA CHR (PT)", "hour13AaToCaChrPt", "STRING", "5.7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.715", "HOUR 14 AA TO CA CHR (PT)", "hour14AaToCaChrPt", "STRING", "5.7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.716", "HOUR 15 AA TO CA CHR (PT)", "hour15AaToCaChrPt", "STRING", "5.7", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.717", "HOUR 16 AA TO CA CHR (PT)", "hour16AaToCaChrPt", "STRING", "5.7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.809", "HOUR 8 AA TO CA MSGS (PT)", "hour8AaToCaMsgsPt", "STRING", "5.8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.81", "HOUR 9 AA TO CA MSGS (PT)", "hour9AaToCaMsgsPt", "STRING", "5.8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.811", "HOUR 10 AA TO CA MSGS (PT)", "hour10AaToCaMsgsPt", "STRING", "5.8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.812", "HOUR 11 AA TO CA MSGS (PT)", "hour11AaToCaMsgsPt", "STRING", "5.8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.813", "HOUR 12 AA TO CA MSGS (PT)", "hour12AaToCaMsgsPt", "STRING", "5.8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.814", "HOUR 13 AA TO CA MSGS (PT)", "hour13AaToCaMsgsPt", "STRING", "5.8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.815", "HOUR 14 AA TO CA MSGS (PT)", "hour14AaToCaMsgsPt", "STRING", "5.8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.816", "HOUR 15 AA TO CA MSGS (PT)", "hour15AaToCaMsgsPt", "STRING", "5.8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.817", "HOUR 16 AA TO CA MSGS (PT)", "hour16AaToCaMsgsPt", "STRING", "5.8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.909", "HOUR 8 AA TO CA SEC (PT)", "hour8AaToCaSecPt", "STRING", "5.9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.91", "HOUR 9 AA TO CA SEC (PT)", "hour9AaToCaSecPt", "STRING", "5.9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.911", "HOUR 10 AA TO CA SEC (PT)", "hour10AaToCaSecPt", "STRING", "5.9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.912", "HOUR 11 AA TO CA SEC (PT)", "hour11AaToCaSecPt", "STRING", "5.9", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.913", "HOUR 12 AA TO CA SEC (PT)", "hour12AaToCaSecPt", "STRING", "5.9", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.914", "HOUR 13 AA TO CA SEC (PT)", "hour13AaToCaSecPt", "STRING", "5.9", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.915", "HOUR 14 AA TO CA SEC (PT)", "hour14AaToCaSecPt", "STRING", "5.9", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.916", "HOUR 15 AA TO CA SEC (PT)", "hour15AaToCaSecPt", "STRING", "5.9", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.917", "HOUR 16 AA TO CA SEC (PT)", "hour16AaToCaSecPt", "STRING", "5.9", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.101", "HOUR 0 MSG TO CA CHR (NP)", "hour0MsgToCaChrNp", "STRING", "6.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.102", "HOUR 1 MSG TO CA CHR (NP)", "hour1MsgToCaChrNp", "STRING", "6.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.103", "HOUR 2 MSG TO CA CHR (NP)", "hour2MsgToCaChrNp", "STRING", "6.1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.104", "HOUR 3 MSG TO CA CHR (NP)", "hour3MsgToCaChrNp", "STRING", "6.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.105", "HOUR 4 MSG TO CA CHR (NP)", "hour4MsgToCaChrNp", "STRING", "6.1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.106", "HOUR 5 MSG TO CA CHR (NP)", "hour5MsgToCaChrNp", "STRING", "6.1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.107", "HOUR 6 MSG TO CA CHR (NP)", "hour6MsgToCaChrNp", "STRING", "6.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.108", "HOUR 7 MSG TO CA CHR (NP)", "hour7MsgToCaChrNp", "STRING", "6.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.109", "HOUR 8 MSG TO CA CHR (NP)", "hour8MsgToCaChrNp", "STRING", "6.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.11", "HOUR 9 MSG TO CA CHR (NP)", "hour9MsgToCaChrNp", "STRING", "6.1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.111", "HOUR 10 MSG TO CA CHR (NP)", "hour10MsgToCaChrNp", "STRING", "6.1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.112", "HOUR 11 MSG TO CA CHR (NP)", "hour11MsgToCaChrNp", "STRING", "6.1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.113", "HOUR 12 MSG TO CA CHR (NP)", "hour12MsgToCaChrNp", "STRING", "6.1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.114", "HOUR 13 MSG TO CA CHR (NP)", "hour13MsgToCaChrNp", "STRING", "6.1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.115", "HOUR 14 MSG TO CA CHR (NP)", "hour14MsgToCaChrNp", "STRING", "6.1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.116", "HOUR 15 MSG TO CA CHR (NP)", "hour15MsgToCaChrNp", "STRING", "6.1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.117", "HOUR 16 MSG TO CA CHR (NP)", "hour16MsgToCaChrNp", "STRING", "6.1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.118", "HOUR 17 MSG TO CA CHR (NP)", "hour17MsgToCaChrNp", "STRING", "6.1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.119", "HOUR 18 MSG TO CA CHR (NP)", "hour18MsgToCaChrNp", "STRING", "6.1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "HOUR 19 MSG TO CA CHR (NP)", "hour19MsgToCaChrNp", "STRING", "6.1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.121", "HOUR 20 MSG TO CA CHR (NP)", "hour20MsgToCaChrNp", "STRING", "6.1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.122", "HOUR 21 MSG TO CA CHR (NP)", "hour21MsgToCaChrNp", "STRING", "6.1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.123", "HOUR 22 MSG TO CA CHR (NP)", "hour22MsgToCaChrNp", "STRING", "6.1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.124", "HOUR 23 MSG TO CA CHR (NP)", "hour23MsgToCaChrNp", "STRING", "6.1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.201", "HOUR 0 MSG TO CA MSGS (NP)", "hour0MsgToCaMsgsNp", "STRING", "6.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.202", "HOUR 1 MSG TO CA MSGS (NP)", "hour1MsgToCaMsgsNp", "STRING", "6.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.203", "HOUR 2 MSG TO CA MSGS (NP)", "hour2MsgToCaMsgsNp", "STRING", "6.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.204", "HOUR 3 MSG TO CA MSGS (NP)", "hour3MsgToCaMsgsNp", "STRING", "6.2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.205", "HOUR 4 MSG TO CA MSGS (NP)", "hour4MsgToCaMsgsNp", "STRING", "6.2", "5", "", List.of(), false));
  }

  private static void addFields_8973_1_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("6.206", "HOUR 5 MSG TO CA MSGS (NP)", "hour5MsgToCaMsgsNp", "STRING", "6.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.207", "HOUR 6 MSG TO CA MSGS (NP)", "hour6MsgToCaMsgsNp", "STRING", "6.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.208", "HOUR 7 MSG TO CA MSGS (NP)", "hour7MsgToCaMsgsNp", "STRING", "6.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.209", "HOUR 8 MSG TO CA MSGS (NP)", "hour8MsgToCaMsgsNp", "STRING", "6.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.21", "HOUR 9 MSG TO CA MSGS (NP)", "hour9MsgToCaMsgsNp", "STRING", "6.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.211", "HOUR 10 MSG TO CA MSGS (NP)", "hour10MsgToCaMsgsNp", "STRING", "6.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.212", "HOUR 11 MSG TO CA MSGS (NP)", "hour11MsgToCaMsgsNp", "STRING", "6.2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.213", "HOUR 12 MSG TO CA MSGS (NP)", "hour12MsgToCaMsgsNp", "STRING", "6.2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.214", "HOUR 13 MSG TO CA MSGS (NP)", "hour13MsgToCaMsgsNp", "STRING", "6.2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.215", "HOUR 14 MSG TO CA MSGS (NP)", "hour14MsgToCaMsgsNp", "STRING", "6.2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.216", "HOUR 15 MSG TO CA MSGS (NP)", "hour15MsgToCaMsgsNp", "STRING", "6.2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.217", "HOUR 16 MSG TO CA MSGS (NP)", "hour16MsgToCaMsgsNp", "STRING", "6.2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.218", "HOUR 17 MSG TO CA MSGS (NP)", "hour17MsgToCaMsgsNp", "STRING", "6.2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.219", "HOUR 18 MSG TO CA MSGS (NP)", "hour18MsgToCaMsgsNp", "STRING", "6.2", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.22", "HOUR 19 MSG TO CA MSGS (NP)", "hour19MsgToCaMsgsNp", "STRING", "6.2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.221", "HOUR 20 MSG TO CA MSGS (NP)", "hour20MsgToCaMsgsNp", "STRING", "6.2", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.222", "HOUR 21 MSG TO CA MSGS (NP)", "hour21MsgToCaMsgsNp", "STRING", "6.2", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.223", "HOUR 22 MSG TO CA MSGS (NP)", "hour22MsgToCaMsgsNp", "STRING", "6.2", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.224", "HOUR 23 MSG TO CA MSGS (NP)", "hour23MsgToCaMsgsNp", "STRING", "6.2", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.301", "HOUR 0 MSG TO CA SEC (NP)", "hour0MsgToCaSecNp", "STRING", "6.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.302", "HOUR 1 MSG TO CA SEC (NP)", "hour1MsgToCaSecNp", "STRING", "6.3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.303", "HOUR 2 MSG TO CA SEC (NP)", "hour2MsgToCaSecNp", "STRING", "6.3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.304", "HOUR 3 MSG TO CA SEC (NP)", "hour3MsgToCaSecNp", "STRING", "6.3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.305", "HOUR 4 MSG TO CA SEC (NP)", "hour4MsgToCaSecNp", "STRING", "6.3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.306", "HOUR 5 MSG TO CA SEC (NP)", "hour5MsgToCaSecNp", "STRING", "6.3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.307", "HOUR 6 MSG TO CA SEC (NP)", "hour6MsgToCaSecNp", "STRING", "6.3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.308", "HOUR 7 MSG TO CA SEC (NP)", "hour7MsgToCaSecNp", "STRING", "6.3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.309", "HOUR 8 MSG TO CA SEC (NP)", "hour8MsgToCaSecNp", "STRING", "6.3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.31", "HOUR 9 MSG TO CA SEC (NP)", "hour9MsgToCaSecNp", "STRING", "6.3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.311", "HOUR 10 MSG TO CA SEC (NP)", "hour10MsgToCaSecNp", "STRING", "6.3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.312", "HOUR 11 MSG TO CA SEC (NP)", "hour11MsgToCaSecNp", "STRING", "6.3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.313", "HOUR 12 MSG TO CA SEC (NP)", "hour12MsgToCaSecNp", "STRING", "6.3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.314", "HOUR 13 MSG TO CA SEC (NP)", "hour13MsgToCaSecNp", "STRING", "6.3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.315", "HOUR 14 MSG TO CA SEC (NP)", "hour14MsgToCaSecNp", "STRING", "6.3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.316", "HOUR 15 MSG TO CA SEC (NP)", "hour15MsgToCaSecNp", "STRING", "6.3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.317", "HOUR 16 MSG TO CA SEC (NP)", "hour16MsgToCaSecNp", "STRING", "6.3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.318", "HOUR 17 MSG TO CA SEC (NP)", "hour17MsgToCaSecNp", "STRING", "6.3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.319", "HOUR 18 MSG TO CA SEC (NP)", "hour18MsgToCaSecNp", "STRING", "6.3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.32", "HOUR 19 MSG TO CA SEC (NP)", "hour19MsgToCaSecNp", "STRING", "6.3", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.321", "HOUR 20 MSG TO CA SEC (NP)", "hour20MsgToCaSecNp", "STRING", "6.3", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.322", "HOUR 21 MSG TO CA SEC (NP)", "hour21MsgToCaSecNp", "STRING", "6.3", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.323", "HOUR 22 MSG TO CA SEC (NP)", "hour22MsgToCaSecNp", "STRING", "6.3", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.324", "HOUR 23 MSG TO CA SEC (NP)", "hour23MsgToCaSecNp", "STRING", "6.3", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.401", "HOUR 0 PROC TM (CA-AA) (NP)", "hour0ProcTmCaAaNp", "STRING", "6.4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.402", "HOUR 1 PROC TM (CA-AA) (NP)", "hour1ProcTmCaAaNp", "STRING", "6.4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.403", "HOUR 2 PROC TM (CA-AA) (NP)", "hour2ProcTmCaAaNp", "STRING", "6.4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.404", "HOUR 3 PROC TM (CA-AA) (NP)", "hour3ProcTmCaAaNp", "STRING", "6.4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.405", "HOUR 4 PROC TM (CA-AA) (NP)", "hour4ProcTmCaAaNp", "STRING", "6.4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.406", "HOUR 5 PROC TM (CA-AA) (NP)", "hour5ProcTmCaAaNp", "STRING", "6.4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.407", "HOUR 6 PROC TM (CA-AA) (NP)", "hour6ProcTmCaAaNp", "STRING", "6.4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.408", "HOUR 7 PROC TM (CA-AA) (NP)", "hour7ProcTmCaAaNp", "STRING", "6.4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.409", "HOUR 8 PROC TM (CA-AA) (NP)", "hour8ProcTmCaAaNp", "STRING", "6.4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.41", "HOUR 9 PROC TM (CA-AA) (NP)", "hour9ProcTmCaAaNp", "STRING", "6.4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.411", "HOUR 10 PROC TM (CA-AA) (NP)", "hour10ProcTmCaAaNp", "STRING", "6.4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.412", "HOUR 11 PROC TM (CA-AA) (NP)", "hour11ProcTmCaAaNp", "STRING", "6.4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.413", "HOUR 12 PROC TM (CA-AA) (NP)", "hour12ProcTmCaAaNp", "STRING", "6.4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.414", "HOUR 13 PROC TM (CA-AA) (NP)", "hour13ProcTmCaAaNp", "STRING", "6.4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.415", "HOUR 14 PROC TM (CA-AA) (NP)", "hour14ProcTmCaAaNp", "STRING", "6.4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.416", "HOUR 15 PROC TM (CA-AA) (NP)", "hour15ProcTmCaAaNp", "STRING", "6.4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.417", "HOUR 16 PROC TM (CA-AA) (NP)", "hour16ProcTmCaAaNp", "STRING", "6.4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.418", "HOUR 17 PROC TM (CA-AA) (NP)", "hour17ProcTmCaAaNp", "STRING", "6.4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.419", "HOUR 18 PROC TM (CA-AA) (NP)", "hour18ProcTmCaAaNp", "STRING", "6.4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.42", "HOUR 19 PROC TM (CA-AA) (NP)", "hour19ProcTmCaAaNp", "STRING", "6.4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.421", "HOUR 20 PROC TM (CA-AA) (NP)", "hour20ProcTmCaAaNp", "STRING", "6.4", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.422", "HOUR 21 PROC TM (CA-AA) (NP)", "hour21ProcTmCaAaNp", "STRING", "6.4", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.423", "HOUR 22 PROC TM (CA-AA) (NP)", "hour22ProcTmCaAaNp", "STRING", "6.4", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.424", "HOUR 23 PROC TM (CA-AA) (NP)", "hour23ProcTmCaAaNp", "STRING", "6.4", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.501", "HOUR 0 PROC CNT (CA-AA) (NP)", "hour0ProcCntCaAaNp", "STRING", "6.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.502", "HOUR 1 PROC CNT (CA-AA) (NP)", "hour1ProcCntCaAaNp", "STRING", "6.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.503", "HOUR 2 PROC CNT (CA-AA) (NP)", "hour2ProcCntCaAaNp", "STRING", "6.5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.504", "HOUR 3 PROC CNT (CA-AA) (NP)", "hour3ProcCntCaAaNp", "STRING", "6.5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.505", "HOUR 4 PROC CNT (CA-AA) (NP)", "hour4ProcCntCaAaNp", "STRING", "6.5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.506", "HOUR 5 PROC CNT (CA-AA) (NP)", "hour5ProcCntCaAaNp", "STRING", "6.5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.507", "HOUR 6 PROC CNT (CA-AA) (NP)", "hour6ProcCntCaAaNp", "STRING", "6.5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.508", "HOUR 7 PROC CNT (CA-AA) (NP)", "hour7ProcCntCaAaNp", "STRING", "6.5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.509", "HOUR 8 PROC CNT (CA-AA) (NP)", "hour8ProcCntCaAaNp", "STRING", "6.5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.51", "HOUR 9 PROC CNT (CA-AA) (NP)", "hour9ProcCntCaAaNp", "STRING", "6.5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.511", "HOUR 10 PROC CNT (CA-AA) (NP)", "hour10ProcCntCaAaNp", "STRING", "6.5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.512", "HOUR 11 PROC CNT (CA-AA) (NP)", "hour11ProcCntCaAaNp", "STRING", "6.5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.513", "HOUR 12 PROC CNT (CA-AA) (NP)", "hour12ProcCntCaAaNp", "STRING", "6.5", "13", "", List.of(), false));
  }

  private static void addFields_8973_1_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("6.514", "HOUR 13 PROC CNT (CA-AA) (NP)", "hour13ProcCntCaAaNp", "STRING", "6.5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.515", "HOUR 14 PROC CNT (CA-AA) (NP)", "hour14ProcCntCaAaNp", "STRING", "6.5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.516", "HOUR 15 PROC CNT (CA-AA) (NP)", "hour15ProcCntCaAaNp", "STRING", "6.5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.517", "HOUR 16 PROC CNT (CA-AA) (NP)", "hour16ProcCntCaAaNp", "STRING", "6.5", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.518", "HOUR 17 PROC CNT (CA-AA) (NP)", "hour17ProcCntCaAaNp", "STRING", "6.5", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.519", "HOUR 18 PROC CNT (CA-AA) (NP)", "hour18ProcCntCaAaNp", "STRING", "6.5", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.52", "HOUR 19 PROC CNT (CA-AA) (NP)", "hour19ProcCntCaAaNp", "STRING", "6.5", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.521", "HOUR 20 PROC CNT (CA-AA) (NP)", "hour20ProcCntCaAaNp", "STRING", "6.5", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.522", "HOUR 21 PROC CNT (CA-AA) (NP)", "hour21ProcCntCaAaNp", "STRING", "6.5", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.523", "HOUR 22 PROC CNT (CA-AA) (NP)", "hour22ProcCntCaAaNp", "STRING", "6.5", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.524", "HOUR 23 PROC CNT (CA-AA) (NP)", "hour23ProcCntCaAaNp", "STRING", "6.5", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.701", "HOUR 0 AA TO CA CHR (NP)", "hour0AaToCaChrNp", "STRING", "6.7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.702", "HOUR 1 AA TO CA CHR (NP)", "hour1AaToCaChrNp", "STRING", "6.7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.703", "HOUR 2 AA TO CA CHR (NP)", "hour2AaToCaChrNp", "STRING", "6.7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.704", "HOUR 3 AA TO CA CHR (NP)", "hour3AaToCaChrNp", "STRING", "6.7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.705", "HOUR 4 AA TO CA CHR (NP)", "hour4AaToCaChrNp", "STRING", "6.7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.706", "HOUR 5 AA TO CA CHR (NP)", "hour5AaToCaChrNp", "STRING", "6.7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.707", "HOUR 6 AA TO CA CHR (NP)", "hour6AaToCaChrNp", "STRING", "6.7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.708", "HOUR 7 AA TO CA CHR (NP)", "hour7AaToCaChrNp", "STRING", "6.7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.709", "HOUR 8 AA TO CA CHR (NP)", "hour8AaToCaChrNp", "STRING", "6.7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.71", "HOUR 9 AA TO CA CHR (NP)", "hour9AaToCaChrNp", "STRING", "6.7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.711", "HOUR 10 AA TO CA CHR (NP)", "hour10AaToCaChrNp", "STRING", "6.7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.712", "HOUR 11 AA TO CA CHR (NP)", "hour11AaToCaChrNp", "STRING", "6.7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.713", "HOUR 12 AA TO CA CHR (NP)", "hour12AaToCaChrNp", "STRING", "6.7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.714", "HOUR 13 AA TO CA CHR (NP)", "hour13AaToCaChrNp", "STRING", "6.7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.715", "HOUR 14 AA TO CA CHR (NP)", "hour14AaToCaChrNp", "STRING", "6.7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.716", "HOUR 15 AA TO CA CHR (NP)", "hour15AaToCaChrNp", "STRING", "6.7", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.717", "HOUR 16 AA TO CA CHR (NP)", "hour16AaToCaChrNp", "STRING", "6.7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.718", "HOUR 17 AA TO CA CHR (NP)", "hour17AaToCaChrNp", "STRING", "6.7", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.719", "HOUR 18 AA TO CA CHR (NP)", "hour18AaToCaChrNp", "STRING", "6.7", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.72", "HOUR 19 AA TO CA CHR (NP)", "hour19AaToCaChrNp", "STRING", "6.7", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.721", "HOUR 20 AA TO CA CHR (NP)", "hour20AaToCaChrNp", "STRING", "6.7", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.722", "HOUR 21 AA TO CA CHR (NP)", "hour21AaToCaChrNp", "STRING", "6.7", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.723", "HOUR 22 AA TO CA CHR (NP)", "hour22AaToCaChrNp", "STRING", "6.7", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.724", "HOUR 23 AA TO CA CHR (NP)", "hour23AaToCaChrNp", "STRING", "6.7", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.801", "HOUR 0 AA TO CA MSGS (NP)", "hour0AaToCaMsgsNp", "STRING", "6.8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.802", "HOUR 1 AA TO CA MSGS (NP)", "hour1AaToCaMsgsNp", "STRING", "6.8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.803", "HOUR 2 AA TO CA MSGS (NP)", "hour2AaToCaMsgsNp", "STRING", "6.8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.804", "HOUR 3 AA TO CA MSGS (NP)", "hour3AaToCaMsgsNp", "STRING", "6.8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.805", "HOUR 4 AA TO CA MSGS (NP)", "hour4AaToCaMsgsNp", "STRING", "6.8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.806", "HOUR 5 AA TO CA MSGS (NP)", "hour5AaToCaMsgsNp", "STRING", "6.8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.807", "HOUR 6 AA TO CA MSGS (NP)", "hour6AaToCaMsgsNp", "STRING", "6.8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.808", "HOUR 7 AA TO CA MSGS (NP)", "hour7AaToCaMsgsNp", "STRING", "6.8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.809", "HOUR 8 AA TO CA MSGS (NP)", "hour8AaToCaMsgsNp", "STRING", "6.8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.81", "HOUR 9 AA TO CA MSGS (NP)", "hour9AaToCaMsgsNp", "STRING", "6.8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.811", "HOUR 10 AA TO CA MSGS (NP)", "hour10AaToCaMsgsNp", "STRING", "6.8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.812", "HOUR 11 AA TO CA MSGS (NP)", "hour11AaToCaMsgsNp", "STRING", "6.8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.813", "HOUR 12 AA TO CA MSGS (NP)", "hour12AaToCaMsgsNp", "STRING", "6.8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.814", "HOUR 13 AA TO CA MSGS (NP)", "hour13AaToCaMsgsNp", "STRING", "6.8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.815", "HOUR 14 AA TO CA MSGS (NP)", "hour14AaToCaMsgsNp", "STRING", "6.8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.816", "HOUR 15 AA TO CA MSGS (NP)", "hour15AaToCaMsgsNp", "STRING", "6.8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.817", "HOUR 16 AA TO CA MSGS (NP)", "hour16AaToCaMsgsNp", "STRING", "6.8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.818", "HOUR 17 AA TO CA MSGS (NP)", "hour17AaToCaMsgsNp", "STRING", "6.8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.819", "HOUR 18 AA TO CA MSGS (NP)", "hour18AaToCaMsgsNp", "STRING", "6.8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.82", "HOUR 19 AA TO CA MSGS (NP)", "hour19AaToCaMsgsNp", "STRING", "6.8", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.821", "HOUR 20 AA TO CA MSGS (NP)", "hour20AaToCaMsgsNp", "STRING", "6.8", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.822", "HOUR 21 AA TO CA MSGS (NP)", "hour21AaToCaMsgsNp", "STRING", "6.8", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.823", "HOUR 22 AA TO CA MSGS (NP)", "hour22AaToCaMsgsNp", "STRING", "6.8", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.824", "HOUR 23 AA TO CA MSGS (NP)", "hour23AaToCaMsgsNp", "STRING", "6.8", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.901", "HOUR 0 AA TO CA SEC (NP)", "hour0AaToCaSecNp", "STRING", "6.9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.902", "HOUR 1 AA TO CA SEC (NP)", "hour1AaToCaSecNp", "STRING", "6.9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.903", "HOUR 2 AA TO CA SEC (NP)", "hour2AaToCaSecNp", "STRING", "6.9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.904", "HOUR 3 AA TO CA SEC (NP)", "hour3AaToCaSecNp", "STRING", "6.9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.905", "HOUR 4 AA TO CA SEC (NP)", "hour4AaToCaSecNp", "STRING", "6.9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.906", "HOUR 5 AA TO CA SEC (NP)", "hour5AaToCaSecNp", "STRING", "6.9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.907", "HOUR 6 AA TO CA SEC (NP)", "hour6AaToCaSecNp", "STRING", "6.9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.908", "HOUR 7 AA TO CA SEC (NP)", "hour7AaToCaSecNp", "STRING", "6.9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.909", "HOUR 8 AA TO CA SEC (NP)", "hour8AaToCaSecNp", "STRING", "6.9", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.91", "HOUR 9 AA TO CA SEC (NP)", "hour9AaToCaSecNp", "STRING", "6.9", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.911", "HOUR 10 AA TO CA SEC (NP)", "hour10AaToCaSecNp", "STRING", "6.9", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.912", "HOUR 11 AA TO CA SEC (NP)", "hour11AaToCaSecNp", "STRING", "6.9", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.913", "HOUR 12 AA TO CA SEC (NP)", "hour12AaToCaSecNp", "STRING", "6.9", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.914", "HOUR 13 AA TO CA SEC (NP)", "hour13AaToCaSecNp", "STRING", "6.9", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.915", "HOUR 14 AA TO CA SEC (NP)", "hour14AaToCaSecNp", "STRING", "6.9", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.916", "HOUR 15 AA TO CA SEC (NP)", "hour15AaToCaSecNp", "STRING", "6.9", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.917", "HOUR 16 AA TO CA SEC (NP)", "hour16AaToCaSecNp", "STRING", "6.9", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.918", "HOUR 17 AA TO CA SEC (NP)", "hour17AaToCaSecNp", "STRING", "6.9", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.919", "HOUR 18 AA TO CA SEC (NP)", "hour18AaToCaSecNp", "STRING", "6.9", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.92", "HOUR 19 AA TO CA SEC (NP)", "hour19AaToCaSecNp", "STRING", "6.9", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.921", "HOUR 20 AA TO CA SEC (NP)", "hour20AaToCaSecNp", "STRING", "6.9", "21", "", List.of(), false));
  }

  private static void addFields_8973_1_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("6.922", "HOUR 21 AA TO CA SEC (NP)", "hour21AaToCaSecNp", "STRING", "6.9", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.923", "HOUR 22 AA TO CA SEC (NP)", "hour22AaToCaSecNp", "STRING", "6.9", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.924", "HOUR 23 AA TO CA SEC (NP)", "hour23AaToCaSecNp", "STRING", "6.9", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.001", "TOT CHR (PT)", "totChrPt", "STRING", "99", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.002", "TOT MESSAGES (PT)", "totMessagesPt", "STRING", "99", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.003", "TOT SECONDS (PT)", "totSecondsPt", "STRING", "99", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.004", "TOT CHR (NP)", "totChrNp", "STRING", "99", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.005", "TOT MESSAGES (NP)", "totMessagesNp", "STRING", "99", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.006", "TOT SECONDS (NP)", "totSecondsNp", "STRING", "99", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.201", "TOT MSG UNIT CHR", "totMsgUnitChr", "STRING", "99.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.202", "TOT MSG UNIT MSGS", "totMsgUnitMsgs", "STRING", "99.2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.203", "TOT MSG UNIT SEC", "totMsgUnitSec", "STRING", "99.2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.206", "MSG UNIT TYPE(S)", "msgUnitTypeS", "STRING", "99.2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.207", "MSG UNIT PROTOCOL", "msgUnitProtocol", "STRING", "99.2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.208", "MSG UNIT PROTOCOL - INFERRED", "msgUnitProtocolInferred", "STRING", "99.2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.209", "MSG UNIT NAMESPACE", "msgUnitNamespace", "STRING", "99.2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.21", "MSG UNIT NAMESPACE - INFERRED", "msgUnitNamespaceInferred", "STRING", "99.2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.211", "CONTACTED SITE NUMBER", "contactedSiteNumber", "STRING", "99.2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.212", "CONTACTED SITE NAME", "contactedSiteName", "STRING", "99.2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.213", "CONTACTED SITE LOCAL/REMOTE", "contactedSiteLocalRemote", "STRING", "99.2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.301", "TOT MSG UNIT CHR (PT)", "totMsgUnitChrPt", "STRING", "99.3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.302", "TOT MSG UNIT MSGS (PT)", "totMsgUnitMsgsPt", "STRING", "99.3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.303", "TOT MSG UNIT SEC (PT)", "totMsgUnitSecPt", "STRING", "99.3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.304", "TOT MSG UNIT CHR (NP)", "totMsgUnitChrNp", "STRING", "99.3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.305", "TOT MSG UNIT MSGS (NP)", "totMsgUnitMsgsNp", "STRING", "99.3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.306", "TOT MSG UNIT SEC (NP)", "totMsgUnitSecNp", "STRING", "99.3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.307", "TOT MSG UNIT CHR (PT&NP)", "totMsgUnitChrPtNp", "STRING", "99.3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.308", "TOT MSG UNIT MSGS (PT&NP)", "totMsgUnitMsgsPtNp", "STRING", "99.3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.309", "TOT MSG UNIT SEC (PT&NP)", "totMsgUnitSecPtNp", "STRING", "99.3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.401", "TOT MSG TO CA CHR (PT)", "totMsgToCaChrPt", "STRING", "99.4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.402", "TOT MSG TO CA CHR (NP)", "totMsgToCaChrNp", "STRING", "99.4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.403", "TOT MSG TO CA COUNT (PT)", "totMsgToCaCountPt", "STRING", "99.4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.404", "TOT MSG TO CA COUNT (NP)", "totMsgToCaCountNp", "STRING", "99.4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.405", "TOT MSG TO CA SEC (PT)", "totMsgToCaSecPt", "STRING", "99.4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.406", "TOT MSG TO CA SEC (NP)", "totMsgToCaSecNp", "STRING", "99.4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.407", "TOT PROC TM (CA-AA) (PT)", "totProcTmCaAaPt", "STRING", "99.4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.408", "TOT PROC TM (CA-AA) (NP)", "totProcTmCaAaNp", "STRING", "99.4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.409", "TOT PROC CNT (CA-AA) (PT)", "totProcCntCaAaPt", "STRING", "99.4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.41", "TOT PROC CNT (CA-AA) (NP)", "totProcCntCaAaNp", "STRING", "99.4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.411", "TOT AA TO CA CHR (PT)", "totAaToCaChrPt", "STRING", "99.4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.412", "TOT AA TO CA CHR (NP)", "totAaToCaChrNp", "STRING", "99.4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.413", "TOT AA TO CA COUNT (PT)", "totAaToCaCountPt", "STRING", "99.4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.414", "TOT AA TO CA COUNT (NP)", "totAaToCaCountNp", "STRING", "99.4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.415", "TOT AA TO CA SEC (PT)", "totAaToCaSecPt", "STRING", "99.4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.416", "TOT AA TO CA SEC (NP)", "totAaToCaSecNp", "STRING", "99.4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.501", "TOT MSG UNIT COUNT (PT)", "totMsgUnitCountPt", "STRING", "99.5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.502", "TOT MSG UNIT COUNT (NP)", "totMsgUnitCountNp", "STRING", "99.5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.503", "TOT MSG UNIT COUNT (PT&NP)", "totMsgUnitCountPtNp", "STRING", "99.5", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8973_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(368);
    addFields_8973_1_0(list);
    addFields_8973_1_1(list);
    addFields_8973_1_2(list);
    addFields_8973_1_3(list);
    addFields_8973_1_4(list);
    return new FileManDD.FileSchema("8973.1", "CM HL7 DATA", "^KMPD(8973.1,", List.copyOf(list));
  }

  private static void addFields_8973_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER", "identifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SENT TO NATIONAL DATABASE", "sentToNationalDatabase", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "SERVER START DATE/TIME", "serverStartDateTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SERVER DELTA", "serverDelta", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NEW PERSON", "newPerson", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CLIENT NAME", "clientName", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "KMPTMP SUBSCRIPT", "kmptmpSubscript", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "TITLE", "title", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "IP ADDRESS", "ipAddress", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "DAILY - SENT TO NATIONAL DB", "dailySentToNationalDb", "SET_OF_CODES", "0", "10", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_8973_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_8973_2_0(list);
    return new FileManDD.FileSchema("8973.2", "CP TIMING", "^KMPD(8973.2,", List.copyOf(list));
  }

  private static void addFields_8973_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".03", "LOCAL/REMOTE", "localRemote", "SET_OF_CODES", "0", "3", "", List.of("0:LOCAL", "1:REMOTE"), false));
    list.add(new FileManDD.FieldSpec("2.01", "DISPLAY TEXT", "displayText", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFINITION", "definition", "WORD_PROCESSING", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_8973_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_8973_3_0(list);
    return new FileManDD.FileSchema("8973.3", "CP REPORTS", "^KMPD(8973.3,", List.copyOf(list));
  }

  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String active,
      Double dataLocationPiece,
      String displayText,
      String displayOnCodeEvaluator,
      Map<String, String> extendedFields) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "8972.3",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (active != null && !active.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, active);
      if (dataLocationPiece != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(dataLocationPiece));
      if (displayText != null && !displayText.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, displayText);
      if (displayOnCodeEvaluator != null && !displayOnCodeEvaluator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, displayOnCodeEvaluator);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}

package io.vistaakka.estate.wave2;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.TypeName;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Akka SDK 3.7.3 Event Sourced Entity for VistA Package:
 *   Prefix: MC2 | Name: MEDICINE-2 | ^DIC(9.4) IEN: 172 | Wave: 2
 *   Owned FileMan Files: 38 (38 with live ^DD schemas, 112 total ^DD fields) | Primary File: #698.4 (^MCAR(698.4,)
 *   Mapped RPCs: 0 | MUMPS Routines: 1
 */
@Component(id = "vista-mc2-172")
public class MC2172Entity extends EventSourcedEntity<MC2172Entity.State, MC2172Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("690.2:^MCAR(690.2,", "690.5:^MCAR(690.5,", "693:^MCAR(693,", "693.2:^MCAR(693.2,", "693.3:^MCAR(693.3,", "693.5:^MCAR(693.5,", "694.1:^MCAR(694.1,", "694.8:^MCAR(694.8,", "695.1:^MCAR(695.1,", "695.3:^MCAR(695.3,", "695.4:^MCAR(695.4,", "695.5:^MCAR(695.5,", "695.6:^MCAR(695.6,", "695.8:^MCAR(695.8,", "695.9:^MCAR(695.9,", "696:^MCAR(696,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "698.4";
  public static final int DD_FILES_TYPED = 38;
  public static final int DD_FIELDS_TYPED = 112;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("690.2", buildSchema_690_2());
    map.put("690.5", buildSchema_690_5());
    map.put("693", buildSchema_693());
    map.put("693.2", buildSchema_693_2());
    map.put("693.3", buildSchema_693_3());
    map.put("693.5", buildSchema_693_5());
    map.put("694.1", buildSchema_694_1());
    map.put("694.8", buildSchema_694_8());
    map.put("695.1", buildSchema_695_1());
    map.put("695.3", buildSchema_695_3());
    map.put("695.4", buildSchema_695_4());
    map.put("695.5", buildSchema_695_5());
    map.put("695.6", buildSchema_695_6());
    map.put("695.8", buildSchema_695_8());
    map.put("695.9", buildSchema_695_9());
    map.put("696", buildSchema_696());
    map.put("696.1", buildSchema_696_1());
    map.put("696.2", buildSchema_696_2());
    map.put("696.3", buildSchema_696_3());
    map.put("696.4", buildSchema_696_4());
    map.put("696.5", buildSchema_696_5());
    map.put("696.7", buildSchema_696_7());
    map.put("696.9", buildSchema_696_9());
    map.put("697", buildSchema_697());
    map.put("698.4", buildSchema_698_4());
    map.put("698.6", buildSchema_698_6());
    map.put("698.9", buildSchema_698_9());
    map.put("699.55", buildSchema_699_55());
    map.put("699.57", buildSchema_699_57());
    map.put("699.6", buildSchema_699_6());
    map.put("699.81", buildSchema_699_81());
    map.put("699.82", buildSchema_699_82());
    map.put("699.83", buildSchema_699_83());
    map.put("699.84", buildSchema_699_84());
    map.put("699.85", buildSchema_699_85());
    map.put("699.86", buildSchema_699_86());
    map.put("699.88", buildSchema_699_88());
    map.put("700.1", buildSchema_700_1());
    return Map.copyOf(map);
  }

  private static void addFields_690_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT VIEW TEMPLATE NAME", "printViewTemplateName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRIMARY FILE", "primaryFile", "POINTER", "0", "2", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELD", "field", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SUB-FILE", "subFile", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PROCEDURE", "procedure", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "Type", "type", "SET_OF_CODES", "0", "3", "", List.of("F:Full", "B:Brief", "C:Custom"), false));
  }

  private static FileManDD.FileSchema buildSchema_690_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_690_2_0(list);
    return new FileManDD.FileSchema("690.2", "MEDICINE VIEW", "^MCAR(690.2,", List.copyOf(list));
  }

  private static void addFields_690_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ASTM EXTENSION", "astmExtension", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTIONS", "descriptions", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_690_5_0(list);
    return new FileManDD.FileSchema("690.5", "ASTM", "^MCAR(690.5,", List.copyOf(list));
  }

  private static void addFields_693_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ICD POINTER", "icdPointer", "POINTER", "0", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MEDICAL PACKAGE USE", "medicalPackageUse", "SET_OF_CODES", "0", "4", "", List.of("C:CARDIOLOGY", "H:HEMATOLOGY", "P:PULMONARY"), false));
  }

  private static FileManDD.FileSchema buildSchema_693() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_693_0(list);
    return new FileManDD.FileSchema("693", "MEDICAL DESCRIPTION", "^MCAR(693,", List.copyOf(list));
  }

  private static void addFields_693_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTERPRETATION", "interpretation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "SET_OF_CODES", "0", "2", "", List.of("C:CATHETERIZATION", "P:PULMONARY FUNCTION TEST"), false));
  }

  private static FileManDD.FileSchema buildSchema_693_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_693_2_0(list);
    return new FileManDD.FileSchema("693.2", "INTERPRETATION", "^MCAR(693.2,", List.copyOf(list));
  }

  private static void addFields_693_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INTERPRETATION", "interpretation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE NUMBER", "codeNumber", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF CODE", "typeOfCode", "SET_OF_CODES", "0", "3", "", List.of("R:RHYTHM", "C:CONFIGURATION", "P:PACING"), true));
  }

  private static FileManDD.FileSchema buildSchema_693_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_693_3_0(list);
    return new FileManDD.FileSchema("693.3", "ECG INTERPRETATION", "^MCAR(693.3,", List.copyOf(list));
  }

  private static void addFields_693_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TOPOGRAPHY", "topography", "POINTER", "0", "2", "61", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_693_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_693_5_0(list);
    return new FileManDD.FileSchema("693.5", "RECORDING SITE", "^MCAR(693.5,", List.copyOf(list));
  }

  private static void addFields_694_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INDICATION", "indication", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL TYPE", "medicalType", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_694_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_694_1_0(list);
    return new FileManDD.FileSchema("694.1", "INDICATION", "^MCAR(694.1,", List.copyOf(list));
  }

  private static void addFields_694_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UNITS", "units", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CODE", "code", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PARENT", "parent", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("7", "ENTRY DATE", "entryDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "ENTERING USER", "enteringUser", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "DATE OF INACTIVITY", "dateOfInactivity", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PROCEDURE/SUBSPECIALTY", "procedureSubspecialty", "POINTER", "2", "1", "697.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_694_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_694_8_0(list);
    return new FileManDD.FileSchema("694.8", "PROCEDURE TERM", "^MCAR(694.8,", List.copyOf(list));
  }

  private static void addFields_695_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CURRENT ENTRY", "currentEntry", "SET_OF_CODES", "0", "2", "", List.of("1:CURRENTLY USED ENTRY."), false));
  }

  private static FileManDD.FileSchema buildSchema_695_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_695_1_0(list);
    return new FileManDD.FileSchema("695.1", "REGIONAL WALL MOTION", "^MCAR(695.1,", List.copyOf(list));
  }

  private static void addFields_695_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE FIELD", "procedureField", "POINTER", "0", "3", "61.5", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_695_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_695_3_0(list);
    return new FileManDD.FileSchema("695.3", "CATH PROCEDURE", "^MCAR(695.3,", List.copyOf(list));
  }

  private static void addFields_695_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RISK FACTOR", "riskFactor", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SURGERY RISK FACTOR?", "surgeryRiskFactor", "SET_OF_CODES", "0", "2", "", List.of("1:USED AS CARDIAC SURGERY RISK FACTOR"), false));
  }

  private static FileManDD.FileSchema buildSchema_695_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_695_4_0(list);
    return new FileManDD.FileSchema("695.4", "PAST HISTORY AND RISK FACTOR", "^MCAR(695.4,", List.copyOf(list));
  }

  private static void addFields_695_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FUNCTION FIELD", "functionField", "POINTER", "0", "2", "61.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MEDICAL USE", "medicalUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_695_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_695_5_0(list);
    return new FileManDD.FileSchema("695.5", "SYMPTOM", "^MCAR(695.5,", List.copyOf(list));
  }

  private static void addFields_695_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_695_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_695_6_0(list);
    return new FileManDD.FileSchema("695.6", "HEART CATHETER", "^MCAR(695.6,", List.copyOf(list));
  }

  private static void addFields_695_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICIAL PACKAGE USE", "medicialPackageUse", "SET_OF_CODES", "0", "2", "", List.of("E:REASON FOR STOPPING (ETT)", "P:REASON FOR PACEMAKER GENERATOR CHANGE", "L:PACEMAKER LEAD CHANGE", "R:REPROGAMMING PACEMAKER", "T:REASON FOR TRANSMITTING REPORT", "PF:REASON FOR STOPPING (PFT)"), false));
  }

  private static FileManDD.FileSchema buildSchema_695_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_695_8_0(list);
    return new FileManDD.FileSchema("695.8", "REASON (MEDICINE)", "^MCAR(695.8,", List.copyOf(list));
  }

  private static void addFields_695_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MORPHOLOGY FIELD", "morphologyField", "POINTER", "0", "2", "61.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_695_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_695_9_0(list);
    return new FileManDD.FileSchema("695.9", "NORMALITY OF CORONARY VESSEL", "^MCAR(695.9,", List.copyOf(list));
  }

  private static void addFields_696_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "SET_OF_CODES", "0", "2", "", List.of("R:RCA", "L:LAD", "C:CIRC", "X:RCA AND LAD", "Y:RCA AND CIRC", "Z:LAD AND CIRC"), true));
    list.add(new FileManDD.FieldSpec("2", "TOPOGRAPHY", "topography", "POINTER", "0", "3", "61", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_696() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_696_0(list);
    return new FileManDD.FileSchema("696", "SEGMENT OF CORONARY ARTERIES", "^MCAR(696,", List.copyOf(list));
  }

  private static void addFields_696_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRESSURE GRADIENT", "pressureGradient", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_696_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_696_1_0(list);
    return new FileManDD.FileSchema("696.1", "PERCENTAGE LESION", "^MCAR(696.1,", List.copyOf(list));
  }

  private static void addFields_696_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MORPHOLOGY FIELD", "morphologyField", "POINTER", "0", "2", "61.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_696_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_696_2_0(list);
    return new FileManDD.FileSchema("696.2", "LESION MORPHOLOGY", "^MCAR(696.2,", List.copyOf(list));
  }

  private static void addFields_696_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_696_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_696_3_0(list);
    return new FileManDD.FileSchema("696.3", "MORPHOLOGY OF DISTAL VESSEL", "^MCAR(696.3,", List.copyOf(list));
  }

  private static void addFields_696_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_696_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_696_4_0(list);
    return new FileManDD.FileSchema("696.4", "BYPASS GRAFT SEGMENT", "^MCAR(696.4,", List.copyOf(list));
  }

  private static void addFields_696_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPLAY CODE", "displayCode", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_696_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_696_5_0(list);
    return new FileManDD.FileSchema("696.5", "LEFT VENTRICULOGRAPHY", "^MCAR(696.5,", List.copyOf(list));
  }

  private static void addFields_696_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_696_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_696_7_0(list);
    return new FileManDD.FileSchema("696.7", "MITRAL REGURG ON LV GRAM", "^MCAR(696.7,", List.copyOf(list));
  }

  private static void addFields_696_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_696_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_696_9_0(list);
    return new FileManDD.FileSchema("696.9", "COMPLICATION", "^MCAR(696.9,", List.copyOf(list));
  }

  private static void addFields_697_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*PROCEDURE", "procedure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PROCEDURE NAME", "procedureName", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOPOGRAPHY", "topography", "POINTER", "0", "2", "61", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_697() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_697_0(list);
    return new FileManDD.FileSchema("697", "ANATOMY", "^MCAR(697,", List.copyOf(list));
  }

  private static void addFields_698_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODEL NUMBER/NAME", "modelNumberName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE OF EQUIPMENT", "typeOfEquipment", "SET_OF_CODES", "0", "2", "", List.of("G:GENERATOR", "A:A LEAD", "V:V LEAD", "AV:BOTH A LEAD AND V LEAD", "P:PSA ANALYZER", "T:TELEPHONE TRANSMITTER"), false));
    list.add(new FileManDD.FieldSpec("2", "MANUFACTURER", "manufacturer", "POINTER", "0", "3", "698.6", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_698_4_0(list);
    return new FileManDD.FileSchema("698.4", "PACEMAKER EQUIPMENT", "^MCAR(698.4,", List.copyOf(list));
  }

  private static void addFields_698_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MNEMONIC", "mnemonic", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_698_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_698_6_0(list);
    return new FileManDD.FileSchema("698.6", "PACEMAKER MANUFACTURER", "^MCAR(698.6,", List.copyOf(list));
  }

  private static void addFields_698_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ECG RHYTHM", "ecgRhythm", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_698_9_0(list);
    return new FileManDD.FileSchema("698.9", "NON-MAGNET ECG RHYTHM", "^MCAR(698.9,", List.copyOf(list));
  }

  private static void addFields_699_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE", "procedure", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_55_0(list);
    return new FileManDD.FileSchema("699.55", "GROSS", "^MCAR(699.55,", List.copyOf(list));
  }

  private static void addFields_699_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE", "procedure", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_57_0(list);
    return new FileManDD.FileSchema("699.57", "MODIFIER", "^MCAR(699.57,", List.copyOf(list));
  }

  private static void addFields_699_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "*PROCEDURE", "procedure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "PROCEDURE NAME", "procedureName", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INDICATED THERAPY USE", "indicatedTherapyUse", "SET_OF_CODES", "0", "2", "", List.of("1:INDICATED THERAPY-GI", "2:INDICATED THERAPY-PULMONARY", "12:INDICATED THERAPY-BOTH"), false));
    list.add(new FileManDD.FieldSpec("3", "CATH SURGICAL RISK PROCEDURE", "cathSurgicalRiskProcedure", "SET_OF_CODES", "0", "3", "", List.of("S:USED ON CATH SURGICAL RISK REPORT"), false));
  }

  private static FileManDD.FileSchema buildSchema_699_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_699_6_0(list);
    return new FileManDD.FileSchema("699.6", "DIAG/THERAP INTERVENT", "^MCAR(699.6,", List.copyOf(list));
  }

  private static void addFields_699_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENDOSCOPIC RESULTS", "endoscopicResults", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_81_0(list);
    return new FileManDD.FileSchema("699.81", "RESULTS", "^MCAR(699.81,", List.copyOf(list));
  }

  private static void addFields_699_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_699_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_699_82_0(list);
    return new FileManDD.FileSchema("699.82", "CONSULTATION TYPE", "^MCAR(699.82,", List.copyOf(list));
  }

  private static void addFields_699_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL USE", "medicalUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_83_0(list);
    return new FileManDD.FileSchema("699.83", "LOCATION OF PAIN/PNEUMONIAS", "^MCAR(699.83,", List.copyOf(list));
  }

  private static void addFields_699_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "SET_OF_CODES", "0", "2", "", List.of("G:GI", "P:PULMONARY"), false));
  }

  private static FileManDD.FileSchema buildSchema_699_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_84_0(list);
    return new FileManDD.FileSchema("699.84", "DISEASE EVALUATION", "^MCAR(699.84,", List.copyOf(list));
  }

  private static void addFields_699_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_85_0(list);
    return new FileManDD.FileSchema("699.85", "FOLLOWUP DEVICE/THERAPY", "^MCAR(699.85,", List.copyOf(list));
  }

  private static void addFields_699_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_699_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_699_86_0(list);
    return new FileManDD.FileSchema("699.86", "SURVEILLANCE", "^MCAR(699.86,", List.copyOf(list));
  }

  private static void addFields_699_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_699_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_699_88_0(list);
    return new FileManDD.FileSchema("699.88", "NON-ENDOSCOPIC PROCEDURE", "^MCAR(699.88,", List.copyOf(list));
  }

  private static void addFields_700_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SEX TYPE", "sexType", "SET_OF_CODES", "1", "1", "", List.of("M:MALE", "F:FEMALE"), true));
    list.add(new FileManDD.FieldSpec("1", "TLC", "tlc", "POINTER", "TLC", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VC", "vc", "POINTER", "VC", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FVC", "fvc", "POINTER", "FVC", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FRC", "frc", "POINTER", "FRC", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RV", "rv", "POINTER", "RV", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FEV1", "fev1", "POINTER", "FEV1", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PF", "pf", "POINTER", "PF", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FEF25-75", "fef2575", "POINTER", "FEF2575", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "MVV", "mvv", "POINTER", "MVV", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DLCO-SB", "dlcoSb", "POINTER", "DLCOSB", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TLC,VC,FVC,FEV1 CORR.-BLACK", "tlcVcFvcFev1CorrBlack", "POINTER", "RC", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TLC,VC,FVC,FEV1 CORR.-ORIENTAL", "tlcVcFvcFev1CorrOriental", "POINTER", "RC", "2", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FRC,RV CORR.-BLACK", "frcRvCorrBlack", "POINTER", "RC", "3", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "FEF25-75 RACE CORR.-BLACK", "fef2575RaceCorrBlack", "POINTER", "RC", "4", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.01", "MVV CORR.-BLACK", "mvvCorrBlack", "POINTER", "RC", "5", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.02", "MVV CORR.-ORIENTAL", "mvvCorrOriental", "POINTER", "RC", "6", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COHB CORRECTION", "cohbCorrection", "POINTER", "COHB", "1", "700.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "HB CORRECTION", "hbCorrection", "POINTER", "HB", "1", "700.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_700_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_700_1_0(list);
    return new FileManDD.FileSchema("700.1", "PFT PREDICTED VALUES", "^MCAR(700.1,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(698.4) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String modelNumberName,
      String typeOfEquipment,
      String manufacturer,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "698.4",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (modelNumberName != null && !modelNumberName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, modelNumberName);
      if (typeOfEquipment != null && !typeOfEquipment.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, typeOfEquipment);
      if (manufacturer != null && !manufacturer.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, manufacturer);
      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }

  public record RecordEntry(String fileNum, String ien, String site, Map<String, String> fields) {}

  public record RawFileManNodeCommand(String fileNum, String ien, String site, Map<String, String> rawNodes) {}

  public record RpcCommand(String rpcName, String site, String outcome) {}

  public record State(
      String entityId,
      String packagePrefix,
      int packageIen,
      long eventSeq,
      Map<String, PrimaryRecord> primaryRecords,
      Map<String, RecordEntry> records,
      List<String> executedRpcs) {

    public static State empty(String id) {
      return new State(id, "MC2", 172, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mc2-172-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mc2-172-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mc2-172-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MC2172Entity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public State emptyState() {
    return State.empty(entityId);
  }

  public Effect<State> upsertPrimary(PrimaryRecord rec) {
    if (rec == null || rec.ien() == null || rec.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    return effects().persist(new Event.PrimaryRecordUpserted(rec)).thenReply(s -> s);
  }

  public Effect<State> ingestRawFileManNodes(RawFileManNodeCommand cmd) {
    if (cmd == null || cmd.ien() == null || cmd.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    String fnum = (cmd.fileNum() == null || cmd.fileNum().isBlank()) ? PRIMARY_FILE_NUM : cmd.fileNum();
    if (PRIMARY_FILE_NUM.equals(fnum)) {
      PrimaryRecord parsed = PrimaryRecord.fromFileManNodes(cmd.ien(), cmd.site(), cmd.rawNodes());
      return effects().persist(new Event.PrimaryRecordUpserted(parsed)).thenReply(s -> s);
    }
    FileManDD.FileSchema schema = FILE_SCHEMAS.get(fnum);
    Map<String, String> fields = (schema != null) ? schema.parseRawNodes(cmd.rawNodes()) : cmd.rawNodes();
    return effects().persist(new Event.RecordUpserted(new RecordEntry(fnum, cmd.ien(), cmd.site(), fields))).thenReply(s -> s);
  }

  public Effect<State> upsertRecord(RecordEntry entry) {
    if (entry == null || entry.ien() == null || entry.ien().isBlank()) {
      return effects().error("FileMan IEN is required");
    }
    FileManDD.FileSchema schema = FILE_SCHEMAS.get(entry.fileNum());
    if (schema != null) {
      List<String> errs = schema.validate(entry.fields());
      if (!errs.isEmpty()) {
        return effects().error("FileMan ^DD validation failed: " + String.join("; ", errs));
      }
    }
    return effects().persist(new Event.RecordUpserted(entry)).thenReply(s -> s);
  }

  public Effect<State> recordRpcCall(RpcCommand cmd) {
    if (cmd == null || cmd.rpcName() == null || cmd.rpcName().isBlank()) {
      return effects().error("RPC name is required");
    }
    return effects().persist(new Event.RpcExecuted(cmd.rpcName(), cmd.site(), cmd.outcome())).thenReply(s -> s);
  }

  public ReadOnlyEffect<State> getState() {
    return effects().reply(currentState());
  }

  @Override
  public State applyEvent(Event event) {
    var cur = currentState();
    return switch (event) {
      case Event.PrimaryRecordUpserted e -> {
        var next = new LinkedHashMap<>(cur.primaryRecords());
        next.put(e.record().site() + ":" + e.record().ien(), e.record());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            Map.copyOf(next), cur.records(), cur.executedRpcs());
      }
      case Event.RecordUpserted e -> {
        var next = new LinkedHashMap<>(cur.records());
        next.put(e.entry().site() + ":" + e.entry().fileNum() + ":" + e.entry().ien(), e.entry());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            cur.primaryRecords(), Map.copyOf(next), cur.executedRpcs());
      }
      case Event.RpcExecuted e -> {
        var list = new ArrayList<>(cur.executedRpcs());
        list.add(e.site() + ":" + e.rpcName() + "=" + e.outcome());
        yield new State(cur.entityId(), cur.packagePrefix(), cur.packageIen(), cur.eventSeq() + 1,
            cur.primaryRecords(), cur.records(), List.copyOf(list));
      }
    };
  }
}

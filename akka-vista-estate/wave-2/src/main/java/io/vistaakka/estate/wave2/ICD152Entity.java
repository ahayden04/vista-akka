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
 *   Prefix: ICD | Name: DRG GROUPER | ^DIC(9.4) IEN: 152 | Wave: 2
 *   Owned FileMan Files: 26 (26 with live ^DD schemas, 196 total ^DD fields) | Primary File: #83.51 (^ICDD(83.51,)
 *   Mapped RPCs: 0 | MUMPS Routines: 508
 */
@Component(id = "vista-icd-152")
public class ICD152Entity extends EventSourcedEntity<ICD152Entity.State, ICD152Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("80:^ICD9(", "80.1:^ICD0(", "80.2:^ICD(", "80.3:^ICM(", "80.4:^ICDS(", "80.5:^ICDRS(", "80.6:^ICDHAC(", "80.7:^ICDYZ(80.7,", "80.8:^ICDYZ(80.8,", "80.9:^ICDYZ(80.9,", "82:^ICDID(", "82.1:^ICDIP(", "82.11:^ICDIDP(", "82.12:^ICDIDD(", "82.13:^ICDCCEX(", "83:^ICDD(83,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "83.51";
  public static final int DD_FILES_TYPED = 26;
  public static final int DD_FIELDS_TYPED = 196;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("80", buildSchema_80());
    map.put("80.1", buildSchema_80_1());
    map.put("80.2", buildSchema_80_2());
    map.put("80.3", buildSchema_80_3());
    map.put("80.4", buildSchema_80_4());
    map.put("80.5", buildSchema_80_5());
    map.put("80.6", buildSchema_80_6());
    map.put("80.7", buildSchema_80_7());
    map.put("80.8", buildSchema_80_8());
    map.put("80.9", buildSchema_80_9());
    map.put("82", buildSchema_82());
    map.put("82.1", buildSchema_82_1());
    map.put("82.11", buildSchema_82_11());
    map.put("82.12", buildSchema_82_12());
    map.put("82.13", buildSchema_82_13());
    map.put("83", buildSchema_83());
    map.put("83.1", buildSchema_83_1());
    map.put("83.11", buildSchema_83_11());
    map.put("83.2", buildSchema_83_2());
    map.put("83.3", buildSchema_83_3());
    map.put("83.5", buildSchema_83_5());
    map.put("83.51", buildSchema_83_51());
    map.put("83.6", buildSchema_83_6());
    map.put("83.61", buildSchema_83_61());
    map.put("83.7", buildSchema_83_7());
    map.put("83.71", buildSchema_83_71());
    return Map.copyOf(map);
  }

  private static void addFields_80_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "CODING SYSTEM", "codingSystem", "POINTER", "1", "1", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PDX EXCLUSION CODE", "pdxExclusionCode", "POINTER", "1", "11", "82.13", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "IDENTIFIER", "identifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "UNACCEPTABLE AS PRINCIPAL DX", "unacceptableAsPrincipalDx", "SET_OF_CODES", "1", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.4", "MDC13", "mdc13", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "MDC24", "mdc24", "SET_OF_CODES", "1", "5", "", List.of("0:PRINCIPAL DX", "1:HEAD", "2:CHEST", "3:ABDOMEN", "4:KIDNEY", "5:URINARY", "6:PELVIS", "7:UPPER LIMB", "8:LOWER LIMB"), false));
    list.add(new FileManDD.FieldSpec("1.6", "MDC25", "mdc25", "SET_OF_CODES", "1", "6", "", List.of("1:HIV INFECTION", "2:MAJOR HIV CONDITION", "3:NON-MAJOR HIV CONDITION"), false));
    list.add(new FileManDD.FieldSpec("1.7", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.8", "EXCLUDE FROM LOOKUP", "excludeFromLookup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.9", "POA EXEMPT", "poaExempt", "SET_OF_CODES", "1", "9", "", List.of("0:Not POA Exempt", "1:POA Exempt"), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AGE LOW", "ageLow", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "AGE HIGH", "ageHigh", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ICD CODES NOT TO USE WITH", "icdCodesNotToUseWith", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ICD CODES REQUIRED WITH", "icdCodesRequiredWith", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ICD CODES NOT CC WITH", "icdCodesNotCcWith", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "STATUS", "status", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "DIAGNOSIS", "diagnosis", "MULTIPLE", "67", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION", "description", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DRG GROUPER", "drgGrouper", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "MAJOR DIAGNOSTIC CATEGORY", "majorDiagnosticCategory", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DRG DIAGNOSIS IDENTIFIER CODES", "drgDiagnosisIdentifierCodes", "MULTIPLE", "73", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "COMPLICATION/COMORBIDITY", "complicationComorbidity", "MULTIPLE", "69", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_80_0(list);
    return new FileManDD.FileSchema("80", "ICD DIAGNOSIS", "^ICD9(", List.copyOf(list));
  }

  private static void addFields_80_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "CODING SYSTEM", "codingSystem", "POINTER", "1", "1", "80.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "IDENTIFIER", "identifier", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "MDC24", "mdc24", "SET_OF_CODES", "1", "5", "", List.of("1:CRANIAL", "2:LIMB", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("1.7", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1.8", "EXCLUDE FROM LOOKUP", "excludeFromLookup", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SEX", "sex", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MAJOR O.R. PROC", "majorORProc", "STRING", "M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "STATUS", "status", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "OPERATION/PROCEDURE", "operationProcedure", "MULTIPLE", "67", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION", "description", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "DRG GROUPER", "drgGrouper", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DRG PROCEDURE IDENTIFIER CODES", "drgProcedureIdentifierCodes", "MULTIPLE", "73", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_80_1_0(list);
    return new FileManDD.FileSchema("80.1", "ICD OPERATION/PROCEDURE", "^ICD0(", List.copyOf(list));
  }

  private static void addFields_80_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "*SURGERY", "surgery", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "*DESCRIPTION", "description", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*WEIGHT", "weight", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "*LOW TRIM(days)", "lowTrimDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "*HIGH TRIM(days)", "highTrimDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "*MDC#", "mdc", "POINTER", "0", "5", "80.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "*WEIGHT(nonAffil)", "weightNonaffil", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "*WEIGHT(IntAffil)", "weightIntaffil", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "*AVG LENGTH OF STAY(days)", "avgLengthOfStayDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "*LOCAL LOW TRIM(Days)", "localLowTrimDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "*LOCAL HIGH TRIM(Days)", "localHighTrimDays", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "*LOCAL BREAKEVEN", "localBreakeven", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "*ACTIVATION DATE", "activationDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "*INACTIVE", "inactive", "SET_OF_CODES", "0", "14", "", List.of("1:INACTIVE", "0:ACTIVE"), false));
    list.add(new FileManDD.FieldSpec("16", "*INACTIVATION DATE", "inactivationDate", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FISCAL YEAR WEIGHTS&TRIMS", "fiscalYearWeightsTrims", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "*BREAKEVEN FISCAL YEAR/QUARTER", "breakevenFiscalYearQuarter", "MULTIPLE", "BE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "66", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "DESCRIPTION (VERSIONED)", "descriptionVersioned", "MULTIPLE", "68", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "*DRG GROUPER EFFECIVE DATE", "drgGrouperEffeciveDate", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "*REFERENCE", "reference", "STRING", "MC1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_80_2_0(list);
    return new FileManDD.FileSchema("80.2", "DRG", "^ICD(", List.copyOf(list));
  }

  private static void addFields_80_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISORDER/PROCEDURE", "disorderProcedure", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_80_3_0(list);
    return new FileManDD.FileSchema("80.3", "MAJOR DIAGNOSTIC CATEGORY", "^ICM(", List.copyOf(list));
  }

  private static void addFields_80_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "ICD CODING SYSTEM", "icdCodingSystem", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "ICD CODING SYSTEM NOMENCLATURE", "icdCodingSystemNomenclature", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".02", "CODING SYSTEM ABBREVIATION", "codingSystemAbbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "ICD FILE", "icdFile", "POINTER", "0", "3", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "IMPLEMENTATION DATE", "implementationDate", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_80_4_0(list);
    return new FileManDD.FileSchema("80.4", "ICD CODING SYSTEMS", "^ICDS(", List.copyOf(list));
  }

  private static void addFields_80_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE DATE", "effectiveDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MDC", "mdc", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_80_5_0(list);
    return new FileManDD.FileSchema("80.5", "DRG SURGICAL HIERARCHY", "^ICDRS(", List.copyOf(list));
  }

  private static void addFields_80_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HAC CODE", "hacCode", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HAC DESCRIPTION", "hacDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIAGNOSIS CODE", "diagnosisCode", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCEDURE CODES", "procedureCodes", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_80_6_0(list);
    return new FileManDD.FileSchema("80.6", "DRG HAC", "^ICDHAC(", List.copyOf(list));
  }

  private static void addFields_80_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IDENTIFIER", "identifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DIAGNOSIS", "diagnosis", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "MAJOR DIAGNOSTIC CATEGORY", "majorDiagnosticCategory", "POINTER", "0", "5", "80.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "MDC13", "mdc13", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "MDC24", "mdc24", "SET_OF_CODES", "0", "12", "", List.of("0:PRINCIPAL DX", "1:HEAD", "2:CHEST", "3:ABDOMEN", "4:KIDNEY", "5:URINARY", "6:PELVIS", "7:UPPER LIMB", "8:LOWER LIMB"), false));
    list.add(new FileManDD.FieldSpec("5.9", "MDC25", "mdc25", "SET_OF_CODES", "0", "13", "", List.of("1:HIV INFECTION", "2:MAJOR HIV CONDITION", "3:NON-MAJOR HIV CONDITION"), false));
    list.add(new FileManDD.FieldSpec("8", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9.5", "USE ONLY WITH SEX", "useOnlyWithSex", "SET_OF_CODES", "0", "10", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ICD9 CODES NOT TO USE WITH", "icd9CodesNotToUseWith", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ICD9 CODES REQUIRED WITH", "icd9CodesRequiredWith", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CODE NOT CC WITH", "codeNotCcWith", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "DRGa", "drga", "POINTER", "DRG", "1", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DRGb", "drgb", "POINTER", "DRG", "2", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "DRGc", "drgc", "POINTER", "DRG", "3", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "DRGd", "drgd", "POINTER", "DRG", "4", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DRGe", "drge", "POINTER", "DRG", "5", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DRGf", "drgf", "POINTER", "DRG", "6", "80.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COMPLICATION/COMORBIDITY", "complicationComorbidity", "SET_OF_CODES", "0", "7", "", List.of("1:COMPLICATION/COMORBIDITY"), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "9", "", List.of("1:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("101", "UNACCEPTABLE AS PRINCIPAL DX", "unacceptableAsPrincipalDx", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("102", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_80_7_0(list);
    return new FileManDD.FileSchema("80.7", "TEMPORARY DIAGNOSES", "^ICDYZ(80.7,", List.copyOf(list));
  }

  private static void addFields_80_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE NUMBER", "codeNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IDENTIFIER", "identifier", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OPERATION/PROCEDURE", "operationProcedure", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MDC24", "mdc24", "SET_OF_CODES", "0", "3", "", List.of("1:CRANIAL", "2:LIMB", "3:OTHER OR"), false));
    list.add(new FileManDD.FieldSpec("7", "MAJOR DIAGNOSTIC CATEGORY", "majorDiagnosticCategory", "MULTIPLE", "MDC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ICD EXPANDED", "icdExpanded", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9.5", "USE ONLY WITH SEX", "useOnlyWithSex", "SET_OF_CODES", "0", "10", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("10", "DESCRIPTION", "description", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MAJOR O.R. PROC", "majorORProc", "STRING", "M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OPERATION LENGTH", "operationLength", "NUMBER", "SR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REQUESTED BLOOD KIND", "requestedBloodKind", "STRING", "SR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "NUMBER OF BLOOD UNITS", "numberOfBloodUnits", "NUMBER", "SR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "SCREEN OR TYPE", "screenOrType", "SET_OF_CODES", "SR", "4", "", List.of("X:CROSS-MATCH", "S:TYPE OR SCREEN"), false));
    list.add(new FileManDD.FieldSpec("54", "ANESTHESIA RUG", "anesthesiaRug", "NUMBER", "SR", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "ACS NAME", "acsName", "STRING", "SR", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVE FLAG", "inactiveFlag", "SET_OF_CODES", "0", "9", "", List.of("1:INACTIVE CODE"), false));
    list.add(new FileManDD.FieldSpec("102", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_80_8_0(list);
    return new FileManDD.FileSchema("80.8", "TEMPORARY PROCEDURES", "^ICDYZ(80.8,", List.copyOf(list));
  }

  private static void addFields_80_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "SURGERY", "surgery", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "WEIGHT", "weight", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LOW TRIM(days)", "lowTrimDays", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HIGH TRIM(days)", "highTrimDays", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MDC#", "mdc", "POINTER", "0", "5", "80.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "WEIGHT(nonAffil)", "weightNonaffil", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "WEIGHT(IntAffil)", "weightIntaffil", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "*MUMPS CODE", "mumpsCode", "STRING", "MC", "E1,250", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AVG LENGTH OF STAY(days)", "avgLengthOfStayDays", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LOCAL LOW TRIM(Days)", "localLowTrimDays", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LOCAL HIGH TRIM(Days)", "localHighTrimDays", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LOCAL BREAKEVEN", "localBreakeven", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FISCAL YEAR WEIGHTS&TRIMS", "fiscalYearWeightsTrims", "MULTIPLE", "FY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "BREAKEVEN FISCAL YEAR/QUARTER", "breakevenFiscalYearQuarter", "MULTIPLE", "BE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "REFERENCE", "reference", "STRING", "MC1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_80_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_80_9_0(list);
    return new FileManDD.FileSchema("80.9", "TEMPORARY DRG FILE", "^ICDYZ(80.9,", List.copyOf(list));
  }

  private static void addFields_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER CODE", "identifierCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_82_0(list);
    return new FileManDD.FileSchema("82", "DRG DIAGNOSIS IDENTIFIER CODES", "^ICDID(", List.copyOf(list));
  }

  private static void addFields_82_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER CODE", "identifierCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_82_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_82_1_0(list);
    return new FileManDD.FileSchema("82.1", "DRG PROCEDURE IDENTIFIER CODES", "^ICDIP(", List.copyOf(list));
  }

  private static void addFields_82_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER CODE", "identifierCode", "POINTER", "0", "1", "82.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BLOCK", "block", "MULTIPLE", "BL", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_82_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_82_11_0(list);
    return new FileManDD.FileSchema("82.11", "DRG PROCEDURE CODE COMBINATIONS", "^ICDIDP(", List.copyOf(list));
  }

  private static void addFields_82_12_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IDENTIFIER CODE", "identifierCode", "POINTER", "0", "1", "82", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BLOCK", "block", "MULTIPLE", "BL", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_82_12() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_82_12_0(list);
    return new FileManDD.FileSchema("82.12", "DRG DIAGNOSIS CODE COMBINATIONS", "^ICDIDD(", List.copyOf(list));
  }

  private static void addFields_82_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXCLUSION CODE", "exclusionCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PDX", "pdx", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_82_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_82_13_0(list);
    return new FileManDD.FileSchema("82.13", "DRG CC EXCLUSIONS", "^ICDCCEX(", List.copyOf(list));
  }

  private static void addFields_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MDC-CAT ID", "mdcCatId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MDC ID", "mdcId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CATEGORY ID", "categoryId", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "MDC TYPE", "mdcType", "SET_OF_CODES", "0", "4", "", List.of("0:UNLIMITED", "1:EXCLUSIVE", "2:GENERAL"), false));
    list.add(new FileManDD.FieldSpec(".05", "MDC NAME", "mdcName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CATEGORY NAME", "categoryName", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_83_0(list);
    return new FileManDD.FileSchema("83", "DRG MDC CATEGORY", "^ICDD(83,", List.copyOf(list));
  }

  private static void addFields_83_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DRG", "drg", "POINTER", "0", "1", "80.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MDC-CAT", "mdcCat", "POINTER", "0", "2", "83", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "UNIT", "unit", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CATEGORY TYPE", "categoryType", "SET_OF_CODES", "0", "4", "", List.of("M:MEDICAL", "MP:MEDICAL W/OR", "P:SURGICAL"), false));
    list.add(new FileManDD.FieldSpec(".05", "AGE", "age", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SEX", "sex", "SET_OF_CODES", "0", "6", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec(".07", "MCC REQUIRED", "mccRequired", "SET_OF_CODES", "0", "7", "", List.of("1:MCC REQ"), false));
    list.add(new FileManDD.FieldSpec(".08", "CC REQUIRED", "ccRequired", "SET_OF_CODES", "0", "8", "", List.of("1:CC REQ"), false));
    list.add(new FileManDD.FieldSpec(".09", "SPECIAL", "special", "SET_OF_CODES", "0", "9", "", List.of("1:AMA", "2:ALIVE", "3:EXPIRED", "4:TRANSFER ACF", "5:EXPIRED/TACF"), false));
    list.add(new FileManDD.FieldSpec(".1", "CASE/SET NAME", "caseSetName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MDC CASE", "mdcCase", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_83_1_0(list);
    return new FileManDD.FileSchema("83.1", "DRG MDC CATEGORY DRG", "^ICDD(83.1,", List.copyOf(list));
  }

  private static void addFields_83_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EFFECTIVE", "effective", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "INACTIVE", "inactive", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MDC DRG LIST", "mdcDrgList", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_83_11_0(list);
    return new FileManDD.FileSchema("83.11", "DRG MDC CATEGORY DRG ORDER", "^ICDD(83.11,", List.copyOf(list));
  }

  private static void addFields_83_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MDC CASE ID", "mdcCaseId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "MDC CODE SET", "mdcCodeSet", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_83_2_0(list);
    return new FileManDD.FileSchema("83.2", "DRG MDC CATEGORY CASE", "^ICDD(83.2,", List.copyOf(list));
  }

  private static void addFields_83_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MDC CODE SET ID", "mdcCodeSetId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MDC-CAT", "mdcCat", "POINTER", "0", "2", "83", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "CODE TYPE", "codeType", "SET_OF_CODES", "0", "3", "", List.of("DX:DIAGNOSIS", "PR:PROCEDURE"), true));
    list.add(new FileManDD.FieldSpec(".04", "SET TYPE", "setType", "SET_OF_CODES", "0", "4", "", List.of("P:PRINCIPAL", "S:SECONDARY"), false));
    list.add(new FileManDD.FieldSpec(".05", "SPECIAL", "special", "SET_OF_CODES", "0", "5", "", List.of("1:EXCEPT", "2:ONLY"), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPUTED", "computed", "SET_OF_CODES", "0", "6", "", List.of("1:ANY O.R.", "2:NO O.R.", "3:NO SDX", "4:LNK CNT", "5:LNK CDN", "6:LNK MLT"), false));
    list.add(new FileManDD.FieldSpec(".07", "LINKED SETS", "linkedSets", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "CODE SET NAME", "codeSetName", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_83_3_0(list);
    return new FileManDD.FileSchema("83.3", "DRG MDC CATEGORY CODE SETS", "^ICDD(83.3,", List.copyOf(list));
  }

  private static void addFields_83_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "POINTER", "0", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ATTRIBUTES", "attributes", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MDC CODE SET", "mdcCodeSet", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "HAC CODE SET", "hacCodeSet", "MULTIPLE", "30", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_83_5_0(list);
    return new FileManDD.FileSchema("83.5", "DRG DIAGNOSIS", "^ICDD(83.5,", List.copyOf(list));
  }

  private static void addFields_83_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PDX EXCLUSION ID", "pdxExclusionId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINCIPAL DIAGNOSIS", "principalDiagnosis", "POINTER", "0", "2", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "EFFECTIVE", "effective", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INACTIVE", "inactive", "DATE_FM", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_83_51_0(list);
    return new FileManDD.FileSchema("83.51", "DRG PDX EXCLUSION GROUPS", "^ICDD(83.51,", List.copyOf(list));
  }

  private static void addFields_83_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "POINTER", "0", "1", "80.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ATTRIBUTES", "attributes", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MDC CODE SETS", "mdcCodeSets", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "HAC CODE SET", "hacCodeSet", "MULTIPLE", "30", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_83_6_0(list);
    return new FileManDD.FileSchema("83.6", "DRG PROCEDURE", "^ICDD(83.6,", List.copyOf(list));
  }

  private static void addFields_83_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE CLUSTER ID", "procedureClusterId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROCEDURE TYPE", "procedureType", "SET_OF_CODES", "0", "2", "", List.of("O:OPERATING ROOM", "N:NON-OPERATING ROOM"), false));
    list.add(new FileManDD.FieldSpec(".03", "CLUSTER TYPE", "clusterType", "SET_OF_CODES", "0", "3", "", List.of("2:ONE OF WITH"), false));
    list.add(new FileManDD.FieldSpec("10", "ATTRIBUTES", "attributes", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "PROCEDURES", "procedures", "MULTIPLE", "20", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_83_61_0(list);
    return new FileManDD.FileSchema("83.61", "DRG PROCEDURE GROUPS", "^ICDD(83.61,", List.copyOf(list));
  }

  private static void addFields_83_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HAC ID", "hacId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HAC NAME", "hacName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_83_7_0(list);
    return new FileManDD.FileSchema("83.7", "DRG HAC GROUPS", "^ICDD(83.7,", List.copyOf(list));
  }

  private static void addFields_83_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HAC CODE SET ID", "hacCodeSetId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HAC GROUP", "hacGroup", "POINTER", "0", "2", "83.7", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CODE TYPE", "codeType", "SET_OF_CODES", "0", "3", "", List.of("DX:DIAGNOSIS", "PR:PROCEDURE"), true));
    list.add(new FileManDD.FieldSpec(".04", "SET TYPE", "setType", "SET_OF_CODES", "0", "4", "", List.of("P:PRINCIPAL", "S:SECONDARY"), false));
    list.add(new FileManDD.FieldSpec(".05", "HAC CASE", "hacCase", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_83_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_83_71_0(list);
    return new FileManDD.FileSchema("83.71", "DRG HAC CODE SETS", "^ICDD(83.71,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(83.51) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String pdxExclusionId,
      String principalDiagnosis,
      String effective,
      String inactive,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "83.51",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (pdxExclusionId != null && !pdxExclusionId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, pdxExclusionId);
      if (principalDiagnosis != null && !principalDiagnosis.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, principalDiagnosis);
      if (effective != null && !effective.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, effective);
      if (inactive != null && !inactive.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, inactive);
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
      return new State(id, "ICD", 152, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("icd-152-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("icd-152-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("icd-152-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public ICD152Entity(EventSourcedEntityContext context) {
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

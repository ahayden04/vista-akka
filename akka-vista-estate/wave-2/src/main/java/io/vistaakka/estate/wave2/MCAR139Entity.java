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
 *   Prefix: MCAR | Name: MEDICINE/CARDIOLOGY | ^DIC(9.4) IEN: 139 | Wave: 2
 *   Owned FileMan Files: 42 (42 with live ^DD schemas, 722 total ^DD fields) | Primary File: #61 (^LAB(61,)
 *   Mapped RPCs: 0 | MUMPS Routines: 186
 */
@Component(id = "vista-mcar-139")
public class MCAR139Entity extends EventSourcedEntity<MCAR139Entity.State, MCAR139Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("61:^LAB(61,", "61.1:^LAB(61.1,", "61.3:^LAB(61.3,", "61.5:^LAB(61.5,", "690:^MCAR(690,", "690.7:^MCAR(690.7,", "690.97:^MCAR(690.97,", "690.99:^MCAR(690.99,", "691:^MCAR(691,", "691.1:^MCAR(691.1,", "691.5:^MCAR(691.5,", "691.6:^MCAR(691.6,", "691.7:^MCAR(691.7,", "691.8:^MCAR(691.8,", "691.9:^MCAR(691.9,", "692:^MCAR(692,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "61";
  public static final int DD_FILES_TYPED = 42;
  public static final int DD_FIELDS_TYPED = 722;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("61", buildSchema_61());
    map.put("61.1", buildSchema_61_1());
    map.put("61.3", buildSchema_61_3());
    map.put("61.5", buildSchema_61_5());
    map.put("690", buildSchema_690());
    map.put("690.7", buildSchema_690_7());
    map.put("690.97", buildSchema_690_97());
    map.put("690.99", buildSchema_690_99());
    map.put("691", buildSchema_691());
    map.put("691.1", buildSchema_691_1());
    map.put("691.5", buildSchema_691_5());
    map.put("691.6", buildSchema_691_6());
    map.put("691.7", buildSchema_691_7());
    map.put("691.8", buildSchema_691_8());
    map.put("691.9", buildSchema_691_9());
    map.put("692", buildSchema_692());
    map.put("693", buildSchema_693());
    map.put("693.2", buildSchema_693_2());
    map.put("693.3", buildSchema_693_3());
    map.put("693.5", buildSchema_693_5());
    map.put("693.6", buildSchema_693_6());
    map.put("695", buildSchema_695());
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
    map.put("697.1", buildSchema_697_1());
    map.put("697.2", buildSchema_697_2());
    map.put("697.3", buildSchema_697_3());
    map.put("697.5", buildSchema_697_5());
    return Map.copyOf(map);
  }

  private static void addFields_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ICDO CODE", "icdoCode", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HL7 CODE", "hl7Code", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "LEDI HL7", "lediHl7", "POINTER", "0", "9", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0961", "TIME ASPECT", "timeAspect", "POINTER", "0", "10", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "SEX SPECIFIC", "sexSpecific", "SET_OF_CODES", "0", "3", "", List.of("F:FEMALE", "M:MALE"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGH", "weigh", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4.1", "COLLECTION SAMPLE", "collectionSample", "POINTER", "0", "6", "62", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SNOMED CT ID", "snomedCtId", "STRING", "SCT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "SCT CODE STATUS", "sctCodeStatus", "SET_OF_CODES", "SCT", "2", "", List.of("P:PREFERRED TERM", "S:SYNONYM", "L:LOCAL", "R:REFERRED", "X:NO APPLICABLE MAPPING", "LN:NEW TERM PENDING LEXICON UPDATE", "RN:STS REQUEST NEW CODE", "E:ERROR"), false));
    list.add(new FileManDD.FieldSpec("22", "SCT TOP CONCEPT", "sctTopConcept", "POINTER", "SCT", "3", "64.061", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCT STATUS DATE", "sctStatusDate", "MULTIPLE", "SCT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.05", "*NEGATIVE BACTERIOLOGY COMMENT", "negativeBacteriologyComment", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64.9103", "INACTIVE DATE", "inactiveDate", "DATE_FM", "64.91", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(18);
    addFields_61_0(list);
    return new FileManDD.FileSchema("61", "TOPOGRAPHY FIELD", "^LAB(61,", List.copyOf(list));
  }

  private static void addFields_61_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ON SHORT LIST", "onShortList", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_1_0(list);
    return new FileManDD.FileSchema("61.1", "MORPHOLOGY FIELD", "^LAB(61.1,", List.copyOf(list));
  }

  private static void addFields_61_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "CORRESPONDING ANTIGEN/ANTIBODY", "correspondingAntigenAntibody", "POINTER", "0", "4", "61.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "COMPATIBILITY FACTOR", "compatibilityFactor", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "SECTION", "section", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYMS", "synonyms", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IDENTIFIER", "identifier", "SET_OF_CODES", "0", "5", "", List.of("AN:BLOOD GROUP ANTIGEN", "AB:BLOOD GROUP ANTIBODY", "HL:HLA ANTIGEN"), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "COMMENT", "comment", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "WKLD CODE", "wkldCode", "MULTIPLE", "9", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_61_3_0(list);
    return new FileManDD.FileSchema("61.3", "FUNCTION FIELD", "^LAB(61.3,", List.copyOf(list));
  }

  private static void addFields_61_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CODE", "snomedCode", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.3", "ASK RESULT", "askResult", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JOURNAL REFERENCE", "journalReference", "MULTIPLE", "JR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATION", "abbreviation", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_61_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_61_5_0(list);
    return new FileManDD.FileSchema("61.5", "PROCEDURE FIELD", "^LAB(61.5,", List.copyOf(list));
  }

  private static void addFields_690_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LIVER BIOPSY", "liverBiopsy", "SET_OF_CODES", "GI", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "ALLERGIES", "allergies", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HISTORY OF BLEEDING DISORDER", "historyOfBleedingDisorder", "SET_OF_CODES", "GI", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "VALVULAR HEART DISEASE", "valvularHeartDisease", "SET_OF_CODES", "GI", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "GLAUCOMA", "glaucoma", "SET_OF_CODES", "GI", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "HISTORY COMMENTS", "historyComments", "STRING", "GI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PACING INDICATION", "pacingIndication", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RISK FACTOR (PACE)", "riskFactorPace", "MULTIPLE", "P1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PSC STATUS", "pscStatus", "SET_OF_CODES", "P2", "1", "", List.of("1:EAST PSC FOLLOW-UP", "2:ARTIFICIAL", "3:DEAD", "4:REGISTRY ONLY", "5:EXPLANT TEST ONLY", "6:EXPLANTED,NO REPLACEMENT", "7:WEST PSC FOLLOW-UP", "8:LOST TO FOLLOW-UP"), false));
    list.add(new FileManDD.FieldSpec("10", "INDICATION FOR FILE CLOSURE", "indicationForFileClosure", "SET_OF_CODES", "P3", "1", "", List.of("1:DEATH", "2:LOST TO FOLLOW-UP", "3:PACEMAKER REMOVAL", "4:DISCHARGE FOR ANOTHER REASON"), false));
    list.add(new FileManDD.FieldSpec("11", "CAUSE OF DEATH", "causeOfDeath", "SET_OF_CODES", "P3", "2", "", List.of("1:RELATED TO PACEMAKER", "2:RELATED TO ELECTRODE", "3:CARDIAC-UNRELATED TO PACEMAKER", "4:NON-CARDIAC-UNRELATED TO PACEMAKER", "5:CAUSE UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("12", "SUDDENNESS OF DEATH", "suddennessOfDeath", "SET_OF_CODES", "P3", "3", "", List.of("1:SUDDEN-WITHIN ONE HOUR OF SYMPTOMS", "2:NON-SUDDEN", "3:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("13", "DATE OF FILE CLOSURE", "dateOfFileClosure", "DATE_FM", "P3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DISCHARGE (PACEMAKER) REASON", "dischargePacemakerReason", "STRING", "P3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "TRANSMITTED PACEMAKER REPORTS", "transmittedPacemakerReports", "MULTIPLE", "P4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "DATE OF INITIAL IMPLANT", "dateOfInitialImplant", "DATE_FM", "P3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TELEPHONE FOLLOWUP PROVIDED BY", "telephoneFollowupProvidedBy", "SET_OF_CODES", "P2", "2", "", List.of("E:VA EASTERN PACEMAKER SURVEILLANCE CENTER", "W:VA WESTERN PACEMAKER SURVEILLANCE CENTER", "L:LOCAL VAMC"), false));
    list.add(new FileManDD.FieldSpec("18", "REASON FOR FILE CLOSURE", "reasonForFileClosure", "STRING", "P3", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_690_0(list);
    return new FileManDD.FileSchema("690", "MEDICAL PATIENT", "^MCAR(690,", List.copyOf(list));
  }

  private static void addFields_690_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PROCESSING ROUTINE", "processingRoutine", "STRING", "1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "MAIL GROUP FOR ERRORS", "mailGroupForErrors", "POINTER", "0", "2", "3.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_690_7_0(list);
    return new FileManDD.FileSchema("690.7", "Instrument HL7 Coding", "^MCAR(690.7,", List.copyOf(list));
  }

  private static void addFields_690_97_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("1:PAT", "2:PCC", "3:DEL"), false));
    list.add(new FileManDD.FieldSpec(".03", "DA", "da", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FILE", "file", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MCARGDA", "mcargda", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "MCQDEL", "mcqdel", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690_97() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_690_97_0(list);
    return new FileManDD.FileSchema("690.97", "MCQ POLLING", "^MCAR(690.97,", List.copyOf(list));
  }

  private static void addFields_690_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IEN", "ien", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SUB-IEN", "subIen", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "FIELD NUMBER", "fieldNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FILE NUMBER", "fileNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "OLD PROVIDER POINTER", "oldProviderPointer", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_690_99_0(list);
    return new FileManDD.FileSchema("690.99", "*NEW PERSON CONVERSION", "^MCAR(690.99,", List.copyOf(list));
  }

  private static void addFields_691_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE"), true));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "WT LBS", "wtLbs", "NUMBER", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "SEX", "sex", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "HT IN", "htIn", "NUMBER", "13", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BODY SURFACE AREA", "bodySurfaceArea", "NUMBER", "13", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "RESTING SYSTOLIC BP", "restingSystolicBp", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESTING DIASTOLIC BP", "restingDiastolicBp", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RESTING HEART RATE", "restingHeartRate", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RHYTHM", "rhythm", "SET_OF_CODES", "0", "7", "", List.of("1:NSR", "2:A-FIB", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("7", "STUDY QUALITY", "studyQuality", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "STUDY TYPE", "studyType", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MED(CARDIOLOGY MEDICATION)", "medCardiologyMedication", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PRE-DX", "preDx", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COMMENT", "comment", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SEPTUM", "septum", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "POSTERIOR WALL", "posteriorWall", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LT. ATRIUM", "ltAtrium", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "AORTIC ROOT", "aorticRoot", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "RT VENTRICLE", "rtVentricle", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ANT. RV WALL", "antRvWall", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "LT. VENT. DIASTOLE", "ltVentDiastole", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LT. VENT. SYSTOLE", "ltVentSystole", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "% FRACT. SHORTENING", "fractShortening", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "E-SEPT.", "eSept", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LV XS AREA, MIT. SYST.", "lvXsAreaMitSyst", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LV XS AREA, PAP. MUSC. SYST.", "lvXsAreaPapMuscSyst", "NUMBER", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LV XS AREA, AP. 4-CH SYST.", "lvXsAreaAp4ChSyst", "NUMBER", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LV XS AREA, MIT. DIAST.", "lvXsAreaMitDiast", "NUMBER", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "LV XS AREA, PAP. MUSC. DIAST.", "lvXsAreaPapMuscDiast", "NUMBER", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LV XS AREA, AP. 4-CH DIAST.", "lvXsAreaAp4ChDiast", "NUMBER", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "% FAS MITRAL LEVEL", "fasMitralLevel", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "% FAS PAP. MUSCLE", "fasPapMuscle", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "% FAS AP. 4-CH VIEW", "fasAp4ChView", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "EDV", "edv", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ESV", "esv", "NUMBER", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.1", "ANGIOGRAPHIC CARDIAC OUTPUT", "angiographicCardiacOutput", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "EF", "ef", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "ESTIMATED EF", "estimatedEf", "NUMBER", "13", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "ESTIMATED EF DESCRIPTOR", "estimatedEfDescriptor", "SET_OF_CODES", "13", "5", "", List.of("N:NORMAL", "I:INCREASED", "MIN:MINIMALLY DEPRESSED", "MOD:MODERATELY DEPRESSED", "S:SEVERELY DEPRESSED"), false));
    list.add(new FileManDD.FieldSpec("32.8", "LV MASS", "lvMass", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "REGIONAL WALL MOTION", "regionalWallMotion", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DOPPLER", "doppler", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "AORTIC MAX VELOCITY", "aorticMaxVelocity", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.2", "AORTIC MEAN VELOCITY", "aorticMeanVelocity", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.3", "AORTIC INTEGRAL ", "aorticIntegral", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.4", "LVOT MAX VELOCITY", "lvotMaxVelocity", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.5", "LVOT MEAN VELOCITY", "lvotMeanVelocity", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.6", "LVOT INTEGRAL", "lvotIntegral", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.7", "AORTIC MAX PRESSURE GRADIENT", "aorticMaxPressureGradient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.8", "AORTIC MEAN PRESSURE GRADIENT", "aorticMeanPressureGradient", "NUMBER", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.9", "AORTIC ESTIMATED VALVE ORIFICE", "aorticEstimatedValveOrifice", "NUMBER", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MITRAL MAX VELOCITY", "mitralMaxVelocity", "NUMBER", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.1", "MITRAL MEAN VELOCITY", "mitralMeanVelocity", "NUMBER", "8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.2", "MITRAL INTEGRAL", "mitralIntegral", "NUMBER", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.3", "MITRAL MAX GRADIENT", "mitralMaxGradient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.4", "MITRAL MEAN GRADIENT", "mitralMeanGradient", "NUMBER", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.5", "MITRAL P 1/2", "mitralP12", "NUMBER", "8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.6", "MITRAL EST VALVE ORIFICE", "mitralEstValveOrifice", "NUMBER", "8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.65", "COMPUTED MITRAL VALVE ORIFICE", "computedMitralValveOrifice", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.7", "PULMONIC MAX VELOCITY", "pulmonicMaxVelocity", "NUMBER", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.8", "PULMONIC MEAN VELOCITY", "pulmonicMeanVelocity", "NUMBER", "12", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.9", "PULMONIC INTEGRAL", "pulmonicIntegral", "NUMBER", "12", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PULMONIC MAX PRESSURE GRADIENT", "pulmonicMaxPressureGradient", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.1", "PULMONIC MEAN GRADIENT", "pulmonicMeanGradient", "NUMBER", "12", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.2", "TRICUS DIAS MAX VEL (m/s)", "tricusDiasMaxVelMS", "NUMBER", "12", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.3", "TRICUSPID MEAN VELOCITY", "tricuspidMeanVelocity", "NUMBER", "12", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.31", "TRICUS DIAS MAX PRESS GRAD", "tricusDiasMaxPressGrad", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.4", "TRICUS REGURG SYS MAX VEL(m/s)", "tricusRegurgSysMaxVelMS", "NUMBER", "12", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.5", "PA SYSTOLIC PRESSURE", "paSystolicPressure", "NUMBER", "12", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.6", "TRICUSPID MEAN GRADIENT", "tricuspidMeanGradient", "NUMBER", "12", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "FINDINGS", "findings", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.5", "DIAGNOSIS", "diagnosis", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "OTHER CONCLUSION", "otherConclusion", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "CARDIOLOGY ATTENDING", "cardiologyAttending", "POINTER", "11", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "WARD/CLINIC", "wardClinic", "POINTER", "11", "2", "44", List.of(), false));
  }

  private static void addFields_691_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("41", "ONSET DATE ATRIAL FIB", "onsetDateAtrialFib", "DATE_FM", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DURATION ATRIAL FIB", "durationAtrialFib", "STRING", "11", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CARDIOLOGY FELLOW", "cardiologyFellow", "POINTER", "15", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "STUDY PHASE", "studyPhase", "SET_OF_CODES", "11", "6", "", List.of("1:PRE-CV", "2:POST-CV", "3:1 MON CV", "4:6 MON CV"), false));
    list.add(new FileManDD.FieldSpec("45", "CARDIOVERSION DATE", "cardioversionDate", "DATE_FM", "11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "RHYTHM 2", "rhythm2", "SET_OF_CODES", "11", "8", "", List.of("1:A-FIB", "2:A-FLUTTER", "3:NSR"), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETATION", "markForDeletation", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETATION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "DATE_FM", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(109);
    addFields_691_0(list);
    addFields_691_1(list);
    return new FileManDD.FileSchema("691", "ECHO", "^MCAR(691,", List.copyOf(list));
  }

  private static void addFields_691_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE"), true));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "WT LBS", "wtLbs", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "HT IN", "htIn", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "BODY SURFACE AREA", "bodySurfaceArea", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CATH NUMBER", "cathNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REFERRING PHYSICIAN/AGENCY", "referringPhysicianAgency", "POINTER", "0", "5", "697.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WARD/CLINIC", "wardClinic", "POINTER", "0", "6", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CCL LOG PROCEDURE", "cclLogProcedure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TECH COMMENT", "techComment", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PROCEDURE", "procedure", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HISTORY", "history", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "HEART MEDICATION", "heartMedication", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PHYSICAL EXAM", "physicalExam", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "INDICATION", "indication", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PREMEDICATION", "premedication", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "VASCULAR ACCESS", "vascularAccess", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "FLUORO TIME", "fluoroTime", "NUMBER", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "USE OF SHEATH", "useOfSheath", "SET_OF_CODES", "12", "2", "", List.of("A:ARTERY", "V:VEIN", "B:BOTH ARTERY AND VEIN", "N:NEITHER ARTERY NOR VEIN"), false));
    list.add(new FileManDD.FieldSpec("19", "RIGHT HEART CATHETER", "rightHeartCatheter", "SET_OF_CODES", "12", "3", "", List.of("C:7F COURNAND", "Z:7F ZUCKER", "S:7F SWAN GANZ", "E:7F EPPENDORF"), false));
    list.add(new FileManDD.FieldSpec("20", "LEFT VENTRICULAR CATHETER", "leftVentricularCatheter", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "RIGHT CORONARY CATHETER", "rightCoronaryCatheter", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LEFT CORONARY CATHETER", "leftCoronaryCatheter", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "AORTOGRAPHY PROJECTION", "aortographyProjection", "SET_OF_CODES", "16", "1", "", List.of("L:LAO", "R:RAO"), false));
    list.add(new FileManDD.FieldSpec("24", "OTHER PROCEDURE AND COMMENT", "otherProcedureAndComment", "WORD_PROCESSING", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PROTAMINE", "protamine", "STRING", "18", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "INTERVENTION", "intervention", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "RCA NORMALITY", "rcaNormality", "POINTER", "20", "1", "695.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "RCA SEGMENT", "rcaSegment", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "RCA DISTAL VESSEL", "rcaDistalVessel", "POINTER", "22", "1", "696.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "RCA COLLATERAL", "rcaCollateral", "SET_OF_CODES", "22", "2", "", List.of("P:PRESENT", "N:NOT PRESENT"), false));
    list.add(new FileManDD.FieldSpec("31", "RCA ORIGIN OF COLLATERAL", "rcaOriginOfCollateral", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LEFT MAIN CA NORMALITY", "leftMainCaNormality", "POINTER", "24", "1", "695.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "LMCA NARROWING", "lmcaNarrowing", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.5", "LMCA NARROWING #", "lmcaNarrowing2", "MULTIPLE", "25.5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "LAD NORMALITY", "ladNormality", "POINTER", "26", "1", "695.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "LAD SEGMENT", "ladSegment", "MULTIPLE", "27", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "LAD DISTAL VESSELS", "ladDistalVessels", "POINTER", "28", "1", "696.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "LAD COLLATERALS", "ladCollaterals", "SET_OF_CODES", "28", "2", "", List.of("N:NONE", "P:PRESENT"), false));
    list.add(new FileManDD.FieldSpec("38", "LAD ORIGIN OF COLLATERALS", "ladOriginOfCollaterals", "MULTIPLE", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "CIRCUMFLEX NORMALITY", "circumflexNormality", "POINTER", "30", "1", "695.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CIRCUMFLEX SEGMENT", "circumflexSegment", "MULTIPLE", "31", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CIRCUMFLEX DISTAL VESSEL", "circumflexDistalVessel", "POINTER", "32", "1", "696.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CIRCUMFLEX COLLATERALS", "circumflexCollaterals", "SET_OF_CODES", "32", "2", "", List.of("N:NONE", "P:PRESENT"), false));
    list.add(new FileManDD.FieldSpec("43", "CIR. ORIGIN OF COLLATERALS", "cirOriginOfCollaterals", "MULTIPLE", "33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FLUOROSCOPY", "fluoroscopy", "MULTIPLE", "34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DOMINANCE", "dominance", "SET_OF_CODES", "35", "1", "", List.of("L:LEFT DOMINANCE", "R:RIGHT DOMINANCE", "B:BALANCED DOMINANCE"), false));
    list.add(new FileManDD.FieldSpec("46", "BYPASS GRAFT?", "bypassGraft", "SET_OF_CODES", "35", "2", "", List.of("N:NOT PRESENT", "P:PRESENT"), false));
    list.add(new FileManDD.FieldSpec("47", "DISTAL ANASTOMOSIS", "distalAnastomosis", "MULTIPLE", "36", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "ANGIOPLASTY SEGMENT", "angioplastySegment", "MULTIPLE", "37", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "LEFT VENTRICULOGRAPHY", "leftVentriculography", "SET_OF_CODES", "38", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "G:GLOBAL HYPOKINESIS", "NO:NOT PERFORMED"), false));
    list.add(new FileManDD.FieldSpec("50", "LEFT VENTRICULAR WALL MOTION", "leftVentricularWallMotion", "MULTIPLE", "39", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "MITRAL REGURGITATION", "mitralRegurgitation", "POINTER", "40", "1", "696.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.5", "MITRAL REGURGITANT FRACTION", "mitralRegurgitantFraction", "NUMBER", "40", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.6", "AORTIC REGURGITANT FRACTION", "aorticRegurgitantFraction", "NUMBER", "40", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51.7", "TOTAL REGURGITANT FRACTION", "totalRegurgitantFraction", "NUMBER", "40", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "THROMBUS OM LV GRAM", "thrombusOmLvGram", "SET_OF_CODES", "40", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("53", "LV EJECTION FRACTION", "lvEjectionFraction", "NUMBER", "40", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "AORTOGRAPHY", "aortography", "SET_OF_CODES", "40", "4", "", List.of("0:NONE", "1:1+", "2:2+", "3:3+", "4:4+", "5:5+"), false));
    list.add(new FileManDD.FieldSpec("55", "AORTIC ROOT", "aorticRoot", "SET_OF_CODES", "40", "5", "", List.of("N:NORMAL", "D:DILATED"), false));
    list.add(new FileManDD.FieldSpec("56", "SINUSES OF VALSALVA", "sinusesOfValsalva", "SET_OF_CODES", "40", "6", "", List.of("2:2 SINUSES OF VALSALVA", "3:3 SINUSES OF VALSALVA"), false));
    list.add(new FileManDD.FieldSpec("57", "BYPASS GRAFTS", "bypassGrafts", "SET_OF_CODES", "40", "7", "", List.of("0:NONE", "1:ONE", "2:TWO", "3:THREE", "4:FOUR", "5:FIVE"), false));
    list.add(new FileManDD.FieldSpec("58", "COMPLICATION", "complication", "MULTIPLE", "41", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "INTERPRETATION", "interpretation", "POINTER", "42", "1", "693.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "CONCLUSION", "conclusion", "WORD_PROCESSING", "43", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PLAN", "plan", "WORD_PROCESSING", "44", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "CARDIOLOGY FELLOW", "cardiologyFellow", "POINTER", "45", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "CARDIOLOGY STAFF", "cardiologyStaff", "POINTER", "45", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "CARDIOLOGY FELLOW-2ND", "cardiologyFellow2nd", "POINTER", "5", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "CARDIOLOGY STAFF-2ND", "cardiologyStaff2nd", "POINTER", "5", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("899", "MARKED FOR DELETION", "markedForDeletion", "SET_OF_CODES", "MFD", "1", "", List.of("1:MARKED FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
  }

  private static void addFields_691_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "ENTERING ELECTRONIC SIGNATURE", "enteringElectronicSignature", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "VERIFIER ELECTRONIC SIGNATURE", "verifierElectronicSignature", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASE ON-LINE VERIFIED", "ROV:RELEASE OFF-LINE VERIFIED", "RNV:RELEASE NOT VERIFIED", "S:SUPERSEDED", "SRV:SUPERSEDING RELEASE ON-LINE VERIFIED", "SROV:SUPERSEDING RELEASE OFF-LINE VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARKED FOR DELETION", "markedForDeletion2", "SET_OF_CODES", "ES", "12", "", List.of("1:MARKED FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "RECORD CREATATION DATE", "recordCreatationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "RESTING HEART RATE", "restingHeartRate", "NUMBER", "CO", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2007", "END DIASTOLIC VOLUME", "endDiastolicVolume", "NUMBER", "CO", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "END SYSTOLIC VOLUME", "endSystolicVolume", "NUMBER", "CO", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2009", "CARDIAC OUTPUT", "cardiacOutput", "COMPUTED", " ", " ", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(102);
    addFields_691_1_0(list);
    addFields_691_1_1(list);
    return new FileManDD.FileSchema("691.1", "CARDIAC CATHETERIZATION", "^MCAR(691.1,", List.copyOf(list));
  }

  private static void addFields_691_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), false));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "HEART MED", "heartMed", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "WEIGHT (LBS)", "weightLbs", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "HEIGHT (INCHES)", "heightInches", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF EKG", "typeOfEkg", "SET_OF_CODES", "0", "3", "", List.of("S:STAT RETRIEVAL", "R:ROUTINE", "O:ORIGINAL"), false));
    list.add(new FileManDD.FieldSpec("3", "VENT. RATE", "ventRate", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PR INTERVAL", "prInterval", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "QRS DURATION", "qrsDuration", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "QT", "qt", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTC", "qtc", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "P AXIS", "pAxis", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "R AXIS", "rAxis", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "T AXIS", "tAxis", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CONFIRMATION STATUS", "confirmationStatus", "SET_OF_CODES", "0", "12", "", List.of("C:CONFIRMED", "U:UNCONFIRMED"), false));
    list.add(new FileManDD.FieldSpec("12", "INTERPRETED BY", "interpretedBy", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMPARISON STATEMENT", "comparisonStatement", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "INTERPRETATION CODE (RHYTHM)", "interpretationCodeRhythm", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.1", "INTERPRETATION CODE (CONFIG)", "interpretationCodeConfig", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.2", "INTERPRETATION CODE (PACING)", "interpretationCodePacing", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DIASTOLIC BP", "diastolicBp", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SYSTOLIC BP", "systolicBp", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COMMENT", "comment", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "WARD/CLINIC", "wardClinic", "POINTER", "8", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "AUTO-INSTRUMENT DIAGNOSIS", "autoInstrumentDiagnosis", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "AUTOMATED INSTRUMENT DATA ?", "automatedInstrumentData", "DATE_FM", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("899", "MARKED FOR DELETION", "markedForDeletion", "SET_OF_CODES", "MFD", "1", "", List.of("1:MARKED FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE STATUS", "releaseStatus", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(53);
    addFields_691_5_0(list);
    return new FileManDD.FileSchema("691.5", "ELECTROCARDIOGRAM (EKG)", "^MCAR(691.5,", List.copyOf(list));
  }

  private static void addFields_691_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOOK-UP DATE/TIME", "hookUpDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), true));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HT IN", "htIn", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WT LBS", "wtLbs", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REQUESTED BY", "requestedBy", "POINTER", "0", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE REQUESTED", "dateRequested", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "REASON FOR STUDY", "reasonForStudy", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.8", "OTHER INDICATIONS", "otherIndications", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "APPROVED BY", "approvedBy", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE APPROVED", "dateApproved", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "APPOINTMENT DATE", "appointmentDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "HOOK-UP BY", "hookUpBy", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RETURN DATE & TIME", "returnDateTime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SCANNED BY", "scannedBy", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SCANNED DATE", "scannedDate", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REVIEWED BY", "reviewedBy", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REVIEW DATE", "reviewDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "0", "17", "", List.of("I:INPATIENT", "O:OUTPATIENT"), false));
    list.add(new FileManDD.FieldSpec("17", "WARD/CLINIC", "wardClinic", "POINTER", "0", "18", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "HEART MED", "heartMed", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "HOLTER RUN NUMBER", "holterRunNumber", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "RECORDER NUMBER", "recorderNumber", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "BATTERY NUMBER", "batteryNumber", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "MALFUNCTIONS", "malfunctions", "SET_OF_CODES", "2", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "MALFUNCTION TYPE", "malfunctionType", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "TAPE QUALITY", "tapeQuality", "SET_OF_CODES", "4", "1", "", List.of("G:GOOD", "P:POOR", "U:UNREADABLE"), false));
    list.add(new FileManDD.FieldSpec("25", "TOTAL HOURS", "totalHours", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "READABLE HOURS", "readableHours", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "AVERAGE HR", "averageHr", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MAX HR", "maxHr", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "TIME MAX HR", "timeMaxHr", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "MIN HR", "minHr", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "TIME MIN HR", "timeMinHr", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "QRS TOTAL", "qrsTotal", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "VPBS (VENT)", "vpbsVent", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "VPBS PERCENT (VENT)", "vpbsPercentVent", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "AVE/HR", "aveHr", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "MAX/HR", "maxHr2", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ISOLATED (VENT)", "isolatedVent", "NUMBER", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "BIGEMINY (VENT)", "bigeminyVent", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "COUPLETS (VENT)", "coupletsVent", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "NUM OF RUNS 3 OR MORE (VENT)", "numOfRuns3OrMoreVent", "NUMBER", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40.5", "RUNS 100 BPM OR MORE (VENT)", "runs100BpmOrMoreVent", "NUMBER", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "BEATS IN RUNS (VENT)", "beatsInRunsVent", "NUMBER", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "BEATS LONGEST RUN (VENT)", "beatsLongestRunVent", "NUMBER", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "BEATS FASTEST RUN (VENT)", "beatsFastestRunVent", "NUMBER", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "BPM IN FASTEST RUN (VENT)", "bpmInFastestRunVent", "NUMBER", "4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ATRIAL BEATS TOTAL", "atrialBeatsTotal", "NUMBER", "4", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "ECTOPICS (ATR)", "ectopicsAtr", "NUMBER", "4", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "ECTOPICS PERCENT (ATR)", "ectopicsPercentAtr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "AV/H (ATR)", "avHAtr", "NUMBER", "4", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "MAX/H (ATR)", "maxHAtr", "NUMBER", "4", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ISOLATED (ATR)", "isolatedAtr", "NUMBER", "4", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50.5", "COUPLETS (ATR)", "coupletsAtr", "NUMBER", "4", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "BLOCKED APC (ATR)", "blockedApcAtr", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "NUM. RUNS SVT (ATR)", "numRunsSvtAtr", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "BTS IN RUNS (ATR)", "btsInRunsAtr", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "BTS LONGEST RUN (ATR)", "btsLongestRunAtr", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "BTS FASTEST RUN (ATR)", "btsFastestRunAtr", "NUMBER", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "BPM FASTEST RUN (ATR)", "bpmFastestRunAtr", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "HEART BLOCK", "heartBlock", "SET_OF_CODES", "6", "7", "", List.of("A:ABSENT", "FD:FIRST DEGREE BLOCK", "MI:MOBITZ I SECOND DEGREE, FREQ, RARE", "MII:MOBITZ II SECOND DEGREE, FREQ, RARE", "TD:THIRD DEGREE HEART BLOCK, FREQ, RARE"), false));
    list.add(new FileManDD.FieldSpec("58", "PAUSES (SINUS)", "pausesSinus", "SET_OF_CODES", "6", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "LONGEST SINUS PAUSE", "longestSinusPause", "NUMBER", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PAUSES (VENT)", "pausesVent", "SET_OF_CODES", "6", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "LONGEST PAUSE (VENT)", "longestPauseVent", "NUMBER", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "INTERPRETATION", "interpretation", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "COMMENT", "comment", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ST LEVEL", "stLevel", "NUMBER", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "ST LEVEL DEP/ELEV", "stLevelDepElev", "SET_OF_CODES", "9", "3", "", List.of("D-SY:DEPRESSION WITH SYMPTOMS", "D:DEPRESSION WITHOUT SYMPTOMS", "E-SY:ELEVATION WITH SYMPTOMS", "E:ELEVATION WITHOUT SYMPTOMS"), false));
    list.add(new FileManDD.FieldSpec("66", "AUTOMATED INSTRUMENT DATA", "automatedInstrumentData", "DATE_FM", "A", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "VENDOR", "vendor", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
  }

  private static void addFields_691_6_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETATION", "markForDeletation", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(97);
    addFields_691_6_0(list);
    addFields_691_6_1(list);
    return new FileManDD.FileSchema("691.6", "HOLTER", "^MCAR(691.6,", List.copyOf(list));
  }

  private static void addFields_691_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF TEST", "dateTimeOfTest", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), true));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", ".3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", ".4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME OF APPOINTMENT", "dateTimeOfAppointment", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REASON FOR TEST", "reasonForTest", "SET_OF_CODES", "0", "4", "", List.of("A:Overt or Latent C.H.D.", "B:Diff. diag. - chest pain etiology", "C:Determination of functional capacity", "D:Determination of need for cardiac rehab.", "E:Research - drug evaluation", "F:Screening for employm. or ins."), false));
    list.add(new FileManDD.FieldSpec("4", "HEART MED", "heartMed", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "OTHER MEDICATION", "otherMedication", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RESTING EKG", "restingEkg", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REF. MD", "refMd", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "WT LBS", "wtLbs", "NUMBER", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ETT PROTOCOL", "ettProtocol", "SET_OF_CODES", "3", "2", "", List.of("BR:BRUCE", "M:MODIFIED BRUCE", "N:NAUGHTON", "BA:BALKE", "L:LEVEL MODIFIED BRUCE", "S:SPECIAL", "BL:BLOCKER", "MN:MODIFIED NAUGHTON", "BI:BICYCLE ERGOMETRY", "A:ARM ERGOMETRY"), false));
    list.add(new FileManDD.FieldSpec("8", "HYPERVENTILATION", "hyperventilation", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RS HR", "rsHr", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RS SBP", "rsSbp", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RS DBP", "rsDbp", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RS RPP", "rsRpp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "RU HR", "ruHr", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RU SBP", "ruSbp", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "RU DBP", "ruDbp", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "RU RPP", "ruRpp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "RS ST", "rsSt", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "RU ST", "ruSt", "NUMBER", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "RS ST SLOPE", "rsStSlope", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "RU ST SLOPE", "ruStSlope", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CP TME MIN", "cpTmeMin", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CP TME SEC", "cpTmeSec", "NUMBER", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.5", "CP MODIFIER", "cpModifier", "SET_OF_CODES", "10", "2", "", List.of("D:DURING EXERCISE", "A:AFTER EXERCISE", "C:COMBINED"), false));
    list.add(new FileManDD.FieldSpec("22", "CP TIME TOTAL", "cpTimeTotal", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "ONSET CP HR", "onsetCpHr", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ONSET CP SBP", "onsetCpSbp", "NUMBER", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "ONSET CP DBP", "onsetCpDbp", "NUMBER", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ONSET CP ST", "onsetCpSt", "NUMBER", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ONSET CP ST SLOPE", "onsetCpStSlope", "NUMBER", "3", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "ONSET CP RPP", "onsetCpRpp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PK HR", "pkHr", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PK SBP", "pkSbp", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PK DBP", "pkDbp", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PK EX MPH", "pkExMph", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "KILO POND METERS (KPM)", "kiloPondMetersKpm", "NUMBER", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "WATTS", "watts", "NUMBER", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PK EX GRADE", "pkExGrade", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "METS", "mets", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PK ST", "pkSt", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PK ST SLOPE", "pkStSlope", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "PK RPP", "pkRpp", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "EX TIME", "exTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "EX TIME MIN", "exTimeMin", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "EX TIME SEC", "exTimeSec", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PREDICTED HR", "predictedHr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TIME ST - 1", "timeSt1", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "% TARGET HR", "targetHr", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "TIME ST - 2", "timeSt2", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REASON FOR STOPPING", "reasonForStopping", "POINTER", "5", "3", "695.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "ARRHYTHMIAS", "arrhythmias", "SET_OF_CODES", "5", "4", "", List.of("N:NONE", "DP:DEC PVCS", "IFP:INC FREQ PVCS", "IGC:INC GRADE, COUPLETS", "IGT:INC GRADE, TRIPLETS", "IVT:INC SUST VT (>10)"), false));
    list.add(new FileManDD.FieldSpec("52", "OTHER EKG CHANGE", "otherEkgChange", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "HEART RATE RESPONSE", "heartRateResponse", "SET_OF_CODES", "5", "6", "", List.of("N:NORMAL", "A:ABNORMAL"), false));
    list.add(new FileManDD.FieldSpec("53.5", "BLOOD PRESSURE RESPONSE", "bloodPressureResponse", "SET_OF_CODES", "7", "4", "", List.of("SR:SYSTOLIC ROLL-OVER", "N:NORMAL", "H:HYPERTENSIVE"), false));
    list.add(new FileManDD.FieldSpec("54", "TIME RETURN BASELINE ST", "timeReturnBaselineSt", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "INTERPRETATION", "interpretation", "SET_OF_CODES", "5", "8", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE"), false));
    list.add(new FileManDD.FieldSpec("56", "COMMENT", "comment", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "EKG TECHNICIAN", "ekgTechnician", "POINTER", "7", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ATTN PHYS", "attnPhys", "POINTER", "7", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "MPH MOD BRUCE", "mphModBruce", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "MPH SPECIAL", "mphSpecial", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "MPH BALKE", "mphBalke", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "GRADE SPECIAL", "gradeSpecial", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "GRADE BALKE", "gradeBalke", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "WARD/CLINIC", "wardClinic", "POINTER", "10", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "COMPLICATIONS", "complications", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
  }

  private static void addFields_691_7_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERIFYING DUZ", "verifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(94);
    addFields_691_7_0(list);
    addFields_691_7_1(list);
    return new FileManDD.FileSchema("691.7", "EXERCISE TOLERANCE TEST", "^MCAR(691.7,", List.copyOf(list));
  }

  private static void addFields_691_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ID", "id", "STRING", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE"), true));
    list.add(new FileManDD.FieldSpec(".04", "SYMPTOM", "symptom", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RISK FACTOR", "riskFactor", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".9", "HEART MEDICATION", "heartMedication", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "HOSPITAL OF STUDY", "hospitalOfStudy", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REASON FOR STUDY", "reasonForStudy", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ARRHYTHMIA DX", "arrhythmiaDx", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CARDIAC DX", "cardiacDx", "POINTER", "6", "1", "697.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HX", "hx", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "EJECTION FRACTION", "ejectionFraction", "NUMBER", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "EJECTION FRACTION METHOD", "ejectionFractionMethod", "SET_OF_CODES", "8", "2", "", List.of("RVG:RVG", "VENT:VENTRICULOGRAPHY", "2-DE:2D ECHO"), false));
    list.add(new FileManDD.FieldSpec("10", "HEART BLOCK", "heartBlock", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CAROTID STIMULATION", "carotidStimulation", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SVT-TYPE", "svtType", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "INTERPRETATION", "interpretation", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COMMENT", "comment", "WORD_PROCESSING", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FOLLOW UP", "followUp", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CARDIOLOGY STAFF", "cardiologyStaff", "POINTER", "15", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CARDIOLOGY FELLOW", "cardiologyFellow", "POINTER", "15", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "WARD/CLINIC", "wardClinic", "POINTER", "15", "3", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "CARDIOLOGY STAFF-2ND", "cardiologyStaff2nd", "POINTER", "15", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CARDIOLOGY FELLOW-2ND", "cardiologyFellow2nd", "POINTER", "15", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DISCHARGE DATE", "dischargeDate", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FOLLOW UP", "followUp2", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CARDIOLOGY STAFF", "cardiologyStaff2", "POINTER", "19", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "CARDIOLOGY FELLOW", "cardiologyFellow2", "POINTER", "19", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1500", "ENTERING DUZ", "enteringDuz", "POINTER", "ES", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1501", "COSIGNER VALIDATION CODE", "cosignerValidationCode", "STRING", "ES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1502", "ENTERING DATE", "enteringDate", "DATE_FM", "ES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1503", "VERFIFYING DUZ", "verfifyingDuz", "POINTER", "ES", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1504", "SIGNER VALIDATION CODE", "signerValidationCode", "STRING", "ES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1505", "VERIFIER DATE", "verifierDate", "DATE_FM", "ES", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETATION", "markForDeletation", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETATION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(51);
    addFields_691_8_0(list);
    return new FileManDD.FileSchema("691.8", "ELECTROPHYSIOLOGY (EP)", "^MCAR(691.8,", List.copyOf(list));
  }

  private static void addFields_691_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "EP RECORD", "epRecord", "POINTER", "0", "2", "691.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INTERVENTION", "intervention", "POINTER", "0", "3", "693.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PREMEDICATION", "premedication", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "EKG", "ekg", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ENTRY SITE", "entrySite", "POINTER", "0", "6", "697", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RECORDING SITE", "recordingSite", "POINTER", "0", "7", "693.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PACING SITE", "pacingSite", "SET_OF_CODES", "0", "8", "", List.of("HRA:HIGH RIGHT ATRIUM", "LRA:LOW RIGHT ATRIUM", "MRA:MID RIGHT ATRIUM", "CSD:CORONARY SINUS, DISTAL", "CSP:CORONARY SINUS, PROXIMAL", "ESO:ESOPHAGEAL PACING"), false));
    list.add(new FileManDD.FieldSpec("7", "ATRIAL THRESHOLD (mA)", "atrialThresholdMa", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "P-A INTERVAL", "pAInterval", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "A-H INTERVAL", "aHInterval", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "H-V INTERVAL", "hVInterval", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DRIVE CYCLE LENGTH", "driveCycleLength", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MAX 1:1 AV CONDUCTION", "max11AvConduction", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "WENCKE CYCLE LENGTH", "wenckeCycleLength", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "BLOCK SITE", "blockSite", "SET_OF_CODES", "2", "3", "", List.of("P:PROXIMAL BLOCK", "D:DISTAL"), false));
    list.add(new FileManDD.FieldSpec("15", "TACHYCARDIA WINDOW", "tachycardiaWindow", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "TACHYCARDIA CYCLE LENGTH", "tachycardiaCycleLength", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TACHYCARDIA MORPHOLOGY", "tachycardiaMorphology", "SET_OF_CODES", "2", "6", "", List.of("1:NARROW QRS", "2:RBBB", "3:LBBB", "4:RBBB+LAFB", "5:RBBB+LPFB"), false));
    list.add(new FileManDD.FieldSpec("17.1", "PR INTERVAL", "prInterval", "NUMBER", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.2", "RP INTERVAL", "rpInterval", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.3", "RP/PR RATIO", "rpPrRatio", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ABERRATION", "aberration", "SET_OF_CODES", "2", "7", "", List.of("RBBB:RBBB", "LBBB:LBBB", "R+L:RBBB+LBBB"), false));
    list.add(new FileManDD.FieldSpec("19", "SACT", "sact", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CSART", "csart", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "BYPASS TRACT", "bypassTract", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "DISCHARGE DATE", "dischargeDate", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "COMMENT", "comment", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CARDIOLOGY STAFF", "cardiologyStaff", "POINTER", "6", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_691_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_691_9_0(list);
    return new FileManDD.FileSchema("691.9", "ATRIAL STUDY", "^MCAR(691.9,", List.copyOf(list));
  }

  private static void addFields_692_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "EP RECORD", "epRecord", "POINTER", "0", "2", "691.8", List.of(), true));
    list.add(new FileManDD.FieldSpec(".9", "INTERVENTION", "intervention", "POINTER", "0", "3", "693.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PREMEDICATION", "premedication", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EKG", "ekg", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTRY SITE", "entrySite", "POINTER", "0", "6", "697", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RECORDING SITE", "recordingSite", "POINTER", "0", "7", "693.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PACING SITE", "pacingSite", "SET_OF_CODES", "0", "8", "", List.of("RVA:RT VENTRICULAR APEX", "RVOT:RT VENTRICULAR OUTFLOW TRACT", "LV:LEFT VENTRICLE"), false));
    list.add(new FileManDD.FieldSpec("6", "VENTRICULAR THRESHOLD (mA)", "ventricularThresholdMa", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DRIVE CYCLE LENGTH", "driveCycleLength", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BURST PACING (#REP. RESPONSES)", "burstPacingRepResponses", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SHORTEST BURST CL", "shortestBurstCl", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "V.T.?", "vT", "SET_OF_CODES", "2", "3", "", List.of("Y:SUS. V-T INDUCED", "N:NO V-T INDUCED", "N-S:NON-SUS. V.T. INDUCED"), false));
    list.add(new FileManDD.FieldSpec("11", "INITIATION SEQUENCE OF VT", "initiationSequenceOfVt", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DURATION OF VT/VF", "durationOfVtVf", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "V-T AXIS", "vTAxis", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "V-T CYCLE LENGTH", "vTCycleLength", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "V-T MORPHOLOGY", "vTMorphology", "SET_OF_CODES", "2", "8", "", List.of("R:RBBB", "L:LBBB", "N:NON DESC.", "V:VARIABLE"), false));
    list.add(new FileManDD.FieldSpec("16", "TERM. V-T", "termVT", "SET_OF_CODES", "2", "9", "", List.of("C:EXTERNAL CARDIOVERSION", "P:PACED OUT", "S:SELF TERMINATION", "C+P:CARDIOVERSION+PACE OUT", "C+S:CARDIOVERSION+SELF TERM", "P+S:PACE OUT+SELF TERM", "IC:INTERNAL CARDIOVERSION"), false));
    list.add(new FileManDD.FieldSpec("17", "PACE OUT CYCLE LENGTH OF V-T", "paceOutCycleLengthOfVT", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CARDIOVERSION (J)", "cardioversionJ", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DISCHARGE DATE", "dischargeDate", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COMMENT", "comment", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "CARDIOLOGY STAFF", "cardiologyStaff", "POINTER", "5", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_692() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(26);
    addFields_692_0(list);
    return new FileManDD.FileSchema("692", "VENTRICULAR STUDY", "^MCAR(692,", List.copyOf(list));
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

  private static void addFields_693_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_693_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_693_6_0(list);
    return new FileManDD.FileSchema("693.6", "EP INTERVENTION", "^MCAR(693.6,", List.copyOf(list));
  }

  private static void addFields_695_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GENERIC NAME", "genericName", "POINTER", "0", "1", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_695() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_695_0(list);
    return new FileManDD.FileSchema("695", "MEDICATION", "^MCAR(695,", List.copyOf(list));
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

  private static void addFields_697_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_697_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_697_1_0(list);
    return new FileManDD.FileSchema("697.1", "REFERRING PHYSICIAN/AGENCY", "^MCAR(697.1,", List.copyOf(list));
  }

  private static void addFields_697_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "GLOBAL LOCATION", "globalLocation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "MEDICAL PATIENT FIELD NUMBER", "medicalPatientFieldNumber", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SCREEN ONE", "screenOne", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "BRIEF SCREEN ONE", "briefScreenOne", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF PROCEDURE", "typeOfProcedure", "SET_OF_CODES", "0", "4", "", List.of("C:CARDIOLOGY", "G:GI", "H:HEMATOLOGY", "P:PULMONARY ENDOSCOPY", "Z:CONSULT", "PF:PULMONARY FUNCTION TEST", "R:RHEUMATOLOGY", "GEN:GENERIC", "I:INTERNAL", "HI:INTERNAL HEMATOLOGY", "N:NEUROLOGY"), true));
    list.add(new FileManDD.FieldSpec("4", "ENTRY POINT OF PRINT ROUTINE", "entryPointOfPrintRoutine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRINT ROUTINE", "printRoutine", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRINT LINE", "printLine", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRINT NAME", "printName", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "USED WITH GENERIC MODULE?", "usedWithGenericModule", "SET_OF_CODES", "0", "9", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "INPUT TEMPLATE", "inputTemplate", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "BRIEF INPUT TEMPLATE", "briefInputTemplate", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MCESON", "mceson", "SET_OF_CODES", "0", "14", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("12", "MCESKEY", "mceskey", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "VIEWING OF SUPERSEDED RECORD", "viewingOfSupersededRecord", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "RNV STATUS ON", "rnvStatusOn", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "VIEW ALL", "viewAll", "SET_OF_CODES", "0", "18", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "LOCALLY DEFINED", "locallyDefined", "SET_OF_CODES", "0", "19", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("1000", "CPT", "cpt", "MULTIPLE", "CPT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "PROCEDURE/SUBSPECIALTY", "procedureSubspecialty", "SET_OF_CODES", "1", "1", "", List.of("P:PROCEDURE", "S:SUBSPECIALTY"), true));
  }

  private static FileManDD.FileSchema buildSchema_697_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_697_2_0(list);
    return new FileManDD.FileSchema("697.2", "PROCEDURE/SUBSPECIALTY", "^MCAR(697.2,", List.copyOf(list));
  }

  private static void addFields_697_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAXLINE", "maxline", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PREVIOUS", "previous", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SECURITY", "security", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "RIGHTLINKED", "rightlinked", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DD NUMBER", "ddNumber", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "ENTRY DEFINITIONS", "entryDefinitions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "DESCRIPTION", "description", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".09", "FILE LEVEL", "fileLevel", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "HIGHEST NUMBER USED", "highestNumberUsed", "NUMBER", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_697_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_697_3_0(list);
    return new FileManDD.FileSchema("697.3", "MEDICINE SCREEN (USER)", "^MCAR(697.3,", List.copyOf(list));
  }

  private static void addFields_697_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSIS", "diagnosis", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ICD CODE", "icdCode", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIAL DIAGNOSIS TYPE", "specialDiagnosisType", "SET_OF_CODES", "3", "1", "", List.of("H:HEMATOLOGY-PROVISIONAL DIAGNOSIS", "HF:HEMATOLOGY-FINAL DIAGNOSIS", "PC:PFT CONSULT DIAGNOSIS", "C:CARDIOLOGY DIAGNOSIS", "G:GI DIAGNOSIS", "P:PULMONARY DIAGNOSIS"), false));
    list.add(new FileManDD.FieldSpec("3", "*PROCEDURE", "procedure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "PROCEDURE NAME", "procedureName", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INTEGRATOR ICD CODE", "integratorIcdCode", "POINTER", "0", "2", "80", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_697_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_697_5_0(list);
    return new FileManDD.FileSchema("697.5", "MEDICAL DIAGNOSIS/ICD CODES", "^MCAR(697.5,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(61) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String snomedCode,
      String sexSpecific,
      String weigh,
      String abbreviation,
      String collectionSample,
      String icdoCode,
      String hl7Code,
      String lediHl7,
      String timeAspect,
      String snomedCtId,
      String sctCodeStatus,
      String sctTopConcept,
      String negativeBacteriologyComment,
      String inactiveDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "61",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SCT", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("5", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("64.91", ""), "3"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (snomedCode != null && !snomedCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, snomedCode);
      if (sexSpecific != null && !sexSpecific.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, sexSpecific);
      if (weigh != null && !weigh.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, weigh);
      if (abbreviation != null && !abbreviation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, abbreviation);
      if (collectionSample != null && !collectionSample.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, collectionSample);
      if (icdoCode != null && !icdoCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, icdoCode);
      if (hl7Code != null && !hl7Code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, hl7Code);
      if (lediHl7 != null && !lediHl7.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, lediHl7);
      if (timeAspect != null && !timeAspect.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, timeAspect);
      if (snomedCtId != null && !snomedCtId.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(1, snomedCtId);
      if (sctCodeStatus != null && !sctCodeStatus.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(2, sctCodeStatus);
      if (sctTopConcept != null && !sctTopConcept.isEmpty()) byNode.computeIfAbsent("SCT", k -> new LinkedHashMap<>()).put(3, sctTopConcept);
      if (negativeBacteriologyComment != null && !negativeBacteriologyComment.isEmpty()) byNode.computeIfAbsent("5", k -> new LinkedHashMap<>()).put(1, negativeBacteriologyComment);
      if (inactiveDate != null && !inactiveDate.isEmpty()) byNode.computeIfAbsent("64.91", k -> new LinkedHashMap<>()).put(3, inactiveDate);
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
      return new State(id, "MCAR", 139, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mcar-139-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mcar-139-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mcar-139-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MCAR139Entity(EventSourcedEntityContext context) {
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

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
 *   Prefix: MC | Name: MEDICINE | ^DIC(9.4) IEN: 171 | Wave: 2
 *   Owned FileMan Files: 30 (30 with live ^DD schemas, 1397 total ^DD fields) | Primary File: #697.5 (^MCAR(697.5,)
 *   Mapped RPCs: 0 | MUMPS Routines: 150
 */
@Component(id = "vista-mc-171")
public class MC171Entity extends EventSourcedEntity<MC171Entity.State, MC171Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("690:^MCAR(690,", "690.1:^MCAR(690.1,", "691:^MCAR(691,", "691.1:^MCAR(691.1,", "691.5:^MCAR(691.5,", "691.6:^MCAR(691.6,", "691.7:^MCAR(691.7,", "691.8:^MCAR(691.8,", "691.9:^MCAR(691.9,", "692:^MCAR(692,", "693.6:^MCAR(693.6,", "694:^MCAR(694,", "694.5:^MCAR(694.5,", "695:^MCAR(695,", "697.1:^MCAR(697.1,", "697.2:^MCAR(697.2,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "697.5";
  public static final int DD_FILES_TYPED = 30;
  public static final int DD_FIELDS_TYPED = 1397;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("690", buildSchema_690());
    map.put("690.1", buildSchema_690_1());
    map.put("691", buildSchema_691());
    map.put("691.1", buildSchema_691_1());
    map.put("691.5", buildSchema_691_5());
    map.put("691.6", buildSchema_691_6());
    map.put("691.7", buildSchema_691_7());
    map.put("691.8", buildSchema_691_8());
    map.put("691.9", buildSchema_691_9());
    map.put("692", buildSchema_692());
    map.put("693.6", buildSchema_693_6());
    map.put("694", buildSchema_694());
    map.put("694.5", buildSchema_694_5());
    map.put("695", buildSchema_695());
    map.put("697.1", buildSchema_697_1());
    map.put("697.2", buildSchema_697_2());
    map.put("697.3", buildSchema_697_3());
    map.put("697.5", buildSchema_697_5());
    map.put("698", buildSchema_698());
    map.put("698.1", buildSchema_698_1());
    map.put("698.2", buildSchema_698_2());
    map.put("698.3", buildSchema_698_3());
    map.put("699", buildSchema_699());
    map.put("699.48", buildSchema_699_48());
    map.put("699.5", buildSchema_699_5());
    map.put("699.7", buildSchema_699_7());
    map.put("700", buildSchema_700());
    map.put("700.2", buildSchema_700_2());
    map.put("700.5", buildSchema_700_5());
    map.put("701", buildSchema_701());
    return Map.copyOf(map);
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

  private static void addFields_690_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ONE", "one", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICINE-PCC LINK TURNED ON?", "medicinePccLinkTurnedOn", "SET_OF_CODES", "0", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "OE/RR HOOKS TURNED ON?", "oeRrHooksTurnedOn", "SET_OF_CODES", "0", "3", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "IMAGING TURNED ON?", "imagingTurnedOn", "SET_OF_CODES", "0", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "RELEASE NOT VERIFIED", "releaseNotVerified", "SET_OF_CODES", "0", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("5", "TASK NUMBER", "taskNumber", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WORKLOAD REPORTING", "workloadReporting", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "WORKLOAD MAIL GROUP", "workloadMailGroup", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WORKLOAD DEVICE", "workloadDevice", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NEW PERSON", "newPerson", "STRING", "IN", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_690_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_690_1_0(list);
    return new FileManDD.FileSchema("690.1", "MEDICINE PACKAGE PARAMETERS", "^MCAR(690.1,", List.copyOf(list));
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

  private static void addFields_693_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_693_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_693_6_0(list);
    return new FileManDD.FileSchema("693.6", "EP INTERVENTION", "^MCAR(693.6,", List.copyOf(list));
  }

  private static void addFields_694_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.5", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:Normal", "A:Abnormal", "T:Technically unsatisfactory", "ND:Non-Diagnostic"), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "3", "697.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "ANATOMIC SITE", "anatomicSite", "POINTER", "0", "5", "697", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "WARD/CLINIC", "wardClinic", "POINTER", "0", "4", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "BIOPSY COMMENTS", "biopsyComments", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ORIGINAL CONSULT DATE", "originalConsultDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.5", "PROVISIONAL DX REMARKS", "provisionalDxRemarks", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NO. CELLS COUNTED", "noCellsCounted", "NUMBER", "4", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "CELLULARITY", "cellularity", "SET_OF_CODES", "1", "3", "", List.of("N:NORMAL", "I:INCREASED", "D:DECREASED"), false));
    list.add(new FileManDD.FieldSpec("8.1", "CELLULARITY MODIFIER", "cellularityModifier", "SET_OF_CODES", "1", "7", "", List.of("SL:SLIGHTLY", "MO:MODERATELY", "SE:SEVERELY", "MA:MARKEDLY"), false));
    list.add(new FileManDD.FieldSpec("9", "M:E RATIO", "mERatio", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "IRON STORES", "ironStores", "SET_OF_CODES", "1", "6", "", List.of("0:0", "1:1+", "2:2+", "3:3+", "4:4+"), false));
    list.add(new FileManDD.FieldSpec("10", "MEGAKARYOCYTES", "megakaryocytes", "SET_OF_CODES", "1", "5", "", List.of("N:NORMAL", "I:INCREASED", "R:REDUCED"), false));
    list.add(new FileManDD.FieldSpec("10.1", "MEGAKARYOCYTES MODIFIER", "megakaryocytesModifier", "SET_OF_CODES", "1", "8", "", List.of("SL:SLIGHTLY", "MO:MODERATELY", "SE:SEVERLY", "MA:MARKEDLY"), false));
    list.add(new FileManDD.FieldSpec("12", "DIFF(Y/N)", "diffYN", "SET_OF_CODES", "6", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("13", "NEUTROPHILS", "neutrophils", "NUMBER", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "BANDS", "bands", "NUMBER", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "METAMYELOCYTES", "metamyelocytes", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "MYELOCYTES", "myelocytes", "NUMBER", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PROMYELOCYTES", "promyelocytes", "NUMBER", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MYELOBLASTS", "myeloblasts", "NUMBER", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EOSINOPHILS", "eosinophils", "NUMBER", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BASOPHILS", "basophils", "NUMBER", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LYMPHOCYTES", "lymphocytes", "NUMBER", "4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "ORTHOCHROMATIC NORMOBLASTS", "orthochromaticNormoblasts", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "POLYCHROMATIC NORMOBLASTS", "polychromaticNormoblasts", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BASOPHILIC NORMOBLASTS", "basophilicNormoblasts", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PRONORMOBLASTS", "pronormoblasts", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LYMPHOBLASTS", "lymphoblasts", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PLASMA CELLS", "plasmaCells", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MONOCYTES", "monocytes", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "HISTIOCYTES", "histiocytes", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OTHER CELL TYPE COUNT", "otherCellTypeCount", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OTHER CELL TYPE", "otherCellType", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DATE PERFORMED", "datePerformed", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "FINAL DIAGNOSIS", "finalDiagnosis", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DECALCIFICATION OF SPECIMEN", "decalcificationOfSpecimen", "SET_OF_CODES", "9", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "SPECIMEN SUBMITTED FOR PLASTIC", "specimenSubmittedForPlastic", "SET_OF_CODES", "9", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "PROVISIONAL DX", "provisionalDx", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "RELEASE REPORT", "releaseReport", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "MICROSCOPIC DESCRIPTION", "microscopicDescription", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "FINAL DIAGNOSIS REMARKS", "finalDiagnosisRemarks", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "FIXATIVE", "fixative", "SET_OF_CODES", "6", "2", "", List.of("F:Formalin", "B:B-5", "Z:Zenker's", "C:Carnoy's"), false));
    list.add(new FileManDD.FieldSpec("44", "NUMBER OF PIECES", "numberOfPieces", "NUMBER", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "PIECE 1", "piece1", "NUMBER", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "PIECE 2", "piece2", "NUMBER", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PIECE 3", "piece3", "NUMBER", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PIECE 4", "piece4", "NUMBER", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "PIECE 5", "piece5", "NUMBER", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PERFORMED BY", "performedBy", "POINTER", "1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "APPROVED BY", "approvedBy", "POINTER", "1", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "APPROVAL DATE", "approvalDate", "DATE_FM", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MICRO DESCRIPTION REMARKS", "microDescriptionRemarks", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "COMPLICATIONS", "complications", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PERIPHERAL BLOOD SMEAR", "peripheralBloodSmear", "STRING", "11", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "INDICATION", "indication", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "OTHER INDICATION", "otherIndication", "WORD_PROCESSING", "13", "0", "", List.of(), false));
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
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASE ON-LINE VERIFIED", "ROV:RELEASE OFF-LINE VERIFIED", "RNV:RELEASE NOT VERIFIED", "S:SUPERSEDED", "SRV:SUPERSEDING RELEASE ON-LINE VERIFIED", "SROV:SUPERSEDING RELEASE OFF-LINE VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
  }

  private static void addFields_694_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_694() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(81);
    addFields_694_0(list);
    addFields_694_1(list);
    return new FileManDD.FileSchema("694", "HEMATOLOGY", "^MCAR(694,", List.copyOf(list));
  }

  private static void addFields_694_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE OF PHYSICIAN'S ESTIMATE", "dateOfPhysicianSEstimate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HOSPITAL OF SURGERY", "hospitalOfSurgery", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "AGE", "age", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HT (IN)", "htIn", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "HT (CM)", "htCm", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WT (LBS)", "wtLbs", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "WT (KG)", "wtKg", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BODY SURFACE AREA", "bodySurfaceArea", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DIABETES", "diabetes", "SET_OF_CODES", "1", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "COPD", "copd", "SET_OF_CODES", "1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "CIGARETTE SMOKING (PACK YEARS)", "cigaretteSmokingPackYears", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CURRENT SMOKER", "currentSmoker", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "ACTIVE ENDOCARDITIS", "activeEndocarditis", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "I.V. NTG PREOPERATIVELY", "iVNtgPreoperatively", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "ANGIOPLASTY", "angioplasty", "SET_OF_CODES", "1", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "PRIOR HEART SURGERY", "priorHeartSurgery", "SET_OF_CODES", "1", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "HISTORY OF CHF", "historyOfChf", "SET_OF_CODES", "1", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "CURRENT DIGITALIS USE", "currentDigitalisUse", "SET_OF_CODES", "1", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "CURRENT DIURETIC USE", "currentDiureticUse", "SET_OF_CODES", "1", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "PERIPHERAL VASCULAR DISEASE", "peripheralVascularDisease", "SET_OF_CODES", "1", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "CEREBRAL VASCULAR DISEASE", "cerebralVascularDisease", "SET_OF_CODES", "1", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "PRIOR MYOCARDIAL INFARCTION", "priorMyocardialInfarction", "SET_OF_CODES", "1", "14", "", List.of("1:OCCURED WITHIN 24 HRS OF SURGERY", "2:OCCURED BETWEEN 24 HRS AND 7 DAYS OF SURGERY", "3:OCCURED BETWEEN 7 DAYS AND NOT MORE THAN 30 DAYS OF SURGERY", "4:OCCURED GREATER THAN 30 DAYS OF SURGERY"), false));
    list.add(new FileManDD.FieldSpec("33.5", "PRIOR MI", "priorMi", "SET_OF_CODES", "4", "13", "", List.of("1:None", "2:< or equal to 7 days of surg.", "3:> 7 days of surg."), false));
    list.add(new FileManDD.FieldSpec("34", "PREOPERATIVE IABP", "preoperativeIabp", "SET_OF_CODES", "1", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "UNSTABLE ANGINA", "unstableAngina", "SET_OF_CODES", "1", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "NYHA FUNCTIONAL CLASS", "nyhaFunctionalClass", "SET_OF_CODES", "1", "17", "", List.of("1:NO SYMPTOMS AT ANY LEVEL OF ACTIVITY", "2:SYMPTOMS ON MORE THAN ORDINARY ACTIVITY", "3:SYMPTOMS ON ACTIVITIES OF DAILY LIVING", "4:SYMPTOMS AT REST"), false));
    list.add(new FileManDD.FieldSpec("37", "HYPERTENSION", "hypertension", "SET_OF_CODES", "1", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "PULMONARY RALES", "pulmonaryRales", "SET_OF_CODES", "1", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "RESTING ST-SEGMENT DEPRESSION", "restingStSegmentDepression", "SET_OF_CODES", "1", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "CARDIOMEGALY BY CHEST X-RAY", "cardiomegalyByChestXRay", "SET_OF_CODES", "1", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "PLEURAL EFFUSION", "pleuralEffusion", "SET_OF_CODES", "1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "SERUM CREATININE (MG/DL)", "serumCreatinineMgDl", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "ROOM AIR PaO2", "roomAirPao2", "NUMBER", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "FEV1", "fev1", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "LV SYSTOLIC PRESSURE (mm Hg)", "lvSystolicPressureMmHg", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "AORTIC SYSTOLIC PRESSURE", "aorticSystolicPressure", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "PA SYSTOLIC PRESSURE (MM HG)", "paSystolicPressureMmHg", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "MEAN PA WEDGE PRESSURE (MM HG)", "meanPaWedgePressureMmHg", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "MEAN RA PRESSURE (mm Hg)", "meanRaPressureMmHg", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LV END-DIASTOLIC PRESSURE", "lvEndDiastolicPressure", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "LV EJECTION FRACTION", "lvEjectionFraction", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PROXIMAL ANTERIOR SEGMENT", "proximalAnteriorSegment", "SET_OF_CODES", "3", "2", "", List.of("1:NORMAL MOTION", "2:MILD HYPOKINESIS", "3:SEVERE HYPOKINESIS", "4:AKINESIS", "5:DYSKINESIS", "6:FRANK ANEURYSM"), false));
    list.add(new FileManDD.FieldSpec("62", "MIDANTERIOR SEGMENT", "midanteriorSegment", "SET_OF_CODES", "3", "3", "", List.of("1:NORMAL MOTION", "2:MILD HYPOKINESIS", "3:SEVERE HYPOKINESIS", "4:AKINESIS", "5:DYSKINESIS", "6:FRANK ANEURYSM"), false));
    list.add(new FileManDD.FieldSpec("63", "APEX", "apex", "SET_OF_CODES", "3", "4", "", List.of("1:NORMAL MOTION", "2:MILD HYPOKINESIS", "3:SEVERE HYPOKINESIS", "4:AKINESIS", "5:DYSKINESIS", "6:FRANK ANEURYSM"), false));
    list.add(new FileManDD.FieldSpec("64", "MIDINFERIOR SEGMENT", "midinferiorSegment", "SET_OF_CODES", "3", "5", "", List.of("1:NORMAL MOTION", "2:MILD HYPOKINESIS", "3:SEVERE HYPOKINESIS", "4:AKINESIS", "5:DYSKINESIS", "6:FRANK ANEURYSM"), false));
    list.add(new FileManDD.FieldSpec("65", "PROXIMAL INFERIOR SEGMENT", "proximalInferiorSegment", "SET_OF_CODES", "3", "6", "", List.of("1:NORMAL MOTION", "2:MILD HYPOKINESIS", "3:SEVERE HYPOKINESIS", "4:AKINESIS", "5:DYSKINESIS", "6:FRANK ANEURYSM"), false));
    list.add(new FileManDD.FieldSpec("66", "LEFT MAIN CORONARY STENOSIS", "leftMainCoronaryStenosis", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66.5", "NUMBER OF MAJOR CORONARIES", "numberOfMajorCoronaries", "NUMBER", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "LEFT ANT. DESC. STENOSIS", "leftAntDescStenosis", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "LEFT ANT. DESC. DISTAL DISEASE", "leftAntDescDistalDisease", "SET_OF_CODES", "4", "3", "", List.of("0:NO SIGNIFICANT DISTAL DISEASE (< 20% DIAMETER REDUCTION)", "2:MODERATE DISTAL DISEASE (20-50 % DIAMETER REDUCTION)", "3:SEVERE DISTAL DISEASE (GREATER THAN OR EQUAL TO 50% DIAMETER REDUCTION)"), false));
    list.add(new FileManDD.FieldSpec("69", "RIGHT CORONARY STENOSIS", "rightCoronaryStenosis", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "R. COR. DISTAL VES. DISEASE", "rCorDistalVesDisease", "SET_OF_CODES", "4", "5", "", List.of("0:NO SIGNIFICANT DISTAL DISEASE (< 20% DIAMETER REDUCTION)", "2:MODERATE DISTAL DISEASE (20-50 % DIAMETER REDUCTION)", "3:SEVERE DISTAL DISEASE (GREATER THAN OR EQUAL TO 50% DIAMETER REDUCTION)"), false));
    list.add(new FileManDD.FieldSpec("71", "CIRCUMFLEX CORONARY STENOSIS", "circumflexCoronaryStenosis", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "CIRC. COR. DISTAL VES. DISEASE", "circCorDistalVesDisease", "SET_OF_CODES", "4", "7", "", List.of("0:NO SIGNIFICANT DISTAL DISEASE (< 20% DIAMETER REDUCTION)", "2:MODERATE DISTAL DISEASE (20-50 % DIAMETER REDUCTION)", "3:SEVERE DISTAL DISEASE (GREATER THAN OR EQUAL TO 50% DIAMETER REDUCTION)"), false));
    list.add(new FileManDD.FieldSpec("73", "GENERAL MEDICAL CONDITION", "generalMedicalCondition", "SET_OF_CODES", "4", "8", "", List.of("0:GOOD", "1:FAIR", "2:POOR"), false));
    list.add(new FileManDD.FieldSpec("74", "PRIORITY OF SURGERY", "priorityOfSurgery", "SET_OF_CODES", "4", "9", "", List.of("1:ELECTIVE", "2:URGENT", "3:EMERGENT"), false));
    list.add(new FileManDD.FieldSpec("75", "ESTIMATE OF MORTALITY", "estimateOfMortality", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75.5", "INTENDED OPERATIVE PROCEDURE", "intendedOperativeProcedure", "SET_OF_CODES", "4", "11", "", List.of("1:Coronary Artery Bypass Graft(s) and/or LV Aneurysectomy", "2:Aortic Valve Replacement-with or without CABG", "3:Mitral Valve Replacement-with or without CABG", "4:Great Vessel Repair", "5:Any Other Procedure"), false));
    list.add(new FileManDD.FieldSpec("76", "DATE/TIME SURGERY BEGAN", "dateTimeSurgeryBegan", "DATE_FM", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "BYPASS GRAFTS WITH VEIN", "bypassGraftsWithVein", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "BYPASS GRAFTS WITH ARTERY", "bypassGraftsWithArtery", "NUMBER", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "GREAT VESSEL REPAIR W BYPASS", "greatVesselRepairWBypass", "SET_OF_CODES", "10", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("80", "CARDIAC TRANSPLANT", "cardiacTransplant", "SET_OF_CODES", "10", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("81", "MITRAL VALVE REPLACEMENT", "mitralValveReplacement", "SET_OF_CODES", "10", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("82", "AORTIC VALVE REPLACEMENT", "aorticValveReplacement", "SET_OF_CODES", "10", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("83", "TRICUSPID VALVE REPLACEMENT", "tricuspidValveReplacement", "SET_OF_CODES", "10", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("84", "VALVE REPAIR", "valveRepair", "SET_OF_CODES", "10", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("85", "LV ANEURYSECTOMY OR PLICATION", "lvAneurysectomyOrPlication", "SET_OF_CODES", "10", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "OTHER PROCEDURE(S)", "otherProcedureS", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("87", "TOTAL CROSS CLAMP TIME", "totalCrossClampTime", "NUMBER", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "TOTAL CIRCULATORY ARREST", "totalCirculatoryArrest", "SET_OF_CODES", "13", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89", "INTEROPERATIVE USE OF BALLOON", "interoperativeUseOfBalloon", "SET_OF_CODES", "13", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("90", "OPERATIVE DEATH", "operativeDeath", "SET_OF_CODES", "13", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("91", "DATE OF OPERATIVE DEATH", "dateOfOperativeDeath", "DATE_FM", "13", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "POSTOPERATIVE IABP", "postoperativeIabp", "SET_OF_CODES", "13", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("93", "PERIOPERATIVE MYOCAR. INFARC.", "perioperativeMyocarInfarc", "SET_OF_CODES", "13", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("94", "ENDOCARDITIS", "endocarditis", "SET_OF_CODES", "13", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("95", "RENAL FAILURE", "renalFailure", "SET_OF_CODES", "13", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("96", "LOW CARDIAC OUTPUT", "lowCardiacOutput", "SET_OF_CODES", "13", "10", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_694_5_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("97", "MEDIASTINITIS", "mediastinitis", "SET_OF_CODES", "13", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "REOPERATION FOR BLEEDING", "reoperationForBleeding", "SET_OF_CODES", "13", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "REPEAT CARDIOPULMONARY BYPASS", "repeatCardiopulmonaryBypass", "SET_OF_CODES", "13", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "ON VENTILATOR (48 HRS OR MORE)", "onVentilator48HrsOrMore", "SET_OF_CODES", "13", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "COMA (24 HRS OR MORE)", "coma24HrsOrMore", "SET_OF_CODES", "13", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "STROKE", "stroke", "SET_OF_CODES", "13", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("103", "PTCA", "ptca", "SET_OF_CODES", "4", "12", "", List.of("1:none recent", "2:12 - 72 hr", "3:<12 hr"), false));
    list.add(new FileManDD.FieldSpec("104", "LV CONTRACTION SCORE", "lvContractionScore", "SET_OF_CODES", "4", "15", "", List.of("1:I    > 0.54     Normal", "2:II   0.45-0.54  Mild dysfunction", "3:III  0.35-0.44  Moderate dysfunction", "4:IV   0.25-0.34  Severe dysfunction", "5:V    <0.25      Very severe dysfunction", "0:?    unknown    No LV study"), false));
    list.add(new FileManDD.FieldSpec("105", "ELECTROPHYSIOLOGIC PROCEDURE", "electrophysiologicProcedure", "SET_OF_CODES", "4", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "PHYSICIAN ESTIMATE DATE", "physicianEstimateDate", "DATE_FM", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "PHYSICIAN'S ESTIMATE", "physicianSEstimate", "NUMBER", "4", "18", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_694_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(91);
    addFields_694_5_0(list);
    addFields_694_5_1(list);
    return new FileManDD.FileSchema("694.5", "CARDIAC SURGERY RISK ASSESSMENT", "^MCAR(694.5,", List.copyOf(list));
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

  private static void addFields_698_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF IMPLANT", "dateTimeOfImplant", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PACEMAKER MODEL", "pacemakerModel", "POINTER", "0", "3", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PACEMAKER MANUFACTURER", "pacemakerManufacturer", "POINTER", "0", "4", "698.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PACEMAKER SERIAL NUMBER", "pacemakerSerialNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PACING MODE", "pacingMode", "SET_OF_CODES", "0", "6", "", List.of("1:AAI", "2:VVI", "3:DDD", "4:DVI", "5:AAT", "6:VVT", "7:VAT", "8:VDD", "9:AOO", "10:VOO", "11:DOO", "12:OTHER"), false));
    list.add(new FileManDD.FieldSpec("6.1", "OTHER PACING MODE EXPLANATION", "otherPacingModeExplanation", "STRING", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HOSP WHERE IMPLANT OCCURRED", "hospWhereImplantOccurred", "POINTER", "0", "8", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "TRANSMITTER MODEL", "transmitterModel", "POINTER", "1", "3", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "TRANSMITTER MANUFACTURER", "transmitterManufacturer", "POINTER", "1", "4", "698.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LEADS (A,V,AV)", "leadsAVAv", "SET_OF_CODES", "0", "7", "", List.of("A:ATRIAL", "V:VENTRICULAR", "AV:BOTH A & V"), true));
    list.add(new FileManDD.FieldSpec("19", "IMPLANTATION ETIOLOGY", "implantationEtiology", "SET_OF_CODES", "0", "11", "", List.of("1:CONDUCTION TISSUE FIBROSIS", "2:ISCHEMIA", "3:POST INFARCTION", "4:SURGICAL", "5:CONGENITAL", "6:MYOCARDIOPATHY", "7:VALVULAR HEART DISEASE", "8:CAROTID SINUS SYNDROME", "9:IDIOPATHIC", "10:OTHER"), false));
    list.add(new FileManDD.FieldSpec("30", "FIRST SCHEDULED F/U VISIT", "firstScheduledFUVisit", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NON-MAG RATE AT BEGIN-OF-LIFE", "nonMagRateAtBeginOfLife", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "MAGNET RATE AT BEGIN-OF-LIFE", "magnetRateAtBeginOfLife", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NON-MAG PULSE WIDTH AT B-O-L", "nonMagPulseWidthAtBOL", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "MAGNET PULSE WIDTH AT B-O-L", "magnetPulseWidthAtBOL", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "OTHER BEGIN-OF-LIFE INDICATOR", "otherBeginOfLifeIndicator", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "NON-MAG RATE AT END-OF-LIFE", "nonMagRateAtEndOfLife", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "MAGNET RATE AT END-OF-LIFE", "magnetRateAtEndOfLife", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "NON-MAG PULSE WIDTH AT E-O-L", "nonMagPulseWidthAtEOL", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "MAGNET PULSE WIDTH AT E-O-L", "magnetPulseWidthAtEOL", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OTHER END-OF-LIFE INDICATOR", "otherEndOfLifeIndicator", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "NO. PULSE GENERATORS", "noPulseGenerators", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "DATE OF LAST PREVIOUS IMPLANT", "dateOfLastPreviousImplant", "DATE_FM", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "DATE OF INCIPIENT MALFUNCTION", "dateOfIncipientMalfunction", "DATE_FM", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "PACING FAILURE (EKG)", "pacingFailureEkg", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "EXPLANT DATE", "explantDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "REASON FOR GENERATOR CHANGE", "reasonForGeneratorChange", "POINTER", "1", "2", "695.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "FELLOW-1st", "fellow1st", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "FELLOW-2nd", "fellow2nd", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("A:ABNORMAL", "B:BORDERLINE", "N:NORMAL"), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_698_0(list);
    return new FileManDD.FileSchema("698", "GENERATOR IMPLANT", "^MCAR(698,", List.copyOf(list));
  }

  private static void addFields_698_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF IMPLANT", "dateTimeOfImplant", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "V LEAD MODEL", "vLeadModel", "POINTER", "0", "3", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "V LEAD MANUFACTURER", "vLeadManufacturer", "POINTER", "0", "4", "698.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "V LEAD SERIAL NUMBER", "vLeadSerialNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "V LEAD THRESHOLD IN VOLTS", "vLeadThresholdInVolts", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "V LEAD THRESHOLD IN mA'S AT .5", "vLeadThresholdInMaSAt5", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "V LEAD RESISTANCE (OHMS) AT 5V", "vLeadResistanceOhmsAt5v", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "R WAVE AMPLITUDE (mV)", "rWaveAmplitudeMv", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "V LEAD PSA USED", "vLeadPsaUsed", "POINTER", "0", "10", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "EXPLANT DATE", "explantDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "V LEAD EXPLANT REASON", "vLeadExplantReason", "POINTER", "1", "2", "695.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "FELLOW-1st", "fellow1st", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "FELLOW-2nd", "fellow2nd", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("A:ABNORMAL", "N:NORMAL"), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_698_1_0(list);
    return new FileManDD.FileSchema("698.1", "V LEAD IMPLANT", "^MCAR(698.1,", List.copyOf(list));
  }

  private static void addFields_698_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF IMPLANT", "dateTimeOfImplant", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "A LEAD MODEL", "aLeadModel", "POINTER", "0", "3", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "A LEAD MANUFACTURER", "aLeadManufacturer", "POINTER", "0", "4", "698.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "A LEAD SERIAL NUMBER", "aLeadSerialNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "A LEAD THRESHOLD IN VOLTS", "aLeadThresholdInVolts", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "A LEAD THRESHOLD IN mA's AT .5", "aLeadThresholdInMaSAt5", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "A LEAD RESISTANCE (OHMS) AT 5V", "aLeadResistanceOhmsAt5v", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "P WAVE AMPLITUDE (MV)", "pWaveAmplitudeMv", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "A LEAD PSA USED", "aLeadPsaUsed", "POINTER", "0", "10", "698.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "EXPLANT DATE", "explantDate", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "A LEAD EXPLANT REASON", "aLeadExplantReason", "POINTER", "1", "2", "695.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "FELLOW-1st", "fellow1st", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "FELLOW-2nd", "fellow2nd", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("A:ABNORMAL", "N:NORMAL"), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_698_2_0(list);
    return new FileManDD.FileSchema("698.2", "A LEAD IMPLANT", "^MCAR(698.2,", List.copyOf(list));
  }

  private static void addFields_698_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CALLER", "caller", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DATA GATHERING MODE", "dataGatheringMode", "SET_OF_CODES", "0", "4", "", List.of("T:TELEPHONE", "C:CLINIC"), true));
    list.add(new FileManDD.FieldSpec("4", "PULSE INTERVAL (MSEC) WO MAG", "pulseIntervalMsecWoMag", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RATE WO MAG", "rateWoMag", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PULSE INTERVAL (MSEC) W MAG", "pulseIntervalMsecWMag", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "RATE W MAG", "rateWMag", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "A-V DELAY WO MAG (MSEC)", "aVDelayWoMagMsec", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "A-V DELAY W MAG (MSEC)", "aVDelayWMagMsec", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "BATTERY VOLTAGE", "batteryVoltage", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RESISTANCE", "resistance", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BASIC RHYTHM", "basicRhythm", "POINTER", "0", "9", "698.9", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PERCENT OF PACED BEATS", "percentOfPacedBeats", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "REPROGRAMMED RATE", "reprogrammedRate", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "REPROG. UPPER RATE LIMIT", "reprogUpperRateLimit", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "REPROGRAMMED A-V DELAY (MSECS)", "reprogrammedAVDelayMsecs", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "REPROGRAMMED HYSTERESIS", "reprogrammedHysteresis", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "REPROGRAMMED PACING MODE", "reprogrammedPacingMode", "SET_OF_CODES", "0", "19", "", List.of("1:AAI", "2:VVI", "3:DDD", "4:DVI", "5:AAT", "6:VVT", "7:VAT", "8:VDD", "9:AOO", "10:VOO", "11:DOO", "12:OTHER"), false));
    list.add(new FileManDD.FieldSpec("55", "REASON FOR REPROGRAMMING", "reasonForReprogramming", "POINTER", "0", "20", "695.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "PULSE WIDTH (ATRIAL-MSEC)", "pulseWidthAtrialMsec", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "MEASURED A-LEAD AMPLITUDE (MV)", "measuredALeadAmplitudeMv", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "RATIO (T/L) (ATRIAL)", "ratioTLAtrial", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "THRESHOLD WIDTH (ATRIAL)", "thresholdWidthAtrial", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "THRESHOLD AMPLITUDE (ATRIAL)", "thresholdAmplitudeAtrial", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "CAPTURE (ATRIAL)", "captureAtrial", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO", "I:INTERMITTENT", "U:UNKNOWN", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("107", "SENSE (ATRIAL)", "senseAtrial", "SET_OF_CODES", "1", "7", "", List.of("Y:YES", "N:NO", "I:INTERMITTENT", "U:UNKNOWN", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("121", "REPR.PULSE WIDTH (ATRIAL-MSEC)", "reprPulseWidthAtrialMsec", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "REPROG. A-AMPLITUDE (VOLTS)", "reprogAAmplitudeVolts", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "REPR.SENSITIVITY(ATRIAL-VOLTS)", "reprSensitivityAtrialVolts", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "REPR.ATRIAL REFRACTORY PERIOD", "reprAtrialRefractoryPeriod", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "PULSE WIDTH (VENTRICLE-MSEC)", "pulseWidthVentricleMsec", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "MEASURED V-LEAD AMPLITUDE (MV)", "measuredVLeadAmplitudeMv", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "RATIO (T/L) (VENTRICLE)", "ratioTLVentricle", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "THRESHOLD WIDTH (VENTRICLE)", "thresholdWidthVentricle", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "THRESHOLD AMPLITUDE (VENT.)", "thresholdAmplitudeVent", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "CAPTURE (VENTRICULAR)", "captureVentricular", "SET_OF_CODES", "2", "6", "", List.of("Y:YES", "N:NO", "I:INTERMITTENT", "UNK:UNKNOWN", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("207", "SENSE (VENTRICULAR)", "senseVentricular", "SET_OF_CODES", "2", "7", "", List.of("Y:YES", "N:NO", "I:INTERMITTENT", "UNK:UNKNOWN", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("221", "REPR.PULSE WIDTH (VENT-MSEC)", "reprPulseWidthVentMsec", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "REPROGR. V-AMPLITUDE (VOLTS)", "reprogrVAmplitudeVolts", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "REPR.SENSITIVITY (VENTR.-MV)", "reprSensitivityVentrMv", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "REPR. VENT. REFRACTORY PERIOD", "reprVentRefractoryPeriod", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "ATTENDING PHYSICIAN", "attendingPhysician", "POINTER", "3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "FELLOW", "fellow", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("491", "FOLLOWUP COMMENT", "followupComment", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("492", "FAST OR SLOW CHECK", "fastOrSlowCheck", "SET_OF_CODES", "4", "1", "", List.of("F:FAST CHECK", "S:SLOW CHECK"), false));
    list.add(new FileManDD.FieldSpec("493", "NEXT FOLLOW-UP DATE", "nextFollowUpDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "COMMENTS", "comments", "WORD_PROCESSING", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("A:ABNORMAL", "B:BORDERLINE", "N:NORMAL"), true));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_698_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(55);
    addFields_698_3_0(list);
    return new FileManDD.FileSchema("698.3", "PACEMAKER SURVEILLANCE", "^MCAR(698.3,", List.copyOf(list));
  }

  private static void addFields_699_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPOINTMENT DATE/TIME", "appointmentDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE", "procedure", "POINTER", "0", "12", "697.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INDICATION FOR PROCEDURE", "indicationForProcedure", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "INDICATED THERAPY", "indicatedTherapy", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "SIGNS AND SYMPTOMS", "signsAndSymptoms", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "LOCATION OF PAIN", "locationOfPain", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.4", "ABNORMAL BOWEL CONSISTENCY", "abnormalBowelConsistency", "SET_OF_CODES", "0", "3", "", List.of("1:ALTERNATING", "2:BLOODY", "3:FORMED", "4:HARD", "5:SOFT", "6:WATERY"), false));
    list.add(new FileManDD.FieldSpec("2.45", "ABNORMAL BOWEL DURATION", "abnormalBowelDuration", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.46", "ABNORMAL BOWEL FREQUENCY", "abnormalBowelFrequency", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "DISEASE FOLLOWUP", "diseaseFollowup", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "FOLLOWUP DEVICE OR THERAPY", "followupDeviceOrTherapy", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.7", "SURVEILLANCE", "surveillance", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.8", "PROTOCOL", "protocol", "STRING", "31", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.85", "EGD SIMPLE PRIMARY EXAM", "egdSimplePrimaryExam", "STRING", "31", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.86", "LAB OR XRAY", "labOrXray", "STRING", "31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.87", "OCCULT BLOOD", "occultBlood", "STRING", "32", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.88", "SPECIMEN COLLECTION", "specimenCollection", "STRING", "32", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INDICATION COMMENT", "indicationComment", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTRUMENT", "instrument", "MULTIPLE", "34", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MEDICATION USED", "medicationUsed", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ENDOSCOPIST", "endoscopist", "POINTER", "0", "8", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SECOND ENDOSCOPIST", "secondEndoscopist", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "WHERE PERFORMED", "wherePerformed", "POINTER", "0", "10", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "WARD/CLINIC", "wardClinic", "POINTER", "0", "11", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "TIME STARTED", "timeStarted", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TIME COMPLETED", "timeCompleted", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "URGENCY OF PROCEDURE", "urgencyOfProcedure", "SET_OF_CODES", "9", "3", "", List.of("1:ELECTIVE", "2:URGENT", "3:EMERGENCY"), false));
    list.add(new FileManDD.FieldSpec("13", "PNEUMOPERITONEUM GAS", "pneumoperitoneumGas", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PREPARATION DIET", "preparationDiet", "SET_OF_CODES", "15", "1", "", List.of("1:NO CHANGE", "2:CLEAR LIQUIDS", "3:SUPPLEMENTS", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec("15", "DIET COMMENT", "dietComment", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "BOWEL PREPARATION", "bowelPreparation", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ENEMAS", "enemas", "SET_OF_CODES", "15", "3", "", List.of("1:WATER", "2:PHOSPHASODA", "3:OTHER"), false));
    list.add(new FileManDD.FieldSpec("22", "COMMON BILE DUCT SIZE (mm)", "commonBileDuctSizeMm", "NUMBER", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PANCREATIC DUCT SIZE (mm)", "pancreaticDuctSizeMm", "NUMBER", "15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "DEPTH OF INSERTION", "depthOfInsertion", "POINTER", "15", "6", "697", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "RESULTS", "results", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "POST-PROC INSTRUMENT CLEANSING", "postProcInstrumentCleansing", "SET_OF_CODES", "15", "10", "", List.of("1:WASH", "2:IMMERSION", "3:GAS", "4:UNKNOWN", "5:OTHER"), false));
    list.add(new FileManDD.FieldSpec("30", "COMPLICATIONS", "complications", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "NON-ENDOSCOPIC PROCEDURE", "nonEndoscopicProcedure", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "CONSULTATION TYPE", "consultationType", "POINTER", "15", "11", "699.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUBJECTIVE", "subjective", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OBJECTIVE", "objective", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ASSESSMENT", "assessment", "WORD_PROCESSING", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PLANNED", "planned", "WORD_PROCESSING", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35.9", "DISC ID", "discId", "STRING", "15", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "VIDEO FRAME NUMBER", "videoFrameNumber", "MULTIPLE", "24", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36.5", "VIDEO/AUDIO FILE NAME", "videoAudioFileName", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "*RESERVED", "reserved", "STRING", "19", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "DIAGNOSIS/DIAGNOSIS SUPPLEMENT", "diagnosisDiagnosisSupplement", "WORD_PROCESSING", "33", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "REVISED DIAGNOSIS", "revisedDiagnosis", "STRING", "19", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "DISPOSITION", "disposition", "MULTIPLE", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PRESCRIPTION GIVEN", "prescriptionGiven", "MULTIPLE", "26", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "SECONDARY DIAGNOSIS", "secondaryDiagnosis", "MULTIPLE", "27", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "LOCATION EVALUATED", "locationEvaluated", "MULTIPLE", "30", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FELLOW", "fellow", "POINTER", "200", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "SECOND FELLOW", "secondFellow", "POINTER", "29", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "I:INCOMPLETE EXAMINATION"), true));
    list.add(new FileManDD.FieldSpec("203", "INSTRUCTIONS TO PATIENT", "instructionsToPatient", "WORD_PROCESSING", "203", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "PRIMARY DIAGNOSIS", "primaryDiagnosis", "POINTER", "204", "1", "697.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("204.5", "PRIMARY DIAGNOSIS ANATOMY", "primaryDiagnosisAnatomy", "POINTER", "204", "2", "697", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "PRIMARY DIAGNOSIS IMPRESSION", "primaryDiagnosisImpression", "STRING", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "COUGH", "cough", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "PNEUMONIA", "pneumonia", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "OTHER FOLLOWUP DEVICE/THERAPY", "otherFollowupDeviceTherapy", "STRING", "12", "1", "", List.of(), false));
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
  }

  private static void addFields_699_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARKED FOR DELETION", "markedForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARKED FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "RECORD CREATED", "recordCreated", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(88);
    addFields_699_0(list);
    addFields_699_1(list);
    return new FileManDD.FileSchema("699", "ENDOSCOPY/CONSULT", "^MCAR(699,", List.copyOf(list));
  }

  private static void addFields_699_48_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PACKAGE USE", "medicalPackageUse", "SET_OF_CODES", "0", "2", "", List.of("G:GI", "P:PULMONARY"), false));
  }

  private static FileManDD.FileSchema buildSchema_699_48() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_48_0(list);
    return new FileManDD.FileSchema("699.48", "INSTRUMENT", "^MCAR(699.48,", List.copyOf(list));
  }

  private static void addFields_699_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "SUBSPECIALTY", "subspecialty", "POINTER", "0", "6", "697.2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "PROCEDURE", "procedure", "POINTER", "0", "8", "697.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INDICATION", "indication", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PROBLEM ORIENTED CONSULT?", "problemOrientedConsult", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("2.01", "OUTPUT-FORMATTED POC", "outputFormattedPoc", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INDICATION COMMENT", "indicationComment", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MEDICATIONS", "medications", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROVIDER/PHYSICIAN", "providerPhysician", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TECHNIQUE", "technique", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COMPLICATIONS", "complications", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "CONSULTATION TYPE", "consultationType", "POINTER", "0", "5", "699.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SUBJECTIVE", "subjective", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OBJECTIVE", "objective", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "ASSESSMENT/FINDINGS", "assessmentFindings", "WORD_PROCESSING", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "PLAN", "plan", "WORD_PROCESSING", "35", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("A:ABNORMAL", "N:NORMAL", "I:INCOMPLETE EXAMINATION"), true));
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
    list.add(new FileManDD.FieldSpec("1506", "RELEASE CODE", "releaseCode", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASE ON-LINE VERIFIED", "ROV:RELEASE OFF-LINE VERIFIED", "RNV:RELEASE NOT VERIFIED", "S:SUPERSEDED", "SRV:SUPERSEDING RELEASE ON-LINE VERIFIED", "SROV:SUPERSEDING RELEASE OFF-LINE VERIFIED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETATION", "markForDeletation", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "DATE_FM", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_699_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(41);
    addFields_699_5_0(list);
    return new FileManDD.FileSchema("699.5", "GENERALIZED PROCEDURE/CONSULT", "^MCAR(699.5,", List.copyOf(list));
  }

  private static void addFields_699_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("J:JEJUNOSTOMY TUBE", "G:GASTROSTOMY TUBE", "SP:SPHINCTEROTOME", "ST:STENT"), false));
  }

  private static FileManDD.FileSchema buildSchema_699_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_699_7_0(list);
    return new FileManDD.FileSchema("699.7", "ENDOSCOPIC DEVICE", "^MCAR(699.7,", List.copyOf(list));
  }

  private static void addFields_700_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "A:ABNORMAL", "B:BORDERLINE", "T:TECHNICALLY UNSATISFACTORY"), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HEIGHT (CM)", "heightCm", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HEIGHT (INCHES.TENTHS)", "heightInchesTenths", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WEIGHT (POUNDS.TENTHS)", "weightPoundsTenths", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WEIGHT (KG)", "weightKg", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BAROMETRIC PRESSURE", "barometricPressure", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "ROOM TEMPERATURE (CENTIGRADE)", "roomTemperatureCentigrade", "NUMBER", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SMOKER", "smoker", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("8", "CURRENT BRONCHODILATOR", "currentBronchodilator", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "WARD/CLINIC", "wardClinic", "POINTER", "0", "10", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REFERRING PHYSICIAN", "referringPhysician", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CONSULT DX", "consultDx", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "VOLUME STUDY", "volumeStudy", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "FLOWS STUDY", "flowsStudy", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DLCO-SB", "dlcoSb", "NUMBER", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BLOOD GAS", "bloodGas", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "INTERPRETATION BY", "interpretationBy", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "COMP. GEN. VOLUME INTERP.", "compGenVolumeInterp", "MULTIPLE", "8", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.5", "VOLUME INTERPRETATION", "volumeInterpretation", "WORD_PROCESSING", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "COMP. GEN. FLOWS INTERP.", "compGenFlowsInterp", "MULTIPLE", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23.5", "FLOWS INTERPRETATION", "flowsInterpretation", "WORD_PROCESSING", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "COMP. FLOW VOL. LOOP INTERP.", "compFlowVolLoopInterp", "MULTIPLE", "10", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24.5", "FLOW VOLUME LOOP INTERP.", "flowVolumeLoopInterp", "WORD_PROCESSING", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "COMP. GEN. DIFFUSION INTERP.", "compGenDiffusionInterp", "MULTIPLE", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.5", "DIFFUSION INTERPRETATION", "diffusionInterpretation", "WORD_PROCESSING", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "COMP. GEN. ABG INTERP.", "compGenAbgInterp", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PREDICTED VALUE FORMULAS USED", "predictedValueFormulasUsed", "POINTER", "PV", "1", "700.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("29", "IMPRESSION", "impression", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COMMENTS AND RECOMMENDATIONS", "commentsAndRecommendations", "WORD_PROCESSING", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "REVIEWED BY", "reviewedBy", "POINTER", "17", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SPECIAL STUDY", "specialStudy", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "COMP. GENERATED INTERPRETATION", "compGeneratedInterpretation", "MULTIPLE", "24", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33.5", "FREE TEXT INTERPRETATION", "freeTextInterpretation", "WORD_PROCESSING", "25", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "TECHNICIAN", "technician", "POINTER", "0", "13", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("35", "FLOW STUDY MACHINE", "flowStudyMachine", "SET_OF_CODES", "17", "2", "", List.of("F:FLOW TURBINE", "P:PNEUMOTACH", "A:ANEMOMETER", "DS:DRY WATER SEAL", "WS:WATER SEAL", "W:WEDGE"), false));
    list.add(new FileManDD.FieldSpec("37", "DIFFUSING CAPACITY METHOD", "diffusingCapacityMethod", "SET_OF_CODES", "17", "4", "", List.of("1:SINGLE BREATH", "2:STEADY STATE"), false));
    list.add(new FileManDD.FieldSpec("38", "USE RACE CORRECTIONS", "useRaceCorrections", "SET_OF_CODES", "17", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38.5", "RACE CORRECTIONS FOR RACE TYPE", "raceCorrectionsForRaceType", "SET_OF_CODES", "17", "7", "", List.of("B:BLACK", "A:ASIAN"), false));
    list.add(new FileManDD.FieldSpec("39", "PATIENT EFFORT", "patientEffort", "SET_OF_CODES", "17", "6", "", List.of("E:EXCELLENT", "G:GOOD", "P:POOR"), false));
    list.add(new FileManDD.FieldSpec("40", "RELEASE REPORT", "releaseReport", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "OTHER REASON FOR STOPPING", "otherReasonForStopping", "WORD_PROCESSING", "19", "0", "", List.of(), false));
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
    list.add(new FileManDD.FieldSpec("1506", "RELEASE STATUS", "releaseStatus", "SET_OF_CODES", "ES", "7", "", List.of("D:DRAFT", "PD:PROBLEM DRAFT", "RV:RELEASED ON-LINE VERIFIED", "ROV:RELEASED OFF-LINE VERIFIED", "RNV:RELEASED NOT VERIFIED", "S:SUPERSEDED", "SRV:RELEASED ON-LINE VERIFIED OF SUPERSEDED", "SROV:RELEASED OFF-LINE VERIFIED OF SUPERSEDED"), false));
    list.add(new FileManDD.FieldSpec("1507", "DATE OF RELEASED", "dateOfReleased", "DATE_FM", "ES", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1508", "DATE OF VERIFIED", "dateOfVerified", "DATE_FM", "ES", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1509", "SUPERSEDED", "superseded", "NUMBER", "ES", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1510", "SUPERSEDED BY", "supersededBy", "NUMBER", "ES", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1511", "MARK FOR DELETION", "markForDeletion", "SET_OF_CODES", "ES", "12", "", List.of("1:MARK FOR DELETION"), false));
    list.add(new FileManDD.FieldSpec("1512", "DELETER DUZ", "deleterDuz", "POINTER", "ES", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1513", "SUPERSEDED DATE", "supersededDate", "STRING", "ES", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1515", "SUPERSEDED NUMBER", "supersededNumber", "NUMBER", "ES", "16", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_700() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(65);
    addFields_700_0(list);
    return new FileManDD.FileSchema("700", "PULMONARY FUNCTION TESTS", "^MCAR(700,", List.copyOf(list));
  }

  private static void addFields_700_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PFT FORMULA", "pftFormula", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REFERENCE", "reference", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SEX TYPE", "sexType", "SET_OF_CODES", "0", "4", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("3.5", "RACE TYPE", "raceType", "SET_OF_CODES", "0", "11", "", List.of("B:BLACK", "O:ORIENTAL"), false));
    list.add(new FileManDD.FieldSpec("4", "CI", "ci", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SEE", "see", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "METHOD", "method", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEMOGRAPHICS", "demographics", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SMOKERS INCLUDED", "smokersIncluded", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "ALTITUDE", "altitude", "STRING", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_700_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_700_2_0(list);
    return new FileManDD.FileSchema("700.2", "PFT FORMULA", "^MCAR(700.2,", List.copyOf(list));
  }

  private static void addFields_700_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME OF TEST", "dateTimeOfTest", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "DATE/TIME INITIAL", "dateTimeInitial", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "DATE/TIME LATEST", "dateTimeLatest", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "INSTRUMENT NAME", "instrumentName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SSN", "ssn", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NAME", "name", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REASON FOR FAILURE", "reasonForFailure", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ATTEMPTS", "attempts", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ERR", "err", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE", "type", "STRING", "0", "10", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_700_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_700_5_0(list);
    return new FileManDD.FileSchema("700.5", "MEDICINE AUTO INSTRUMENT INTERFACE SUMMARY", "^MCAR(700.5,", List.copyOf(list));
  }

  private static void addFields_701_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MEDICAL PATIENT", "medicalPatient", "POINTER", "0", "2", "690", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BLURRED VISION", "blurredVision", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "DIZZINESS", "dizziness", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "DRY EYES", "dryEyes", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "DRY MOUTH", "dryMouth", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "FEVER", "fever", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "HEADACHE", "headache", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "HEARING DIFFICULTIES", "hearingDifficulties", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "INCREASED SWEATING", "increasedSweating", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9.1", "NIGHT SWEATS", "nightSweats", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "LOSS,CHANGE IN TASTE", "lossChangeInTaste", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "LOSS OF HAIR", "lossOfHair", "SET_OF_CODES", "0", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "MOUTH SORES", "mouthSores", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "RED,IRRITATED EYES", "redIrritatedEyes", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "RINGING IN EARS", "ringingInEars", "SET_OF_CODES", "0", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "SORE THROAT", "soreThroat", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "CHEST PAIN/TAKING DEEP BREATH", "chestPainTakingDeepBreath", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "SHORTNESS OF BREATH", "shortnessOfBreath", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "WHEEZING(ASTHMA)", "wheezingAsthma", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19", "BLK/TARRY STOOL(NOT FROM IRON)", "blkTarryStoolNotFromIron", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("19.1", "LIVER PROBLEMS", "liverProblems", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "CONSTIPATION", "constipation", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "DIARRHEA(FREQUENT,WATERY)", "diarrheaFrequentWatery", "SET_OF_CODES", "0", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "DIFFICULTY SWALLOWING", "difficultySwallowing", "SET_OF_CODES", "0", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "GAS(FLATULENCE)", "gasFlatulence", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "HEARTBURN,INDIGESTION,BELCHING", "heartburnIndigestionBelching", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "JAUNDICE", "jaundice", "SET_OF_CODES", "0", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "LOOSE/FREQUENT BOWEL(MILD)", "looseFrequentBowelMild", "SET_OF_CODES", "0", "27", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "LOSS OF APPETITE", "lossOfAppetite", "SET_OF_CODES", "0", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "PAIN/CRAMPS LOWER ABDOMEN", "painCrampsLowerAbdomen", "SET_OF_CODES", "0", "29", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "PAIN/DISCOMFORT UPPER ABDOMEN", "painDiscomfortUpperAbdomen", "SET_OF_CODES", "0", "30", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "VOMITING", "vomiting", "SET_OF_CODES", "0", "31", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "BLOOD IN URINE", "bloodInUrine", "SET_OF_CODES", "0", "32", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31.1", "URINE PROTEIN", "urineProtein", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("31.5", "KIDNEY PROBLEMS", "kidneyProblems", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.8", "OTHER", "other", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "BURNING ON URINATION", "burningOnUrination", "SET_OF_CODES", "0", "33", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "PREGNANT", "pregnant", "SET_OF_CODES", "0", "34", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "IRREGULAR PERIODS", "irregularPeriods", "SET_OF_CODES", "0", "35", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "STIFF IN THE MORNING HOW LONG", "stiffInTheMorningHowLong", "NUMBER", "0", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "JOINT PAIN", "jointPain", "SET_OF_CODES", "0", "37", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("37", "JOINT SWELLING", "jointSwelling", "SET_OF_CODES", "0", "38", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "LOW BACK PAIN", "lowBackPain", "SET_OF_CODES", "0", "39", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "MUSCLE PAIN", "musclePain", "SET_OF_CODES", "0", "40", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "NECK PAIN", "neckPain", "SET_OF_CODES", "0", "41", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "NIGHT PAIN", "nightPain", "SET_OF_CODES", "0", "42", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "NUMBNESS OR TINGLING", "numbnessOrTingling", "SET_OF_CODES", "0", "43", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("43", "SWELLING OF LEGS", "swellingOfLegs", "SET_OF_CODES", "0", "44", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "WEAKNESS OF MUSCLES", "weaknessOfMuscles", "SET_OF_CODES", "0", "45", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "DEPRESSION", "depression", "SET_OF_CODES", "0", "46", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "INSOMNIA", "insomnia", "SET_OF_CODES", "0", "47", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("47", "NERVOUSNESS", "nervousness", "SET_OF_CODES", "0", "48", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("48", "SEIZURES OR CONVULSION", "seizuresOrConvulsion", "SET_OF_CODES", "0", "49", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("49", "TIREDNESS", "tiredness", "SET_OF_CODES", "0", "50", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "TROUBLE REMEMBERING/THINKING", "troubleRememberingThinking", "SET_OF_CODES", "0", "51", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("51", "EASY BRUISING", "easyBruising", "SET_OF_CODES", "0", "52", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "FACIAL SKIN TIGHTENING", "facialSkinTightening", "SET_OF_CODES", "0", "53", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("53", "HIVES OR WELTS", "hivesOrWelts", "SET_OF_CODES", "0", "54", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "ITCHING", "itching", "SET_OF_CODES", "0", "55", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("55", "RASH", "rash", "SET_OF_CODES", "0", "56", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("56", "RASH OVER CHEEKS", "rashOverCheeks", "SET_OF_CODES", "0", "57", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "SKIN COLOR CHANGE IN FINGER", "skinColorChangeInFinger", "SET_OF_CODES", "0", "58", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("58", "SUN SENSITIVITY", "sunSensitivity", "SET_OF_CODES", "0", "59", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("59", "DISCHARGE FROM PENIS", "dischargeFromPenis", "SET_OF_CODES", "0", "60", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "IMPOTENCE", "impotence", "SET_OF_CODES", "0", "61", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "RASH/ULCERS ON PENIS", "rashUlcersOnPenis", "SET_OF_CODES", "0", "62", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("62", "HEIGHT", "height", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "WEIGHT", "weight", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "SYSTOLIC PRESSURE", "systolicPressure", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DIASTOLIC PRESSURE", "diastolicPressure", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PULSE", "pulse", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "UVEITIS", "uveitis", "SET_OF_CODES", "2", "6", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("67.5", "UVEITIS/IRITIS", "uveitisIritis", "SET_OF_CODES", "1", "5", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("67.7", "CONJUNCTIVITIS/EPISCLERITIS", "conjunctivitisEpiscleritis", "SET_OF_CODES", "1", "6", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("68", "CATARACT", "cataract", "SET_OF_CODES", "2", "7", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("69", "IRITIS", "iritis", "SET_OF_CODES", "2", "8", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("70", "ORAL ULCERS", "oralUlcers", "SET_OF_CODES", "2", "9", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("71", "RALES", "rales", "SET_OF_CODES", "2", "10", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
  }

  private static void addFields_701_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("72", "PLEURAL RUB/CLINICAL PLEURISY", "pleuralRubClinicalPleurisy", "SET_OF_CODES", "2", "11", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("73", "PLEURAL EFFUSION", "pleuralEffusion", "SET_OF_CODES", "2", "12", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("74", "PERICARDIAL RUB/PERICARDITIS", "pericardialRubPericarditis", "SET_OF_CODES", "2", "13", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("75", "SYSTOLIC MURMUR", "systolicMurmur", "SET_OF_CODES", "2", "14", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("76", "DIASTOLIC MURMUR", "diastolicMurmur", "SET_OF_CODES", "2", "15", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("77", "LYMPH NODE ENLARGEMENT", "lymphNodeEnlargement", "SET_OF_CODES", "2", "16", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("78", "MUSCLE TENDERNESS", "muscleTenderness", "SET_OF_CODES", "2", "17", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("79", "MUSCLE WEAKNESS-DISTAL", "muscleWeaknessDistal", "SET_OF_CODES", "2", "18", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("80", "HEPATOMEGALY", "hepatomegaly", "SET_OF_CODES", "2", "19", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("81", "SPLENOMEGALY", "splenomegaly", "SET_OF_CODES", "2", "20", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("82", "MUSCLE WEAKNESS-PROXIMAL", "muscleWeaknessProximal", "SET_OF_CODES", "2", "21", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("83", "MUSCLE ATROPHY", "muscleAtrophy", "SET_OF_CODES", "2", "22", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("84", "PSYCHOSIS", "psychosis", "SET_OF_CODES", "2", "23", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("85", "ORGANIC BRAIN SYNDROME", "organicBrainSyndrome", "SET_OF_CODES", "2", "24", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("86", "MOTOR NEUROPATHY", "motorNeuropathy", "SET_OF_CODES", "2", "25", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("87", "SENSORY NEUROPATHY", "sensoryNeuropathy", "SET_OF_CODES", "2", "26", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("88", "HELIOTROPE EYELIDS", "heliotropeEyelids", "SET_OF_CODES", "2", "27", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("89", "RASH-MALAR", "rashMalar", "SET_OF_CODES", "2", "28", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("89.1", "RASH-SLE,NON-MALAR", "rashSleNonMalar", "SET_OF_CODES", "1", "7", "", List.of("0:NORMAL", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("89.2", "RASH-OTHER", "rashOther", "SET_OF_CODES", "1", "8", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("90", "PSORIASIS", "psoriasis", "SET_OF_CODES", "2", "29", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("91", "RASH-DISCOID", "rashDiscoid", "SET_OF_CODES", "2", "30", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("92", "RASH-JRA", "rashJra", "SET_OF_CODES", "2", "31", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("93", "PALPABLE PURPURA", "palpablePurpura", "SET_OF_CODES", "2", "32", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("94", "SCLERODACTYLY", "sclerodactyly", "SET_OF_CODES", "2", "33", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("95", "SCLERODERMA-EXTREMITY", "sclerodermaExtremity", "SET_OF_CODES", "2", "34", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("96", "SCLERODERMA-GENERALIZED", "sclerodermaGeneralized", "SET_OF_CODES", "2", "35", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("97", "MORPHEA", "morphea", "SET_OF_CODES", "2", "36", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("98", "TELANGIECTASIS", "telangiectasis", "SET_OF_CODES", "2", "37", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("99", "CUTANEOUS VASCULTITIS", "cutaneousVascultitis", "SET_OF_CODES", "2", "38", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("100", "PERIUNGAL ERYTHEMA", "periungalErythema", "SET_OF_CODES", "2", "39", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("101", "KERATODERMIA BLENNORRHAGICA", "keratodermiaBlennorrhagica", "SET_OF_CODES", "2", "40", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("102", "KNUCKLE ERYTHEMA", "knuckleErythema", "SET_OF_CODES", "2", "41", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("103", "DIGITAL ULCERS", "digitalUlcers", "SET_OF_CODES", "2", "42", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("104", "NAIL PITTING", "nailPitting", "SET_OF_CODES", "2", "43", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("105", "SKIN ULCERS", "skinUlcers", "SET_OF_CODES", "2", "44", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("106", "ERYTHEMA NODOSUM", "erythemaNodosum", "SET_OF_CODES", "2", "45", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("107", "CURRENT MEDICATION", "currentMedication", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "PRESCRIBED MEDICATIONS", "prescribedMedications", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "SYMMETRICAL ARTHRITIS", "symmetricalArthritis", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("110", "DACTYLITIS", "dactylitis", "SET_OF_CODES", "5", "2", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("111", "TOPHI", "tophi", "SET_OF_CODES", "5", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("112", "SUB-CUTANEOUS NODULES", "subCutaneousNodules", "SET_OF_CODES", "5", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("112.5", "SUBCUTANEOUS CALCIFICATIONS", "subcutaneousCalcifications", "SET_OF_CODES", "1", "9", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("113", "SYNOVIAL (BAKER'S) CYST", "synovialBakerSCyst", "SET_OF_CODES", "5", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("114", "HEEL PAIN", "heelPain", "SET_OF_CODES", "5", "6", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("115", "TENOSYNOVITIS(TENDON RUBS)", "tenosynovitisTendonRubs", "SET_OF_CODES", "5", "7", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("116", "TEMPORAL ARTERY TENDERNESS", "temporalArteryTenderness", "SET_OF_CODES", "5", "8", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("117", "COSTOCHONDRITIS", "costochondritis", "SET_OF_CODES", "5", "9", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("118", "GRIP STRENGTH-LEFT", "gripStrengthLeft", "NUMBER", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "GRIP STRENGTH-RIGHT", "gripStrengthRight", "NUMBER", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "SCHOBER TEST (10 cm BASE)", "schoberTest10CmBase", "NUMBER", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "CHEST EXPANSION", "chestExpansion", "NUMBER", "5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "OCCIPUT-WALL", "occiputWall", "NUMBER", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "FINGER-TO-PALM CREASE-LEFT", "fingerToPalmCreaseLeft", "NUMBER", "5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "FINGER-TO-PALM CREASE-RIGHT", "fingerToPalmCreaseRight", "NUMBER", "5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "INTERINCISOR DISTANCE", "interincisorDistance", "NUMBER", "5", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "SCHIRMER TEST", "schirmerTest", "NUMBER", "5", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "WALK TIME (50 FEET)", "walkTime50Feet", "NUMBER", "5", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "FUNCTIONAL CLASS (ACR)", "functionalClassAcr", "SET_OF_CODES", "5", "20", "", List.of("1:NORMAL", "2:ADEQUATE", "3:LIMITED", "4:INCAPACITATED"), false));
    list.add(new FileManDD.FieldSpec("129", "DISEASE SEVERITY-PAT. ESTIMATE", "diseaseSeverityPatEstimate", "SET_OF_CODES", "5", "21", "", List.of("1:MB (MUCH BETTER)", "2:B (BETTER)", "3:S (SAME)", "4:W (WORSE)", "5:MW (MUCH WORSE)"), false));
    list.add(new FileManDD.FieldSpec("130", "FINGERS-DIP LEFT", "fingersDipLeft", "SET_OF_CODES", "5", "22", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("131", "FINGERS-DIP RIGHT", "fingersDipRight", "SET_OF_CODES", "5", "23", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("132", "FINGERS-PIP LEFT", "fingersPipLeft", "SET_OF_CODES", "5", "24", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("133", "FINGERS-PIP RIGHT", "fingersPipRight", "SET_OF_CODES", "5", "25", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("134", "MCPS LEFT", "mcpsLeft", "SET_OF_CODES", "5", "26", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("135", "MCPS RIGHT", "mcpsRight", "SET_OF_CODES", "5", "27", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("136", "1ST CARPOMETACARPAL L", "f136_1stCarpometacarpalL", "SET_OF_CODES", "5", "28", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("137", "1ST CARPOMETACARPAL R", "f137_1stCarpometacarpalR", "SET_OF_CODES", "5", "29", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("138", "WRIST LEFT", "wristLeft", "SET_OF_CODES", "5", "30", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("139", "WRIST RIGHT", "wristRight", "SET_OF_CODES", "5", "31", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("140", "ELBOW LEFT", "elbowLeft", "SET_OF_CODES", "5", "32", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("141", "ELBOW RIGHT", "elbowRight", "SET_OF_CODES", "5", "33", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("142", "SHOULDER LEFT", "shoulderLeft", "SET_OF_CODES", "5", "34", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("143", "SHOULDER RIGHT", "shoulderRight", "SET_OF_CODES", "5", "35", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("144", "STERNOCLAVICULAR LEFT", "sternoclavicularLeft", "SET_OF_CODES", "5", "36", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("145", "STERNOCLAVICULAR RIGHT", "sternoclavicularRight", "SET_OF_CODES", "5", "37", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("146", "TMJ LEFT", "tmjLeft", "SET_OF_CODES", "5", "38", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("147", "TMJ RIGHT", "tmjRight", "SET_OF_CODES", "5", "39", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("148", "HIP LEFT", "hipLeft", "SET_OF_CODES", "5", "40", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
  }

  private static void addFields_701_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("149", "HIP RIGHT", "hipRight", "SET_OF_CODES", "5", "41", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("150", "KNEE LEFT", "kneeLeft", "SET_OF_CODES", "5", "42", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("151", "KNEE RIGHT", "kneeRight", "SET_OF_CODES", "5", "43", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("152", "ANKLE LEFT", "ankleLeft", "SET_OF_CODES", "5", "44", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("153", "ANKLE RIGHT", "ankleRight", "SET_OF_CODES", "5", "45", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("154", "MTP LEFT", "mtpLeft", "SET_OF_CODES", "5", "46", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("155", "MTP RIGHT", "mtpRight", "SET_OF_CODES", "5", "47", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("156", "TOES-PIP LEFT", "toesPipLeft", "SET_OF_CODES", "5", "48", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("157", "TOES-PIP RIGHT", "toesPipRight", "SET_OF_CODES", "5", "49", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("158", "CERVICAL SPINE", "cervicalSpine", "SET_OF_CODES", "5", "50", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("159", "LUMBAR SPINE", "lumbarSpine", "SET_OF_CODES", "5", "51", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("160", "COSTOCHONDRAL-LEFT", "costochondralLeft", "SET_OF_CODES", "1", "11", "", List.of("0:NORMAL", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("161", "COSTOCHONDRAL-RIGHT", "costochondralRight", "SET_OF_CODES", "1", "12", "", List.of("0:NORMAL", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("162", "SACROILIAC-LEFT", "sacroiliacLeft", "SET_OF_CODES", "1", "13", "", List.of("0:NORMAL", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("163", "SACROILIAC-RIGHT", "sacroiliacRight", "SET_OF_CODES", "1", "14", "", List.of("0:NORMAL", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("164", "THORACIC SPINE", "thoracicSpine", "SET_OF_CODES", "1", "15", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE"), false));
    list.add(new FileManDD.FieldSpec("201", "MEDICATION", "medication", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("295", "BP-SYSTOLIC", "bpSystolic", "NUMBER", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("296", "BP-DIASTOLIC", "bpDiastolic", "NUMBER", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("297", "DISEASE ACTIVITY COMPOSITE", "diseaseActivityComposite", "NUMBER", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("298", "DISEASE SEVERITY-PT. ESTIMATE", "diseaseSeverityPtEstimate", "NUMBER", "8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("299", "DISEASE SEVERITY-MD ESTIMATE", "diseaseSeverityMdEstimate", "NUMBER", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "PAINSCAL", "painscal", "NUMBER", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "DISABILITY INDEX", "disabilityIndex", "NUMBER", "8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "DRESSING AND GROOMING", "dressingAndGrooming", "NUMBER", "8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "ARISING", "arising", "NUMBER", "8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "EATING", "eating", "NUMBER", "8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "WALK", "walk", "NUMBER", "8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "HYGIENE", "hygiene", "NUMBER", "8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "REACH", "reach", "NUMBER", "8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "GRIP-ARA", "gripAra", "NUMBER", "8", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "ACTIVITIES", "activities", "NUMBER", "8", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "OCCUPATION", "occupation", "SET_OF_CODES", "8", "24", "", List.of("0:NONE", "1:PROFESSIONAL-TECH", "2:FARMERS", "3:MANAGERS", "4:CLERICAL", "5:SALES", "7:OPERATIVES", "8:SERVICE", "9:FARM LABORERS", "10:OTHER LABORERS"), false));
    list.add(new FileManDD.FieldSpec("313", "CHART TYPE", "chartType", "SET_OF_CODES", "8", "25", "", List.of("0:HAQ", "1:UNMARKED, RDC VI, OR R", "2:RDC VIII", "3:RDC IX", "4:RDC X", "5:RDC XI (1985)", "6:DEATH INFORMATION", "7:DISCHARGE SUMMARY"), false));
    list.add(new FileManDD.FieldSpec("314", "OBSERVER", "observer", "POINTER", "8", "26", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("315", "VISIT TYPE", "visitType", "SET_OF_CODES", "8", "27", "", List.of("0:CLINIC (PRIOR RDC X", "1:HOSPITAL", "2:PHONE", "3:MAIL", "4:INITIAL-COMP", "5:RETURN", "6:COMP PT ASSESSOR", "7:MAIL-OUTSIDE PHY RECO", "8:MAIL-OTHER", "9:TLI-RENAL VISIT"), false));
    list.add(new FileManDD.FieldSpec("316", "DEC NUMBER", "decNumber", "NUMBER", "8", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("317", "VISIT NUMBER", "visitNumber", "NUMBER", "8", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318", "LOST OR DEATH STATUS", "lostOrDeathStatus", "SET_OF_CODES", "9", "1", "", List.of("0:CLINIC ALIVE", "1:CLINIC LOST", "2:CLINIC DEAD"), false));
    list.add(new FileManDD.FieldSpec("319", "DEATH DATE", "deathDate", "DATE_FM", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("321", "AUTOPSY AVAILABLE", "autopsyAvailable", "SET_OF_CODES", "9", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("322", "CAUSE OF DEATH", "causeOfDeath", "SET_OF_CODES", "9", "5", "", List.of("1:NOT RHEUM DIS", "2:RHEUM DIS", "3:RHEUM DIS SURGERY", "4:RHEUM DIS DRUG TOXICITY"), false));
    list.add(new FileManDD.FieldSpec("326", "NOTIFIED BY", "notifiedBy", "SET_OF_CODES", "9", "6", "", List.of("1:PHONE", "2:LETTER", "3:OBITUARY", "4:OTHER"), false));
    list.add(new FileManDD.FieldSpec("327", "PERSON PROVIDING NOTIFICATION", "personProvidingNotification", "STRING", "9", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("328", "DEATH NOTIFIED DATE", "deathNotifiedDate", "DATE_FM", "9", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("329", "DISEASE SEVERITY-PHY. ESTIMATE", "diseaseSeverityPhyEstimate", "SET_OF_CODES", "5", "52", "", List.of("1:MB (MUCH BETTER)", "2:B (BETTER)", "3:S (SAME)", "4:W (WORSE)", "5:MW (MUCH WORSE)"), false));
    list.add(new FileManDD.FieldSpec("350", "LOW WHITE BLOOD COUNT", "lowWhiteBloodCount", "SET_OF_CODES", "10", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("351", "LOW PLATELETS", "lowPlatelets", "SET_OF_CODES", "10", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("352", "LOW RED BLOOD COUNT", "lowRedBloodCount", "SET_OF_CODES", "10", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("600", "PROCEDURE SUMMARY", "procedureSummary", "STRING", ".2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("601", "SUMMARY", "summary", "SET_OF_CODES", ".2", "1", "", List.of("N:NORMAL", "MI:MILD ABNL", "MO:MOD ABNL", "S:SEV ABNL"), true));
    list.add(new FileManDD.FieldSpec("602", "QUESTDATE", "questdate", "DATE_FM", "0", "63", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("603", "HAQADMIN", "haqadmin", "SET_OF_CODES", "0", "64", "", List.of("0:CLINIC INTERVIEW", "1:HOSPITAL INTERVIEW", "2:TELEPHONE", "3:MAIL"), false));
    list.add(new FileManDD.FieldSpec("604", "QUESTYPE", "questype", "SET_OF_CODES", "0", "65", "", List.of("1:EVERY YEAR", "2:EVERY 6 MONTHS"), false));
    list.add(new FileManDD.FieldSpec("605", "STUDY STATUS", "studyStatus", "SET_OF_CODES", "0", "66", "", List.of("0:ONGOING", "1:LOSS OF FUNDS", "2:DEAD", "3:WITHDRAWN FROM STUDY", "4:DX CHANGED", "5:NON-PART REFUSED", "6:NON-PART NO RESPONSE", "7:TEMP OUT OF STUDY", "8:STEY RE-ENTRY"), false));
    list.add(new FileManDD.FieldSpec("606", "DRUGSTY", "drugsty", "SET_OF_CODES", "0", "67", "", List.of("1:COHORT I", "2:COHORT II", "3:COHORT III", "4:COHORT IV", "5:COHORT V", "6:COHORT VI", "7:COHORT VII", "8:COHORT VIII"), false));
    list.add(new FileManDD.FieldSpec("607", "QUESTNUM", "questnum", "NUMBER", "0", "68", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("608", "PMSVIS", "pmsvis", "SET_OF_CODES", "0", "69", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("609", "RISE", "rise", "NUMBER", "0", "70", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("610", "NAUSEA", "nausea", "SET_OF_CODES", "0", "71", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("611", "HISTORY NARRATIVE", "historyNarrative", "WORD_PROCESSING", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("612", "END SESSION", "endSession", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("613", "LABORATORY INFO", "laboratoryInfo", "POINTER", "12", "2", "63", List.of(), false));
    list.add(new FileManDD.FieldSpec("614", "LAB CHEM", "labChem", "POINTER", "12", "3", "60", List.of(), false));
    list.add(new FileManDD.FieldSpec("615", "DIAGNOSIS", "diagnosis", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("700", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("701", "PRIMARY PROVIDER", "primaryProvider", "POINTER", "PROV", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "PCC POINTER", "pccPointer", "POINTER", "PCC", "1", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ORIFN", "orifn", "POINTER", "OR", "1", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "GMRCO", "gmrco", "POINTER", "OR", "2", "123", List.of(), false));
    list.add(new FileManDD.FieldSpec("1514", "CREATION DATE", "creationDate", "DATE_FM", "ES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_701() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(232);
    addFields_701_0(list);
    addFields_701_1(list);
    addFields_701_2(list);
    return new FileManDD.FileSchema("701", "RHEUMATOLOGY", "^MCAR(701,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(697.5) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String diagnosis,
      String integratorIcdCode,
      String specialDiagnosisType,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "697.5",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("3", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (diagnosis != null && !diagnosis.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, diagnosis);
      if (integratorIcdCode != null && !integratorIcdCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, integratorIcdCode);
      if (specialDiagnosisType != null && !specialDiagnosisType.isEmpty()) byNode.computeIfAbsent("3", k -> new LinkedHashMap<>()).put(1, specialDiagnosisType);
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
      return new State(id, "MC", 171, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mc-171-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mc-171-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mc-171-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MC171Entity(EventSourcedEntityContext context) {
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

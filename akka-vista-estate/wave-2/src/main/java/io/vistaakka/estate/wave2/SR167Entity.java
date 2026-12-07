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
 *   Prefix: SR | Name: SURGERY | ^DIC(9.4) IEN: 167 | Wave: 2
 *   Owned FileMan Files: 40 (40 with live ^DD schemas, 1165 total ^DD fields) | Primary File: #131.8 (^SRU()
 *   Mapped RPCs: 0 | MUMPS Routines: 527
 */
@Component(id = "vista-sr-167")
public class SR167Entity extends EventSourcedEntity<SR167Entity.State, SR167Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("130:^SRF(", "131:^SRP(", "131.01:^SRO(131.01,", "131.02:^SRO(131.02,", "131.04:^SRO(131.04,", "131.06:^SRO(131.06,", "131.25:^SRO(131.25,", "131.3:^SRO(131.3,", "131.4:^SRO(131.4,", "131.5:^SRO(131.5,", "131.6:^SRO(131.6,", "131.7:^SRS(", "131.8:^SRU(", "131.9:^SRO(131.9,", "132:^SRO(132,", "132.05:^SRO(132.05,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "131.8";
  public static final int DD_FILES_TYPED = 40;
  public static final int DD_FIELDS_TYPED = 1165;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("130", buildSchema_130());
    map.put("131", buildSchema_131());
    map.put("131.01", buildSchema_131_01());
    map.put("131.02", buildSchema_131_02());
    map.put("131.04", buildSchema_131_04());
    map.put("131.06", buildSchema_131_06());
    map.put("131.25", buildSchema_131_25());
    map.put("131.3", buildSchema_131_3());
    map.put("131.4", buildSchema_131_4());
    map.put("131.5", buildSchema_131_5());
    map.put("131.6", buildSchema_131_6());
    map.put("131.7", buildSchema_131_7());
    map.put("131.8", buildSchema_131_8());
    map.put("131.9", buildSchema_131_9());
    map.put("132", buildSchema_132());
    map.put("132.05", buildSchema_132_05());
    map.put("132.4", buildSchema_132_4());
    map.put("132.8", buildSchema_132_8());
    map.put("132.9", buildSchema_132_9());
    map.put("132.95", buildSchema_132_95());
    map.put("133", buildSchema_133());
    map.put("133.2", buildSchema_133_2());
    map.put("133.4", buildSchema_133_4());
    map.put("133.6", buildSchema_133_6());
    map.put("133.7", buildSchema_133_7());
    map.put("133.8", buildSchema_133_8());
    map.put("134", buildSchema_134());
    map.put("135", buildSchema_135());
    map.put("135.1", buildSchema_135_1());
    map.put("135.2", buildSchema_135_2());
    map.put("135.3", buildSchema_135_3());
    map.put("135.4", buildSchema_135_4());
    map.put("136", buildSchema_136());
    map.put("136.5", buildSchema_136_5());
    map.put("137", buildSchema_137());
    map.put("137.45", buildSchema_137_45());
    map.put("138", buildSchema_138());
    map.put("139.2", buildSchema_139_2());
    map.put("139.5", buildSchema_139_5());
    map.put("723", buildSchema_723());
    return Map.copyOf(map);
  }

  private static void addFields_130_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".011", "HOSPITAL ADMISSION STATUS", "hospitalAdmissionStatus", "SET_OF_CODES", "0", "12", "", List.of("I:INPATIENT", "O:OUTPATIENT", "1:SAME DAY", "2:ADMISSION", "3:HOSPITALIZED"), false));
    list.add(new FileManDD.FieldSpec(".013", "PLANNED ADMISSION STATUS", "plannedAdmissionStatus", "SET_OF_CODES", "0", "26", "", List.of("1:SAME DAY", "2:ADMITTED", "3:HOSPITALIZED"), false));
    list.add(new FileManDD.FieldSpec(".015", "VISIT", "visit", "POINTER", "0", "15", "9000010", List.of(), false));
    list.add(new FileManDD.FieldSpec(".0155", "CLASSIFICATION ENTERED (Y/N)", "classificationEnteredYN", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".016", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".017", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".018", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "0", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".019", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "0", "19", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".02", "OP ROOM PROCEDURE PERFORMED", "opRoomProcedurePerformed", "POINTER", "0", "2", "131.7", List.of(), false));
    list.add(new FileManDD.FieldSpec(".021", "ASSOCIATED CLINIC", "associatedClinic", "POINTER", "0", "21", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec(".022", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "0", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".023", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "0", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".024", "COMBAT VET", "combatVet", "SET_OF_CODES", "0", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".026", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "0", "25", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".03", "MAJOR/MINOR", "majorMinor", "SET_OF_CODES", "0", "3", "", List.of("J:MAJOR", "N:MINOR"), false));
    list.add(new FileManDD.FieldSpec(".035", "CASE SCHEDULE TYPE", "caseScheduleType", "SET_OF_CODES", "0", "10", "", List.of("EM:EMERGENCY", "EL:ELECTIVE", "A:ADD ON (NON-EMERGENT)", "S:STANDBY", "U:URGENT"), false));
    list.add(new FileManDD.FieldSpec(".037", "CASE SCHEDULE ORDER", "caseScheduleOrder", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SURGERY SPECIALTY", "surgerySpecialty", "POINTER", "0", "4", "137.45", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "PREOPERATIVE INFECTION", "preoperativeInfection", "SET_OF_CODES", "0", "5", "", List.of("C:CLEAN", "D:CONTAMINATED", "S:SPECIAL CONSIDERATIONS"), false));
    list.add(new FileManDD.FieldSpec(".07", "PREOP SKIN INTEG", "preopSkinInteg", "POINTER", "0", "7", "135.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "PREOP SKIN COLOR", "preopSkinColor", "SET_OF_CODES", "0", "8", "", List.of("A:ASHEN", "LBR:LIGHT BROWN", "DBR:DARK BROWN", "PI:PINK", "PA:PALE", "F:FLUSHED", "M:MOTTLED", "C:CYANOTIC", "I:ICTERIC"), false));
    list.add(new FileManDD.FieldSpec(".09", "DATE OF OPERATION", "dateOfOperation", "DATE_FM", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "TRANS TO OR BY", "transToOrBy", "POINTER", ".1", "1", "131.01", List.of(), false));
    list.add(new FileManDD.FieldSpec(".111", "OR CIRC SUPPORT", "orCircSupport", "MULTIPLE", "19", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".112", "OR SCRUB SUPPORT", "orScrubSupport", "MULTIPLE", "23", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "HAIR REMOVAL BY", "hairRemovalBy", "POINTER", ".1", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "RESTR & POSITION AIDS", "restrPositionAids", "MULTIPLE", "20", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "PRIMARY SURGEON", "primarySurgeon", "POINTER", ".1", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec(".15", "FIRST ASST", "firstAsst", "POINTER", ".1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "SECOND ASST", "secondAsst", "POINTER", ".1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".164", "ATTENDING SURGEON", "attendingSurgeon", "POINTER", ".1", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".165", "*ATTENDING CODE - NOT USED", "attendingCodeNotUsed", "SET_OF_CODES", ".1", "16", "", List.of("0:LEVEL 0. ATTENDING DOING THE OPERATION", "1:LEVEL 1. ATTENDING IN O.R. ASSISTING THE RESIDENT", "2:LEVEL 2. ATTENDING IN O.R., NOT SCRUBBED", "3:LEVEL 3. ATTENDING NOT PRESENT IN O.R. SUITE, IMMEDIATELY AVAILABLE"), false));
    list.add(new FileManDD.FieldSpec(".166", "ATTENDING/RES SUP CODE", "attendingResSupCode", "POINTER", ".1", "10", "132.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".167", "PERFUSIONIST", "perfusionist", "POINTER", ".1", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".168", "ASST PERFUSIONIST", "asstPerfusionist", "POINTER", ".1", "20", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".175", "SKIN PREP AGENTS", "skinPrepAgents", "POINTER", ".1", "7", "135.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".18", "SKIN PREPPED BY (1)", "skinPreppedBy1", "POINTER", ".1", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".19", "PREOP MOOD", "preopMood", "POINTER", ".1", "9", "135.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".195", "PREOP CONVERSE", "preopConverse", "SET_OF_CODES", ".1", "14", "", List.of("TC:TALKS CONSTANTLY", "IC:INITIATES CONVERSATION", "RQ:RESPONDS TO QUESTIONS", "NA:NOT ANSWER QUESTIONS", "A:APHASIC", "D:DYSPHASIC"), false));
    list.add(new FileManDD.FieldSpec(".196", "PREOP CONSCIOUS", "preopConscious", "POINTER", ".1", "15", "135.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".202", "NURSE PRESENT TIME", "nursePresentTime", "DATE_FM", ".2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".203", "TIME PAT IN HOLD AREA", "timePatInHoldArea", "DATE_FM", ".2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".204", "ANES AVAIL TIME", "anesAvailTime", "DATE_FM", ".2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".205", "TIME PAT IN OR", "timePatInOr", "DATE_FM", ".2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".206", "SURG PRESENT TIME", "surgPresentTime", "DATE_FM", ".2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".21", "ANES CARE START TIME", "anesCareStartTime", "DATE_FM", ".2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".213", "ANES CARE TIME BLOCK", "anesCareTimeBlock", "MULTIPLE", "50", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".214", "ANES CARE BILLABLE TIME FLAG", "anesCareBillableTimeFlag", "SET_OF_CODES", ".2", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".215", "INDUCTION COMPLETE", "inductionComplete", "DATE_FM", ".2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".218", "ANES CARE BILLABLE TIME", "anesCareBillableTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".22", "TIME OPERATION BEGAN", "timeOperationBegan", "DATE_FM", ".2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".23", "TIME OPERATION ENDS", "timeOperationEnds", "DATE_FM", ".2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".232", "TIME PAT OUT OR", "timePatOutOr", "DATE_FM", ".2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".234", "OR CLEAN START TIME", "orCleanStartTime", "DATE_FM", ".2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".236", "OR CLEAN END TIME", "orCleanEndTime", "DATE_FM", ".2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".24", "ANES CARE END TIME", "anesCareEndTime", "DATE_FM", ".2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".25", "BLOOD LOSS (ML)", "bloodLossMl", "NUMBER", ".2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".255", "TOTAL URINE OUTPUT (ML)", "totalUrineOutputMl", "NUMBER", ".2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".27", "REPLACEMENT FLUID TYPE", "replacementFluidType", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".28", "GENERAL COMMENTS", "generalComments", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".29", "NURSING CARE COMMENTS", "nursingCareComments", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".293", "MONITORS", "monitors", "MULTIPLE", "27", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".31", "PRINC ANESTHETIST", "princAnesthetist", "POINTER", ".3", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".32", "RELIEF ANESTHETIST", "reliefAnesthetist", "POINTER", ".3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".33", "ASST ANESTHETIST", "asstAnesthetist", "POINTER", ".3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".34", "ANESTHESIOLOGIST SUPVR", "anesthesiologistSupvr", "POINTER", ".3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".345", "ANES SUPERVISE CODE", "anesSuperviseCode", "POINTER", ".3", "6", "132.95", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3511", "ANES PERSONALLY PERFORMED", "anesPersonallyPerformed", "SET_OF_CODES", ".2", "19", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".3512", "NUM OF CONCURRENT ANES CASES", "numOfConcurrentAnesCases", "NUMBER", ".2", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3513", "ANES CONCURRENT CASES", "anesConcurrentCases", "MULTIPLE", "55", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".3514", "ANES MEDICALLY DIRECTED", "anesMedicallyDirected", "SET_OF_CODES", ".2", "22", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".3515", "ANES PHYSICIAN AVAILABLE", "anesPhysicianAvailable", "SET_OF_CODES", ".2", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".36", "MIN INTRAOP TEMPERATURE (C)", "minIntraopTemperatureC", "NUMBER", ".3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".37", "ANESTHESIA TECHNIQUE", "anesthesiaTechnique", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".375", "MEDICATIONS", "medications", "MULTIPLE", "22", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".39", "IRRIGATION", "irrigation", "MULTIPLE", "26", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".42", "OTHER PROCEDURES", "otherProcedures", "MULTIPLE", "13", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".43", "PLANNED POSTOP CARE", "plannedPostopCare", "POINTER", ".4", "3", "131.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".44", "OR SET-UP TIME", "orSetUpTime", "NUMBER", ".4", "4", "", List.of(), false));
  }

  private static void addFields_130_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".46", "OP DISPOSITION", "opDisposition", "POINTER", ".4", "6", "131.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".47", "PROSTHESIS INSTALLED", "prosthesisInstalled", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".48", "TIME TOURNIQUET APPLIED", "timeTourniquetApplied", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".52", "FINAL COUNTS VERIFY CORRECT", "finalCountsVerifyCorrect", "SET_OF_CODES", ".5", "1", "", List.of("Y:CORRECT", "N:INCORRECT", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".522", "VERIFIER", "verifier", "POINTER", ".5", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".523", "*INST CNT CORRECT", "instCntCorrect", "SET_OF_CODES", ".5", "10", "", List.of("Y:CORRECT", "N:INCORRECT", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".525", "INST CNT VERF BY", "instCntVerfBy", "POINTER", ".5", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".54", "*SURGERY POSITION", "surgeryPosition", "POINTER", ".5", "3", "132", List.of(), false));
    list.add(new FileManDD.FieldSpec(".55", "ELECTROGROUND POSITION", "electrogroundPosition", "POINTER", ".5", "4", "138", List.of(), false));
    list.add(new FileManDD.FieldSpec(".56", "FOLEY CATHETER SIZE", "foleyCatheterSize", "NUMBER", ".5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".57", "FOLEY CATHETER INSERTED BY", "foleyCatheterInsertedBy", "POINTER", ".5", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".61", "PREOP TEMPERATURE", "preopTemperature", "NUMBER", ".6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".615", "PREOP WEIGHT (Kg)", "preopWeightKg", "NUMBER", ".6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".62", "PREOPERATIVE HEART RATE", "preoperativeHeartRate", "NUMBER", ".6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".63", "PREOP BLOOD PRESSURE", "preopBloodPressure", "STRING", ".6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".64", "PREOP RESPIRATORY RATE", "preopRespiratoryRate", "NUMBER", ".6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".65", "FINAL ANESTHESIA TEMP (C)", "finalAnesthesiaTempC", "NUMBER", ".6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".66", "POSTOP PULSE", "postopPulse", "NUMBER", ".6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".67", "POSTOP BP", "postopBp", "STRING", ".6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".68", "POSTOP RESP", "postopResp", "NUMBER", ".6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".69", "TIME-OUT DOCUMENT COMPLETED BY", "timeOutDocumentCompletedBy", "POINTER", ".6", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".72", "OTHER PREOP DIAGNOSIS", "otherPreopDiagnosis", "MULTIPLE", "14", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".74", "OTHER POSTOP DIAGS", "otherPostopDiags", "MULTIPLE", "15", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".75", "ELECTROCAUTERY UNIT", "electrocauteryUnit", "STRING", ".7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".757", "THERMAL UNIT", "thermalUnit", "MULTIPLE", "21", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".76", "POSTOP SKIN INTEG", "postopSkinInteg", "POINTER", ".7", "6", "135.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".77", "POSTOP SKIN COLOR", "postopSkinColor", "SET_OF_CODES", ".7", "7", "", List.of("A:ASHEN", "LBR:LIGHT BROWN", "DBR:DEEP BROWN", "PI:PINK", "PA:PALE", "F:FLUSHED", "C:CYANOTIC", "I:ICTERIC"), false));
    list.add(new FileManDD.FieldSpec(".79", "PACU DISPOSITION", "pacuDisposition", "POINTER", ".7", "9", "131.6", List.of(), false));
    list.add(new FileManDD.FieldSpec(".81", "POSTOP MOOD", "postopMood", "POINTER", ".8", "1", "135.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".82", "POSTOP CONVERS", "postopConvers", "SET_OF_CODES", ".8", "2", "", List.of("TC:TALKS CONSTANTLY", "IC:INITIATES CONVERSATION", "RQ:RESPONDS TO QUESTIONS", "NA:NOT ANSWER QUESTIONS", "A:APHASIC", "D:DYSPHASIC"), false));
    list.add(new FileManDD.FieldSpec(".821", "POSTOP CONSCIOUS", "postopConscious", "POINTER", ".8", "10", "135.4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".84", "END PULSE", "endPulse", "NUMBER", ".8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".85", "END BP", "endBp", "STRING", ".8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".86", "END RESP", "endResp", "NUMBER", ".8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".875", "PACKING", "packing", "SET_OF_CODES", ".8", "11", "", List.of("V:VASOLINE", "I:IODOFORM", "P:PLAIN", "B:BETADINE", "D:DENTALPACKS", "O:OTHER", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec(".971", "PATIENT EDUCATION/ASSESSMENT", "patientEducationAssessment", "SET_OF_CODES", ".97", "1", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec(".972", "CONSENT SIG&WIT", "consentSigWit", "SET_OF_CODES", ".97", "2", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".973", "BATH & SHAMPOO", "bathShampoo", "SET_OF_CODES", ".97", "3", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".974", "REC&XRAY READY", "recXrayReady", "SET_OF_CODES", ".97", "4", "", List.of("Y:YES", "N:NO", "I:INCOMPLETE"), false));
    list.add(new FileManDD.FieldSpec(".975", "ENEMA(S) IF ORD", "enemaSIfOrd", "SET_OF_CODES", ".97", "5", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".976", "NPO AS ORD/CLIN MID", "npoAsOrdClinMid", "SET_OF_CODES", ".97", "6", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".977", "*CLERK CHN DAYS BEFORE", "clerkChnDaysBefore", "NUMBER", ".97", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".981", "*VERFIFY ID TAG SSN", "verfifyIdTagSsn", "SET_OF_CODES", ".98", "1", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9811", "CARE PLAN IN CHART", "carePlanInChart", "SET_OF_CODES", ".98", "10", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9812", "ADDRESS PLATE", "addressPlate", "SET_OF_CODES", ".98", "11", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9813", "PATIENT VOIDED", "patientVoided", "SET_OF_CODES", ".98", "12", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9814", "PREOP MED&RAIL UP", "preopMedRailUp", "SET_OF_CODES", ".98", "13", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9815", "*CLERK CHN DATE PROCEDURE", "clerkChnDateProcedure", "NUMBER", ".98", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".982", "PROSTHESIS REM", "prosthesisRem", "SET_OF_CODES", ".98", "2", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".983", "CIG, MATCH & VAL REM", "cigMatchValRem", "SET_OF_CODES", ".98", "3", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".984", "VALUABLES SECURED", "valuablesSecured", "SET_OF_CODES", ".98", "4", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".985", "ORAL HYGIENE", "oralHygiene", "SET_OF_CODES", ".98", "5", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".986", "FRESHLY SHAVED", "freshlyShaved", "SET_OF_CODES", ".98", "6", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".987", "CLEAN DRESSING", "cleanDressing", "SET_OF_CODES", ".98", "7", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".988", "CLEAN HOSP CLOTH", "cleanHospCloth", "SET_OF_CODES", ".98", "8", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".989", "LEVIN TUBE/CATH", "levinTubeCath", "SET_OF_CODES", ".98", "9", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".991", "U/A IN 48 HRS", "uAIn48Hrs", "SET_OF_CODES", ".99", "1", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".9911", "*CLERK CHN REC FOR MAJ SURG", "clerkChnRecForMajSurg", "NUMBER", ".99", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".992", "CBC IN 48 HRS", "cbcIn48Hrs", "SET_OF_CODES", ".99", "2", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".993", "BLOOD TYPE&XMATCH", "bloodTypeXmatch", "SET_OF_CODES", ".99", "3", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".994", "*BLEEDING & PTT TIME IN 48 HRS", "bleedingPttTimeIn48Hrs", "SET_OF_CODES", ".99", "4", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".995", "*BUN IN 7 DAYS", "bunIn7Days", "SET_OF_CODES", ".99", "5", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".996", "*BLOOD SUGAR IN 7 DAYS", "bloodSugarIn7Days", "SET_OF_CODES", ".99", "6", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".997", "*SEROLOGY REPORT", "serologyReport", "SET_OF_CODES", ".99", "7", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".998", "CHEST XRAY IN 7 DAYS", "chestXrayIn7Days", "SET_OF_CODES", ".99", "8", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec(".999", "EKG IN 24 HRS", "ekgIn24Hrs", "SET_OF_CODES", ".99", "9", "", List.of("Y:YES", "N:NO", "I:INAPPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("1.01", "REQ ANESTHESIA TECHNIQUE", "reqAnesthesiaTechnique", "SET_OF_CODES", "1.0", "1", "", List.of("L:LOCAL", "S:SPINAL", "B:BLOCK", "G:GENERAL", "C:CHOICE", "MAC:MONITORED ANESTHESIA CARE", "E:EPIDURAL"), false));
    list.add(new FileManDD.FieldSpec("1.02", "REQ FROZ SECT", "reqFrozSect", "SET_OF_CODES", "1.0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.03", "REQ PREOP X-RAY", "reqPreopXRay", "STRING", "1.0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.035", "INTRAOPERATIVE X-RAYS", "intraoperativeXRays", "SET_OF_CODES", "1.0", "5", "", List.of("Y:YES", "N:NO", "C:C-ARM"), false));
    list.add(new FileManDD.FieldSpec("1.04", "REQ PHOTO", "reqPhoto", "SET_OF_CODES", "1.0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.05", "REQ BLOOD KIND", "reqBloodKind", "MULTIPLE", "11", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.052", "REQ BLOOD AVAIL", "reqBloodAvail", "SET_OF_CODES", "1.0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("1.09", "WOUND CLASSIFICATION", "woundClassification", "SET_OF_CODES", "1.0", "8", "", List.of("C:CLEAN", "CC:CLEAN/CONTAMINATED", "D:CONTAMINATED", "I:DIRTY/INFECTED"), false));
    list.add(new FileManDD.FieldSpec("1.098", "DATE/TIME OR REQUEST MADE", "dateTimeOrRequestMade", "DATE_FM", "1.0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.099", "SURG SCHED PERSON", "surgSchedPerson", "POINTER", "1.0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.11", "PAC(U) ADMIT SCORE", "pacUAdmitScore", "NUMBER", "1.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.12", "PAC(U) DISCH SCORE", "pacUDischScore", "NUMBER", "1.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.13", "ASA CLASS", "asaClass", "POINTER", "1.1", "3", "132.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.14", "INTRAOPERATIVE OCCURRENCES", "intraoperativeOccurrences", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static void addFields_130_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("1.145", "RETURNED TO SURGERY", "returnedToSurgery", "MULTIPLE", "29", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.15", "SURGEON'S DICTATION", "surgeonSDictation", "WORD_PROCESSING", "12", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.16", "POSTOP OCCURRENCE", "postopOccurrence", "MULTIPLE", "16", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.17", "ADMIT PAC(U) TIME", "admitPacUTime", "DATE_FM", "1.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.18", "PAC(U) DISCH TIME", "pacUDischTime", "DATE_FM", "1.1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.19", "POSTOP ANES NOTE DATE", "postopAnesNoteDate", "DATE_FM", "1.1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "POSTOP ANES NOTE", "postopAnesNote", "WORD_PROCESSING", "48", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.21", "OPERATION TIME", "operationTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.22", "ANESTH INDUCT TIME", "anesthInductTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.23", "ANES CARE TIME", "anesCareTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.24", "PATIENT IN OR TIME", "patientInOrTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.25", "OR CLEAN UP TIME", "orCleanUpTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.26", "PAC(U) TIME", "pacUTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SKIN PREPPED BY (2)", "skinPreppedBy2", "POINTER", ".1", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SKIN PREPPED BY (3)", "skinPreppedBy3", "POINTER", ".1", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ELECTROGROUND POSITION (2)", "electrogroundPosition2", "POINTER", ".5", "13", "138", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DRESSING CONDITION", "dressingCondition", "SET_OF_CODES", "31", "1", "", List.of("D:DRY", "S:SEROSANGUINOUS", "SA:SANGUINOUS", "N:NO DRESSING"), false));
    list.add(new FileManDD.FieldSpec("8", "SECOND SKIN PREP AGENT", "secondSkinPrepAgent", "POINTER", "31", "2", "135.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TIME NURSE OUT OF OR", "timeNurseOutOfOr", "DATE_FM", "31", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SCHEDULED START TIME", "scheduledStartTime", "DATE_FM", "31", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SCHEDULED END TIME", "scheduledEndTime", "DATE_FM", "31", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "IN OR TO ANES START", "inOrToAnesStart", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ANES START TO OP START", "anesStartToOpStart", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "IN OR TO OP START TIME", "inOrToOpStartTime", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DATE/TIME OF DICTATION", "dateTimeOfDictation", "DATE_FM", "31", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CANCEL DATE", "cancelDate", "DATE_FM", "30", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "CANCELLATION TIMEFRAME", "cancellationTimeframe", "SET_OF_CODES", "30", "5", "", List.of("1:SURGERY CANCELLED <48 HRS BEFORE SCHEDULED SURGERY", "2:SURGERY CANCELLED >48 HRS BEFORE SCHEDULED SURGERY"), false));
    list.add(new FileManDD.FieldSpec("18", "PRIMARY CANCEL REASON", "primaryCancelReason", "POINTER", "31", "8", "135", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "CASE ABORTED", "caseAborted", "SET_OF_CODES", "30", "6", "", List.of("1:NO", "2:YES-PRE ANESTHESIA", "3:YES-POST ANESTHESIA"), false));
    list.add(new FileManDD.FieldSpec("19", "CANCELLATION COMMENTS", "cancellationComments", "STRING", "30", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DIAGNOSTIC/THERAPEUTIC (Y/N)", "diagnosticTherapeuticYN", "SET_OF_CODES", "31", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "WAIT TIME START", "waitTimeStart", "DATE_FM", "31", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TUBES AND DRAINS", "tubesAndDrains", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "REFERRING PHYSICIAN", "referringPhysician", "MULTIPLE", "18", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LOCK CASE", "lockCase", "SET_OF_CODES", "LOCK", "1", "", List.of("1:LOCKED", "0:UNLOCKED"), false));
    list.add(new FileManDD.FieldSpec("25", "DISCHARGED VIA", "dischargedVia", "POINTER", ".7", "4", "131.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PRINCIPAL PROCEDURE", "principalProcedure", "STRING", "OP", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("27", "PLANNED PRIN PROCEDURE CODE ", "plannedPrinProcedureCode", "POINTER", "OP", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("27.5", "PRIN ASSOC DIAGNOSIS", "prinAssocDiagnosis", "MULTIPLE", "PADX", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PRIN. PROCEDURE CPT MODIFIER", "prinProcedureCptModifier", "MULTIPLE", "OPMOD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "*PROCEDURE COMPLETED", "procedureCompleted", "SET_OF_CODES", "OP", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "OTHER SCRUBBED ASSISTANTS", "otherScrubbedAssistants", "MULTIPLE", "28", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OTHER PERSONS IN OR", "otherPersonsInOr", "MULTIPLE", "32", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PRINCIPAL PRE-OP DIAGNOSIS", "principalPreOpDiagnosis", "STRING", "33", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.5", "PRIN PRE-OP ICD DIAGNOSIS CODE", "prinPreOpIcdDiagnosisCode", "POINTER", "34", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PRINCIPAL DIAGNOSIS", "principalDiagnosis", "STRING", "33", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "PRINCIPAL POST-OP DIAG", "principalPostOpDiag", "STRING", "34", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "CONCURRENT CASE", "concurrentCase", "POINTER", "CON", "1", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "REQUESTED", "requested", "NUMBER", "REQ", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ESTIMATED CASE LENGTH", "estimatedCaseLength", "STRING", ".4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "REQUEST BLOOD AVAILABILITY", "requestBloodAvailability", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "DATE OF TRANSCRIPTION", "dateOfTranscription", "DATE_FM", "31", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "CROSSMATCH, SCREEN, AUTOLOGOUS", "crossmatchScreenAutologous", "SET_OF_CODES", "0", "13", "", List.of("T:TYPE & CROSSMATCH", "S:SCREEN", "A:AUTOLOGOUS"), false));
    list.add(new FileManDD.FieldSpec("41", "DRESSING", "dressing", "STRING", "35", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DELAY CAUSE", "delayCause", "MULTIPLE", "17", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CASE VERIFICATION", "caseVerification", "SET_OF_CODES", "VER", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "SPONGE FINAL COUNT CORRECT", "spongeFinalCountCorrect", "SET_OF_CODES", "25", "1", "", List.of("Y:YES", "N:NO, SEE NURSING CARE COMMENTS", "N/A:NOT APPLICABLE", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("45", "SHARPS FINAL COUNT CORRECT", "sharpsFinalCountCorrect", "SET_OF_CODES", "25", "2", "", List.of("Y:YES", "N:NO, SEE NURSING CARE COMMENTS", "N/A:NOT APPLICABLE", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("46", "INSTRUMENT FINAL COUNT CORRECT", "instrumentFinalCountCorrect", "SET_OF_CODES", "25", "3", "", List.of("Y:YES", "N:NO, SEE NURSING CARE COMMENTS", "N/A:NOT APPLICABLE", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("47", "SPONGE, SHARPS, & INST COUNTER", "spongeSharpsInstCounter", "POINTER", "25", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "COUNT VERIFIER", "countVerifier", "POINTER", "25", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SPECIMENS", "specimens", "WORD_PROCESSING", "9", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "DIVISION", "division", "POINTER", "8", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PREOP ATTENDING CONCURRENCE", "preopAttendingConcurrence", "SET_OF_CODES", "24", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "POSTOP ATTENDING CONCURRENCE", "postopAttendingConcurrence", "SET_OF_CODES", "24", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("53", "NON-OPERATIVE OCCURRENCES", "nonOperativeOccurrences", "MULTIPLE", "36", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "OCCURRENCE/NO PROCEDURE", "occurrenceNoProcedure", "SET_OF_CODES", "37", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("55", "INDICATIONS FOR OPERATIONS", "indicationsForOperations", "WORD_PROCESSING", "40", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "PRE-ADMISSION TESTING", "preAdmissionTesting", "SET_OF_CODES", "35", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "ESU COAG RANGE", "esuCoagRange", "STRING", ".7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "ESU CUTTING RANGE", "esuCuttingRange", "STRING", ".7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "OPERATIVE FINDINGS", "operativeFindings", "WORD_PROCESSING", "38", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "BRIEF CLIN HISTORY", "briefClinHistory", "WORD_PROCESSING", "39", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "DIAGNOSTIC RESULTS CONFIRM BY", "diagnosticResultsConfirmBy", "POINTER", ".6", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "GASTRIC OUTPUT", "gastricOutput", "NUMBER", ".2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "IV STARTED BY", "ivStartedBy", "POINTER", ".3", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "CULTURES", "cultures", "WORD_PROCESSING", "41", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "SURGERY POSITION", "surgeryPosition2", "MULTIPLE", "42", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PLANNED PRIN DIAGNOSIS CODE", "plannedPrinDiagnosisCode", "POINTER", "34", "2", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "CANCELLATION AVOIDABLE", "cancellationAvoidable", "SET_OF_CODES", "30", "2", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_130_3(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("68", "SCHEDULED PROCEDURE", "scheduledProcedure", "STRING", "SP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "CODING VERIFIER", "codingVerifier", "POINTER", "VER", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "CANCELLED BY", "cancelledBy", "POINTER", "30", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "TIME OUT VERIFIED", "timeOutVerified", "SET_OF_CODES", "VER", "3", "", List.of("Y:YES", "N:NO (see TIME OUT VERIFIED COMMENTS)"), false));
    list.add(new FileManDD.FieldSpec("72", "PREOPERATIVE IMAGING CONFIRMED", "preoperativeImagingConfirmed", "SET_OF_CODES", "VER", "4", "", List.of("Y:YES", "I:IMAGING NOT REQUIRED FOR THIS PROCEDURE", "N:NO - IMAGING REQUIRED BUT NOT VIEWED (see IMAGING CONFIRMED COMMENTS)"), false));
    list.add(new FileManDD.FieldSpec("73", "MARKED SITE CONFIRMED", "markedSiteConfirmed", "SET_OF_CODES", "VER", "5", "", List.of("Y:YES", "M:MARKING NOT REQUIRED FOR THIS PROCEDURE", "N:NO - MARKING REQUIRED BUT NOT DONE (see MARKED SITE COMMENTS)"), false));
    list.add(new FileManDD.FieldSpec("74", "TIME-OUT COMPLETED", "timeOutCompleted", "DATE_FM", ".6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "TOV TIMESTAMP", "tovTimestamp", "DATE_FM", "VERD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "IMAG TIMESTAMP", "imagTimestamp", "DATE_FM", "VERD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "SITE MARK TIMESTAMP", "siteMarkTimestamp", "DATE_FM", "VERD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "PREVIOUSLY SCHEDULED CASE", "previouslyScheduledCase", "POINTER", "SP", "2", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "RESCHEDULED CASE", "rescheduledCase", "POINTER", "SP", "3", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SPD COMMENTS", "spdComments", "WORD_PROCESSING", "80", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DYNAMED NOTIFIED", "dynamedNotified", "SET_OF_CODES", "31", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("82", "TIME OUT VERIFIED COMMENTS", "timeOutVerifiedComments", "WORD_PROCESSING", "82", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("83", "IMAGING CONFIRMED COMMENTS", "imagingConfirmedComments", "WORD_PROCESSING", "83", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "MARKED SITE COMMENTS", "markedSiteComments", "WORD_PROCESSING", "84", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "CHECKLIST COMMENT", "checklistComment", "WORD_PROCESSING", "51", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ORDER NUMBER", "orderNumber", "POINTER", "0", "14", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "STAFF/RESIDENT", "staffResident", "SET_OF_CODES", ".1", "3", "", List.of("R:RESIDENT", "S:STAFF"), false));
    list.add(new FileManDD.FieldSpec("102", "REASON FOR NO ASSESSMENT", "reasonForNoAssessment", "SET_OF_CODES", "RA", "7", "", List.of("0:NON-SURGEON CASE", "1:ANESTHESIA TYPE", "2:EXCEEDS MAX ASSMNTS", "3:EXCEEDS MAX TURPS", "4:INCLSN CRTA NOT MET", "5:PREVIOUS CASE", "6:10% RULE", "7:PRIOR INDEX PROC", "8:CONCURRENT CASE", "9:EXCEEDS MAX HERNIAS", "A:ABORTED"), false));
    list.add(new FileManDD.FieldSpec("103", "ANESTHETIST CATEGORY", "anesthetistCategory", "SET_OF_CODES", ".3", "8", "", List.of("A:ANESTHESIOLOGIST", "N:NURSE ANESTHETIST", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("118", "NON-OR PROCEDURE", "nonOrProcedure", "SET_OF_CODES", "NON", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "NON-OR LOCATION", "nonOrLocation", "POINTER", "NON", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "DATE OF PROCEDURE", "dateOfProcedure", "DATE_FM", "NON", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("121", "TIME PROCEDURE BEGAN", "timeProcedureBegan", "DATE_FM", "NON", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "TIME PROCEDURE ENDED", "timeProcedureEnded", "DATE_FM", "NON", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "PROVIDER", "provider", "POINTER", "NON", "6", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("124", "ATTEND PROVIDER", "attendProvider", "POINTER", "NON", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "MEDICAL SPECIALTY", "medicalSpecialty", "POINTER", "NON", "8", "723", List.of(), true));
    list.add(new FileManDD.FieldSpec("126", "PROCEDURE OCCURRENCE", "procedureOccurrence", "MULTIPLE", "43", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "SEQUENTIAL COMPRESSION DEVICE", "sequentialCompressionDevice", "SET_OF_CODES", ".7", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("128", "LASER TYPE", "laserType", "STRING", ".7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "LASER UNIT", "laserUnit", "MULTIPLE", "44", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "CELL SAVER", "cellSaver", "MULTIPLE", "45", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("131", "DEVICE(S)", "deviceS", "STRING", "46", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "LASER PERFORMED", "laserPerformed", "MULTIPLE", "56", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "SPINAL LEVEL", "spinalLevel", "STRING", "1.1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "OPERATIONS THIS ADMISSION", "operationsThisAdmission", "NUMBER", "200", "51", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "REDO PROCEDURE", "redoProcedure", "SET_OF_CODES", "200", "53", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("202", "*CURRENT SMOKER", "currentSmoker", "SET_OF_CODES", "200", "3", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("202.1", "PACK/YEARS", "packYears", "STRING", "208", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "HISTORY OF COPD", "historyOfCopd", "SET_OF_CODES", "200", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("204", "VENTILATOR DEPENDENT", "ventilatorDependent", "SET_OF_CODES", "200", "10", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("205", "PRIOR MI", "priorMi", "SET_OF_CODES", "206", "14", "", List.of("0:NO", "1:YES, < OR EQUAL 7 DAYS PREOP", "2:YES, >7 DAYS AND <6 MONTHS PREOP", "3:UNKNOWN", "4:YES, >6 MONTHS PREOP", "5:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("206", "VASCULAR (Y/N)", "vascularYN", "SET_OF_CODES", "200", "40", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("207", "*CONGESTIVE HEART FAILURE", "congestiveHeartFailure", "SET_OF_CODES", "206", "19", "", List.of("N:NONE", "I:CARDIAC DISEASE, NO SYMPTOMS", "II:SLIGHT LIMITATION", "III:MARKED LIMITATION", "IV:SYMPTOMS AT REST", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("208", "*HYPERTENSION REQUIRING MEDS", "hypertensionRequiringMeds", "SET_OF_CODES", "200", "36", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("209", "CARDIOMEGALY", "cardiomegaly", "SET_OF_CODES", "206", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("210", "CENTRAL NERVOUS SYSTEM (Y/N)", "centralNervousSystemYN", "SET_OF_CODES", "200", "18", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("211", "CURRENTLY ON DIALYSIS", "currentlyOnDialysis", "SET_OF_CODES", "200", "39", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("212", "ASCITES", "ascites", "SET_OF_CODES", "200", "15", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("213", "ESOPHAGEAL VARICES", "esophagealVarices", "SET_OF_CODES", "200", "16", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("214", "PGY OF PRIMARY SURGEON", "pgyOfPrimarySurgeon", "NUMBER", "200", "52", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("215", "WEIGHT LOSS > 10%", "weightLoss10", "SET_OF_CODES", "200", "48", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("216", "BLEEDING DISORDERS", "bleedingDisorders", "SET_OF_CODES", "200", "49", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("217", "TRANSFUSION > 4 RBC UNITS", "transfusion4RbcUnits", "SET_OF_CODES", "200", "50", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("218", "OPEN WOUND", "openWound", "SET_OF_CODES", "200", "46", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("218.1", "PREOPERATIVE SEPSIS", "preoperativeSepsis", "SET_OF_CODES", "206", "8", "", List.of("Y:YES", "N:NONE", "1:SIRS", "2:SEPSIS", "3:SEPTIC SHOCK", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("219", "PREOPERATIVE HEMOGLOBIN", "preoperativeHemoglobin", "STRING", "201", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220", "*PREVIOUS PCI", "previousPci", "SET_OF_CODES", "200", "32", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("221", "PREOPERATIVE CPK", "preoperativeCpk", "NUMBER", "201", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222", "PREOPERATIVE MB BAND", "preoperativeMbBand", "NUMBER", "201", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("223", "PREOPERATIVE SERUM CREATININE", "preoperativeSerumCreatinine", "STRING", "201", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("224", "PREOPERATIVE BUN", "preoperativeBun", "STRING", "201", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("225", "PREOPERATIVE SERUM ALBUMIN", "preoperativeSerumAlbumin", "STRING", "201", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("226", "PREOPERATIVE SGPT", "preoperativeSgpt", "NUMBER", "201", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("227", "PREOPERATIVE SGOT", "preoperativeSgot", "STRING", "201", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("228", "PREOPERATIVE TOTAL BILIRUBIN", "preoperativeTotalBilirubin", "STRING", "201", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("229", "PREOPERATIVE ALK PHOSPHATASE", "preoperativeAlkPhosphatase", "STRING", "201", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("230", "PREOPERATIVE WBC", "preoperativeWbc", "STRING", "201", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("231", "PREOPERATIVE PLATELET COUNT", "preoperativePlateletCount", "STRING", "201", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("232", "PREOPERATIVE PT", "preoperativePt", "STRING", "201", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("233", "PREOPERATIVE PTT", "preoperativePtt", "STRING", "201", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("234", "PREOPERATIVE HEMATOCRIT", "preoperativeHematocrit", "STRING", "201", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("235", "ASSESSMENT STATUS", "assessmentStatus", "SET_OF_CODES", "RA", "1", "", List.of("I:INCOMPLETE", "C:COMPLETE", "T:TRANSMITTED", "N:NO ASSESSMENT"), false));
    list.add(new FileManDD.FieldSpec("236", "HEIGHT", "height", "STRING", "206", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("236.1", "HEIGHT MEASUREMENT DATE", "heightMeasurementDate", "DATE_FM", "200.1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("237", "WEIGHT", "weight", "STRING", "206", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("237.1", "PREOPERATIVE SLEEP APNEA", "preoperativeSleepApnea", "SET_OF_CODES", "200.1", "8", "", List.of("1:NONE - LEVEL 1", "2:SUSPICION OF SLEEP APNEA - LEVEL 2", "3:SLEEP APNEA CONFIRMED - LEVEL 3"), false));
  }

  private static void addFields_130_4(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("238", "DNR STATUS", "dnrStatus", "SET_OF_CODES", "200", "7", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("239", "PREOPERATIVE HEMOGLOBIN, DATE", "preoperativeHemoglobinDate", "DATE_FM", "202", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("240", "*FUNCTIONAL HEALTH STATUS", "functionalHealthStatus", "SET_OF_CODES", "200", "8", "", List.of("1:INDEPENDENT", "2:PARTIALLY DEPENDENT", "3:TOTALLY DEPENDENT", "4:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("241", "PULMONARY (Y/N)", "pulmonaryYN", "SET_OF_CODES", "200", "9", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("242", "CARDIAC (Y/N)", "cardiacYN", "SET_OF_CODES", "200", "30", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("243", "RENAL (Y/N)", "renalYN", "SET_OF_CODES", "200", "37", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("244", "HEPATOBILIARY (Y/N)", "hepatobiliaryYN", "SET_OF_CODES", "200", "13", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("245", "NUTRITIONAL/IMMUNE/OTHER", "nutritionalImmuneOther", "SET_OF_CODES", "200", "44", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("246", "ETOH > 2 DRINKS/DAY", "etoh2DrinksDay", "SET_OF_CODES", "200", "4", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("247", "LENGTH OF POST-OP STAY", "lengthOfPostOpStay", "STRING", "205", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("248", "SUPERFICIAL INCISIONAL SSI", "superficialIncisionalSsi", "SET_OF_CODES", "205", "6", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("249", "DEEP INCISIONAL SSI", "deepIncisionalSsi", "SET_OF_CODES", "205", "7", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("250", "SYSTEMIC SEPSIS", "systemicSepsis", "SET_OF_CODES", "205", "35", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("251", "PNEUMONIA", "pneumonia", "SET_OF_CODES", "205", "10", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("252", "PULMONARY EMBOLISM", "pulmonaryEmbolism", "SET_OF_CODES", "205", "12", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("253", "OTHER RESPIRATORY OCCURRENCE", "otherRespiratoryOccurrence", "POINTER", "205", "14", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "ACUTE RENAL FAILURE", "acuteRenalFailure", "SET_OF_CODES", "205", "17", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("255", "URINARY TRACT INFECTION", "urinaryTractInfection", "SET_OF_CODES", "205", "18", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("256", "STROKE/CVA", "strokeCva", "SET_OF_CODES", "205", "21", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("257", "POSTOP BLEEDING/TRANSFUSIONS", "postopBleedingTransfusions", "SET_OF_CODES", "205", "32", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("258", "MYOCARDIAL INFARCTION", "myocardialInfarction", "SET_OF_CODES", "205", "27", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("259", "PULMONARY EDEMA", "pulmonaryEdema", "SET_OF_CODES", "205", "28", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("260", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "RA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260.1", "DATE OF LAST TRANSMISSION", "dateOfLastTransmission", "DATE_FM", "RA", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("261", "GRAFT/PROSTHESIS/FLAP FAILURE", "graftProsthesisFlapFailure", "SET_OF_CODES", "205", "33", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("262", "RETURN TO OR WITHIN 30 DAYS", "returnToOrWithin30Days", "SET_OF_CODES", "205", "4", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("263", "DVT/THROMBOPHLEBITIS", "dvtThrombophlebitis", "SET_OF_CODES", "205", "34", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("264", "*CEREBRAL VASCULAR DISEASE", "cerebralVascularDisease", "SET_OF_CODES", "206", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("265", "PERIPHERAL ARTERIAL DISEASE", "peripheralArterialDisease", "SET_OF_CODES", "206", "16", "", List.of("Y:YES", "N:NO", "1:NO", "2:YES-W/O ANGI,REVASC,or AMPUT", "3:YES-W HX ANGI,REVASC,or AMPUT", "4:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("266", "*PREVIOUS CARDIAC SURGERY", "previousCardiacSurgery", "SET_OF_CODES", "200", "33", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("267", "ANGINA SEVERITY", "anginaSeverity", "SET_OF_CODES", "206", "18", "", List.of("N:NONE", "I:CLASS I", "II:CLASS II", "III:CLASS III", "IV:CLASS IV", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("268", "HEPATOMEGALY", "hepatomegaly", "SET_OF_CODES", "200", "14", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("269", "PREGNANCY", "pregnancy", "SET_OF_CODES", "200.1", "3", "", List.of("NO:NO", "NA:NOT APPLICABLE", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("270", "PREOPERATIVE SERUM SODIUM", "preoperativeSerumSodium", "STRING", "201", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "PREOPERATIVE POTASSIUM", "preoperativePotassium", "NUMBER", "201", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272", "DATE ASSESSMENT COMPLETED", "dateAssessmentCompleted", "DATE_FM", "RA", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("272.1", "ASSESSMENT COMPLETED BY", "assessmentCompletedBy", "POINTER", "RA", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "PREOPERATIVE GLUCOSE", "preoperativeGlucose", "NUMBER", "201", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "HIGHEST SERUM SODIUM", "highestSerumSodium", "STRING", "203", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "HIGHEST POTASSIUM", "highestPotassium", "STRING", "203", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("276", "HIGHEST GLUCOSE", "highestGlucose", "NUMBER", "203", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("277", "HIGHEST SERUM CREATININE", "highestSerumCreatinine", "STRING", "203", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "HIGHEST CPK", "highestCpk", "STRING", "203", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "HIGHEST CPK-MB", "highestCpkMb", "STRING", "203", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "HIGHEST TOTAL BILIRUBIN", "highestTotalBilirubin", "STRING", "203", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "HIGHEST WBC", "highestWbc", "STRING", "203", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("282", "LOWEST SERUM ALBUMIN", "lowestSerumAlbumin", "NUMBER", "203", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("283", "LOWEST HEMATOCRIT", "lowestHematocrit", "STRING", "203", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("284", "ASSESSMENT TYPE", "assessmentType", "SET_OF_CODES", "RA", "2", "", List.of("C:CARDIAC", "N:NON-CARDIAC"), false));
    list.add(new FileManDD.FieldSpec("285", "ON VENTILATOR >48 HOURS", "onVentilator48Hours", "SET_OF_CODES", "205", "13", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("286", "OTHER URINARY TRACT OCCURRENCE", "otherUrinaryTractOccurrence", "POINTER", "205", "19", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("287", "PERIPHERAL NERVE INJURY", "peripheralNerveInjury", "SET_OF_CODES", "205", "23", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("288", "PREOPERATIVE CPK, DATE", "preoperativeCpkDate", "DATE_FM", "202", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("289", "PREOPERATIVE MB BAND, DATE", "preoperativeMbBandDate", "DATE_FM", "202", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("290", "PREOP SERUM CREATININE, DATE", "preopSerumCreatinineDate", "DATE_FM", "202", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("291", "PREOPERATIVE BUN, DATE", "preoperativeBunDate", "DATE_FM", "202", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("292", "PREOP SERUM ALBUMIN, DATE", "preopSerumAlbuminDate", "DATE_FM", "202", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("293", "SGPT, DATE PERFORMED", "sgptDatePerformed", "DATE_FM", "202", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("294", "SGOT, DATE PERFORMED", "sgotDatePerformed", "DATE_FM", "202", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("295", "PREOP TOTAL BILIRUBIN, DATE", "preopTotalBilirubinDate", "DATE_FM", "202", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("296", "PREOP ALK PHOSPHATASE, DATE", "preopAlkPhosphataseDate", "DATE_FM", "202", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("297", "PREOPERATIVE WBC, DATE", "preoperativeWbcDate", "DATE_FM", "202", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("298", "PREOP PLATELET COUNT, DATE", "preopPlateletCountDate", "DATE_FM", "202", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("299", "PREOPERATIVE PT, DATE", "preoperativePtDate", "DATE_FM", "202", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "PREOPERATIVE PTT, DATE", "preoperativePttDate", "DATE_FM", "202", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "PREOP HEMATOCRIT, DATE", "preopHematocritDate", "DATE_FM", "202", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "PREOPERATIVE GLUCOSE, DATE", "preoperativeGlucoseDate", "DATE_FM", "202", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "PREOP POTASSIUM, DATE", "preopPotassiumDate", "DATE_FM", "202", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "PREOP SERUM SODIUM, DATE", "preopSerumSodiumDate", "DATE_FM", "202", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "HIGH SERUM SODIUM, DATE", "highSerumSodiumDate", "DATE_FM", "204", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("306", "HIGH POTASSIUM, DATE", "highPotassiumDate", "DATE_FM", "204", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("307", "HIGH GLUCOSE, DATE", "highGlucoseDate", "DATE_FM", "204", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("308", "HIGH SERUM CREATININE, DATE", "highSerumCreatinineDate", "DATE_FM", "204", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("309", "HIGH CPK, DATE", "highCpkDate", "DATE_FM", "204", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "HIGH CPK-MB, DATE", "highCpkMbDate", "DATE_FM", "204", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("311", "HIGH TOTAL BILIRUBIN, DATE", "highTotalBilirubinDate", "DATE_FM", "204", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("312", "HIGHEST WBC, DATE", "highestWbcDate", "DATE_FM", "204", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("313", "LOW SERUM ALBUMIN, DATE", "lowSerumAlbuminDate", "DATE_FM", "204", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("314", "LOW HEMATOCRIT, DATE", "lowHematocritDate", "DATE_FM", "204", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("315", "PREOPERATIVE PT CONTROL", "preoperativePtControl", "NUMBER", "201", "19", "", List.of(), false));
  }

  private static void addFields_130_5(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("316", "PREOPERATIVE PTT CONTROL", "preoperativePttControl", "NUMBER", "201", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("318", "RESPIRATORY OCCURRENCES", "respiratoryOccurrences", "SET_OF_CODES", "205", "9", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("319", "URINARY TRACT OCCURRENCES", "urinaryTractOccurrences", "SET_OF_CODES", "205", "15", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("320", "CNS OCCURRENCES", "cnsOccurrences", "SET_OF_CODES", "205", "20", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("321", "CARDIAC OCCURRENCES", "cardiacOccurrences", "SET_OF_CODES", "205", "25", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("322", "OTHER OCCURRENCES", "otherOccurrences", "SET_OF_CODES", "205", "30", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("323", "CREATE RISK ASSESSMENT", "createRiskAssessment", "SET_OF_CODES", "RA", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("324", "DRUG ADDICTION", "drugAddiction", "SET_OF_CODES", "200", "5", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("325", "DYSPNEA", "dyspnea", "SET_OF_CODES", "200", "6", "", List.of("1:NO", "2:MODERATE EXERTION", "3:AT REST", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("326", "CURRENT PNEUMONIA", "currentPneumonia", "SET_OF_CODES", "200", "12", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("327", "ACTIVE HEPATITIS", "activeHepatitis", "SET_OF_CODES", "200", "17", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("328", "RENAL FAILURE", "renalFailure", "SET_OF_CODES", "200", "38", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("329", "*REVASCULARIZATION/AMPUTATION", "revascularizationAmputation", "SET_OF_CODES", "200", "41", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("330", "REST PAIN/GANGRENE (Y/N)", "restPainGangreneYN", "SET_OF_CODES", "200", "42", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("331", "ABSENT PERIPHERAL PULSES", "absentPeripheralPulses", "SET_OF_CODES", "200", "43", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("332", "IMPAIRED SENSORIUM", "impairedSensorium", "SET_OF_CODES", "200", "19", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("333", "COMA", "coma", "SET_OF_CODES", "200", "21", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("334", "*HISTORY OF TIA'S", "historyOfTiaS", "SET_OF_CODES", "200", "25", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("335", "*CVA/STROKE WITH NEURO DEFICIT", "cvaStrokeWithNeuroDeficit", "SET_OF_CODES", "200", "26", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("336", "*CVA/STROKE - NO NEURO DEFICIT", "cvaStrokeNoNeuroDeficit", "SET_OF_CODES", "200", "27", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("337", "NEURO DEGENERATIVE DISEASE", "neuroDegenerativeDisease", "SET_OF_CODES", "200", "28", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("338", "DISSEMINATED CANCER (Y/N)", "disseminatedCancerYN", "SET_OF_CODES", "200", "45", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("338.1", "*CHEMOTHERAPY IN LAST 30 DAYS", "chemotherapyInLast30Days", "SET_OF_CODES", "206", "3", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("338.2", "RADIOTHERAPY IN LAST 90 DAYS", "radiotherapyInLast90Days", "SET_OF_CODES", "206", "4", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("338.3", "CHEMO FOR MALIG LAST 90 DAYS", "chemoForMaligLast90Days", "SET_OF_CODES", "204", "17", "", List.of("1:NO CHEMO", "2:W/IN 30 DAYS", "3:31-90 DAYS"), false));
    list.add(new FileManDD.FieldSpec("339", "STEROID USE FOR CHRONIC COND.", "steroidUseForChronicCond", "SET_OF_CODES", "200", "47", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("340", "INTRAOP RBC UNITS TRANSFUSED", "intraopRbcUnitsTransfused", "STRING", "200", "54", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("341", "30 DAY POSTOP STATUS", "f341_30DayPostopStatus", "SET_OF_CODES", "205", "2", "", List.of("1:DISCHARGED ALIVE", "2:DIED IN HOSPITAL", "3:REMAINS IN VAMC FACILITY", "4:TRANSFERRED TO ANOTHER VAMC", "5:READMITTED", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("342", "DATE OF DEATH", "dateOfDeath", "STRING", "205", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("342.1", "30 DAY DEATH", "f342_1_30DayDeath", "SET_OF_CODES", "205", "41", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("343", "OTHER CNS OCCURRENCE", "otherCnsOccurrence", "POINTER", "205", "24", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("344", "OTHER CARDIAC OCCURRENCE", "otherCardiacOccurrence", "POINTER", "205", "29", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("345", "ILEUS/BOWEL OBSTRUCTION", "ileusBowelObstruction", "SET_OF_CODES", "205", "31", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("346", "*DIABETES", "diabetes", "SET_OF_CODES", "200", "2", "", List.of("N:NO", "O:ORAL", "I:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("347", "FEV1", "fev1", "STRING", "206", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("348", "*PULMONARY RALES", "pulmonaryRales", "SET_OF_CODES", "206", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("349", "ACTIVE ENDOCARDITIS", "activeEndocarditis", "SET_OF_CODES", "206", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("350", "*RESTING ST DEPRESSION", "restingStDepression", "SET_OF_CODES", "206", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("351", "*PCI", "pci", "SET_OF_CODES", "206", "13", "", List.of("1:NONE RECENT", "2:12-72 HOURS PRIOR TO SURGERY", "0:NONE", "3:<12 hrs", "12:12 - 72 hrs", "72:>72 hrs - 7 days", "7:>7 days"), false));
    list.add(new FileManDD.FieldSpec("352", "NUM OF PRIOR HEART SURGERIES", "numOfPriorHeartSurgeries", "SET_OF_CODES", "206", "15", "", List.of("Y:YES", "0:NONE", "1:1", "2:2", "3:3", ">:>3"), false));
    list.add(new FileManDD.FieldSpec("353", "CURRENT DIURETIC USE", "currentDiureticUse", "SET_OF_CODES", "206", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("354", "*CURRENT DIGOXIN USE", "currentDigoxinUse", "SET_OF_CODES", "206", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("355", "IV NTG WITHIN 48 HOURS", "ivNtgWithin48Hours", "SET_OF_CODES", "206", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("356", "PREOPERATIVE USE OF IABP", "preoperativeUseOfIabp", "SET_OF_CODES", "206", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("357", "LVEDP", "lvedp", "STRING", "206", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("358", "AORTIC SYSTOLIC PRESSURE", "aorticSystolicPressure", "STRING", "206", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("359", "PA SYSTOLIC PRESSURE", "paSystolicPressure", "STRING", "206", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("360", "PAW MEAN PRESSURE", "pawMeanPressure", "STRING", "206", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("361", "LEFT MAIN STENOSIS", "leftMainStenosis", "STRING", "206", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362", "CORONARIES WITH STENOSIS", "coronariesWithStenosis", "NUMBER", "206", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362.1", "LAD STENOSIS", "ladStenosis", "STRING", "206", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362.2", "RIGHT CORONARY STENOSIS", "rightCoronaryStenosis", "STRING", "206", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("362.3", "CIRCUMFLEX STENOSIS", "circumflexStenosis", "STRING", "206", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("363", "LV CONTRACTION SCORE", "lvContractionScore", "SET_OF_CODES", "206", "30", "", List.of("I:> OR EQUAL 0.55 NORMAL", "II:0.45-0.54 MILD DYSFUNC.", "III:0.35-0.44 MOD. DYSFUNC.", "IIIa:0.40-0.44 MOD. DYSFUNC. A", "IIIb:0.35-0.39 MOD. DYSFUNC. B", "IV:0.25-0.34 SEVERE DYSFUNC.", "V:<0.25 VERY SEVERE DYSFUNC.", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("364", "ESTIMATE OF MORTALITY", "estimateOfMortality", "NUMBER", "206", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("364.1", "ESTIMATE OF MORTALITY, DATE", "estimateOfMortalityDate", "STRING", "206", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("365", "*NUMBER WITH VEIN", "numberWithVein", "NUMBER", "207", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("366", "*NUMBER WITH IMA", "numberWithIma", "NUMBER", "207", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("367", "*AORTIC VALVE PROCEDURE", "aorticValveProcedure", "SET_OF_CODES", "207", "3", "", List.of("Y:YES", "N:NONE", "M:MECHANICAL", "S:STENTED BIOPROSTHETIC", "B:STENTLESS BIOPROSTHETIC", "H:HOMOGRAFT", "PR:PRIMARY REPAIR", "PA:PRIMARY REPAIR & ANNULOPLASTY DEVICE", "AN:ANNULOPLASTY DEVICE ALONE", "AU:AUTOGRAFT (ROSS)", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("368", "*MITRAL VALVE PROCEDURE", "mitralValveProcedure", "SET_OF_CODES", "207", "4", "", List.of("Y:YES", "N:NONE", "M:MECHANICAL", "S:STENTED BIOPROSTHETIC", "B:STENTLESS BIOPROSTHETIC", "H:HOMOGRAFT", "PR:PRIMARY REPAIR", "PA:PRIMARY REPAIR & ANNULOPLASTY DEVICE", "AN:ANNULOPLASTY DEVICE ALONE", "AU:AUTOGRAFT (ROSS)", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("369", "*TRICUSPID VALVE PROCEDURE", "tricuspidValveProcedure", "SET_OF_CODES", "207", "5", "", List.of("Y:YES", "N:NONE", "M:MECHANICAL", "S:STENTED BIOPROSTHETIC", "B:STENTLESS BIOPROSTHETIC", "H:HOMOGRAFT", "PR:PRIMARY REPAIR", "PA:PRIMARY REPAIR & ANNULOPLASTY DEVICE", "AN:ANNULOPLASTY DEVICE ALONE", "AU:AUTOGRAFT (ROSS)", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("370", "VALVE REPAIR", "valveRepair", "SET_OF_CODES", "207", "6", "", List.of("Y:YES", "1:AORTIC", "2:MITRAL", "3:TRICUSPID", "4:OTHER/COMBINATION", "5:NONE"), false));
    list.add(new FileManDD.FieldSpec("371", "*LV ANEURYSMECTOMY", "lvAneurysmectomy", "SET_OF_CODES", "207", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("372", "*GREAT VESSEL REPAIR (Y/N)", "greatVesselRepairYN", "SET_OF_CODES", "207", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("373", "*CARDIAC TRANSPLANT", "cardiacTransplant", "SET_OF_CODES", "207", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("374", "ELECTROPHYSIOLOGIC PROCEDURE", "electrophysiologicProcedure", "SET_OF_CODES", "207", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("375", "MISC. CARDIAC PROCEDURES", "miscCardiacProcedures", "SET_OF_CODES", "207", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("376", "*ASD REPAIR", "asdRepair", "SET_OF_CODES", "207", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("377", "*MYXOMA RESECTION", "myxomaResection", "SET_OF_CODES", "207", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("378", "*MYECTOMY", "myectomy", "SET_OF_CODES", "207", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("379", "*OTHER TUMOR RESECTION", "otherTumorResection", "SET_OF_CODES", "207", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("380", "*VSD REPAIR", "vsdRepair", "SET_OF_CODES", "207", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("381", "*FOREIGN BODY REMOVAL", "foreignBodyRemoval", "SET_OF_CODES", "207", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("382", "*PERICARDIECTOMY", "pericardiectomy", "SET_OF_CODES", "207", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("383", "OTHER PROCEDURES (Y/N)", "otherProceduresYN", "SET_OF_CODES", "207", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("383.1", "OTHER CARDIAC PROCEDURES", "otherCardiacProcedures", "STRING", "207.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("384", "OPERATIVE DEATH", "operativeDeath", "SET_OF_CODES", "208", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("385", "*PERIOPERATIVE MI", "perioperativeMi", "SET_OF_CODES", "208", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("386", "ENDOCARDITIS", "endocarditis", "SET_OF_CODES", "208", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("387", "LOW CARDIAC OUTPUT > 6 HOURS", "lowCardiacOutput6Hours", "SET_OF_CODES", "208", "4", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_130_6(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("388", "MEDIASTINITIS", "mediastinitis", "SET_OF_CODES", "208", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("389", "REOPERATION FOR BLEEDING", "reoperationForBleeding", "SET_OF_CODES", "208", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("390", "*STROKE", "stroke", "SET_OF_CODES", "208", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("391", "REPEAT CARDIAC SURG PROCEDURE", "repeatCardiacSurgProcedure", "SET_OF_CODES", "208", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("392", "OTHER OCCURRENCES (ICD)", "otherOccurrencesIcd", "POINTER", "205", "36", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("393", "RE-TRANSMISSION", "reTransmission", "NUMBER", "RA", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("394", "*HISTORY OF MI", "historyOfMi", "SET_OF_CODES", "200", "31", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("395", "*ANGINA ONE MONTH PRIOR", "anginaOneMonthPrior", "SET_OF_CODES", "200", "34", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("396", "*CHF WITHIN ONE MONTH", "chfWithinOneMonth", "SET_OF_CODES", "200", "35", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("397", "SEVERE HEAD TRAUMA (Y/N)", "severeHeadTraumaYN", "SET_OF_CODES", "200", "20", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("398", "QUADRIPLEGIA (Y/N)", "quadriplegiaYN", "SET_OF_CODES", "200", "22", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("399", "PARAPLEGIA (Y/N)", "paraplegiaYN", "SET_OF_CODES", "200", "23", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("400", "HEMIPLEGIA/HEMIPARESIS (Y/N)", "hemiplegiaHemiparesisYN", "SET_OF_CODES", "200", "24", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("401", "TUMOR INVOLVING CNS (Y/N)", "tumorInvolvingCnsYN", "SET_OF_CODES", "200", "29", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("402", "GENERAL (Y/N)", "generalYN", "SET_OF_CODES", "200", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("403", "WOUND OCCURRENCES", "woundOccurrences", "SET_OF_CODES", "205", "5", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("404", "WOUND DISRUPTION", "woundDisruption", "SET_OF_CODES", "205", "8", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("405", "LOW SERUM SODIUM", "lowSerumSodium", "STRING", "203", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("406", "LOW POTASSIUM", "lowPotassium", "STRING", "203", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("407", "LOW SODIUM, DATE", "lowSodiumDate", "DATE_FM", "204", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("408", "LOW POTASSIUM, DATE", "lowPotassiumDate", "DATE_FM", "204", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("409", "RENAL INSUFFICIENCY", "renalInsufficiency", "SET_OF_CODES", "205", "16", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("410", "COMA > 24 HOURS POSTOP", "coma24HoursPostop", "SET_OF_CODES", "205", "22", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("411", "CARDIAC ARREST REQ CPR", "cardiacArrestReqCpr", "SET_OF_CODES", "205", "26", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("412", "UNPLANNED INTUBATION (Y/N)", "unplannedIntubationYN", "SET_OF_CODES", "205", "11", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("413", "TRANSFER STATUS", "transferStatus", "SET_OF_CODES", "208", "11", "", List.of("1:NOT TRANSFERRED", "2:NON-VAMC ACUTE CARE HOSPITAL", "3:VAMC ACUTE CARE HOSPITAL", "4:NON-VA NURSING/CHRONIC CARE/SCI/INTERMEDIATE CARE FACILITY", "5:VA NURSING HOME/CHRONIC CARE/SCI/INTERMEDIATE CARE FACILITY", "6:OTHER"), false));
    list.add(new FileManDD.FieldSpec("414", "CARDIAC SURGICAL PRIORITY", "cardiacSurgicalPriority", "SET_OF_CODES", "208", "12", "", List.of("1:ELECTIVE", "2:URGENT", "3:EMERGENT (ONGOING ISCHEMIA)", "4:EMERGENT (HEMODYNAMIC COMPROMISE)", "5:EMERGENT (ARREST WITH CPR)"), false));
    list.add(new FileManDD.FieldSpec("414.1", "SURGICAL PRIORITY, DATE", "surgicalPriorityDate", "DATE_FM", "208", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("415", "MITRAL REGURGITATION", "mitralRegurgitation", "SET_OF_CODES", "206", "9", "", List.of("0:NONE", "1:MILD", "2:MODERATE", "3:SEVERE", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("416", "*NUMBER WITH OTHER CONDUIT", "numberWithOtherConduit", "NUMBER", "207", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("417", "RACE", "race", "SET_OF_CODES", "208", "10", "", List.of("1:HISPANIC, WHITE", "2:HISPANIC, BLACK", "3:AMERICAN INDIAN OR ALASKA NATIVE", "4:BLACK, NOT OF HISPANIC ORIGIN", "5:ASIAN OR PACIFIC ISLANDER", "6:WHITE, NOT OF HISPANIC ORIGIN", "7:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("418", "HOSPITAL ADMISSION DATE", "hospitalAdmissionDate", "STRING", "208", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("419", "HOSPITAL DISCHARGE DATE", "hospitalDischargeDate", "STRING", "208", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("420", "ADMISSION/TRANSFER DATE", "admissionTransferDate", "STRING", "208", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("421", "DISCHARGE/TRANSFER DATE", "dischargeTransferDate", "STRING", "208", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("422", "OUT-OF-OR UNPLANNED INTUBATION", "outOfOrUnplannedIntubation", "SET_OF_CODES", "205", "44", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("423", "CONGESTIVE HEART FAILURE PREOP", "congestiveHeartFailurePreop", "SET_OF_CODES", "207", "29", "", List.of("0:N CARD DX, CHF, OR SX", "1:Y CARD DX/CHF, N SX", "2:Y CARD DX/CHF, Y MILD SX", "3:Y CARD DX/CHF, Y MARKED SX", "4:Y CARD DX/CHF, Y SX AT REST", "5:N CARD DX/CHF, SX UNKNOWN", "6:Y CARD DX/CHF, SX UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("430", "CARDIAC RISK PREOP COMMENTS", "cardiacRiskPreopComments", "STRING", "206.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("431", "CARDIAC RESOURCE DATA COMMENTS", "cardiacResourceDataComments", "STRING", "206.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("439", "BATISTA PROCEDURE USED (Y/N)", "batistaProcedureUsedYN", "SET_OF_CODES", "207", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("440", "CARDIAC CATHETERIZATION DATE", "cardiacCatheterizationDate", "DATE_FM", "207", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("441", "MINIMALLY INVASIVE PROC (Y/N)", "minimallyInvasiveProcYN", "SET_OF_CODES", "207", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("442", "EMPLOYMENT STATUS PREOPERATIVE", "employmentStatusPreoperative", "SET_OF_CODES", "208", "18", "", List.of("1:EMPLOYED FULL TIME", "2:EMPLOYED PART TIME", "3:NOT EMPLOYED", "4:SELF EMPLOYED", "5:RETIRED", "6:ACTIVE MILITARY DUTY", "9:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("443", "INTRAOP DISSEMINATED CANCER", "intraopDisseminatedCancer", "SET_OF_CODES", "200.1", "4", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("444", "PREOPERATIVE ANION GAP", "preoperativeAnionGap", "STRING", "203", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("444.1", "PREOP ANION GAP, DATE", "preopAnionGapDate", "DATE_FM", "204", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445", "HIGHEST ANION GAP", "highestAnionGap", "STRING", "203", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("445.1", "HIGH ANION GAP, DATE", "highAnionGapDate", "DATE_FM", "204", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("446", "INTRAOPERATIVE ASCITES", "intraoperativeAscites", "SET_OF_CODES", "200.1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("447", "CLOSTRIDIUM DIFFICILE COLITIS", "clostridiumDifficileColitis", "SET_OF_CODES", "205", "39", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("448", "POSTOP ATRIAL FIBRILLATION", "postopAtrialFibrillation", "SET_OF_CODES", "205", "40", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("450", "TOTAL ISCHEMIC TIME", "totalIschemicTime", "NUMBER", "206", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("451", "TOTAL CPB TIME", "totalCpbTime", "NUMBER", "206", "37", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("452", "OBSERVATION ADMISSION DATE", "observationAdmissionDate", "STRING", "208.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("453", "OBSERVATION DISCHARGE DATE", "observationDischargeDate", "STRING", "208.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("454", "OBSERVATION TREATING SPECIALTY", "observationTreatingSpecialty", "POINTER", "208.1", "3", "42.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("455", "HIGHEST SERUM TROPONIN I", "highestSerumTroponinI", "STRING", "203", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("455.1", "HIGH SERUM TROPONIN I, DATE", "highSerumTroponinIDate", "DATE_FM", "204", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("456", "HIGHEST SERUM TROPONIN T", "highestSerumTroponinT", "STRING", "203", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("456.1", "HIGH SERUM TROPONIN T, DATE", "highSerumTroponinTDate", "DATE_FM", "204", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("457", "HDL (CARDIAC)", "hdlCardiac", "STRING", "201", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("457.1", "HDL, DATE", "hdlDate", "STRING", "202", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("458", "SERUM TRIGLYCERIDE (CARDIAC)", "serumTriglycerideCardiac", "STRING", "201", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("458.1", "SERUM TRIGLYCERIDE, DATE (CAR)", "serumTriglycerideDateCar", "STRING", "202", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("459", "SERUM POTASSIUM (CARDIAC)", "serumPotassiumCardiac", "STRING", "201", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("459.1", "SERUM POTASSIUM, DATE(CARDIAC)", "serumPotassiumDateCardiac", "STRING", "202", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460", "SERUM BILIRUBIN (CARDIAC)", "serumBilirubinCardiac", "STRING", "201", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("460.1", "SERUM BILIRUBIN, DATE (CARD)", "serumBilirubinDateCard", "STRING", "202", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("461", "LDL (CARDIAC)", "ldlCardiac", "STRING", "201", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("461.1", "LDL, DATE (CARDIAC)", "ldlDateCardiac", "STRING", "202", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("462", "TOTAL CHOLESTEROL (CARDIAC)", "totalCholesterolCardiac", "STRING", "201", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("462.1", "TOTAL CHOLESTEROL, DATE", "totalCholesterolDate", "STRING", "202", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("463", "*HYPERTENSION", "hypertension", "SET_OF_CODES", "206", "38", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("464", "*NUMBER WITH RADIAL ARTERY", "numberWithRadialArtery", "NUMBER", "207", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("465", "*NUMBER WITH OTHER ARTERY", "numberWithOtherArtery", "NUMBER", "207", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("466", "TRACHEOSTOMY", "tracheostomy", "SET_OF_CODES", "206", "39", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("467", "NEW MECHANICAL CIRCULATORY", "newMechanicalCirculatory", "SET_OF_CODES", "206", "40", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("468", "INCISION TYPE", "incisionType", "SET_OF_CODES", "207", "26", "", List.of("FS:FULL STERNOTOMY", "FT:FULL THORACOTOMY", "LP:LIMITED PARASTERNAL APPROACH", "LS:LIMITED STERNOTOMY", "LT:LIMITED THORACOTOMY", "OL:OTHER LIMITED SURG APPROACH", "NS:NO STUDY/UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("469", "CONVERT FROM OFF PUMP TO CPB", "convertFromOffPumpToCpb", "SET_OF_CODES", "207", "27", "", List.of("1:NO (began off-pump/ stayed off-pump)", "2:YES-PLANNED", "3:YES-UNPLANNED", "4:YES-UNKNOWN IF PLANNED", "5:NA (began on-pump/ stayed on-pump)", "NS:NO STUDY/UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("470", "D/T PATIENT EXTUBATED", "dTPatientExtubated", "STRING", "208", "22", "", List.of(), false));
  }

  private static void addFields_130_7(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("471", "D/T PATIENT DISCH FROM ICU", "dTPatientDischFromIcu", "STRING", "208", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("472", "*CARDIAC SURG PERFORMED NON-VA", "cardiacSurgPerformedNonVa", "SET_OF_CODES", "206", "41", "", List.of("Y:YES", "N:NO", "NS:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("473", "HOMELESS", "homeless", "SET_OF_CODES", "209", "1", "", List.of("Y:YES", "N:NO", "NS:NO STUDY/UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("474", "PREOP CIRCULATORY DEVICE", "preopCirculatoryDevice", "SET_OF_CODES", "209", "2", "", List.of("N:NONE", "I:IABP", "V:VAD (includes BIVAD)", "A:ARTIFICIAL HEART", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("475", "*DIABETES (CARDIAC)", "diabetesCardiac", "SET_OF_CODES", "209", "3", "", List.of("N:NO", "D:DIET", "O:ORAL", "I:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("476", "PROCEDURE TYPE", "procedureType", "SET_OF_CODES", "209", "4", "", List.of("C:CATH", "I:IVUS", "B:BOTH/COMBINATION", "NS:NO STUDY/UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("477", "AORTIC STENOSIS", "aorticStenosis", "SET_OF_CODES", "209", "5", "", List.of("0:NONE/TRIVIAL", "1:MILD", "2:MODERATE", "3:SEVERE", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("478", "RE-DO LAD STENOSIS", "reDoLadStenosis", "STRING", "209", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("479", "RE-DO RT CORONARY STENOSIS", "reDoRtCoronaryStenosis", "STRING", "209", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("480", "RE-DO CIRCUMFLEX STENOSIS", "reDoCircumflexStenosis", "STRING", "209", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("481", "BRIDGE TO TRANSPLANT/DEVICE", "bridgeToTransplantDevice", "SET_OF_CODES", "209", "9", "", List.of("Y:YES", "N:NONE", "B:BRIDGE TO TRANSPLANT", "D:DESTINATION THERAPY"), false));
    list.add(new FileManDD.FieldSpec("482", "*MAZE PROCEDURE", "mazeProcedure", "SET_OF_CODES", "209", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("483", "*TMR", "tmr", "SET_OF_CODES", "209", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("484", "*OTHER CARDIAC PROCEDURES-LIST", "otherCardiacProceduresList", "STRING", "209.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("485", "PRIOR HEART SURGERY", "priorHeartSurgery", "STRING", "206", "42", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("486", "GASTROINTESTINAL (Y/N)", "gastrointestinalYN", "SET_OF_CODES", "200.1", "1", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("487", "PREOPERATIVE INR", "preoperativeInr", "STRING", "201", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("487.1", "PREOPERATIVE INR, DATE", "preoperativeInrDate", "DATE_FM", "202", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("488", "ORGAN/SPACE SSI", "organSpaceSsi", "SET_OF_CODES", "205", "37", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("489", "OTHER WOUND OCCURRENCE", "otherWoundOccurrence", "POINTER", "205", "38", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec("490", "*REPEAT VENTILATOR W/IN 30 DAY", "repeatVentilatorWIn30Day", "SET_OF_CODES", "209", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("491", "OTHER NON-CT PROCEDURES", "otherNonCtProcedures", "STRING", "209.2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("492", "PREOP FUNCT. HEALTH STATUS", "preopFunctHealthStatus", "SET_OF_CODES", "200.1", "2", "", List.of("1:INDEPENDENT", "2:PARTIALLY DEPENDENT", "3:TOTALLY DEPENDENT", "4:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("493", "*PULMONARY VALVE PROCEDURE", "pulmonaryValveProcedure", "SET_OF_CODES", "207", "28", "", List.of("N:NONE", "M:MECHANICAL", "S:STENTED BIOPROSTHETIC", "B:STENTLESS BIOPROSTHETIC", "H:HOMOGRAFT", "PR:PRIMARY REPAIR", "PA:PRIMARY REPAIR & ANNULOPLASTY DEVICE", "AN:ANNULOPLASTY DEVICE ALONE", "AU:AUTOGRAFT (ROSS)", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("500", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "PFSS", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("502", "*OTHER CARDIAC PROCEDURES (Y/N)", "otherCardiacProceduresYN", "SET_OF_CODES", "209", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("504", "HEMOGLOBIN A1C", "hemoglobinA1c", "STRING", "201", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("504.1", "HEMOGLOBIN A1C, DATE", "hemoglobinA1cDate", "STRING", "202.1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("505", "*ENDOVASCULAR REPAIR", "endovascularRepair", "SET_OF_CODES", "207.1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("506", "HAIR REMOVAL METHOD", "hairRemovalMethod", "SET_OF_CODES", "VER", "6", "", List.of("C:CLIPPER", "D:DEPILATORY", "N:NO HAIR REMOVED", "P:PATIENT REMOVED OWN HAIR", "S:SHAVING", "U:NOT DOCUMENTED", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("507", "BNP", "bnp", "STRING", "201", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("507.1", "BNP DATE", "bnpDate", "STRING", "202.1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("508", "HAIR REMOVAL COMMENTS", "hairRemovalComments", "WORD_PROCESSING", "49", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("509", "PREOP ATRIAL FIBRILLATION", "preopAtrialFibrillation", "SET_OF_CODES", "208", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("510", "*CURRENT SMOKER (CARDIAC)", "currentSmokerCardiac", "SET_OF_CODES", "200.1", "5", "", List.of("1:NEVER A SMOKER", "2:WITHIN 2 WEEKS OF SURGERY", "3:2 WEEKS TO 3 MONTHS PRIOR TO SURGERY", "4:>3 MONTHS PRIOR TO SURGERY (REMOTE SMOKER)"), false));
    list.add(new FileManDD.FieldSpec("512", "*MAZE PROCEDURE", "mazeProcedure2", "SET_OF_CODES", "209", "14", "", List.of("N:NO MAZE PERFORMED", "F:FULL MAZE", "M:MINI MAZE"), false));
    list.add(new FileManDD.FieldSpec("513", "SURGERY CONSULT DATE", "surgeryConsultDate", "STRING", "209", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("515", "PRIMARY CAUSE FOR DELAY", "primaryCauseForDelay", "SET_OF_CODES", "209", "16", "", List.of("RL:RESOURCE LIMITATION", "PH:PATIENT HEALTH", "PP:PATIENT PREFERENCE", "O:OTHER", "NS:NO STUDY/UNKNOWN", "N:NONE"), false));
    list.add(new FileManDD.FieldSpec("516", "SURGERY CONSULT REQUESTED", "surgeryConsultRequested", "STRING", "209", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("517", "TOBACCO USE", "tobaccoUse", "SET_OF_CODES", "200.1", "9", "", List.of("1:NEVER USED TOBACCO", "2:NO USE IN LAST 12 MOS", "3:CIGARETTES ONLY", "4:OTHER (NO CIGARETTES)", "5:CIGARETTES PLUS OTHER"), false));
    list.add(new FileManDD.FieldSpec("518", "TOBACCO USE TIMEFRAME", "tobaccoUseTimeframe", "SET_OF_CODES", "200.1", "10", "", List.of("1:WITHIN 2 WEEKS", "2:2 WKS TO 3 MOS", "3:3 TO 12 MONTHS", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("519", "DIABETES MELLITUS CHRONIC", "diabetesMellitusChronic", "SET_OF_CODES", "200.1", "11", "", List.of("1:NO", "2:DIET", "3:ORAL +/- NON-INSULIN INJ", "4:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("520", "DIABETES MELLITUS PREOP MGMT", "diabetesMellitusPreopMgmt", "SET_OF_CODES", "200.1", "12", "", List.of("1:NO", "2:DIET", "3:ORAL +/- NON-INSULIN INJ", "4:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("521", "CVD REPAIR/OBSTRUCTION", "cvdRepairObstruction", "SET_OF_CODES", "200.1", "13", "", List.of("0:NO CVD", "1:YES - NO SURGICAL REPAIR", "2:YES - PRIOR SURGICAL REPAIR"), false));
    list.add(new FileManDD.FieldSpec("522", "HISTORY OF CVD", "historyOfCvd", "SET_OF_CODES", "200.1", "14", "", List.of("0:NO CVD", "1:HISTORY OF TIA'S", "2:CVA/STROKE - NO NEURO DEFICIT", "3:CVA/STROKE W/ NEURO DEFICIT"), false));
    list.add(new FileManDD.FieldSpec("600", "CONFIRM PATIENT IDENTITY", "confirmPatientIdentity", "SET_OF_CODES", "VER", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("601", "PROCEDURE TO BE PERFORMED", "procedureToBePerformed", "SET_OF_CODES", "VER", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("602", "SITE OF PROCEDURE", "siteOfProcedure", "SET_OF_CODES", "VER", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("603", "CONFIRM VALID CONSENT", "confirmValidConsent", "SET_OF_CODES", "VER", "10", "", List.of("Y:YES", "N:NO", "1:YES, i-MED", "2:YES, PAPER", "3:YES, TELEPHONE", "4:NO, EMERGENCY", "5:NO, NOT EMERGENCY"), false));
    list.add(new FileManDD.FieldSpec("604", "CONFIRM PATIENT POSITION", "confirmPatientPosition", "SET_OF_CODES", "VER", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("605", "MARKED SITE CONFIRMED", "markedSiteConfirmed2", "SET_OF_CODES", "VER", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("606", "PREOPERATIVE IMAGES CONFIRMED", "preoperativeImagesConfirmed", "SET_OF_CODES", "VER", "13", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("607", "CORRECT MEDICAL IMPLANTS", "correctMedicalImplants", "SET_OF_CODES", "VER", "14", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("608", "ANTIBIOTIC PROPHYLAXIS", "antibioticProphylaxis", "SET_OF_CODES", "VER", "15", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE", "NI:NOT INDICATED"), false));
    list.add(new FileManDD.FieldSpec("609", "APPROPRIATE DVT PROPHYLAXIS", "appropriateDvtProphylaxis", "SET_OF_CODES", "VER", "16", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE", "NI:NOT INDICATED"), false));
    list.add(new FileManDD.FieldSpec("610", "BLOOD AVAILABILITY", "bloodAvailability", "SET_OF_CODES", "VER", "17", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE", "NI:NOT INDICATED"), false));
    list.add(new FileManDD.FieldSpec("611", "AVAILABILITY OF SPECIAL EQUIP", "availabilityOfSpecialEquip", "SET_OF_CODES", "VER", "18", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("612", "ORIGINAL DESIRED DATE", "originalDesiredDate", "DATE_FM", ".9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("613", "D/T OF DESIRED PROCEDURE DATE", "dTOfDesiredProcedureDate", "DATE_FM", ".9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("614", "ORIGINAL SCHEDULED DATE", "originalScheduledDate", "DATE_FM", ".9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("615", "D/T OF SCHEDULED DATE ENTRY", "dTOfScheduledDateEntry", "DATE_FM", ".9", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("616", "DESIRED PROCEDURE DATE", "desiredProcedureDate", "DATE_FM", ".9", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("617", "SCHEDULED DATE", "scheduledDate", "DATE_FM", ".9", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("618", "POSITIVE DRUG SCREENING", "positiveDrugScreening", "SET_OF_CODES", "200", "55", "", List.of("Y:YES", "N:NO", "NA:NA", "1:NOT DONE", "2:NEGATIVE RESULT", "3:POS NOT Rx", "4:POS Rx"), false));
    list.add(new FileManDD.FieldSpec("619", "IMMED USE-CONTAMINATION", "immedUseContamination", "NUMBER", "52", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("620", "IMMED USE-SPS/OR MGT ISSUE", "immedUseSpsOrMgtIssue", "NUMBER", "52", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("621", "IMMED USE-EMERGENCY CASE", "immedUseEmergencyCase", "NUMBER", "52", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("622", "IMMED USE-NO BETTER OPTION", "immedUseNoBetterOption", "NUMBER", "52", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("623", "IMMED USE-LOANER INSTRUMENT", "immedUseLoanerInstrument", "NUMBER", "52", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("624", "IMMED USE-DECONTAMINATION", "immedUseDecontamination", "NUMBER", "52", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("630", "POSSIBLE ITEM RETENTION", "possibleItemRetention", "SET_OF_CODES", "25", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("633", "WOUND SWEEP", "woundSweep", "SET_OF_CODES", "25", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("635", "WOUND SWEEP COMMENTS", "woundSweepComments", "WORD_PROCESSING", "53", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("636", "INTRA-OPERATIVE X-RAY", "intraOperativeXRay", "SET_OF_CODES", "25", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("637", "INTRA-OPERATIVE X-RAY COMMENTS", "intraOperativeXRayComments", "WORD_PROCESSING", "54", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("638", "LATERALITY OF PROCEDURE", "lateralityOfProcedure", "SET_OF_CODES", "OP", "5", "", List.of("1:NA", "2:LEFT", "3:RIGHT", "4:BILATERAL"), false));
    list.add(new FileManDD.FieldSpec("639", "REPORT GIVEN TO", "reportGivenTo", "POINTER", "25", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("640", "PCI", "pci2", "SET_OF_CODES", "200", "56", "", List.of("1:NONE", "2:<12 HRS OF SURG", "3:>12 HRS - 7 DAYS", "4:>7 DAYS", "5:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("641", "HYPERTENSION", "hypertension2", "SET_OF_CODES", "200", "57", "", List.of("1:NO", "2:YES WITHOUT MED", "3:YES WITH MED", "4:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("642", "BLEEDING RISK DUE TO MED", "bleedingRiskDueToMed", "SET_OF_CODES", "200", "58", "", List.of("1:NO BLEEDING RISK MED", "2:CHRONIC ASPIRIN NOT D'C", "3:BLEEDING RISK MED D'C", "4:BLEEDING RISK MED NOT D'C", "N:NO BLEEDING RISK FROM MED", "Y:BLEEDING RISK MED NOT D'C"), false));
  }

  private static void addFields_130_8(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("643", "ANGINA TIMEFRAME", "anginaTimeframe", "SET_OF_CODES", "200", "59", "", List.of("1:NO ANGINA", "2:W/N 14 DAY OF SURGERY", "3:W/N 15-30 DAYS OF SURGERY", "4:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("644", "SYMPTOMATIC UTI", "symptomaticUti", "SET_OF_CODES", "205", "42", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("645", "*MECHANICAL VENT W/N 30 DAYS", "mechanicalVentWN30Days", "SET_OF_CODES", "205", "43", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("647", "ORGANS TO BE TRANSPLANTED", "organsToBeTransplanted", "MULTIPLE", "63", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("648", "UNOS NUMBER", "unosNumber", "STRING", "VER1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("649", "DONOR SEROLOGY HCV", "donorSerologyHcv", "SET_OF_CODES", "VER1", "3", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("650", "DONOR SEROLOGY HBV", "donorSerologyHbv", "SET_OF_CODES", "VER1", "4", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("651", "DONOR SEROLOGY CMV", "donorSerologyCmv", "SET_OF_CODES", "VER1", "5", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("652", "DONOR SEROLOGY HIV", "donorSerologyHiv", "SET_OF_CODES", "VER1", "6", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("653", "DONOR ABO TYPE", "donorAboType", "SET_OF_CODES", "VER1", "7", "", List.of("1:A RH(+)", "2:A RH(-)", "3:B RH(+)", "4:B RH(-)", "5:AB RH(+)", "6:AB RH(-)", "7:O RH(+)", "8:O RH(-)"), false));
    list.add(new FileManDD.FieldSpec("654", "RECIPIENT ABO TYPE", "recipientAboType", "SET_OF_CODES", "VER1", "8", "", List.of("1:A RH(+)", "2:A RH(-)", "3:B RH(+)", "4:B RH(-)", "5:AB RH(+)", "6:AB RH(-)", "7:O RH(+)", "8:O RH(-)"), false));
    list.add(new FileManDD.FieldSpec("655", "BLOOD BANK ABO VERIFICATION", "bloodBankAboVerification", "SET_OF_CODES", "VER1", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("656", "OR ABO VERIFICATION (Y/N)", "orAboVerificationYN", "SET_OF_CODES", "VER1", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("657", "SURGEON VERIFYING UNET", "surgeonVerifyingUnet", "POINTER", "VER1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("658", "ORGAN VER PRE-ANESTHESIA", "organVerPreAnesthesia", "SET_OF_CODES", "VER1", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("659", "SURGEON VER DONOR ORG PRE-ANES", "surgeonVerDonorOrgPreAnes", "POINTER", "VER1", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("660", "ORGAN VER PRE-TRANSPLANT", "organVerPreTransplant", "SET_OF_CODES", "VER1", "14", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("661", "PALLIATION", "palliation", "SET_OF_CODES", ".1", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("662", "IMPAIRED COGNITIVE FUNCTION", "impairedCognitiveFunction", "SET_OF_CODES", "210", "1", "", List.of("0:NONE-NO IMPAIRMENT", "1:YES-DOCUMENTED HISTORY", "2:YES-DOCUMENTED AND DECLINING", "3:NO DOCUMENTATION"), false));
    list.add(new FileManDD.FieldSpec("663", "DONOR VESSEL USAGE", "donorVesselUsage", "SET_OF_CODES", "VER1", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("664", "DONOR VESSEL UNOS ID", "donorVesselUnosId", "MULTIPLE", "57", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("665", "DONOR VESSEL DISPOSITION", "donorVesselDisposition", "SET_OF_CODES", "VER1", "16", "", List.of("N:NO DONOR VESSELS RECEIVED", "D:DISCARDED", "R:RETURNED TO OPO", "S:STORED", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("666", "LIVER DISEASE/CIRRHOSIS", "liverDiseaseCirrhosis", "SET_OF_CODES", "210", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("667", "SLEEP APNEA-COMPLIANCE", "sleepApneaCompliance", "SET_OF_CODES", "200.1", "15", "", List.of("1:NIGHTLY", "2:> OR EQUAL 4 TIMES A WEEK", "3:< 4 TIMES A WEEK", "4:NOT DOCUMENTED"), false));
    list.add(new FileManDD.FieldSpec("668", "IMMUNOCOMPROMISED STATE PREOP", "immunocompromisedStatePreop", "SET_OF_CODES", "210", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("669", "PULMONARY HTN", "pulmonaryHtn", "SET_OF_CODES", "210", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("670", "RESIDENCE 30 DAYS PREOP", "residence30DaysPreop", "SET_OF_CODES", "210", "5", "", List.of("1:HOME", "2:ACUTE CARE FACILITY", "3:LONG TERM CARE", "4:HOMELESS", "5:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("671", "AMBULATION DEVICE PREOP", "ambulationDevicePreop", "SET_OF_CODES", "210", "6", "", List.of("1:AMBULATES W/OUT ASSISTIVE DEVICE", "2:AMBULATES WITH CANE OR WALKER", "3:USES MANUAL WHEELCHAIR INDEPENDENTLY", "4:DOES NOT AMBULATE OR USE MANUAL WHEELCHAIR INDEPENDENTLY"), false));
    list.add(new FileManDD.FieldSpec("672", "NUTRITIONAL SUPPLEMENT PREOP", "nutritionalSupplementPreop", "SET_OF_CODES", "210", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("673", "HISTORY OF CANCER DIAGNOSIS", "historyOfCancerDiagnosis", "SET_OF_CODES", "210", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("674", "HX RAD RX PLANNED SURG FIELD", "hxRadRxPlannedSurgField", "SET_OF_CODES", "210", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("675", "PRIOR INFEC/INFLAM SURG FIELD", "priorInfecInflamSurgField", "SET_OF_CODES", "210", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("676", "HX DEEP VEIN THROMBOSIS", "hxDeepVeinThrombosis", "SET_OF_CODES", "210", "11", "", List.of("1:NEITHER DVT NOR PE", "2:DVT WITHOUT PE", "3:PE WITHOUT DVT", "4:BOTH DVT AND PE"), false));
    list.add(new FileManDD.FieldSpec("677", "PRIOR SURG SAME OP FIELD", "priorSurgSameOpField", "SET_OF_CODES", "210", "12", "", List.of("0:NO PREVIOUS SURGERIES", "1:1 PREVIOUS SURGERY", "2:2 PREVIOUS SURGERIES", "3:3 PREVIOUS SURGERIES", "4:4 PREVIOUS SURGERIES", "5:5 PREVIOUS SURGERIES", "6:>5 PREVIOUS SURGERIES"), false));
    list.add(new FileManDD.FieldSpec("680", "SPECIAL EQUIPMENT", "specialEquipment", "MULTIPLE", "58", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("681", "PLANNED IMPLANTS", "plannedImplants", "MULTIPLE", "59", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("682", "SPECIAL SUPPLIES", "specialSupplies", "MULTIPLE", "60", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("683", "SPECIAL INSTRUMENTS", "specialInstruments", "MULTIPLE", "61", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("684", "PHARMACY ITEMS", "pharmacyItems", "MULTIPLE", "62", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("685", "DC/REL DESTINATION", "dcRelDestination", "SET_OF_CODES", "210", "14", "", List.of("1:HOME", "2:ACUTE CARE FACIL VA/NON-VA", "3:EXTENDED CARE FACIL (NON-REHAB)", "4:REHABILITATION CENTER", "5:SHELTER/TRANSITIONAL HOUSING", "6:PATIENT DEATH", "7:OTHER"), false));
    list.add(new FileManDD.FieldSpec("686", "AORTIC REGURGITATION", "aorticRegurgitation", "SET_OF_CODES", "211", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("687", "INJURY TO ADJACENT ORGAN", "injuryToAdjacentOrgan", "SET_OF_CODES", "211", "2", "", List.of("0:NO", "1:YES, WITH INTERVENTION", "2:YES, WITH NO INTERVENTION REQ"), false));
    list.add(new FileManDD.FieldSpec("688", "STOMA COMPLICATIONS", "stomaComplications", "SET_OF_CODES", "211", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("689", "NON-UNION", "nonUnion", "SET_OF_CODES", "211", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("690", "IMPLANT INFECTIONS", "implantInfections", "SET_OF_CODES", "211", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("691", "CHYLE/LYMPH LEAK", "chyleLymphLeak", "SET_OF_CODES", "211", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("692", "ANASTOMOTIC LEAK", "anastomoticLeak", "SET_OF_CODES", "211", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("693", "FISTULA", "fistula", "SET_OF_CODES", "211", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("694", "NECROTIZING SOFT TISS INFECT", "necrotizingSoftTissInfect", "SET_OF_CODES", "211", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("695", "OTHER BLOOD PRODUCT UNITS", "otherBloodProductUnits", "SET_OF_CODES", "211", "10", "", List.of("0:NONE", "1:PLATELETS", "2:FRESH FROZEN PLASMA", "3:PLASMA AND PLATELETS", "4:ANY OTHER COMBINATION", "5:ANY OTHER BLOOD PRODUCT"), false));
    list.add(new FileManDD.FieldSpec("696", "PRESSORS USED INTRAOP", "pressorsUsedIntraop", "SET_OF_CODES", "211", "11", "", List.of("0:NO", "1:YES-BOLUS", "2:YES-CONTINUOUS INFUSION"), false));
    list.add(new FileManDD.FieldSpec("697", "MITRAL STENOSIS", "mitralStenosis", "SET_OF_CODES", "211", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("698", "PCI INTERVENTION", "pciIntervention", "SET_OF_CODES", "211", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("699", "ATRIAL ARRHYTHMIAS", "atrialArrhythmias", "SET_OF_CODES", "211", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("700", "HEAD OR NECK CANCER", "headOrNeckCancer", "SET_OF_CODES", "211", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("701", "MACULAR DEGENERATION", "macularDegeneration", "SET_OF_CODES", "211", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("702", "GLAUCOMA", "glaucoma", "SET_OF_CODES", "211", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("704", "HX RETINAL DETACHMENT", "hxRetinalDetachment", "SET_OF_CODES", "211", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("705", "AXIAL LEN/ANTERIOR CHAM DEP", "axialLenAnteriorChamDep", "SET_OF_CODES", "211", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("706", "CORNEAL GUTTAE/FUCHS ENDO", "cornealGuttaeFuchsEndo", "SET_OF_CODES", "211", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("707", "DIABETIC RETINOPATHY", "diabeticRetinopathy", "SET_OF_CODES", "211", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("708", "COMPLEX CATARACT", "complexCataract", "SET_OF_CODES", "211", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("709", "STATIN 30 DAYS PREOP", "statin30DaysPreop", "SET_OF_CODES", "211", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("710", "IPSILAT CORTICAL EVENT PREOP", "ipsilatCorticalEventPreop", "SET_OF_CODES", "211", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("711", "PREOP MODIFIED RANKIN SCORE", "preopModifiedRankinScore", "NUMBER", "211", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("712", "CAROTID SUR ANATOMIC HIGH RISK", "carotidSurAnatomicHighRisk", "SET_OF_CODES", "211", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("713", "BYPASS CRITICAL LIMB ISCHEMIA", "bypassCriticalLimbIschemia", "SET_OF_CODES", "211", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("715", "ENDOLEAK AT COMPLETION", "endoleakAtCompletion", "SET_OF_CODES", "211", "30", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("716", "HIGH HEART RATE 6HRS PREOP", "highHeartRate6hrsPreop", "NUMBER", "211", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("717", "HIGH HEART RATE INTRAOP", "highHeartRateIntraop", "NUMBER", "211", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("718", "LOW ARTERIAL PRESS 6HRS PREOP", "lowArterialPress6hrsPreop", "NUMBER", "211", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("719", "HIGH LACTIC ACID 6HRS PREOP", "highLacticAcid6hrsPreop", "NUMBER", "211", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("720", "HIGH LACTIC ACID INTRAOP", "highLacticAcidIntraop", "NUMBER", "VERD", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("721", "LOWEST PH 6HRS PREOP", "lowestPh6hrsPreop", "NUMBER", "VERD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("722", "LOWEST PH INTRAOP", "lowestPhIntraop", "NUMBER", "211", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("723", "LOW ARTERIAL PRESS INTRAOP", "lowArterialPressIntraop", "NUMBER", "211", "36", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("724", "OLIGURIA <60CC/2HRS 6HRS PREOP", "oliguria60cc2hrs6hrsPreop", "SET_OF_CODES", "211", "37", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("725", "OLIGURIA URINE OUTPUT INTRAOP", "oliguriaUrineOutputIntraop", "SET_OF_CODES", "211", "38", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("726", "LOWEST BICARBONATE 6HRS PREOP", "lowestBicarbonate6hrsPreop", "NUMBER", "VERD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("727", "LOWEST BICARBONATE INTRAOP", "lowestBicarbonateIntraop", "NUMBER", "211", "39", "", List.of(), false));
  }

  private static void addFields_130_9(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("728", "UNITS TRANSFUSED 6HRS PREOP", "unitsTransfused6hrsPreop", "NUMBER", "211", "40", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("729", "VASOPRESSOR USAGE AT OR ENTRY", "vasopressorUsageAtOrEntry", "SET_OF_CODES", "211", "41", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("730", "CARDIAC ARREST 24HRS PREOP", "cardiacArrest24hrsPreop", "SET_OF_CODES", "211", "42", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("731", "DIC 6HRS PREOP", "dic6hrsPreop", "SET_OF_CODES", "211", "43", "", List.of("1:SCORE <5", "2:SCORE > OR EQUAL 5"), false));
    list.add(new FileManDD.FieldSpec("732", "HYPOXEMIA W/IN 6HRS PREOP", "hypoxemiaWIn6hrsPreop", "SET_OF_CODES", "211", "44", "", List.of("1:NOT MEASURED", "2:PAO2/FIO2 < 200", "3:PAO2/FIO2 200-249", "4:PAO2/FIO2 250-299", "5:PAO2/FIO2 > 300"), false));
    list.add(new FileManDD.FieldSpec("733", "ENDOLEAK AT FOLLOW-UP", "endoleakAtFollowUp", "SET_OF_CODES", "211", "45", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("734", "CARDIAC ARREST INTRAOP", "cardiacArrestIntraop", "SET_OF_CODES", "211", "46", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("735", "FLOPPY IRIS INTRAOP", "floppyIrisIntraop", "SET_OF_CODES", "211", "47", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("736", "PREOP VISUAL ACUITY", "preopVisualAcuity", "SET_OF_CODES", "211", "48", "", List.of("1:20/20 OR BETTER", "2:> 20/20 - 20/50", "3:> 20/50 - 20/100", "4:> 20/100 - 20/200", "5:> 20/200", "6:HAND MOTION", "7:LIGHT PERCEPTION", "8:NO LIGHT PERCEPTION"), false));
    list.add(new FileManDD.FieldSpec("737", "POSTOP VISUAL ACUITY", "postopVisualAcuity", "SET_OF_CODES", "211", "49", "", List.of("1:20/20 OR BETTER", "2:> 20/20 - 20/50", "3:> 20/50 - 20/100", "4:> 20/100 - 20/200", "5:> 20/200", "6:HAND MOTION", "7:LIGHT PERCEPTION", "8:NO LIGHT PERCEPTION"), false));
    list.add(new FileManDD.FieldSpec("738", "ENDOPHTHALMITIS TYPE", "endophthalmitisType", "SET_OF_CODES", "211", "50", "", List.of("0:NO ENDOPHTHALMITIS", "1:BACTERIAL", "2:TASS"), false));
    list.add(new FileManDD.FieldSpec("739", "CYSTOID MACULAR EDEMA", "cystoidMacularEdema", "SET_OF_CODES", "211", "51", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("740", "DISLOCATION OF OPERATIVE JOINT", "dislocationOfOperativeJoint", "SET_OF_CODES", "211", "52", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("741", "PERIPROSTHETIC FRACTURES", "periprostheticFractures", "SET_OF_CODES", "211", "53", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("742", "D/T PAT ARRIVES HOSP DAY SURG", "dTPatArrivesHospDaySurg", "DATE_FM", "211", "54", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("743", "D/T PAT LEAVES HOSP DAY SURG", "dTPatLeavesHospDaySurg", "DATE_FM", "211", "55", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("744", "KIDNEY DONOR PROFILE INDEX", "kidneyDonorProfileIndex", "NUMBER", "211", "56", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("745", "EXPECTED POST TRANSPLANT INDEX", "expectedPostTransplantIndex", "NUMBER", "211", "57", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("746", "BLOOD BANK ABO VER COMMENTS", "bloodBankAboVerComments", "STRING", "VER1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("747", "D/T BLOOD BANK ABO VERIF", "dTBloodBankAboVerif", "DATE_FM", "VER1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("748", "OR ABO VER COMMENTS", "orAboVerComments", "STRING", "VER1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("749", "D/T OR ABO VERIF", "dTOrAboVerif", "DATE_FM", "VER1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("750", "UNET VERIF BY SURGEON (Y/N)", "unetVerifBySurgeonYN", "SET_OF_CODES", "VER1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("751", "SURGEON VER ORGAN PRE-ANES", "surgeonVerOrganPreAnes", "POINTER", "VER1", "23", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("752", "DONOR ORG VER PRE-ANES", "donorOrgVerPreAnes", "SET_OF_CODES", "VER1", "24", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("753", "SURGEON VER ORG PRE-TRANSPLANT", "surgeonVerOrgPreTransplant", "POINTER", "VER1", "25", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "AIRWAY INDEX", "airwayIndex", "SET_OF_CODES", ".3", "9", "", List.of("1:1. INDEX LESS THAN OR EQUAL TO 0", "2:2. INDEX > 0 AND LESS THAN OR EQUAL TO 2", "3:3. INDEX > 2 AND LESS THAN OR EQUAL TO 3", "4:4. INDEX > 3 AND LESS THAN OR EQUAL TO 4", "5:5. INDEX GREATER THAN 4"), false));
    list.add(new FileManDD.FieldSpec("901.1", "MALLAMPATI SCALE", "mallampatiScale", "SET_OF_CODES", ".3", "11", "", List.of("1:CLASS 1", "2:CLASS 2", "3:CLASS 3", "4:CLASS 4"), false));
    list.add(new FileManDD.FieldSpec("901.2", "MANDIBULAR SPACE", "mandibularSpace", "NUMBER", ".3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "DEATH UNRELATED/RELATED", "deathUnrelatedRelated", "SET_OF_CODES", ".4", "7", "", List.of("U:UNRELATED", "R:RELATED"), false));
    list.add(new FileManDD.FieldSpec("904", "REVIEW OF DEATH COMMENTS", "reviewOfDeathComments", "WORD_PROCESSING", "47", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("905", "READY TO TRANSMIT?", "readyToTransmit", "SET_OF_CODES", ".4", "2", "", List.of("R:READY", "T:TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("1000", "TIU OPERATIVE SUMMARY", "tiuOperativeSummary", "POINTER", "TIU", "1", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("1001", "TIU NURSE INTRAOP REPORT", "tiuNurseIntraopReport", "POINTER", "TIU", "2", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("1002", "TIU PROCEDURE REPORT (NON-OR)", "tiuProcedureReportNonOr", "POINTER", "TIU", "3", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("1003", "TIU ANESTHESIA REPORT", "tiuAnesthesiaReport", "POINTER", "TIU", "4", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("1004", "DICTATED SUMMARY EXPECTED", "dictatedSummaryExpected", "SET_OF_CODES", "TIU", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1005", "CPT ON NURSE REPORT", "cptOnNurseReport", "SET_OF_CODES", "TIU", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1006", "ICD ON NURSE REPORT", "icdOnNurseReport", "SET_OF_CODES", "TIU", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "ROBOTIC ASSISTANCE (Y/N)", "roboticAssistanceYN", "SET_OF_CODES", "OP", "3", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_130() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(761);
    addFields_130_0(list);
    addFields_130_1(list);
    addFields_130_2(list);
    addFields_130_3(list);
    addFields_130_4(list);
    addFields_130_5(list);
    addFields_130_6(list);
    addFields_130_7(list);
    addFields_130_8(list);
    addFields_130_9(list);
    return new FileManDD.FileSchema("130", "SURGERY", "^SRF(", List.copyOf(list));
  }

  private static void addFields_131_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FIELD IDENTIFIER", "fieldIdentifier", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "KEYS", "keys", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MODIFY LOCALLY", "modifyLocally", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "COMMENTS", "comments", "WORD_PROCESSING", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_131_0(list);
    return new FileManDD.FileSchema("131", "PERSON FIELD RESTRICTION", "^SRP(", List.copyOf(list));
  }

  private static void addFields_131_01_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_131_01() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_131_01_0(list);
    return new FileManDD.FileSchema("131.01", "SURGERY TRANSPORTATION DEVICES", "^SRO(131.01,", List.copyOf(list));
  }

  private static void addFields_131_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NUMBER", "number", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SURGICAL SPECIALTIES", "surgicalSpecialties", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_131_02_0(list);
    return new FileManDD.FileSchema("131.02", "SPECIAL INSTRUMENTS", "^SRO(131.02,", List.copyOf(list));
  }

  private static void addFields_131_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SIZE", "size", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "MODEL", "model", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VENDOR", "vendor", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SURGICAL SPECIALTIES", "surgicalSpecialties", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_131_04_0(list);
    return new FileManDD.FileSchema("131.04", "SPECIAL SUPPLIES", "^SRO(131.04,", List.copyOf(list));
  }

  private static void addFields_131_06_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DRUG NAME", "drugName", "POINTER", "0", "1", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOSE", "dose", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "DRUG COMMENTS", "drugComments", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SURGICAL SPECIALTIES", "surgicalSpecialties", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_06() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_131_06_0(list);
    return new FileManDD.FileSchema("131.06", "PHARMACY ITEMS", "^SRO(131.06,", List.copyOf(list));
  }

  private static void addFields_131_25_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURGICAL SPECIALTY", "surgicalSpecialty", "POINTER", "0", "1", "137.45", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OPERATION", "operation", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_25() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_131_25_0(list);
    return new FileManDD.FileSchema("131.25", "OPERATION TIMES", "^SRO(131.25,", List.copyOf(list));
  }

  private static void addFields_131_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NUMBER", "number", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "SURGICAL SPECIALTIES", "surgicalSpecialties", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_131_3_0(list);
    return new FileManDD.FileSchema("131.3", "SPECIAL EQUIPMENT", "^SRO(131.3,", List.copyOf(list));
  }

  private static void addFields_131_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "POINTER", "0", "1", "81", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_131_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_131_4_0(list);
    return new FileManDD.FileSchema("131.4", "CPT-SPINAL LEVEL", "^SRO(131.4,", List.copyOf(list));
  }

  private static void addFields_131_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SIZE", "size", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "MODEL", "model", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VENDOR", "vendor", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SURGICAL SPECIALTIES", "surgicalSpecialties", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_131_5_0(list);
    return new FileManDD.FileSchema("131.5", "PLANNED IMPLANT", "^SRO(131.5,", List.copyOf(list));
  }

  private static void addFields_131_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPOSITION", "disposition", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_131_6_0(list);
    return new FileManDD.FileSchema("131.6", "SURGERY DISPOSITION", "^SRO(131.6,", List.copyOf(list));
  }

  private static void addFields_131_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PERSON RESP.", "personResp", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TELEPHONE", "telephone", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REMARKS", "remarks", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SCHEDULE DATE", "scheduleDate", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "BLOCK SCHEDULE DATE", "blockScheduleDate", "MULTIPLE", "SS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SERVICE BLOCKOUT", "serviceBlockout", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "TYPE", "type", "POINTER", "2", "1", "134", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "CLEANING TIME", "cleaningTime", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "NORMAL DAILY SCHEDULE", "normalDailySchedule", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_131_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_131_7_0(list);
    return new FileManDD.FileSchema("131.7", "OPERATING ROOM", "^SRS(", List.copyOf(list));
  }

  private static void addFields_131_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UTILIZATION DATE", "utilizationDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "OPERATING ROOM", "operatingRoom", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SURGICAL SPECIALTY", "surgicalSpecialty", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_131_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_131_8_0(list);
    return new FileManDD.FileSchema("131.8", "SURGERY UTILIZATION", "^SRU(", List.copyOf(list));
  }

  private static void addFields_131_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VENDOR", "vendor", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MODEL", "model", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STERILE CODE", "sterileCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOT/SERIAL NO", "lotSerialNo", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STERILE RESP", "sterileResp", "SET_OF_CODES", "0", "7", "", List.of("M:MANUFACTURER", "SPD:SPD", "SUR:SURGERY"), false));
    list.add(new FileManDD.FieldSpec("6", "SIZE", "size", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QUANTITY", "quantity", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LOT NUMBER", "lotNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SERIAL NUMBER", "serialNumber", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_131_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_131_9_0(list);
    return new FileManDD.FileSchema("131.9", "PROSTHESIS", "^SRO(131.9,", List.copyOf(list));
  }

  private static void addFields_132_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "*MAJOR POSITION", "majorPosition", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CODE", "code", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_132() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_132_0(list);
    return new FileManDD.FileSchema("132", "SURGERY POSITION", "^SRO(132,", List.copyOf(list));
  }

  private static void addFields_132_05_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_132_05() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_132_05_0(list);
    return new FileManDD.FileSchema("132.05", "RESTRAINTS AND POSITIONAL AIDS", "^SRO(132.05,", List.copyOf(list));
  }

  private static void addFields_132_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CAUSE", "cause", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_132_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_132_4_0(list);
    return new FileManDD.FileSchema("132.4", "SURGICAL DELAY", "^SRO(132.4,", List.copyOf(list));
  }

  private static void addFields_132_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ASA CLASS", "asaClass", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PHYSICAL STATUS", "physicalStatus", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_132_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_132_8_0(list);
    return new FileManDD.FileSchema("132.8", "ASA CLASS", "^SRO(132.8,", List.copyOf(list));
  }

  private static void addFields_132_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ATTENDING CODE NAME", "attendingCodeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVE", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_132_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_132_9_0(list);
    return new FileManDD.FileSchema("132.9", "ATTENDING CODES", "^SRO(132.9,", List.copyOf(list));
  }

  private static void addFields_132_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_132_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_132_95_0(list);
    return new FileManDD.FileSchema("132.95", "ANESTHESIA SUPERVISOR CODES", "^SRO(132.95,", List.copyOf(list));
  }

  private static void addFields_133_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MAIL CODE FOR ANESTHESIA", "mailCodeForAnesthesia", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CANCEL IVS", "cancelIvs", "SET_OF_CODES", "0", "7", "", List.of("0:NOT CANCEL", "1:CANCEL"), false));
    list.add(new FileManDD.FieldSpec("8", "LATEST 30-READMISSION REPORT", "latest30ReadmissionReport", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CHIEF'S NAME", "chiefSName", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LOCK AFTER HOW MANY DAYS", "lockAfterHowManyDays", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "REQUEST DEADLINE", "requestDeadline", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "OR SCHEDULE DEVICES", "orScheduleDevices", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SCHEDULE CLOSE TIME", "scheduleCloseTime", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "VERSION NUMBER", "versionNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CARDIAC ASSESSMENT IN USE(Y/N)", "cardiacAssessmentInUseYN", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "LATEST CASE WORKLOAD REPORT", "latestCaseWorkloadReport", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ASK FOR RISK PREOP INFO", "askForRiskPreopInfo", "SET_OF_CODES", "0", "14", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "UPDATES TO PCE", "updatesToPce", "SET_OF_CODES", "0", "15", "", List.of("O:OUTPATIENT ONLY", "A:ALL CASES", "N:PCE NOT UPDATED"), false));
    list.add(new FileManDD.FieldSpec("18.5", "PCE UPDATE ACTIVATION DATE", "pceUpdateActivationDate", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ASK CLASSIFICATION QUESTIONS", "askClassificationQuestions", "SET_OF_CODES", "0", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "REQUEST CUTOFF FOR SUNDAY", "requestCutoffForSunday", "SET_OF_CODES", "2", "1", "", List.of("0:SCHEDULING NOT ALLOWED", "1:SATURDAY", "2:FRIDAY", "3:THURSDAY", "4:WEDNESDAY", "5:TUESDAY", "6:MONDAY"), false));
    list.add(new FileManDD.FieldSpec("21", "REQUEST CUTOFF FOR MONDAY", "requestCutoffForMonday", "SET_OF_CODES", "2", "2", "", List.of("0:SCHEDULING NOT ALLOWED", "1:SUNDAY", "2:SATURDAY", "3:FRIDAY", "4:THURSDAY", "5:WEDNESDAY", "6:TUESDAY"), false));
    list.add(new FileManDD.FieldSpec("22", "REQUEST CUTOFF FOR TUESDAY", "requestCutoffForTuesday", "SET_OF_CODES", "2", "3", "", List.of("0:SCHEDULING NOT ALLOWED", "1:MONDAY", "2:SUNDAY", "3:SATURDAY", "4:FRIDAY", "5:THURSDAY", "6:WEDNESDAY"), false));
    list.add(new FileManDD.FieldSpec("23", "REQUEST CUTOFF FOR WEDNESDAY", "requestCutoffForWednesday", "SET_OF_CODES", "2", "4", "", List.of("0:SCHEDULING NOT ALLOWED", "1:TUESDAY", "2:MONDAY", "3:SUNDAY", "4:SATURDAY", "5:FRIDAY", "6:THURSDAY"), false));
    list.add(new FileManDD.FieldSpec("24", "REQUEST CUTOFF FOR THURSDAY", "requestCutoffForThursday", "SET_OF_CODES", "2", "5", "", List.of("0:SCHEDULING NOT ALLOWED", "1:WEDNESDAY", "2:TUESDAY", "3:MONDAY", "4:SUNDAY", "5:SATURDAY", "6:FRIDAY"), false));
    list.add(new FileManDD.FieldSpec("25", "REQUEST CUTOFF FOR FRIDAY", "requestCutoffForFriday", "SET_OF_CODES", "2", "6", "", List.of("0:SCHEDULING NOT ALLOWED", "1:THURSDAY", "2:WEDNESDAY", "3:TUESDAY", "4:MONDAY", "5:SUNDAY", "6:SATURDAY"), false));
    list.add(new FileManDD.FieldSpec("26", "REQUEST CUTOFF FOR SATURDAY", "requestCutoffForSaturday", "SET_OF_CODES", "2", "7", "", List.of("0:SCHEDULING NOT ALLOWED", "1:FRIDAY", "2:THURSDAY", "3:WEDNESDAY", "4:TUESDAY", "5:MONDAY", "6:SUNDAY"), false));
    list.add(new FileManDD.FieldSpec("27", "HOLIDAY SCHEDULING ALLOWED", "holidaySchedulingAllowed", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "REQUIRED FIELDS FOR SCHEDULING", "requiredFieldsForScheduling", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "NURSE INTRAOP REPORT", "nurseIntraopReport", "SET_OF_CODES", "0", "6", "", List.of("0:PRINT TITLES WITH INFO ONLY", "1:PRINT ALL FIELD TITLES"), false));
    list.add(new FileManDD.FieldSpec("30", "OPERATION REPORT FORMAT", "operationReportFormat", "SET_OF_CODES", "0", "8", "", List.of("1:PRINT ALL FIELD TITLES", "0:PRINT TITLES WITH INFO ONLY"), false));
    list.add(new FileManDD.FieldSpec("31", "VASQIP 30 DAY FOLLOW-UP LETTER", "vasqip30DayFollowUpLetter", "WORD_PROCESSING", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LATEST QUARTERLY REPORT", "latestQuarterlyReport", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SURGICAL RESIDENTS (Y/N)", "surgicalResidentsYN", "SET_OF_CODES", "0", "19", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "HL7 V. 1.5 COMPATIBLE", "hl7V15Compatible", "SET_OF_CODES", "0", "20", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "CPT COPYRIGHT NOTICE DATE", "cptCopyrightNoticeDate", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "AUTOMATED CASE CART ORDERING", "automatedCaseCartOrdering", "SET_OF_CODES", "0", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "CPT ON NURSE INTRAOP", "cptOnNurseIntraop", "SET_OF_CODES", ".1", "2", "", List.of("0:NO, DO NOT INCLUDE CPT", "1:YES, INCLUDE CPT"), false));
    list.add(new FileManDD.FieldSpec("39", "ICD ON NURSE INTRAOP", "icdOnNurseIntraop", "SET_OF_CODES", ".1", "3", "", List.of("0:NO, DO NOT INCLUDE ICD", "1:YES, INCLUDE ICD"), false));
    list.add(new FileManDD.FieldSpec("40", "ANESTHESIA REPORT IN USE", "anesthesiaReportInUse", "SET_OF_CODES", ".1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "DEFAULT BLOOD COMPONENT", "defaultBloodComponent", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "DEFAULT CLINIC FOR DOCUMENTS", "defaultClinicForDocuments", "POINTER", "0", "23", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "CODE ISSUE MAIL GROUP", "codeIssueMailGroup", "POINTER", "7", "2", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "KIDNEY TRANSPLANTS ASSESSED", "kidneyTransplantsAssessed", "SET_OF_CODES", "8", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("45", "LIVER TRANSPLANTS ASSESSED", "liverTransplantsAssessed", "SET_OF_CODES", "8", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("46", "LUNG TRANSPLANTS ASSESSED", "lungTransplantsAssessed", "SET_OF_CODES", "8", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("47", "HEART TRANSPLANTS ASSESSED", "heartTransplantsAssessed", "SET_OF_CODES", "8", "4", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_133() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(44);
    addFields_133_0(list);
    return new FileManDD.FileSchema("133", "SURGERY SITE PARAMETERS", "^SRO(133,", List.copyOf(list));
  }

  private static void addFields_133_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE/SUBFILE", "fileSubfile", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FIELD", "field", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INTERFACE", "interfaceVal", "SET_OF_CODES", "0", "4", "", List.of("R:RECEIVE", "I:IGNORE", "S:SEND", "S/R:SEND AND RECEIVE"), true));
    list.add(new FileManDD.FieldSpec("4", "SEGMENT", "segment", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "VALUE", "value", "SET_OF_CODES", "0", "6", "", List.of("ST:STRING", "TX:TEXT", "FT:FORMATTED TEXT", "DT:DATE", "TM:TIME", "TS:TIME STAMP", "PN:PERSON NAME", "TN:TELEPHONE NUMBER", "AD:ADDRESS", "CK:COMPOSITE ID WITH CHECK DIGIT", "CN:COMPOSITE ID AND NAME", "CE:CODED ENTRY"), false));
    list.add(new FileManDD.FieldSpec("6", "HL7 SEQUENCE", "hl7Sequence", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE", "message", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LEVEL", "level", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RELATED POINTER", "relatedPointer", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "RELATED MENU ITEMS", "relatedMenuItems", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IDENTIFIER", "identifier", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CODING SCHEME", "codingScheme", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "UNIT", "unit", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ALWAYS CREATE NEW ENTRY", "alwaysCreateNewEntry", "SET_OF_CODES", "0", "13", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_133_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_133_2_0(list);
    return new FileManDD.FileSchema("133.2", "SURGERY INTERFACE PARAMETER", "^SRO(133.2,", List.copyOf(list));
  }

  private static void addFields_133_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_133_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_133_4_0(list);
    return new FileManDD.FileSchema("133.4", "MONITORS", "^SRO(133.4,", List.copyOf(list));
  }

  private static void addFields_133_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_133_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_133_6_0(list);
    return new FileManDD.FileSchema("133.6", "IRRIGATION", "^SRO(133.6,", List.copyOf(list));
  }

  private static void addFields_133_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_133_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_133_7_0(list);
    return new FileManDD.FileSchema("133.7", "SURGERY REPLACEMENT FLUIDS", "^SRO(133.7,", List.copyOf(list));
  }

  private static void addFields_133_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURGICAL SPECIALTY", "surgicalSpecialty", "POINTER", "0", "1", "137.45", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_133_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_133_8_0(list);
    return new FileManDD.FileSchema("133.8", "SURGERY WAITING LIST", "^SRO(133.8,", List.copyOf(list));
  }

  private static void addFields_134_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_134() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_134_0(list);
    return new FileManDD.FileSchema("134", "OPERATING ROOM TYPE", "^SRO(134,", List.copyOf(list));
  }

  private static void addFields_135_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "AVOIDABLE", "avoidable", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_135() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_135_0(list);
    return new FileManDD.FileSchema("135", "SURGERY CANCELLATION REASON", "^SRO(135,", List.copyOf(list));
  }

  private static void addFields_135_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_135_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_135_1_0(list);
    return new FileManDD.FileSchema("135.1", "SKIN PREP AGENTS", "^SRO(135.1,", List.copyOf(list));
  }

  private static void addFields_135_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_135_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_135_2_0(list);
    return new FileManDD.FileSchema("135.2", "SKIN INTEGRITY", "^SRO(135.2,", List.copyOf(list));
  }

  private static void addFields_135_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_135_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_135_3_0(list);
    return new FileManDD.FileSchema("135.3", "PATIENT MOOD ", "^SRO(135.3,", List.copyOf(list));
  }

  private static void addFields_135_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_135_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_135_4_0(list);
    return new FileManDD.FileSchema("135.4", "PATIENT CONSCIOUSNESS", "^SRO(135.4,", List.copyOf(list));
  }

  private static void addFields_136_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SURGERY CASE", "surgeryCase", "POINTER", "0", "1", "130", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRINCIPAL PROCEDURE CODE", "principalProcedureCode", "POINTER", "0", "2", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "PRIN POSTOP DIAGNOSIS CODE", "prinPostopDiagnosisCode", "POINTER", "0", "3", "80", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "SERVICE CONNECTED (PRIN)", "serviceConnectedPrin", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".05", "AGENT ORANGE EXPOSURE (PRIN)", "agentOrangeExposurePrin", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".06", "IONIZING RAD EXPOSURE (PRIN)", "ionizingRadExposurePrin", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".07", "SOUTHWEST ASIA CONDITIONS (PR)", "southwestAsiaConditionsPr", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".08", "MILITARY SEXUAL TRAUMA (PRIN)", "militarySexualTraumaPrin", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".09", "HEAD AND/OR NECK CANCER (PRIN)", "headAndOrNeckCancerPrin", "SET_OF_CODES", "0", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "COMBAT VET (PRIN)", "combatVetPrin", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".11", "PROJ 112/SHAD (PRIN)", "proj112ShadPrin", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "PRIN PROCEDURE CPT MODIFIERS", "prinProcedureCptModifiers", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRIN ASSOCIATED DIAGNOSES", "prinAssociatedDiagnoses", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OTHER PROCEDURE CODES", "otherProcedureCodes", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OTHER POSTOP DIAGNOSIS CODES", "otherPostopDiagnosisCodes", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CODING COMPLETE", "codingComplete", "SET_OF_CODES", "10", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "CODING COMPLETED BY", "codingCompletedBy", "MULTIPLE", "11", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_136() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_136_0(list);
    return new FileManDD.FileSchema("136", "SURGERY PROCEDURE/DIAGNOSIS CODES", "^SRO(136,", List.copyOf(list));
  }

  private static void addFields_136_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OCCURRENCE CATEGORY", "occurrenceCategory", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INTRAOPERATIVE ALLOWED", "intraoperativeAllowed", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "CARDIAC ONLY", "cardiacOnly", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_136_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_136_5_0(list);
    return new FileManDD.FileSchema("136.5", "PERIOPERATIVE OCCURRENCE CATEGORY", "^SRO(136.5,", List.copyOf(list));
  }

  private static void addFields_137_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "POINTER", "0", "1", "81", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_137() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_137_0(list);
    return new FileManDD.FileSchema("137", "CPT EXCLUSIONS", "^SRO(137,", List.copyOf(list));
  }

  private static void addFields_137_45_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NATIONAL SURGICAL SPECIALTY", "nationalSurgicalSpecialty", "POINTER", "0", "2", "45.3", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ASSOCIATED CLINIC", "associatedClinic", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "CODE", "code", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ROBOTIC DEFAULT", "roboticDefault", "SET_OF_CODES", "0", "6", "", List.of("NO:NO - ROBOTICS NOT USED"), false));
  }

  private static FileManDD.FileSchema buildSchema_137_45() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_137_45_0(list);
    return new FileManDD.FileSchema("137.45", "LOCAL SURGICAL SPECIALTY", "^SRO(137.45,", List.copyOf(list));
  }

  private static void addFields_138_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INACTIVE?", "inactive", "SET_OF_CODES", "0", "3", "", List.of("1:Y"), false));
  }

  private static FileManDD.FileSchema buildSchema_138() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_138_0(list);
    return new FileManDD.FileSchema("138", "ELECTROGROUND POSITIONS", "^SRO(138,", List.copyOf(list));
  }

  private static void addFields_139_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LABORATORY DATA NAME", "laboratoryDataName", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIMEN", "specimen", "POINTER", "2", "1", "61", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "VASQIP REFERENCE LOW", "vasqipReferenceLow", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VASQIP REFERENCE HIGH", "vasqipReferenceHigh", "NUMBER", "2", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_139_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_139_2_0(list);
    return new FileManDD.FileSchema("139.2", "RISK MODEL LAB TEST", "^SRO(139.2,", List.copyOf(list));
  }

  private static void addFields_139_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE OF TRANSPLANT", "dateOfTransplant", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SURGERY CASE", "surgeryCase", "POINTER", "0", "3", "130", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VACO ID", "vacoId", "NUMBER", ".01", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "RECIPIENT HEIGHT", "recipientHeight", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RECIPIENT WEIGHT", "recipientWeight", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "RECIPIENT IVIG", "recipientIvig", "SET_OF_CODES", "0", "9", "", List.of("1:BEFORE TRANSPLANT", "2:AFTER TRANSPLANT", "3:BOTH", "4:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "RECIPIENT ABO BLOOD TYPE", "recipientAboBloodType", "SET_OF_CODES", "0", "10", "", List.of("A:A", "B:B", "AB:AB", "O:O"), false));
    list.add(new FileManDD.FieldSpec("11", "DATE PLACED ON WAITING LIST", "datePlacedOnWaitingList", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "RECIPIENT CMV", "recipientCmv", "SET_OF_CODES", "0", "12", "", List.of("+:POSITIVE", "-:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("13", "RECIPIENT HLA-A TYPING", "recipientHlaATyping", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RECIPIENT HLA-B TYPING", "recipientHlaBTyping", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "RECIPIENT HLA-C TYPING", "recipientHlaCTyping", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "RECIPIENT HLA-BW TYPING", "recipientHlaBwTyping", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "RECIPIENT HLA-DR TYPING", "recipientHlaDrTyping", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "RECIPIENT HLA-DQ TYPING", "recipientHlaDqTyping", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "TRANSPLANT COMMENTS", "transplantComments", "STRING", ".02", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ACETAMINOPHEN TOXICITY", "acetaminophenToxicity", "SET_OF_CODES", ".1", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "ACUTE LIVER FAILURE", "acuteLiverFailure", "SET_OF_CODES", ".1", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "LUNG CANCER", "lungCancer", "SET_OF_CODES", ".1", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "ALCOHOLIC CIRRHOSIS", "alcoholicCirrhosis", "SET_OF_CODES", ".1", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("24", "ALPHA 1 ANTI-TRYPSIN DEF", "alpha1AntiTrypsinDef", "SET_OF_CODES", ".1", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "BRONCHIECTASIS", "bronchiectasis", "SET_OF_CODES", ".1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "GLOMERULAR SCLEROSIS/NEPHRITIS", "glomerularSclerosisNephritis", "SET_OF_CODES", ".1", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "GRAFT FAILURE", "graftFailure", "SET_OF_CODES", ".1", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("28", "HBV CIRRHOSIS (HEPATITIS B)", "hbvCirrhosisHepatitisB", "SET_OF_CODES", ".1", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("29", "HCC (HEPATOCELLULAR CA)", "hccHepatocellularCa", "SET_OF_CODES", ".1", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("30", "HCV CIRRHOSIS (HEPATITIS C)", "hcvCirrhosisHepatitisC", "SET_OF_CODES", ".1", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("31", "DONOR HEIGHT", "donorHeight", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "INTERSTITIAL LUNG DISEASE", "interstitialLungDisease", "SET_OF_CODES", ".1", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("33", "MEMBRANOUS NEPHROPATHY", "membranousNephropathy", "SET_OF_CODES", ".1", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("34", "METABOLIC", "metabolic", "SET_OF_CODES", ".1", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("35", "NASH", "nash", "SET_OF_CODES", ".1", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("36", "DONOR WEIGHT", "donorWeight", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "POLYCYSTIC DISEASE", "polycysticDisease", "SET_OF_CODES", ".1", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("38", "PRIMARY BILIARY CHOLANGITIS", "primaryBiliaryCholangitis", "SET_OF_CODES", ".1", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("39", "PRIMARY SCLEROSING CHOLANGITIS", "primarySclerosingCholangitis", "SET_OF_CODES", ".1", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("40", "PULMONARY FIBROSIS", "pulmonaryFibrosis", "SET_OF_CODES", ".1", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("41", "PULMONARY HYPERTENSION ", "pulmonaryHypertension", "SET_OF_CODES", ".1", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "RENAL CANCER", "renalCancer", "SET_OF_CODES", ".1", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("43", "SARCOIDOSIS", "sarcoidosis", "SET_OF_CODES", ".1", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("44", "DONOR RACE", "donorRace", "MULTIPLE", "44", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "DONOR GENDER", "donorGender", "SET_OF_CODES", "1", "5", "", List.of("M:MALE", "F:FEMALE"), false));
    list.add(new FileManDD.FieldSpec("46", "DONOR AGE", "donorAge", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "BILIARY STRICTURE", "biliaryStricture", "SET_OF_CODES", ".1", "26", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("48", "DONOR ABO BLOOD TYPE", "donorAboBloodType", "SET_OF_CODES", "1", "8", "", List.of("A:A", "B:B", "AB:AB", "O:O"), false));
    list.add(new FileManDD.FieldSpec("49", "DONOR CMV", "donorCmv", "SET_OF_CODES", "1", "9", "", List.of("+:POSITIVE", "-:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("50", "LAS SCORE AT LISTING", "lasScoreAtListing", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "LAS SCORE AT TRANSPLANT", "lasScoreAtTransplant", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "MELD SCORE AT LISTING", "meldScoreAtListing", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "BIOLOGIC MELD SCORE AT LISTING", "biologicMeldScoreAtListing", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MELD SCORE AT TRANSPLANT", "meldScoreAtTransplant", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "BIOLOGIC MELD SCORE AT TRANSP", "biologicMeldScoreAtTransp", "NUMBER", ".01", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "BILE LEAK", "bileLeak", "SET_OF_CODES", ".11", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("57", "UNOS STATUS AT TIME OF TRANSP", "unosStatusAtTimeOfTransp", "SET_OF_CODES", ".01", "9", "", List.of("A:1A", "B:1B", "2:2"), false));
    list.add(new FileManDD.FieldSpec("58", "UNOS STATUS AT TIME OF LISTING", "unosStatusAtTimeOfListing", "SET_OF_CODES", "0", "8", "", List.of("A:1A", "B:1B", "2:2", "7:7 - ON HOLD"), false));
    list.add(new FileManDD.FieldSpec("59", "DIABETIC RETINOPATHY", "diabeticRetinopathy", "SET_OF_CODES", ".5", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("60", "DIABETIC NEUROPATHY", "diabeticNeuropathy", "SET_OF_CODES", ".5", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("61", "CARDIAC DISEASE", "cardiacDisease", "SET_OF_CODES", ".5", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("62", "INOTROPE DEPENDENT PRE-TRANSP", "inotropeDependentPreTransp", "SET_OF_CODES", ".5", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("63", "DIVISION", "division", "POINTER", "8", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "DONOR HLA-A TYPING", "donorHlaATyping", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "DONOR HLA-B TYPING", "donorHlaBTyping", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "DONOR HLA-C TYPING", "donorHlaCTyping", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "DONOR HLA-BW TYPING", "donorHlaBwTyping", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "CROSSMATCH D/R", "crossmatchDR", "SET_OF_CODES", "3", "7", "", List.of("+:POSITIVE", "-:NEGATIVE"), false));
    list.add(new FileManDD.FieldSpec("69", "DECEASED DONOR", "deceasedDonor", "SET_OF_CODES", "3", "1", "", List.of("1:DCD (Donor after Cardiac Death)", "2:ECD (Extended Criteria Donor)", "3:SCD (Standard Criteria Donor)", "4:ECD-DCD", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("70", "DONOR DATE OF BIRTH", "donorDateOfBirth", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "ELEVATED PAP", "elevatedPap", "SET_OF_CODES", ".55", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("72", "DONOR HLA-DQ TYPING", "donorHlaDqTyping", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "DONOR HLA-DR TYPING", "donorHlaDrTyping", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PULMONARY HYPER/ELEVATED PAP", "pulmonaryHyperElevatedPap", "SET_OF_CODES", ".5", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("75", "LIVER DISEASE", "liverDisease", "SET_OF_CODES", ".5", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("76", "COPD", "copd", "SET_OF_CODES", ".5", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "DONOR SUBSTANCE ABUSE", "donorSubstanceAbuse", "SET_OF_CODES", "1", "4", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("78", "PORTO PULMONARY HYPERTENSION", "portoPulmonaryHypertension", "SET_OF_CODES", ".5", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("79", "BLEEDING ESOPH/GASTRIC VARICES", "bleedingEsophGastricVarices", "SET_OF_CODES", ".5", "10", "", List.of("B:BLEEDING", "NB:NOT BLEEDING", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("80", "PRE-TRANSPLANT MALIGNANCY", "preTransplantMalignancy", "SET_OF_CODES", ".5", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("81", "PRE-TRANSPLANT SKIN MALIGNANCY", "preTransplantSkinMalignancy", "SET_OF_CODES", ".5", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("82", "OTHER PRE-TRANS MALIGNANCY", "otherPreTransMalignancy", "SET_OF_CODES", ".5", "13", "", List.of("Y:YES", "N:NO"), false));
  }

  private static void addFields_139_5_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("83", "RECIPIENT SUBSTANCE ABUSE", "recipientSubstanceAbuse", "SET_OF_CODES", ".5", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("84", "ACTIVE INFECTION FOR PSC", "activeInfectionForPsc", "SET_OF_CODES", ".5", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("85", "WARM ISCHEMIA TIME FOR ORGAN", "warmIschemiaTimeForOrgan", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "ACUTE/CHRONIC ENCEPHALOPATHY", "acuteChronicEncephalopathy", "SET_OF_CODES", ".5", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "COLD ISCHEMIA TIME FOR ORGAN", "coldIschemiaTimeForOrgan", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "HISTORY OF ASCITES", "historyOfAscites", "SET_OF_CODES", ".5", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("89", "TOTAL ISCHEMIA TIME FOR ORGAN", "totalIschemiaTimeForOrgan", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "NON-COMPLIANCE (MED AND DIET)", "nonComplianceMedAndDiet", "SET_OF_CODES", ".5", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("91", "ON METHADONE", "onMethadone", "SET_OF_CODES", ".5", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("92", "POST-TX PROPHYLAXIS - TB", "postTxProphylaxisTb", "SET_OF_CODES", ".5", "23", "", List.of("Y:YES", "N:NO", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("94", "REJECTION", "rejection", "SET_OF_CODES", ".11", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("95", "IGA NEPHROPATHY", "igaNephropathy", "SET_OF_CODES", ".1", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("96", "CALCINEURIN INHIBITOR TOXICITY", "calcineurinInhibitorToxicity", "SET_OF_CODES", ".11", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("97", "LITHIUM TOXICITY", "lithiumToxicity", "SET_OF_CODES", ".11", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("98", "OBSTRUCTIVE UROPATHY FROM BPH", "obstructiveUropathyFromBph", "SET_OF_CODES", ".11", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "AUTOIMMUNE HEPATITIS", "autoimmuneHepatitis", "SET_OF_CODES", ".11", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "CRYPTOGENIC CIRRHOSIS", "cryptogenicCirrhosis", "SET_OF_CODES", ".11", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "CHRONIC REJECTION", "chronicRejection", "SET_OF_CODES", ".11", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "HEPATIC ARTERY THROMBOSIS", "hepaticArteryThrombosis", "SET_OF_CODES", ".11", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("103", "LIVING DONOR", "livingDonor", "SET_OF_CODES", "3", "2", "", List.of("R:RELATED", "U:UNRELATED", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("104", "DONOR WITH MALIGNANCY", "donorWithMalignancy", "SET_OF_CODES", "3", "3", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("105", "PRIMARY NON-FUNCTION", "primaryNonFunction", "SET_OF_CODES", ".11", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("106", "SECOND SCLEROSING CHOLANGITIS", "secondSclerosingCholangitis", "SET_OF_CODES", ".11", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("107", "TOXIC EXPOSURE", "toxicExposure", "SET_OF_CODES", ".11", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("108", "HIV POSITIVE", "hivPositive", "SET_OF_CODES", ".5", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("109", "POST-TX PROPHYLAXIS - CMV", "postTxProphylaxisCmv", "SET_OF_CODES", ".5", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("110", "POST-TX PROPHYLAXIS - PCP", "postTxProphylaxisPcp", "SET_OF_CODES", ".55", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("111", "PORTAL VEIN THROMBOSIS", "portalVeinThrombosis", "SET_OF_CODES", ".11", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "OTHER CARDIOMYOPATHY", "otherCardiomyopathy", "STRING", ".11", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "LUNG DISEASE", "lungDisease", "SET_OF_CODES", ".55", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("114", "RENAL IMPAIRMENT", "renalImpairment", "SET_OF_CODES", ".55", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("115", "INFECTION REQ ANTIBIOTICS", "infectionReqAntibiotics", "SET_OF_CODES", ".5", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("116", "BLEEDING/TRANSFUSIONS", "bleedingTransfusions", "SET_OF_CODES", "10", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("117", "PNEUMONIA", "pneumonia", "SET_OF_CODES", "10", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("118", "ON VENTILATOR >48 HOURS", "onVentilator48Hours", "SET_OF_CODES", "10", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("119", "CARDIAC ARREST REQ CPR", "cardiacArrestReqCpr", "SET_OF_CODES", "10", "4", "", List.of("N:NO", "I:INTRAOPERATIVELY", "P:POSTOPERATIVELY"), false));
    list.add(new FileManDD.FieldSpec("120", "PSYCHOSIS", "psychosis", "SET_OF_CODES", ".11", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("121", "STROKE/CVA", "strokeCva", "SET_OF_CODES", "10", "6", "", List.of("Y:YES", "N:NO", "1:NO SYMPTOMS", "2:<24 HOURS", "3:24-72 HOURS", "4:>72 HOURS"), false));
    list.add(new FileManDD.FieldSpec("122", "COMA > 24 HOURS POSTOP", "coma24HoursPostop", "SET_OF_CODES", "10", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("123", "SUPERFICIAL INCISIONAL SSI", "superficialIncisionalSsi", "SET_OF_CODES", "10", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("124", "DEEP INCISIONAL SSI", "deepIncisionalSsi", "SET_OF_CODES", "10", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("125", "SYSTEMIC SEPSIS", "systemicSepsis", "SET_OF_CODES", "10", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("126", "RETURN TO SURGERY W/I 30 DAYS", "returnToSurgeryWI30Days", "SET_OF_CODES", "10", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("127", "SEIZURES", "seizures", "SET_OF_CODES", ".11", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("128", "EMPHYSEMA", "emphysema", "SET_OF_CODES", ".1", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("129", "OTHER DIAGNOSIS", "otherDiagnosis", "STRING", ".1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "NEW MECHANICAL CIRCULATORY", "newMechanicalCirculatory", "SET_OF_CODES", "10", "5", "", List.of("N:NO", "I:INTRAOPERATIVELY", "P:POSTOPERATIVELY"), false));
    list.add(new FileManDD.FieldSpec("131", "PREOP FUNCTIONAL HEALTH STATUS", "preopFunctionalHealthStatus", "SET_OF_CODES", ".5", "18", "", List.of("I:INDEPENDENT", "P:PARTIALLY DEPENDENT", "T:TOTALLY DEPENDENT", "U:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("132", "PERIPHERAL VASCULAR DISEASE", "peripheralVascularDisease", "SET_OF_CODES", ".5", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("133", "GRAFT FAILURE DATE", "graftFailureDate", "STRING", "10", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "PANCREAS", "pancreas", "SET_OF_CODES", "11", "1", "", List.of("S:SPK", "P:PAK", "N:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("135", "GLUCOSE AT TIME OF LISTING", "glucoseAtTimeOfListing", "STRING", "11", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "C-PEPTIDE AT TIME OF LISTING", "cPeptideAtTimeOfListing", "STRING", "11", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "PANCREATIC DUCT ANASTOMOSIS", "pancreaticDuctAnastomosis", "SET_OF_CODES", "11", "4", "", List.of("B:BLADDER", "E:ENTERIC", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("138", "GLUCOSE POST TRANSPLANT", "glucosePostTransplant", "STRING", "11", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("139", "AMYLASE POST TRANSPLANT", "amylasePostTransplant", "STRING", "11", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "LIPASE POST TRANSPLANT", "lipasePostTransplant", "STRING", "11", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "INSULIN REQ POST TRANSPLANT", "insulinReqPostTransplant", "SET_OF_CODES", "11", "8", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("142", "ORAL HYPOGLYCEMICS/POST TRANS", "oralHypoglycemicsPostTrans", "SET_OF_CODES", "11", "9", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("143", "PRA AT LISTING", "praAtListing", "NUMBER", ".01", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "PRA AT TRANSPLANT", "praAtTransplant", "NUMBER", ".01", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("145", "HYPERTENSION REQUIRING MEDS", "hypertensionRequiringMeds", "SET_OF_CODES", ".55", "5", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("146", "TRANSFUSION >4 RBC UNITS", "transfusion4RbcUnits", "SET_OF_CODES", ".55", "6", "", List.of("Y:YES", "N:NO", "NS:NO STUDY"), false));
    list.add(new FileManDD.FieldSpec("147", "*DIABETES MELLITUS", "diabetesMellitus", "SET_OF_CODES", ".55", "7", "", List.of("N:NO", "D:DIET", "O:ORAL", "I:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("148", "REOPERATION FOR BLEEDING", "reoperationForBleeding", "SET_OF_CODES", "10", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("149", "AMIODARONE USE", "amiodaroneUse", "SET_OF_CODES", ".55", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("150", "HEPARIN SENSITIVITY", "heparinSensitivity", "SET_OF_CODES", ".55", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("151", "HYPERLIPIDEMIA HISTORY", "hyperlipidemiaHistory", "SET_OF_CODES", ".55", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("152", "VENTRICULAR TACHYCARDIA", "ventricularTachycardia", "SET_OF_CODES", ".55", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("153", "PRIOR BLOOD TRANSFUSION", "priorBloodTransfusion", "SET_OF_CODES", ".55", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("154", "CREATININE ON TRANSPLANT DAY", "creatinineOnTransplantDay", "NUMBER", ".55", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "DILATED CARDIOMYOPATHY", "dilatedCardiomyopathy", "SET_OF_CODES", ".1", "27", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("156", "CORONARY ARTERY DISEASE", "coronaryArteryDisease", "SET_OF_CODES", ".11", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("157", "ISCHEMIC CARDIOMYOPATHY", "ischemicCardiomyopathy", "SET_OF_CODES", ".11", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("158", "ALCOHOLIC CARDIOMYOPATHY", "alcoholicCardiomyopathy", "SET_OF_CODES", ".11", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("159", "VALVULAR CARDIOMYOPATHY", "valvularCardiomyopathy", "SET_OF_CODES", ".11", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("160", "IDIOPATHIC CARDIOMYOPATHY", "idiopathicCardiomyopathy", "SET_OF_CODES", ".11", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("161", "VIRAL CARDIOMYOPATHY", "viralCardiomyopathy", "SET_OF_CODES", ".11", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("162", "PERIPARTUM CARDIOMYOPATHY", "peripartumCardiomyopathy", "SET_OF_CODES", ".11", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("163", "PVR BEFORE VASODILATION", "pvrBeforeVasodilation", "NUMBER", ".01", "5", "", List.of(), false));
  }

  private static void addFields_139_5_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("164", "PVR AFTER VASODILATION", "pvrAfterVasodilation", "NUMBER", ".01", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "LVEF% ", "lvef", "NUMBER", ".01", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("166", "PRA% ", "pra", "NUMBER", ".01", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("167", "PA SYSTOLIC PRESSURE", "paSystolicPressure", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("168", "PAW MEAN PRESSURE", "pawMeanPressure", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("169", "FEV1", "fev1", "STRING", ".55", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("170", "DATE OF DEATH", "dateOfDeath", "STRING", "10", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("171", "*CURRENT SMOKER", "currentSmoker", "SET_OF_CODES", ".55", "15", "", List.of("1:NEVER A SMOKER", "2:WITHIN 2 WEEKS OF SURGERY", "3:2 WEEKS TO 3 MONTHS PRIOR TO SURGERY", "4:>3 MONTHS PRIOR TO SURGERY (REMOTE SMOKER)"), false));
    list.add(new FileManDD.FieldSpec("172", "PRIOR MI", "priorMi", "SET_OF_CODES", ".55", "16", "", List.of("0:NONE", "1:LESS THAN OR EQUAL 7 DAYS OF SURG", "2:GREATER THAN 7 DAYS PRIOR TO SURG"), false));
    list.add(new FileManDD.FieldSpec("173", "NUM OF PRIOR HEART SURGERIES", "numOfPriorHeartSurgeries", "SET_OF_CODES", ".55", "17", "", List.of("0:None", "1:1", "2:2", "3:3", ">:>3"), false));
    list.add(new FileManDD.FieldSpec("174", "*CEREBRAL VASCULAR DISEASE", "cerebralVascularDisease", "SET_OF_CODES", ".55", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("175", "CONGESTIVE HEART FAILURE", "congestiveHeartFailure", "SET_OF_CODES", ".55", "19", "", List.of("1:Class I", "2:Class II", "3:Class III", "4:Class IV"), false));
    list.add(new FileManDD.FieldSpec("176", "IV NTG WITHIN 48 HOURS", "ivNtgWithin48Hours", "SET_OF_CODES", ".55", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("177", "CURRENT DIGOXIN USE", "currentDigoxinUse", "SET_OF_CODES", ".55", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("178", "CURRENT DIURETIC USE", "currentDiureticUse", "SET_OF_CODES", ".55", "22", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("179", "PREOP CIRCULATORY DEVICE", "preopCirculatoryDevice", "SET_OF_CODES", ".55", "23", "", List.of("N:NONE", "I:IABP", "V:VAD", "A:ARTIFICIAL HEART", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("181", "ASSESSMENT STATUS", "assessmentStatus", "SET_OF_CODES", "RA", "1", "", List.of("I:INCOMPLETE", "C:COMPLETE", "T:TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("182", "TRANSPLANT TYPE", "transplantType", "SET_OF_CODES", "RA", "2", "", List.of("K:KIDNEY", "LI:LIVER", "LU:LUNG", "H:HEART"), false));
    list.add(new FileManDD.FieldSpec("183", "RE-TRANSMISSION", "reTransmission", "SET_OF_CODES", "RA", "3", "", List.of("0:NOT RE-TRANSMITTED", "1:RE-TRANSMITTED"), false));
    list.add(new FileManDD.FieldSpec("184", "DATE TRANSMITTED", "dateTransmitted", "DATE_FM", "RA", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185", "VA/NON VA INDICATOR", "vaNonVaIndicator", "SET_OF_CODES", "RA", "5", "", List.of("V:VA", "N:NON-VA"), true));
    list.add(new FileManDD.FieldSpec("187", "DATE STARTED DIALYSIS", "dateStartedDialysis", "STRING", ".01", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("188", "DATE OF LAST TRANSMISSION", "dateOfLastTransmission", "DATE_FM", "RA", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("189", "TRACHEOSTOMY", "tracheostomy", "SET_OF_CODES", "10", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("190", "MEDIASTINITIS", "mediastinitis", "SET_OF_CODES", "10", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("191", "RENAL FAILURE REQ. DIALYSIS", "renalFailureReqDialysis", "SET_OF_CODES", "10", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("192", "PERIOPERATIVE MI", "perioperativeMi", "SET_OF_CODES", "10", "17", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("193", "OPERATIVE DEATH", "operativeDeath", "SET_OF_CODES", "10", "18", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("197", "PLASMAPHERESIS", "plasmapheresis", "SET_OF_CODES", ".01", "2", "", List.of("1:BEFORE TRANSPLANT", "2:AFTER TRANSPLANT", "3:BOTH", "4:NO"), false));
    list.add(new FileManDD.FieldSpec("198", "TOBACCO USE", "tobaccoUse", "SET_OF_CODES", ".55", "24", "", List.of("1:NEVER USED TOBACCO", "2:NO USE IN LAST 12 MOS", "3:CIGARETTES ONLY", "4:OTHER (NO CIGARETTES)", "5:CIGARETTES PLUS OTHER"), false));
    list.add(new FileManDD.FieldSpec("199", "TOBACCO USE TIMEFRAME", "tobaccoUseTimeframe", "SET_OF_CODES", ".55", "25", "", List.of("1:WITHIN 2 WEEKS", "2:2 WKS TO 3 MOS", "3:3 TO 12 MONTHS", "NA:NOT APPLICABLE"), false));
    list.add(new FileManDD.FieldSpec("200", "DIABETES MELLITUS CHRONIC", "diabetesMellitusChronic", "SET_OF_CODES", ".55", "26", "", List.of("1:NO", "2:DIET", "3:ORAL", "4:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("201", "DIABETES MELLITUS PREOP MGMT", "diabetesMellitusPreopMgmt", "SET_OF_CODES", ".55", "27", "", List.of("1:NO", "2:DIET", "3:ORAL", "4:INSULIN"), false));
    list.add(new FileManDD.FieldSpec("202", "CVD REPAIR/OBSTRUCTION", "cvdRepairObstruction", "SET_OF_CODES", ".55", "28", "", List.of("0:NO CVD", "1:YES - NO SURGICAL REPAIR", "2:YES - PRIOR SURGICAL REPAIR"), false));
    list.add(new FileManDD.FieldSpec("203", "HISTORY OF CVD", "historyOfCvd", "SET_OF_CODES", ".55", "29", "", List.of("0:NO CVD", "1:HISTORY OF TIA'S", "2:CVA/STROKE - NO NEURO DEFICIT", "3:CVA/STROKE W/ NEURO DEFICIT"), false));
  }

  private static FileManDD.FileSchema buildSchema_139_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(195);
    addFields_139_5_0(list);
    addFields_139_5_1(list);
    addFields_139_5_2(list);
    return new FileManDD.FileSchema("139.5", "SURGERY TRANSPLANT ASSESSMENTS", "^SRT(", List.copyOf(list));
  }

  private static void addFields_723_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_723() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_723_0(list);
    return new FileManDD.FileSchema("723", "MEDICAL SPECIALTY", "^ECC(723,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(131.8) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String utilizationDate,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "131.8",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (utilizationDate != null && !utilizationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, utilizationDate);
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
      return new State(id, "SR", 167, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("sr-167-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("sr-167-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("sr-167-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public SR167Entity(EventSourcedEntityContext context) {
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

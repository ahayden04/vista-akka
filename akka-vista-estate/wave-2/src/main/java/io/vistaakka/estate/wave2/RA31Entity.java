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
 *   Prefix: RA | Name: RADIOLOGY/NUCLEAR MEDICINE | ^DIC(9.4) IEN: 31 | Wave: 2
 *   Owned FileMan Files: 40 (40 with live ^DD schemas, 488 total ^DD fields) | Primary File: #75.1 (^RAO(75.1,)
 *   Mapped RPCs: 7 | MUMPS Routines: 514
 */
@Component(id = "vista-ra-31")
public class RA31Entity extends EventSourcedEntity<RA31Entity.State, RA31Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("34:^DIC(34,", "70:^RADPT(", "70.2:^RADPTN(", "70.3:^RAD(", "71:^RAMIS(71,", "71.1:^RAMIS(71.1,", "71.11:^RAMRPF(71.11,", "71.1235:^RA(71.1235,", "71.2:^RAMIS(71.2,", "71.3:^RAMIS(71.3,", "71.4:^RAMIS(71.4,", "71.5:^RAMIS(71.5,", "71.6:^RAMIS(71.6,", "71.7:^RAMIS(71.7,", "71.8:^RAMIS(71.8,", "71.9:^RAMIS(71.9,");
  public static final List<String> MAPPED_RPCS = List.of("RAMAG EXAM ORDER", "RAMAG EXAM REGISTER", "RAMAG ORDER CANCEL", "RAMAG EXAM CANCEL", "RAMAG EXAM COMPLETE", "RAMAG EXAMINED", "RAMAG EXAM STATUS REQUIREMENTS");
  public static final String PRIMARY_FILE_NUM = "75.1";
  public static final int DD_FILES_TYPED = 40;
  public static final int DD_FIELDS_TYPED = 488;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("34", buildSchema_34());
    map.put("70", buildSchema_70());
    map.put("70.2", buildSchema_70_2());
    map.put("70.3", buildSchema_70_3());
    map.put("71", buildSchema_71());
    map.put("71.1", buildSchema_71_1());
    map.put("71.11", buildSchema_71_11());
    map.put("71.1235", buildSchema_71_1235());
    map.put("71.2", buildSchema_71_2());
    map.put("71.3", buildSchema_71_3());
    map.put("71.4", buildSchema_71_4());
    map.put("71.5", buildSchema_71_5());
    map.put("71.6", buildSchema_71_6());
    map.put("71.7", buildSchema_71_7());
    map.put("71.8", buildSchema_71_8());
    map.put("71.9", buildSchema_71_9());
    map.put("71.98", buildSchema_71_98());
    map.put("71.99", buildSchema_71_99());
    map.put("72", buildSchema_72());
    map.put("73.1", buildSchema_73_1());
    map.put("73.2", buildSchema_73_2());
    map.put("74", buildSchema_74());
    map.put("74.1", buildSchema_74_1());
    map.put("74.2", buildSchema_74_2());
    map.put("74.3", buildSchema_74_3());
    map.put("74.4", buildSchema_74_4());
    map.put("75.1", buildSchema_75_1());
    map.put("75.2", buildSchema_75_2());
    map.put("75.3", buildSchema_75_3());
    map.put("78.1", buildSchema_78_1());
    map.put("78.2", buildSchema_78_2());
    map.put("78.3", buildSchema_78_3());
    map.put("78.4", buildSchema_78_4());
    map.put("78.6", buildSchema_78_6());
    map.put("78.7", buildSchema_78_7());
    map.put("79", buildSchema_79());
    map.put("79.1", buildSchema_79_1());
    map.put("79.2", buildSchema_79_2());
    map.put("79.3", buildSchema_79_3());
    map.put("79.7", buildSchema_79_7());
    return Map.copyOf(map);
  }

  private static void addFields_34_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AGREEMENT NAME", "agreementName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF AGREEMENT", "typeOfAgreement", "SET_OF_CODES", "0", "2", "", List.of("S:SHARING", "C:CONTRACT"), false));
    list.add(new FileManDD.FieldSpec("3", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_34() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_34_0(list);
    return new FileManDD.FileSchema("34", "CONTRACT/SHARING AGREEMENTS", "^DIC(34,", List.copyOf(list));
  }

  private static void addFields_70_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF BIRTH", "dateOfBirth", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".033", "AGE", "age", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "USUAL CATEGORY", "usualCategory", "SET_OF_CODES", "0", "4", "", List.of("O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "R:RESEARCH", "E:EMPLOYEE"), true));
    list.add(new FileManDD.FieldSpec(".06", "USER WHO ENTERED PATIENT", "userWhoEnteredPatient", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SSN", "ssn", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".361", "ELIGIBILITY CODE", "eligibilityCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "NARRATIVE", "narrative", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "REGISTERED EXAMS", "registeredExams", "MULTIPLE", "DT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "OUTSIDE FILMS REGISTRY", "outsideFilmsRegistry", "MULTIPLE", "O", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1901", "IS PATIENT A VETERAN?", "isPatientAVeteran", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500001", "IS PATIENT DIABETIC?", "isPatientDiabetic", "SET_OF_CODES", "2", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_70() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_70_0(list);
    return new FileManDD.FileSchema("70", "RAD/NUC MED PATIENT", "^RADPT(", List.copyOf(list));
  }

  private static void addFields_70_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EXAM DATE/TIME", "examDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CASE NUMBER", "caseNumber", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "RADIOPHARMACEUTICALS", "radiopharmaceuticals", "MULTIPLE", "NUC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_70_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_70_2_0(list);
    return new FileManDD.FileSchema("70.2", "NUC MED EXAM DATA", "^RADPTN(", List.copyOf(list));
  }

  private static void addFields_70_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "EXAM DATE/TIME", "examDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "CASE NUMBER", "caseNumber", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "DOSE COLLECTED WITHIN THE VA?", "doseCollectedWithinTheVa", "SET_OF_CODES", "0", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec(".05", "AIR KERMA", "airKerma", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "AIR KERMA AREA PRODUCT", "airKermaAreaProduct", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TOTAL FLUOROSCOPY TIME", "totalFluoroscopyTime", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "IRRADIATION INSTANCE UID", "irradiationInstanceUid", "MULTIPLE", "II", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_70_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_70_3_0(list);
    return new FileManDD.FileSchema("70.3", "RADIATION ABSORBED DOSE", "^RAD(", List.copyOf(list));
  }

  private static void addFields_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUPPRESS RADIOPHARM PROMPT", "suppressRadiopharmPrompt", "SET_OF_CODES", "0", "2", "", List.of("0:Ask Radiopharmaceutical", "1:Suppress Radiopharmaceutical prompt"), false));
    list.add(new FileManDD.FieldSpec("3", "REQUIRED FLASH CARD PRINTER", "requiredFlashCardPrinter", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REQUIRED FLASH CARD FORMAT", "requiredFlashCardFormat", "POINTER", "0", "4", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PROMPT FOR MEDS", "promptForMeds", "SET_OF_CODES", "0", "5", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF PROCEDURE", "typeOfProcedure", "SET_OF_CODES", "0", "6", "", List.of("B:BROAD", "D:DETAILED", "S:SERIES", "P:PARENT"), true));
    list.add(new FileManDD.FieldSpec("7", "STAFF REVIEW REQUIRED", "staffReviewRequired", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "STANDARD PROCEDURE?", "standardProcedure", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "CPT CODE", "cptCode", "POINTER", "0", "9", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COST OF PROCEDURE", "costOfProcedure", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RAD/NM PHYS APPROVAL REQUIRED", "radNmPhysApprovalRequired", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "12", "79.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "HEALTH SUMMARY WITH REQUEST", "healthSummaryWithRequest", "POINTER", "0", "13", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DEFAULT CAMERA/EQUIP/RM", "defaultCameraEquipRm", "POINTER", "0", "14", "78.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRINT PROCEDURE BARCODE", "printProcedureBarcode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRINT CPT BARCODE", "printCptBarcode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DISPLAY ED DESC WHEN ORDERED", "displayEdDescWhenOrdered", "SET_OF_CODES", "0", "17", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "SINGLE REPORT", "singleReport", "SET_OF_CODES", "0", "18", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("19", "PROMPT FOR RADIOPHARM RX", "promptForRadiopharmRx", "SET_OF_CODES", "0", "19", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "CONTRAST MEDIA USED", "contrastMediaUsed", "SET_OF_CODES", "0", "20", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("50", "DEFAULT RADIOPHARMACEUTICALS", "defaultRadiopharmaceuticals", "MULTIPLE", "NUC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "DEFAULT MEDICATIONS", "defaultMedications", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "FILMS NEEDED", "filmsNeeded", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "CONTRAST MEDIA", "contrastMedia", "MULTIPLE", "CM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "DEFAULT CPT MODIFIERS(PROC)", "defaultCptModifiersProc", "MULTIPLE", "DCM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "AMIS CODES", "amisCodes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "MESSAGE", "message", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "CONTRAST MEDIA ACTIVITY LOG", "contrastMediaActivityLog", "MULTIPLE", "AUD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "DESCENDENTS", "descendents", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "NEW PROCEDURE MESSAGE", "newProcedureMessage", "WORD_PROCESSING", "PMES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "EDUCATIONAL DESCRIPTION", "educationalDescription", "WORD_PROCESSING", "EDU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("731", "MODALITY", "modality", "MULTIPLE", "MDL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "MRPF NAME", "mrpfName", "POINTER", "NTRT", "1", "71.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Exception Flag", "exceptionFlag", "SET_OF_CODES", "NTRT", "2", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("902", "ENTRY CREATION DATE", "entryCreationDate", "DATE_FM", "NTRT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "LOINC", "loinc", "STRING", "LOINC", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(38);
    addFields_71_0(list);
    return new FileManDD.FileSchema("71", "RAD/NUC MED PROCEDURES", "^RAMIS(71,", List.copyOf(list));
  }

  private static void addFields_71_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "MAJOR AMIS CODE", "majorAmisCode", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "WEIGHT", "weight", "NUMBER", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_71_1_0(list);
    return new FileManDD.FileSchema("71.1", "MAJOR RAD/NUC MED AMIS CODES", "^RAMIS(71.1,", List.copyOf(list));
  }

  private static void addFields_71_11_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SUPPRESS RADIOPHARM PROMPT", "suppressRadiopharmPrompt", "SET_OF_CODES", "0", "2", "", List.of("0:Ask Radiopharmaceutical", "1:Suppress Radiopharmaceutical prompt"), false));
    list.add(new FileManDD.FieldSpec("3", "REQUIRED FLASH CARD PRINTER", "requiredFlashCardPrinter", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REQUIRED FLASH CARD FORMAT", "requiredFlashCardFormat", "POINTER", "0", "4", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PROMPT FOR MEDS", "promptForMeds", "SET_OF_CODES", "0", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF PROCEDURE", "typeOfProcedure", "SET_OF_CODES", "0", "6", "", List.of("B:BROAD", "D:DETAILED", "S:SERIES", "P:PARENT"), true));
    list.add(new FileManDD.FieldSpec("7", "STAFF REVIEW REQUIRED", "staffReviewRequired", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "CPT CODE", "cptCode", "POINTER", "0", "9", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "RAD/NM PHYS APPROVAL REQUIRED", "radNmPhysApprovalRequired", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "12", "79.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "HEALTH SUMMARY WITH REQUEST", "healthSummaryWithRequest", "POINTER", "0", "13", "142", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DISPLAY ED DESC WHEN ORDERED", "displayEdDescWhenOrdered", "SET_OF_CODES", "0", "17", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "SINGLE REPORT", "singleReport", "SET_OF_CODES", "0", "18", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("19", "PROMPT FOR RADIOPHARM RX", "promptForRadiopharmRx", "SET_OF_CODES", "0", "19", "", List.of("y:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "CONTRAST MEDIA USED", "contrastMediaUsed", "SET_OF_CODES", "0", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("50", "DEFAULT RADIOPHARMACEUTICALS", "defaultRadiopharmaceuticals", "MULTIPLE", "71.1108", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "DEFAULT MEDICATIONS", "defaultMedications", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "FILMS NEEDED", "filmsNeeded", "MULTIPLE", "F", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "CONTRAST MEDIA", "contrastMedia", "MULTIPLE", "CM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "DEFAULT CPT MODIFIERS(PROC)", "defaultCptModifiersProc", "MULTIPLE", "DCM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "AMIS CODES", "amisCodes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "MESSAGE", "message", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "DESCENDENTS", "descendents", "MULTIPLE", "71.1105", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("500", "EDUCATIONAL DESCRIPTION", "educationalDescription", "WORD_PROCESSING", "EDU", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("731", "MODALITY", "modality", "MULTIPLE", "MDL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("900", "MRPF NAME", "mrpfName", "POINTER", "NTRT", "1", "71.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("901", "Exception Flag", "exceptionFlag", "SET_OF_CODES", "NTRT", "2", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("902", "ENTRY CREATION DATE", "entryCreationDate", "DATE_FM", "NTRT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("903", "LOINC", "loinc", "STRING", "NTRT", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71_11() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(31);
    addFields_71_11_0(list);
    return new FileManDD.FileSchema("71.11", "NEW RAD PROCEDURE WORKUP", "^RAMRPF(71.11,", List.copyOf(list));
  }

  private static void addFields_71_1235_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COMMUNITY CARE CONSULT TITLE", "communityCareConsultTitle", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CPT CODE", "cptCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "4", "79.2", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_1235() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_71_1235_0(list);
    return new FileManDD.FileSchema("71.1235", "RADIOLOGY PROCEDURE MAP TO CC CONSULT", "^RA(71.1235,", List.copyOf(list));
  }

  private static void addFields_71_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF IMAGING", "typeOfImaging", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "AMIS CREDIT INDICATOR", "amisCreditIndicator", "SET_OF_CODES", "0", "2", "", List.of("b:BILATERAL", "o:OPERATING ROOM", "p:PORTABLE"), false));
  }

  private static FileManDD.FileSchema buildSchema_71_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_71_2_0(list);
    return new FileManDD.FileSchema("71.2", "PROCEDURE MODIFIERS", "^RAMIS(71.2,", List.copyOf(list));
  }

  private static void addFields_71_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PROCEDURE", "procedure", "POINTER", "0", "1", "71", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SEQUENCE NUMBER", "sequenceNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("6", "CATEGORY OF EXAM", "categoryOfExam", "SET_OF_CODES", "0", "6", "", List.of("I:INPATIENT", "O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "E:EMPLOYEE", "R:RESEARCH"), false));
    list.add(new FileManDD.FieldSpec("7", "REQUESTED DATE", "requestedDate", "SET_OF_CODES", "0", "7", "", List.of("TODAY:TODAY", "TODAY+1:TOMORROW"), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGING LOCATION", "imagingLocation", "POINTER", "0", "8", "79.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "MODE OF TRANSPORT", "modeOfTransport", "SET_OF_CODES", "0", "9", "", List.of("a:AMBULATORY", "p:PORTABLE", "s:STRETCHER", "w:WHEEL CHAIR"), false));
    list.add(new FileManDD.FieldSpec("10", "ISOLATION PROCEDURES", "isolationProcedures", "SET_OF_CODES", "0", "10", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "REQUEST URGENCY", "requestUrgency", "SET_OF_CODES", "0", "11", "", List.of("1:STAT", "2:URGENT", "9:ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("12", "PROCEDURE MODIFIERS", "procedureModifiers", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "NAME OF ORDERABLE ITEM", "nameOfOrderableItem", "STRING", "0", "13", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_71_3_0(list);
    return new FileManDD.FileSchema("71.3", "RAD/NUC MED COMMON PROCEDURE", "^RAMIS(71.3,", List.copyOf(list));
  }

  private static void addFields_71_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEXT", "text", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_71_4_0(list);
    return new FileManDD.FileSchema("71.4", "RAD/NUC MED PROCEDURE MESSAGE", "^RAMIS(71.4,", List.copyOf(list));
  }

  private static void addFields_71_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VALID CODE", "validCode", "POINTER", "0", "1", "40.7", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_71_5_0(list);
    return new FileManDD.FileSchema("71.5", "IMAGING STOP CODES", "^RAMIS(71.5,", List.copyOf(list));
  }

  private static void addFields_71_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VALID SITES OF ADMINISTRATION", "validSitesOfAdministration", "MULTIPLE", "SITE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROMPT FOR FREE TEXT SITE?", "promptForFreeTextSite", "SET_OF_CODES", "0", "3", "", List.of("Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("100", "SYNONYMS", "synonyms", "MULTIPLE", "SYN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_71_6_0(list);
    return new FileManDD.FileSchema("71.6", "ROUTE OF ADMINISTRATION", "^RAMIS(71.6,", List.copyOf(list));
  }

  private static void addFields_71_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "SYNONYM", "synonym", "MULTIPLE", "SYN", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_71_7_0(list);
    return new FileManDD.FileSchema("71.7", "SITE OF ADMINISTRATION", "^RAMIS(71.7,", List.copyOf(list));
  }

  private static void addFields_71_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VENDOR/PHARMACY", "vendorPharmacy", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_71_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_71_8_0(list);
    return new FileManDD.FileSchema("71.8", "RADIOPHARMACEUTICAL SOURCE", "^RAMIS(71.8,", List.copyOf(list));
  }

  private static void addFields_71_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER/ID", "numberId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOURCE", "source", "POINTER", "0", "2", "71.8", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EXPIRATION DATE", "expirationDate", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "KIT #", "kit", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RADIOPHARM", "radiopharm", "POINTER", "0", "5", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE", "inactive", "SET_OF_CODES", "0", "6", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_71_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_71_9_0(list);
    return new FileManDD.FileSchema("71.9", "RADIOPHARMACEUTICAL LOT", "^RAMIS(71.9,", List.copyOf(list));
  }

  private static void addFields_71_98_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY NUMBER", "facilityNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FACILITY RADIOLOGY ADPAC", "facilityRadiologyAdpac", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DAYS FOR DEACTIVATION", "daysForDeactivation", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MATCHING COMPLETE", "matchingComplete", "SET_OF_CODES", "0", "4", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "LAST PROCEDURE MATCHED", "lastProcedureMatched", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DAYS AFTER CREATION BULLETIN", "daysAfterCreationBulletin", "SET_OF_CODES", "0", "6", "", List.of("D:DAILY", "W:WEEKLY", "M:MONTHLY", "Q:QUARTERLY", "S:SEMI-ANNUAL", "A:ANNUAL"), false));
    list.add(new FileManDD.FieldSpec("6", "RADIOLOGY NTRT MAIL GROUP", "radiologyNtrtMailGroup", "POINTER", "0", "7", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NTRT ISAAC SCHEMA PATH", "ntrtIsaacSchemaPath", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ISAAC ON LINE", "isaacOnLine", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "SEEDING COMPLETE", "seedingComplete", "SET_OF_CODES", "0", "10", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("10", "NTRT AITC PORT", "ntrtAitcPort", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NTRT IP ADDRESS", "ntrtIpAddress", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "NTRT IP ADDRESS1", "ntrtIpAddress1", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.6", "NTRT ISAAC SCHEMA NAME", "ntrtIsaacSchemaName", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71_98() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_71_98_0(list);
    return new FileManDD.FileSchema("71.98", "MASTER RADIOLOGY SITE", "^RAMRPF(71.98,", List.copyOf(list));
  }

  private static void addFields_71_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "GOLD NAME", "goldName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CPT CODE", "cptCode", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOINC CODE", "loincCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "LOINC SHORT DESCRIPTION", "loincShortDescription", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.3", "LOINC LONG DESCRIPTION", "loincLongDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MRPF LONG NAME", "mrpfLongName", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.97", "REPLACED BY VHA STANDARD TERM", "replacedByVhaStandardTerm", "POINTER", "VUID", "3", "71.99", List.of(), false));
    list.add(new FileManDD.FieldSpec("99.98", "MASTER ENTRY FOR VUID", "masterEntryForVuid", "SET_OF_CODES", "VUID", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("99.99", "VUID", "vuid", "STRING", "VUID", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.991", "EFFECTIVE DATE/TIME", "effectiveDateTime", "MULTIPLE", "TERMSTATUS", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_71_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_71_99_0(list);
    return new FileManDD.FileSchema("71.99", "MASTER RADIOLOGY PROCEDURE", "^RAMRPF(71.99,", List.copyOf(list));
  }

  private static void addFields_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "TECHNOLOGIST REQUIRED?", "technologistRequired", "SET_OF_CODES", ".1", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".111", "REPORT ENTERED REQUIRED?", "reportEnteredRequired", "SET_OF_CODES", ".1", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".112", "VERIFIED REPORT REQUIRED?", "verifiedReportRequired", "SET_OF_CODES", ".1", "12", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".113", "PROCEDURE MODIFIERS REQUIRED?", "procedureModifiersRequired", "SET_OF_CODES", ".1", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".114", "CPT MODIFIERS REQUIRED?", "cptModifiersRequired", "SET_OF_CODES", ".1", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".116", "IMPRESSION REQUIRED?", "impressionRequired", "SET_OF_CODES", ".1", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "RESIDENT OR STAFF REQUIRED?", "residentOrStaffRequired", "SET_OF_CODES", ".1", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".13", "DETAILED PROCEDURE REQUIRED?", "detailedProcedureRequired", "SET_OF_CODES", ".1", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".14", "FILM ENTRY REQUIRED?", "filmEntryRequired", "SET_OF_CODES", ".1", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".15", "DIAGNOSTIC CODE REQUIRED?", "diagnosticCodeRequired", "SET_OF_CODES", ".1", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".16", "CAMERA/EQUIP/RM REQUIRED?", "cameraEquipRmRequired", "SET_OF_CODES", ".1", "6", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".21", "ASK FOR TECHNOLOGIST?", "askForTechnologist", "SET_OF_CODES", ".2", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".211", "ASK FOR USER CODE?", "askForUserCode", "SET_OF_CODES", ".2", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".213", "ASK PROCEDURE MODIFIERS?", "askProcedureModifiers", "SET_OF_CODES", ".2", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".214", "ASK CPT MODIFIERS?", "askCptModifiers", "SET_OF_CODES", ".2", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".22", "ASK FOR INTERPRETING PHYS?", "askForInterpretingPhys", "SET_OF_CODES", ".2", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".23", "ASK FOR PROCEDURE?", "askForProcedure", "SET_OF_CODES", ".2", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".24", "ASK FOR FILM DATA?", "askForFilmData", "SET_OF_CODES", ".2", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".25", "ASK FOR DIAGNOSTIC CODE?", "askForDiagnosticCode", "SET_OF_CODES", ".2", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".26", "ASK FOR CAMERA/EQUIP/RM?", "askForCameraEquipRm", "SET_OF_CODES", ".2", "6", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".27", "ASK MEDICATIONS & DOSAGES?", "askMedicationsDosages", "SET_OF_CODES", ".2", "7", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".28", "ASK MED ADM DT/TIME/PERSON?", "askMedAdmDtTimePerson", "SET_OF_CODES", ".2", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".31", "CLINIC REPORT?", "clinicReport", "SET_OF_CODES", ".3", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".311", "CAMERA/EQUIP/RM REPORT?", "cameraEquipRmReport", "SET_OF_CODES", ".3", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".312", "PHYSICIAN REPORT?", "physicianReport", "SET_OF_CODES", ".3", "12", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".313", "RESIDENT REPORT?", "residentReport", "SET_OF_CODES", ".3", "13", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".314", "STAFF REPORT?", "staffReport", "SET_OF_CODES", ".3", "14", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".315", "DELINQUENT STATUS REPORT?", "delinquentStatusReport", "SET_OF_CODES", ".3", "15", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".32", "PTF BEDSECTION REPORT?", "ptfBedsectionReport", "SET_OF_CODES", ".3", "2", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".33", "SERVICE REPORT?", "serviceReport", "SET_OF_CODES", ".3", "3", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".34", "SHARING/CONTRACT REPORT?", "sharingContractReport", "SET_OF_CODES", ".3", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".35", "WARD REPORT?", "wardReport", "SET_OF_CODES", ".3", "5", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".36", "FILM USAGE REPORT?", "filmUsageReport", "SET_OF_CODES", ".3", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".37", "TECHNOLOGIST REPORT?", "technologistReport", "SET_OF_CODES", ".3", "7", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".38", "AMIS REPORT?", "amisReport", "SET_OF_CODES", ".3", "8", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".39", "DETAILED PROCEDURE REPORT?", "detailedProcedureReport", "SET_OF_CODES", ".3", "9", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".51", "RADIOPHARMS/DOSAGES REQUIRED?", "radiopharmsDosagesRequired", "SET_OF_CODES", ".5", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".53", "ACTIVITY DRAWN REQUIRED?", "activityDrawnRequired", "SET_OF_CODES", ".5", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".54", "DRAWN DT/TIME/PERSON REQUIRED?", "drawnDtTimePersonRequired", "SET_OF_CODES", ".5", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".55", "ADM DT/TIME/PERSON REQUIRED?", "admDtTimePersonRequired", "SET_OF_CODES", ".5", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".57", "ROUTE/SITE REQUIRED?", "routeSiteRequired", "SET_OF_CODES", ".5", "7", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".58", "LOT NO. REQUIRED?", "lotNoRequired", "SET_OF_CODES", ".5", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".59", "VOLUME/FORM REQUIRED?", "volumeFormRequired", "SET_OF_CODES", ".5", "9", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".61", "ASK RADIOPHARMS AND DOSAGES?", "askRadiopharmsAndDosages", "SET_OF_CODES", ".6", "1", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".611", "PRINT DOSAGE TICKET?", "printDosageTicket", "SET_OF_CODES", ".6", "11", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".63", "ASK ACTIVITY DRAWN?", "askActivityDrawn", "SET_OF_CODES", ".6", "3", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".64", "ASK DRAWN DT/TIME/PERSON?", "askDrawnDtTimePerson", "SET_OF_CODES", ".6", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".65", "ASK ADM DT/TIME/PERSON?", "askAdmDtTimePerson", "SET_OF_CODES", ".6", "5", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".67", "ASK ROUTE/SITE OF ADM?", "askRouteSiteOfAdm", "SET_OF_CODES", ".6", "7", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".68", "ASK LOT NO.?", "askLotNo", "SET_OF_CODES", ".6", "8", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec(".69", "ASK VOLUME/FORM?", "askVolumeForm", "SET_OF_CODES", ".6", "9", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("1", "GENERATE EXAM ALERT?", "generateExamAlert", "SET_OF_CODES", "ALERT", "1", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "DEFAULT NEXT STATUS", "defaultNextStatus", "POINTER", "0", "2", "72", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ORDER", "order", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "USER KEY NEEDED", "userKeyNeeded", "POINTER", "0", "4", "19.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "APPEAR ON STATUS TRACKING?", "appearOnStatusTracking", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "ALLOW CANCELLING?", "allowCancelling", "SET_OF_CODES", "0", "6", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "7", "79.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "GENERATE EXAMINED HL7 MESSAGE", "generateExaminedHl7Message", "SET_OF_CODES", "0", "8", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "VISTARAD CATEGORY", "vistaradCategory", "SET_OF_CODES", "0", "9", "", List.of("W:Waiting for Exam", "E:Examined", "D:Dictated/Interpreted", "T:Transcribed"), false));
  }

  private static FileManDD.FileSchema buildSchema_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(61);
    addFields_72_0(list);
    return new FileManDD.FileSchema("72", "EXAMINATION STATUS", "^RA(72,", List.copyOf(list));
  }

  private static void addFields_73_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODALITY ABBREVIATION", "modalityAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MODALITY NAME", "modalityName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("R:Retired"), false));
    list.add(new FileManDD.FieldSpec("3", "REPLACED BY", "replacedBy", "POINTER", "0", "4", "73.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_73_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_73_1_0(list);
    return new FileManDD.FileSchema("73.1", "RAD MODALITY DEFINED TERMS", "^RAMIS(73.1,", List.copyOf(list));
  }

  private static void addFields_73_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "WAIT TIMES PROCEDURE TYPE", "waitTimesProcedureType", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCEDURE SUBCATEGORY", "procedureSubcategory", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RVU PROCEDURE TYPE", "rvuProcedureType", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTOR", "descriptor", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CMS WORK RVU", "cmsWorkRvu", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VA GAP WRVU", "vaGapWrvu", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "BI-RADS PROCEDURE", "biRadsProcedure", "SET_OF_CODES", "0", "8", "", List.of("Y:Yes"), false));
  }

  private static FileManDD.FileSchema buildSchema_73_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_73_2_0(list);
    return new FileManDD.FileSchema("73.2", "RADIOLOGY CPT BY PROCEDURE TYPE", "^RA(73.2,", List.copyOf(list));
  }

  private static void addFields_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DAY-CASE#", "dayCase", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT NAME", "patientName", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EXAM DATE/TIME", "examDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "CASE NUMBER", "caseNumber", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4.5", "OTHER CASE#", "otherCase", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REPORT STATUS", "reportStatus", "SET_OF_CODES", "0", "5", "", List.of("V:VERIFIED", "R:RELEASED/NOT VERIFIED", "PD:PROBLEM DRAFT", "D:DRAFT", "EF:ELECTRONICALLY FILED", "X:DELETED"), true));
    list.add(new FileManDD.FieldSpec("6", "DATE REPORT ENTERED", "dateReportEntered", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "VERIFIED DATE", "verifiedDate", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REPORTED DATE", "reportedDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "VERIFYING PHYSICIAN", "verifyingPhysician", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.1", "TELERADIOLOGY PHYSICIAN NAME", "teleradiologyPhysicianName", "STRING", "TT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "TELERADIOLOGY PHYSICIAN NPI", "teleradiologyPhysicianNpi", "STRING", "TT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "REPORT VERIFIED BY COTS APP", "reportVerifiedByCotsApp", "POINTER", "TT", "3", "771", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ELECTRONIC SIGNATURE CODE", "electronicSignatureCode", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TRANSCRIPTIONIST", "transcriptionist", "POINTER", "T", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DATE REPORT PRINTED", "dateReportPrinted", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PRE-VERIFICATION DATE/TIME", "preVerificationDateTime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PRE-VERIFICATION USER", "preVerificationUser", "POINTER", "0", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PRE-VERIFICATION E-SIG", "preVerificationESig", "STRING", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "STATUS CHANGED TO VERIFIED BY", "statusChangedToVerifiedBy", "POINTER", "0", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DATE INITIAL OUTSIDE RPT ENTRY", "dateInitialOutsideRptEntry", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PROBLEM STATEMENT", "problemStatement", "STRING", "P", "E1,240", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PURGED DATE", "purgedDate", "DATE_FM", "PURGE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "NO PURGE INDICATOR", "noPurgeIndicator", "SET_OF_CODES", "NOPURGE", "1", "", List.of("n:NO PURGE", "o:OK TO PURGE"), false));
    list.add(new FileManDD.FieldSpec("53", "HOSPITAL DIVISION", "hospitalDivision", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "IMAGING LOCATION", "imagingLocation", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("86", "INTERPRETING IMAGING LOCATION", "interpretingImagingLocation", "POINTER", "BA", "1", "79.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ACTIVITY LOG", "activityLog", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PROCEDURE", "procedure", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "EXAM STATUS", "examStatus", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "CATEGORY OF EXAM", "categoryOfExam", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "WARD", "ward", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "SERVICE", "service", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "PRINCIPAL CLINIC", "principalClinic", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CONTRACT/SHARING SOURCE", "contractSharingSource", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109.5", "RESEARCH SOURCE", "researchSource", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "PRIMARY INTERPRETING RESIDENT", "primaryInterpretingResident", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "PRIMARY DIAGNOSTIC CODE", "primaryDiagnosticCode", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "REQUESTING PHYSICIAN", "requestingPhysician", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "PRIMARY INTERPRETING STAFF", "primaryInterpretingStaff", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "COMPLICATION", "complication", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "PRIMARY CAMERA/EQUIP/RM", "primaryCameraEquipRm", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "BEDSECTION", "bedsection", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "REPORT TEXT", "reportText", "WORD_PROCESSING", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "IMPRESSION TEXT", "impressionText", "WORD_PROCESSING", "I", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "ADDITIONAL CLINICAL HISTORY", "additionalClinicalHistory", "WORD_PROCESSING", "H", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "ERROR REPORTS", "errorReports", "MULTIPLE", "ERR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "IMAGE", "image", "MULTIPLE", "2005", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(48);
    addFields_74_0(list);
    return new FileManDD.FileSchema("74", "RAD/NUC MED REPORTS", "^RARPT(", List.copyOf(list));
  }

  private static void addFields_74_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "REPORT NUMBER", "reportNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "STANDARD REPORT", "standardReport", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("200", "REPORT TEXT", "reportText", "WORD_PROCESSING", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("300", "IMPRESSION", "impression", "WORD_PROCESSING", "I", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_74_1_0(list);
    return new FileManDD.FileSchema("74.1", "STANDARD REPORTS", "^RA(74.1,", List.copyOf(list));
  }

  private static void addFields_74_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "BATCH NAME", "batchName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME BATCH CREATED", "dateTimeBatchCreated", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "USER WHO CREATED BATCH", "userWhoCreatedBatch", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME BATCH WAS PRINTED", "dateTimeBatchWasPrinted", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "REPORTS", "reports", "MULTIPLE", "R", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_74_2_0(list);
    return new FileManDD.FileSchema("74.2", "REPORT BATCHES", "^RABTCH(74.2,", List.copyOf(list));
  }

  private static void addFields_74_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CATEGORY OF REPORTS", "categoryOfReports", "SET_OF_CODES", "0", "2", "", List.of("I:INPATIENT", "O:OUTPATIENT", "N:NON WARD OR CLINIC", "A:ALL REPORTS"), false));
    list.add(new FileManDD.FieldSpec("75", "TOP OF PAGE MESSAGE", "topOfPageMessage", "STRING", "M", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ACTIVITY LOG", "activityLog", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_74_3_0(list);
    return new FileManDD.FileSchema("74.3", "REPORT DISTRIBUTION QUEUE", "^RABTCH(74.3,", List.copyOf(list));
  }

  private static void addFields_74_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REPORT", "report", "POINTER", "0", "1", "74", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DATE PLACED IN RPT DIST FILE", "datePlacedInRptDistFile", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPUTER USER", "computerUser", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRINT DATE/TIME", "printDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WARD", "ward", "POINTER", "0", "6", "42", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PRINCIPAL CLINIC", "principalClinic", "POINTER", "0", "8", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DISTRIBUTION QUEUE", "distributionQueue", "POINTER", "0", "11", "74.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "REQUESTING PHYSICIAN", "requestingPhysician", "POINTER", "0", "12", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_74_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_74_4_0(list);
    return new FileManDD.FileSchema("74.4", "REPORT DISTRIBUTION", "^RABTCH(74.4,", List.copyOf(list));
  }

  private static void addFields_75_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.1", "REASON FOR STUDY", "reasonForStudy", "STRING", ".1", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "2", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "3", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CATEGORY OF EXAM", "categoryOfExam", "SET_OF_CODES", "0", "4", "", List.of("I:INPATIENT", "O:OUTPATIENT", "C:CONTRACT", "S:SHARING", "E:EMPLOYEE", "R:RESEARCH"), false));
    list.add(new FileManDD.FieldSpec("5", "REQUEST STATUS", "requestStatus", "SET_OF_CODES", "0", "5", "", List.of("1:DISCONTINUED", "2:COMPLETE", "3:HOLD", "5:PENDING", "6:ACTIVE", "8:SCHEDULED", "11:UNRELEASED", "13:CANCELLED"), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEST URGENCY", "requestUrgency", "SET_OF_CODES", "0", "6", "", List.of("1:STAT", "2:URGENT", "9:ROUTINE"), false));
    list.add(new FileManDD.FieldSpec("7", "ORDER", "order", "POINTER", "0", "7", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "APPROVING RAD/NUC MED PHYS", "approvingRadNucMedPhys", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CONTRACT/SHARING SOURCE", "contractSharingSource", "POINTER", "0", "9", "34", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "RESEARCH SOURCE", "researchSource", "STRING", "R", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REASON", "reason", "POINTER", "0", "10", "75.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ORIGINAL REQUEST CHANGED", "originalRequestChanged", "SET_OF_CODES", "0", "11", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "PRE-OP SCHEDULED DATE/TIME", "preOpScheduledDateTime", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PREGNANT", "pregnant", "SET_OF_CODES", "0", "13", "", List.of("y:YES", "n:NO", "u:UNKNOWN"), true));
    list.add(new FileManDD.FieldSpec("14", "REQUESTING PHYSICIAN", "requestingPhysician", "POINTER", "0", "14", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "USER ENTERING REQUEST", "userEnteringRequest", "POINTER", "0", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REQUEST ENTERED DATE/TIME", "requestEnteredDateTime", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PAST VISIT DATE/TIME", "pastVisitDateTime", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "LAST ACTIVITY DATE/TIME", "lastActivityDateTime", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MODE OF TRANSPORT", "modeOfTransport", "SET_OF_CODES", "0", "19", "", List.of("a:AMBULATORY", "p:PORTABLE", "s:STRETCHER", "w:WHEEL CHAIR"), false));
    list.add(new FileManDD.FieldSpec("20", "IMAGING LOCATION", "imagingLocation", "POINTER", "0", "20", "79.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DATE DESIRED (Not guaranteed)", "dateDesiredNotGuaranteed", "DATE_FM", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "REQUESTING LOCATION", "requestingLocation", "POINTER", "0", "22", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SCHEDULED DATE (TIME optional)", "scheduledDateTimeOptional", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ISOLATION PROCEDURES", "isolationProcedures", "SET_OF_CODES", "0", "24", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "HOLD DESCRIPTION", "holdDescription", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "NATURE OF (NEW) ORDER ACTIVITY", "natureOfNewOrderActivity", "SET_OF_CODES", "0", "26", "", List.of("w:WRITTEN", "v:VERBAL", "p:TELEPHONED", "s:SERVICE CORRECTION", "i:POLICY", "e:PHYSICIAN ENTERED"), false));
    list.add(new FileManDD.FieldSpec("27", "CANCEL DESCRIPTION", "cancelDescription", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "REQUEST STATUS TIMES", "requestStatusTimes", "MULTIPLE", "T", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "0", "28", "375", List.of(), true));
    list.add(new FileManDD.FieldSpec("91", "PRIMARY ORDERING ICD DIAGNOSIS", "primaryOrderingIcdDiagnosis", "POINTER", "BA", "1", "80", List.of(), true));
    list.add(new FileManDD.FieldSpec("92", "PRIMARY DX RELATED TO SC", "primaryDxRelatedToSc", "SET_OF_CODES", "BA", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("93", "PRIMARY DX RELATED TO AO", "primaryDxRelatedToAo", "SET_OF_CODES", "BA", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("94", "PRIMARY DX RELATED TO IR", "primaryDxRelatedToIr", "SET_OF_CODES", "BA", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("95", "PRIMARY DX RELATED TO SWAC", "primaryDxRelatedToSwac", "SET_OF_CODES", "BA", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("96", "PRIMARY DX RELATED TO MST", "primaryDxRelatedToMst", "SET_OF_CODES", "BA", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("97", "PRIMARY DX RELATED TO HNC", "primaryDxRelatedToHnc", "SET_OF_CODES", "BA", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("98", "SECONDARY ORDERING ICD DIAG.", "secondaryOrderingIcdDiag", "MULTIPLE", "BAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "PRIMARY DX RELATED TO CV", "primaryDxRelatedToCv", "SET_OF_CODES", "BA", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "PRIMARY DX RELATED TO SHAD", "primaryDxRelatedToShad", "SET_OF_CODES", "BA", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("125", "PROCEDURE MODIFIERS", "procedureModifiers", "MULTIPLE", "M", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "REFERRED TO COMMUNITY CARE?", "referredToCommunityCare", "SET_OF_CODES", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "COMMUNITY CARE CONSULT ID", "communityCareConsultId", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "COMMUNITY CARE REFERRAL DATE", "communityCareReferralDate", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "CLINICAL HISTORY FOR EXAM", "clinicalHistoryForExam", "WORD_PROCESSING", "H", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_75_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(46);
    addFields_75_1_0(list);
    return new FileManDD.FileSchema("75.1", "RAD/NUC MED ORDERS", "^RAO(75.1,", List.copyOf(list));
  }

  private static void addFields_75_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF REASON", "typeOfReason", "SET_OF_CODES", "0", "2", "", List.of("1:CANCEL REQUEST", "3:HOLD REQUEST", "9:GENERAL REQUEST"), false));
    list.add(new FileManDD.FieldSpec("3", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NATURE OF ORDER ACTIVITY", "natureOfOrderActivity", "SET_OF_CODES", "0", "4", "", List.of("w:WRITTEN", "v:VERBAL", "p:TELEPHONED", "s:SERVICE CORRECTION", "x:REJECTED", "d:DUPLICATE", "i:POLICY", "e:PHYSICIAN ENTERED", "a:AUTO"), true));
    list.add(new FileManDD.FieldSpec("5", "NATIONAL", "national", "SET_OF_CODES", "0", "5", "", List.of("Y:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_75_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_75_2_0(list);
    return new FileManDD.FileSchema("75.2", "RAD/NUC MED REASON", "^RA(75.2,", List.copyOf(list));
  }

  private static void addFields_75_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "JUSTIFICATION", "justification", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EXPLAIN", "explain", "SET_OF_CODES", "0", "2", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_75_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_75_3_0(list);
    return new FileManDD.FileSchema("75.3", "COMMUNITY CARE JUSTIFICATIONS", "^RA(75.3,", List.copyOf(list));
  }

  private static void addFields_78_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "COMPLICATION", "complication", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CONTRAST MEDIUM REACTION?", "contrastMediumReaction", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), true));
  }

  private static FileManDD.FileSchema buildSchema_78_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_78_1_0(list);
    return new FileManDD.FileSchema("78.1", "COMPLICATION TYPES", "^RA(78.1,", List.copyOf(list));
  }

  private static void addFields_78_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FORMAT NAME", "formatName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NUMBER OF ROWS IN FORMAT", "numberOfRowsInFormat", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("50", "PRINT FIELDS", "printFields", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "COMPILED LOGIC", "compiledLogic", "WORD_PROCESSING", "E", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_78_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_78_2_0(list);
    return new FileManDD.FileSchema("78.2", "LBL/HDR/FTR FORMATS", "^RA(78.2,", List.copyOf(list));
  }

  private static void addFields_78_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DIAGNOSTIC CODE", "diagnosticCode", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PRINT ON ABNORMAL REPORT", "printOnAbnormalReport", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "GENERATE ABNORMAL ALERT?", "generateAbnormalAlert", "SET_OF_CODES", "0", "4", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "INACTIVE", "inactive", "SET_OF_CODES", "0", "5", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "*EXPRESSION", "expression", "POINTER", "0", "6", "757.01", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DISPLAY TEXT", "displayText", "STRING", "1", "E1,245", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_78_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_78_3_0(list);
    return new FileManDD.FileSchema("78.3", "DIAGNOSTIC CODES", "^RA(78.3,", List.copyOf(list));
  }

  private static void addFields_78_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILM", "film", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IS THIS A 'CINE' FILM SIZE?", "isThisACineFilmSize", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("3", "FLUORO ONLY?", "fluoroOnly", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "INACTIVATION DATE", "inactivationDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WASTED FILM?", "wastedFilm", "SET_OF_CODES", "0", "4", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "ANALOGOUS UNWASTED FILM SIZE", "analogousUnwastedFilmSize", "POINTER", "0", "5", "78.4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_78_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_78_4_0(list);
    return new FileManDD.FileSchema("78.4", "FILM SIZES", "^RA(78.4,", List.copyOf(list));
  }

  private static void addFields_78_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CAMERA/EQUIP/RM", "cameraEquipRm", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_78_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_78_6_0(list);
    return new FileManDD.FileSchema("78.6", "CAMERA/EQUIP/RM", "^RA(78.6,", List.copyOf(list));
  }

  private static void addFields_78_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PRINT FIELD", "printField", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE OF DATA", "typeOfData", "SET_OF_CODES", "0", "2", "", List.of("P:PATIENT DEMOGRAPHICS", "V:VISIT SPECIFIC", "E:EXAM SPECIFIC", "O:OTHER"), false));
    list.add(new FileManDD.FieldSpec("3", "DEFAULT TITLE", "defaultTitle", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEST VALUE", "testValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INTERNAL VARIABLE", "internalVariable", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "UNIQUE", "unique", "SET_OF_CODES", "0", "6", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("100", "MUMPS CODE TO SET VARIABLE", "mumpsCodeToSetVariable", "STRING", "E", "E1,240", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_78_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_78_7_0(list);
    return new FileManDD.FileSchema("78.7", "LABEL PRINT FIELDS", "^RA(78.7,", List.copyOf(list));
  }

  private static void addFields_79_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "TRACK EXAM STATUS CHANGES", "trackExamStatusChanges", "SET_OF_CODES", ".1", "10", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".111", "ASK EXAM STATUS TIME", "askExamStatusTime", "SET_OF_CODES", ".1", "11", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".112", "ALLOW STANDARD REPORTS", "allowStandardReports", "SET_OF_CODES", ".1", "12", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".113", "ALLOW BATCHING OF REPORTS", "allowBatchingOfReports", "SET_OF_CODES", ".1", "13", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".114", "ALLOW COPYING OF REPORTS", "allowCopyingOfReports", "SET_OF_CODES", ".1", "14", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".116", "IMPRESSION REQUIRED ON REPORTS", "impressionRequiredOnReports", "SET_OF_CODES", ".1", "16", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".117", "ASK 'REQUESTED DATE'", "askRequestedDate", "SET_OF_CODES", ".1", "17", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".118", "ALLOW VERIFYING BY RESIDENTS", "allowVerifyingByResidents", "SET_OF_CODES", ".1", "18", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".119", "TRACK REQUEST STATUS CHANGES", "trackRequestStatusChanges", "SET_OF_CODES", ".1", "19", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "PRINT FLASH CARD FOR EACH EXAM", "printFlashCardForEachExam", "SET_OF_CODES", ".1", "2", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".121", "ASK 'IMAGING LOCATION'", "askImagingLocation", "SET_OF_CODES", ".1", "21", "", List.of("y:YES", "n:NO"), false));
    list.add(new FileManDD.FieldSpec(".122", "ALLOW RPTS ON CANCELLED CASES?", "allowRptsOnCancelledCases", "SET_OF_CODES", ".1", "22", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".124", "TIME LIMIT FOR FUTURE EXAMS", "timeLimitForFutureExams", "NUMBER", ".1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".125", "WARNING ON RPTS NOT YET VERIF?", "warningOnRptsNotYetVerif", "SET_OF_CODES", ".1", "25", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".126", "AUTO E-MAIL TO REQ. PHYS?", "autoEMailToReqPhys", "SET_OF_CODES", ".1", "26", "", List.of("1:yes"), false));
    list.add(new FileManDD.FieldSpec(".127", "ALLOW E-SIG ON COTS HL7 RPTS", "allowESigOnCotsHl7Rpts", "SET_OF_CODES", ".1", "27", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".128", "INTERPRETING STAFF REQ'D?", "interpretingStaffReqD", "SET_OF_CODES", ".1", "28", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".129", "HL7 RECEIVING APPLICATIONS", "hl7ReceivingApplications", "MULTIPLE", "HL7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".131", "USE SITE ACCESSION NUMBER?", "useSiteAccessionNumber", "SET_OF_CODES", ".1", "31", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO USER CODE FILING", "autoUserCodeFiling", "SET_OF_CODES", ".1", "6", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".17", "DETAILED PROCEDURE REQUIRED", "detailedProcedureRequired", "SET_OF_CODES", ".1", "7", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".18", "PRINT JACKET LBLS W/EACH VISIT", "printJacketLblsWEachVisit", "SET_OF_CODES", ".1", "8", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec(".19", "ASK 'CAMERA/EQUIP/RM'", "askCameraEquipRm", "SET_OF_CODES", ".1", "9", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("25", "CONTRAST REACTION MESSAGE", "contrastReactionMessage", "STRING", "CON", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "IMAGING LOCATIONS", "imagingLocations", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "CLINICAL HISTORY MESSAGE", "clinicalHistoryMessage", "STRING", "HIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RESOURCE DEVICE", "resourceDevice", "POINTER", "RDEV", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "RPHARM DOSE WARNING MESSAGE", "rpharmDoseWarningMessage", "WORD_PROCESSING", "RWARN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "USER PREFERS LONG DISPLAY", "userPrefersLongDisplay", "MULTIPLE", "LDIS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("175", "PERF INDIC SMTP E-MAIL ADDRESS", "perfIndicSmtpEMailAddress", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "FACILITY PHONE NUMBER", "facilityPhoneNumber", "STRING", "PHO", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_79() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(32);
    addFields_79_0(list);
    return new FileManDD.FileSchema("79", "RAD/NUC MED DIVISION", "^RA(79,", List.copyOf(list));
  }

  private static void addFields_79_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "POINTER", "0", "1", "44", List.of(), true));
    list.add(new FileManDD.FieldSpec(".1", "SUPPRESS ORDERING?", "suppressOrdering", "SET_OF_CODES", ".1", "1", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("2", "HOW MANY FLASH CARDS PER VISIT", "howManyFlashCardsPerVisit", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FLASH CARD PRINTER NAME", "flashCardPrinterName", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "HOW MANY JACKET LBLS PER VISIT", "howManyJacketLblsPerVisit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "JACKET LABEL PRINTER NAME", "jacketLabelPrinterName", "POINTER", "0", "5", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "6", "79.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT FLASH CARD FORMAT", "defaultFlashCardFormat", "POINTER", "0", "7", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "HOW MANY EXAM LABELS PER EXAM", "howManyExamLabelsPerExam", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DEFAULT EXAM LABEL FORMAT", "defaultExamLabelFormat", "POINTER", "0", "9", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "REPORT PRINTER NAME", "reportPrinterName", "POINTER", "0", "10", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DEFAULT JACKET LABEL FORMAT", "defaultJacketLabelFormat", "POINTER", "0", "11", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DEFAULT REPORT HEADER FORMAT", "defaultReportHeaderFormat", "POINTER", "0", "12", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DEFAULT REPORT FOOTER FORMAT", "defaultReportFooterFormat", "POINTER", "0", "13", "78.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REPORT LEFT MARGIN", "reportLeftMargin", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REPORT RIGHT MARGIN", "reportRightMargin", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "REQUEST PRINTER NAME", "requestPrinterName", "POINTER", "0", "16", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "ALLOW 'RELEASED/NOT VERIFIED'", "allowReleasedNotVerified", "SET_OF_CODES", "0", "17", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("18", "PRINT DX CODES IN REPORT?", "printDxCodesInReport", "SET_OF_CODES", "0", "18", "", List.of("Y:yes", "N:no"), false));
    list.add(new FileManDD.FieldSpec("19", "INACTIVE", "inactive", "DATE_FM", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "URGENT REQUEST ALERTS?", "urgentRequestAlerts", "SET_OF_CODES", "0", "20", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("21", "CREDIT METHOD", "creditMethod", "SET_OF_CODES", "0", "21", "", List.of("0:Regular Credit", "1:Interpretation Only", "2:No Credit", "3:Technical Component Only"), false));
    list.add(new FileManDD.FieldSpec("22", "DSS ID", "dssId", "POINTER", "0", "22", "40.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DOSAGE TICKET PRINTER", "dosageTicketPrinter", "POINTER", "0", "23", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "CANCELLED REQUEST PRINTER", "cancelledRequestPrinter", "POINTER", "0", "24", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "RAD/NUC MED DIVISION", "radNucMedDivision", "POINTER", "DIV", "1", "79", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VOICE DICTATION AUTO-PRINT", "voiceDictationAutoPrint", "SET_OF_CODES", "0", "26", "", List.of("Y:yes"), false));
    list.add(new FileManDD.FieldSpec("28", "REGISTERED REQUEST PRINTER", "registeredRequestPrinter", "POINTER", "0", "25", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "ALTERNATE REQUEST PRINTER", "alternateRequestPrinter", "POINTER", "ARP", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "ALTERNATE PRINTER USAGE", "alternatePrinterUsage", "SET_OF_CODES", "ARP", "2", "", List.of("1:AFTER HOURS PRINTER", "2:ALTERNATE PRINTER"), false));
    list.add(new FileManDD.FieldSpec("83", "AFTER HOURS BEGIN TIME", "afterHoursBeginTime", "STRING", "ARP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "AFTER HOURS END TIME", "afterHoursEndTime", "STRING", "ARP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "AFTER HOURS WEEKEND", "afterHoursWeekend", "SET_OF_CODES", "ARP", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("86", "AFTER HOURS HOLIDAY", "afterHoursHoliday", "SET_OF_CODES", "ARP", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("87", "ARP CATEGORY OF EXAM", "arpCategoryOfExam", "SET_OF_CODES", "ARP", "7", "", List.of("I:INPATIENT", "O:OUTPATIENT", "A:ALL"), false));
    list.add(new FileManDD.FieldSpec("88", "ALTERNATE PRT REQUESTING LOC", "alternatePrtRequestingLoc", "MULTIPLE", "ARPL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CAMERAS/EQUIP/RMS", "camerasEquipRms", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "COMMUNITY CARE REQUEST SERVICE", "communityCareRequestService", "MULTIPLE", "CON", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "DEFAULT CPT MODIFIERS(LOC)", "defaultCptModifiersLoc", "MULTIPLE", "DCM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "STAT REQUEST ALERT RECIPIENTS", "statRequestAlertRecipients", "MULTIPLE", "REC", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_79_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_79_1_0(list);
    return new FileManDD.FileSchema("79.1", "IMAGING LOCATIONS", "^RA(79.1,", List.copyOf(list));
  }

  private static void addFields_79_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TYPE OF IMAGING", "typeOfImaging", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".11", "ACTIVITY LOG CUT-OFF", "activityLogCutOff", "NUMBER", ".1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "REPORT CUT-OFF", "reportCutOff", "NUMBER", ".1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "CLINICAL HISTORY CUT-OFF", "clinicalHistoryCutOff", "NUMBER", ".1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "TRACKING TIME CUT-OFF", "trackingTimeCutOff", "NUMBER", ".1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".15", "*PRE-REGISTER DATA CUT-OFF", "preRegisterDataCutOff", "NUMBER", ".1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".16", "ORDER DATA CUT-OFF", "orderDataCutOff", "NUMBER", ".1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "OPERATING CONDITIONS", "operatingConditions", "SET_OF_CODES", "0", "4", "", List.of("N:NORMAL", "E:EMERGENCY(NORMAL COMPUTER DOWN)"), true));
    list.add(new FileManDD.FieldSpec("5", "RADIOPHARMACEUTICALS USED?", "radiopharmaceuticalsUsed", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "NEXT CASE NUMBER", "nextCaseNumber", "NUMBER", "CN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "CASE NUMBER TURNOVER DATE", "caseNumberTurnoverDate", "DATE_FM", "CN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "INTRODUCTION TEXT", "introductionText", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "PFSS Dept. Code", "pfssDeptCode", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "ACTIVITY LOG", "activityLog", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "WORK RVU (wRVU) SCALING FACTOR", "workRvuWrvuScalingFactor", "MULTIPLE", "CY", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_79_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_79_2_0(list);
    return new FileManDD.FileSchema("79.2", "IMAGING TYPE", "^RA(79.2,", List.copyOf(list));
  }

  private static void addFields_79_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EXCEPTION DATE/TIME", "exceptionDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SENDING APPLICATION", "sendingApplication", "POINTER", "0", "2", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CASE NUMBER", "caseNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "HL7 MESSAGE", "hl7Message", "POINTER", "0", "5", "773", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "USER", "user", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "REPROCESS", "reprocess", "SET_OF_CODES", "0", "7", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("1", "ERROR", "error", "STRING", "ERR", "E1,245", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_79_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_79_3_0(list);
    return new FileManDD.FileSchema("79.3", "HL7 MESSAGE EXCEPTIONS", "^RA(79.3,", List.copyOf(list));
  }

  private static void addFields_79_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HL7 APPLICATION NAME", "hl7ApplicationName", "POINTER", "0", "1", "771", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TELERADIOLOGY APPLICATION", "teleradiologyApplication", "SET_OF_CODES", "0", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("1.1", "TELERADIOLOGIST KEYWORD", "teleradiologistKeyword", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "RELEASE STUDY KEYWORD", "releaseStudyKeyword", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.3", "APPLICATION TYPE", "applicationType", "SET_OF_CODES", "0", "5", "", List.of("O:Other", "S:Speech Recognition", "P:PACS"), true));
    list.add(new FileManDD.FieldSpec("1.6", "ENABLE LOCK STUDY REPROCESSING", "enableLockStudyReprocessing", "SET_OF_CODES", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.7", "REPROCESS RETURN TO SENDER", "reprocessReturnToSender", "SET_OF_CODES", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE TYPE", "messageType", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "DEFAULT DX FOR 'R' REPORT", "defaultDxForRReport", "POINTER", "2", "1", "78.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DEFAULT DX FOR 'F' REPORT", "defaultDxForFReport", "POINTER", "2", "2", "78.3", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_79_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_79_7_0(list);
    return new FileManDD.FileSchema("79.7", "RAD/NUC MED HL7 APPLICATION EXCEPTION", "^RA(79.7,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(75.1) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String procedure,
      String typeOfImaging,
      String categoryOfExam,
      String requestStatus,
      String requestUrgency,
      String order,
      String approvingRadNucMedPhys,
      String contractSharingSource,
      String reason,
      String originalRequestChanged,
      String preOpScheduledDateTime,
      String pregnant,
      String requestingPhysician,
      String userEnteringRequest,
      String requestEnteredDateTime,
      String pastVisitDateTime,
      String lastActivityDateTime,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "75.1",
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
      if (procedure != null && !procedure.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, procedure);
      if (typeOfImaging != null && !typeOfImaging.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, typeOfImaging);
      if (categoryOfExam != null && !categoryOfExam.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, categoryOfExam);
      if (requestStatus != null && !requestStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, requestStatus);
      if (requestUrgency != null && !requestUrgency.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, requestUrgency);
      if (order != null && !order.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, order);
      if (approvingRadNucMedPhys != null && !approvingRadNucMedPhys.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, approvingRadNucMedPhys);
      if (contractSharingSource != null && !contractSharingSource.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, contractSharingSource);
      if (reason != null && !reason.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, reason);
      if (originalRequestChanged != null && !originalRequestChanged.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, originalRequestChanged);
      if (preOpScheduledDateTime != null && !preOpScheduledDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, preOpScheduledDateTime);
      if (pregnant != null && !pregnant.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, pregnant);
      if (requestingPhysician != null && !requestingPhysician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, requestingPhysician);
      if (userEnteringRequest != null && !userEnteringRequest.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, userEnteringRequest);
      if (requestEnteredDateTime != null && !requestEnteredDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, requestEnteredDateTime);
      if (pastVisitDateTime != null && !pastVisitDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, pastVisitDateTime);
      if (lastActivityDateTime != null && !lastActivityDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, lastActivityDateTime);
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
      return new State(id, "RA", 31, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("ra-31-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("ra-31-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("ra-31-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RA31Entity(EventSourcedEntityContext context) {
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

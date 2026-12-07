package io.vistaakka.estate.wave1;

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
 *   Prefix: RAAB | Name: RADIOLOGY PATCH INIT2 | ^DIC(9.4) IEN: 283 | Wave: 1
 *   Owned FileMan Files: 7 (7 with live ^DD schemas, 158 total ^DD fields) | Primary File: #75.1 (^RAO(75.1,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-raab-283")
public class RAAB283Entity extends EventSourcedEntity<RAAB283Entity.State, RAAB283Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("70:^RADPT(", "71:^RAMIS(71,", "71.1:^RAMIS(71.1,", "71.3:^RAMIS(71.3,", "74.4:^RABTCH(74.4,", "75.1:^RAO(75.1,", "79.1:^RA(79.1,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "75.1";
  public static final int DD_FILES_TYPED = 7;
  public static final int DD_FIELDS_TYPED = 158;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("70", buildSchema_70());
    map.put("71", buildSchema_71());
    map.put("71.1", buildSchema_71_1());
    map.put("71.3", buildSchema_71_3());
    map.put("74.4", buildSchema_74_4());
    map.put("75.1", buildSchema_75_1());
    map.put("79.1", buildSchema_79_1());
    return Map.copyOf(map);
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
      return new State(id, "RAAB", 283, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("raab-283-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("raab-283-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("raab-283-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RAAB283Entity(EventSourcedEntityContext context) {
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

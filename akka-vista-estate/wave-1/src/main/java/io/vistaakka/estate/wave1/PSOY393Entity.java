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
 *   Prefix: PSOY | Name: OUTPATIENT PATCH (PSO*6*126) | ^DIC(9.4) IEN: 393 | Wave: 1
 *   Owned FileMan Files: 3 (3 with live ^DD schemas, 229 total ^DD fields) | Primary File: #53 (^PS(53,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psoy-393")
public class PSOY393Entity extends EventSourcedEntity<PSOY393Entity.State, PSOY393Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("52:^PSRX(", "53:^PS(53,", "59:^PS(59,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "53";
  public static final int DD_FILES_TYPED = 3;
  public static final int DD_FIELDS_TYPED = 229;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("52", buildSchema_52());
    map.put("53", buildSchema_53());
    map.put("59", buildSchema_59());
    return Map.copyOf(map);
  }

  private static void addFields_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RX #", "rx", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ISSUE DATE", "issueDate", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "2", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT STATUS", "patientStatus", "POINTER", "0", "3", "53", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROVIDER", "provider", "POINTER", "0", "4", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CLINIC", "clinic", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DRUG", "drug", "POINTER", "0", "6", "50", List.of(), true));
    list.add(new FileManDD.FieldSpec("6.5", "TRADE NAME", "tradeName", "STRING", "TN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "# OF REFILLS", "ofRefills", "NUMBER", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SIG", "sig", "STRING", "SIG", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10.1", "OERR SIG", "oerrSig", "SET_OF_CODES", "SIG", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10.2", "SIG1", "sig1", "MULTIPLE", "SIG1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.3", "ORDER CONVERTED", "orderConverted", "SET_OF_CODES", "0", "19", "", List.of("1:ORDER CONVERTED", "2:EXPIRATION TO CPRS"), false));
    list.add(new FileManDD.FieldSpec("10.6", "COPIES", "copies", "NUMBER", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "MAIL/WINDOW/PARK", "mailWindowPark", "SET_OF_CODES", "0", "11", "", List.of("M:MAIL", "W:WINDOW", "P:PARK"), true));
    list.add(new FileManDD.FieldSpec("12", "REMARKS", "remarks", "STRING", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "ADMINISTERED IN CLINIC", "administeredInClinic", "SET_OF_CODES", "0", "15", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "ENTERED BY", "enteredBy", "POINTER", "0", "16", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "UNIT PRICE OF DRUG", "unitPriceOfDrug", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "DIVISION", "division", "POINTER", "2", "9", "59", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "LOGIN DATE", "loginDate", "DATE_FM", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "FILL DATE", "fillDate", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PHARMACIST", "pharmacist", "POINTER", "2", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "LOT #", "lot", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "DISPENSED DATE", "dispensedDate", "DATE_FM", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("26", "EXPIRATION DATE", "expirationDate", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26.1", "CANCEL DATE", "cancelDate", "DATE_FM", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "NDC", "ndc", "STRING", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MANUFACTURER", "manufacturer", "STRING", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DRUG EXPIRATION DATE", "drugExpirationDate", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "GENERIC PROVIDER", "genericProvider", "STRING", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "RELEASED DATE/TIME", "releasedDateTime", "DATE_FM", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LABEL DATE/TIME", "labelDateTime", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.1", "RETURNED TO STOCK", "returnedToStock", "DATE_FM", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.2", "REPRINT", "reprint", "SET_OF_CODES", "2", "14", "", List.of("1:REPRINTED"), false));
    list.add(new FileManDD.FieldSpec("32.3", "BINGO WAIT TIME", "bingoWaitTime", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32.4", "ACTIVE DUTY OVERRIDE", "activeDutyOverride", "SET_OF_CODES", "2", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "SEVERITY", "severity", "STRING", "DRI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "AFFECTED MEDICATION", "affectedMedication", "STRING", "DRI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34.1", "DRUG ALLERGY INDICATION", "drugAllergyIndication", "SET_OF_CODES", "3", "6", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("34.11", "DRUG ALLERGY INGREDIENTS", "drugAllergyIngredients", "MULTIPLE", "DAI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "METHOD OF PICK-UP", "methodOfPickUp", "STRING", "MP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ARCHIVED", "archived", "SET_OF_CODES", "ARC", "1", "", List.of("1:ARCHIVED"), false));
    list.add(new FileManDD.FieldSpec("37", "MEDICATION ROUTES", "medicationRoutes", "MULTIPLE", "MEDR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37.1", "SCHEDULES", "schedules", "MULTIPLE", "SCH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "FINISHING PERSON", "finishingPerson", "POINTER", "OR1", "5", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.1", "FILLING PERSON", "fillingPerson", "POINTER", "OR1", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.2", "CHECKING PHARMACIST", "checkingPharmacist", "POINTER", "OR1", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("38.3", "FINISH DATE/TIME", "finishDateTime", "DATE_FM", "OR1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "PROVIDER COMMENTS", "providerComments", "WORD_PROCESSING", "PRC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.1", "PHARMACY INSTRUCTIONS", "pharmacyInstructions", "WORD_PROCESSING", "PI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.2", "PHARMACY ORDERABLE ITEM", "pharmacyOrderableItem", "POINTER", "OR1", "1", "50.7", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.3", "PLACER ORDER #", "placerOrder", "NUMBER", "OR1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.4", "PREVIOUS ORDER #", "previousOrder", "POINTER", "OR1", "3", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("39.5", "FORWARD ORDER #", "forwardOrder", "POINTER", "OR1", "4", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "ACTIVITY LOG", "activityLog", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "WAS THE PATIENT COUNSELED", "wasThePatientCounseled", "SET_OF_CODES", "PC", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("42", "WAS COUNSELING UNDERSTOOD", "wasCounselingUnderstood", "SET_OF_CODES", "PC", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("45.1", "TITRATION DOSE RX", "titrationDoseRx", "POINTER", "TIT", "1", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.2", "MAINTENANCE DOSE RX", "maintenanceDoseRx", "POINTER", "TIT", "2", "52", List.of(), false));
    list.add(new FileManDD.FieldSpec("45.3", "TITRATION RX FLAG", "titrationRxFlag", "SET_OF_CODES", "TIT", "3", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("52", "REFILL", "refill", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52.25", "REJECT INFO", "rejectInfo", "MULTIPLE", "REJ", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PARTIAL DATE", "partialDate", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "RETURN TO STOCK LOG", "returnToStockLog", "MULTIPLE", "RTS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("81", "DAW CODE", "dawCode", "STRING", "EPH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "RE-TRANSMIT FLAG", "reTransmitFlag", "SET_OF_CODES", "EPH", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("83", "DATE NDC VALIDATED", "dateNdcValidated", "DATE_FM", "EPH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("84", "NDC VALIDATED BY", "ndcValidatedBy", "POINTER", "EPH", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "BILLING ELIGIBILITY INDICATOR", "billingEligibilityIndicator", "SET_OF_CODES", "EPH", "5", "", List.of("T:TRICARE", "V:VETERAN", "C:CHAMPVA"), false));
    list.add(new FileManDD.FieldSpec("86", "EPHARMACY SUSPENSE HOLD DATE", "epharmacySuspenseHoldDate", "DATE_FM", "EPH", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "REMOTE FILL SITE", "remoteFillSite", "STRING", "OF", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "REMOTE PHARMACIST", "remotePharmacist", "STRING", "OF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "REMOTE PHARMACIST PHONE", "remotePharmacistPhone", "STRING", "OF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "BYPASS 3/4 DAY SUPPLY LOGIC", "bypass34DaySupplyLogic", "SET_OF_CODES", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("96", "REMOTE FILLING PERSON", "remoteFillingPerson", "STRING", "OF", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "REMOTE CHECKING PHARMACIST", "remoteCheckingPharmacist", "STRING", "OF", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "HOLD REASON", "holdReason", "SET_OF_CODES", "H", "1", "", List.of("1:INSUFFICIENT QTY IN STOCK", "2:DRUG-DRUG INTERACTION", "4:PROVIDER TO BE CONTACTED", "6:ADVERSE DRUG REACTION", "7:BAD ADDRESS", "8:PER PATIENT REQUEST", "9:CONSULT/PRIOR APPROVAL NEEDED", "98:OTHER/TECH (NON-CLINICAL)", "99:OTHER/RPH (CLINICAL)"), true));
  }

  private static void addFields_52_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("99.1", "HOLD COMMENTS", "holdComments", "STRING", "H", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99.2", "HOLD DATE", "holdDate", "DATE_FM", "H", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("100", "STATUS", "status", "SET_OF_CODES", "STA", "1", "", List.of("0:ACTIVE", "1:NON-VERIFIED", "2:REFILL", "3:HOLD", "4:DRUG INTERACTIONS", "5:SUSPENDED", "10:DONE", "11:EXPIRED", "12:DISCONTINUED", "13:DELETED", "14:DISCONTINUED BY PROVIDER", "15:DISCONTINUED (EDIT)"), true));
    list.add(new FileManDD.FieldSpec("100.1", "DISCONTINUE TYPE", "discontinueType", "SET_OF_CODES", "7", "1", "", List.of("1:HOSPITAL ADMISSION", "2:EDITED BY PROVIDER"), false));
    list.add(new FileManDD.FieldSpec("100.2", "MAIL EXEMPTION", "mailExemption", "SET_OF_CODES", "7", "2", "", List.of("0:REGULAR MAIL", "1:CERTIFIED MAIL", "2:DO NOT MAIL", "3:LOCAL - REGULAR", "4:LOCAL - CERTIFIED"), false));
    list.add(new FileManDD.FieldSpec("101", "LAST DISPENSED DATE", "lastDispensedDate", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "NEXT POSSIBLE FILL", "nextPossibleFill", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.1", "PRIOR FILL DATE", "priorFillDate", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102.2", "PENDING NEXT POSSIBLE FILLDATE", "pendingNextPossibleFilldate", "DATE_FM", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "NEW DRUG", "newDrug", "STRING", "DRG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "VERIFYING PHARMACIST", "verifyingPharmacist", "POINTER", "2", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "COPAY TRANSACTION TYPE", "copayTransactionType", "POINTER", "IB", "1", "350.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "IB NUMBER", "ibNumber", "POINTER", "IB", "2", "350", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.5", "COPAY TYPE AUDIT", "copayTypeAudit", "STRING", "IB", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106.6", "COPAY EXCEEDING CAP", "copayExceedingCap", "POINTER", "IB", "4", "354.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "COPAY ACTIVITY LOG", "copayActivityLog", "MULTIPLE", "COPAY", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "DELETION COMMENTS", "deletionComments", "STRING", "D", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("109", "COSIGNING PHYSICIAN", "cosigningPhysician", "POINTER", "3", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "TYPE OF RX", "typeOfRx", "NUMBER", "TYPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "POE RX", "poeRx", "SET_OF_CODES", "POE", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("112", "ORIGINAL QTY", "originalQty", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "MEDICATION INSTRUCTIONS", "medicationInstructions", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "PATIENT INSTRUCTIONS", "patientInstructions", "STRING", "INS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114.1", "OTHER PATIENT INSTRUCTIONS", "otherPatientInstructions", "STRING", "INSS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "EXPANDED PATIENT INSTRUCTIONS", "expandedPatientInstructions", "WORD_PROCESSING", "INS1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "SERVICE CONNECTED", "serviceConnected", "SET_OF_CODES", "IBQ", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("117", "MILITARY SEXUAL TRAUMA", "militarySexualTrauma", "SET_OF_CODES", "IBQ", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("118", "AGENT ORANGE EXPOSURE", "agentOrangeExposure", "SET_OF_CODES", "IBQ", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("119", "IONIZING RADIATION EXPOSURE", "ionizingRadiationExposure", "SET_OF_CODES", "IBQ", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120", "SOUTHWEST ASIA CONDITIONS", "southwestAsiaConditions", "SET_OF_CODES", "IBQ", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("120.01", "DDSTATUS", "ddstatus", "STRING", "DDSTA", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120.02", "DATE OF DEATH HISTORY", "dateOfDeathHistory", "STRING", "DDSTA", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "HEAD AND/OR NECK CANCER", "headAndOrNeckCancer", "SET_OF_CODES", "IBQ", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122", "COMBAT VETERAN", "combatVeteran", "SET_OF_CODES", "IBQ", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("122.01", "PROJ 112/SHAD", "proj112Shad", "SET_OF_CODES", "IBQ", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("123", "EXTERNAL PLACER ORDER NUMBER", "externalPlacerOrderNumber", "STRING", "EXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "EXTERNAL APPLICATION", "externalApplication", "STRING", "EXT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "PFSS ACCOUNT REFERENCE", "pfssAccountReference", "POINTER", "PFS", "1", "375", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "PFSS CHARGE ID", "pfssChargeId", "NUMBER", "PFS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "LAST DISPENSED DATE HOLDER", "lastDispensedDateHolder", "DATE_FM", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "INDICATION FOR USE", "indicationForUse", "STRING", "IND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "INDICATION FOR USE FLAG", "indicationForUseFlag", "SET_OF_CODES", "IND", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("130", "OTHER INDICATION FOR USE", "otherIndicationForUse", "STRING", "IND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "TPB RX", "tpbRx", "SET_OF_CODES", "TPB", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("301", "CLOZAPINE DOSAGE (MG/DAY)", "clozapineDosageMgDay", "NUMBER", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "WBC RESULTS", "wbcResults", "NUMBER", "SAND", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "DATE OF WBC TEST", "dateOfWbcTest", "DATE_FM", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "ANC RESULTS", "ancResults", "NUMBER", "SAND", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("310", "SIGNATURE STATUS", "signatureStatus", "SET_OF_CODES", "PKI", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("311", "BACKDOOR SIGNATURE STATUS", "backdoorSignatureStatus", "SET_OF_CODES", "PKI", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("312", "ERX SIGNATURE STATUS", "erxSignatureStatus", "SET_OF_CODES", "PKI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("400", "CMOP EVENT", "cmopEvent", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "LOT/EXP", "lotExp", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("725", "NATIONAL DATA UTILITY CLEANUP", "nationalDataUtilityCleanup", "MULTIPLE", "NDUC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52311", "ICD DIAGNOSIS", "icdDiagnosis", "MULTIPLE", "ICD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521011", "HOSPITAL COVERAGE", "hospitalCoverage", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("521012", "PARK", "park", "SET_OF_CODES", "PARK", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(137);
    addFields_52_0(list);
    addFields_52_1(list);
    return new FileManDD.FileSchema("52", "PRESCRIPTION", "^PSRX(", List.copyOf(list));
  }

  private static void addFields_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ABBR", "abbr", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS SUPPLY", "daysSupply", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "REFILLS", "refills", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RENEWABLE", "renewable", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "SC/A&A/OTHER/INPATIENT/NVA", "scAAOtherInpatientNva", "SET_OF_CODES", "0", "6", "", List.of("1:SERVICE CONNECTED", "2:A&A", "3:OTHER", "4:INPATIENT", "5:NON-VA"), true));
    list.add(new FileManDD.FieldSpec("15", "EXEMPT FROM COPAYMENT", "exemptFromCopayment", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "EXEMPT FROM CHAMPUS BILLING", "exemptFromChampusBilling", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_53_0(list);
    return new FileManDD.FileSchema("53", "RX PATIENT STATUS", "^PS(53,", List.copyOf(list));
  }

  private static void addFields_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MAILING FRANK STREET ADDRESS", "mailingFrankStreetAddress", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "AREA CODE", "areaCode", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PHONE NUMBER", "phoneNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "MAILING FRANK ZIP+4 CODE", "mailingFrankZip4Code", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "SITE NUMBER", "siteNumber", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "MAILING FRANK CITY", "mailingFrankCity", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "MAILING FRANK STATE", "mailingFrankState", "POINTER", "0", "8", "5", List.of(), false));
    list.add(new FileManDD.FieldSpec(".081", "MAILING COMMENTS", "mailingComments", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "HOLD FUNCTION?", "holdFunction", "SET_OF_CODES", "1", "23", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".091", "SUSPENSE FUNCTION?", "suspenseFunction", "SET_OF_CODES", "1", "24", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".1", "CANCEL DRUG IN SAME CLASS", "cancelDrugInSameClass", "SET_OF_CODES", "1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".111", "REFILL INACTIVE DRUG RXS", "refillInactiveDrugRxs", "SET_OF_CODES", "1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".112", "ASK METHOD OF PICKUP", "askMethodOfPickup", "SET_OF_CODES", "1", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".113", "PASS MEDS ON PROFILE", "passMedsOnProfile", "SET_OF_CODES", "1", "13", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".114", "PROFILE `SORT BY' DEFAULT", "profileSortByDefault", "SET_OF_CODES", "1", "14", "", List.of("0:DATE", "1:CLASS", "2:MEDICATION"), false));
    list.add(new FileManDD.FieldSpec(".115", "COPIES ON NEW", "copiesOnNew", "SET_OF_CODES", "1", "15", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".116", "DRUG CHECK FOR CLERK", "drugCheckForClerk", "SET_OF_CODES", "1", "16", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".117", "FEE BASIS SUPPORT", "feeBasisSupport", "SET_OF_CODES", "1", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".118", "MULTI RX REQUEST FORM", "multiRxRequestForm", "SET_OF_CODES", "1", "18", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".119", "BARCODES ON REQUEST FORMS", "barcodesOnRequestForms", "SET_OF_CODES", "1", "19", "", List.of("0:REFILL REQUEST ONLY", "1:MULTI RX REQUEST ONLY", "2:BOTH"), false));
    list.add(new FileManDD.FieldSpec(".1191", "BARCODES ON ACTION PROFILES", "barcodesOnActionProfiles", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".12", "VERIFICATION", "verification", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".121", "DISPLAY GROUP", "displayGroup", "POINTER", "1", "20", "59.3", List.of(), false));
    list.add(new FileManDD.FieldSpec(".122", "SCREEN PROFILES", "screenProfiles", "SET_OF_CODES", "1", "21", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".123", "EDIT PATIENT DATA", "editPatientData", "SET_OF_CODES", "1", "22", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".13", "EDIT DRUG", "editDrug", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".14", "RENEWING RX'S ALLOWED", "renewingRxSAllowed", "SET_OF_CODES", "1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".15", "PASS MEDS CANCEL", "passMedsCancel", "SET_OF_CODES", "1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".16", "AUTO SUSPEND", "autoSuspend", "SET_OF_CODES", "1", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".17", "SHALL COMPUTER ASSIGN RX #S", "shallComputerAssignRxS", "SET_OF_CODES", "1", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".18", "PROFILE WITH NEW PRESCRIPTIONS", "profileWithNewPrescriptions", "SET_OF_CODES", "1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".2", "SLAVED LABEL PRINTING", "slavedLabelPrinting", "SET_OF_CODES", "1", "26", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec(".51", "METHADONE PROGRAM", "methadoneProgram", "SET_OF_CODES", "5", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".52", "METHADONE DRUG", "methadoneDrug", "POINTER", "5", "2", "50", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "*SITE DEA NUMBER", "siteDeaNumber", "STRING", "SAND", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "*SITE (NATIONAL NAME)", "siteNationalName", "POINTER", "SAND", "2", "736", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DAYS TO PULL SUSP LOCAL NON-CS", "daysToPullSuspLocalNonCs", "NUMBER", "1", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "DAYS TO PULL SUSP CMOP CS", "daysToPullSuspCmopCs", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.2", "RECENTLY DC'D/EXPIRED DAYS", "recentlyDcDExpiredDays", "NUMBER", "1", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.3", "DAYS TO PULL SUSP LOCAL CS", "daysToPullSuspLocalCs", "NUMBER", "1", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.4", "DAYS TO PULL SUSP CMOP NON-CS", "daysToPullSuspCmopNonCs", "NUMBER", "1", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NEW LABEL STOCK", "newLabelStock", "SET_OF_CODES", "1", "28", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("4.2", "PROC TEL REFILLS ALL DIVISIONS", "procTelRefillsAllDivisions", "SET_OF_CODES", "RF", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXTERNAL INTERFACE", "externalInterface", "SET_OF_CODES", "1", "30", "", List.of("0:INTERFACE TURNED OFF", "1:SEND ALL ORDERS AND PRINT LABEL", "2:SEND ALL ORDERS AND DON'T PRINT LABEL", "3:SEND MARKED ORDERS AND DON'T PRINT", "4:SEND MARKED ORDERS AND PRINT LABEL"), false));
    list.add(new FileManDD.FieldSpec("6", "BLANK LABEL BETWEEN PATIENTS", "blankLabelBetweenPatients", "SET_OF_CODES", "1", "31", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "VERIFYING PHARMACIST ON LABELS", "verifyingPharmacistOnLabels", "SET_OF_CODES", "1", "32", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "CPRS ORDERING INSTITUTION", "cprsOrderingInstitution", "MULTIPLE", "INI1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DEFAULT ERX CLINIC", "defaultErxClinic", "POINTER", "10", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.2", "ERX DEFAULT LOOKBACK DAYS", "erxDefaultLookbackDays", "NUMBER", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "RELATED INSTITUTION", "relatedInstitution", "POINTER", "INI", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "NPI INSTITUTION", "npiInstitution", "POINTER", "INI", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "AUTOMATED DISPENSE", "automatedDispense", "SET_OF_CODES", "DISP", "1", "", List.of("0:Less than V2.4", "2.4:HL7 V.2.4"), false));
    list.add(new FileManDD.FieldSpec("105.1", "FILE RELEASE DATE/TIME", "fileReleaseDateTime", "SET_OF_CODES", "DISP", "2", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("105.2", "ENABLE MASTER FILE UPDATE", "enableMasterFileUpdate", "SET_OF_CODES", "DISP", "3", "", List.of("N:NO", "Y:YES"), false));
    list.add(new FileManDD.FieldSpec("107", "SCRIPTALK DEVICE", "scriptalkDevice", "POINTER", "STALK", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("107.1", "SCRIPTALK AUTO-PRINT SETTINGS", "scriptalkAutoPrintSettings", "SET_OF_CODES", "STALK", "2", "", List.of("A:AUTO PRINT", "M:MANUAL PRINT"), false));
    list.add(new FileManDD.FieldSpec("107.2", "SCRIPTALK PRINTER TYPE", "scriptalkPrinterType", "SET_OF_CODES", "STALK", "3", "", List.of("2:2K LABEL", "10:10K LABEL"), false));
    list.add(new FileManDD.FieldSpec("107.3", "VOID OTHER LABELS", "voidOtherLabels", "SET_OF_CODES", "STALK", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("109", "LABEL/PROFILE MONITOR MAX", "labelProfileMonitorMax", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "FDA MED GUIDE PRINT SERVER URL", "fdaMedGuidePrintServerUrl", "STRING", "FDAS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "FDA MED GUIDE PRINTER", "fdaMedGuidePrinter", "MULTIPLE", "FDA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1000", "NARCOTICS NUMBERED DIFFERENTLY", "narcoticsNumberedDifferently", "SET_OF_CODES", "2", "1", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("1001", "NARCOTIC LOWER BOUND", "narcoticLowerBound", "NUMBER", "3", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002", "NARCOTIC UPPER BOUND", "narcoticUpperBound", "NUMBER", "3", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1002.1", "LAST NARCOTIC NUMBER ISSUED", "lastNarcoticNumberIssued", "NUMBER", "3", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1003", "IB SERVICE/SECTION", "ibServiceSection", "POINTER", "IB", "1", "49", List.of(), true));
    list.add(new FileManDD.FieldSpec("1004", "NARRATIVE FOR COPAY DOCUMENT", "narrativeForCopayDocument", "WORD_PROCESSING", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1005", "NARRATIVE REFILLABLE RX", "narrativeRefillableRx", "WORD_PROCESSING", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1006", "NARRATIVE NON-REFILLABLE RX", "narrativeNonRefillableRx", "WORD_PROCESSING", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1007", "CHARGE LOCATION", "chargeLocation", "POINTER", "PFS", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("1008", "NCPDP NUMBER", "ncpdpNumber", "STRING", "SAND", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2001", "PRESCRIPTION # LOWER BOUND", "prescriptionLowerBound", "NUMBER", "8", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2002", "PRESCRIPTION # UPPER BOUND", "prescriptionUpperBound", "NUMBER", "8", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2003", "LAST PRESCRIPTION # ISSUED", "lastPrescriptionIssued", "NUMBER", "8", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2004", "INACTIVE DATE", "inactiveDate", "DATE_FM", "I", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2005", "LOGICAL LINK", "logicalLink", "POINTER", "8", "4", "870", List.of(), false));
    list.add(new FileManDD.FieldSpec("2006", "DISPENSE DNS NAME", "dispenseDnsName", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2007", "DISPENSE DNS PORT", "dispenseDnsPort", "NUMBER", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2008", "DISPENSING SYSTEM PRINTER", "dispensingSystemPrinter", "MULTIPLE", "P", "0", "", List.of(), false));
  }

  private static void addFields_59_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("2030", "PROCESS AUTO REFILLS FOR INPAT", "processAutoRefillsForInpat", "SET_OF_CODES", "RF", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2035", "PROCESS AUTO REFILLS FOR CNH", "processAutoRefillsForCnh", "SET_OF_CODES", "RF", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("3001", "ONEVA PHARMACY FLAG", "onevaPharmacyFlag", "SET_OF_CODES", "9", "2", "", List.of("1:ON", "0:OFF"), false));
  }

  private static FileManDD.FileSchema buildSchema_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(83);
    addFields_59_0(list);
    addFields_59_1(list);
    return new FileManDD.FileSchema("59", "OUTPATIENT SITE", "^PS(59,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(53) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String abbr,
      Double daysSupply,
      Double refills,
      String renewable,
      String scAAOtherInpatientNva,
      String exemptFromCopayment,
      String exemptFromChampusBilling,
      Double number,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "53",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(" ", ""), "")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (abbr != null && !abbr.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, abbr);
      if (daysSupply != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, String.valueOf(daysSupply));
      if (refills != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(refills));
      if (renewable != null && !renewable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, renewable);
      if (scAAOtherInpatientNva != null && !scAAOtherInpatientNva.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, scAAOtherInpatientNva);
      if (exemptFromCopayment != null && !exemptFromCopayment.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, exemptFromCopayment);
      if (exemptFromChampusBilling != null && !exemptFromChampusBilling.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, exemptFromChampusBilling);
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
      return new State(id, "PSOY", 393, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psoy-393-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psoy-393-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psoy-393-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOY393Entity(EventSourcedEntityContext context) {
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

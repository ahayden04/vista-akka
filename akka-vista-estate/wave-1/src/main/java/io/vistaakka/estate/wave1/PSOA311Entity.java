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
 *   Prefix: PSOA | Name: OUTPATIENT PATCH (PSO*6*22) | ^DIC(9.4) IEN: 311 | Wave: 1
 *   Owned FileMan Files: 1 (1 with live ^DD schemas, 137 total ^DD fields) | Primary File: #52 (^PSRX()
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-psoa-311")
public class PSOA311Entity extends EventSourcedEntity<PSOA311Entity.State, PSOA311Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("52:^PSRX(");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "52";
  public static final int DD_FILES_TYPED = 1;
  public static final int DD_FIELDS_TYPED = 137;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("52", buildSchema_52());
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

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(52) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String rx,
      String patient,
      String patientStatus,
      String provider,
      String clinic,
      String drug,
      Double qty,
      Double daysSupply,
      Double ofRefills,
      String mailWindowPark,
      String issueDate,
      String administeredInClinic,
      String enteredBy,
      Double unitPriceOfDrug,
      Double copies,
      String orderConverted,
      String tradeName,
      String sig,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "52",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "18")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "19"),
          FileManDD.extractPiece(rawNodes.getOrDefault("TN", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("SIG", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (rx != null && !rx.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, rx);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (patientStatus != null && !patientStatus.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patientStatus);
      if (provider != null && !provider.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, provider);
      if (clinic != null && !clinic.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, clinic);
      if (drug != null && !drug.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, drug);
      if (qty != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, String.valueOf(qty));
      if (daysSupply != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, String.valueOf(daysSupply));
      if (ofRefills != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(ofRefills));
      if (mailWindowPark != null && !mailWindowPark.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, mailWindowPark);
      if (issueDate != null && !issueDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, issueDate);
      if (administeredInClinic != null && !administeredInClinic.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, administeredInClinic);
      if (enteredBy != null && !enteredBy.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, enteredBy);
      if (unitPriceOfDrug != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, String.valueOf(unitPriceOfDrug));
      if (copies != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(18, String.valueOf(copies));
      if (orderConverted != null && !orderConverted.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(19, orderConverted);
      if (tradeName != null && !tradeName.isEmpty()) byNode.computeIfAbsent("TN", k -> new LinkedHashMap<>()).put(1, tradeName);
      if (sig != null && !sig.isEmpty()) byNode.computeIfAbsent("SIG", k -> new LinkedHashMap<>()).put(1, sig);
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
      return new State(id, "PSOA", 311, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("psoa-311-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("psoa-311-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("psoa-311-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public PSOA311Entity(EventSourcedEntityContext context) {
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

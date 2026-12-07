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
 *   Prefix: RMPS | Name: RMPS | ^DIC(9.4) IEN: 259 | Wave: 2
 *   Owned FileMan Files: 4 (4 with live ^DD schemas, 122 total ^DD fields) | Primary File: #664 (^RMPR(664,)
 *   Mapped RPCs: 0 | MUMPS Routines: 0
 */
@Component(id = "vista-rmps-259")
public class RMPS259Entity extends EventSourcedEntity<RMPS259Entity.State, RMPS259Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("664:^RMPR(664,", "667:^RMPR(667,", "667.3:^RMPR(667.3,", "669.9:^RMPR(669.9,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "664";
  public static final int DD_FILES_TYPED = 4;
  public static final int DD_FIELDS_TYPED = 122;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("664", buildSchema_664());
    map.put("667", buildSchema_667());
    map.put("667.3", buildSchema_667_3());
    map.put("669.9", buildSchema_669_9());
    return Map.copyOf(map);
  }

  private static void addFields_664_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "OBLIGATION NUMBER", "obligationNumber", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT", "patient", "POINTER", "0", "2", "665", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BILLING ITEM", "billingItem", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CANCELLATION DATE", "cancellationDate", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.1", "CANCELLATION REMARKS", "cancellationRemarks", "STRING", "2", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3.2", "CANCELLED BY", "cancelledBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VENDOR", "vendor", "POINTER", "0", "4", "440", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "C.P.", "cP", "POINTER", "0", "6", "410", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "REFERENCE", "reference", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.1", "IFCAP ORDER", "ifcapOrder", "POINTER", "4", "6", "442", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.5", "PURCHASE CARD REFERENCE", "purchaseCardReference", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CLOSE OUT DATE", "closeOutDate", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "CLOSE-OUT REMARKS", "closeOutRemarks", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "CLOSED BY", "closedBy", "POINTER", "2", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.6", "LAST IFCAP AMEND BY", "lastIfcapAmendBy", "POINTER", "2", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.7", "LAST AMEND TOTAL", "lastAmendTotal", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.8", "LAST AMEND REPRINT OK", "lastAmendReprintOk", "SET_OF_CODES", "2", "10", "", List.of("1:Y"), false));
    list.add(new FileManDD.FieldSpec("10", "INITIATOR", "initiator", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EST. SHIPPING CHARGE", "estShippingCharge", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACT. SHIPPING CHARGE", "actShippingCharge", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SHIPPING ENTRY", "shippingEntry", "POINTER", "0", "12", "660", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PICKUP/DELIVERY REMARKS", "pickupDeliveryRemarks", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "FORM TYPE", "formType", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PSC CATEGORY", "pscCategory", "SET_OF_CODES", "2", "5", "", List.of("W:WHEELCHAIR", "O:BRACE", "B:BLIND AIDS", "A:ART. LIMBS"), false));
    list.add(new FileManDD.FieldSpec("17", "PERCENT DISCOUNT", "percentDiscount", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "STATION NAME", "stationName", "POINTER", "0", "14", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DELIVER TO", "deliverTo", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DATE REQUIRED", "dateRequired", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "DELIVERY TIME", "deliveryTime", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.1", "DELIVER TO ATTENTION", "deliverToAttention", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "WORK ORDER NUMBER", "workOrderNumber", "POINTER", "0", "15", "664.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LAB TECHNICIAN", "labTechnician", "POINTER", "0", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "2529-3", "f24_25293", "POINTER", "0", "17", "664.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "PURCHASE CARD NUMBER", "purchaseCardNumber", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "BANK AUTHORIZATION NUMBER", "bankAuthorizationNumber", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "EST AMOUNT", "estAmount", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CLOSE-OUT AMOUNT", "closeOutAmount", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "NEW PURCHASE CARD NUMBER", "newPurchaseCardNumber", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "AUDIT REPAIR", "auditRepair", "POINTER", "4", "8", "440.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "AUDIT DATE", "auditDate", "DATE_FM", "4", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_664() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(41);
    addFields_664_0(list);
    return new FileManDD.FileSchema("664", "PROSTHETICS 1358", "^RMPR(664,", List.copyOf(list));
  }

  private static void addFields_667_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VEHICLE ID#", "vehicleId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PATIENT NAME", "patientName", "POINTER", "0", "2", "665", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VAF21-4502 DATE", "vaf214502Date", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "ANKYLOSIS OR VOC REHAB", "ankylosisOrVocRehab", "SET_OF_CODES", "0", "9", "", List.of("A:ANKYLOSIS", "V:VOC REHAB"), false));
    list.add(new FileManDD.FieldSpec("2.2", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "2", "2", "", List.of("I:INITIAL ISSUE", "R:REPLACE", "S:SPARE", "X:REPAIR"), true));
    list.add(new FileManDD.FieldSpec("2.3", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "2", "3", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("2.4", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "2", "4", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC"), false));
    list.add(new FileManDD.FieldSpec("3", "DATE PURCHASED", "datePurchased", "DATE_FM", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "YEAR", "year", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "MAKE", "make", "POINTER", "0", "6", "667.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "MODEL", "model", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "EXCEPTION FLAG", "exceptionFlag", "SET_OF_CODES", "2", "1", "", List.of("1:ACTIVE", "0:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("10", "EXCEPTION RULE COMMENTS", "exceptionRuleComments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STATION NAME", "stationName", "POINTER", "0", "10", "4", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_667() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_667_0(list);
    return new FileManDD.FileSchema("667", "VEHICLE OF RECORD", "^RMPR(667,", List.copyOf(list));
  }

  private static void addFields_667_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE PROCESSED", "dateProcessed", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "VEHICLE ID#", "vehicleId", "POINTER", "0", "2", "667", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ITEM", "item", "POINTER", "0", "3", "667.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2.5", "QTY", "qty", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "COST", "cost", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "AMIS CODE", "amisCode", "SET_OF_CODES", "0", "5", "", List.of("21B:A", "21A:V", "R16:R"), true));
    list.add(new FileManDD.FieldSpec("5", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SERIAL NUMBER", "serialNumber", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "AMIS", "amis", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TYPE OF TRANSACTION", "typeOfTransaction", "SET_OF_CODES", "0", "8", "", List.of("I:INITIAL ISSUE", "R:REPLACE", "S:SPARE", "X:REPAIR"), true));
    list.add(new FileManDD.FieldSpec("9", "PATIENT CATEGORY", "patientCategory", "SET_OF_CODES", "0", "9", "", List.of("1:SC/OP", "2:SC/IP", "3:NSC/IP", "4:NSC/OP"), true));
    list.add(new FileManDD.FieldSpec("10", "SPECIAL CATEGORY", "specialCategory", "SET_OF_CODES", "0", "10", "", List.of("1:SPECIAL LEGISLATION", "2:A&A", "3:PHC"), false));
    list.add(new FileManDD.FieldSpec("11", "SOURCE", "source", "SET_OF_CODES", "0", "11", "", List.of("V:VA", "C:COMMERCIAL"), true));
    list.add(new FileManDD.FieldSpec("12", "STATION NAME", "stationName", "POINTER", "2", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USER", "user", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "RETURN DATE", "returnDate", "DATE_FM", "0", "12", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_667_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_667_3_0(list);
    return new FileManDD.FileSchema("667.3", "V.O.R. TRANSACTION", "^RMPR(667.3,", List.copyOf(list));
  }

  private static void addFields_669_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE NAME", "siteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATION", "station", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "IFCAP SITE", "ifcapSite", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "AUTOMATED INVENTORY (GIP)", "automatedInventoryGip", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("3", "PHONE NUMBER", "phoneNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STREET ADD1", "streetAdd1", "STRING", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "CITY", "city", "STRING", "2", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "STATE", "state", "POINTER", "2", "4", "5", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "ZIP CODE", "zipCode", "STRING", "2", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.1", "MANAGER COMMENT", "managerComment", "STRING", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CHIEF SIG BLOCK", "chiefSigBlock", "STRING", "2", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8.1", "PURCHASING AGENT", "purchasingAgent", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "SIGNATURE BLOCK TITLE", "signatureBlockTitle", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "PURCHASING DEVICE", "purchasingDevice", "POINTER", "0", "5", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "COMMON NUMBERING SERIES", "commonNumberingSeries", "POINTER", "4", "2", "442.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "GROUPER COUNTER", "grouperCounter", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DVN IP ADDRESS", "dvnIpAddress", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "DVN FILE DIRECTORY", "dvnFileDirectory", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DVN SFTP USERNAME", "dvnSftpUsername", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ART LIMBS PSC AMOUNT", "artLimbsPscAmount", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "WHEELCHAIR PSC AMOUNT", "wheelchairPscAmount", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "BRACES PSC AMOUNT", "bracesPscAmount", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "BLIND AIDS PSC AMOUNT", "blindAidsPscAmount", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "*SUSPENSE PURGE", "suspensePurge", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "*CLOSE-OUT PURCHASING PURGE", "closeOutPurchasingPurge", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "*CANCELLATION PURCHASING PURGE", "cancellationPurchasingPurge", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "PROSTHETICS CLINIC", "prostheticsClinic", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ORTHOTIC LAB DEVICE", "orthoticLabDevice", "POINTER", "DEV", "2", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "RESTORATION CLINIC DEVICE", "restorationClinicDevice", "POINTER", "DEV", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "SHOE LAST CLINIC DEVICE", "shoeLastClinicDevice", "POINTER", "DEV", "4", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "WHEELCHAIR REPAIR SHOP DEVICE", "wheelchairRepairShopDevice", "POINTER", "DEV", "5", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LAB", "lab", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("32", "ORTHOTICS LAB ACTIVATED?", "orthoticsLabActivated", "SET_OF_CODES", "0", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("33", "RESTORATION LAB ACTIVATED?", "restorationLabActivated", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("34", "ROUTING NUMBER", "routingNumber", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "INVENTORY DEVICE", "inventoryDevice", "POINTER", "INV", "1", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "NOTIFICATION DATE", "notificationDate", "DATE_FM", "INV", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "HQ MAIL ADDRESS", "hqMailAddress", "STRING", "INV", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "HQ REPORT DATE", "hqReportDate", "DATE_FM", "INV", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "VISN", "visn", "NUMBER", "INV", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "PCE START DATE", "pceStartDate", "DATE_FM", "PCE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "PCE END DATE", "pceEndDate", "DATE_FM", "PCE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "PCE HOSPITAL LOCATION", "pceHospitalLocation", "POINTER", "PCE", "3", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "HOME OXYGEN PRESCRIPTION", "homeOxygenPrescription", "MULTIPLE", "RMPORXN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "HOME OXYGEN FUND CONTROL POINT", "homeOxygenFundControlPoint", "MULTIPLE", "RMPOFCP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "HOME OXYGEN VENDOR", "homeOxygenVendor", "MULTIPLE", "RMPOVDR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "HOME OXYGEN LETTER", "homeOxygenLetter", "MULTIPLE", "RMPOLET", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "HO LETTER 1 LIST", "hoLetter1List", "MULTIPLE", "RMPOXBAT1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "HO LETTER 2 LIST", "hoLetter2List", "MULTIPLE", "RMPOXBAT2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "HO LETTER 3 LIST", "hoLetter3List", "MULTIPLE", "RMPOXBAT3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_669_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(50);
    addFields_669_9_0(list);
    return new FileManDD.FileSchema("669.9", "PROSTHETICS SITE PARAMETERS", "^RMPR(669.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(664) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String date,
      String patient,
      String obligationNumber,
      String vendor,
      String cancellationDate,
      String cP,
      String reference,
      String closeOutDate,
      String initiator,
      Double estShippingCharge,
      Double actShippingCharge,
      String shippingEntry,
      String pickupDeliveryRemarks,
      String stationName,
      String workOrderNumber,
      String labTechnician,
      String f24_25293,
      String cancellationRemarks,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "664",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "12"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "13"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "14"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "15"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "16"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "17"),
          FileManDD.extractPiece(rawNodes.getOrDefault("2", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (date != null && !date.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, date);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, patient);
      if (obligationNumber != null && !obligationNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, obligationNumber);
      if (vendor != null && !vendor.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, vendor);
      if (cancellationDate != null && !cancellationDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, cancellationDate);
      if (cP != null && !cP.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, cP);
      if (reference != null && !reference.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, reference);
      if (closeOutDate != null && !closeOutDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, closeOutDate);
      if (initiator != null && !initiator.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, initiator);
      if (estShippingCharge != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(estShippingCharge));
      if (actShippingCharge != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, String.valueOf(actShippingCharge));
      if (shippingEntry != null && !shippingEntry.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, shippingEntry);
      if (pickupDeliveryRemarks != null && !pickupDeliveryRemarks.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, pickupDeliveryRemarks);
      if (stationName != null && !stationName.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, stationName);
      if (workOrderNumber != null && !workOrderNumber.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, workOrderNumber);
      if (labTechnician != null && !labTechnician.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, labTechnician);
      if (f24_25293 != null && !f24_25293.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, f24_25293);
      if (cancellationRemarks != null && !cancellationRemarks.isEmpty()) byNode.computeIfAbsent("2", k -> new LinkedHashMap<>()).put(1, cancellationRemarks);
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
      return new State(id, "RMPS", 259, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rmps-259-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rmps-259-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rmps-259-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RMPS259Entity(EventSourcedEntityContext context) {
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

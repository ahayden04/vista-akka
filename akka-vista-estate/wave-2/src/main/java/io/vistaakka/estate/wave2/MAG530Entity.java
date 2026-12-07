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
 *   Prefix: MAG | Name: IMAGING | ^DIC(9.4) IEN: 530 | Wave: 2
 *   Owned FileMan Files: 165 (165 with live ^DD schemas, 1786 total ^DD fields) | Primary File: #2006.95 (^MAG(2006.95,)
 *   Mapped RPCs: 538 | MUMPS Routines: 580
 */
@Component(id = "vista-mag-530")
public class MAG530Entity extends EventSourcedEntity<MAG530Entity.State, MAG530Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("2005:^MAG(2005,", "2005.001:^MAG(2005.001,", "2005.002:^MAG(2005.002,", "2005.003:^MAG(2005.003,", "2005.02:^MAG(2005.02,", "2005.021:^MAG(2005.021,", "2005.03:^MAG(2005.03,", "2005.1:^MAG(2005.1,", "2005.2:^MAG(2005.2,", "2005.4:^MAG(2005.4,", "2005.41:^MAG(2005.41,", "2005.42:^MAG(2005.42,", "2005.43:^MAG(2005.43,", "2005.6:^MAGV(2005.6,", "2005.61:^MAGV(2005.61,", "2005.62:^MAGV(2005.62,");
  public static final List<String> MAPPED_RPCS = List.of("MAGGLKP", "MAGGADDIMAGE", "MAGOLU", "MAGPUT", "MAG CONSULT MSG CREATE", "MAGGLISTPROC", "MAGGPATPROC", "MAGGHSLIST", "MAGGHS", "MAGOGLU", "MAGGRPT", "MAGGPROCIMAGE", "MAG OLU CONSULT", "MAG ABSJB", "MAGGRADLIST", "MAGGRADPTR");
  public static final String PRIMARY_FILE_NUM = "2006.95";
  public static final int DD_FILES_TYPED = 165;
  public static final int DD_FIELDS_TYPED = 1786;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("2005", buildSchema_2005());
    map.put("2005.001", buildSchema_2005_001());
    map.put("2005.002", buildSchema_2005_002());
    map.put("2005.003", buildSchema_2005_003());
    map.put("2005.02", buildSchema_2005_02());
    map.put("2005.021", buildSchema_2005_021());
    map.put("2005.03", buildSchema_2005_03());
    map.put("2005.1", buildSchema_2005_1());
    map.put("2005.2", buildSchema_2005_2());
    map.put("2005.4", buildSchema_2005_4());
    map.put("2005.41", buildSchema_2005_41());
    map.put("2005.42", buildSchema_2005_42());
    map.put("2005.43", buildSchema_2005_43());
    map.put("2005.6", buildSchema_2005_6());
    map.put("2005.61", buildSchema_2005_61());
    map.put("2005.62", buildSchema_2005_62());
    map.put("2005.63", buildSchema_2005_63());
    map.put("2005.632", buildSchema_2005_632());
    map.put("2005.633", buildSchema_2005_633());
    map.put("2005.6361", buildSchema_2005_6361());
    map.put("2005.6362", buildSchema_2005_6362());
    map.put("2005.6366", buildSchema_2005_6366());
    map.put("2005.64", buildSchema_2005_64());
    map.put("2005.65", buildSchema_2005_65());
    map.put("2005.66", buildSchema_2005_66());
    map.put("2005.67", buildSchema_2005_67());
    map.put("2005.71", buildSchema_2005_71());
    map.put("2005.8", buildSchema_2005_8());
    map.put("2005.81", buildSchema_2005_81());
    map.put("2005.82", buildSchema_2005_82());
    map.put("2005.83", buildSchema_2005_83());
    map.put("2005.84", buildSchema_2005_84());
    map.put("2005.85", buildSchema_2005_85());
    map.put("2005.86", buildSchema_2005_86());
    map.put("2005.87", buildSchema_2005_87());
    map.put("2005.872", buildSchema_2005_872());
    map.put("2005.88", buildSchema_2005_88());
    map.put("2005.99", buildSchema_2005_99());
    map.put("2006.03", buildSchema_2006_03());
    map.put("2006.031", buildSchema_2006_031());
    map.put("2006.033", buildSchema_2006_033());
    map.put("2006.034", buildSchema_2006_034());
    map.put("2006.035", buildSchema_2006_035());
    map.put("2006.036", buildSchema_2006_036());
    map.put("2006.04", buildSchema_2006_04());
    map.put("2006.041", buildSchema_2006_041());
    map.put("2006.1", buildSchema_2006_1());
    map.put("2006.13", buildSchema_2006_13());
    map.put("2006.15", buildSchema_2006_15());
    map.put("2006.17", buildSchema_2006_17());
    map.put("2006.171", buildSchema_2006_171());
    map.put("2006.172", buildSchema_2006_172());
    map.put("2006.18", buildSchema_2006_18());
    map.put("2006.19", buildSchema_2006_19());
    map.put("2006.5", buildSchema_2006_5());
    map.put("2006.51", buildSchema_2006_51());
    map.put("2006.511", buildSchema_2006_511());
    map.put("2006.52", buildSchema_2006_52());
    map.put("2006.53", buildSchema_2006_53());
    map.put("2006.531", buildSchema_2006_531());
    map.put("2006.532", buildSchema_2006_532());
    map.put("2006.539", buildSchema_2006_539());
    map.put("2006.54", buildSchema_2006_54());
    map.put("2006.541", buildSchema_2006_541());
    map.put("2006.542", buildSchema_2006_542());
    map.put("2006.543", buildSchema_2006_543());
    map.put("2006.55", buildSchema_2006_55());
    map.put("2006.56", buildSchema_2006_56());
    map.put("2006.563", buildSchema_2006_563());
    map.put("2006.564", buildSchema_2006_564());
    map.put("2006.5641", buildSchema_2006_5641());
    map.put("2006.565", buildSchema_2006_565());
    map.put("2006.57", buildSchema_2006_57());
    map.put("2006.571", buildSchema_2006_571());
    map.put("2006.5711", buildSchema_2006_5711());
    map.put("2006.5712", buildSchema_2006_5712());
    map.put("2006.5713", buildSchema_2006_5713());
    map.put("2006.5714", buildSchema_2006_5714());
    map.put("2006.5715", buildSchema_2006_5715());
    map.put("2006.5719", buildSchema_2006_5719());
    map.put("2006.572", buildSchema_2006_572());
    map.put("2006.573", buildSchema_2006_573());
    map.put("2006.5732", buildSchema_2006_5732());
    map.put("2006.5733", buildSchema_2006_5733());
    map.put("2006.574", buildSchema_2006_574());
    map.put("2006.575", buildSchema_2006_575());
    map.put("2006.5751", buildSchema_2006_5751());
    map.put("2006.5752", buildSchema_2006_5752());
    map.put("2006.5757", buildSchema_2006_5757());
    map.put("2006.5758", buildSchema_2006_5758());
    map.put("2006.5759", buildSchema_2006_5759());
    map.put("2006.5761", buildSchema_2006_5761());
    map.put("2006.5762", buildSchema_2006_5762());
    map.put("2006.5763", buildSchema_2006_5763());
    map.put("2006.5764", buildSchema_2006_5764());
    map.put("2006.577", buildSchema_2006_577());
    map.put("2006.58", buildSchema_2006_58());
    map.put("2006.581", buildSchema_2006_581());
    map.put("2006.582", buildSchema_2006_582());
    map.put("2006.5821", buildSchema_2006_5821());
    map.put("2006.583", buildSchema_2006_583());
    map.put("2006.5831", buildSchema_2006_5831());
    map.put("2006.5838", buildSchema_2006_5838());
    map.put("2006.5839", buildSchema_2006_5839());
    map.put("2006.584", buildSchema_2006_584());
    map.put("2006.5841", buildSchema_2006_5841());
    map.put("2006.5842", buildSchema_2006_5842());
    map.put("2006.5843", buildSchema_2006_5843());
    map.put("2006.5849", buildSchema_2006_5849());
    map.put("2006.585", buildSchema_2006_585());
    map.put("2006.586", buildSchema_2006_586());
    map.put("2006.587", buildSchema_2006_587());
    map.put("2006.588", buildSchema_2006_588());
    map.put("2006.59", buildSchema_2006_59());
    map.put("2006.5906", buildSchema_2006_5906());
    map.put("2006.596", buildSchema_2006_596());
    map.put("2006.598", buildSchema_2006_598());
    map.put("2006.599", buildSchema_2006_599());
    map.put("2006.59935", buildSchema_2006_59935());
    map.put("2006.621", buildSchema_2006_621());
    map.put("2006.623", buildSchema_2006_623());
    map.put("2006.63", buildSchema_2006_63());
    map.put("2006.631", buildSchema_2006_631());
    map.put("2006.634", buildSchema_2006_634());
    map.put("2006.65", buildSchema_2006_65());
    map.put("2006.67", buildSchema_2006_67());
    map.put("2006.671", buildSchema_2006_671());
    map.put("2006.672", buildSchema_2006_672());
    map.put("2006.68", buildSchema_2006_68());
    map.put("2006.69", buildSchema_2006_69());
    map.put("2006.8", buildSchema_2006_8());
    map.put("2006.81", buildSchema_2006_81());
    map.put("2006.82", buildSchema_2006_82());
    map.put("2006.83", buildSchema_2006_83());
    map.put("2006.911", buildSchema_2006_911());
    map.put("2006.912", buildSchema_2006_912());
    map.put("2006.913", buildSchema_2006_913());
    map.put("2006.914", buildSchema_2006_914());
    map.put("2006.915", buildSchema_2006_915());
    map.put("2006.916", buildSchema_2006_916());
    map.put("2006.917", buildSchema_2006_917());
    map.put("2006.918", buildSchema_2006_918());
    map.put("2006.9191", buildSchema_2006_9191());
    map.put("2006.9192", buildSchema_2006_9192());
    map.put("2006.9193", buildSchema_2006_9193());
    map.put("2006.921", buildSchema_2006_921());
    map.put("2006.922", buildSchema_2006_922());
    map.put("2006.923", buildSchema_2006_923());
    map.put("2006.924", buildSchema_2006_924());
    map.put("2006.925", buildSchema_2006_925());
    map.put("2006.926", buildSchema_2006_926());
    map.put("2006.927", buildSchema_2006_927());
    map.put("2006.928", buildSchema_2006_928());
    map.put("2006.93", buildSchema_2006_93());
    map.put("2006.931", buildSchema_2006_931());
    map.put("2006.941", buildSchema_2006_941());
    map.put("2006.9412", buildSchema_2006_9412());
    map.put("2006.9413", buildSchema_2006_9413());
    map.put("2006.9414", buildSchema_2006_9414());
    map.put("2006.9421", buildSchema_2006_9421());
    map.put("2006.9422", buildSchema_2006_9422());
    map.put("2006.9423", buildSchema_2006_9423());
    map.put("2006.95", buildSchema_2006_95());
    map.put("2006.96", buildSchema_2006_96());
    map.put("2006.961", buildSchema_2006_961());
    return Map.copyOf(map);
  }

  private static void addFields_2005_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "OBJECT NAME", "objectName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ACQUISITION SITE", "acquisitionSite", "POINTER", "100", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EXPORT LOCATION", "exportLocation", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FILEREF", "fileref", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISK & VOLUME, MAGNETIC", "diskVolumeMagnetic", "POINTER", "0", "3", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "DISK & VOLUME, ABSTRACT", "diskVolumeAbstract", "POINTER", "0", "4", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DISK & VOLUME, WORM", "diskVolumeWorm", "POINTER", "0", "5", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OBJECT TYPE", "objectType", "POINTER", "0", "6", "2005.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OBJECT GROUP", "objectGroup", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT", "patient", "POINTER", "0", "7", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROCEDURE", "procedure", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME IMAGE SAVED", "dateTimeImageSaved", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGE SAVE BY", "imageSaveBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "CAPTURE APPLICATION", "captureApplication", "SET_OF_CODES", "2", "12", "", List.of("C:Capture Workstation", "D:DICOM Gateway", "I:Import API"), false));
    list.add(new FileManDD.FieldSpec("9", "SUMMARY OBJECT", "summaryObject", "SET_OF_CODES", "2", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "SHORT DESCRIPTION", "shortDescription", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LAST ACCESS DATE", "lastAccessDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "IQ", "iq", "SET_OF_CODES", "0", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.5", "DUPE", "dupe", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "GROUP PARENT", "groupParent", "POINTER", "0", "10", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROCEDURE/EXAM DATE/TIME", "procedureExamDateTime", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PARENT DATA FILE#", "parentDataFile", "POINTER", "2", "6", "2005.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "PARENT GLOBAL ROOT D0", "parentGlobalRootD0", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PARENT DATA FILE IMAGE POINTER", "parentDataFileImagePointer", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXPORT REQUEST STATUS", "exportRequestStatus", "SET_OF_CODES", "2", "9", "", List.of("1:EXPORT REQUESTED", "0:EXPORTED"), false));
    list.add(new FileManDD.FieldSpec("30", "DELETED BY", "deletedBy", "POINTER", "30", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "DELETED DATE", "deletedDate", "DATE_FM", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "DELETED REASON", "deletedReason", "STRING", "30", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PACKAGE INDEX", "packageIndex", "SET_OF_CODES", "40", "1", "", List.of("RAD:RAD", "LAB:LAB", "MED:MED", "NOTE:NOTE", "CP:CP", "SUR:SUR", "PHOTOID:PHOTOID", "NONE:NONE", "CONS:CONS"), false));
    list.add(new FileManDD.FieldSpec("41", "CLASS INDEX", "classIndex", "POINTER", "40", "2", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TYPE INDEX", "typeIndex", "POINTER", "40", "3", "2005.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROC/EVENT INDEX", "procEventIndex", "POINTER", "40", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SPEC/SUBSPEC INDEX", "specSubspecIndex", "POINTER", "40", "5", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "40", "6", "", List.of("V:VA", "N:NON-VA", "D:DOD", "F:FEE", "I:IHS"), false));
    list.add(new FileManDD.FieldSpec("50", "PATH ACCESSION NUMBER", "pathAccessionNumber", "STRING", "PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SPECIMEN DESCRIPTION", "specimenDescription", "STRING", "PATH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "SPECIMEN#", "specimen", "NUMBER", "PATH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "STAIN", "stain", "STRING", "PATH", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MICROSCOPIC OBJECTIVE", "microscopicObjective", "STRING", "PATH", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PACS UID", "pacsUid", "STRING", "PACS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "RADIOLOGY REPORT", "radiologyReport", "POINTER", "PACS", "2", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PACS PROCEDURE", "pacsProcedure", "POINTER", "PACS", "3", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PARENT GLOBAL ROOT D1", "parentGlobalRootD1", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "PARENT ASSOCIATION DATE", "parentAssociationDate", "DATE_FM", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "AUDIT", "audit", "MULTIPLE", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTIVE CATEGORY", "descriptiveCategory", "POINTER", "100", "1", "2005.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CLINIC", "clinic", "POINTER", "100", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "BIG MAGNETIC PATH", "bigMagneticPath", "POINTER", "FBIG", "1", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "BIG JUKEBOX PATH", "bigJukeboxPath", "POINTER", "FBIG", "2", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "BIG FILE EXTENSION", "bigFileExtension", "STRING", "FBIG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "ROUTING TIMESTAMP", "routingTimestamp", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "ACQUISITION DEVICE", "acquisitionDevice", "POINTER", "100", "4", "2006.04", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "TRACKING ID", "trackingId", "STRING", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CREATE METHOD", "createMethod", "STRING", "METHOD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "DOCUMENT DATE", "documentDate", "DATE_FM", "100", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ROUTING LOG", "routingLog", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "CONTROLLED IMAGE", "controlledImage", "SET_OF_CODES", "100", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("112.1", "CONTROLLED DATE", "controlledDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112.2", "CONTROLLED BY", "controlledBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "STATUS", "status", "SET_OF_CODES", "100", "8", "", List.of("1:Viewable", "2:QA Reviewed", "10:In Progress", "11:Needs Review", "12:Deleted", "13:Image Never Existed"), true));
    list.add(new FileManDD.FieldSpec("113.1", "STATUS DATE", "statusDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.2", "STATUS BY", "statusBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.3", "STATUS REASON", "statusReason", "POINTER", "100", "9", "2005.88", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "100", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.1", "LINKED IMAGE", "linkedImage", "POINTER", "100", "11", "2005.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.2", "LINKED TYPE", "linkedType", "SET_OF_CODES", "100", "12", "", List.of("1:RESCINDED"), false));
    list.add(new FileManDD.FieldSpec("115.3", "LINKED DATE", "linkedDate", "DATE_FM", "100", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "PRESENTATION STATE", "presentationState", "MULTIPLE", "210", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "DICOM SOP CLASS", "dicomSopClass", "POINTER", "SOP", "1", "2006.532", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "NEW SOP INSTANCE UID", "newSopInstanceUid", "STRING", "SOP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "SERIES UID", "seriesUid", "STRING", "SERIESUID", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(73);
    addFields_2005_0(list);
    return new FileManDD.FileSchema("2005", "IMAGE", "^MAG(2005,", List.copyOf(list));
  }

  private static void addFields_2005_001_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PARENT GLOBAL ROOT D0", "parentGlobalRootD0", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PARENT DATA FILE#", "parentDataFile", "POINTER", "0", "2", "2005.03", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PARENT GLOBAL ROOT D1", "parentGlobalRootD1", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INTERPRETATION IMAGES", "interpretationImages", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_001() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2005_001_0(list);
    return new FileManDD.FileSchema("2005.001", "IMAGING STUDY", "^MAG(2005.001,", List.copyOf(list));
  }

  private static void addFields_2005_002_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMAGE", "image", "POINTER", "0", "1", "2005", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ANNOTATION GROUP", "annotationGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_002() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_002_0(list);
    return new FileManDD.FileSchema("2005.002", "IMAGING ANNOTATION", "^MAG(2005.002,", List.copyOf(list));
  }

  private static void addFields_2005_003_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STUDY", "study", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ANNOTATION GROUP", "annotationGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_003() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_003_0(list);
    return new FileManDD.FileSchema("2005.003", "IMAGING STUDY ANNOTATION", "^MAG(2005.003,", List.copyOf(list));
  }

  private static void addFields_2005_02_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABSTRACT REQUIRED", "abstractRequired", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "ACTIONS", "actions", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EDIT TEMPLATE", "editTemplate", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PARENT", "parent", "POINTER", "2", "2", "2005.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CHILD CLASS", "childClass", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT EXTENSION", "defaultExtension", "STRING", "4", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_02() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_02_0(list);
    return new FileManDD.FileSchema("2005.02", "OBJECT TYPE", "^MAG(2005.02,", List.copyOf(list));
  }

  private static void addFields_2005_021_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "VIEWER", "viewer", "SET_OF_CODES", "0", "3", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("3", "Bitmap for Abstract", "bitmapForAbstract", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "Abstract Created", "abstractCreated", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), true));
    list.add(new FileManDD.FieldSpec("5", "DEFAULT OBJECT TYPE", "defaultObjectType", "POINTER", "0", "6", "2005.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FORMAT IS SUPPORTED", "formatIsSupported", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), true));
  }

  private static FileManDD.FileSchema buildSchema_2005_021() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_021_0(list);
    return new FileManDD.FileSchema("2005.021", "IMAGE FILE TYPES", "^MAG(2005.021,", List.copyOf(list));
  }

  private static void addFields_2005_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "FILE/SUBFILE NUMBER", "fileSubfileNumber", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "FILE/SUBFILE NAME", "fileSubfileName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "GLOBAL ROOT TYPE", "globalRootType", "SET_OF_CODES", "0", "3", "", List.of("1:ROOT1", "2:ROOT2", "3:ROOT3"), false));
    list.add(new FileManDD.FieldSpec(".04", "FILE POINTER", "filePointer", "POINTER", "0", "4", "1", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PACKAGE INDEX", "packageIndex", "SET_OF_CODES", "2", "1", "", List.of("RAD:RAD", "LAB:LAB", "MED:MED", "NOTE:NOTE", "CP:CP", "SUR:SUR", "CONS:CONS", "PHOTOID:PHOTOID", "NONE:NONE"), false));
    list.add(new FileManDD.FieldSpec("41", "CLASS INDEX", "classIndex", "POINTER", "2", "2", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TYPE INDEX", "typeIndex", "POINTER", "2", "3", "2005.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROC/EVENT INDEX", "procEventIndex", "POINTER", "2", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SPEC/SUBSPEC INDEX", "specSubspecIndex", "POINTER", "2", "5", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "2", "6", "", List.of("V:VA", "N:NON-VA"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_2005_03_0(list);
    return new FileManDD.FileSchema("2005.03", "PARENT DATA FILE", "^MAG(2005.03,", List.copyOf(list));
  }

  private static void addFields_2005_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "OBJECT NAME", "objectName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ACQUISITION SITE", "acquisitionSite", "POINTER", "100", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "EXPORT LOCATION", "exportLocation", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FILEREF", "fileref", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DISK & VOL,MAGNETIC", "diskVolMagnetic", "POINTER", "0", "3", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.1", "DISK & VOLUME. - ABSTRACT", "diskVolumeAbstract", "POINTER", "0", "4", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "DISK & VOL.: WORM", "diskVolWorm", "POINTER", "0", "5", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "OBJECT TYPE", "objectType", "POINTER", "0", "6", "2005.02", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OBJECT GROUP", "objectGroup", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT", "patient", "POINTER", "0", "7", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PROCEDURE", "procedure", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE/TIME IMAGE SAVED", "dateTimeImageSaved", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGE SAVE BY", "imageSaveBy", "POINTER", "2", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "CAPTURE APPLICATION", "captureApplication", "SET_OF_CODES", "2", "12", "", List.of("C:Capture Workstation", "D:DICOM Gateway", "I:Import API"), false));
    list.add(new FileManDD.FieldSpec("9", "SUMMARY OBJECT", "summaryObject", "SET_OF_CODES", "2", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "SHORT DESCRIPTION", "shortDescription", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "LONG DESCRIPTION", "longDescription", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LAST ACCESS DATE", "lastAccessDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "IQ", "iq", "SET_OF_CODES", "0", "11", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("13.5", "DUPE", "dupe", "SET_OF_CODES", "0", "12", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "GROUP PARENT", "groupParent", "POINTER", "0", "10", "2005.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "PROCEDURE/EXAM DATE/TIME", "procedureExamDateTime", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PARENT DATA FILE#", "parentDataFile", "POINTER", "2", "6", "2005.03", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "PARENT GLOBAL ROOT D0", "parentGlobalRootD0", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "PARENT DATA FILE IMAGE POINTER", "parentDataFileImagePointer", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXPORT REQUEST STATUS", "exportRequestStatus", "SET_OF_CODES", "2", "9", "", List.of("1:EXPORT REQUESTED", "0:EXPORTED"), false));
    list.add(new FileManDD.FieldSpec("30", "DELETED BY", "deletedBy", "POINTER", "30", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.1", "DELETED DATE", "deletedDate", "DATE_FM", "30", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30.2", "DELETED REASON", "deletedReason", "STRING", "30", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PACKAGE INDEX", "packageIndex", "SET_OF_CODES", "40", "1", "", List.of("RAD:RAD", "LAB:LAB", "MED:MED", "NOTE:NOTE", "CP:CP", "SUR:SUR", "PHOTOID:PHOTOID", "NONE:NONE", "CONS:CONS"), false));
    list.add(new FileManDD.FieldSpec("41", "CLASS INDEX", "classIndex", "POINTER", "40", "2", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TYPE INDEX", "typeIndex", "POINTER", "40", "3", "2005.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROC/EVENT INDEX", "procEventIndex", "POINTER", "40", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SPEC/SUBSPEC INDEX", "specSubspecIndex", "POINTER", "40", "5", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "40", "6", "", List.of("V:VA", "N:NON-VA", "D:DOD", "F:FEE", "I:IHS"), false));
    list.add(new FileManDD.FieldSpec("50", "PATH ACCESSION NUMBER", "pathAccessionNumber", "STRING", "PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "SPECIMEN DESCRIPTION", "specimenDescription", "STRING", "PATH", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "SPECIMEN#", "specimen", "NUMBER", "PATH", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "STAIN", "stain", "STRING", "PATH", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "MICROSCOPIC OBJECTIVE", "microscopicObjective", "STRING", "PATH", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "PACS UID", "pacsUid", "STRING", "PACS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "RADIOLOGY REPORT", "radiologyReport", "POINTER", "PACS", "2", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PACS PROCEDURE", "pacsProcedure", "POINTER", "PACS", "3", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "PARENT GLOBAL ROOT D1", "parentGlobalRootD1", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "AUDIT", "audit", "MULTIPLE", "99", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DESCRIPTIVE CATEGORY", "descriptiveCategory", "POINTER", "100", "1", "2005.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CLINIC", "clinic", "POINTER", "100", "2", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "BIG MAGNETIC PATH", "bigMagneticPath", "POINTER", "FBIG", "1", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "BIG JUKEBOX PATH", "bigJukeboxPath", "POINTER", "FBIG", "2", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "BIG FILE EXTENSION", "bigFileExtension", "STRING", "FBIG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("106", "ROUTING TIMESTAMP", "routingTimestamp", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "ACQUISITION DEVICE", "acquisitionDevice", "POINTER", "100", "4", "2006.04", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "TRACKING ID", "trackingId", "STRING", "100", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "CREATE METHOD", "createMethod", "STRING", "METHOD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("110", "DOCUMENT DATE", "documentDate", "DATE_FM", "100", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("111", "ROUTING LOG", "routingLog", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "CONTROLLED IMAGE", "controlledImage", "SET_OF_CODES", "100", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("112.1", "CONTROLLED DATE", "controlledDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112.2", "CONTROLLED BY", "controlledBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "STATUS", "status", "SET_OF_CODES", "100", "8", "", List.of("12:Deleted", "13:Image Never Existed"), false));
    list.add(new FileManDD.FieldSpec("113.1", "STATUS DATE", "statusDate", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.2", "STATUS BY", "statusBy", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113.3", "STATUS REASON", "statusReason", "POINTER", "100", "9", "2005.88", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "NUMBER OF PAGES", "numberOfPages", "NUMBER", "100", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.1", "LINKED IMAGE", "linkedImage", "POINTER", "100", "11", "2005.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("115.2", "LINKED TYPE", "linkedType", "SET_OF_CODES", "100", "12", "", List.of("1:RESCINDED"), false));
    list.add(new FileManDD.FieldSpec("115.3", "LINKED DATE", "linkedDate", "DATE_FM", "100", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "DICOM SOP CLASS", "dicomSopClass", "POINTER", "SOP", "1", "2006.532", List.of(), false));
    list.add(new FileManDD.FieldSpec("252", "NEW SOP INSTANCE UID", "newSopInstanceUid", "STRING", "SOP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "SERIES UID", "seriesUid", "STRING", "SERIESUID", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(71);
    addFields_2005_1_0(list);
    return new FileManDD.FileSchema("2005.1", "IMAGE AUDIT", "^MAG(2005.1,", List.copyOf(list));
  }

  private static void addFields_2005_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NETWORK LOCATION", "networkLocation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "0", "10", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PHYSICAL REFERENCE", "physicalReference", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TOTAL SPACE", "totalSpace", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPACE USED", "spaceUsed", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "FREE SPACE", "freeSpace", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "OPERATIONAL STATUS", "operationalStatus", "SET_OF_CODES", "0", "6", "", List.of("0:Off-Line", "1:On-Line"), true));
    list.add(new FileManDD.FieldSpec("5.5", "READ ONLY", "readOnly", "SET_OF_CODES", "1", "6", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "STORAGE TYPE", "storageType", "SET_OF_CODES", "0", "7", "", List.of("MAG:MAGNETIC", "WORM-DG:WORM-DG", "WORM-PDT:WORM-PDT", "RW:READ/WRITE", "WORM-OTG:WORM-OTG", "EKG:MUSE-EKG", "GCC:EXPORT", "DGM:DIAGRAM", "URL:URL", "RTR:ROUTER", "GRP:RAID-GROUP"), true));
    list.add(new FileManDD.FieldSpec("7", "HASH SUBDIRECTORY", "hashSubdirectory", "SET_OF_CODES", "0", "8", "", List.of("Y:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "ABSTRACT", "abstractVal", "SET_OF_CODES", "1", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("9", "FULL", "full", "SET_OF_CODES", "1", "2", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("10", "BIG", "big", "SET_OF_CODES", "1", "3", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("11", "TEXT", "text", "SET_OF_CODES", "1", "4", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("12", "DICOM", "dicom", "SET_OF_CODES", "1", "5", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("14", "COMPRESSION", "compression", "SET_OF_CODES", "1", "7", "", List.of("NONE:None", "J2K:JPEG-2000"), false));
    list.add(new FileManDD.FieldSpec("15", "USER NAME", "userName", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PASSWORD", "password", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "MAINTAINCONNECTION", "maintainconnection", "SET_OF_CODES", "2", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("18", "MAX # RETRY ON CONNECT", "maxRetryOnConnect", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "MAX # RETRY ON TRANSMIT", "maxRetryOnTransmit", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SYNTAX", "syntax", "SET_OF_CODES", "4", "1", "", List.of("UNC:UNC"), false));
    list.add(new FileManDD.FieldSpec("21", "SUBDIRECTORY", "subdirectory", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "EMAIL", "email", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "RETENTION PERIOD", "retentionPeriod", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "LAST PURGE DATE", "lastPurgeDate", "DATE_FM", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SITE", "site", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "ROUTER", "router", "SET_OF_CODES", "0", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("27", "TIME OFFLINE", "timeOffline", "DATE_FM", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MUSE SITE #", "museSite", "NUMBER", "6", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "MUSE VERSION #", "museVersion", "POINTER", "6", "2", "2006.17", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SHARE GROUP", "shareGroup", "MULTIPLE", "7", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "GROUP MEMBER", "groupMember", "POINTER", "1", "8", "2005.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_2005_2_0(list);
    return new FileManDD.FileSchema("2005.2", "NETWORK LOCATION", "^MAG(2005.2,", List.copyOf(list));
  }

  private static void addFields_2005_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MNEMONIC", "mnemonic", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_4_0(list);
    return new FileManDD.FileSchema("2005.4", "IMAGE HISTOLOGICAL STAIN", "^MAG(2005.4,", List.copyOf(list));
  }

  private static void addFields_2005_41_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "POWER", "power", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2005_41() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2005_41_0(list);
    return new FileManDD.FileSchema("2005.41", "MICROSCOPIC OBJECTIVE", "^MAG(2005.41,", List.copyOf(list));
  }

  private static void addFields_2005_42_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "PRIORITY", "priority", "SET_OF_CODES", "0", "2", "", List.of("0:ROUTINE", "1:HIGH", "2:STAT"), false));
    list.add(new FileManDD.FieldSpec(".03", "SLIDES AVAILABLE", "slidesAvailable", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".04", "METHOD", "method", "SET_OF_CODES", "0", "10", "", List.of("0:TRADITIONAL", "1:ROBOTICS", "2:WSI"), false));
    list.add(new FileManDD.FieldSpec(".05", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("U:Unread", "R:Read (verified)", "C:Cancelled"), true));
    list.add(new FileManDD.FieldSpec(".06", "START", "start", "DATE_FM", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".07", "LAST ACTIVITY", "lastActivity", "DATE_FM", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".08", "NUMBER OF IMAGES", "numberOfImages", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "FIRST LOCK", "firstLock", "SET_OF_CODES", "0", "4", "", List.of("0:UNLOCKED", "1:LOCKED"), false));
    list.add(new FileManDD.FieldSpec("1.1", "FIRST LOCK DATE/TIME", "firstLockDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.2", "FIRST LOCK USER", "firstLockUser", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SECOND LOCK", "secondLock", "SET_OF_CODES", "0", "7", "", List.of("0:UNLOCKED", "1:LOCKED"), false));
    list.add(new FileManDD.FieldSpec("2.1", "SECOND LOCK DATE/TIME", "secondLockDateTime", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.2", "SECOND LOCK USER", "secondLockUser", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NOTE", "note", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_42() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(15);
    addFields_2005_42_0(list);
    return new FileManDD.FileSchema("2005.42", "MAG PATH CASELIST", "^MAG(2005.42,", List.copyOf(list));
  }

  private static void addFields_2005_43_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CASE NUMBER", "caseNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("0:INTERPRETATION", "1:CONSULTATION"), false));
    list.add(new FileManDD.FieldSpec(".03", "RESERVATION DATE/TIME", "reservationDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "INTERPRETING SITE", "interpretingSite", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PARENT INTERPRETATION INDEX", "parentInterpretationIndex", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("0:PENDING", "1:COMPLETED", "2:REFUSED", "3:RECALLED"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_43() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2005_43_0(list);
    return new FileManDD.FileSchema("2005.43", "MAG PATH INTERPRETATION", "^MAG(2005.43,", List.copyOf(list));
  }

  private static void addFields_2005_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTERPRISE PATIENT ID", "enterprisePatientId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ASSIGNING AUTHORITY", "assigningAuthority", "SET_OF_CODES", "0", "2", "", List.of("V:DEPT OF VETERANS AFFAIRS", "I:INDIAN HEALTH SERVICE", "D:DEPT OF DEFENSE"), false));
    list.add(new FileManDD.FieldSpec(".03", "ID TYPE", "idType", "SET_OF_CODES", "0", "3", "", List.of("M:MEDICAL RECORD NUMBER", "I:INTEGRATION CONTROL NUMBER", "D:DFN"), false));
    list.add(new FileManDD.FieldSpec(".05", "SERVICE INSTITUTION REFERENCE", "serviceInstitutionReference", "POINTER", "0", "8", "2005.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ARTIFACT ON FILE", "artifactOnFile", "SET_OF_CODES", "0", "4", "", List.of("0:NOT ON FILE", "1:AOF"), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT FILE REFERENCE", "patientFileReference", "POINTER", "0", "7", "2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_6_0(list);
    return new FileManDD.FileSchema("2005.6", "IMAGING PATIENT REFERENCE", "^MAGV(2005.6,", List.copyOf(list));
  }

  private static void addFields_2005_61_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PROCEDURE TYPE", "procedureType", "SET_OF_CODES", "0", "3", "", List.of("RAD:Radiology", "CON:Consult", "LAB:Laboratory"), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSIGNING AUTHORITY", "assigningAuthority", "SET_OF_CODES", "0", "7", "", List.of("V:US DEPT OF VETERAN AFFAIRS", "I:US INDIAN HEALTH SERVICE", "D:US DEPT OF DEFENSE"), false));
    list.add(new FileManDD.FieldSpec(".05", "SERVICE INSTITUTION REFERENCE", "serviceInstitutionReference", "POINTER", "0", "8", "2005.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".99", "PATIENT REFERENCE", "patientReference", "POINTER", "6", "1", "2005.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE DATE/TIME", "procedureDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ARTIFACT ON FILE", "artifactOnFile", "SET_OF_CODES", "0", "6", "", List.of("0:NOT ON FILE", "1:AOF"), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("40", "PACKAGE INDEX", "packageIndex", "SET_OF_CODES", "40", "1", "", List.of("RAD:RADIOLOGY", "LAB:LABORATORY", "MED:MEDICINE", "NOTE:TIU NOTE", "CP:CLINICAL PROCEDURES", "SUR:SURGERY", "PHOTOID:PHOTO ID", "NONE:NONE", "CONS:CONSULTS"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_61() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2005_61_0(list);
    return new FileManDD.FileSchema("2005.61", "IMAGING PROCEDURE REFERENCE", "^MAGV(2005.61,", List.copyOf(list));
  }

  private static void addFields_2005_62_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STUDY INSTANCE UID", "studyInstanceUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ORIGINAL STUDY INSTANCE UID", "originalStudyInstanceUid", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STUDY ID", "studyId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODALITIES IN STUDY", "modalitiesInStudy", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STUDY DATE/TIME", "studyDateTime", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAST UPDATE DATE/TIME", "lastUpdateDateTime", "DATE_FM", "2", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "3", "2", "", List.of("V:VA", "D:DOD", "F:FEE", "N:NON-VA", "I:IHS"), true));
    list.add(new FileManDD.FieldSpec("7", "NUMBER OF SERIES", "numberOfSeries", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PROCEDURE REFERENCE", "procedureReference", "POINTER", "6", "1", "2005.61", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ARTIFACT ON FILE", "artifactOnFile", "SET_OF_CODES", "6", "2", "", List.of("0:NOT ON FILE", "1:AOF"), false));
    list.add(new FileManDD.FieldSpec("13", "PATIENT REFERENCE", "patientReference", "POINTER", "6", "3", "2005.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DESCRIPTION", "description", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "REASON FOR STUDY", "reasonForStudy", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "ACQUISITION STATUS", "acquisitionStatus", "SET_OF_CODES", "5", "1", "", List.of("A:ACQUIRING", "C:COMPLETE"), false));
    list.add(new FileManDD.FieldSpec("17", "STATUS", "status", "SET_OF_CODES", "5", "2", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("19", "LAST ACCESS DATE/TIME", "lastAccessDateTime", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NUMBER OF SOP INSTANCES", "numberOfSopInstances", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PRIORITY", "priority", "SET_OF_CODES", "6", "4", "", List.of("S:STAT", "H:HIGH", "R:ROUTINE", "L:LOW"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_62() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_2005_62_0(list);
    return new FileManDD.FileSchema("2005.62", "IMAGE STUDY", "^MAGV(2005.62,", List.copyOf(list));
  }

  private static void addFields_2005_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERIES INSTANCE UID", "seriesInstanceUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORIGINAL SERIES UID", "originalSeriesUid", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SERIES NUMBER", "seriesNumber", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODALITY", "modality", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CALLING AE TITLE", "callingAeTitle", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LAST UPDATE DATE/TIME", "lastUpdateDateTime", "DATE_FM", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RETRIEVE AE TITLE", "retrieveAeTitle", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NUMBER OF SOP INSTANCES", "numberOfSopInstances", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STUDY REFERENCE", "studyReference", "POINTER", "6", "1", "2005.62", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ARTIFACT ON FILE", "artifactOnFile", "SET_OF_CODES", "6", "2", "", List.of("0:NOT ON FILE", "1:AOF"), false));
    list.add(new FileManDD.FieldSpec("13", "FRAME OF REFERENCE UID", "frameOfReferenceUid", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "DESCRIPTION", "description", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BODY PART", "bodyPart", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SERIES DATE/TIME", "seriesDateTime", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "DEVICE", "device", "POINTER", "3", "3", "2006.04", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LATERALITY", "laterality", "SET_OF_CODES", "5", "1", "", List.of("R:RIGHT", "L:LEFT"), false));
    list.add(new FileManDD.FieldSpec("21", "SPATIAL POSITION", "spatialPosition", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "VI ACQ ENTRY POINT", "viAcqEntryPoint", "SET_OF_CODES", "2", "5", "", List.of("1:DICOM STORAGE", "2:CLINICAL CAPTURE", "3:IMPORT API", "4:IMPORT RECONCILIATION"), false));
    list.add(new FileManDD.FieldSpec("25", "STATUS", "status", "SET_OF_CODES", "9", "1", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("26", "IOD VIOLATION DETECTED", "iodViolationDetected", "SET_OF_CODES", "6", "3", "", List.of("0:IOD VALID", "1:IOD NOT VALID", "2:IOD NOT CHECKED", "3:IOD UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("27", "TIU NOTE REFERENCE", "tiuNoteReference", "POINTER", "6", "4", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CLASS INDEX", "classIndex", "POINTER", "10", "1", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PROC/EVENT INDEX", "procEventIndex", "POINTER", "10", "2", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SPEC/SUBSPEC INDEX", "specSubspecIndex", "POINTER", "10", "3", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "ACQUISITION LOCATION", "acquisitionLocation", "POINTER", "1", "2", "2005.8", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_2005_63_0(list);
    return new FileManDD.FileSchema("2005.63", "IMAGE SERIES", "^MAGV(2005.63,", List.copyOf(list));
  }

  private static void addFields_2005_632_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IRRADIATION INSTANCE UID", "irradiationInstanceUid", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TARGET REGION", "targetRegion", "POINTER", "0", "3", "2005.6361", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CTDIVOL", "ctdivol", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DLP", "dlp", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SERIES INSTANCE", "seriesInstance", "POINTER", "0", "12", "2005.63", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PHANTOM TYPE", "phantomType", "POINTER", "0", "13", "2005.6362", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_632() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_632_0(list);
    return new FileManDD.FileSchema("2005.632", "CT DOSE", "^MAGV(2005.632,", List.copyOf(list));
  }

  private static void addFields_2005_633_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ID", "id", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ESTIMATE", "estimate", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "TOTAL TIME IN FLUOROSCOPY", "totalTimeInFluoroscopy", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DOSE AREA PRODUCT", "doseAreaProduct", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "SERIES INSTANCE", "seriesInstance", "POINTER", "0", "9", "2005.63", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DOSE (RP) TOTAL (AKE)", "doseRpTotalAke", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FLUORO DOSE (RP) TOTAL", "fluoroDoseRpTotal", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "FLUORO DOSE AREA PRODUCT TOTAL", "fluoroDoseAreaProductTotal", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CINE DOSE (RP) TOTAL", "cineDoseRpTotal", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CINE DOSE AREA PRODUCT TOTAL", "cineDoseAreaProductTotal", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CINE TIME", "cineTime", "STRING", "1", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_633() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_2005_633_0(list);
    return new FileManDD.FileSchema("2005.633", "PROJECTION X-RAY DOSE", "^MAGV(2005.633,", List.copyOf(list));
  }

  private static void addFields_2005_6361_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE SCHEME DESIGNATOR", "codeSchemeDesignator", "POINTER", "0", "2", "2005.6366", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODE MEANING", "codeMeaning", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_6361() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2005_6361_0(list);
    return new FileManDD.FileSchema("2005.6361", "ANATOMIC TARGET REGION", "^MAGV(2005.6361,", List.copyOf(list));
  }

  private static void addFields_2005_6362_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE SCHEME DESIGNATOR", "codeSchemeDesignator", "POINTER", "0", "2", "2005.6366", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CODE MEANING", "codeMeaning", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_6362() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2005_6362_0(list);
    return new FileManDD.FileSchema("2005.6362", "PHANTOM TYPE", "^MAGV(2005.6362,", List.copyOf(list));
  }

  private static void addFields_2005_6366_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE SCHEME DESIGNATOR", "codeSchemeDesignator", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_6366() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_6366_0(list);
    return new FileManDD.FileSchema("2005.6366", "CODE SCHEME DESIGNATOR", "^MAGV(2005.6366,", List.copyOf(list));
  }

  private static void addFields_2005_64_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOP INSTANCE UID", "sopInstanceUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ORIGINAL SOP INSTANCE UID", "originalSopInstanceUid", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACQUISITION DATE/TIME", "acquisitionDateTime", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACQUISITION NUMBER", "acquisitionNumber", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTANCE NUMBER", "instanceNumber", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WINDOW CENTER", "windowCenter", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "WINDOW WIDTH", "windowWidth", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NUMBER OF FRAMES", "numberOfFrames", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SERIES REFERENCE", "seriesReference", "POINTER", "6", "1", "2005.63", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ARTIFACT ON FILE", "artifactOnFile", "SET_OF_CODES", "6", "2", "", List.of("0:NOT ON FILE", "1:AOF"), false));
    list.add(new FileManDD.FieldSpec("13", "SOP CLASS UID", "sopClassUid", "POINTER", "0", "3", "2006.532", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "TYPE INDEX", "typeIndex", "POINTER", "5", "1", "2005.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "DESCRIPTION", "description", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "KEY OBJECT", "keyObject", "SET_OF_CODES", "7", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "QUESTIONABLE IMAGE", "questionableImage", "SET_OF_CODES", "7", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "CONTRAST OR BOLUS AGENT", "contrastOrBolusAgent", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ROWS", "rows", "NUMBER", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COLUMNS", "columns", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PHOTOMETRIC INTERPRETATION", "photometricInterpretation", "SET_OF_CODES", "7", "6", "", List.of("1:MONOCHROME1", "2:MONOCHROME2", "3:PALETTE COLOR", "4:RGB", "5:YBR_FULL", "6:YBR_FULL_422", "7:YBR_PARTIAL_422", "8:YBR_RCT", "9:YBR_ICT", "10:YBR_PARTIAL_420"), false));
    list.add(new FileManDD.FieldSpec("22", "PIXEL SPACING", "pixelSpacing", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SAMPLES PER PIXEL", "samplesPerPixel", "NUMBER", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "BITS ALLOCATED", "bitsAllocated", "NUMBER", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "BITS STORED", "bitsStored", "NUMBER", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "HIGH BIT", "highBit", "NUMBER", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "PIXEL REPRESENTATION", "pixelRepresentation", "SET_OF_CODES", "8", "6", "", List.of("0:Unsigned Integer", "1:Signed Integer (2's Complement)"), false));
    list.add(new FileManDD.FieldSpec("28", "RESCALE INTERCEPT", "rescaleIntercept", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "RESCALE SLOPE", "rescaleSlope", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PLATE ID", "plateId", "STRING", "9", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SLICE THICKNESS", "sliceThickness", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "RECONSTRUCTION DIAMETER", "reconstructionDiameter", "STRING", "9", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "SCANNING SEQUENCE", "scanningSequence", "STRING", "12", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SCANNING VARIANT", "scanningVariant", "STRING", "13", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MR ACQUISITION TYPE", "mrAcquisitionType", "STRING", "10", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "ACQUISITION CONTEXT DESC", "acquisitionContextDesc", "STRING", "10", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "REPETITION TIME", "repetitionTime", "STRING", "10", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ECHO TIME", "echoTime", "STRING", "10", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "MICROSCOPIC OBJECTIVE", "microscopicObjective", "STRING", "10", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "STATUS", "status", "SET_OF_CODES", "11", "1", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("43", "LAST UPDATE DATE/TIME", "lastUpdateDateTime", "DATE_FM", "15", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SOURCE OF REFERENCE INSTANCE", "sourceOfReferenceInstance", "STRING", "15", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "HISTOLOGICAL STAIN", "histologicalStain", "STRING", "15", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "LAB SLIDE ID", "labSlideId", "STRING", "15", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "REFERENCED SOP INSTANCES", "referencedSopInstances", "STRING", "16", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "PATIENT ORIENTATION", "patientOrientation", "STRING", "15", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "IMAGE ORIENTATION", "imageOrientation", "STRING", "17", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "IMAGE POSITION", "imagePosition", "STRING", "14", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "IMAGE LATERALITY", "imageLaterality", "SET_OF_CODES", "17", "2", "", List.of("R:RIGHT", "L:LEFT", "U:UNPAIRED", "B:BOTH"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_64() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(47);
    addFields_2005_64_0(list);
    return new FileManDD.FileSchema("2005.64", "IMAGE SOP INSTANCE", "^MAGV(2005.64,", List.copyOf(list));
  }

  private static void addFields_2005_65_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARTIFACT TOKEN", "artifactToken", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "ARTIFACT REFERENCE", "artifactReference", "POINTER", "0", "2", "2006.916", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ORIGINAL SOP INSTANCE", "originalSopInstance", "SET_OF_CODES", "1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "DERIVATION DESCRIPTION", "derivationDescription", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DELETION DATE/TIME", "deletionDateTime", "DATE_FM", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DELETION BY", "deletionBy", "POINTER", "4", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SOP INSTANCE REFERENCE", "sopInstanceReference", "POINTER", "6", "1", "2005.64", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "DELETION REASON", "deletionReason", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "COMPRESSION RATIO", "compressionRatio", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "COMPRESSION METHOD", "compressionMethod", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STATUS", "status", "SET_OF_CODES", "1", "5", "", List.of("A:ACCESSIBLE", "I:INACCESSIBLE"), false));
    list.add(new FileManDD.FieldSpec("17", "IMAGE TYPE", "imageType", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CONFIDENTIAL", "confidential", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_65() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_2005_65_0(list);
    return new FileManDD.FileSchema("2005.65", "IMAGE INSTANCE FILE", "^MAGV(2005.65,", List.copyOf(list));
  }

  private static void addFields_2005_66_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORIGINAL UID", "originalUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NEW UID", "newUid", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "SET_OF_CODES", "0", "5", "", List.of("1:STUDY INSTANCE UID", "2:SERIES INSTANCE UID", "3:SOP INSTANCE UID"), false));
    list.add(new FileManDD.FieldSpec("6", "STUDY UID", "studyUid", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SERIES UID", "seriesUid", "STRING", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_66() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_66_0(list);
    return new FileManDD.FileSchema("2005.66", "IMAGING DUPLICATE UID LOG", "^MAGV(2005.66,", List.copyOf(list));
  }

  private static void addFields_2005_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IEN", "ien", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FILE", "file", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIMARY IEN", "primaryIen", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REASON", "reason", "SET_OF_CODES", "2", "2", "", List.of("1:DUPLICATE", "2:NO PARENT RECORD POINTER", "3:INVALID PARENT RECORD POINTER", "4:NO PATIENT REFERENCE POINTER", "5:INVALID PATIENT REFERENCE POINTER", "6:POINTS TO DUPLICATE PARENT RECORD"), false));
    list.add(new FileManDD.FieldSpec("4", "ACTION", "action", "SET_OF_CODES", "2", "3", "", List.of("SI:STATUS CHANGE TO INACCESSIBLE (COMPLETED)", "I:STATUS CHANGE TO INACCESSIBLE (IDENTIFIED)", "MI:PARENT POINTER CHANGE (IDENTIFIED)", "MC:PARENT POINTER CHANGE (COMPLETED)"), false));
    list.add(new FileManDD.FieldSpec("5", "ACTION DATE/TIME", "actionDateTime", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "KEY", "key", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "INVALID PARENT REFERENCE", "invalidParentReference", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NEW PARENT REFERENCE", "newParentReference", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DUPLICATE PARENT REFERENCE", "duplicateParentReference", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2005_67_0(list);
    return new FileManDD.FileSchema("2005.67", "NEW IMAGING FILE CLEANUP LOG", "^MAGV(2005.67,", List.copyOf(list));
  }

  private static void addFields_2005_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOP", "sop", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MODULE", "module", "MULTIPLE", "M", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_71_0(list);
    return new FileManDD.FileSchema("2005.71", "IMAGING DICOM FIELDS", "^MAG(2005.71,", List.copyOf(list));
  }

  private static void addFields_2005_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION", "institution", "POINTER", "0", "1", "VARIABLE", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2005_8_0(list);
    return new FileManDD.FileSchema("2005.8", "IMAGING SERVICE INSTITUTION", "^MAGV(2005.8,", List.copyOf(list));
  }

  private static void addFields_2005_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASS", "classVal", "SET_OF_CODES", "0", "2", "", List.of("ADMIN:ADMIN", "CLIN:CLIN", "OLD:OLD"), false));
    list.add(new FileManDD.FieldSpec("10", "ACTION IS ACTIVE", "actionIsActive", "SET_OF_CODES", "1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "ACTION DESC", "actionDesc", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACTION TAG", "actionTag", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACTION ROUTINE", "actionRoutine", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "PACKAGE INDEX", "packageIndex", "SET_OF_CODES", "2", "1", "", List.of("RAD:RAD", "LAB:LAB", "MED:MED", "NOTE:NOTE", "CP:CP", "SUR:SUR", "CONS:CONS", "PHOTOID:PHOTOID", "NONE:NONE"), false));
    list.add(new FileManDD.FieldSpec("41", "CLASS INDEX", "classIndex", "POINTER", "2", "2", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "TYPE INDEX", "typeIndex", "POINTER", "2", "3", "2005.83", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "PROC/EVENT INDEX", "procEventIndex", "POINTER", "2", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "SPEC/SUBSPEC INDEX", "specSubspecIndex", "POINTER", "2", "5", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "2", "6", "", List.of("V:VA", "N:NON-VA"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_2005_81_0(list);
    return new FileManDD.FileSchema("2005.81", "MAG DESCRIPTIVE CATEGORIES", "^MAG(2005.81,", List.copyOf(list));
  }

  private static void addFields_2005_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2005_82_0(list);
    return new FileManDD.FileSchema("2005.82", "IMAGE INDEX FOR CLASS", "^MAG(2005.82,", List.copyOf(list));
  }

  private static void addFields_2005_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASS", "classVal", "POINTER", "0", "2", "2005.82", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2005_83_0(list);
    return new FileManDD.FileSchema("2005.83", "IMAGE INDEX FOR TYPES", "^MAG(2005.83,", List.copyOf(list));
  }

  private static void addFields_2005_84_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASS", "classVal", "POINTER", "0", "2", "2005.82", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SPEC LEVEL", "specLevel", "POINTER", "0", "3", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "4", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_84() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2005_84_0(list);
    return new FileManDD.FileSchema("2005.84", "IMAGE INDEX FOR SPECIALTY/SUBSPECIALTY", "^MAG(2005.84,", List.copyOf(list));
  }

  private static void addFields_2005_85_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLASS", "classVal", "POINTER", "0", "2", "2005.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIALTY", "specialty", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ABBREVIATION", "abbreviation", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("A:ACTIVE", "I:INACTIVE"), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_85() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2005_85_0(list);
    return new FileManDD.FileSchema("2005.85", "IMAGE INDEX FOR PROCEDURE/EVENT", "^MAG(2005.85,", List.copyOf(list));
  }

  private static void addFields_2005_86_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("2", "TAG", "tag", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ROUTINE", "routine", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DESC", "desc", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EXPORT LOCATION", "exportLocation", "POINTER", "0", "5", "2005.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_86() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2005_86_0(list);
    return new FileManDD.FileSchema("2005.86", "IMAGE ACTIONS", "^MAG(2005.86,", List.copyOf(list));
  }

  private static void addFields_2005_87_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PACKAGE", "packageVal", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLASS", "classVal", "SET_OF_CODES", "0", "3", "", List.of("ADMIN:ADMIN", "CLIN:CLIN"), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EVENT", "event", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SPEC", "spec", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FROM", "from", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "UNTIL", "until", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "RELATIVE RANGE", "relativeRange", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ORIGIN", "origin", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "IMAGE STATUS", "imageStatus", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "DESCRIPTION CONTAINS", "descriptionContains", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CAPTURED BY", "capturedBy", "POINTER", "2", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "USE CAPTURE DATES", "useCaptureDates", "SET_OF_CODES", "2", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "DAY RANGE", "dayRange", "SET_OF_CODES", "2", "6", "", List.of("0:Today", "1:Yesterday", "2:2 Days Ago", "3:3 Days Ago", "4:Last 2 Days (thru today)", "5:Last 3 Days (thru today)", "6:Last Full Week (starts on Sunday)", "7:Current Week (starts on Sunday)"), false));
    list.add(new FileManDD.FieldSpec("15", "COLUMN WIDTHS", "columnWidths", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PERCENT", "percent", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "USER", "user", "POINTER", "1", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PUBLIC", "publicVal", "SET_OF_CODES", "1", "2", "", List.of("1:PUBLIC"), false));
    list.add(new FileManDD.FieldSpec("22", "CREATED BY", "createdBy", "POINTER", "1", "3", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_87() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_2005_87_0(list);
    return new FileManDD.FileSchema("2005.87", "IMAGE LIST FILTERS", "^MAG(2005.87,", List.copyOf(list));
  }

  private static void addFields_2005_872_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODALITY ABBREVIATION", "modalityAbbreviation", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROC/EVENT INDEX (DEFAULT)", "procEventIndexDefault", "POINTER", "0", "2", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIALTY INDEX", "specialtyIndex", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_872() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2005_872_0(list);
    return new FileManDD.FileSchema("2005.872", "DICOM INDEX MAPPING", "^MAG(2005.872,", List.copyOf(list));
  }

  private static void addFields_2005_88_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REASON", "reason", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TYPE", "type", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "DATE OF INACTIVATION", "dateOfInactivation", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "CODE", "code", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_88() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2005_88_0(list);
    return new FileManDD.FileSchema("2005.88", "MAG REASON", "^MAG(2005.88,", List.copyOf(list));
  }

  private static void addFields_2005_99_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REGION/SYSTEM", "regionSystem", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SNOMED CONCEPT ID", "snomedConceptId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SNOMED CODE VALUE", "snomedCodeValue", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DICOM BODY PART EXAMINED", "dicomBodyPartExamined", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DICOM CODE MEANING", "dicomCodeMeaning", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ICD TOPOGRAPHY", "icdTopography", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LOINC SYSTEM", "loincSystem", "STRING", "0", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2005_99() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_2005_99_0(list);
    return new FileManDD.FileSchema("2005.99", "IMAGE INDEX FOR BODY PART", "^MAG(2005.99,", List.copyOf(list));
  }

  private static void addFields_2006_03_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "QUEUE NAME", "queueName", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "0", "12", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SYSTEM VOLUME GROUP ID", "systemVolumeGroupId", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REQUEST DATE & TIME", "requestDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "COMPLETION STATUS", "completionStatus", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "COMPLETION DATE & TIME", "completionDateTime", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IMAGE POINTER", "imagePointer", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "QUEUE TYPE", "queueType", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QUEUED SEQUENCE NUMBER", "queuedSequenceNumber", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FILEPATH", "filepath", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "QUEUE DATA ITEM 5", "queueDataItem5", "STRING", "0", "11", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_03() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(13);
    addFields_2006_03_0(list);
    return new FileManDD.FileSchema("2006.03", "IMAGE BACKGROUND QUEUE", "^MAGQUEUE(2006.03,", List.copyOf(list));
  }

  private static void addFields_2006_031_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUE NAME", "queueName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "0", "4", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "QUEUE POINTER", "queuePointer", "POINTER", "0", "2", "2006.03", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "QUEUE COUNT", "queueCount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QUEUE TYPE TOTAL", "queueTypeTotal", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LAST_QUEUE_PROCESSED_DATE_TIME", "lastQueueProcessedDateTime", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_031() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_031_0(list);
    return new FileManDD.FileSchema("2006.031", "IMAGE BACKGROUND QUEUE POINTER", "^MAGQUEUE(2006.031,", List.copyOf(list));
  }

  private static void addFields_2006_033_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILENAME", "filename", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "JUKEBOX PLATTER", "jukeboxPlatter", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_033() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_033_0(list);
    return new FileManDD.FileSchema("2006.033", "OFFLINE IMAGES", "^MAGQUEUE(2006.033,", List.copyOf(list));
  }

  private static void addFields_2006_034_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "2006.03", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IMAGE DATA", "imageData", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_034() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_034_0(list);
    return new FileManDD.FileSchema("2006.034", "IMPORT QUEUE", "^MAG(2006.034,", List.copyOf(list));
  }

  private static void addFields_2006_035_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMAGE", "image", "POINTER", "0", "1", "2005", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESTINATION", "destination", "POINTER", "0", "2", "VARIABLE", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TYPE", "type", "SET_OF_CODES", "0", "3", "", List.of("ABSTRACT:ABSTRACT", "FULL:FULL", "BIG:BIG", "TEXT:TEXT", "DICOM:DICOM"), true));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "1", "1", "", List.of("WAITING:WAITING", "SENDING:SENDING", "SENT:SENT", "FAILED:FAILED"), false));
    list.add(new FileManDD.FieldSpec("4", "PRIORITY", "priority", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TIME IN", "timeIn", "DATE_FM", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "TIME OUT", "timeOut", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MECHANISM", "mechanism", "SET_OF_CODES", "0", "4", "", List.of("1:MS-DOS Copy", "2:DICOM Send"), false));
    list.add(new FileManDD.FieldSpec("8", "ORIGIN", "origin", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "TRANSACTION ID", "transactionId", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_035() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2006_035_0(list);
    return new FileManDD.FileSchema("2006.035", "SEND QUEUE", "^MAGQUEUE(2006.035,", List.copyOf(list));
  }

  private static void addFields_2006_036_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DETAILS", "details", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_036() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_036_0(list);
    return new FileManDD.FileSchema("2006.036", "ROUTING STATISTICS", "^MAGQUEUE(2006.036,", List.copyOf(list));
  }

  private static void addFields_2006_04_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SITE", "site", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LOCATION", "location", "POINTER", "0", "3", "44", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_04() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_04_0(list);
    return new FileManDD.FileSchema("2006.04", "ACQUISITION DEVICE", "^MAG(2006.04,", List.copyOf(list));
  }

  private static void addFields_2006_041_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUE", "queue", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "TRACKING ID", "trackingId", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVITY", "activity", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "TIME", "time", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "QUEUE STATUS", "queueStatus", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IMPORT PROCESS REMARKS", "importProcessRemarks", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_041() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_041_0(list);
    return new FileManDD.FileSchema("2006.041", "ACQUISITION SESSION FILE", "^MAG(2006.041,", List.copyOf(list));
  }

  private static void addFields_2006_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTITUTION NAME", "institutionName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CURRENT NAMESPACE", "currentNamespace", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "IMAGE NETWORK WRITE LOCATION", "imageNetworkWriteLocation", "POINTER", "0", "3", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".031", "CURRENT RAID GROUP", "currentRaidGroup", "POINTER", "0", "10", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "ASSOCIATED INSTITUTIONS", "associatedInstitutions", "MULTIPLE", "INSTS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "GCC EXPORT LOC", "gccExportLoc", "POINTER", "0", "7", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".08", "IMAGE NETWORK IMPORT LOCATION", "imageNetworkImportLocation", "POINTER", "0", "8", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "SITE CODE", "siteCode", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "PACS INTERFACE SWITCH", "pacsInterfaceSwitch", "SET_OF_CODES", "PACS", "1", "", List.of("0:OFF PACS INTERFACE", "1:ON PACS INTERFACE"), false));
    list.add(new FileManDD.FieldSpec("1.02", "PACS DIRECTORY", "pacsDirectory", "POINTER", "PACS", "2", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "PACS IMAGE WRITE LOCATION", "pacsImageWriteLocation", "POINTER", "PACS", "3", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "JUKEBOX WRITE LOCATION", "jukeboxWriteLocation", "POINTER", "1", "6", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.01", "IHE PACS HL7 INTERFACE ACTIVE", "ihePacsHl7InterfaceActive", "SET_OF_CODES", "IHE", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "TRACK ABSTRACT ACCESSES", "trackAbstractAccesses", "SET_OF_CODES", "1", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "PURGE-RETENTION DAYS FULL FILE", "purgeRetentionDaysFullFile", "NUMBER", "1", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "RETENTION DAYS HL7 & DICOM", "retentionDaysHl7Dicom", "NUMBER", "1", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "SERVER TASK", "serverTask", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PERCENT SERVER RESERVE", "percentServerReserve", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "TIER 2 RESERVE", "tier2Reserve", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.9", "DATE OF LAST CRITICAL MESSAGE", "dateOfLastCriticalMessage", "DATE_FM", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "FILE TYPES", "fileTypes", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "MULTI NAMESPACE", "multiNamespace", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NO AUTOWRITE UPDATE", "noAutowriteUpdate", "SET_OF_CODES", "1", "10", "", List.of("0:AUTOWRITE UPDATE OK", "1:NO AUTOWRITE UPDATE"), false));
    list.add(new FileManDD.FieldSpec("22", "PURGE-RETENTION DAYS BIG FILE", "purgeRetentionDaysBigFile", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "PURGE-RETENTION DAYS ABS FILE", "purgeRetentionDaysAbsFile", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "PURGE-RETENTION DAYS PHOTOID", "purgeRetentionDaysPhotoid", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "IMPORT QUEUE SECURITY", "importQueueSecurity", "SET_OF_CODES", "3", "12", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("50", "NET USERNAME", "netUsername", "STRING", "NET", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "NET PASSWORD", "netPassword", "STRING", "NET", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "NET UPDATE DIRECTORY", "netUpdateDirectory", "POINTER", "NET", "3", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "NET UPDATE TEST DIRECTORY", "netUpdateTestDirectory", "POINTER", "NET", "4", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "NET SITE SERVICE", "netSiteService", "POINTER", "NET", "5", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "AUTOPURGE", "autopurge", "SET_OF_CODES", "BPPURGE", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("60.1", "PURGE BY", "purgeBy", "SET_OF_CODES", "BPPURGE", "2", "", List.of("DA:DATE ACCESSED", "DC:DATE CREATED", "DM:DATE MODIFIED"), false));
    list.add(new FileManDD.FieldSpec("60.2", "EXPRESS PURGE", "expressPurge", "SET_OF_CODES", "BPPURGE", "3", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("60.3", "EXPRESS PURGE RATE", "expressPurgeRate", "NUMBER", "BPPURGE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.4", "LAST PURGE BPWS", "lastPurgeBpws", "POINTER", "BPPURGE", "5", "2006.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("60.5", "RAID PURGE FACTOR", "raidPurgeFactor", "NUMBER", "BPPURGE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "SCHEDULED PURGE", "scheduledPurge", "SET_OF_CODES", "BPPURGE", "6", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("61.1", "DATE OF LAST PURGE", "dateOfLastPurge", "DATE_FM", "BPPURGE", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.2", "SCHEDULED PURGE FREQUENCY", "scheduledPurgeFrequency", "NUMBER", "BPPURGE", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.3", "DATE OF SCHEDULED PURGE", "dateOfScheduledPurge", "DATE_FM", "BPPURGE", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61.4", "SCHEDULED PURGE TIME", "scheduledPurgeTime", "NUMBER", "BPPURGE", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "SCHEDULED VERIFIER", "scheduledVerifier", "SET_OF_CODES", "BPVERIFIER", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("62.1", "DATE OF LAST VERIFY", "dateOfLastVerify", "DATE_FM", "BPVERIFIER", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.2", "SCHEDULED VERIFIER FREQUENCY", "scheduledVerifierFrequency", "NUMBER", "BPVERIFIER", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.3", "DATE OF SCHEDULED VERIFIER", "dateOfScheduledVerifier", "DATE_FM", "BPVERIFIER", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.4", "SCHEDULED VERIFIER TIME", "scheduledVerifierTime", "NUMBER", "BPVERIFIER", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.5", "LAST VERIFY BP WS", "lastVerifyBpWs", "POINTER", "BPVERIFIER", "6", "2006.8", List.of(), false));
    list.add(new FileManDD.FieldSpec("62.6", "SCHEDULED VERIFY TEXT CHECK", "scheduledVerifyTextCheck", "SET_OF_CODES", "BPVERIFIER", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("63", "SCHEDULED RG ADVANCE", "scheduledRgAdvance", "SET_OF_CODES", "RGADVANCE", "1", "", List.of("0:OFF", "1:ON"), false));
    list.add(new FileManDD.FieldSpec("63.1", "RG ADVANCE FREQUENCY", "rgAdvanceFrequency", "NUMBER", "RGADVANCE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.2", "DATE OF LAST RG ADVANCE", "dateOfLastRgAdvance", "DATE_FM", "RGADVANCE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.3", "RG ADVANCE DATE", "rgAdvanceDate", "DATE_FM", "RGADVANCE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63.4", "RG ADVANCE TIME", "rgAdvanceTime", "NUMBER", "RGADVANCE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "BP MAIL MESSAGE", "bpMailMessage", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "CT PRESETS", "ctPresets", "STRING", "CT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "CT PRESETS 2", "ctPresets2", "STRING", "CT2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "DISPLAY HELP URL", "displayHelpUrl", "STRING", "HELPD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "CAPTURE HELP URL", "captureHelpUrl", "STRING", "HELPC", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "DEFAULT USER PREFERENCE", "defaultUserPreference", "POINTER", "USERPREF", "1", "2006.18", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "DEFAULT MUSE SITE #", "defaultMuseSite", "NUMBER", "USERPREF", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "PCT FREE SPACE DICOM MSGS", "pctFreeSpaceDicomMsgs", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "RETENTION DAYS DICOM MSGS", "retentionDaysDicomMsgs", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "USE CAPTURE KEYS", "useCaptureKeys", "SET_OF_CODES", "KEYS", "1", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("121", "TIMEOUT WINDOWS DISPLAY", "timeoutWindowsDisplay", "NUMBER", "KEYS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "TIMEOUT WINDOWS CAPTURE", "timeoutWindowsCapture", "NUMBER", "KEYS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "TIMEOUT WINDOWS VISTARAD", "timeoutWindowsVistarad", "NUMBER", "KEYS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DICOM GATEWAY ACCESS CODE", "dicomGatewayAccessCode", "STRING", "GW", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "DICOM GATEWAY VERIFY CODE", "dicomGatewayVerifyCode", "STRING", "GW", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "LAST ROUTING ACTIVITY", "lastRoutingActivity", "DATE_FM", "LASTROUTE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "LAST ROUTING CHECK", "lastRoutingCheck", "DATE_FM", "LASTROUTE", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "*VERSION CHECKING", "versionChecking", "SET_OF_CODES", "KEYS", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("131", "TELEREADER TIMEOUT (MINUTES)", "telereaderTimeoutMinutes", "NUMBER", "KEYS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "VERSION NAG MESSAGE", "versionNagMessage", "SET_OF_CODES", "KEYS", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("133", "TIMEOUT WINDOWS IMPORTER", "timeoutWindowsImporter", "NUMBER", "KEYS", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "TELEPATH UNREAD-RETENTION DAYS", "telepathUnreadRetentionDays", "NUMBER", "TELEPATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "TIMEOUT WINDOWS TELEPATHOLOGY", "timeoutWindowsTelepathology", "NUMBER", "KEYS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "VISTARAD GROUPING", "vistaradGrouping", "MULTIPLE", "201", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "DEFAULT VISTARAD USERPREF RAD", "defaultVistaradUserprefRad", "POINTER", "5", "7", "2006.68", List.of(), false));
  }

  private static void addFields_2006_1_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("203", "DEFAULT VISTARAD USERPREF NON", "defaultVistaradUserprefNon", "POINTER", "5", "8", "2006.68", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "SEND ANATOMIC PATHOLOGY HL7", "sendAnatomicPathologyHl7", "SET_OF_CODES", "7", "1", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("205", "ENABLE TELEPATH WORKLIST", "enableTelepathWorklist", "SET_OF_CODES", "7", "2", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("206", "Q/R ACCESSION NUMBER PREFIX", "qRAccessionNumberPrefix", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "Q/R PATIENT IDENTIFIER DASHES", "qRPatientIdentifierDashes", "SET_OF_CODES", "7", "4", "", List.of("N:No, without dashes", "Y:Yes, with dashes"), false));
    list.add(new FileManDD.FieldSpec("208", "DICOM EXPORT XMIT RETRY TIME", "dicomExportXmitRetryTime", "NUMBER", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "DICOM EXPORT FAIL RETRY TIME", "dicomExportFailRetryTime", "NUMBER", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "Q/R ACCESSION NUMBER + LAST 4", "qRAccessionNumberLast4", "SET_OF_CODES", "7", "7", "", List.of("N:Use just accession number alone", "Y:Use accession number and last 4"), false));
    list.add(new FileManDD.FieldSpec("211", "Q/R CHECK DIVISION", "qRCheckDivision", "SET_OF_CODES", "8", "1", "", List.of("N:DON'T CHECK DIVISION IN AUTO COMPARE/RETRIEVE", "Y:CHECK DIVISION IN AUTO COMPARE/RETRIEVE"), false));
    list.add(new FileManDD.FieldSpec("212", "STUDY TRACKER REPORT FOLDER", "studyTrackerReportFolder", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("213", "STUDY TRACKER REPORT FILENAME", "studyTrackerReportFilename", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("214", "SAVE Q/R REPORT IN EXCEL FILE", "saveQRReportInExcelFile", "SET_OF_CODES", "8", "4", "", List.of("NO:No, don't save results in an Excel file", "YES:Yes, save results in an Excel file"), false));
    list.add(new FileManDD.FieldSpec("215", "AUTO Q/R MANUAL/AUTO SCROLL", "autoQRManualAutoScroll", "SET_OF_CODES", "8", "5", "", List.of("NO:MANUAL SCROLL", "YES:AUTOMATIC SCROLL"), false));
    list.add(new FileManDD.FieldSpec("300", "RAD TECHNOLOGIST", "radTechnologist", "POINTER", "IMPORTER", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "RAD FILM SIZE", "radFilmSize", "POINTER", "IMPORTER", "2", "78.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("302", "RAD PRIMARY DIAGNOSTIC CODE", "radPrimaryDiagnosticCode", "POINTER", "IMPORTER", "3", "78.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("303", "RAD PRIMARY CAMERA/EQUIP/RM", "radPrimaryCameraEquipRm", "POINTER", "IMPORTER", "4", "78.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("304", "RAD CPT MODIFIERS", "radCptModifiers", "POINTER", "IMPORTER", "5", "81.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("305", "IMPORTER PROCEDURE/DAY MAX", "importerProcedureDayMax", "NUMBER", "IMPORTER", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("350", "PRECACHE SETTINGS", "precacheSettings", "MULTIPLE", "PRECACHE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("351", "PRECACHE ON RAD EXAM REG", "precacheOnRadExamReg", "SET_OF_CODES", "PRERAD", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(101);
    addFields_2006_1_0(list);
    addFields_2006_1_1(list);
    return new FileManDD.FileSchema("2006.1", "IMAGING SITE PARAMETERS", "^MAG(2006.1,", List.copyOf(list));
  }

  private static void addFields_2006_13_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CY TEMPLATE", "cyTemplate", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "EM TEMPLATE", "emTemplate", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SP TEMPLATE", "spTemplate", "WORD_PROCESSING", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NUMBER OF MINUTES (LOCKING)", "numberOfMinutesLocking", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "READING SITE LIST", "readingSiteList", "MULTIPLE", "5", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACQUISITION SITE LIST", "acquisitionSiteList", "MULTIPLE", "6", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER PREFERENCES", "userPreferences", "MULTIPLE", "7", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_13() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_2006_13_0(list);
    return new FileManDD.FileSchema("2006.13", "MAG PATH CONFIG", "^MAG(2006.13,", List.copyOf(list));
  }

  private static void addFields_2006_15_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OWNER", "owner", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "UID ROOT", "uidRoot", "STRING", "UID ROOT", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LAST DATETIME UID GENERATED", "lastDatetimeUidGenerated", "DATE_FM", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TICK", "tick", "NUMBER", "1", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_15() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_15_0(list);
    return new FileManDD.FileSchema("2006.15", "DICOM UID ROOT", "^MAGD(2006.15,", List.copyOf(list));
  }

  private static void addFields_2006_17_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_17() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_17_0(list);
    return new FileManDD.FileSchema("2006.17", "MUSE VERSIONS", "^MAG(2006.17,", List.copyOf(list));
  }

  private static void addFields_2006_171_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TEST TYPE", "testType", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_171() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_171_0(list);
    return new FileManDD.FileSchema("2006.171", "MUSE TEST TYPES", "^MAG(2006.171,", List.copyOf(list));
  }

  private static void addFields_2006_172_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NETWORK LOCATION", "networkLocation", "POINTER", "0", "2", "2005.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TEST TYPE", "testType", "POINTER", "0", "3", "2006.171", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "GRID", "grid", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("4", "FORMAT ID NUMBER", "formatIdNumber", "NUMBER", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_172() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_172_0(list);
    return new FileManDD.FileSchema("2006.172", "MUSE FORMAT TABLE", "^MAG(2006.172,", List.copyOf(list));
  }

  private static void addFields_2006_18_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ABS COUNT", "absCount", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GROUP ABS COUNT", "groupAbsCount", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MAIN STYLE", "mainStyle", "SET_OF_CODES", "MAIN", "1", "", List.of("0:fsMDIChild", "1:fsMDIForm", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("5", "MAIN LEFT", "mainLeft", "NUMBER", "MAIN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MAIN TOP", "mainTop", "NUMBER", "MAIN", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MAIN WIDTH", "mainWidth", "NUMBER", "MAIN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "MAIN HEIGHT", "mainHeight", "NUMBER", "MAIN", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.5", "MAIN TOOLBAR", "mainToolbar", "SET_OF_CODES", "MAIN", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("9", "ABS STYLE", "absStyle", "SET_OF_CODES", "ABS", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("10", "ABS LEFT", "absLeft", "NUMBER", "ABS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ABS TOP", "absTop", "NUMBER", "ABS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ABS WIDTH", "absWidth", "NUMBER", "ABS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ABS HEIGHT", "absHeight", "NUMBER", "ABS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "GROUP STYLE", "groupStyle", "SET_OF_CODES", "GROUP", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("15", "GROUP LEFT", "groupLeft", "NUMBER", "GROUP", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "GROUP TOP", "groupTop", "NUMBER", "GROUP", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "GROUP WIDTH", "groupWidth", "NUMBER", "GROUP", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "GROUP HEIGHT", "groupHeight", "NUMBER", "GROUP", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "FULL STYLE", "fullStyle", "SET_OF_CODES", "FULL", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("20", "FULL LEFT", "fullLeft", "NUMBER", "FULL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FULL TOP", "fullTop", "NUMBER", "FULL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "FULL WIDTH", "fullWidth", "NUMBER", "FULL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "FULL HEIGHT", "fullHeight", "NUMBER", "FULL", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "REPORT STYLE", "reportStyle", "SET_OF_CODES", "REPORT", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("25", "REPORT LEFT", "reportLeft", "NUMBER", "REPORT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "REPORT TOP", "reportTop", "NUMBER", "REPORT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "REPORT WIDTH", "reportWidth", "NUMBER", "REPORT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "REPORT HEIGHT", "reportHeight", "NUMBER", "REPORT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "REPORT FONT", "reportFont", "STRING", "REPORT", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "REPORT FONT STYLE", "reportFontStyle", "SET_OF_CODES", "REPORT", "7", "", List.of("0:Regular", "1:Italic", "2:Bold", "3:Bold Italic"), false));
    list.add(new FileManDD.FieldSpec("31", "REPORT FONT SIZE", "reportFontSize", "NUMBER", "REPORT", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "DOC STYLE", "docStyle", "SET_OF_CODES", "DOC", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("33", "DOC LEFT", "docLeft", "NUMBER", "DOC", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "DOC TOP", "docTop", "NUMBER", "DOC", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "DOC WIDTH", "docWidth", "NUMBER", "DOC", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "DOC HEIGHT", "docHeight", "NUMBER", "DOC", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "ABS IMAGE WIDTH", "absImageWidth", "NUMBER", "ABS", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "ABS IMAGE HEIGHT", "absImageHeight", "NUMBER", "ABS", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "GROUP IMAGE WIDTH", "groupImageWidth", "NUMBER", "GROUP", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "GROUP IMAGE HEIGHT", "groupImageHeight", "NUMBER", "GROUP", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "IMAGEGRID STYLE", "imagegridStyle", "SET_OF_CODES", "IMAGEGRID", "1", "", List.of("0:fsMDIChild", "1:fsMDIForm", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("42", "IMAGEGRID LEFT", "imagegridLeft", "NUMBER", "IMAGEGRID", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "IMAGEGRID TOP", "imagegridTop", "NUMBER", "IMAGEGRID", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "IMAGEGRID WIDTH", "imagegridWidth", "NUMBER", "IMAGEGRID", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "IMAGEGRID HEIGHT", "imagegridHeight", "NUMBER", "IMAGEGRID", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DOC FITWIDTH", "docFitwidth", "SET_OF_CODES", "DOC", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("47", "DOC FITHEIGHT", "docFitheight", "SET_OF_CODES", "DOC", "7", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("48", "DOC BANDINGMODE", "docBandingmode", "SET_OF_CODES", "DOC", "8", "", List.of("0:Normal", "1:Mouse Up Zoom", "2:Right Click Zoom", "3:Pan"), false));
    list.add(new FileManDD.FieldSpec("49", "ABS SHOW", "absShow", "SET_OF_CODES", "ABS", "8", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("50", "IMAGEGRID SHOW", "imagegridShow", "SET_OF_CODES", "IMAGEGRID", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("51", "REMOTE CONNECT [FUTURE USE]", "remoteConnectFutureUse", "SET_OF_CODES", "0", "5", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("52", "VIEWJBOX IMAGES", "viewjboxImages", "SET_OF_CODES", "0", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("53", "REVERSE ORDER", "reverseOrder", "SET_OF_CODES", "0", "7", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("54", "RADEXAMS STYLE", "radexamsStyle", "SET_OF_CODES", "RADLISTWIN", "1", "", List.of("0:fsMDIChild", "1:fsMDIForm", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("55", "RADEXAMS LEFT", "radexamsLeft", "NUMBER", "RADLISTWIN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "RADEXAMS TOP", "radexamsTop", "NUMBER", "RADLISTWIN", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "RADEXAMS WIDTH", "radexamsWidth", "NUMBER", "RADLISTWIN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "RADEXAMS HEIGHT", "radexamsHeight", "NUMBER", "RADLISTWIN", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "RADEXAMS SHOW", "radexamsShow", "SET_OF_CODES", "RADLISTWIN", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("60", "SMTP/POP Server Address", "smtpPopServerAddress", "STRING", "EMAIL", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "Image Email Address", "imageEmailAddress", "STRING", "EMAIL", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "Alias", "alias", "STRING", "EMAIL", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "POP3 Username", "pop3Username", "STRING", "EMAIL", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "POP3 Password", "pop3Password", "STRING", "EMAIL", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PCanywhere Script Name", "pcanywhereScriptName", "STRING", "EMAIL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "LAST TEN PATIENTS", "lastTenPatients", "STRING", "PAT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PATIENT LIST", "patientList", "MULTIPLE", "PATLIST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "APP SAVE ON EXIT", "appSaveOnExit", "SET_OF_CODES", "APPPREFS", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("71", "APP ABS FONT SIZE", "appAbsFontSize", "NUMBER", "APPPREFS", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "APP GRP ABS FONT SIZE", "appGrpAbsFontSize", "NUMBER", "APPPREFS", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "APP IMAGE FONT SIZE", "appImageFontSize", "NUMBER", "APPPREFS", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "APP RELEASE NOTES [FUTURE USE]", "appReleaseNotesFutureUse", "STRING", "APPPREFS", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "APP ALT VIDEO VIEWER", "appAltVideoViewer", "SET_OF_CODES", "APPPREFS", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("76", "APP VIDEO AUTO PLAY", "appVideoAutoPlay", "SET_OF_CODES", "APPPREFS", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("77", "APP ALT PDF VIEWER", "appAltPdfViewer", "SET_OF_CODES", "APPPREFS", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("78", "SHOW DELETED IMAGE PLACEHOLDER", "showDeletedImagePlaceholder", "SET_OF_CODES", "APPPREFS", "9", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("79", "SUPPRESS PRINT SUMMARY", "suppressPrintSummary", "SET_OF_CODES", "APPPREFS", "10", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("80", "APP ALT XML VIEWER", "appAltXmlViewer", "SET_OF_CODES", "APPPREFS", "11", "", List.of(), false));
  }

  private static void addFields_2006_18_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("100", "EKG STYLE", "ekgStyle", "SET_OF_CODES", "EKG", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("101", "EKG LEFT", "ekgLeft", "NUMBER", "EKG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "EKG TOP", "ekgTop", "NUMBER", "EKG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "EKG WIDTH", "ekgWidth", "NUMBER", "EKG", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "EKG HEIGHT", "ekgHeight", "NUMBER", "EKG", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "EKG SHOW", "ekgShow", "SET_OF_CODES", "EKG", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("110", "DICOM WIN STYLE", "dicomWinStyle", "SET_OF_CODES", "DICOMWIN", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("111", "DICOM WIN LEFT", "dicomWinLeft", "NUMBER", "DICOMWIN", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "DICOM WIN TOP", "dicomWinTop", "NUMBER", "DICOMWIN", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("113", "DICOM WIN WIDTH", "dicomWinWidth", "NUMBER", "DICOMWIN", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "DICOM WIN HEIGHT", "dicomWinHeight", "NUMBER", "DICOMWIN", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("115", "DICOM SCROLL SPEED", "dicomScrollSpeed", "NUMBER", "DICOMWIN", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "DICOM CINE SPEED", "dicomCineSpeed", "NUMBER", "DICOMWIN", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "DICOM STACK PAGING", "dicomStackPaging", "SET_OF_CODES", "DICOMWIN", "8", "", List.of("1:Different settings", "2:Same settings", "3:Image settings"), false));
    list.add(new FileManDD.FieldSpec("118", "DICOM LAYOUT PAGING", "dicomLayoutPaging", "SET_OF_CODES", "DICOMWIN", "9", "", List.of("1:Selected window settings", "2:Individual Image settings"), false));
    list.add(new FileManDD.FieldSpec("119", "DICOM STACK PAGE TOGETHER", "dicomStackPageTogether", "SET_OF_CODES", "DICOMWIN", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("120", "DICOM ORIENTATION LABELS", "dicomOrientationLabels", "SET_OF_CODES", "DICOMWIN", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("121", "DICOM PIXEL VALUE SHOW", "dicomPixelValueShow", "SET_OF_CODES", "DICOMWIN", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("122", "DICOM MEASURE COLOR", "dicomMeasureColor", "NUMBER", "DICOMWIN", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "DICOM MEASURE LINE WIDTH", "dicomMeasureLineWidth", "NUMBER", "DICOMWIN", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "DICOM MEASURE UNITS", "dicomMeasureUnits", "SET_OF_CODES", "DICOMWIN", "15", "", List.of("0:Inches", "1:Feet", "4:Micrometers", "5:Millimeters", "6:Centimeters"), false));
    list.add(new FileManDD.FieldSpec("125", "DICOM SETTINGS WINDOW LEVEL", "dicomSettingsWindowLevel", "SET_OF_CODES", "DICOMWIN", "16", "", List.of("1:Device Settings", "2:Histogram settings"), false));
    list.add(new FileManDD.FieldSpec("130", "NOTESWIN STYLE", "noteswinStyle", "SET_OF_CODES", "NOTES", "1", "", List.of("0:fsMDIChild", "1:fsMDIForm", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("131", "NOTESWIN LEFT", "noteswinLeft", "NUMBER", "NOTES", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "NOTESWIN TOP", "noteswinTop", "NUMBER", "NOTES", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("133", "NOTESWIN WIDTH", "noteswinWidth", "NUMBER", "NOTES", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "NOTESWIN HEIGHT", "noteswinHeight", "NUMBER", "NOTES", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "NOTESWIN SHOW", "noteswinShow", "SET_OF_CODES", "NOTES", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("137", "ABS COLS", "absCols", "NUMBER", "ABS", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "ABS MAXLOAD", "absMaxload", "NUMBER", "ABS", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "FULL COLS", "fullCols", "NUMBER", "FULL", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "FULL MAXLOAD", "fullMaxload", "NUMBER", "FULL", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("143", "DOC COLS", "docCols", "NUMBER", "DOC", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("144", "DOC MAXLOAD", "docMaxload", "NUMBER", "DOC", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("146", "GRP COLS", "grpCols", "NUMBER", "GROUP", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("147", "GRP MAXLOAD", "grpMaxload", "NUMBER", "GROUP", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("148", "ABS TOOLBAR", "absToolbar", "NUMBER", "ABS", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("149", "FULL TOOLBAR", "fullToolbar", "NUMBER", "FULL", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("150", "DOC TOOLBAR", "docToolbar", "NUMBER", "DOC", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("151", "GRP TOOLBAR", "grpToolbar", "NUMBER", "GROUP", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("152", "ABS ROWS", "absRows", "NUMBER", "ABS", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("153", "FULL ROWS", "fullRows", "NUMBER", "FULL", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("154", "DOC ROWS", "docRows", "NUMBER", "DOC", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("155", "GRP ROWS", "grpRows", "NUMBER", "GROUP", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("156", "ABS LOCKSIZE", "absLocksize", "NUMBER", "ABS", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("157", "FULL LOCKSIZE", "fullLocksize", "NUMBER", "FULL", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("158", "DOC LOCKSIZE", "docLocksize", "NUMBER", "DOC", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("159", "GRP LOCKSIZE", "grpLocksize", "NUMBER", "GROUP", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("163", "COLUMN WIDTHS", "columnWidths", "STRING", "IMAGEGRID", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("164", "FULL IMAGE WIDTH", "fullImageWidth", "NUMBER", "FULL", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("165", "FULL IMAGE HEIGHT", "fullImageHeight", "NUMBER", "FULL", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("174", "VIEW REMOTE ABS", "viewRemoteAbs", "SET_OF_CODES", "0", "8", "", List.of("1:TRUE", "0:FALSE"), false));
    list.add(new FileManDD.FieldSpec("175", "ABS PREVIEW", "absPreview", "SET_OF_CODES", "LISTWIN1", "1", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("176", "REPORT PREVIEW", "reportPreview", "SET_OF_CODES", "LISTWIN1", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("177", "FILTER DEFAULT", "filterDefault", "POINTER", "LISTWIN1", "3", "2005.87", List.of(), false));
    list.add(new FileManDD.FieldSpec("178", "FILTER TABS", "filterTabs", "SET_OF_CODES", "LISTWIN1", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("179", "FILTER TABS MULTILINE", "filterTabsMultiline", "SET_OF_CODES", "LISTWIN1", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("180", "TIU TOP", "tiuTop", "NUMBER", "CAPTIU", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("181", "TIU LEFT", "tiuLeft", "NUMBER", "CAPTIU", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("182", "TIU HEIGHT", "tiuHeight", "NUMBER", "CAPTIU", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("183", "TIU WIDTH", "tiuWidth", "NUMBER", "CAPTIU", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("184", "TIU PREVIEW HEIGHT", "tiuPreviewHeight", "NUMBER", "CAPTIU", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("185", "TIU TEXT HEIGHT", "tiuTextHeight", "NUMBER", "CAPTIU", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("186", "TIU TITLE HEIGHT", "tiuTitleHeight", "NUMBER", "CAPTIU", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("187", "TIU PREVIEW ON", "tiuPreviewOn", "SET_OF_CODES", "CAPTIU", "8", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("188", "TIU SHOW ADDENDUMS", "tiuShowAddendums", "SET_OF_CODES", "CAPTIU", "9", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("189", "TIU VISIT LOCATION", "tiuVisitLocation", "STRING", "CAPTIU", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("190", "TIU STATUS ICONS ON", "tiuStatusIconsOn", "SET_OF_CODES", "CAPTIU", "11", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("191", "TIU LIST COUNT", "tiuListCount", "NUMBER", "CAPTIU", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("192", "TIU LIST MONTHS", "tiuListMonths", "NUMBER", "CAPTIU", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("193", "TIU LIST FROM", "tiuListFrom", "DATE_FM", "CAPTIU", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("194", "TIU LIST TO", "tiuListTo", "DATE_FM", "CAPTIU", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("195", "TIU NOTE GLYPHS ON", "tiuNoteGlyphsOn", "SET_OF_CODES", "CAPTIU", "16", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("196", "TIU USE DEFAULT LOCATION", "tiuUseDefaultLocation", "SET_OF_CODES", "CAPTIU", "17", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("200", "TELEREADER FORM STYLE", "telereaderFormStyle", "SET_OF_CODES", "TELEREADER_1", "1", "", List.of("1:on", "0:off"), false));
    list.add(new FileManDD.FieldSpec("201", "TELEREADER LEFT", "telereaderLeft", "NUMBER", "TELEREADER_1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "TELEREADER TOP", "telereaderTop", "NUMBER", "TELEREADER_1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "TELEREADER WIDTH", "telereaderWidth", "NUMBER", "TELEREADER_1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "TELEREADER HEIGHT", "telereaderHeight", "NUMBER", "TELEREADER_1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "TELEREADER SHOW OR NOT SHOW", "telereaderShowOrNotShow", "SET_OF_CODES", "TELEREADER_1", "6", "", List.of("1:SHOW", "0:NOT SHOW"), false));
  }

  private static void addFields_2006_18_2(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("206", "TELEREADER UNREAD COL WIDTHS", "telereaderUnreadColWidths", "STRING", "TELEREADER_1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "TELEREADER AUTO-LAUNCH", "telereaderAutoLaunch", "SET_OF_CODES", "TELEREADER_1", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("208", "TELEREADER VIEW ALL STUDIES", "telereaderViewAllStudies", "SET_OF_CODES", "TELEREADER_1", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("209", "TELEREADER SHOW DIALOG", "telereaderShowDialog", "SET_OF_CODES", "TELEREADER_1", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("210", "TELEREADER SAVE SETTINGS", "telereaderSaveSettings", "SET_OF_CODES", "TELEREADER_1", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("211", "TELEREADER READ COL WIDTHS", "telereaderReadColWidths", "STRING", "TELEREADER_1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("220.01", "SHOW IMAGE TREE", "showImageTree", "SET_OF_CODES", "ISTYLE", "1", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.02", "ENABLE AUTOSELECT", "enableAutoselect", "SET_OF_CODES", "ISTYLE", "2", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.03", "AUTOSELECT SPEED", "autoselectSpeed", "SET_OF_CODES", "ISTYLE", "3", "", List.of("0:Slow", "1:Medium", "2:Fast"), false));
    list.add(new FileManDD.FieldSpec("220.04", "SYNCHRONIZE IMAGE SELECTIONS", "synchronizeImageSelections", "SET_OF_CODES", "ISTYLE", "4", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.05", "WHERE TO SHOW ABSTRACTS", "whereToShowAbstracts", "SET_OF_CODES", "ISTYLE", "5", "", List.of("0:List Window", "1:Separate Window"), false));
    list.add(new FileManDD.FieldSpec("220.06", "POSITION OF ABSTRACTS", "positionOfAbstracts", "SET_OF_CODES", "ISTYLE", "6", "", List.of("0:Left", "1:Bottom", "2:Below Tree View", "3:Separate Window"), false));
    list.add(new FileManDD.FieldSpec("220.07", "WHERE TO SHOW IMAGE", "whereToShowImage", "SET_OF_CODES", "ISTYLE", "7", "", List.of("0:List Window", "1:Separate Window"), false));
    list.add(new FileManDD.FieldSpec("220.08", "SHOW TREE SORT BUTTONS", "showTreeSortButtons", "SET_OF_CODES", "ISTYLE", "8", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.09", "AUTOEXPAND TREE ITEMS", "autoexpandTreeItems", "SET_OF_CODES", "ISTYLE", "9", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.1", "ABSTRACT LIST SCROLL MODE", "abstractListScrollMode", "SET_OF_CODES", "ISTYLE", "10", "", List.of("0:Vertical", "1:Horizontal"), false));
    list.add(new FileManDD.FieldSpec("220.11", "IMAGE LIST SCROLL MODE", "imageListScrollMode", "SET_OF_CODES", "ISTYLE", "11", "", List.of("0:Vertical", "1:Horizontal"), false));
    list.add(new FileManDD.FieldSpec("220.12", "SHOW LIST VIEW", "showListView", "SET_OF_CODES", "ISTYLE", "12", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("220.13", "LAYOUT OF IMAGE LIST WINDOW", "layoutOfImageListWindow", "STRING", "ISTYLE", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.01", "VERIFY WINDOW STYLE", "verifyWindowStyle", "SET_OF_CODES", "IVERIFY", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("221.02", "VERIFY LEFT", "verifyLeft", "NUMBER", "IVERIFY", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.03", "VERIFY TOP", "verifyTop", "NUMBER", "IVERIFY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.04", "VERIFY WIDTH", "verifyWidth", "NUMBER", "IVERIFY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.05", "VERIFY HEIGHT", "verifyHeight", "NUMBER", "IVERIFY", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("221.06", "VERIFY SHOW IMAGE REPORT", "verifyShowImageReport", "SET_OF_CODES", "IVERIFY", "6", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("221.07", "VERIFY SHOW IMAGE INFO", "verifyShowImageInfo", "SET_OF_CODES", "IVERIFY", "7", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("221.08", "VERIFY AUTOHIDE QUICK FILTER", "verifyAutohideQuickFilter", "SET_OF_CODES", "IVERIFY", "8", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("221.09", "VERIFY SINGLE VIEW ONLY", "verifySingleViewOnly", "SET_OF_CODES", "IVERIFY", "9", "", List.of("0:FALSE", "1:TRUE"), false));
    list.add(new FileManDD.FieldSpec("221.1", "VERIFY COLUMN WIDTHS", "verifyColumnWidths", "STRING", "IVERIFY", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.01", "EDIT WINDOW STYLE", "editWindowStyle", "SET_OF_CODES", "IEDIT", "1", "", List.of("0:fsMDIChild", "2:fsNormal", "3:fsStayOnTop"), false));
    list.add(new FileManDD.FieldSpec("222.02", "EDIT LEFT", "editLeft", "NUMBER", "IEDIT", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.03", "EDIT TOP", "editTop", "NUMBER", "IEDIT", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.04", "EDIT WIDTH", "editWidth", "NUMBER", "IEDIT", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("222.05", "EDIT HEIGHT", "editHeight", "NUMBER", "IEDIT", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("250", "ANNOTATION CAPTURE FONT NAME", "annotationCaptureFontName", "STRING", "ANNOTCAPTURE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("251", "ANNOTATION CAPTURE FONT STYLE", "annotationCaptureFontStyle", "SET_OF_CODES", "ANNOTCAPTURE", "2", "", List.of("0:REGULAR", "1:BOLD", "2:ITALIC", "3:BOLD ITALIC"), false));
    list.add(new FileManDD.FieldSpec("252", "ANNOTATION CAPTURE FONT SIZE", "annotationCaptureFontSize", "NUMBER", "ANNOTCAPTURE", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("253", "ANNOTATION CAPTURE LINE WIDTH", "annotationCaptureLineWidth", "NUMBER", "ANNOTCAPTURE", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("254", "ANNOTATION CAPTURE COLOR", "annotationCaptureColor", "NUMBER", "ANNOTCAPTURE", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("255", "ANNOTATION CAPTURE OPACITY", "annotationCaptureOpacity", "NUMBER", "ANNOTCAPTURE", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("256", "ANNOTATION CAPTURE ARROW STYLE", "annotationCaptureArrowStyle", "SET_OF_CODES", "ANNOTCAPTURE", "7", "", List.of("0:POINTER", "1:SOLID", "2:OPEN", "3:POINTER SOLID", "4:NONE"), false));
    list.add(new FileManDD.FieldSpec("257", "ANNOTATION CAPTURE ARROWLENGTH", "annotationCaptureArrowlength", "NUMBER", "ANNOTCAPTURE", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("258", "ANNOTATION CAPTURE ARROW ANGLE", "annotationCaptureArrowAngle", "NUMBER", "ANNOTCAPTURE", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("259", "ANNOTATION CAPTURE G WIN LEFT", "annotationCaptureGWinLeft", "NUMBER", "ANNOTCAPTURE", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("260", "ANNOTATION CAPTURE G WIN TOP", "annotationCaptureGWinTop", "NUMBER", "ANNOTCAPTURE", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("270", "ANNOTATION DISPLAY FONT NAME", "annotationDisplayFontName", "STRING", "ANNOTDISPLAY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("271", "ANNOTATION DISPLAY FONT STYLE", "annotationDisplayFontStyle", "SET_OF_CODES", "ANNOTDISPLAY", "2", "", List.of("0:REGULAR", "1:BOLD", "2:ITALIC", "3:BOLD ITALIC"), false));
    list.add(new FileManDD.FieldSpec("272", "ANNOTATION DISPLAY FONT SIZE", "annotationDisplayFontSize", "NUMBER", "ANNOTDISPLAY", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("273", "ANNOTATION DISPLAY LINE WIDTH", "annotationDisplayLineWidth", "NUMBER", "ANNOTDISPLAY", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("274", "ANNOTATION DISPLAY COLOR", "annotationDisplayColor", "NUMBER", "ANNOTDISPLAY", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("275", "ANNOTATION DISPLAY OPACITY", "annotationDisplayOpacity", "NUMBER", "ANNOTDISPLAY", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("276", "ANNOTATION DISPLAY ARROW STYLE", "annotationDisplayArrowStyle", "SET_OF_CODES", "ANNOTDISPLAY", "7", "", List.of("0:POINTER", "1:SOLID", "2:OPEN", "3:POINTER SOLID", "4:NONE"), false));
    list.add(new FileManDD.FieldSpec("277", "ANNOTATION DISPLAY ARROWLENGTH", "annotationDisplayArrowlength", "NUMBER", "ANNOTDISPLAY", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("278", "ANNOTATION DISPLAY ARROW ANGLE", "annotationDisplayArrowAngle", "NUMBER", "ANNOTDISPLAY", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("279", "ANNOTATION DISPLAY G WIN LEFT", "annotationDisplayGWinLeft", "NUMBER", "ANNOTDISPLAY", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("280", "ANNOTATION DISPLAY G WIN TOP", "annotationDisplayGWinTop", "NUMBER", "ANNOTDISPLAY", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("281", "ANNOTATION DISPLAY AUTO SHOW", "annotationDisplayAutoShow", "SET_OF_CODES", "ANNOTDISPLAY", "12", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("300", "RIVER AUTO CONNECT ENABLED", "riverAutoConnectEnabled", "SET_OF_CODES", "RIVER", "1", "", List.of("1:ENABLED", "0:DISABLED"), false));
    list.add(new FileManDD.FieldSpec("301", "RIVER CONNECT VISN ONLY", "riverConnectVisnOnly", "SET_OF_CODES", "RIVER", "2", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("302", "RIVER HIDE EMPTY SITES", "riverHideEmptySites", "SET_OF_CODES", "RIVER", "3", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("303", "RIVER HIDE DISCONNECTED SITES", "riverHideDisconnectedSites", "SET_OF_CODES", "RIVER", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("304", "RIVER AUTO CONNECT DOD", "riverAutoConnectDod", "SET_OF_CODES", "RIVER", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_18() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(222);
    addFields_2006_18_0(list);
    addFields_2006_18_1(list);
    addFields_2006_18_2(list);
    return new FileManDD.FileSchema("2006.18", "IMAGING USER PREFERENCE", "^MAG(2006.18,", List.copyOf(list));
  }

  private static void addFields_2006_19_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DOMAIN NAME", "domainName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "IMAGE FILE NAMESPACE", "imageFileNamespace", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "INSTITUTION", "institution", "POINTER", "0", "3", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".06", "MAIL DOMAIN", "mailDomain", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "ADDITIONAL NAMESPACE", "additionalNamespace", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NEW NMSP", "newNmsp", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PRODUCTION", "production", "SET_OF_CODES", "0", "5", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_19() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_19_0(list);
    return new FileManDD.FileSchema("2006.19", "IMAGING USERS", "^MAG(2006.19,", List.copyOf(list));
  }

  private static void addFields_2006_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "MESSAGE TYPE", "messageType", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "TIME MESSAGE CREATED", "timeMessageCreated", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "MESSAGE SEGMENTS", "messageSegments", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SENT PROTOCOL", "sentProtocol", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REQUEUED", "requeued", "SET_OF_CODES", "0", "6", "", List.of("1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_5_0(list);
    return new FileManDD.FileSchema("2006.5", "PACS MESSAGE", "^MAGDHL7(2006.5,", List.copyOf(list));
  }

  private static void addFields_2006_51_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TAG", "tag", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VALUE REPRESENTATION", "valueRepresentation", "SET_OF_CODES", "0", "3", "", List.of("AE:AE", "AS:AS", "AT:AT", "CS:CS", "DA:DA", "DS:DS", "DT:DT", "FL:FL", "FD:FD", "IS:IS", "LO:LO", "LT:LT"), true));
    list.add(new FileManDD.FieldSpec("3", "VALUE MULTIPLICITY", "valueMultiplicity", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ENUMERATED VALUE", "enumeratedValue", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PERMITTED VALUES", "permittedValues", "SET_OF_CODES", "0", "5", "", List.of("E:Enumerated List", "D:Defined List"), false));
    list.add(new FileManDD.FieldSpec("6", "STATUS", "status", "SET_OF_CODES", "0", "6", "", List.of("R:Retired"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_51() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_51_0(list);
    return new FileManDD.FileSchema("2006.51", "DICOM DATA ELEMENT DICTIONARY", "^MAGDICOM(2006.51,", List.copyOf(list));
  }

  private static void addFields_2006_511_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILENAME", "filename", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TAG", "tag", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_511() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_511_0(list);
    return new FileManDD.FileSchema("2006.511", "DIAGNOSTIC INFO FIELD", "^MAGDICOM(2006.511,", List.copyOf(list));
  }

  private static void addFields_2006_52_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TITLE", "title", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DIMSE", "dimse", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SOPCLASS", "sopclass", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPENAME", "typename", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TYPEID", "typeid", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE", "message", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_52() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_52_0(list);
    return new FileManDD.FileSchema("2006.52", "DICOM MESSAGE TEMPLATE DICTIONARY", "^MAGDICOM(2006.52,", List.copyOf(list));
  }

  private static void addFields_2006_53_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UID CODE", "uidCode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FUNCTION", "function", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "METAFLAG", "metaflag", "SET_OF_CODES", "0", "4", "", List.of("0:Normal UID", "1:Meta UID"), false));
    list.add(new FileManDD.FieldSpec("5", "SUB UID", "subUid", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_53() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_53_0(list);
    return new FileManDD.FileSchema("2006.53", "DICOM UID DICTIONARY", "^MAGDICOM(2006.53,", List.copyOf(list));
  }

  private static void addFields_2006_531_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UIDNAME", "uidname", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "READCODE", "readcode", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WRITECODE", "writecode", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_531() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_531_0(list);
    return new FileManDD.FileSchema("2006.531", "EXTENDED SOP NEGOTIATION", "^MAGDICOM(2006.531,", List.copyOf(list));
  }

  private static void addFields_2006_532_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SOP CLASS UID", "sopClassUid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOP CLASS NAME", "sopClassName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EQUIVALENCE CLASS", "equivalenceClass", "POINTER", "0", "3", "2006.532", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("A:Active", "R:Retired"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_532() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_532_0(list);
    return new FileManDD.FileSchema("2006.532", "DICOM SOP CLASS", "^MAG(2006.532,", List.copyOf(list));
  }

  private static void addFields_2006_539_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "UID", "uid", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TYPE", "type", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUBTYPE", "subtype", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PURPOSE", "purpose", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_539() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_539_0(list);
    return new FileManDD.FileSchema("2006.539", "DICOM UID SPECIFIC ACTION", "^MAGDICOM(2006.539,", List.copyOf(list));
  }

  private static void addFields_2006_54_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CODE", "code", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "REFERENCE", "reference", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_54() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_54_0(list);
    return new FileManDD.FileSchema("2006.54", "PDU TYPE", "^MAGDICOM(2006.54,", List.copyOf(list));
  }

  private static void addFields_2006_541_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DICOM VISTA Q/R REQUESTS", "dicomVistaQRRequests", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "QUERY/RETRIEVE FLAG", "queryRetrieveFlag", "SET_OF_CODES", "0", "2", "", List.of("Q:QUERY", "R:RETRIEVE"), true));
    list.add(new FileManDD.FieldSpec("3", "FIRST XTMP SUBSCRIPT", "firstXtmpSubscript", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "HOSTNAME", "hostname", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "JOB NUMBER", "jobNumber", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "QRSTACK", "qrstack", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "DUZ", "duz", "POINTER", "0", "7", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "Q/R KEYS", "qRKeys", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_541() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_541_0(list);
    return new FileManDD.FileSchema("2006.541", "DICOM VISTA Q/R REQUEST QUEUE", "^MAGDSTT(2006.541,", List.copyOf(list));
  }

  private static void addFields_2006_542_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STATUS", "status", "SET_OF_CODES", "0", "1", "", List.of("1:CREATED", "2:BEING PROCESSED", "3:SUCCESS", "4:ERROR"), true));
    list.add(new FileManDD.FieldSpec("2", "ERROR", "error", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TIMESTAMP", "timestamp", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "RETRIEVE KEYS", "retrieveKeys", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "STUDY UID", "studyUid", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("301", "SERIES UID", "seriesUid", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("401", "SOP UID", "sopUid", "MULTIPLE", "4", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_542() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_542_0(list);
    return new FileManDD.FileSchema("2006.542", "DICOM RETRIEVE REQUEST QUEUE", "^MAGDSTT(2006.542,", List.copyOf(list));
  }

  private static void addFields_2006_543_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START TIME", "startTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IMAGING SERVICE", "imagingService", "SET_OF_CODES", "0", "2", "", List.of("C:CONSULTS", "R:RADIOLOGY"), true));
    list.add(new FileManDD.FieldSpec("3", "RUN TIME", "runTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "RUN OPTION", "runOption", "SET_OF_CODES", "0", "4", "", List.of("C:COMPARE IMAGE COUNTS", "R:RETRIEVE MISSING IMAGES"), true));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "SCAN MODE", "scanMode", "SET_OF_CODES", "0", "6", "", List.of("D:DATE", "N:NUMBER", "P:PATIENT"), true));
    list.add(new FileManDD.FieldSpec("7", "PACS Q/R SCP", "pacsQRScp", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "C-MOVE DESTINATION", "cMoveDestination", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "BEGIN DATE", "beginDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "END DATE/TIME", "endDateTime", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STARTING IEN", "startingIen", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "BATCH SIZE", "batchSize", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SORT ORDER", "sortOrder", "SET_OF_CODES", "0", "13", "", List.of("A:ASCENDING", "D:DESCENDING"), true));
    list.add(new FileManDD.FieldSpec("14", "HOURS OF OPERATION", "hoursOfOperation", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "DFN", "dfn", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STUDY DATE", "studyDate", "DATE_FM", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "REPORT NUMBER", "reportNumber", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "USER", "user", "POINTER", "0", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MENU OPTION", "menuOption", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "CONSULT SERVICE", "consultService", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "STATISTICS", "statistics", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_543() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(22);
    addFields_2006_543_0(list);
    return new FileManDD.FileSchema("2006.543", "AUTOMATIC DICOM Q/R RUN STATS", "^MAGDSTT(2006.543,", List.copyOf(list));
  }

  private static void addFields_2006_55_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_55() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_55_0(list);
    return new FileManDD.FileSchema("2006.55", "DICOM WORKLIST PATIENT", "^MAGDWLST(2006.55,", List.copyOf(list));
  }

  private static void addFields_2006_56_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIVISION", "division", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STUDY", "study", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_56() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_56_0(list);
    return new FileManDD.FileSchema("2006.56", "DICOM WORKLIST STUDY", "^MAGDWLST(2006.56,", List.copyOf(list));
  }

  private static void addFields_2006_563_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SYSTEM TITLE", "systemTitle", "STRING", "SYSTEM TITLE", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ASCII DICOM TEXT", "asciiDicomText", "STRING", "ASCII DICOM TEXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMMERCIAL PACS", "commercialPacs", "STRING", "COMMERCIAL PACS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATA PATH", "dataPath", "MULTIPLE", "DATA PATH", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DICT PATH", "dictPath", "STRING", "DICT PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "HIS/RIS", "hisRis", "STRING", "HIS/RIS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "IMAGE INPUT PATH", "imageInputPath", "STRING", "IMAGE INPUT PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGE OUTPUT PATH", "imageOutputPath", "STRING", "IMAGE OUTPUT PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "MACHINE ID", "machineId", "STRING", "MACHINE ID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "MESSAGE LOG", "messageLog", "SET_OF_CODES", "MESSAGE LOG", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "INSTRUMENT PATH", "instrumentPath", "STRING", "INSTRUMENT PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MODALITY WORKLIST", "modalityWorklist", "SET_OF_CODES", "MODALITY WORKLIST", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "PACS IMAGES", "pacsImages", "SET_OF_CODES", "PACS IMAGES", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "ROUTING RULES", "routingRules", "SET_OF_CODES", "ROUTING RULES", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "SCRATCH", "scratch", "STRING", "SCRATCH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SEND PACS TEXT", "sendPacsText", "SET_OF_CODES", "SEND PACS TEXT", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "LOCATION", "location", "POINTER", "LOCATION", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "UID ROOT", "uidRoot", "STRING", "UID ROOT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "VERSION", "version", "STRING", "VERSION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "HL7 POINTER", "hl7Pointer", "POINTER", "HL7_PTR", "1", "2006.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "FREE DISK SPACE", "freeDiskSpace", "NUMBER", "FREE DISK SPACE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "TEXT GATEWAY", "textGateway", "SET_OF_CODES", "TEXT GATEWAY", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("23", "LAST SYSTEM REPORT", "lastSystemReport", "NUMBER", "DAILY REPORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "POST OFFICE", "postOffice", "STRING", "POST OFFICE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "CONSOLIDATED IMAGING SOFTWARE", "consolidatedImagingSoftware", "SET_OF_CODES", "CONSOLIDATED", "1", "", List.of("YES:Consolidated", "NO:Non-Consolidated"), false));
    list.add(new FileManDD.FieldSpec("26", "CPT MODIFIER", "cptModifier", "SET_OF_CODES", "SEND CPT MODIFIERS", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("27", "TIME ZONE OFFSET", "timeZoneOffset", "NUMBER", "TIME ZONE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "LOCATION NAME", "locationName", "STRING", "LOCATION NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ACCESS CODE", "accessCode", "STRING", "LOGIN ACCESS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "VERIFY CODE", "verifyCode", "STRING", "LOGIN VERIFY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "READ ONLY ACCESS", "readOnlyAccess", "STRING", "LOGIN PRINT/VIEW ONLY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "PROGRAMMER ACCESS", "programmerAccess", "STRING", "LOGIN PROGRAMMER ACCESS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "EVALUATOR", "evaluator", "SET_OF_CODES", "EVAL", "1", "", List.of("0:No", "1:Yes"), false));
    list.add(new FileManDD.FieldSpec("34", "CSTORE CONTROL PORT", "cstoreControlPort", "NUMBER", "CSTORE CONTROL PORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "WORKLIST PORT", "worklistPort", "NUMBER", "WORKLIST PORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "VISTA RPC PORT", "vistaRpcPort", "NUMBER", "M-to-M BROKER PORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "VISTA RPC IP ADDRESS", "vistaRpcIpAddress", "STRING", "M-to-M BROKER ADDR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PROFILE", "profile", "MULTIPLE", "PROFILE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "MAILGROUP", "mailgroup", "STRING", "MAILGROUP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "DELAY FOR C-MOVE TO EMED", "delayForCMoveToEmed", "NUMBER", "EMED_C_MOVE_DELAY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "LAST IMAGE POINTER", "lastImagePointer", "POINTER", "LAST IMAGE POINTER", "1", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "LAST RAD REPORT POINTER", "lastRadReportPointer", "POINTER", "LAST RAD REPORT POINTER", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "SUPPORT ACCESS", "supportAccess", "STRING", "LOGIN SUPPORT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "ET PHONES HOME", "etPhonesHome", "SET_OF_CODES", "MAGDBB", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("51", "M-to-M BROKER MESSAGES", "mToMBrokerMessages", "SET_OF_CODES", "M-to-M BROKER MSGS", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("52", "PACS EXAM COMPLETE", "pacsExamComplete", "SET_OF_CODES", "PACS EXAM COMPLETE", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("54", "STOP ROUTING TRANSMITTER", "stopRoutingTransmitter", "SET_OF_CODES", "ROUTE AQ EXIT", "1", "", List.of("1:Stop", "0:Run"), false));
    list.add(new FileManDD.FieldSpec("55", "DASHES IN SSN FOR PACS", "dashesInSsnForPacs", "SET_OF_CODES", "SSN DASHES FOR PACS", "1", "", List.of("YES:Include dashes", "NO:Omit dashes"), false));
    list.add(new FileManDD.FieldSpec("56", "INSTALLATION", "installation", "MULTIPLE", "INSTALL", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "LAST CONFIGURATION CHANGE", "lastConfigurationChange", "DATE_FM", "CONFIG DATE/TIME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "DICOM TRANSMITTER ACTIVE", "dicomTransmitterActive", "SET_OF_CODES", "DICOM XMIT", "1", "", List.of("RUN:Running", "STOP:Inactive"), false));
    list.add(new FileManDD.FieldSpec("60", "DOMAIN", "domain", "STRING", "DOMAIN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "PACS QUERY", "pacsQuery", "MULTIPLE", "GE CONV #HRS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "PACS QUERY ACTIVE", "pacsQueryActive", "SET_OF_CODES", "GE CONV ACTIVE", "1", "", List.of("YES:Active", "NO:Idle", "STOP:Stop Requested"), false));
    list.add(new FileManDD.FieldSpec("63", "PACS QUERY DIRECTION", "pacsQueryDirection", "SET_OF_CODES", "GE CONV DIR", "1", "", List.of("ASCENDING:Ascending Order", "DESCENDING:Descending Order"), false));
    list.add(new FileManDD.FieldSpec("64", "PACS QUERY ERA 1 START", "pacsQueryEra1Start", "DATE_FM", "GE CONV ERA1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "PACS QUERY ERA 1 END", "pacsQueryEra1End", "DATE_FM", "GE CONV ERA1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "PACS QUERY ERA 2 START", "pacsQueryEra2Start", "DATE_FM", "GE CONV ERA2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PACS QUERY ERA 2 END", "pacsQueryEra2End", "DATE_FM", "GE CONV ERA2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "PACS QUERY ERA 3 START", "pacsQueryEra3Start", "DATE_FM", "GE CONV ERA3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("69", "PACS QUERY ERA 3 END", "pacsQueryEra3End", "DATE_FM", "GE CONV ERA3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "PACS QUERY UPPER LIMIT", "pacsQueryUpperLimit", "POINTER", "GE CONV HI", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "PACS QUERY LOWER LIMIT", "pacsQueryLowerLimit", "POINTER", "GE CONV LO", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "PACS QUERY ALLOW ACTIVITY", "pacsQueryAllowActivity", "STRING", "GE CONV HRS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "CURRENT IMAGE POINTER", "currentImagePointer", "POINTER", "CURRENT IMAGE POINTER", "1", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "CURRENT IMAGE DESTINATION", "currentImageDestination", "STRING", "CURRENT IMAGE DESTINATION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "CURRENT IMAGE FILE NAME", "currentImageFileName", "STRING", "CURRENT IMAGE FILE NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "CURRENT IMAGE SOURCE", "currentImageSource", "STRING", "CURRENT IMAGE SOURCE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "LAST UID", "lastUid", "STRING", "LAST UID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "BACKGROUND PROCESS ACCESS", "backgroundProcessAccess", "STRING", "M-to-M BROKER BGND ACCESS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "BACKGROUND PROCESS VERIFY", "backgroundProcessVerify", "STRING", "M-to-M BROKER BGND VERIFY", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "M2M BROKER DEBUG", "m2mBrokerDebug", "SET_OF_CODES", "M2M DEBUG", "1", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("81", "MULTIFRAME COUNTER", "multiframeCounter", "NUMBER", "MULTIFRAME COUNTER", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("82", "SHOW PATIENT IDENTIFIERS", "showPatientIdentifiers", "SET_OF_CODES", "SHOW PATIENT NAME & ID", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("83", "TEXT GATEWAY SERVICE", "textGatewayService", "SET_OF_CODES", "TEXT GATEWAY SERVICE", "1", "", List.of("RAD:Radiology", "CON:Consults"), false));
    list.add(new FileManDD.FieldSpec("84", "ET ADDRESS", "etAddress", "STRING", "ET ADDRESS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "MAG VISTA CHECKSUMS", "magVistaChecksums", "SET_OF_CODES", "MAG VISTA CHECKSUMS", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("86", "EXPORT ACTIVE", "exportActive", "SET_OF_CODES", "EXPORT ACTIVE", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("87", "EXPORT BATCH IMAGES", "exportBatchImages", "NUMBER", "EXPORT BATCH #IMAGES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("88", "EXPORT BATCH GROUP COUNT", "exportBatchGroupCount", "NUMBER", "EXPORT BATCH COUNT", "1", "", List.of(), false));
  }

  private static void addFields_2006_563_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("89", "EXPORT BATCH MAX GROUP", "exportBatchMaxGroup", "NUMBER", "EXPORT BATCH SIZE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("90", "EXPORT BEGIN DATE", "exportBeginDate", "DATE_FM", "EXPORT BEGIN DATE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("91", "EXPORT FIRST REPORT NUMBER", "exportFirstReportNumber", "POINTER", "EXPORT RADIOLOGY REPORT # START", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("92", "EXPORT LAST REPORT NUMBER", "exportLastReportNumber", "POINTER", "EXPORT RADIOLOGY REPORT # STOP", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("93", "DICOM EXPORT RUN NUMBER", "dicomExportRunNumber", "POINTER", "EXPORT DICOM RUN NUMBER", "1", "2006.565", List.of(), false));
    list.add(new FileManDD.FieldSpec("94", "EXPORT DICOM STORAGE SCP", "exportDicomStorageScp", "POINTER", "EXPORT DICOM STORAGE SCP", "1", "2006.585", List.of(), false));
    list.add(new FileManDD.FieldSpec("95", "EXPORT DIRECTION", "exportDirection", "SET_OF_CODES", "EXPORT DIRECTION", "1", "", List.of("ASCENDING:Ascending", "DESCENDING:Descending"), false));
    list.add(new FileManDD.FieldSpec("96", "EXPORT HOURS OF OPERATION", "exportHoursOfOperation", "STRING", "EXPORT HOURS OF OPERATION", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("97", "EXPORT PATIENT", "exportPatient", "POINTER", "EXPORT PATIENT", "1", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "EXPORT RADIOLOGY REPORT", "exportRadiologyReport", "POINTER", "EXPORT RADIOLOGY REPORT #", "1", "74", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "EXPORT SCAN MODE", "exportScanMode", "SET_OF_CODES", "EXPORT SCAN MODE", "1", "", List.of("DATE:Date", "NUMBER:Report", "PATIENT:Patient"), false));
    list.add(new FileManDD.FieldSpec("100", "FUJI PACS START DATE", "fujiPacsStartDate", "DATE_FM", "GE CONV ERA4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "FUJI PACS END DATE", "fujiPacsEndDate", "DATE_FM", "GE CONV ERA4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "QUERY STUDY SELECTION", "queryStudySelection", "SET_OF_CODES", "GE CONV IMGSTU", "1", "", List.of("1:All Studies", "2:Studies without images", "3:Studies with images"), false));
    list.add(new FileManDD.FieldSpec("103", "DASHES FOR SSN IN PACS QUERY", "dashesForSsnInPacsQuery", "SET_OF_CODES", "GE CONV SSNDASH", "1", "", List.of("YES:Yes", "NO:No"), false));
    list.add(new FileManDD.FieldSpec("104", "EXPORT STOP DATE", "exportStopDate", "DATE_FM", "EXPORT STOP DATE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("105", "WORKLIST PORT", "worklistPort2", "MULTIPLE", "WORKLIST PORT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("112", "VISTA STORAGE", "vistaStorage", "STRING", "MOVE DESTINATION AE TITLE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("114", "IMPORTER", "importer", "SET_OF_CODES", "IMPORTER", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("115", "IMPORTER LOG", "importerLog", "STRING", "IMPORTER LOG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("116", "IMPORTER DRIVE", "importerDrive", "STRING", "IMPORTER DRIVE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("117", "IMPORTER ORDER LOCATION", "importerOrderLocation", "POINTER", "IMPORTER ORDER LOCATION", "1", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("118", "IMPORTER ORDER LOCATION NAME", "importerOrderLocationName", "STRING", "IMPORTER ORDER LOCATION NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("119", "IMPORTER ORDER PROVIDER", "importerOrderProvider", "POINTER", "IMPORTER ORDER PROVIDER", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("120", "IMPORTER ORDER PROVIDER NAME", "importerOrderProviderName", "STRING", "IMPORTER ORDER PROVIDER NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("121", "IMPORTER RAD DICT DOWNLOAD", "importerRadDictDownload", "DATE_FM", "IMPORTER RAD DICT DOWNLOAD", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("122", "IMPORTER RAD CAMERA", "importerRadCamera", "POINTER", "IMPORTER RAD CAMERA", "1", "78.6", List.of(), false));
    list.add(new FileManDD.FieldSpec("123", "IMPORTER RAD CAMERA NAME", "importerRadCameraName", "STRING", "IMPORTER RAD CAMERA NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("124", "IMPORTER RAD DX CODE", "importerRadDxCode", "POINTER", "IMPORTER RAD DX CODE", "1", "78.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("125", "IMPORTER RAD DX CODE NAME", "importerRadDxCodeName", "STRING", "IMPORTER RAD DX CODE NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("126", "IMPORTER RAD FILM SIZE", "importerRadFilmSize", "POINTER", "IMPORTER RAD FILM SIZE", "1", "78.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("127", "IMPORTER RAD FILM SIZE NAME", "importerRadFilmSizeName", "STRING", "IMPORTER RAD FILM SIZE NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("128", "IMPORT RAD TECH", "importRadTech", "POINTER", "IMPORTER RAD TECH", "1", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("129", "IMPORTER RAD TECH NAME", "importerRadTechName", "STRING", "IMPORTER RAD TECH NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("130", "LOCATION STATION NUMBER", "locationStationNumber", "STRING", "LOCATION STATION NUMBER", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("131", "ABSTRACT PATH", "abstractPath", "STRING", "ABSTRACT PATH", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("132", "IMAGE GATEWAY", "imageGateway", "SET_OF_CODES", "IMAGE GATEWAY", "1", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("133", "IMPORTER CPT MOD", "importerCptMod", "POINTER", "IMPORTER CPT MOD", "1", "81.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("134", "IMPORTER CPT MOD NAME", "importerCptModName", "STRING", "IMPORTER CPT MOD NAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("135", "ISSUER OF PATIENT ID", "issuerOfPatientId", "STRING", "ISSUER OF PATIENT ID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("136", "M-to-M BROKER BGND STATUS", "mToMBrokerBgndStatus", "STRING", "M-to-M BROKER BGND STATUS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("137", "MLOG MAXLOGS", "mlogMaxlogs", "NUMBER", "MLOG MAXLOGS", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("138", "MLOG NEW/HISTORY", "mlogNewHistory", "SET_OF_CODES", "MLOG NEW/HISTORY", "1", "", List.of("H:Historical", "N:New"), false));
    list.add(new FileManDD.FieldSpec("139", "M-to-M BROKER BGND STATUS TIME", "mToMBrokerBgndStatusTime", "DATE_FM", "M-to-M BROKER BGND STATUS TIME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("140", "NUMBER MWL STAT SCREEN LINES", "numberMwlStatScreenLines", "NUMBER", "NUMBER MWL STAT SCREEN LINES", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("141", "TRANSMIT LOCATION", "transmitLocation", "MULTIPLE", "TRANSMIT LOCATION", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("142", "DATA ELEMENT LENGTH CHECK", "dataElementLengthCheck", "SET_OF_CODES", "0", "1", "", List.of("NO:NO", "YES:YES"), false));
    list.add(new FileManDD.FieldSpec("200", "LAST IMAGE SCANNED BY MAGKAT", "lastImageScannedByMagkat", "POINTER", "SCAN", "1", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "MAGKAT SCAN DIRECTION", "magkatScanDirection", "SET_OF_CODES", "SCAN", "2", "", List.of("1:NEXT", "-1:REVERSE"), false));
    list.add(new FileManDD.FieldSpec("202", "AGENCY", "agency", "SET_OF_CODES", "AGENCY", "1", "", List.of("V:VA", "I:IHS"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_563() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(130);
    addFields_2006_563_0(list);
    addFields_2006_563_1(list);
    return new FileManDD.FileSchema("2006.563", "DICOM GATEWAY PARAMETER", "^MAGDICOM(2006.563,", List.copyOf(list));
  }

  private static void addFields_2006_564_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LETTER", "letter", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CHANNEL", "channel", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MESSAGE", "message", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIRECTION", "direction", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "TYPE", "type", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRIORITY", "priority", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_564() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_564_0(list);
    return new FileManDD.FileSchema("2006.564", "DICOM QUEUE", "^MAGDICOM(2006.564,", List.copyOf(list));
  }

  private static void addFields_2006_5641_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MACHINE ID", "machineId", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "HOSTNAME", "hostname", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TIMESTAMP", "timestamp", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5641() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5641_0(list);
    return new FileManDD.FileSchema("2006.5641", "DICOM GATEWAY MACHINE ID", "^MAGDICOM(2006.5641,", List.copyOf(list));
  }

  private static void addFields_2006_565_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "START TIME", "startTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IMAGING SERVICE", "imagingService", "SET_OF_CODES", "0", "2", "", List.of("RADIOLOGY:Radiology", "CONSULTS:Consults", "LABORATORY:Laboratory"), true));
    list.add(new FileManDD.FieldSpec("3", "RUN TIME", "runTime", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NUMBER OF STUDIES", "numberOfStudies", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STATUS", "status", "SET_OF_CODES", "0", "5", "", List.of("STARTED:Started", "COMPLETED:Completed"), true));
    list.add(new FileManDD.FieldSpec("6", "SCAN MODE", "scanMode", "SET_OF_CODES", "0", "6", "", List.of("DATE:Date", "NUMBER:Number", "PATIENT:Patient", "ACCESSION:Accession Number"), true));
    list.add(new FileManDD.FieldSpec("7", "STORAGE SCP", "storageScp", "POINTER", "0", "7", "2006.585", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "NUMBER OF IMAGES", "numberOfImages", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "BEGIN DATE", "beginDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "END DATE", "endDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "START IEN", "startIen", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "BATCH SIZE", "batchSize", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SORT ORDER", "sortOrder", "SET_OF_CODES", "0", "13", "", List.of("ASCENDING:Ascending", "DESCENDING:Descending"), true));
    list.add(new FileManDD.FieldSpec("14", "HOURS", "hours", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "PATIENT", "patient", "POINTER", "0", "15", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STUDY DATE", "studyDate", "DATE_FM", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "STUDY IEN", "studyIen", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "EXPORT", "export", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "SERVICE", "service", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LRSS", "lrss", "STRING", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "LRDFN", "lrdfn", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "LRI", "lri", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "COPY OR SEND", "copyOrSend", "SET_OF_CODES", "0", "22", "", List.of("COPY:Copy images to a folder", "SEND:Send images to a Store SCP"), false));
    list.add(new FileManDD.FieldSpec("25", "ACCESSION NUMBER FILE", "accessionNumberFile", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "NUMBER OF MISSING IMAGES", "numberOfMissingImages", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "NUMBER OF FAILED IMAGES", "numberOfFailedImages", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "NUMBER OF SUCCESSFUL IMAGES", "numberOfSuccessfulImages", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "NUMBER OF STUDIES W/O IMAGES", "numberOfStudiesWOImages", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "COPY FOLDER", "copyFolder", "STRING", "3", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_565() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(30);
    addFields_2006_565_0(list);
    return new FileManDD.FileSchema("2006.565", "EXPORT DICOM RUN", "^MAGDICOM(2006.565,", List.copyOf(list));
  }

  private static void addFields_2006_57_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SEGMENT", "segment", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "NAME", "name", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ELEMENT", "element", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_57() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_57_0(list);
    return new FileManDD.FileSchema("2006.57", "DICOM HL7 SEGMENT", "^MAGDICOM(2006.57,", List.copyOf(list));
  }

  private static void addFields_2006_571_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INSTRUMENT", "instrument", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "COMPLETE", "complete", "SET_OF_CODES", "0", "3", "", List.of("0:Not Complete", "1:Complete"), false));
    list.add(new FileManDD.FieldSpec("4", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "0", "4", "", List.of("D:DOD", "F:FEE", "N:OTHER", "V:VA"), false));
    list.add(new FileManDD.FieldSpec("5", "MEDIA", "media", "SET_OF_CODES", "0", "5", "", List.of("M:Portable Media (CD or DVD)", "T:Transmitted (C-Stored)"), false));
    list.add(new FileManDD.FieldSpec("6", "OLDPATH", "oldpath", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MESSAGE", "message", "STRING", "1", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_571() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_571_0(list);
    return new FileManDD.FileSchema("2006.571", "DICOM RAW IMAGE", "^MAGDINPT(2006.571,", List.copyOf(list));
  }

  private static void addFields_2006_5711_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATA RECORD", "dataRecord", "STRING", "0", "E1,240", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5711() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_5711_0(list);
    return new FileManDD.FileSchema("2006.5711", "DICOM M2MB RPC QUEUE", "^MAGDINPT(2006.5711,", List.copyOf(list));
  }

  private static void addFields_2006_5712_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMAGE", "image", "POINTER", "0", "1", "2006.575", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STUDY", "study", "POINTER", "0", "2", "2006.575", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DELETE", "delete", "SET_OF_CODES", "0", "3", "", List.of("NONE:Nothing to be deleted", "IMAGE:Delete the Image", "STUDY:Delete the Study"), false));
    list.add(new FileManDD.FieldSpec("4", "INSTRUMENT NAME", "instrumentName", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FROM PATH", "fromPath", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STUDY UID", "studyUid", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NEW PATIENT NAME", "newPatientName", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NEW PATIENT ID", "newPatientId", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "NEW ACCESSION NUMBER", "newAccessionNumber", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5712() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_5712_0(list);
    return new FileManDD.FileSchema("2006.5712", "DICOM FIXED QUEUE", "^MAGDINPT(2006.5712,", List.copyOf(list));
  }

  private static void addFields_2006_5713_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TIMESTAMP", "timestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MANUFACTURER", "manufacturer", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODEL", "model", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MODALITY", "modality", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INSTRUMENT NAME", "instrumentName", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FROM PATH", "fromPath", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5713() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_5713_0(list);
    return new FileManDD.FileSchema("2006.5713", "DICOM UNKNOWN MODALITY", "^MAGDINPT(2006.5713,", List.copyOf(list));
  }

  private static void addFields_2006_5714_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE/TIME ADDED ($H)", "dateTimeAddedH", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RAW IMAGE", "rawImage", "POINTER", "0", "2", "2006.571", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "FILE PATH", "filePath", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT", "instrument", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DATE/TIME ADDED (FILEMAN)", "dateTimeAddedFileman", "DATE_FM", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5714() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_5714_0(list);
    return new FileManDD.FileSchema("2006.5714", "DICOM INCOMPLETE OBJECT", "^MAGDINPT(2006.5714,", List.copyOf(list));
  }

  private static void addFields_2006_5715_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MACHINE ID", "machineId", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "UID", "uid", "STRING", "0", "2", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5715() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_5715_0(list);
    return new FileManDD.FileSchema("2006.5715", "CURRENT IMAGE", "^MAGD(2006.5715,", List.copyOf(list));
  }

  private static void addFields_2006_5719_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE & TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON", "reason", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FILE DIRECTORY", "fileDirectory", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT NAME", "instrumentName", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5719() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_5719_0(list);
    return new FileManDD.FileSchema("2006.5719", "DICOM ERROR LOG", "^MAGDINPT(2006.5719,", List.copyOf(list));
  }

  private static void addFields_2006_572_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DONE", "done", "SET_OF_CODES", "0", "1", "", List.of("1:DONE"), true));
    list.add(new FileManDD.FieldSpec("1", "ACNUMB", "acnumb", "STRING", "A_ACNUMB", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PID", "pid", "STRING", "A_PID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PNAME", "pname", "STRING", "A_PNAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STUDY UID", "studyUid", "STRING", "A_STUDYUID", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_572() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_572_0(list);
    return new FileManDD.FileSchema("2006.572", "EXAMINATION COMPLETE", "^MAGDINPT(2006.572,", List.copyOf(list));
  }

  private static void addFields_2006_573_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DONE", "done", "SET_OF_CODES", "0", "1", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("2", "STUDY DATE", "studyDate", "STRING", "A_STUDYDAT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT NAME", "patientName", "STRING", "A_PNAME", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SSN", "ssn", "STRING", "A_SSN", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CASE NUMBER", "caseNumber", "STRING", "A_CASENUMB", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_573() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_573_0(list);
    return new FileManDD.FileSchema("2006.573", "GE PACS QUERY/RETRIEVE", "^MAGDGEQR(2006.573,", List.copyOf(list));
  }

  private static void addFields_2006_5732_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RESULT", "result", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "2", "", List.of("IP:Query in progress", "OK:Query complete", "X:Query completely reported"), false));
    list.add(new FileManDD.FieldSpec("3", "TIMESTAMP", "timestamp", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TAG", "tag", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "TASKMAN", "taskman", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5732() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_5732_0(list);
    return new FileManDD.FileSchema("2006.5732", "DICOM QUERY RETRIEVE RESULT", "^MAGDQR(2006.5732,", List.copyOf(list));
  }

  private static void addFields_2006_5733_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LOCATION", "location", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5733() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_5733_0(list);
    return new FileManDD.FileSchema("2006.5733", "QUERY/RETRIEVE STATISTICS", "^MAGDAUDT(2006.5733,", List.copyOf(list));
  }

  private static void addFields_2006_574_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION", "application", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "GROUP", "group", "POINTER", "0", "2", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ACCESSION NUMBER", "accessionNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IMAGE", "image", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "FROM", "from", "POINTER", "0", "4", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PRIORITY", "priority", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STUDY UID", "studyUid", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "COPY TO RAID", "copyToRaid", "SET_OF_CODES", "0", "6", "", List.of("0:Do not copy", "1:Make a copy"), false));
    list.add(new FileManDD.FieldSpec("9", "REQUEST DATE/TIME", "requestDateTime", "DATE_FM", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "IMAGE DATABASE", "imageDatabase", "SET_OF_CODES", "0", "8", "", List.of("LEGACY:Legacy database - file #2005", "NEW:New SOP Class database - file #2005.6x"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_574() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2006_574_0(list);
    return new FileManDD.FileSchema("2006.574", "DICOM OBJECT EXPORT", "^MAGDOUTP(2006.574,", List.copyOf(list));
  }

  private static void addFields_2006_575_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILEPATH", "filepath", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "FAILED REASON", "failedReason", "SET_OF_CODES", "0", "2", "", List.of("NO CASE #:No case number", "PID ERROR:Could not match patient", "UNKNOWN:Any other reason", "BAD CASE #:Format error in case number", "CANCELLED:Case cancelled"), false));
    list.add(new FileManDD.FieldSpec("2", "PID", "pid", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT", "patient", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PNAMEDCM", "pnamedcm", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CASENUMB", "casenumb", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CASE NO.", "caseNo", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DATE ENTERED", "dateEntered", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGE UID", "imageUid", "STRING", "AIUID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "STUDY UID", "studyUid", "STRING", "ASUID", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INSTRUMENT NAME", "instrumentName", "STRING", "AMFG", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ROWS", "rows", "STRING", "AMFG", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "COLUMNS", "columns", "STRING", "AMFG", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "OFFSET", "offset", "STRING", "AMFG", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "MODIEN", "modien", "STRING", "AMFG", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "FIXED", "fixed", "SET_OF_CODES", "FIXD", "1", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "NEWDFN", "newdfn", "STRING", "FIXD", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "NEWNME", "newnme", "STRING", "FIXD", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "NEWSSN", "newssn", "STRING", "FIXD", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "NEWCASE NO", "newcaseNo", "STRING", "FIXD", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "NEW RADTI", "newRadti", "STRING", "FIXD", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "NEW RACNI", "newRacni", "STRING", "FIXD", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "DATE/TIME", "dateTime", "STRING", "FIXD", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "NEW PROC IEN", "newProcIen", "STRING", "FIXPR", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "NEW PROCEDURE", "newProcedure", "STRING", "FIXPR", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "RELATED IMAGES", "relatedImages", "MULTIPLE", "RLATE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "MODALITY", "modality", "STRING", "AMFG", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "MACHINE ID", "machineId", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "COMMENT", "comment", "STRING", "ACSTXT", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "IMAGE POINTER", "imagePointer", "NUMBER", "FIXPR", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PARENT FILE", "parentFile", "NUMBER", "FIXPR", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SERVICE TYPE", "serviceType", "STRING", "TYPE", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "DELETE FLAG", "deleteFlag", "SET_OF_CODES", "0", "6", "", List.of("1:FILE IS DELETED"), false));
    list.add(new FileManDD.FieldSpec("34", "MANUFACTURER", "manufacturer", "STRING", "AMFG", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "MODEL", "model", "STRING", "AMFG", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "GATEWAY LOCATION", "gatewayLocation", "POINTER", "1", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "Instrument Site", "instrumentSite", "STRING", "AMFG", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_575() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(37);
    addFields_2006_575_0(list);
    return new FileManDD.FileSchema("2006.575", "DICOM FAILED IMAGES", "^MAGD(2006.575,", List.copyOf(list));
  }

  private static void addFields_2006_5751_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT ID", "patientId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DOB", "dob", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SEX", "sex", "SET_OF_CODES", "0", "4", "", List.of("M:MALE", "F:FEMALE", "O:UNKNOWN"), false));
    list.add(new FileManDD.FieldSpec("11", "STUDY DATE", "studyDate", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "STUDY TIME", "studyTime", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "ACCESSION NUMBER", "accessionNumber", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "REFERRING PHYSICIAN", "referringPhysician", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "STUDY DESCRIPTION", "studyDescription", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "STUDY INSTANCE UID", "studyInstanceUid", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MODALITY", "modality", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "INSTITUTION NAME", "institutionName", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "INSTITUTION ADDRESS", "institutionAddress", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "SERIES DESCRIPTION", "seriesDescription", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SERIES INSTANCE UID", "seriesInstanceUid", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PATH TO DICOM OBJECT", "pathToDicomObject", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SOP CLASS", "sopClass", "STRING", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TRANSFER SYNTAX", "transferSyntax", "STRING", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "SOP INSTANCE UID", "sopInstanceUid", "STRING", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "INSTANCE NUMBER", "instanceNumber", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "NUMBER OF FRAMES", "numberOfFrames", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "INSTRUMENT NAME", "instrumentName", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "CALLING AE TITLE", "callingAeTitle", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "TIMESTAMP", "timestamp", "DATE_FM", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "PRESENTATION CONTEXT FLAG", "presentationContextFlag", "SET_OF_CODES", "4", "4", "", List.of("0:acceptable", "2:VISTA_STORAGE is missing", "3:abstract syntax not supported", "4:transfer syntax not supported"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5751() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_2006_5751_0(list);
    return new FileManDD.FileSchema("2006.5751", "DICOM OBJECTS TO BE IMPORTED", "^MAGDICOM(2006.5751,", List.copyOf(list));
  }

  private static void addFields_2006_5752_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT NAME", "patientName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT ID", "patientId", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DICOM GATEWAY NAME", "dicomGatewayName", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STUDY DATE", "studyDate", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ACCESSION NUMBER", "accessionNumber", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "STUDY INSTANCE UID", "studyInstanceUid", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "MODALITY", "modality", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SERIES INSTANCE UID", "seriesInstanceUid", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "PATH TO DICOM OBJECT", "pathToDicomObject", "STRING", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "SOP INSTANCE UID", "sopInstanceUid", "STRING", "3", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5752() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2006_5752_0(list);
    return new FileManDD.FileSchema("2006.5752", "IMPORTABLE DICOM OBJECTS", "^MAGD(2006.5752,", List.copyOf(list));
  }

  private static void addFields_2006_5757_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RAD PROC MOD NAME", "radProcModName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RAD PROC MOD IEN", "radProcModIen", "POINTER", "0", "2", "71.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TYPE OF IMAGING", "typeOfImaging", "POINTER", "0", "3", "79.2", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5757() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5757_0(list);
    return new FileManDD.FileSchema("2006.5757", "DICOM RADIOLOGY PROCEDURE MODIFIERS", "^MAGDICOM(2006.5757,", List.copyOf(list));
  }

  private static void addFields_2006_5758_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RADIOLOGY PROCEDURE NAME", "radiologyProcedureName", "STRING", "0", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RADIOLOGY PROCEDURE IEN", "radiologyProcedureIen", "POINTER", "0", "2", "71", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PROCEDURE TYPE", "procedureType", "SET_OF_CODES", "0", "3", "", List.of("B:BROAD", "D:DETAILED", "S:SERIES", "P:PARENT"), false));
    list.add(new FileManDD.FieldSpec("4", "CPT CODE", "cptCode", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "IMAGING TYPE", "imagingType", "POINTER", "0", "5", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "INACTIVE DATE", "inactiveDate", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OUTSIDE IMAGE LOCATION", "outsideImageLocation", "POINTER", "0", "7", "2006.5759", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "HOSPITAL LOCATION IEN", "hospitalLocationIen", "POINTER", "0", "8", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "HOSPITAL LOCATION NAME", "hospitalLocationName", "STRING", "0", "9", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5758() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_5758_0(list);
    return new FileManDD.FileSchema("2006.5758", "DICOM RADIOLOGY PROCEDURES", "^MAGDICOM(2006.5758,", List.copyOf(list));
  }

  private static void addFields_2006_5759_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMAGING LOCATION", "imagingLocation", "POINTER", "0", "1", "79.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IMAGING TYPE", "imagingType", "POINTER", "0", "2", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "HOSPITAL LOCATION", "hospitalLocation", "POINTER", "0", "3", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "INSTITUTION", "institution", "POINTER", "0", "4", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5759() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_5759_0(list);
    return new FileManDD.FileSchema("2006.5759", "OUTSIDE IMAGING LOCATION", "^MAGD(2006.5759,", List.copyOf(list));
  }

  private static void addFields_2006_5761_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MESSAGE", "message", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5761() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5761_0(list);
    return new FileManDD.FileSchema("2006.5761", "DICOM MESSAGE STATISTISTICS", "^MAGDAUDT(2006.5761,", List.copyOf(list));
  }

  private static void addFields_2006_5762_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5762() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5762_0(list);
    return new FileManDD.FileSchema("2006.5762", "DICOM INSTRUMENT STATISTICS", "^MAGDAUDT(2006.5762,", List.copyOf(list));
  }

  private static void addFields_2006_5763_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ACCESSION NUMBER", "accessionNumber", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5763() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5763_0(list);
    return new FileManDD.FileSchema("2006.5763", "DICOM PACS STATISTICS", "^MAGDAUDT(2006.5763,", List.copyOf(list));
  }

  private static void addFields_2006_5764_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "INSTRUMENT", "instrument", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CONNECT", "connect", "SET_OF_CODES", "0", "2", "", List.of("0:NOT CONNECTED", "1:CONNECTED"), false));
    list.add(new FileManDD.FieldSpec("2", "LAST CONNECTION", "lastConnection", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ASSOCIATION", "association", "SET_OF_CODES", "0", "4", "", List.of("0:No Association", "1:Association established"), false));
    list.add(new FileManDD.FieldSpec("4", "LAST ASSOCIATION", "lastAssociation", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DATE", "date", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5764() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_5764_0(list);
    return new FileManDD.FileSchema("2006.5764", "DICOM LOCAL INSTRUMENT STATISTICS", "^MAGDICOM(2006.5764,", List.copyOf(list));
  }

  private static void addFields_2006_577_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "NUMBER", "number", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CHANNEL", "channel", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUEUE LETTER", "queueLetter", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_577() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_577_0(list);
    return new FileManDD.FileSchema("2006.577", "DICOM FIFO QUEUE", "^MAGDICOM(2006.577,", List.copyOf(list));
  }

  private static void addFields_2006_58_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "JOB", "job", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "TIMESTAMP", "timestamp", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "TITLE", "title", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TEXT", "text", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LINE", "line", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_58() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_58_0(list);
    return new FileManDD.FileSchema("2006.58", "DICOM LOG", "^MAGDMLOG(", List.copyOf(list));
  }

  private static void addFields_2006_581_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NICKNAME", "nickname", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "DESCRIPTION", "description", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SERVICE", "service", "SET_OF_CODES", "0", "3", "", List.of("CON:Consults", "RAD:Radiology"), false));
    list.add(new FileManDD.FieldSpec("4", "PORT", "port", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "SITE", "site", "POINTER", "0", "5", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MACHINE ID", "machineId", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_581() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_581_0(list);
    return new FileManDD.FileSchema("2006.581", "INSTRUMENT DICTIONARY", "^MAGDICOM(2006.581,", List.copyOf(list));
  }

  private static void addFields_2006_582_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MANUFACTURER", "manufacturer", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MODEL", "model", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODALITY", "modality", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DICOM TO TARGA PARAMETERS", "dicomToTargaParameters", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CASE LOOKUP", "caseLookup", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DATA EXTRACTION", "dataExtraction", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "EXTRACTION FILE", "extractionFile", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGING SERVICE", "imagingService", "SET_OF_CODES", "0", "8", "", List.of("RAD:Radiology", "CON:Consults"), false));
    list.add(new FileManDD.FieldSpec("9", "ACTIVE", "active", "SET_OF_CODES", "0", "9", "", List.of("1:Active", "0:Not Currently Used"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_582() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_582_0(list);
    return new FileManDD.FileSchema("2006.582", "MODALITY TYPE DICTIONARY", "^MAGDICOM(2006.582,", List.copyOf(list));
  }

  private static void addFields_2006_5821_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MANUFACTURER", "manufacturer", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODEL", "model", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DATE", "date", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CONVERSION PARAMETERS", "conversionParameters", "STRING", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5821() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_5821_0(list);
    return new FileManDD.FileSchema("2006.5821", "CT CONVERSION PARAMETERS", "^MAGDICOM(2006.5821,", List.copyOf(list));
  }

  private static void addFields_2006_583_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AE TITLE", "aeTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SITE", "site", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SERVICE", "service", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "TYPE", "type", "POINTER", "0", "4", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACCESSION", "accession", "SET_OF_CODES", "0", "5", "", List.of("L:Long Accession Number", "S:Short Accession Number"), false));
    list.add(new FileManDD.FieldSpec("6", "DESCRIPTION", "description", "STRING", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_583() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_583_0(list);
    return new FileManDD.FileSchema("2006.583", "MODALITY WORKLIST DICTIONARY", "^MAGDICOM(2006.583,", List.copyOf(list));
  }

  private static void addFields_2006_5831_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "REQUEST SERVICE", "requestService", "POINTER", "0", "1", "123.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PROCEDURE", "procedure", "POINTER", "0", "2", "123.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SPECIALTY INDEX", "specialtyIndex", "POINTER", "0", "3", "2005.84", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PROCEDURE INDEX", "procedureIndex", "POINTER", "0", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACQUISITION SITE", "acquisitionSite", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "CPT CODE", "cptCode", "POINTER", "0", "6", "81", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HL7 HLO SUBSCRIBER LIST", "hl7HloSubscriberList", "POINTER", "0", "7", "779.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "QUERY/RETRIEVE PROVIDER", "queryRetrieveProvider", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "CLINIC", "clinic", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5831() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_5831_0(list);
    return new FileManDD.FileSchema("2006.5831", "CLINICAL SPECIALTY DICOM & HL7", "^MAG(2006.5831,", List.copyOf(list));
  }

  private static void addFields_2006_5838_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SUBFILE NUMBER", "subfileNumber", "SET_OF_CODES", "0", "1", "", List.of("63.08:Surgical Pathology", "63.2:Autopsy Organ/Tissue", "63.09:Cytopathology", "63.02:Electron Microscopy"), true));
    list.add(new FileManDD.FieldSpec("2", "LAB LRDFN", "labLrdfn", "POINTER", "0", "2", "63", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INVERSE DATE", "inverseDate", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "IMAGE", "image", "POINTER", "0", "4", "2005", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5838() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_5838_0(list);
    return new FileManDD.FileSchema("2006.5838", "DICOM LAB TEMP LIST", "^MAG(2006.5838,", List.copyOf(list));
  }

  private static void addFields_2006_5839_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FILE NUMBER", "fileNumber", "SET_OF_CODES", "0", "1", "", List.of("123:Consults/Requests"), true));
    list.add(new FileManDD.FieldSpec("2", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "IMAGE", "image", "POINTER", "0", "3", "2005", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5839() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5839_0(list);
    return new FileManDD.FileSchema("2006.5839", "DICOM GMRC TEMP LIST", "^MAG(2006.5839,", List.copyOf(list));
  }

  private static void addFields_2006_584_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MENU OPTION", "menuOption", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "AE TITLE", "aeTitle", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PORT", "port", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MODE", "mode", "SET_OF_CODES", "0", "4", "", List.of("F:FIFO Queue", "D:Direct"), false));
    list.add(new FileManDD.FieldSpec("5", "CHANNEL", "channel", "NUMBER", "0", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_584() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_584_0(list);
    return new FileManDD.FileSchema("2006.584", "TCP/IP PROVIDER PORT LIST", "^MAGDICOM(2006.584,", List.copyOf(list));
  }

  private static void addFields_2006_5841_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "123.5", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PROCEDURE", "procedure", "POINTER", "0", "2", "123.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SPECIALTY INDEX", "specialtyIndex", "POINTER", "0", "3", "2005.84", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PROCEDURE INDEX", "procedureIndex", "POINTER", "0", "4", "2005.85", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ACQUISITION SITE", "acquisitionSite", "POINTER", "0", "5", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "UNREAD LIST CREATION TRIGGER", "unreadListCreationTrigger", "SET_OF_CODES", "0", "6", "", List.of("I:Create/Update with every acquired image", "O:Create when request is ordered", "F:Create when consult is forwarded to IFC"), true));
    list.add(new FileManDD.FieldSpec("6", "TIU NOTE FILE", "tiuNoteFile", "POINTER", "0", "7", "8925.1", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_5841() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_5841_0(list);
    return new FileManDD.FileSchema("2006.5841", "TELEREADER ACQUISITION SERVICE", "^MAG(2006.5841,", List.copyOf(list));
  }

  private static void addFields_2006_5842_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRIMARY SITE", "primarySite", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("1:Active", "0:Inactive"), false));
    list.add(new FileManDD.FieldSpec("3", "LOCK TIMEOUT IN MINUTES", "lockTimeoutInMinutes", "NUMBER", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5842() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_5842_0(list);
    return new FileManDD.FileSchema("2006.5842", "TELEREADER ACQUISITION SITE", "^MAG(2006.5842,", List.copyOf(list));
  }

  private static void addFields_2006_5843_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "READER", "reader", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACQUISITION SITE", "acquisitionSite", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5843() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_5843_0(list);
    return new FileManDD.FileSchema("2006.5843", "TELEREADER READER", "^MAG(2006.5843,", List.copyOf(list));
  }

  private static void addFields_2006_5849_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CONSULT REQUEST", "consultRequest", "POINTER", "0", "1", "123", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACQUISITION DIVISION NUMBER", "acquisitionDivisionNumber", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "IMAGE INDEX FOR SPECIALTY", "imageIndexForSpecialty", "POINTER", "0", "3", "2005.84", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IMAGE INDEX FOR PROCEDURE", "imageIndexForProcedure", "POINTER", "0", "4", "2005.85", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CONSULT ORDERED/FORWARDED", "consultOrderedForwarded", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "REMOTE SITE RESPONSE", "remoteSiteResponse", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACQUISITION START", "acquisitionStart", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NEXT ACQUISITION", "nextAcquisition", "DATE_FM", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "LAST ACTIVITY", "lastActivity", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "NUMBER OF IMAGES", "numberOfImages", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "STATUS", "status", "SET_OF_CODES", "0", "11", "", List.of("C:Cancelled", "W:Waiting", "R:Read", "L:Locked", "U:Unread", "D:Deleted"), false));
    list.add(new FileManDD.FieldSpec("11", "FULL NAME OF READER", "fullNameOfReader", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "READER'S INITIALS", "readerSInitials", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "READER DUZ AT ACQUISITION SITE", "readerDuzAtAcquisitionSite", "POINTER", "0", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "READER DUZ AT READING SITE", "readerDuzAtReadingSite", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "READER SITE", "readerSite", "POINTER", "0", "16", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "READING START", "readingStart", "DATE_FM", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "READING STOP", "readingStop", "DATE_FM", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "REPAIR DATE/TIME", "repairDateTime", "DATE_FM", "0", "19", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5849() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_2006_5849_0(list);
    return new FileManDD.FileSchema("2006.5849", "TELEREADER READ/UNREAD LIST", "^MAG(2006.5849,", List.copyOf(list));
  }

  private static void addFields_2006_585_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE", "service", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOP CLASS", "sopClass", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CALLED AE", "calledAe", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CALLING AE", "callingAe", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DESTINATION", "destination", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "PORT", "port", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PACS", "pacs", "SET_OF_CODES", "0", "6", "", List.of("GE:General Electric", "KODAK:Kodak"), false));
    list.add(new FileManDD.FieldSpec("8", "PRIORITY", "priority", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SCP TYPE", "scpType", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_585() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_585_0(list);
    return new FileManDD.FileSchema("2006.585", "USER APPLICATION", "^MAGDICOM(2006.585,", List.copyOf(list));
  }

  private static void addFields_2006_586_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AETITLE", "aetitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "APPNAME", "appname", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SOP", "sop", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_586() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_586_0(list);
    return new FileManDD.FileSchema("2006.586", "PROVIDER APPLICATION", "^MAGDICOM(2006.586,", List.copyOf(list));
  }

  private static void addFields_2006_587_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SERVICE NAME", "serviceName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SERVICE PROVIDER AE", "serviceProviderAe", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IP ADDRESS", "ipAddress", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PORT NUMBER", "portNumber", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "GATEWAY SYSTEM TITLE", "gatewaySystemTitle", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "GATEWAY AE", "gatewayAe", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "GATEWAY LOCATION", "gatewayLocation", "POINTER", "0", "7", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "TIMESTAMP", "timestamp", "DATE_FM", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "SERVICE TYPE", "serviceType", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SCP TYPE", "scpType", "STRING", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_587() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2006_587_0(list);
    return new FileManDD.FileSchema("2006.587", "DICOM TRANSMIT DESTINATION", "^MAG(2006.587,", List.copyOf(list));
  }

  private static void addFields_2006_588_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "APPLICATION ENTITY TITLE", "applicationEntityTitle", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ALIAS", "alias", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "SITE NAME", "siteName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_588() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_588_0(list);
    return new FileManDD.FileSchema("2006.588", "APPLICATION ENTITY TITLE", "^MAGDICOM(2006.588,", List.copyOf(list));
  }

  private static void addFields_2006_59_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE NUMBER", "ruleNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RAW TEXT", "rawText", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ACTION", "action", "MULTIPLE", "ACTION", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "CONDITION", "condition", "MULTIPLE", "CONDITION", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PRIORITY", "priority", "SET_OF_CODES", "PRIORITY", "1", "", List.of("HIGH:High", "NORMAL:Normal", "LOW:Low"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_59() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_59_0(list);
    return new FileManDD.FileSchema("2006.59", "ROUTING RULE", "^MAGDICOM(2006.59,", List.copyOf(list));
  }

  private static void addFields_2006_5906_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RULE", "rule", "POINTER", "0", "1", "2006.59", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PARENT", "parent", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BALANCE", "balance", "STRING", "2", "E1,250", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_5906() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_5906_0(list);
    return new FileManDD.FileSchema("2006.5906", "ROUTE LOAD BALANCE", "^MAGRT(2006.5906,", List.copyOf(list));
  }

  private static void addFields_2006_596_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ACTION QUEUE", "actionQueue", "SET_OF_CODES", "0", "1", "", List.of("SEND:Send"), true));
    list.add(new FileManDD.FieldSpec("1", "THREAD", "thread", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_596() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_596_0(list);
    return new FileManDD.FileSchema("2006.596", "ACTION QUEUE STATUS", "^MAGDICOM(2006.596,", List.copyOf(list));
  }

  private static void addFields_2006_598_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HEADER", "header", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ROUTINE", "routine", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IGNORE", "ignore", "SET_OF_CODES", "1", "2", "", List.of("0:Create error log", "1:Ignore error log"), false));
    list.add(new FileManDD.FieldSpec("4", "CRITICAL", "critical", "SET_OF_CODES", "1", "3", "", List.of("0:Not critical", "1:Critical"), false));
    list.add(new FileManDD.FieldSpec("5", "MESSAGE TEXT", "messageText", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ERROR REPORT", "errorReport", "MULTIPLE", "3", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_598() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_598_0(list);
    return new FileManDD.FileSchema("2006.598", "DICOM ERROR MESSAGE QUEUE", "^MAGDICOM(2006.598,", List.copyOf(list));
  }

  private static void addFields_2006_599_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE & TIME", "dateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "REASON", "reason", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "FILE DIRECTORY", "fileDirectory", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MODALITY", "modality", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "RESERVED", "reserved", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RESERVED", "reserved2", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RESERVED", "reserved3", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DELETED BY", "deletedBy", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "PATIENT", "patient", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SSN", "ssn", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "CASE NUMBER", "caseNumber", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "MACHINE ID", "machineId", "STRING", "1", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_599() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_2006_599_0(list);
    return new FileManDD.FileSchema("2006.599", "DICOM Error Log", "^MAGD(2006.599,", List.copyOf(list));
  }

  private static void addFields_2006_59935_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ORIGINAL MAGIEN", "originalMagien", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "IMAGE SAVE DATE/TIME", "imageSaveDateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "SET_OF_CODES", "0", "3", "", List.of("UNKNOWN:Unknown status", "FIXED:Corrected"), true));
    list.add(new FileManDD.FieldSpec("4", "FIXED DATE", "fixedDate", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ERROR MESSAGE", "errorMessage", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IMAGE AUDIT IEN", "imageAuditIen", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "SOP INSTANCE UID", "sopInstanceUid", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "NEW MAGIEN", "newMagien", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FINISHED", "finished", "DATE_FM", "0", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_59935() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_2006_59935_0(list);
    return new FileManDD.FileSchema("2006.59935", "CLEANUP OF JPEG IMAGES STORED AS DICOM IMAGES", "^MAG(2006.59935,", List.copyOf(list));
  }

  private static void addFields_2006_621_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MANUFACTURER", "manufacturer", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_621() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_621_0(list);
    return new FileManDD.FileSchema("2006.621", "MAG CT PARAMETER", "^MAG(2006.621,", List.copyOf(list));
  }

  private static void addFields_2006_623_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "LOCATION", "location", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MANUFACTURER", "manufacturer", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_623() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_623_0(list);
    return new FileManDD.FileSchema("2006.623", "MAG CR PARAMETER", "^MAG(2006.623,", List.copyOf(list));
  }

  private static void addFields_2006_63_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ABBREVIATION", "abbreviation", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "COLUMN HEADER", "columnHeader", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "Sort Only?", "sortOnly", "SET_OF_CODES", "0", "4", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("4", "Internal Use Only?", "internalUseOnly", "SET_OF_CODES", "0", "5", "", List.of("1:Yes"), false));
    list.add(new FileManDD.FieldSpec("5", "RELATIVE ORDER", "relativeOrder", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "REVERSABLE SORT?", "reversableSort", "SET_OF_CODES", "0", "7", "", List.of("1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "COLUMN TYPE", "columnType", "SET_OF_CODES", "0", "8", "", List.of("S1:Date/Time", "S2:Numeric", "S3:Day/Case #"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_63() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_2006_63_0(list);
    return new FileManDD.FileSchema("2006.63", "MAG RAD LIST DATA ELEMENTS", "^MAG(2006.63,", List.copyOf(list));
  }

  private static void addFields_2006_631_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "LIST #", "list", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "LIST TYPE", "listType", "SET_OF_CODES", "0", "3", "", List.of("U:UNREAD", "R:RECENT", "A:ALL UNREAD & RECENT", "P:PENDING", "N:Newly Interpreted", "H:History", "I:Indexed"), true));
    list.add(new FileManDD.FieldSpec(".04", "IMAGING TYPES", "imagingTypes", "SET_OF_CODES", "0", "4", "", List.of("ALL:ALL"), true));
    list.add(new FileManDD.FieldSpec(".05", "LAST EDITED", "lastEdited", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "ENABLE LIST?", "enableList", "SET_OF_CODES", "0", "6", "", List.of("1:Y", "0:N"), false));
    list.add(new FileManDD.FieldSpec(".07", "BUTTON LABEL", "buttonLabel", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "COLUMNS", "columns", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SORT", "sort", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("200", "TAG", "tag", "STRING", "ISI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("201", "ROUTINE", "routine", "STRING", "ISI", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_631() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_2006_631_0(list);
    return new FileManDD.FileSchema("2006.631", "MAG RAD LISTS DEFINITION", "^MAG(2006.631,", List.copyOf(list));
  }

  private static void addFields_2006_634_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CASE NUMBER", "caseNumber", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "EXAM LOCK IND", "examLockInd", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PATIENT NAME", "patientName", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PATIENT ID", "patientId", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "PRIORITY", "priority", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "PROCEDURE", "procedure", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "IMAGE DATE/TIME", "imageDateTime", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "STATUS", "status", "STRING", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "NUMBER OF IMAGES", "numberOfImages", "STRING", "0", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ONLINE STATUS", "onlineStatus", "STRING", "0", "10", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("11", "IMAGING LOCATION", "imagingLocation", "STRING", "0", "11", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("12", "REMOTE CACHE INDICATOR", "remoteCacheIndicator", "STRING", "0", "12", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("13", "IMAGES EXIST INDICATOR", "imagesExistIndicator", "STRING", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("14", "IMAGE DATE/TIME-SORTABLE", "imageDateTimeSortable", "STRING", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "MODALITY", "modality", "STRING", "0", "15", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("16", "INTERNAL EXAM STATUS", "internalExamStatus", "STRING", "0", "16", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("17", "IMAGE TYPE ABBREVIATION", "imageTypeAbbreviation", "STRING", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("18", "PATIENT LOCATION ABBREV", "patientLocationAbbrev", "STRING", "0", "18", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("19", "PATIENT LOCATION NAME", "patientLocationName", "STRING", "0", "19", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "INTERPRETING RADIOLOGISTS", "interpretingRadiologists", "STRING", "0", "20", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("21", "SSN LAST 4", "ssnLast4", "STRING", "0", "21", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("22", "RADIOLOGY DIVISION", "radiologyDivision", "STRING", "0", "22", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "SITE CODE", "siteCode", "STRING", "0", "23", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("24", "INTERP BY LOGON RADIOLOGIST?", "interpByLogonRadiologist", "SET_OF_CODES", "0", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "PROCEDURE MODIFIER", "procedureModifier", "STRING", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "PATIENT LOCATION TYPE", "patientLocationType", "STRING", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "CPT CODE", "cptCode", "STRING", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "WARD", "ward", "STRING", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "HISTORY IEN", "historyIen", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "HISTORY TIMESTAMP", "historyTimestamp", "STRING", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "HISTORY LOCK STATUS", "historyLockStatus", "SET_OF_CODES", "0", "31", "", List.of("N:No", "Y:Yes"), false));
    list.add(new FileManDD.FieldSpec("32", "HISTORY HP USED", "historyHpUsed", "STRING", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "TECH INITIALS", "techInitials", "STRING", "0", "33", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("34", "REGISTRATION TIME", "registrationTime", "STRING", "0", "34", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("35", "REGISTRATION TIME-SORTABLE", "registrationTimeSortable", "STRING", "0", "35", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("201", "ASSIGNEE", "assignee", "STRING", "ISI", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("202", "ASSIGN NOTE", "assignNote", "STRING", "ISI", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("203", "ASSIGNMENT FILTER", "assignmentFilter", "STRING", "ISI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("204", "FAVORITE KEYWORD-1", "favoriteKeyword1", "STRING", "ISI", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("205", "FAVORITE KEYWORD-2", "favoriteKeyword2", "STRING", "ISI", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("206", "FAVORITE NOTES", "favoriteNotes", "WORD_PROCESSING", "ISI-1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("207", "PATIENT AGE", "patientAge", "STRING", "ISI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("208", "PATIENT SEX", "patientSex", "STRING", "ISI", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("209", "PATIENT DOB", "patientDob", "STRING", "ISI", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("210", "REPORT STATUS", "reportStatus", "STRING", "ISI", "9", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_634() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(45);
    addFields_2006_634_0(list);
    return new FileManDD.FileSchema("2006.634", "MAGJ ZLIST SEARCH", "^MAG(2006.634,", List.copyOf(list));
  }

  private static void addFields_2006_65_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CURRENT CASE CPT GROUP", "currentCaseCptGroup", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "CURRENT CPT DESC", "currentCptDesc", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PRIOR CASE MATCHING CPT GROUP", "priorCaseMatchingCptGroup", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_65() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_65_0(list);
    return new FileManDD.FileSchema("2006.65", "MAG RAD PRIOR EXAMS LOGIC", "^MAG(2006.65,", List.copyOf(list));
  }

  private static void addFields_2006_67_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CPT CODE", "cptCode", "POINTER", "0", "1", "81", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "AMA BODY REGION", "amaBodyRegion", "POINTER", "0", "2", "2006.672", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VRAD BODY REGION", "vradBodyRegion", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MATCH GROUP", "matchGroup", "POINTER", "0", "4", "2006.67", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BODY PART", "bodyPart", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "MODALITY", "modality", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_67() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_67_0(list);
    return new FileManDD.FileSchema("2006.67", "MAG RAD CPT MATCHING", "^MAG(2006.67,", List.copyOf(list));
  }

  private static void addFields_2006_671_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_671() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_671_0(list);
    return new FileManDD.FileSchema("2006.671", "MAG RAD BODY PART", "^MAG(2006.671,", List.copyOf(list));
  }

  private static void addFields_2006_672_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_672() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_672_0(list);
    return new FileManDD.FileSchema("2006.672", "MAG RAD BODY REGION", "^MAG(2006.672,", List.copyOf(list));
  }

  private static void addFields_2006_68_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DESCRIPTION", "description", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "USER TYPE", "userType", "SET_OF_CODES", "0", "3", "", List.of("0:Non-Radiology", "1:Rad Tech", "2:Resident Radiologist", "3:Staff Radiologist", "9:sysAdmin"), true));
    list.add(new FileManDD.FieldSpec("2", "VR-WS", "vrWs", "MULTIPLE", "VR-WS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VR-HP", "vrHp", "MULTIPLE", "VR-HP", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_68() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_68_0(list);
    return new FileManDD.FileSchema("2006.68", "MAGJ USER DATA", "^MAG(2006.68,", List.copyOf(list));
  }

  private static void addFields_2006_69_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "VISTARAD SITE NAME", "vistaradSiteName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".05", "ENABLE STATUS UPDATE?", "enableStatusUpdate", "SET_OF_CODES", "0", "4", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("1", "RECENT EXAMS DAYS LIMIT", "recentExamsDaysLimit", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "UNREAD EXAMS DAYS LIMIT", "unreadExamsDaysLimit", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PREFETCH ACTIVE?", "prefetchActive", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "LIST ONLY EXAMS HAVING IMAGES?", "listOnlyExamsHavingImages", "SET_OF_CODES", "0", "7", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("6", "BACKGROUND COMPILE EXAM LISTS?", "backgroundCompileExamLists", "SET_OF_CODES", "0", "8", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "UNREAD BKGND COMPILE INTERVAL", "unreadBkgndCompileInterval", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "RECENT BKGND COMPILE INTERVAL", "recentBkgndCompileInterval", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "REMOTE LIST ONLY REMOTE CACHE?", "remoteListOnlyRemoteCache", "SET_OF_CODES", "0", "10", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "SITE SENDS TO REMOTE CACHE", "siteSendsToRemoteCache", "SET_OF_CODES", "0", "11", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "REQUISITION FOR RAD STAFF ONLY", "requisitionForRadStaffOnly", "SET_OF_CODES", "0", "16", "", List.of("1:Y"), false));
    list.add(new FileManDD.FieldSpec("13", "ENA DICT PREF-YES ALL LOCKED", "enaDictPrefYesAllLocked", "SET_OF_CODES", "0", "17", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "UNREAD LIST PRIORITY SEQ", "unreadListPrioritySeq", "STRING", "1", "E1,245", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ENABLE ASSIGN EXAMS FEATURE?", "enableAssignExamsFeature", "SET_OF_CODES", "ISI", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("102", "ENABLE DYNAMIC QUERY FEATURE?", "enableDynamicQueryFeature", "SET_OF_CODES", "ISI", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("103", "DYNAMIC QUERY RECORD LIMIT", "dynamicQueryRecordLimit", "NUMBER", "ISI", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "ENABLE EXAM LIST STATISTICS?", "enableExamListStatistics", "SET_OF_CODES", "ISI", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("105", "ENABLE MANAGER REV-2", "enableManagerRev2", "SET_OF_CODES", "ISI", "5", "", List.of("0:No", "1:Yes, Level-1", "2:Yes, Level-2"), false));
    list.add(new FileManDD.FieldSpec("106", "DYNAMIC QUERY DAYS LIMIT", "dynamicQueryDaysLimit", "NUMBER", "ISI", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("107", "READY FOR INTERP IMAGING TYPE", "readyForInterpImagingType", "POINTER", "ISI", "7", "79.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("108", "READY FOR INTERP TRIGGER VALUE", "readyForInterpTriggerValue", "POINTER", "ISI", "8", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("109", "ENABLE NOTES FEATURE?", "enableNotesFeature", "SET_OF_CODES", "ISI", "9", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("110", "ENABLE ISIRad DICTATION OPTION", "enableIsiradDictationOption", "SET_OF_CODES", "ISI", "10", "", List.of("1:Yes", "0:No"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_69() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(24);
    addFields_2006_69_0(list);
    return new FileManDD.FileSchema("2006.69", "MAG VISTARAD SITE PARAMETERS", "^MAG(2006.69,", List.copyOf(list));
  }

  private static void addFields_2006_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "0", "2", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PURGE", "purge", "SET_OF_CODES", "0", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("4", "SCHEDULED VERIFY", "scheduledVerify", "SET_OF_CODES", "0", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "BACKGROUND PROCESSOR", "backgroundProcessor", "SET_OF_CODES", "0", "12", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("12", "ABSTRACT", "abstractVal", "SET_OF_CODES", "0", "13", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("13", "JUKEBOX", "jukebox", "SET_OF_CODES", "0", "14", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("14", "JBTOHD", "jbtohd", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("15", "PREFET", "prefet", "SET_OF_CODES", "0", "16", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("16", "IMPORT", "importVal", "SET_OF_CODES", "0", "17", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("17", "GCC", "gcc", "SET_OF_CODES", "0", "18", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("20", "DELETE", "delete", "SET_OF_CODES", "0", "23", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("24", "EVALUATE", "evaluate", "SET_OF_CODES", "0", "24", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("25", "SEND", "send", "SET_OF_CODES", "0", "25", "", List.of("1:Yes", "0:No"), false));
    list.add(new FileManDD.FieldSpec("49", "NETWORK_LOG_ARCHIVE", "networkLogArchive", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "BP SERVER NETWORK NAME", "bpServerNetworkName", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "BP CLIENT VERSION", "bpClientVersion", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "BP CLIENT DISTRIBUTION DATE", "bpClientDistributionDate", "DATE_FM", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "BP SERVER OS", "bpServerOs", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "LOGSIZE", "logsize", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "LAST EXECUTION DATE", "lastExecutionDate", "DATE_FM", "1", "5", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_2006_8_0(list);
    return new FileManDD.FileSchema("2006.8", "BP SERVERS", "^MAG(2006.8,", List.copyOf(list));
  }

  private static void addFields_2006_81_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "1", "2", "2006.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "LAST USER", "lastUser", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "LAST LOGON DTTM", "lastLogonDttm", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "LAST LOGOFF DTTM", "lastLogoffDttm", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DISPLAY APP DTTM", "displayAppDttm", "DATE_FM", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.3", "TELEREADER APP DTTM", "telereaderAppDttm", "DATE_FM", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.5", "CAPTURE APP DTTM", "captureAppDttm", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.7", "VISTARAD APP DTTM", "vistaradAppDttm", "DATE_FM", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.9", "CLINICAL UTILITIES APP DTTM", "clinicalUtilitiesAppDttm", "DATE_FM", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "LOCATION OF WRKS", "locationOfWrks", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MAGSETUP DTTM", "magsetupDttm", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ACTIVE", "active", "SET_OF_CODES", "0", "8", "", List.of("1:ON-Line", "0:not"), false));
    list.add(new FileManDD.FieldSpec("9", "DISPLAY VERSION", "displayVersion", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.3", "TELEREADER VERSION", "telereaderVersion", "STRING", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.5", "CAPTURE VERSION", "captureVersion", "STRING", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.7", "VISTARAD VERSION", "vistaradVersion", "STRING", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.9", "CLINICAL UTILITIES VERSION", "clinicalUtilitiesVersion", "STRING", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SESSION", "session", "POINTER", "0", "10", "2006.82", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "SESSION ERROR", "sessionError", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "SESSION COUNT", "sessionCount", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "IMPORT COUNT", "importCount", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "OS VERSION", "osVersion", "STRING", "1", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_81() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_2006_81_0(list);
    return new FileManDD.FileSchema("2006.81", "IMAGING WINDOWS WORKSTATIONS", "^MAG(2006.81,", List.copyOf(list));
  }

  private static void addFields_2006_82_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".04", "PLACE", "place", "POINTER", "1", "4", "2006.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "USER", "user", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "START", "start", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "END", "end", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "WORKSTATION", "workstation", "POINTER", "0", "5", "2006.81", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PATIENT", "patient", "POINTER", "0", "6", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "IMAGE", "image", "POINTER", "0", "7", "2005", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "USER SERVICE/SECTION", "userServiceSection", "POINTER", "0", "8", "49", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "TRACKING ID", "trackingId", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "CLIENT VERSION", "clientVersion", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.2", "HOST VERSION", "hostVersion", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9.4", "OS VERSION", "osVersion", "STRING", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PAT CT", "patCt", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "IMAGE CT", "imageCt", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "CAP CT", "capCt", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "START MODE", "startMode", "SET_OF_CODES", "1", "6", "", List.of("1:NORMAL", "2:CPRS", "3:IMPORT API"), false));
    list.add(new FileManDD.FieldSpec("14", "CONNECT TIME", "connectTime", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "ACTIONS", "actions", "MULTIPLE", "ACT", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "ERRORS", "errors", "MULTIPLE", "ERR", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_82() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(20);
    addFields_2006_82_0(list);
    return new FileManDD.FileSchema("2006.82", "IMAGING WINDOWS SESSIONS", "^MAG(2006.82,", List.copyOf(list));
  }

  private static void addFields_2006_83_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LAST UPDATE", "lastUpdate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VERSION AND BUILD", "versionAndBuild", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_83() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_83_0(list);
    return new FileManDD.FileSchema("2006.83", "DICOM WORKSTATION", "^MAG(2006.83,", List.copyOf(list));
  }

  private static void addFields_2006_911_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSTNAME", "hostname", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME UPDATED", "dateTimeUpdated", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "INSTRUMENT", "instrument", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_911() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_911_0(list);
    return new FileManDD.FileSchema("2006.911", "DICOM GATEWAY INSTRUMENT DICTIONARY", "^MAGDICOM(2006.911,", List.copyOf(list));
  }

  private static void addFields_2006_912_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSTNAME", "hostname", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCATION", "location", "POINTER", "0", "2", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DATE/TIME", "dateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "MODALITY", "modality", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_912() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_912_0(list);
    return new FileManDD.FileSchema("2006.912", "DICOM GATEWAY MODALITY DICTIONARY", "^MAGDICOM(2006.912,", List.copyOf(list));
  }

  private static void addFields_2006_913_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DEPTH", "depth", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "KEY", "key", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_913() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_913_0(list);
    return new FileManDD.FileSchema("2006.913", "ARTIFACT KEYLIST", "^MAGV(2006.913,", List.copyOf(list));
  }

  private static void addFields_2006_914_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DISPLAY NAME", "displayName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ARCHIVE DURATION YEARS", "archiveDurationYears", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ARCHIVE DURATION TRIGGER", "archiveDurationTrigger", "SET_OF_CODES", "0", "3", "", List.of("CD:Create Date", "LAD:Last Accessed Date", "DD:Deceased Date"), true));
    list.add(new FileManDD.FieldSpec("4", "MINIMUM ARCHIVE COPIES", "minimumArchiveCopies", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "MINIMUM OFFSITE COPIES", "minimumOffsiteCopies", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "BUSINESS KEY", "businessKey", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ACTIVE", "active", "SET_OF_CODES", "0", "7", "", List.of("0:Inactive", "1:Active"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_914() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_914_0(list);
    return new FileManDD.FileSchema("2006.914", "RETENTION POLICY", "^MAGV(2006.914,", List.copyOf(list));
  }

  private static void addFields_2006_915_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RETENTION POLICY", "retentionPolicy", "POINTER", "0", "1", "2006.914", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ARTIFACT TYPE", "artifactType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ARTIFACT FORMAT", "artifactFormat", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "FILE EXTENSION", "fileExtension", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ACTIVE", "active", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_915() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_915_0(list);
    return new FileManDD.FileSchema("2006.915", "ARTIFACT DESCRIPTOR", "^MAGV(2006.915,", List.copyOf(list));
  }

  private static void addFields_2006_916_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARTIFACT TOKEN", "artifactToken", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ARTIFACT DESCRIPTOR", "artifactDescriptor", "POINTER", "0", "2", "2006.915", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "KEYLIST", "keylist", "POINTER", "0", "3", "2006.913", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SIZE IN BYTES", "sizeInBytes", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CRC", "crc", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CREATING APPLICATION", "creatingApplication", "POINTER", "1", "2", "2006.9193", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "LAST ACCESS DATE/TIME", "lastAccessDateTime", "DATE_FM", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "DELETING APPLICATION", "deletingApplication", "POINTER", "1", "5", "2006.9193", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DELETED DATE/TIME", "deletedDateTime", "DATE_FM", "1", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_916() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_2006_916_0(list);
    return new FileManDD.FileSchema("2006.916", "ARTIFACT", "^MAGV(2006.916,", List.copyOf(list));
  }

  private static void addFields_2006_917_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STORAGE PLACE", "storagePlace", "POINTER", "0", "1", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STORAGE PROVIDER TYPE", "storageProviderType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("4", "ARCHIVE", "archive", "SET_OF_CODES", "0", "4", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("5", "PRIMARY STORAGE", "primaryStorage", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("6", "WRITABLE", "writable", "SET_OF_CODES", "0", "6", "", List.of("0:No", "1:Yes"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_917() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_917_0(list);
    return new FileManDD.FileSchema("2006.917", "STORAGE PROVIDER", "^MAGV(2006.917,", List.copyOf(list));
  }

  private static void addFields_2006_918_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARTIFACT", "artifact", "POINTER", "0", "1", "2006.916", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STORAGE PROVIDER", "storageProvider", "POINTER", "0", "2", "2006.917", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "URL", "url", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "LAST ACCESS DATE/TIME", "lastAccessDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "FILEREF", "fileref", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DISK VOLUME", "diskVolume", "POINTER", "2", "2", "2005.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "FILEPATH", "filepath", "STRING", "3", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_918() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_2006_918_0(list);
    return new FileManDD.FileSchema("2006.918", "ARTIFACT INSTANCE", "^MAGV(2006.918,", List.copyOf(list));
  }

  private static void addFields_2006_9191_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "HOSTNAME", "hostname", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "MAILGROUP", "mailgroup", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "POSTOFFICE", "postoffice", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "POSTPORT", "postport", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "IMPORTER", "importer", "SET_OF_CODES", "2", "3", "", List.of("YES:YES", "NO:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "DGW LOCATION", "dgwLocation", "POINTER", "2", "4", "4", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9191() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_9191_0(list);
    return new FileManDD.FileSchema("2006.9191", "MAGV GATEWAY CONFIGURATION", "^MAGV(2006.9191,", List.copyOf(list));
  }

  private static void addFields_2006_9192_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "AE NAME", "aeName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LOCAL AE TITLE", "localAeTitle", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.1", "REMOTE AE TITLE", "remoteAeTitle", "STRING", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1.3", "FORCE RECONCILIATION", "forceReconciliation", "SET_OF_CODES", "0", "8", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("1.4", "ORIGIN INDEX", "originIndex", "SET_OF_CODES", "0", "9", "", List.of("V:VA", "D:DOD", "F:FEE", "N:NON-VA", "I:IHS"), false));
    list.add(new FileManDD.FieldSpec("2", "SITE", "site", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IP ADDRESS", "ipAddress", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "PORT NUMBER", "portNumber", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "REJECT", "reject", "SET_OF_CODES", "2", "1", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("7", "WARNING", "warning", "SET_OF_CODES", "2", "2", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("8", "RESERR", "reserr", "SET_OF_CODES", "2", "3", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("9", "VALIDATE", "validate", "SET_OF_CODES", "2", "4", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("10", "RELAX VALIDATION", "relaxValidation", "SET_OF_CODES", "2", "5", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec("11", "SERVICE TYPE", "serviceType", "SET_OF_CODES", "2", "6", "", List.of("RAD:RADIOLOGY", "CON:CONSULT"), false));
    list.add(new FileManDD.FieldSpec("12", "DICOM SERVICE AND ROLE", "dicomServiceAndRole", "MULTIPLE", "3", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "N RESPONSE DELAY", "nResponseDelay", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "N RESPONSE RETRIES", "nResponseRetries", "NUMBER", "2", "8", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9192() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(17);
    addFields_2006_9192_0(list);
    return new FileManDD.FileSchema("2006.9192", "DICOM AE SECURITY MATRIX", "^MAGV(2006.9192,", List.copyOf(list));
  }

  private static void addFields_2006_9193_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_9193() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_9193_0(list);
    return new FileManDD.FileSchema("2006.9193", "IMAGING APPLICATION SERVICE", "^MAGV(2006.9193,", List.copyOf(list));
  }

  private static void addFields_2006_921_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARTIFACT", "artifact", "POINTER", "0", "1", "2006.916", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "RETENTION POLICY", "retentionPolicy", "POINTER", "0", "2", "2006.914", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "ACTIVE", "active", "SET_OF_CODES", "0", "4", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("6", "SATISFIED DATE/TIME", "satisfiedDateTime", "DATE_FM", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_921() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_921_0(list);
    return new FileManDD.FileSchema("2006.921", "ARTIFACT RETENTION POLICY", "^MAGV(2006.921,", List.copyOf(list));
  }

  private static void addFields_2006_922_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ARTIFACT RETENTION POLICY", "artifactRetentionPolicy", "POINTER", "0", "1", "2006.921", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ARTIFACT INSTANCE", "artifactInstance", "POINTER", "0", "2", "2006.918", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "3", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_922() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_2006_922_0(list);
    return new FileManDD.FileSchema("2006.922", "RETENTION POLICY FULFILLMENT", "^MAGV(2006.922,", List.copyOf(list));
  }

  private static void addFields_2006_923_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "RETENTION POLICY", "retentionPolicy", "POINTER", "0", "1", "2006.914", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STORAGE PROVIDER", "storageProvider", "POINTER", "0", "2", "2006.917", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "SOURCE PLACE", "sourcePlace", "POINTER", "0", "3", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "SYNCHRONOUS", "synchronous", "SET_OF_CODES", "0", "4", "", List.of("0:No", "1:Yes"), true));
    list.add(new FileManDD.FieldSpec("5", "OFFSITE", "offsite", "SET_OF_CODES", "0", "5", "", List.of("0:No", "1:Yes"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_923() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_923_0(list);
    return new FileManDD.FileSchema("2006.923", "RETENTION POLICY STORAGE PROVIDER MAP", "^MAGV(2006.923,", List.copyOf(list));
  }

  private static void addFields_2006_924_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STORAGE PROVIDER", "storageProvider", "POINTER", "0", "1", "2006.917", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "SOURCE PLACE", "sourcePlace", "POINTER", "0", "2", "2006.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "START TIME", "startTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "END TIME", "endTime", "DATE_FM", "0", "4", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_924() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_2006_924_0(list);
    return new FileManDD.FileSchema("2006.924", "STORAGE PROVIDER AVAILABILITY", "^MAGV(2006.924,", List.copyOf(list));
  }

  private static void addFields_2006_925_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "STORAGE PROVIDER", "storageProvider", "POINTER", "0", "1", "2006.917", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ENDPOINT PLACE", "endpointPlace", "POINTER", "0", "2", "2006.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "START DATE/TIME", "startDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "DURATION IN MILLISECONDS", "durationInMilliseconds", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "SIZE IN BYTES", "sizeInBytes", "NUMBER", "0", "5", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_925() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_925_0(list);
    return new FileManDD.FileSchema("2006.925", "TRANSFER STATISTICS", "^MAGV(2006.925,", List.copyOf(list));
  }

  private static void addFields_2006_926_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "TRANSACTION TYPE", "transactionType", "SET_OF_CODES", "0", "1", "", List.of("R:Read", "W:Write", "C:Configuration"), true));
    list.add(new FileManDD.FieldSpec("2", "SUCCEEDED", "succeeded", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), true));
    list.add(new FileManDD.FieldSpec("3", "TRANSACTION DATE/TIME", "transactionDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "INITIATING APPLICATION", "initiatingApplication", "POINTER", "0", "4", "2006.9193", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "ARTIFACT", "artifact", "POINTER", "0", "5", "2006.916", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "STORAGE PROVIDER", "storageProvider", "POINTER", "0", "6", "2006.917", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE", "message", "WORD_PROCESSING", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_926() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_926_0(list);
    return new FileManDD.FileSchema("2006.926", "STORAGE TRANSACTION", "^MAGV(2006.926,", List.copyOf(list));
  }

  private static void addFields_2006_927_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "QUEUE TYPE", "queueType", "SET_OF_CODES", "0", "2", "", List.of("E:ERROR", "I:ICON", "S:STORAGE", "M:E-MAIL"), true));
    list.add(new FileManDD.FieldSpec("3", "ACTIVE", "active", "SET_OF_CODES", "0", "3", "", List.of("0:Inactive", "1:Active"), true));
    list.add(new FileManDD.FieldSpec("4", "NUM RETRIES", "numRetries", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "RETRY DELAY IN SECONDS", "retryDelayInSeconds", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "TRIGGER DELAY IN SECONDS", "triggerDelayInSeconds", "NUMBER", "0", "6", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_927() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_927_0(list);
    return new FileManDD.FileSchema("2006.927", "QUEUE", "^MAGV(2006.927,", List.copyOf(list));
  }

  private static void addFields_2006_928_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QUEUE", "queue", "POINTER", "0", "1", "2006.927", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRIORITY", "priority", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ENQUEUED DATE/TIME", "enqueuedDateTime", "DATE_FM", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "EARLIEST DELIVERY DATE/TIME", "earliestDeliveryDateTime", "DATE_FM", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EXPIRATION DATE/TIME", "expirationDateTime", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "MESSAGE", "message", "WORD_PROCESSING", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "MESSAGE GROUP ID", "messageGroupId", "STRING", "0", "7", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_928() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_2006_928_0(list);
    return new FileManDD.FileSchema("2006.928", "QUEUE MESSAGE", "^MAGV(2006.928,", List.copyOf(list));
  }

  private static void addFields_2006_93_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "EVENT DATE/TIME", "eventDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTION", "action", "POINTER", "0", "2", "2006.931", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "HOSTNAME", "hostname", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "APPLICATION", "application", "POINTER", "0", "4", "2006.9193", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MESSAGE", "message", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ATTRIBUTE", "attribute", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_93() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_93_0(list);
    return new FileManDD.FileSchema("2006.93", "IMAGING EVENT AUDIT LOG", "^MAGV(2006.93,", List.copyOf(list));
  }

  private static void addFields_2006_931_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_931() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_931_0(list);
    return new FileManDD.FileSchema("2006.931", "IMAGING EVENT AUDITABLE ACTION", "^MAGV(2006.931,", List.copyOf(list));
  }

  private static void addFields_2006_941_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CREATED DATE/TIME", "createdDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "POINTER", "0", "2", "2006.9412", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "SUBTYPE", "subtype", "POINTER", "0", "3", "2006.9414", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "STATUS", "status", "POINTER", "0", "4", "2006.9413", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "LOCATION", "location", "POINTER", "1", "1", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "PRIORITY", "priority", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "CREATING USER", "creatingUser", "POINTER", "3", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "LAST UPDATED DATE/TIME", "lastUpdatedDateTime", "DATE_FM", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "LAST UPDATING USER", "lastUpdatingUser", "POINTER", "3", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "TAGS", "tags", "MULTIPLE", "4", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MESSAGE", "message", "WORD_PROCESSING", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CREATING APPLICATION", "creatingApplication", "POINTER", "3", "5", "2006.9193", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LAST UPDATING APPLICATION", "lastUpdatingApplication", "POINTER", "3", "6", "2006.9193", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "SC TRANSACTION ID", "scTransactionId", "STRING", "5", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_941() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_2006_941_0(list);
    return new FileManDD.FileSchema("2006.941", "MAG WORK ITEM", "^MAGV(2006.941,", List.copyOf(list));
  }

  private static void addFields_2006_9412_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACTIVE", "active", "SET_OF_CODES", "0", "2", "", List.of("0:NO", "1:YES"), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9412() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_9412_0(list);
    return new FileManDD.FileSchema("2006.9412", "WORKLIST", "^MAGV(2006.9412,", List.copyOf(list));
  }

  private static void addFields_2006_9413_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_9413() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_9413_0(list);
    return new FileManDD.FileSchema("2006.9413", "MAG WORK ITEM STATUS", "^MAGV(2006.9413,", List.copyOf(list));
  }

  private static void addFields_2006_9414_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_9414() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_2006_9414_0(list);
    return new FileManDD.FileSchema("2006.9414", "MAG WORK ITEM SUBTYPE", "^MAGV(2006.9414,", List.copyOf(list));
  }

  private static void addFields_2006_9421_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMPORT DATE/TIME", "importDateTime", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "IMPORT USER", "importUser", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "LOCATION", "location", "POINTER", "0", "3", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "PATIENT", "patient", "POINTER", "0", "4", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "STUDY ACCESSION NUMBER", "studyAccessionNumber", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "STUDY INSTANCE UID", "studyInstanceUid", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "STUDY PERFORMED LOCATION", "studyPerformedLocation", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "STUDY TYPE", "studyType", "SET_OF_CODES", "0", "8", "", List.of("RAD:RADIOLOGY", "CON:CONSULT"), false));
    list.add(new FileManDD.FieldSpec("8", "SERIES COUNT", "seriesCount", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "OBJECT COUNT", "objectCount", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "OBJECT REQUEST COUNT", "objectRequestCount", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "OBJECT FAIL COUNT", "objectFailCount", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "MEDIA LOG", "mediaLog", "POINTER", "0", "13", "2006.9422", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "MODALITY COUNTERS", "modalityCounters", "MULTIPLE", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9421() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(14);
    addFields_2006_9421_0(list);
    return new FileManDD.FileSchema("2006.9421", "MAGV IMPORT STUDY LOG", "^MAGV(2006.9421,", List.copyOf(list));
  }

  private static void addFields_2006_9422_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMPORT TIMESTAMP", "importTimestamp", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MEDIA IMPORTER", "mediaImporter", "POINTER", "0", "2", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "WORKSTATION", "workstation", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "MEDIA TYPE", "mediaType", "SET_OF_CODES", "0", "4", "", List.of("DIR:DIRECT IMPORT", "STG:STAGED MEDIA", "NET:NETWORK IMPORT", "DCM:DICOM CORRECT"), false));
    list.add(new FileManDD.FieldSpec("100", "VALIDATION STATUS", "validationStatus", "SET_OF_CODES", "VALID8", "1", "", List.of("0:VALID MEDIA", "1:INVALID MEDIA"), false));
    list.add(new FileManDD.FieldSpec("101", "VALIDATION MESSAGE", "validationMessage", "STRING", "VALID8", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9422() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_2006_9422_0(list);
    return new FileManDD.FileSchema("2006.9422", "MAGV IMPORT MEDIA LOG", "^MAGV(2006.9422,", List.copyOf(list));
  }

  private static void addFields_2006_9423_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MODPROC", "modproc", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SERVICE", "service", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_9423() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_9423_0(list);
    return new FileManDD.FileSchema("2006.9423", "MAGV IMPORT SERVICE", "^MAGV(2006.9423,", List.copyOf(list));
  }

  private static void addFields_2006_95_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "IMAGE ACCESS IEN", "imageAccessIen", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ACCESS TYPE", "accessType", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "IMAGE", "image", "POINTER", "0", "4", "2005", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "USER INTERFACE SOFTWARE", "userInterfaceSoftware", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "WORKSTATION", "workstation", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "ACCESS DATE/TIME", "accessDateTime", "DATE_FM", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PATIENT", "patient", "POINTER", "0", "8", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "IMAGE COUNT", "imageCount", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "SESSION", "session", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "DIVISION", "division", "POINTER", "0", "11", "4", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "ADDITIONAL DATA", "additionalData", "STRING", "100", "1", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_95() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(12);
    addFields_2006_95_0(list);
    return new FileManDD.FileSchema("2006.95", "IMAGE ACCESS LOG", "^MAG(2006.95,", List.copyOf(list));
  }

  private static void addFields_2006_96_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".001", "IMAGE FILE IEN", "imageFileIen", "NUMBER", " ", "", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".01", "CONVERTED BY", "convertedBy", "SET_OF_CODES", "0", "1", "", List.of("0:UNKNOWN", "1:PATCH 25", "2:PATCH 59"), true));
  }

  private static FileManDD.FileSchema buildSchema_2006_96() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_2006_96_0(list);
    return new FileManDD.FileSchema("2006.96", "IMAGE INDEX CONVERSION", "^MAGIXCVT(2006.96,", List.copyOf(list));
  }

  private static void addFields_2006_961_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "PATIENT", "patient", "POINTER", "0", "1", "2", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PRINT DATE", "printDate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "USER", "user", "POINTER", "0", "3", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "REASON FOR PRINT", "reasonForPrint", "STRING", "RFP", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "IMAGES PRINTED", "imagesPrinted", "MULTIPLE", "IMG", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_2006_961() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_2006_961_0(list);
    return new FileManDD.FileSchema("2006.961", "MULTI IMAGE PRINT", "^MAG(2006.961,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(2006.95) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double imageAccessIen,
      String accessType,
      String user,
      String image,
      String userInterfaceSoftware,
      String workstation,
      String accessDateTime,
      String patient,
      Double imageCount,
      Double session,
      String division,
      String additionalData,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "2006.95",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "8"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "10")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "11"),
          FileManDD.extractPiece(rawNodes.getOrDefault("100", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (imageAccessIen != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(imageAccessIen));
      if (accessType != null && !accessType.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, accessType);
      if (user != null && !user.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, user);
      if (image != null && !image.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, image);
      if (userInterfaceSoftware != null && !userInterfaceSoftware.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, userInterfaceSoftware);
      if (workstation != null && !workstation.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, workstation);
      if (accessDateTime != null && !accessDateTime.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, accessDateTime);
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, patient);
      if (imageCount != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, String.valueOf(imageCount));
      if (session != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, String.valueOf(session));
      if (division != null && !division.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, division);
      if (additionalData != null && !additionalData.isEmpty()) byNode.computeIfAbsent("100", k -> new LinkedHashMap<>()).put(1, additionalData);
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
      return new State(id, "MAG", 530, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("mag-530-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("mag-530-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("mag-530-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public MAG530Entity(EventSourcedEntityContext context) {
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

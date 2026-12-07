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
 *   Prefix: RMIM | Name: FUNCTIONAL INDEPENDENCE | ^DIC(9.4) IEN: 548 | Wave: 2
 *   Owned FileMan Files: 2 (2 with live ^DD schemas, 150 total ^DD fields) | Primary File: #783 (^RMIM(783,)
 *   Mapped RPCs: 19 | MUMPS Routines: 7
 */
@Component(id = "vista-rmim-548")
public class RMIM548Entity extends EventSourcedEntity<RMIM548Entity.State, RMIM548Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("783:^RMIM(783,", "783.9:^RMIM(783.9,");
  public static final List<String> MAPPED_RPCS = List.of("RMIM CONVERT DATE", "RMIM SEND EMAIL", "RMIM GET FORM", "RMIM GET CASES", "RMIM GET SELECTED CASE", "RMIM GET USER INFO", "RMIM GET DFN", "RMIM FIM PARAMETER", "RMIM GET PATIENT DME", "RMIM SAVE FSOD", "RMIM PATIENT LOOKUP", "RMIM PATIENT INFO", "RMIM AUTHOR LOOKUP", "RMIM LOCATION LOOKUP", "RMIM RESTRICTED RECORD", "RMIM VERSION");
  public static final String PRIMARY_FILE_NUM = "783";
  public static final int DD_FILES_TYPED = 2;
  public static final int DD_FIELDS_TYPED = 150;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("783", buildSchema_783());
    map.put("783.9", buildSchema_783_9());
    return Map.copyOf(map);
  }

  private static void addFields_783_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "ENTRY NUMBER", "entryNumber", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "SITE CASE NUMBER", "siteCaseNumber", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".03", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "PT ID", "ptId", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "PT DOB", "ptDob", "DATE_FM", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "FACILITY CODE", "facilityCode", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".07", "TYPE OF CARE", "typeOfCare", "SET_OF_CODES", "0", "7", "", List.of("1:CONTINUUM OF CARE", "2:ACUTE", "3:SUBACUTE"), false));
    list.add(new FileManDD.FieldSpec(".08", "IMPAIRMENT GROUP", "impairmentGroup", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".09", "ONSET DATE", "onsetDate", "DATE_FM", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".1", "ADMIT DATE", "admitDate", "DATE_FM", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".11", "DISCHARGE DATE", "dischargeDate", "DATE_FM", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".12", "EDIT DATE", "editDate", "DATE_FM", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".13", "XMIT DATE", "xmitDate", "DATE_FM", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".14", "OP CODE", "opCode", "SET_OF_CODES", "0", "14", "", List.of("A:ADD", "E:EDIT", "D:DELETE"), false));
    list.add(new FileManDD.FieldSpec(".15", "READY FOR XMIT", "readyForXmit", "SET_OF_CODES", "0", "15", "", List.of("0:NO", "1:YES"), false));
    list.add(new FileManDD.FieldSpec(".16", "PROG NOTE IEN", "progNoteIen", "POINTER", "0", "16", "8925", List.of(), false));
    list.add(new FileManDD.FieldSpec(".17", "EMAIL ID", "emailId", "POINTER", "0", "17", "3.9", List.of(), false));
    list.add(new FileManDD.FieldSpec(".2", "AUSTIN STATUS", "austinStatus", "SET_OF_CODES", "9", "1", "", List.of("0:ACK", "1:ERR"), false));
    list.add(new FileManDD.FieldSpec(".21", "ERROR DESCRIPTION", "errorDescription", "STRING", "9", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.01", "STREET", "street", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.02", "CITY", "city", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.03", "STATE", "state", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.04", "POSTAL CODE", "postalCode", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.05", "TELEPHONE", "telephone", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.06", "GENDER CODE", "genderCode", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.07", "ETHNIC CODE", "ethnicCode", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.08", "MARITAL CODE", "maritalCode", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.09", "ACTIVE MIL IND", "activeMilInd", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.01", "ADMIT CLASS", "admitClass", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.03", "INTERRUPTION CODE", "interruptionCode", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.04", "TRANSFER 1 DATE", "transfer1Date", "DATE_FM", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.05", "RETURN 1 DATE", "return1Date", "DATE_FM", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.06", "TRANSFER 2 DATE", "transfer2Date", "DATE_FM", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.07", "RETURN 2 DATE", "return2Date", "DATE_FM", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.08", "TRANSFER 3 DATE", "transfer3Date", "DATE_FM", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.09", "RETURN 3 DATE", "return3Date", "DATE_FM", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.11", "ASIA CODE", "asiaCode", "STRING", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.01", "A EAT", "aEat", "STRING", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.02", "A GROOM", "aGroom", "STRING", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.03", "A BATH", "aBath", "STRING", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.04", "A DRESS UP", "aDressUp", "STRING", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.05", "A DRESS LO", "aDressLo", "STRING", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.06", "A TOILET", "aToilet", "STRING", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.07", "A BLADDER", "aBladder", "STRING", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.08", "A BOWEL", "aBowel", "STRING", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.09", "A TRANS CHAIR", "aTransChair", "STRING", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.1", "A TRANS TOILET", "aTransToilet", "STRING", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.11", "A TRANS TUB", "aTransTub", "STRING", "4", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.12", "A LOCOM WALK", "aLocomWalk", "STRING", "4", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.13", "A LOCOM STAIR", "aLocomStair", "STRING", "4", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.14", "A COMPREHEND", "aComprehend", "STRING", "4", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.15", "A EXPRESS", "aExpress", "STRING", "4", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.16", "A INTERACT", "aInteract", "STRING", "4", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.17", "A PROBLEM", "aProblem", "STRING", "4", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.18", "A MEMORY", "aMemory", "STRING", "4", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.19", "A WALK MODE", "aWalkMode", "STRING", "4", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.2", "A COMPREHEND MODE", "aComprehendMode", "STRING", "4", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.21", "A EXPRESS MODE", "aExpressMode", "STRING", "4", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.01", "D EAT", "dEat", "STRING", "5", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.02", "D GROOM", "dGroom", "STRING", "5", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.03", "D BATH", "dBath", "STRING", "5", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.04", "D DRESS UP", "dDressUp", "STRING", "5", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.05", "D DRESS LO", "dDressLo", "STRING", "5", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.06", "D TOILET", "dToilet", "STRING", "5", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.07", "D BLADDER", "dBladder", "STRING", "5", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.08", "D BOWEL", "dBowel", "STRING", "5", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.09", "D TRANS CHAIR", "dTransChair", "STRING", "5", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.1", "D TRANS TOILET", "dTransToilet", "STRING", "5", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.11", "D TRANS TUB", "dTransTub", "STRING", "5", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.12", "D LOCOM WALK", "dLocomWalk", "STRING", "5", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.13", "D LOCOM STAIR", "dLocomStair", "STRING", "5", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.14", "D COMPREHEND", "dComprehend", "STRING", "5", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.15", "D EXPRESS", "dExpress", "STRING", "5", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.16", "D INTERACT", "dInteract", "STRING", "5", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.17", "D PROBLEM", "dProblem", "STRING", "5", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.18", "D MEMORY", "dMemory", "STRING", "5", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.19", "D WALK MODE", "dWalkMode", "STRING", "5", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.2", "D COMPREHEND MODE", "dComprehendMode", "STRING", "5", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5.21", "D EXPRESS MODE", "dExpressMode", "STRING", "5", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.01", "I EAT", "iEat", "STRING", "6", "1", "", List.of(), false));
  }

  private static void addFields_783_1(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec("6.02", "I GROOM", "iGroom", "STRING", "6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.03", "I BATH", "iBath", "STRING", "6", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.04", "I DRESS UP", "iDressUp", "STRING", "6", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.05", "I DRESS LO", "iDressLo", "STRING", "6", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.06", "I TOILET", "iToilet", "STRING", "6", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.07", "I BLADDER", "iBladder", "STRING", "6", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.08", "I BOWEL", "iBowel", "STRING", "6", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.09", "I TRANS CHAIR", "iTransChair", "STRING", "6", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.1", "I TRANS TOILET", "iTransToilet", "STRING", "6", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.11", "I TRANS TUB", "iTransTub", "STRING", "6", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.12", "I LOCOM WALK", "iLocomWalk", "STRING", "6", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.13", "I LOCOM STAIR", "iLocomStair", "STRING", "6", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.14", "I COMPREHEND", "iComprehend", "STRING", "6", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.15", "I EXPRESS", "iExpress", "STRING", "6", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.16", "I INTERACT", "iInteract", "STRING", "6", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.17", "I PROBLEM", "iProblem", "STRING", "6", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.18", "I MEMORY", "iMemory", "STRING", "6", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.19", "I WALK MODE", "iWalkMode", "STRING", "6", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.2", "I COMPREHEND MODE", "iComprehendMode", "STRING", "6", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6.21", "I EXPRESS MODE", "iExpressMode", "STRING", "6", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.01", "F EAT", "fEat", "STRING", "7", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.02", "F GROOM", "fGroom", "STRING", "7", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.03", "F BATH", "fBath", "STRING", "7", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.04", "F DRESS UP", "fDressUp", "STRING", "7", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.05", "F DRESS LO", "fDressLo", "STRING", "7", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.06", "F TOILET", "fToilet", "STRING", "7", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.07", "F BLADDER", "fBladder", "STRING", "7", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.08", "F BOWEL", "fBowel", "STRING", "7", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.09", "F TRANS CHAIR", "fTransChair", "STRING", "7", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.1", "F TRANS TOILET", "fTransToilet", "STRING", "7", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.11", "F TRANS TUB", "fTransTub", "STRING", "7", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.12", "F LOCOM WALK", "fLocomWalk", "STRING", "7", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.13", "F LOCOM STAIR", "fLocomStair", "STRING", "7", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.14", "F COMPREHEND", "fComprehend", "STRING", "7", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.15", "F EXPRESS", "fExpress", "STRING", "7", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.16", "F INTERACT", "fInteract", "STRING", "7", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.17", "F PROBLEM", "fProblem", "STRING", "7", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.18", "F MEMORY", "fMemory", "STRING", "7", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.19", "F WALK MODE", "fWalkMode", "STRING", "7", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.2", "F COMPREHEND MODE", "fComprehendMode", "STRING", "7", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7.21", "F EXPRESS MODE", "fExpressMode", "STRING", "7", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.01", "G EAT", "gEat", "STRING", "8", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.02", "G GROOM", "gGroom", "STRING", "8", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.03", "G BATH", "gBath", "STRING", "8", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.04", "G DRESS UP", "gDressUp", "STRING", "8", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.05", "G DRESS LO", "gDressLo", "STRING", "8", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.06", "G TOILET", "gToilet", "STRING", "8", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.07", "G BLADDER", "gBladder", "STRING", "8", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.08", "G BOWEL", "gBowel", "STRING", "8", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.09", "G TRANS CHAIR", "gTransChair", "STRING", "8", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.1", "G TRANS TOILET", "gTransToilet", "STRING", "8", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.11", "G TRANS TUB", "gTransTub", "STRING", "8", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.12", "G LOCOM WALK", "gLocomWalk", "STRING", "8", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.13", "G LOCOM STAIR", "gLocomStair", "STRING", "8", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.14", "G COMPREHEND", "gComprehend", "STRING", "8", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.15", "G EXPRESS", "gExpress", "STRING", "8", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.16", "G INTERACT", "gInteract", "STRING", "8", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.17", "G PROBLEM", "gProblem", "STRING", "8", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.18", "G MEMORY", "gMemory", "STRING", "8", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.19", "G WALK MODE", "gWalkMode", "STRING", "8", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.2", "G COMPREHEND MODE", "gComprehendMode", "STRING", "8", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8.21", "G EXPRESS MODE", "gExpressMode", "STRING", "8", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("100", "NOTE", "note", "WORD_PROCESSING", "100", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_783() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(143);
    addFields_783_0(list);
    addFields_783_1(list);
    return new FileManDD.FileSchema("783", "FUNCTIONAL INDEPENDENCE MEASUREMENT RECORD", "^RMIM(783,", List.copyOf(list));
  }

  private static void addFields_783_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "FACILITY NAME", "facilityName", "POINTER", "0", "1", "4", List.of(), true));
    list.add(new FileManDD.FieldSpec(".02", "HIGHEST CASE NUMBER", "highestCaseNumber", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".03", "MAIL GROUP", "mailGroup", "POINTER", "0", "3", "3.8", List.of(), false));
    list.add(new FileManDD.FieldSpec(".04", "FSOD NOTE TITLE", "fsodNoteTitle", "POINTER", "0", "4", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".05", "NON FSOD NOTE TITLE", "nonFsodNoteTitle", "POINTER", "0", "5", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec(".06", "CONSULT TITLE", "consultTitle", "POINTER", "0", "6", "8925.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FACILITY CODE", "facilityCode", "MULTIPLE", "10", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_783_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_783_9_0(list);
    return new FileManDD.FileSchema("783.9", "FUNCTIONAL INDEPENDENCE MEASUREMENT PARAMETER", "^RMIM(783.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(783) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      Double entryNumber,
      Double siteCaseNumber,
      String patient,
      String ptId,
      String ptDob,
      String facilityCode,
      String typeOfCare,
      String impairmentGroup,
      String onsetDate,
      String admitDate,
      String dischargeDate,
      String editDate,
      String xmitDate,
      String opCode,
      String readyForXmit,
      String progNoteIen,
      String emailId,
      String austinStatus,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "783",
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2")),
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
          FileManDD.extractPiece(rawNodes.getOrDefault("9", ""), "1"),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (entryNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, String.valueOf(entryNumber));
      if (siteCaseNumber != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, String.valueOf(siteCaseNumber));
      if (patient != null && !patient.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, patient);
      if (ptId != null && !ptId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, ptId);
      if (ptDob != null && !ptDob.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, ptDob);
      if (facilityCode != null && !facilityCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, facilityCode);
      if (typeOfCare != null && !typeOfCare.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, typeOfCare);
      if (impairmentGroup != null && !impairmentGroup.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(8, impairmentGroup);
      if (onsetDate != null && !onsetDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(9, onsetDate);
      if (admitDate != null && !admitDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(10, admitDate);
      if (dischargeDate != null && !dischargeDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(11, dischargeDate);
      if (editDate != null && !editDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(12, editDate);
      if (xmitDate != null && !xmitDate.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(13, xmitDate);
      if (opCode != null && !opCode.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(14, opCode);
      if (readyForXmit != null && !readyForXmit.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(15, readyForXmit);
      if (progNoteIen != null && !progNoteIen.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(16, progNoteIen);
      if (emailId != null && !emailId.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(17, emailId);
      if (austinStatus != null && !austinStatus.isEmpty()) byNode.computeIfAbsent("9", k -> new LinkedHashMap<>()).put(1, austinStatus);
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
      return new State(id, "RMIM", 548, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("rmim-548-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("rmim-548-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("rmim-548-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public RMIM548Entity(EventSourcedEntityContext context) {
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

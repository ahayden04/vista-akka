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
 *   Prefix: FH | Name: DIETETICS | ^DIC(9.4) IEN: 119 | Wave: 2
 *   Owned FileMan Files: 47 (47 with live ^DD schemas, 677 total ^DD fields) | Primary File: #112 (^FHNU()
 *   Mapped RPCs: 0 | MUMPS Routines: 636
 */
@Component(id = "vista-fh-119")
public class FH119Entity extends EventSourcedEntity<FH119Entity.State, FH119Entity.Event> {

  public static final List<String> OWNED_FILEMAN_FILES = List.of("111:^FH(111,", "111.1:^FH(111.1,", "112:^FHNU(", "112.2:^FH(112.2,", "112.6:^FHUM(", "113:^FHING(", "113.1:^FH(113.1,", "113.2:^FH(113.2,", "114:^FH(114,", "114.1:^FH(114.1,", "114.2:^FH(114.2,", "114.3:^FH(114.3,", "114.4:^FH(114.4,", "115:^FHPT(", "115.2:^FH(115.2,", "115.3:^FH(115.3,");
  public static final List<String> MAPPED_RPCS = List.of();
  public static final String PRIMARY_FILE_NUM = "112";
  public static final int DD_FILES_TYPED = 47;
  public static final int DD_FIELDS_TYPED = 677;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
    map.put("111", buildSchema_111());
    map.put("111.1", buildSchema_111_1());
    map.put("112", buildSchema_112());
    map.put("112.2", buildSchema_112_2());
    map.put("112.6", buildSchema_112_6());
    map.put("113", buildSchema_113());
    map.put("113.1", buildSchema_113_1());
    map.put("113.2", buildSchema_113_2());
    map.put("114", buildSchema_114());
    map.put("114.1", buildSchema_114_1());
    map.put("114.2", buildSchema_114_2());
    map.put("114.3", buildSchema_114_3());
    map.put("114.4", buildSchema_114_4());
    map.put("115", buildSchema_115());
    map.put("115.2", buildSchema_115_2());
    map.put("115.3", buildSchema_115_3());
    map.put("115.4", buildSchema_115_4());
    map.put("115.5", buildSchema_115_5());
    map.put("115.6", buildSchema_115_6());
    map.put("115.7", buildSchema_115_7());
    map.put("116", buildSchema_116());
    map.put("116.1", buildSchema_116_1());
    map.put("116.2", buildSchema_116_2());
    map.put("116.3", buildSchema_116_3());
    map.put("117", buildSchema_117());
    map.put("117.024", buildSchema_117_024());
    map.put("117.0241", buildSchema_117_0241());
    map.put("117.0243", buildSchema_117_0243());
    map.put("117.1", buildSchema_117_1());
    map.put("117.2", buildSchema_117_2());
    map.put("117.3", buildSchema_117_3());
    map.put("117.4", buildSchema_117_4());
    map.put("118", buildSchema_118());
    map.put("118.1", buildSchema_118_1());
    map.put("118.2", buildSchema_118_2());
    map.put("118.3", buildSchema_118_3());
    map.put("119", buildSchema_119());
    map.put("119.1", buildSchema_119_1());
    map.put("119.4", buildSchema_119_4());
    map.put("119.5", buildSchema_119_5());
    map.put("119.6", buildSchema_119_6());
    map.put("119.71", buildSchema_119_71());
    map.put("119.72", buildSchema_119_72());
    map.put("119.73", buildSchema_119_73());
    map.put("119.74", buildSchema_119_74());
    map.put("119.8", buildSchema_119_8());
    map.put("119.9", buildSchema_119_9());
    return Map.copyOf(map);
  }

  private static void addFields_111_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "ASK EXPIRATION DATE?", "askExpirationDate", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "DIET PRECEDENCE", "dietPrecedence", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PRODUCTION DIET", "productionDiet", "POINTER", "0", "5", "116.2", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "BULLETIN CLINICIAN?", "bulletinClinician", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("6", "ABBREVIATED LABEL", "abbreviatedLabel", "STRING", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ALTERNATE NAME", "alternateName", "MULTIPLE", "AN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_111() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_111_0(list);
    return new FileManDD.FileSchema("111", "DIETS", "^FH(111,", List.copyOf(list));
  }

  private static void addFields_111_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DIET1", "diet1", "POINTER", "0", "2", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DIET2", "diet2", "POINTER", "0", "3", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DIET3", "diet3", "POINTER", "0", "4", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "DIET4", "diet4", "POINTER", "0", "5", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DIET5", "diet5", "POINTER", "0", "6", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRODUCTION DIET", "productionDiet", "POINTER", "0", "7", "116.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BREAKFAST MODIFICATIONS", "breakfastModifications", "MULTIPLE", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "ASSOCIATED STANDING ORDERS (B)", "associatedStandingOrdersB", "MULTIPLE", "BS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "NOON MODIFICATIONS", "noonModifications", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "ASSOCIATED STANDING ORDERS (N)", "associatedStandingOrdersN", "MULTIPLE", "NS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "EVENING MODIFICATIONS", "eveningModifications", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "ASSOCIATED STANDING ORDERS (E)", "associatedStandingOrdersE", "MULTIPLE", "ES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "ASSOCIATED SF MENU", "associatedSfMenu", "POINTER", "0", "8", "118.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "DIET RESTRICTION", "dietRestriction", "MULTIPLE", "RES", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_111_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_111_1_0(list);
    return new FileManDD.FileSchema("111.1", "DIET PATTERNS", "^FH(111.1,", List.copyOf(list));
  }

  private static void addFields_112_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "COMMON UNITS", "commonUnits", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "GRAMS/COMMON UNIT", "gramsCommonUnit", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ORIGINAL NAME ON QUICK LIST?", "originalNameOnQuickList", "SET_OF_CODES", ".6", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4.2", "ALTERNATE NAME", "alternateName", "STRING", ".6", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.4", "ALT NAME QUICK LIST?", "altNameQuickList", "SET_OF_CODES", ".6", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "% AS PURCHASED", "asPurchased", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "EDITABLE?", "editable", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "TYPE", "type", "SET_OF_CODES", "0", "7", "", List.of("E:EDIBLE", "R:RAW/RARE", "X:RECIPE"), false));
    list.add(new FileManDD.FieldSpec("11", "PROTEIN; GM/100G", "proteinGm100g", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "LIPIDS; GM/100G", "lipidsGm100g", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CARBOHYDRATE; GM/100G", "carbohydrateGm100g", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "FOOD ENERGY; KCAL/100G", "foodEnergyKcal100g", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "WATER; GM/100G", "waterGm100g", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CALCIUM; MG/100G", "calciumMg100g", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "IRON; MG/100G", "ironMg100g", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "MAGNESIUM; MG/100G", "magnesiumMg100g", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "PHOSPHORUS; MG/100G", "phosphorusMg100g", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "POTASSIUM; MG/100G", "potassiumMg100g", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "SODIUM; MG/100G", "sodiumMg100g", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "ZINC; MG/100G", "zincMg100g", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "COPPER; MG/100G", "copperMg100g", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "MANGANESE; MG/100G", "manganeseMg100g", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "ALPHA TOCOPHEROL; MG/100G", "alphaTocopherolMg100g", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "VITAMIN A; IU/100G", "vitaminAIu100g", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ASCORBIC ACID; MG/100G", "ascorbicAcidMg100g", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "THIAMIN; MG/100G", "thiaminMg100g", "NUMBER", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "RIBOFLAVIN; MG/100G", "riboflavinMg100g", "NUMBER", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "NIACIN; MG/100G", "niacinMg100g", "NUMBER", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "PANTOTHENIC ACID; MG/100G", "pantothenicAcidMg100g", "NUMBER", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "VITAMIN B6; MG/100G", "vitaminB6Mg100g", "NUMBER", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "FOLATE; MCG/100G", "folateMcg100g", "NUMBER", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "VITAMIN B12; MCG/100G", "vitaminB12Mcg100g", "NUMBER", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "LINOLEIC ACID; GM/100G", "linoleicAcidGm100g", "NUMBER", "2", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "LINOLENIC ACID; GM/100G", "linolenicAcidGm100g", "NUMBER", "2", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "CHOLESTEROL; MG/100G", "cholesterolMg100g", "NUMBER", "2", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "SATURATED FAT; GM/100G", "saturatedFatGm100g", "NUMBER", "2", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "MONOUNSATURATED FAT; GM/100G", "monounsaturatedFatGm100g", "NUMBER", "2", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "POLYUNSATURATED FAT; GM/100G", "polyunsaturatedFatGm100g", "NUMBER", "2", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "VITAMIN A; RE/100G", "vitaminARe100g", "NUMBER", "2", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "ASH; GM/100G", "ashGm100g", "NUMBER", "2", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "ALCOHOL; GM/100G", "alcoholGm100g", "NUMBER", "2", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "CAFFEINE; MG/100G", "caffeineMg100g", "NUMBER", "2", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "TOTAL DIETARY FIBER; GM/100G", "totalDietaryFiberGm100g", "NUMBER", "2", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "TOTAL TOCOPHEROL; MG/100G", "totalTocopherolMg100g", "NUMBER", "2", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "TRYPTOPHAN; GM/100G", "tryptophanGm100g", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "THREONINE; GM/100G", "threonineGm100g", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "ISOLEUCINE; GM/100G", "isoleucineGm100g", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "LEUCINE; GM/100G", "leucineGm100g", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "LYSINE; GM/100G", "lysineGm100g", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "METHIONINE; GM/100G", "methionineGm100g", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "CYSTINE; GM/100G", "cystineGm100g", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "PHENYLALANINE; GM/100G", "phenylalanineGm100g", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "TYROSINE; GM/100G", "tyrosineGm100g", "NUMBER", "3", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "VALINE; GM/100G", "valineGm100g", "NUMBER", "3", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "ARGININE; GM/100G", "arginineGm100g", "NUMBER", "3", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "HISTIDINE; GM/100G", "histidineGm100g", "NUMBER", "3", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "ALANINE; GM/100G", "alanineGm100g", "NUMBER", "3", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "ASPARTIC ACID; GM/100G", "asparticAcidGm100g", "NUMBER", "3", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "GLUTAMIC ACID; GM/100G", "glutamicAcidGm100g", "NUMBER", "3", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "GLYCINE; GM/100G", "glycineGm100g", "NUMBER", "3", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("67", "PROLINE; GM/100G", "prolineGm100g", "NUMBER", "3", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("68", "SERINE; GM/100G", "serineGm100g", "NUMBER", "3", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "CAPRIC ACID; GM/100G", "capricAcidGm100g", "NUMBER", "4", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "LAURIC ACID; GM/100G", "lauricAcidGm100g", "NUMBER", "4", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "MYRISTIC ACID; GM/100G", "myristicAcidGm100g", "NUMBER", "4", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PALMITIC ACID; GM/100G", "palmiticAcidGm100g", "NUMBER", "4", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "PALMITOLEIC ACID; GM/100G", "palmitoleicAcidGm100g", "NUMBER", "4", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "STEARIC ACID; GM/100G", "stearicAcidGm100g", "NUMBER", "4", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "OLEIC ACID; GM/100G", "oleicAcidGm100g", "NUMBER", "4", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "ARACHIDONIC ACID; GM/100G", "arachidonicAcidGm100g", "NUMBER", "4", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "VITAMIN K; MCG/100G", "vitaminKMcg100g", "NUMBER", "4", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "SELENIUM; MCG/100G", "seleniumMcg100g", "NUMBER", "4", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("98", "SOURCE OF DATA", "sourceOfData", "STRING", "20", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_112() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(76);
    addFields_112_0(list);
    return new FileManDD.FileSchema("112", "FOOD NUTRIENTS", "^FHNU(", List.copyOf(list));
  }

  private static void addFields_112_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "MNEMONIC", "mnemonic", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "PROTEIN GM.", "proteinGm", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VITAMIN A RE", "vitaminARe", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VITAMIN E MG", "vitaminEMg", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "VITAMIN C MG", "vitaminCMg", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "THIAMIN MG", "thiaminMg", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "RIBOFLAVIN MG", "riboflavinMg", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NIACIN MG", "niacinMg", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "VITAMIN B6 MG", "vitaminB6Mg", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "FOLATE MCG", "folateMcg", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "VITAMIN B12 MCG", "vitaminB12Mcg", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CALCIUM MG", "calciumMg", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "PHOSPHORUS MG", "phosphorusMg", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "MAGNESIUM MG", "magnesiumMg", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "IRON MG", "ironMg", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "ZINC MG", "zincMg", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "PANTOTHENIC ACID MG", "pantothenicAcidMg", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "COPPER MG", "copperMg", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "MANGANESE MG", "manganeseMg", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "SODIUM MG", "sodiumMg", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "POTASSIUM MG", "potassiumMg", "NUMBER", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "BIOTIN MCG", "biotinMcg", "NUMBER", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "SELENIUM MCG", "seleniumMcg", "NUMBER", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "CHOLINE MG", "cholineMg", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "VITAMIN D MCG", "vitaminDMcg", "NUMBER", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "FLUORIDE MG", "fluorideMg", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "VITAMIN K MCG", "vitaminKMcg", "NUMBER", "1", "26", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_112_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_112_2_0(list);
    return new FileManDD.FileSchema("112.2", "DRI VALUES", "^FH(112.2,", List.copyOf(list));
  }

  private static void addFields_112_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".6", "UNITS", "units", "SET_OF_CODES", "0", "2", "", List.of("C:COMMON", "G:GRAMS"), true));
    list.add(new FileManDD.FieldSpec(".7", "DATE ENTERED", "dateEntered", "DATE_FM", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec(".8", "USER", "user", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("1", "DAY NUMBER", "dayNumber", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "RECIPE MENU?", "recipeMenu", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_112_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_112_6_0(list);
    return new FileManDD.FileSchema("112.6", "USER MENU", "^FHUM(", List.copyOf(list));
  }

  private static void addFields_113_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SUPPLY DESCRIPTION", "supplyDescription", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "STOCK NUMBER", "stockNumber", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "VENDOR", "vendor", "POINTER", "0", "4", "113.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "UNIT OF PURCHASE (U/P)", "unitOfPurchaseUP", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "DIETETIC UNIT OF ISSUE", "dieteticUnitOfIssue", "POINTER", "0", "6", "119.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("6", "ORDERING MULTIPLE (OF U/P)", "orderingMultipleOfUP", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "NO. OF ISSUE UNITS IN A U/P", "noOfIssueUnitsInAUP", "NUMBER", "0", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "PRICE/UNIT OF PURCHASE", "priceUnitOfPurchase", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "REORDER LEVEL (IN U/P)", "reorderLevelInUP", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ON HAND (IN U/P)", "onHandInUP", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "STORAGE LOCATION", "storageLocation", "POINTER", "0", "12", "113.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "FOOD GROUP", "foodGroup", "NUMBER", "0", "13", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("23", "RECIPE UNIT", "recipeUnit", "SET_OF_CODES", "0", "16", "", List.of("LB:LB", "GAL:GAL", "EACH:EACH"), true));
    list.add(new FileManDD.FieldSpec("24", "# OF REC UNITS/ISSUE UNIT", "ofRecUnitsIssueUnit", "NUMBER", "0", "17", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("25", "INVENTORY?", "inventory", "SET_OF_CODES", "0", "19", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("26", "THAW DAYS", "thawDays", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "NUTRIENT DATA REFERENCE", "nutrientDataReference", "POINTER", "0", "21", "112", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "WEIGHT OF RECIPE UNIT IN LBS.", "weightOfRecipeUnitInLbs", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "DATE COST LAST UPDATED", "dateCostLastUpdated", "DATE_FM", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "DATE QOH LAST UPDATED", "dateQohLastUpdated", "DATE_FM", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "MASTER ITEM #", "masterItem", "POINTER", "0", "25", "441", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_113() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(23);
    addFields_113_0(list);
    return new FileManDD.FileSchema("113", "INGREDIENT", "^FHING(", List.copyOf(list));
  }

  private static void addFields_113_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRINT ORDER", "printOrder", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_113_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_113_1_0(list);
    return new FileManDD.FileSchema("113.1", "STORAGE LOCATION", "^FH(113.1,", List.copyOf(list));
  }

  private static void addFields_113_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "1ST ADDRESS LINE", "f1_1stAddressLine", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "2ND ADDRESS LINE", "f2_2ndAddressLine", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "3RD ADDRESS LINE", "f3_3rdAddressLine", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CITY, STATE ZIP", "cityStateZip", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "CONTACT", "contact", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "TELEPHONE", "telephone", "STRING", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_113_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_113_2_0(list);
    return new FileManDD.FileSchema("113.2", "FH VENDOR", "^FH(113.2,", List.copyOf(list));
  }

  private static void addFields_114_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "INGREDIENT", "ingredient", "MULTIPLE", "I", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("1.5", "EMBEDDED RECIPE", "embeddedRecipe", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NUMBER OF PORTIONS", "numberOfPortions", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "PORTION SIZE", "portionSize", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "PREPARATION TIME", "preparationTime", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "EQUIPMENT", "equipment", "MULTIPLE", "E", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "SERVING UTENSIL", "servingUtensil", "POINTER", "0", "6", "114.3", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "DEFAULT CATEGORY", "defaultCategory", "POINTER", "0", "7", "114.1", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "SYNONYM", "synonym", "STRING", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "# DAYS PRE-PREP", "daysPrePrep", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "PRINT RECIPE", "printRecipe", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "PRE-PREP STATE", "prePrepState", "SET_OF_CODES", "0", "11", "", List.of("M:MIX", "D:DEHYDRATED", "F:FROZEN", "C:CANNED", "X:CONCENTRATED", "S:SCRATCH", "I:IND/R-T-S", "P:PARTIALLY PREP", "R:R-T-S"), false));
    list.add(new FileManDD.FieldSpec("12", "PREPARATION AREA", "preparationArea", "POINTER", "0", "12", "114.2", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DIRECTIONS", "directions", "WORD_PROCESSING", "X", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "Z", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "COST/PORTION", "costPortion", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "ASSOCIATED NUTRIENT ANALYSIS", "associatedNutrientAnalysis", "POINTER", "0", "14", "112", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "DIABETIC EXCHANGE", "diabeticExchange", "MULTIPLE", "DBX", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_114() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(19);
    addFields_114_0(list);
    return new FileManDD.FileSchema("114", "RECIPE", "^FH(114,", List.copyOf(list));
  }

  private static void addFields_114_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "MEAL PRINT ORDER", "mealPrintOrder", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_114_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_114_1_0(list);
    return new FileManDD.FileSchema("114.1", "RECIPE CATEGORY", "^FH(114.1,", List.copyOf(list));
  }

  private static void addFields_114_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRINT ORDER", "printOrder", "NUMBER", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_114_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_114_2_0(list);
    return new FileManDD.FileSchema("114.2", "PREPARATION AREA", "^FH(114.2,", List.copyOf(list));
  }

  private static void addFields_114_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_114_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_114_3_0(list);
    return new FileManDD.FileSchema("114.3", "SERVING UTENSIL", "^FH(114.3,", List.copyOf(list));
  }

  private static void addFields_114_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_114_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_114_4_0(list);
    return new FileManDD.FileSchema("114.4", "EQUIPMENT", "^FH(114.4,", List.copyOf(list));
  }

  private static void addFields_115_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADMISSION", "admission", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "FOOD PREFERENCES", "foodPreferences", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "NUTRITION ASSESSMENT", "nutritionAssessment", "MULTIPLE", "N", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "NUTRITION STATUS", "nutritionStatus", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "PATIENT", "patient", "POINTER", "0", "3", "2", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "NEW PERSON", "newPerson", "POINTER", "0", "4", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "RECURRING MEALS", "recurringMeals", "MULTIPLE", "OP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "SPECIAL MEALS", "specialMeals", "MULTIPLE", "SM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "GUEST MEALS", "guestMeals", "MULTIPLE", "GM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "ISOLATION/PRECAUTION (OUTPT)", "isolationPrecautionOutpt", "POINTER", "0", "5", "119.4", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "IP OE/RR ORDER (OUTPT)", "ipOeRrOrderOutpt", "POINTER", "0", "6", "100", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "ALERT", "alert", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "BREAKFAST FLAG", "breakfastFlag", "STRING", "22", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.1", "NOON", "noon", "STRING", "22", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22.2", "EVENING FLAG", "eveningFlag", "STRING", "22", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_115_0(list);
    return new FileManDD.FileSchema("115", "NUTRITION PERSON", "^FHPT(", List.copyOf(list));
  }

  private static void addFields_115_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LIKE OR DISLIKE", "likeOrDislike", "SET_OF_CODES", "0", "2", "", List.of("L:LIKE", "D:DISLIKE"), true));
    list.add(new FileManDD.FieldSpec("3", "RECIPE", "recipe", "POINTER", "0", "4", "114", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EXCLUDED RECIPES", "excludedRecipes", "MULTIPLE", "X", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "BREAD/BEVERAGE DEFAULT?", "breadBeverageDefault", "SET_OF_CODES", "0", "5", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "MEALS", "meals", "STRING", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "GMR ALLERGIES", "gmrAllergies", "MULTIPLE", "ALG", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "SYNONYM", "synonym", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "EXCLUDE EMBEDDED RECIPES?", "excludeEmbeddedRecipes", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_115_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(10);
    addFields_115_2_0(list);
    return new FileManDD.FileSchema("115.2", "FOOD PREFERENCES", "^FH(115.2,", List.copyOf(list));
  }

  private static void addFields_115_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_115_3_0(list);
    return new FileManDD.FileSchema("115.3", "NUTRITION CLASSIFICATION", "^FH(115.3,", List.copyOf(list));
  }

  private static void addFields_115_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CATEGORY", "category", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "STATUS TEXT (U/L CASE)", "statusTextULCase", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_115_4_0(list);
    return new FileManDD.FileSchema("115.4", "NUTRITION STATUS", "^FH(115.4,", List.copyOf(list));
  }

  private static void addFields_115_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("101", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_115_5_0(list);
    return new FileManDD.FileSchema("115.5", "DIETETIC NUTRITION PLAN", "^FH(115.5,", List.copyOf(list));
  }

  private static void addFields_115_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "INITIAL TIME", "initialTime", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "FOLLOW-UP TIME", "followUpTime", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ASK EVENT LOCATION?", "askEventLocation", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("5", "INDIVIDUAL/GROUP/BOTH", "individualGroupBoth", "SET_OF_CODES", "0", "6", "", List.of("I:INDIVIDUAL", "G:GROUP", "B:BOTH"), false));
    list.add(new FileManDD.FieldSpec("6", "ASK PATIENT NAME(S)?", "askPatientNameS", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "ASK # COLLATERALS", "askCollaterals", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "ASK FOR PATIENT COMMENT?", "askForPatientComment", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "CATEGORY", "category", "SET_OF_CODES", "0", "2", "", List.of("S:Screening", "A:Assessment", "E:Pat. Education", "C:Community", "N:Nutrition Inv.", "F:Food Svc.", "X:Administrative"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "IDENT NUMBER", "identNumber", "NUMBER", "0", "10", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(11);
    addFields_115_6_0(list);
    return new FileManDD.FileSchema("115.6", "ENCOUNTER TYPES", "^FH(115.6,", List.copyOf(list));
  }

  private static void addFields_115_7_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME OF ENCOUNTER", "dateTimeOfEncounter", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "CLINICIAN", "clinician", "POINTER", "0", "3", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ENCOUNTER TYPE", "encounterType", "POINTER", "0", "4", "115.6", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "EVENT LOCATION", "eventLocation", "POINTER", "0", "5", "44", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "INITIAL/FOLLOWUP", "initialFollowup", "SET_OF_CODES", "0", "7", "", List.of("I:INITIAL", "F:FOLLOWUP"), false));
    list.add(new FileManDD.FieldSpec("6", "TIME UNITS", "timeUnits", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "GROUP/INDIVIDUAL", "groupIndividual", "SET_OF_CODES", "0", "9", "", List.of("G:GROUP", "I:INDIVIDUAL"), false));
    list.add(new FileManDD.FieldSpec("8", "GROUP SIZE", "groupSize", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "EVENT COMMENT", "eventComment", "STRING", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COMMUNICATIONS OFFICE", "communicationsOffice", "POINTER", "0", "6", "119.73", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "PATIENT", "patient", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("101", "ENTERING CLERK", "enteringClerk", "POINTER", "0", "13", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("102", "DATE/TIME ENTERED", "dateTimeEntered", "DATE_FM", "0", "14", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("103", "LAST REVIEW DATE/TIME", "lastReviewDateTime", "DATE_FM", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "REVIEW CLERK", "reviewClerk", "POINTER", "0", "16", "200", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_115_7() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(16);
    addFields_115_7_0(list);
    return new FileManDD.FileSchema("115.7", "DIETETIC ENCOUNTERS", "^FHEN(", List.copyOf(list));
  }

  private static void addFields_116_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DAY", "day", "MULTIPLE", "DA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "NO. DAYS IN CYCLE", "noDaysInCycle", "NUMBER", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "EFFECTIVE DATE", "effectiveDate", "MULTIPLE", "DT", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_116() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_116_0(list);
    return new FileManDD.FileSchema("116", "MENU CYCLE", "^FH(116,", List.copyOf(list));
  }

  private static void addFields_116_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "RECIPE", "recipe", "MULTIPLE", "RE", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_116_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_116_1_0(list);
    return new FileManDD.FileSchema("116.1", "MEAL", "^FH(116.1,", List.copyOf(list));
  }

  private static void addFields_116_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CODE", "code", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "# DAYS TO REVIEW", "daysToReview", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "PRINT ORDER", "printOrder", "NUMBER", "0", "6", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7.5", "PRINT ON DAILY MENU?", "printOnDailyMenu", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("8", "TALLY ORDER", "tallyOrder", "NUMBER", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "IS THIS A COMBO DIET?", "isThisAComboDiet", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), true));
    list.add(new FileManDD.FieldSpec("11", "SINGULAR PRODUCTION DIETS", "singularProductionDiets", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_116_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_116_2_0(list);
    return new FileManDD.FileSchema("116.2", "PRODUCTION DIET", "^FH(116.2,", List.copyOf(list));
  }

  private static void addFields_116_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "HOLIDAY NAME", "holidayName", "STRING", "0", "5", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "BREAKFAST MEAL", "breakfastMeal", "POINTER", "0", "2", "116.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "NOON MEAL", "noonMeal", "POINTER", "0", "3", "116.1", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "EVENING MEAL", "eveningMeal", "POINTER", "0", "4", "116.1", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_116_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_116_3_0(list);
    return new FileManDD.FileSchema("116.3", "HOLIDAY MEALS", "^FH(116.3,", List.copyOf(list));
  }

  private static void addFields_117_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "CENSUS DATE", "censusDate", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DOM MEMBERS", "domMembers", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "DOM ABSENCES", "domAbsences", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "NHCU PATIENTS", "nhcuPatients", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "NHCU ABSENCES", "nhcuAbsences", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COMM OFFICE", "commOffice", "MULTIPLE", "2", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "HOSP INPATIENTS", "hospInpatients", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "HOSP ABSENCES", "hospAbsences", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "OUTPATIENT BREAKFAST", "outpatientBreakfast", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OUTPATIENT NOON", "outpatientNoon", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "OUTPATIENT EVENING", "outpatientEvening", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "EMPLOYEE BREAKFAST", "employeeBreakfast", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "EMPLOYEE NOON", "employeeNoon", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "EMPLOYEE EVENING", "employeeEvening", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "PAID BREAKFAST", "paidBreakfast", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "PAID NOON", "paidNoon", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "PAID EVENING", "paidEvening", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "OOD BREAKFAST", "oodBreakfast", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "OOD NOON", "oodNoon", "NUMBER", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OOD EVENING", "oodEvening", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "VOLUNTEER BREAKFAST", "volunteerBreakfast", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "VOLUNTEER NOON", "volunteerNoon", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "VOLUNTEER EVENING", "volunteerEvening", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "GRATUITOUS BREAKFAST", "gratuitousBreakfast", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "GRATUITOUS NOON", "gratuitousNoon", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "GRATUITOUS EVENING", "gratuitousEvening", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "CAFETERIA MEALS", "cafeteriaMeals", "NUMBER", "1", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "NPO MEALS", "npoMeals", "NUMBER", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "# PATIENTS STATUS I", "patientsStatusI", "NUMBER", "1", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "# PATIENTS STATUS II", "patientsStatusIi", "NUMBER", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "# PATIENTS STATUS III", "patientsStatusIii", "NUMBER", "1", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "# PATIENTS STATUS IV", "patientsStatusIv", "NUMBER", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "# PATIENTS STATUS UNC", "patientsStatusUnc", "NUMBER", "1", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "# DAILY MODIFIED DIETS", "dailyModifiedDiets", "NUMBER", "1", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "# OF TOTAL DIETS", "ofTotalDiets", "NUMBER", "1", "27", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(35);
    addFields_117_0(list);
    return new FileManDD.FileSchema("117", "MEALS SERVED", "^FH(117,", List.copyOf(list));
  }

  private static void addFields_117_024_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OPTION NAME", "optionName", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TIME TO RUN", "timeToRun", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRINTER", "printer", "POINTER", "0", "3", "3.5", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ENTRY TAG", "entryTag", "STRING", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CALLED ROUTINE", "calledRoutine", "STRING", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "ACTIVE", "active", "SET_OF_CODES", "0", "6", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "VARIABLES", "variables", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "DAYS TO RUN", "daysToRun", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_024() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_117_024_0(list);
    return new FileManDD.FileSchema("117.024", "FHQUE QUEUED REPORTS/LABELS", "^FH(117.024,", List.copyOf(list));
  }

  private static void addFields_117_0241_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DAY OF WEEK", "dayOfWeek", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "NUMBER", "number", "NUMBER", "0", "2", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_0241() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_117_0241_0(list);
    return new FileManDD.FileSchema("117.0241", "FHQUE REPORT DAYS", "^FH(117.0241,", List.copyOf(list));
  }

  private static void addFields_117_0243_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "OPTION", "option", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ADDITIONAL DESCRIPTION", "additionalDescription", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "VARIABLES", "variables", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TAG", "tag", "STRING", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "ROUTINE", "routine", "STRING", "0", "4", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_0243() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(5);
    addFields_117_0243_0(list);
    return new FileManDD.FileSchema("117.0243", "FHQUE AVAILABLE OPTIONS", "^FH(117.0243,", List.copyOf(list));
  }

  private static void addFields_117_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DATE", "date", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DAILY FTEE", "dailyFtee", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "CLINICAL FTEE", "clinicalFtee", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "ADMINISTRATIVE FTEE", "administrativeFtee", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "SUPPORT STAFF FTEE", "supportStaffFtee", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "CFWS FTEE", "cfwsFtee", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "DAYS OFF HOURS", "daysOffHours", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "LWOP & AWOL HOURS", "lwopAwolHours", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OVERTIME HOURS", "overtimeHours", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "UNSCHEDULED HOURS", "unscheduledHours", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "INTERMITTENT HOURS", "intermittentHours", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "COP HOURS", "copHours", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ANNUAL LEAVE HOURS", "annualLeaveHours", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "SICK LEAVE HOURS", "sickLeaveHours", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "OTHER LEAVE HOURS", "otherLeaveHours", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LOANED/UNION HOURS", "loanedUnionHours", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "COMP. HOURS", "compHours", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "TRAINEE HOURS", "traineeHours", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "VOLUNTEER HOURS", "volunteerHours", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "BORROWED HOURS", "borrowedHours", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COMM OFFICE", "commOffice", "MULTIPLE", "1", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(21);
    addFields_117_1_0(list);
    return new FileManDD.FileSchema("117.1", "STAFFING DATA", "^FH(117.1,", List.copyOf(list));
  }

  private static void addFields_117_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "MONTH/YEAR", "monthYear", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BEG INV GRP 1", "begInvGrp1", "NUMBER", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "BEG INV GRP 2", "begInvGrp2", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "BEG INV GRP 3", "begInvGrp3", "NUMBER", "0", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "BEG INV GRP 4", "begInvGrp4", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "BEG INV GRP 5", "begInvGrp5", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BEG INV GRP 6", "begInvGrp6", "NUMBER", "0", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "ISSUE COST GRP 1", "issueCostGrp1", "NUMBER", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ISSUE COST GRP 2", "issueCostGrp2", "NUMBER", "0", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "ISSUE COST GRP 3", "issueCostGrp3", "NUMBER", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "ISSUE COST GRP 4", "issueCostGrp4", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "ISSUE COST GRP 5", "issueCostGrp5", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "ISSUE COST GRP 6", "issueCostGrp6", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "CLOS INV GRP 1", "closInvGrp1", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "CLOS INV GRP 2", "closInvGrp2", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "CLOS INV GRP 3", "closInvGrp3", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CLOS INV GRP 4", "closInvGrp4", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "CLOS INV GRP 5", "closInvGrp5", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "CLOS INV GRP 6", "closInvGrp6", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "% COST GRP 1", "costGrp1", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "% COST GRP 2", "costGrp2", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "% COST GRP 3", "costGrp3", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "% COST GRP 4", "costGrp4", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "% COST GRP 5", "costGrp5", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "% COST GRP 6", "costGrp6", "NUMBER", "0", "25", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(25);
    addFields_117_2_0(list);
    return new FileManDD.FileSchema("117.2", "DIETETIC COST OF MEALS", "^FH(117.2,", List.copyOf(list));
  }

  private static void addFields_117_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "QTR/YR", "qtrYr", "DATE_FM", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "REGION #", "region", "NUMBER", "0", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "MULTI DIVISION FACILITY?", "multiDivisionFacility", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("4", "RPM CLASSIFICATION", "rpmClassification", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "COMPLEXITY LEVEL", "complexityLevel", "NUMBER", "0", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "VA SPON DIETETIC INTERNSHIP", "vaSponDieteticInternship", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "AFFILIATED AP4?", "affiliatedAp4", "SET_OF_CODES", "0", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("8", "AFFILIATED DIETETIC INTERN?", "affiliatedDieteticIntern", "SET_OF_CODES", "0", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("9", "AFFILIATED CUP?", "affiliatedCup", "SET_OF_CODES", "0", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "VA SPONSORED AP4?", "vaSponsoredAp4", "SET_OF_CODES", "0", "11", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "AFFILIATED DIETETIC TECH?", "affiliatedDieteticTech", "SET_OF_CODES", "0", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "SPECIALIZED MEDICAL PROGRAMS", "specializedMedicalPrograms", "MULTIPLE", "SPEC", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "PRIMARY DELIVERY SYSTEM", "primaryDeliverySystem", "MULTIPLE", "DELV", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "BEDSIDE TRAY", "bedsideTray", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "CAFETERIA", "cafeteria", "NUMBER", "0", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "DINING ROOM TRAY", "diningRoomTray", "NUMBER", "0", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "OUTPATIENTS VISIT HOSP", "outpatientsVisitHosp", "NUMBER", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "NUMBER OF SATELLITES", "numberOfSatellites", "NUMBER", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "SATELLITE LOC", "satelliteLoc", "MULTIPLE", "CLIN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "TOTAL MEALS SERVED", "totalMealsServed", "NUMBER", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "TOTAL DAILY FTEE", "totalDailyFtee", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "CLINICAL FTEE", "clinicalFtee", "NUMBER", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "ADMINISTRATIVE FTEE", "administrativeFtee", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "SUPPORT STAFF FTEE", "supportStaffFtee", "NUMBER", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "SUPERVISORY FTEE", "supervisoryFtee", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.5", "MODIFIED DIET SNAPSHOT DATE", "modifiedDietSnapshotDate", "DATE_FM", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31.6", "UNS/INT HOURS", "unsIntHours", "NUMBER", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "TOTAL COST PER DIEM", "totalCostPerDiem", "MULTIPLE", "COST", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "DIETETIC EQUIPMENT", "dieteticEquipment", "MULTIPLE", "EQUI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "TOTAL CMR EQUIPMENT INV COST", "totalCmrEquipmentInvCost", "NUMBER", "3", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "NUTRITIVE ANALYSIS DATE", "nutritiveAnalysisDate", "DATE_FM", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "CALORIES", "calories", "NUMBER", "3", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "% CHO", "cho", "NUMBER", "3", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "% PRO", "pro", "NUMBER", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "% FAT", "fat", "NUMBER", "3", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "MG CHOL", "mgChol", "NUMBER", "3", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "MG NA", "mgNa", "NUMBER", "3", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "STAFF CERT DIAB ED (CDE)", "staffCertDiabEdCde", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "STAFF CERT IN NUTR SUPP", "staffCertInNutrSupp", "NUMBER", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "STAFF REG CLIN DIE TECH", "staffRegClinDieTech", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "STAFF W/CLIN PRIVILEGES", "staffWClinPrivileges", "NUMBER", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "DO YOU USE COOK CHILL FOODS?", "doYouUseCookChillFoods", "SET_OF_CODES", "0", "21", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("52", "SELECT 1 OR 2", "select1Or2", "SET_OF_CODES", "0", "22", "", List.of("1:LESS AND EQUAL 25% OF MENU ITEMS", "2:GREATER THAN 25% OF MENU ITEMS"), false));
    list.add(new FileManDD.FieldSpec("53", "FUNDED NUTRITION RESEARCH?", "fundedNutritionResearch", "SET_OF_CODES", "0", "23", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("54", "ASSIGNED CLINICAL FTEE", "assignedClinicalFtee", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "UNFUNDED NUTRITION RESEARCH?", "unfundedNutritionResearch", "SET_OF_CODES", "0", "25", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("56", "AREAS OF RESEARCH", "areasOfResearch", "MULTIPLE", "AREA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "ASSIGNED TOTAL CLINICAL FTEE", "assignedTotalClinicalFtee", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "OLD SURVEY - APPETIZING", "oldSurveyAppetizing", "MULTIPLE", "APP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "OLD SURVEY - TASTE", "oldSurveyTaste", "MULTIPLE", "TAS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("60", "OLD SURVEY - TEMPERATURE", "oldSurveyTemperature", "MULTIPLE", "TEM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("61", "OLD SURVEY - VARIETY", "oldSurveyVariety", "MULTIPLE", "VAR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("62", "OLD SURVEY - CLEANLINESS", "oldSurveyCleanliness", "MULTIPLE", "CLN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("63", "OLD SURVEY - COURTEOUS", "oldSurveyCourteous", "MULTIPLE", "CRS", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("64", "OLD SURVEY - TIME", "oldSurveyTime", "MULTIPLE", "TIM", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("65", "OLD SURVEY - INFO", "oldSurveyInfo", "MULTIPLE", "INF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("66", "OLD SURVEY - OVERALL", "oldSurveyOverall", "MULTIPLE", "OVA", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "APPETIZING", "appetizing", "MULTIPLE", "Q1AP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("71", "FOODS PREFERRED", "foodsPreferred", "MULTIPLE", "Q2FP", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("72", "HOT ENOUGH", "hotEnough", "MULTIPLE", "Q3HF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("73", "COLD ENOUGH", "coldEnough", "MULTIPLE", "Q4CF", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "COURTEOUS", "courteous", "MULTIPLE", "Q5CR", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("75", "PREFERENCES DISCUSSED", "preferencesDiscussed", "MULTIPLE", "Q6PD", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("76", "TIMELINESS", "timeliness", "MULTIPLE", "Q7TI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("77", "ENOUGH TIME", "enoughTime", "MULTIPLE", "Q8ET", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("78", "NUTRITIONAL INFO", "nutritionalInfo", "MULTIPLE", "Q9NI", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("79", "OVERALL", "overall", "MULTIPLE", "Q10V", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(67);
    addFields_117_3_0(list);
    return new FileManDD.FileSchema("117.3", "ANNUAL REPORT", "^FH(117.3,", List.copyOf(list));
  }

  private static void addFields_117_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("S:Specialized Medical Program", "D:Primary Delivery System", "P:Primary Production System", "E:Dietetic Service Equipment"), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "UPPERCASE NAME", "uppercaseName", "STRING", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_117_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_117_4_0(list);
    return new FileManDD.FileSchema("117.4", "DIETETIC REPORT CATEGORIES", "^FH(117.4,", List.copyOf(list));
  }

  private static void addFields_118_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "MULTIPLE", "S", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "LABEL?", "label", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("7", "VEHICLE FOR MEDS?", "vehicleForMeds", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "BULK ONLY?", "bulkOnly", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "CORRESPONDING RECIPE", "correspondingRecipe", "POINTER", "0", "7", "114", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "COST", "cost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_118() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_118_0(list);
    return new FileManDD.FileSchema("118", "SUPPLEMENTAL FEEDINGS", "^FH(118,", List.copyOf(list));
  }

  private static void addFields_118_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SYNONYM", "synonym", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "DIETARY OR THERAPEUTIC", "dietaryOrTherapeutic", "SET_OF_CODES", "1", "25", "", List.of("D:DIETARY", "T:THERAPEUTIC"), true));
    list.add(new FileManDD.FieldSpec("10", "10AM FEEDING #1", "f10_10amFeeding1", "POINTER", "1", "1", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("10.5", "10AM #1 QTY", "f10_5_10am1Qty", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "10AM FEEDING #2", "f11_10amFeeding2", "POINTER", "1", "3", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("11.5", "10AM #2 QTY", "f11_5_10am2Qty", "NUMBER", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "10AM FEEDING #3", "f12_10amFeeding3", "POINTER", "1", "5", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("12.5", "10AM #3 QTY", "f12_5_10am3Qty", "NUMBER", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "10AM FEEDING #4", "f13_10amFeeding4", "POINTER", "1", "7", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("13.5", "10AM #4 QTY", "f13_5_10am4Qty", "NUMBER", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "2PM FEEDING #1", "f14_2pmFeeding1", "POINTER", "1", "9", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("14.5", "2PM #1 QTY", "f14_5_2pm1Qty", "NUMBER", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "2PM FEEDING #2", "f15_2pmFeeding2", "POINTER", "1", "11", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("15.5", "2PM #2 QTY", "f15_5_2pm2Qty", "NUMBER", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "2PM FEEDING #3", "f16_2pmFeeding3", "POINTER", "1", "13", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("16.5", "2PM #3 QTY", "f16_5_2pm3Qty", "NUMBER", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "2PM FEEDING #4", "f17_2pmFeeding4", "POINTER", "1", "15", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("17.5", "2PM #4 QTY", "f17_5_2pm4Qty", "NUMBER", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "8PM FEEDING #1", "f18_8pmFeeding1", "POINTER", "1", "17", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("18.5", "8PM #1 QTY", "f18_5_8pm1Qty", "NUMBER", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "8PM FEEDING #2", "f19_8pmFeeding2", "POINTER", "1", "19", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("19.5", "8PM #2 QTY", "f19_5_8pm2Qty", "NUMBER", "1", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "8PM FEEDING #3", "f20_8pmFeeding3", "POINTER", "1", "21", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("20.5", "8PM #3 QTY", "f20_5_8pm3Qty", "NUMBER", "1", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "8PM FEEDING #4", "f21_8pmFeeding4", "POINTER", "1", "23", "118", List.of(), false));
    list.add(new FileManDD.FieldSpec("21.5", "8PM #4 QTY", "f21_5_8pm4Qty", "NUMBER", "1", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_118_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(28);
    addFields_118_1_0(list);
    return new FileManDD.FileSchema("118.1", "SUPPLEMENTAL FEEDING MENU", "^FH(118.1,", List.copyOf(list));
  }

  private static void addFields_118_2_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DISPENSING UNIT", "dispensingUnit", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "AMT/UNIT", "amtUnit", "STRING", "0", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "KCAL/ML", "kcalMl", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("5", "COST", "cost", "COMPUTED", " ", " ", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "SYNONYM", "synonym", "MULTIPLE", "1", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "CORRESPONDING RECIPE", "correspondingRecipe", "POINTER", "0", "7", "114", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_118_2() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_118_2_0(list);
    return new FileManDD.FileSchema("118.2", "TUBEFEEDING", "^FH(118.2,", List.copyOf(list));
  }

  private static void addFields_118_3_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "LABEL?", "label", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_118_3() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(3);
    addFields_118_3_0(list);
    return new FileManDD.FileSchema("118.3", "STANDING ORDERS", "^FH(118.3,", List.copyOf(list));
  }

  private static void addFields_119_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "DIETITIAN", "dietitian", "POINTER", "0", "1", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "ITEM", "item", "MULTIPLE", "I", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_119() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(2);
    addFields_119_0(list);
    return new FileManDD.FileSchema("119", "DIETITIAN TICKLER FILE", "^FH(119,", List.copyOf(list));
  }

  private static void addFields_119_1_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_119_1() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(1);
    addFields_119_1_0(list);
    return new FileManDD.FileSchema("119.1", "UNITS", "^FH(119.1,", List.copyOf(list));
  }

  private static void addFields_119_4_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "PAPER OR CHINA", "paperOrChina", "SET_OF_CODES", "0", "2", "", List.of("P:PAPER", "C:CHINA"), true));
    list.add(new FileManDD.FieldSpec("2", "DELIVERED BY NURSE OR FSW", "deliveredByNurseOrFsw", "SET_OF_CODES", "0", "3", "", List.of("N:NURSE", "F:FSW"), true));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_119_4() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(4);
    addFields_119_4_0(list);
    return new FileManDD.FileSchema("119.4", "ISOLATION/PRECAUTION TYPE", "^FH(119.4,", List.copyOf(list));
  }

  private static void addFields_119_5_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "BRIEF NAME", "briefName", "STRING", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ASK INITIAL/FOLLOW-UP?", "askInitialFollowUp", "SET_OF_CODES", "0", "3", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("3", "TU FOR INITIAL CONSULT", "tuForInitialConsult", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TU FOR FOLLOW-UP", "tuForFollowUp", "NUMBER", "0", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "USER TO BULLETIN", "userToBulletin", "POINTER", "0", "6", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_119_5() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_119_5_0(list);
    return new FileManDD.FileSchema("119.5", "DIETETIC CONSULTS", "^FH(119.5,", List.copyOf(list));
  }

  private static void addFields_119_6_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "CLINICIAN", "clinician", "POINTER", "0", "2", "200", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "ROOM-BED", "roomBed", "MULTIPLE", "R", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.5", "ASSOCIATED MAS WARD", "associatedMasWard", "MULTIPLE", "W", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2.6", "ASSOCIATED HOSPITAL LOCATION", "associatedHospitalLocation", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("3", "TRAY SERVICE POINT", "trayServicePoint", "POINTER", "0", "5", "119.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("3.5", "TRAY FORECAST %", "trayForecast", "NUMBER", "0", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "CAFETERIA SERVICE POINT", "cafeteriaServicePoint", "POINTER", "0", "6", "119.72", List.of(), false));
    list.add(new FileManDD.FieldSpec("4.5", "CAFETERIA FORECAST %", "cafeteriaForecast", "NUMBER", "0", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "DINING ROOM TRAY SERVICE?", "diningRoomTrayService", "SET_OF_CODES", "0", "7", "", List.of("1:YES", "0:NO"), false));
    list.add(new FileManDD.FieldSpec("5.5", "DINING ROOM FORECAST %", "diningRoomForecast", "NUMBER", "0", "19", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "COMMUNICATION OFFICE", "communicationOffice", "POINTER", "0", "8", "119.73", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "SUPP. FDG. SITE", "suppFdgSite", "POINTER", "0", "9", "119.74", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRINT ORDER", "printOrder", "NUMBER", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("15", "DEFAULT ADMISSION DIET", "defaultAdmissionDiet", "POINTER", "0", "15", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "'NO ORDER' DIET ON ADMISSION", "noOrderDietOnAdmission", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("20", "BULK NOURISHMENTS", "bulkNourishments", "MULTIPLE", "BN", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "# DAYS TO REVIEW NPO", "daysToReviewNpo", "NUMBER", "0", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "# DAYS TO REVIEW TF", "daysToReviewTf", "NUMBER", "0", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "# DAYS TO REVIEW SF", "daysToReviewSf", "NUMBER", "0", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "# DAYS FOR STATUS AFTER ADMIT", "daysForStatusAfterAdmit", "NUMBER", "0", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "# DAYS TO REVIEW STATUS I", "daysToReviewStatusI", "NUMBER", "0", "20", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "# DAYS TO REVIEW STATUS II", "daysToReviewStatusIi", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "# DAYS TO REVIEW STATUS III", "daysToReviewStatusIii", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "# DAYS TO REVIEW STATUS IV", "daysToReviewStatusIv", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "CAFETERIA ON TRAY TICKET", "cafeteriaOnTrayTicket", "SET_OF_CODES", "0", "24", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "SERVICES", "services", "STRING", "0", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "OUTPATIENT LOCATION", "outpatientLocation", "POINTER", "1", "1", "VARIABLE", List.of(), false));
    list.add(new FileManDD.FieldSpec("103", "MAX # OF DAYS", "maxOfDays", "NUMBER", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("104", "NUMBER OF DAYS FOR REVIEW", "numberOfDaysForReview", "NUMBER", "1", "3", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("105", "NON-VA FACILITY?", "nonVaFacility", "SET_OF_CODES", "1", "4", "", List.of("Y:Yes", "N:No"), false));
    list.add(new FileManDD.FieldSpec("106", "INPATIENT/OUTPATIENT", "inpatientOutpatient", "SET_OF_CODES", "0", "3", "", List.of("I:Inpatient", "O:Outpatient"), true));
    list.add(new FileManDD.FieldSpec("107", "ALERT BMI", "alertBmi", "SET_OF_CODES", "1", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("108", "ALERT TUBEFEEDING", "alertTubefeeding", "SET_OF_CODES", "1", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("109", "ALERT HYPERALS", "alertHyperals", "SET_OF_CODES", "1", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("110", "ALERT ALBUMIN", "alertAlbumin", "SET_OF_CODES", "1", "8", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("111", "ALERT NPO+CLRLIQ", "alertNpoClrliq", "SET_OF_CODES", "1", "9", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("111.5", "ALERT WEIGHT", "alertWeight", "SET_OF_CODES", "1", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("112", "CLINICIAN(S)", "clinicianS", "MULTIPLE", "2", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_119_6() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(40);
    addFields_119_6_0(list);
    return new FileManDD.FileSchema("119.6", "NUTRITION LOCATION", "^FH(119.6,", List.copyOf(list));
  }

  private static void addFields_119_71_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "FULL NAMES ON DAILY MENU?", "fullNamesOnDailyMenu", "SET_OF_CODES", "0", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("11", "SEP. PRODUCTION SUMMARY PAGES?", "sepProductionSummaryPages", "SET_OF_CODES", "0", "7", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("12", "SEP. RECIPE PREPARATION PAGES?", "sepRecipePreparationPages", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("13", "PRINT MEAL DISTRIBUTION?", "printMealDistribution", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("14", "SEP. STOREROOM PAGES?", "sepStoreroomPages", "SET_OF_CODES", "0", "6", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_119_71() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(7);
    addFields_119_71_0(list);
    return new FileManDD.FileSchema("119.71", "PRODUCTION FACILITY", "^FH(119.71,", List.copyOf(list));
  }

  private static void addFields_119_72_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec(".5", "SHORT NAME", "shortName", "STRING", "0", "4", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "TYPE", "type", "SET_OF_CODES", "0", "2", "", List.of("C:CAFETERIA", "T:TRAY LINE"), true));
    list.add(new FileManDD.FieldSpec("2", "PRODUCTION FACILITY", "productionFacility", "POINTER", "0", "3", "119.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("10", "ADDITIONAL MEALS", "additionalMeals", "MULTIPLE", "B", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "PRODUCTION DIET PERCENTAGE", "productionDietPercentage", "MULTIPLE", "A", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("200", "CENSUS DATE", "censusDate", "MULTIPLE", "C", "0", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_119_72() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(8);
    addFields_119_72_0(list);
    return new FileManDD.FileSchema("119.72", "SERVICE POINT", "^FH(119.72,", List.copyOf(list));
  }

  private static void addFields_119_73_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PRODUCTION FACILITY", "productionFacility", "POINTER", "0", "4", "119.71", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "BEGIN BREAKFAST WINDOW", "beginBreakfastWindow", "STRING", "2", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "BEGIN NOON WINDOW", "beginNoonWindow", "STRING", "2", "8", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("8", "BEGIN EVENING WINDOW", "beginEveningWindow", "STRING", "2", "9", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("9", "PROVIDE BAGGED MEALS?", "provideBaggedMeals", "SET_OF_CODES", "2", "10", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("10", "EARLY BREAKFAST TIME 1", "earlyBreakfastTime1", "STRING", "1", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "EARLY BREAKFAST TIME 2", "earlyBreakfastTime2", "STRING", "1", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "EARLY BREAKFAST TIME 3", "earlyBreakfastTime3", "STRING", "1", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "LATE BREAKFAST TIME 1", "lateBreakfastTime1", "STRING", "1", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "LATE BREAKFAST TIME 2", "lateBreakfastTime2", "STRING", "1", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("15", "LATE BREAKFAST TIME 3", "lateBreakfastTime3", "STRING", "1", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("16", "EARLY NOON TIME 1", "earlyNoonTime1", "STRING", "1", "7", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("17", "EARLY NOON TIME 2", "earlyNoonTime2", "STRING", "1", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("18", "EARLY NOON TIME 3", "earlyNoonTime3", "STRING", "1", "9", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("19", "LATE NOON TIME 1", "lateNoonTime1", "STRING", "1", "10", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("20", "LATE NOON TIME 2", "lateNoonTime2", "STRING", "1", "11", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("21", "LATE NOON TIME 3", "lateNoonTime3", "STRING", "1", "12", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("22", "EARLY EVENING TIME 1", "earlyEveningTime1", "STRING", "1", "13", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("23", "EARLY EVENING TIME 2", "earlyEveningTime2", "STRING", "1", "14", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("24", "EARLY EVENING TIME 3", "earlyEveningTime3", "STRING", "1", "15", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("25", "LATE EVENING TIME 1", "lateEveningTime1", "STRING", "1", "16", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "LATE EVENING TIME 2", "lateEveningTime2", "STRING", "1", "17", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "LATE EVENING TIME 3", "lateEveningTime3", "STRING", "1", "18", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "LATE BREAKFAST ALARM BEGIN", "lateBreakfastAlarmBegin", "STRING", "2", "1", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "LATE BREAKFAST ALARM END", "lateBreakfastAlarmEnd", "STRING", "2", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "LATE NOON ALARM BEGIN", "lateNoonAlarmBegin", "STRING", "2", "3", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "LATE NOON ALARM END", "lateNoonAlarmEnd", "STRING", "2", "4", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "LATE EVENING ALARM BEGIN", "lateEveningAlarmBegin", "STRING", "2", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "LATE EVENING ALARM END", "lateEveningAlarmEnd", "STRING", "2", "6", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "DATE/TIME LAST UPDATE", "dateTimeLastUpdate", "DATE_FM", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("102", "LAST LABEL UPDATE", "lastLabelUpdate", "DATE_FM", "0", "3", "", List.of(), false));
  }

  private static FileManDD.FileSchema buildSchema_119_73() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(33);
    addFields_119_73_0(list);
    return new FileManDD.FileSchema("119.73", "COMMUNICATION OFFICE", "^FH(119.73,", List.copyOf(list));
  }

  private static void addFields_119_74_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NAME", "name", "STRING", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "SHORT NAME", "shortName", "STRING", "0", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("2", "PRODUCTION FACILITY", "productionFacility", "POINTER", "0", "3", "119.71", List.of(), true));
    list.add(new FileManDD.FieldSpec("20", "SEPARATE SUPP FDG LABELS?", "separateSuppFdgLabels", "SET_OF_CODES", "0", "4", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("21", "INGREDIENTS ON WARD LISTS?", "ingredientsOnWardLists", "SET_OF_CODES", "0", "5", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("99", "INACTIVE?", "inactive", "SET_OF_CODES", "I", "1", "", List.of("Y:YES", "N:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_119_74() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(6);
    addFields_119_74_0(list);
    return new FileManDD.FileSchema("119.74", "SUPPLEMENTAL FEEDING SITE", "^FH(119.74,", List.copyOf(list));
  }

  private static void addFields_119_8_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "NUMBER", "number", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("1", "DATE/TIME", "dateTime", "DATE_FM", "0", "2", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("2", "PATIENT", "patient", "POINTER", "0", "3", "115", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "ADMISSION", "admission", "POINTER", "0", "4", "405", List.of(), true));
    list.add(new FileManDD.FieldSpec("4", "TYPE OF EVENT", "typeOfEvent", "SET_OF_CODES", "0", "5", "", List.of("L:LOCATION", "D:DIET", "I:ISOLATION", "T:T/F", "O:OTHER", "P:PREF.", "S:STD. ORDERS", "F:SUPP. FDG.", "M:MESSAGE", "Z:OUTPATIENT EVENT"), true));
    list.add(new FileManDD.FieldSpec("5", "ACTION", "action", "SET_OF_CODES", "0", "6", "", List.of("O:ORDERED", "C:CANCELLED", "A:ADMIT", "T:TRANSFER", "D:DISCHARGE"), false));
    list.add(new FileManDD.FieldSpec("6", "ORDER #", "order", "NUMBER", "0", "7", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("7", "TEXT", "text", "STRING", "0", "8", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "ENTERED CLERK", "enteredClerk", "POINTER", "0", "9", "200", List.of(), true));
  }

  private static FileManDD.FileSchema buildSchema_119_8() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(9);
    addFields_119_8_0(list);
    return new FileManDD.FileSchema("119.8", "NUTRITION EVENTS", "^FH(119.8,", List.copyOf(list));
  }

  private static void addFields_119_9_0(List<FileManDD.FieldSpec> list) {
    list.add(new FileManDD.FieldSpec(".01", "SITE", "site", "NUMBER", "0", "1", "", List.of(), true));
    list.add(new FileManDD.FieldSpec("3", "LABEL PRINTERS", "labelPrinters", "MULTIPLE", "D", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("4", "OUTPATIENT MEALS DIET1", "outpatientMealsDiet1", "POINTER", "0", "2", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("5", "OUTPATIENT MEALS DIET2", "outpatientMealsDiet2", "POINTER", "0", "3", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("6", "OUTPATIENT MEALS DIET3", "outpatientMealsDiet3", "POINTER", "0", "4", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("7", "OUTPATIENT MEALS DIET4", "outpatientMealsDiet4", "POINTER", "0", "5", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("8", "OUTPATIENT MEALS DIET5", "outpatientMealsDiet5", "POINTER", "0", "6", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("9", "AUTHORIZOR 1", "authorizor1", "POINTER", "0", "7", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("10", "AUTHORIZOR 2", "authorizor2", "POINTER", "0", "8", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("11", "AUTHORIZOR 3", "authorizor3", "POINTER", "0", "9", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("12", "AUTHORIZOR 4", "authorizor4", "POINTER", "0", "10", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("13", "AUTHORIZOR 5", "authorizor5", "POINTER", "0", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("14", "EMPLOYEE CLASS", "employeeClass", "SET_OF_CODES", "0", "12", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("15", "PAID CLASS", "paidClass", "SET_OF_CODES", "0", "13", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("16", "OOD CLASS", "oodClass", "SET_OF_CODES", "0", "14", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("17", "VOLUNTEER CLASS", "volunteerClass", "SET_OF_CODES", "0", "15", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("18", "GRATUITOUS CLASS", "gratuitousClass", "SET_OF_CODES", "0", "16", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("22", "MULTIDIVISIONAL SITE?", "multidivisionalSite", "SET_OF_CODES", "0", "20", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("25", "EMPLOYEE BREAKFAST CHARGE", "employeeBreakfastCharge", "NUMBER", "0", "21", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("26", "EMPLOYEE NOON CHARGE", "employeeNoonCharge", "NUMBER", "0", "22", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("27", "EMPLOYEE EVENING CHARGE", "employeeEveningCharge", "NUMBER", "0", "23", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("28", "PAID BREAKFAST CHARGE", "paidBreakfastCharge", "NUMBER", "0", "24", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("29", "PAID NOON CHARGE", "paidNoonCharge", "NUMBER", "0", "25", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("30", "PAID EVENING CHARGE", "paidEveningCharge", "NUMBER", "0", "26", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("31", "OOD BREAKFAST CHARGE", "oodBreakfastCharge", "NUMBER", "0", "27", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("32", "OOD NOON CHARGE", "oodNoonCharge", "NUMBER", "0", "28", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("33", "OOD EVENING MEAL", "oodEveningMeal", "NUMBER", "0", "29", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("34", "VOLUNTEER BREAKFAST CHARGE", "volunteerBreakfastCharge", "NUMBER", "0", "30", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("35", "VOLUNTEER NOON CHARGE", "volunteerNoonCharge", "NUMBER", "0", "31", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("36", "VOLUNTEER EVENING CHARGE", "volunteerEveningCharge", "NUMBER", "0", "32", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("37", "GRATUITOUS BREAKFAST CHARGE", "gratuitousBreakfastCharge", "NUMBER", "0", "33", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("38", "GRATUITOUS NOON CHARGE", "gratuitousNoonCharge", "NUMBER", "0", "34", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("39", "GRATUITOUS EVENING CHARGE", "gratuitousEveningCharge", "NUMBER", "0", "35", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("40", "OUTPATIENT MEALS DIET6", "outpatientMealsDiet6", "POINTER", "1", "1", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("41", "OUTPATIENT MEALS DIET7", "outpatientMealsDiet7", "POINTER", "1", "2", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("42", "OUTPATIENT MEALS DIET8", "outpatientMealsDiet8", "POINTER", "1", "3", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("43", "OUTPATIENT MEALS DIET9", "outpatientMealsDiet9", "POINTER", "1", "4", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("44", "OUTPATIENT MEALS DIET10", "outpatientMealsDiet10", "POINTER", "1", "5", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("45", "OUTPATIENT MEALS DIET11", "outpatientMealsDiet11", "POINTER", "1", "6", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("46", "OUTPATIENT MEALS DIET12", "outpatientMealsDiet12", "POINTER", "1", "7", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("47", "OUTPATIENT MEALS DIET13", "outpatientMealsDiet13", "POINTER", "1", "8", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("48", "OUTPATIENT MEALS DIET14", "outpatientMealsDiet14", "POINTER", "1", "9", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("49", "OUTPATIENT MEALS DIET15", "outpatientMealsDiet15", "POINTER", "1", "10", "111", List.of(), false));
    list.add(new FileManDD.FieldSpec("50", "AUTHORIZOR 6", "authorizor6", "POINTER", "1", "11", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("51", "AUTHORIZOR 7", "authorizor7", "POINTER", "1", "12", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("52", "AUTHORIZOR 8", "authorizor8", "POINTER", "1", "13", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("53", "AUTHORIZOR 9", "authorizor9", "POINTER", "1", "14", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("54", "AUTHORIZOR 10", "authorizor10", "POINTER", "1", "15", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("55", "AUTHORIZOR 11", "authorizor11", "POINTER", "1", "16", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("56", "AUTHORIZOR 12", "authorizor12", "POINTER", "1", "17", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("57", "AUTHORIZOR 13", "authorizor13", "POINTER", "1", "18", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("58", "AUTHORIZOR 14", "authorizor14", "POINTER", "1", "19", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("59", "AUTHORIZOR 15", "authorizor15", "POINTER", "1", "20", "200", List.of(), false));
    list.add(new FileManDD.FieldSpec("70", "ASSESSMENT DEFAULT UNITS", "assessmentDefaultUnits", "SET_OF_CODES", "3", "1", "", List.of("E:ENGLISH", "M:METRIC"), false));
    list.add(new FileManDD.FieldSpec("71", "# OF DAYS TO OBTAIN LAB DATA", "ofDaysToObtainLabData", "NUMBER", "3", "2", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("74", "PRINT PROFILE AFTER SCREENING?", "printProfileAfterScreening", "SET_OF_CODES", "3", "3", "", List.of("Y:YES", "N:NO", "A:ASK USER"), false));
    list.add(new FileManDD.FieldSpec("75", "OPTIONAL SCREENING LINE", "optionalScreeningLine", "STRING", "3", "5", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("80", "LAB TEST", "labTest", "MULTIPLE", "L", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("85", "DRUG CLASSIFICATIONS", "drugClassifications", "MULTIPLE", "P", "0", "", List.of(), false));
    list.add(new FileManDD.FieldSpec("99", "HEADING ON BOTTOM OF TICKET?", "headingOnBottomOfTicket", "SET_OF_CODES", "4", "1", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("100", "WILL YOU USE TRAY TICKETS?", "willYouUseTrayTickets", "SET_OF_CODES", "4", "2", "", List.of("Y:YES", "N:NO"), false));
    list.add(new FileManDD.FieldSpec("101", "OUTPATIENT MEALS INSTALLED", "outpatientMealsInstalled", "SET_OF_CODES", "CV", "1", "", List.of("1:YES", "0:NO"), false));
  }

  private static FileManDD.FileSchema buildSchema_119_9() {
    List<FileManDD.FieldSpec> list = new ArrayList<>(62);
    addFields_119_9_0(list);
    return new FileManDD.FileSchema("119.9", "FH SITE PARAMETERS", "^FH(119.9,", List.copyOf(list));
  }

  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(112) fields. */
  public record PrimaryRecord(
      String ien,
      String site,
      String fileNum,
      String name,
      String code,
      String commonUnits,
      Double gramsCommonUnit,
      Double asPurchased,
      String editable,
      String type,
      String originalNameOnQuickList,
      String alternateName,
      String altNameQuickList,
      Double proteinGm100g,
      Double lipidsGm100g,
      Double carbohydrateGm100g,
      Double foodEnergyKcal100g,
      Double waterGm100g,
      Double calciumMg100g,
      Double ironMg100g,
      Double magnesiumMg100g,
      Map<String, String> extendedFields) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          ien, site, "112",
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "5")),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "6"),
          FileManDD.extractPiece(rawNodes.getOrDefault("0", ""), "7"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".6", ""), "1"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".6", ""), "2"),
          FileManDD.extractPiece(rawNodes.getOrDefault(".6", ""), "3"),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "1")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "2")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "3")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "4")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "5")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "8")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "9")),
          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault("1", ""), "10")),
          ext);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (name != null && !name.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(1, name);
      if (code != null && !code.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(2, code);
      if (commonUnits != null && !commonUnits.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(3, commonUnits);
      if (gramsCommonUnit != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(4, String.valueOf(gramsCommonUnit));
      if (asPurchased != null) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(5, String.valueOf(asPurchased));
      if (editable != null && !editable.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(6, editable);
      if (type != null && !type.isEmpty()) byNode.computeIfAbsent("0", k -> new LinkedHashMap<>()).put(7, type);
      if (originalNameOnQuickList != null && !originalNameOnQuickList.isEmpty()) byNode.computeIfAbsent(".6", k -> new LinkedHashMap<>()).put(1, originalNameOnQuickList);
      if (alternateName != null && !alternateName.isEmpty()) byNode.computeIfAbsent(".6", k -> new LinkedHashMap<>()).put(2, alternateName);
      if (altNameQuickList != null && !altNameQuickList.isEmpty()) byNode.computeIfAbsent(".6", k -> new LinkedHashMap<>()).put(3, altNameQuickList);
      if (proteinGm100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(1, String.valueOf(proteinGm100g));
      if (lipidsGm100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(2, String.valueOf(lipidsGm100g));
      if (carbohydrateGm100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(3, String.valueOf(carbohydrateGm100g));
      if (foodEnergyKcal100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(4, String.valueOf(foodEnergyKcal100g));
      if (waterGm100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(5, String.valueOf(waterGm100g));
      if (calciumMg100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(8, String.valueOf(calciumMg100g));
      if (ironMg100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(9, String.valueOf(ironMg100g));
      if (magnesiumMg100g != null) byNode.computeIfAbsent("1", k -> new LinkedHashMap<>()).put(10, String.valueOf(magnesiumMg100g));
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
      return new State(id, "FH", 119, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("fh-119-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("fh-119-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("fh-119-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public FH119Entity(EventSourcedEntityContext context) {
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

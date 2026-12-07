package io.vistaakka.estate.common;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Deterministic Java 21 implementation of core VA VistA Kernel & FileMan runtime libraries:
 *   - XLFDT  (FileMan date/time arithmetic & formatting)
 *   - XLFSTR (String transforms & padding)
 *   - XPAR   (Live ^XTV(8989.5) / ^XTV(8989.51) parameter resolution)
 *   - DIQ    (GET1 / GETS FileMan field extraction)
 *   - VADPT  (DEM / ELIG / INP / ADD patient demographic/eligibility/inpatient/address)
 *   - DIC    (FileMan B-xref lookup)
 *   - MPIF001 (Master Patient Index ICN lookup)
 */
public final class VistaKernelLib {

  private static final String[] MONTHS_UPPER = {
      "", "JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"
  };

  private static final Map<String, String> FILE_TO_GLOBAL = Map.ofEntries(
      Map.entry("2", "DPT"),
      Map.entry("4", "DIC4"),
      Map.entry("31", "DIC31"),
      Map.entry("42", "DIC42"),
      Map.entry("44", "SC"),
      Map.entry("49", "DIC49"),
      Map.entry("52", "PSRX"),
      Map.entry("60", "LAB60"),
      Map.entry("63", "LR"),
      Map.entry("100", "OR100"),
      Map.entry("100.98", "ORD10098"),
      Map.entry("101.41", "ORD10141"),
      Map.entry("101.43", "ORD10143"),
      Map.entry("120.5", "GMR1205"),
      Map.entry("120.8", "GMR1208"),
      Map.entry("123", "GMR123"),
      Map.entry("123.5", "GMR1235"),
      Map.entry("200", "VA200"),
      Map.entry("601.71", "YTT60171"),
      Map.entry("660", "RMPR660"),
      Map.entry("2005", "MAG2005"),
      Map.entry("2006.1", "MAG20061"),
      Map.entry("8925", "TIU8925"),
      Map.entry("8925.1", "TIU89251"),
      Map.entry("8989.5", "XTV89895"),
      Map.entry("8989.51", "XTV898951")
  );

  private final VistaGlobalStore store;
  private final String activeDuz;
  private final String activeDuz2;

  public VistaKernelLib(VistaGlobalStore store) {
    this(store, "1", "500");
  }

  public VistaKernelLib(VistaGlobalStore store, String duz, String duz2) {
    this.store = store == null ? VistaGlobalStore.empty() : store;
    this.activeDuz = (duz == null || duz.isBlank()) ? "1" : duz.trim();
    this.activeDuz2 = (duz2 == null || duz2.isBlank()) ? "500" : duz2.trim();
  }

  public VistaKernelLib withUser(String duz, String duz2) {
    return new VistaKernelLib(store, duz, duz2);
  }

  public VistaGlobalStore store() {
    return store;
  }

  // ==================== XLFDT ====================

  /** $$NOW^XLFDT -> YYYMMDD.HHMMSS */
  public static String nowFm() {
    LocalDateTime now = LocalDateTime.now();
    int yyy = now.getYear() - 1700;
    return String.format("%03d%02d%02d.%02d%02d%02d",
        yyy, now.getMonthValue(), now.getDayOfMonth(),
        now.getHour(), now.getMinute(), now.getSecond());
  }

  /** $$DT^XLFDT -> YYYMMDD (honors optional -Dvista.dt=YYYMMDD for deterministic snapshot replay) */
  public static String dtFm() {
    String override = System.getProperty("vista.dt");
    if (override != null && override.matches("[0-9]{7}")) return override;
    LocalDate d = LocalDate.now();
    return String.format("%03d%02d%02d", d.getYear() - 1700, d.getMonthValue(), d.getDayOfMonth());
  }

  /** $$FMTE^XLFDT(Y, FLAGS) — supports default ("MAR 14, 1965"), "5Z" ("03/14/1965"), "2Z" ("03/14/65") */
  public static String fmte(String fm, String flags) {
    if (fm == null || fm.isBlank()) return "";
    String s = fm.trim();
    String datePart = s.contains(".") ? s.substring(0, s.indexOf('.')) : s;
    String timePart = s.contains(".") ? s.substring(s.indexOf('.') + 1) : "";
    if (datePart.length() < 7) return s;
    try {
      int year = Integer.parseInt(datePart.substring(0, 3)) + 1700;
      int month = Integer.parseInt(datePart.substring(3, 5));
      int day = Integer.parseInt(datePart.substring(5, 7));
      String f = flags == null ? "" : flags.toUpperCase(Locale.ROOT);
      String timeSuffix = "";
      if (!timePart.isEmpty() && !f.contains("D")) {
        String tp = (timePart + "000000").substring(0, 6);
        String hh = tp.substring(0, 2);
        String mm = tp.substring(2, 4);
        String ss = tp.substring(4, 6);
        if (f.contains("S") || (!f.contains("M") && timePart.length() > 4 && !"00".equals(ss))) {
          timeSuffix = "@" + hh + ":" + mm + ":" + ss;
        } else {
          timeSuffix = "@" + hh + ":" + mm;
        }
      }
      if (f.startsWith("5")) {
        String sep = "/";
        if (f.contains("Z")) {
          return String.format("%02d%s%02d%s%04d%s", month, sep, day, sep, year, timeSuffix);
        }
        return month + sep + day + sep + year + timeSuffix;
      }
      if (f.startsWith("2")) {
        int yy = year % 100;
        if (f.contains("Z")) {
          return String.format("%02d/%02d/%02d%s", month, day, yy, timeSuffix);
        }
        return month + "/" + day + "/" + String.format("%02d", yy) + timeSuffix;
      }
      String mon = (month >= 1 && month <= 12) ? MONTHS_UPPER[month] : String.format("%02d", month);
      return String.format("%s %02d, %04d%s", mon, day, year, timeSuffix);
    } catch (NumberFormatException ex) {
      return s;
    }
  }

  /** $$FMADD^XLFDT(D, DAYS) */
  public static String fmAdd(String fm, int days) {
    LocalDate ld = parseFmDate(fm);
    if (ld == null) return fm == null ? "" : fm;
    LocalDate out = ld.plusDays(days);
    return String.format("%03d%02d%02d", out.getYear() - 1700, out.getMonthValue(), out.getDayOfMonth());
  }

  /** $$FMDIFF^XLFDT(D1, D2) -> days */
  public static long fmDiff(String d1, String d2) {
    LocalDate a = parseFmDate(d1);
    LocalDate b = parseFmDate(d2);
    if (a == null || b == null) return 0L;
    return ChronoUnit.DAYS.between(b, a);
  }

  public static LocalDate parseFmDate(String fm) {
    if (fm == null || fm.length() < 7) return null;
    String dp = fm.contains(".") ? fm.substring(0, fm.indexOf('.')) : fm;
    if (dp.length() < 7) return null;
    try {
      int y = Integer.parseInt(dp.substring(0, 3)) + 1700;
      int m = Integer.parseInt(dp.substring(3, 5));
      int d = Integer.parseInt(dp.substring(5, 7));
      if (m < 1 || m > 12 || d < 1 || d > 31) return null;
      return LocalDate.of(y, m, d);
    } catch (Exception ex) {
      return null;
    }
  }

  // ==================== XLFSTR ====================

  public static String up(String s) {
    return s == null ? "" : s.toUpperCase(Locale.ROOT);
  }

  public static String low(String s) {
    return s == null ? "" : s.toLowerCase(Locale.ROOT);
  }

  public static String trim(String s) {
    return s == null ? "" : s.trim();
  }

  public static String repeat(String ch, int count) {
    if (ch == null || count <= 0) return "";
    return ch.repeat(Math.min(count, 512));
  }

  public static String lj(String s, int width) {
    String v = s == null ? "" : s;
    if (v.length() >= width) return v.substring(0, width);
    return v + " ".repeat(width - v.length());
  }

  public static String rj(String s, int width) {
    String v = s == null ? "" : s;
    if (v.length() >= width) return v.substring(0, width);
    return " ".repeat(width - v.length()) + v;
  }

  // ==================== XPAR (Full ^XTV(8989.5) + ^XTV(8989.51) Precedence Resolution) ====================

  private static final List<String> DEFAULT_ALL_CHAIN = List.of("USR", "TEA", "LOC", "SRV", "DIV", "SYS", "PKG");

  /**
   * $$GET^XPAR(ENTITY, PARAM_NAME, INSTANCE) against live exported ^XTV(8989.5) and ^XTV(8989.51).
   * Implements true VistA entity precedence (USR -> TEA -> LOC -> SRV -> DIV -> SYS -> PKG),
   * explicit ^-delimited chains ("USR^DIV^SYS^PKG", "SYS^PKG", "PKG"), and exact variable pointers.
   */
  public String xparGet(String entity, String paramName) {
    return xparGet(entity, paramName, "1");
  }

  public String xparGet(String entity, String paramName, int instance) {
    return xparGet(entity, paramName, String.valueOf(instance));
  }

  public String xparGet(String entity, String paramName, String instance) {
    String ien = resolveBestXparValueIen(entity, paramName, instance);
    if (ien.isEmpty()) return "";
    return store.get("XTV89895", ien, "1");
  }

  /** GETWP^XPAR(WP, ENTITY, PARAM_NAME, INSTANCE) -> ordered word-processing lines from ^XTV(8989.5,IEN,2,N,0) */
  public List<String> xparGetWP(String entity, String paramName) {
    return xparGetWP(entity, paramName, "1");
  }

  public List<String> xparGetWP(String entity, String paramName, int instance) {
    return xparGetWP(entity, paramName, String.valueOf(instance));
  }

  public List<String> xparGetWP(String entity, String paramName, String instance) {
    String ien = resolveBestXparValueIen(entity, paramName, instance);
    if (ien.isEmpty()) return List.of();
    return store.getSubEntries("XTV89895", ien, "2");
  }

  /**
   * Exact VistA GETLST^XPAR entity-chain resolution: stops at the FIRST matching entity level
   * in the precedence chain that has any entries, returning ordered List of "INSTANCE^VALUE".
   */
  public List<String> xparGetListWinningEntity(String entity, String paramName) {
    String paramIen = findParamDefIen(paramName);
    if (paramIen.isEmpty()) return List.of();
    List<String> valIens = store.xparIndex().paramIenToValueIens().getOrDefault(paramIen, List.of());
    if (valIens.isEmpty()) return List.of();

    List<String> chain = parseEntityChain(entity);
    int bestRank = Integer.MAX_VALUE;
    String winningEnt = "";
    for (String ien : valIens) {
      String n0 = store.get("XTV89895", ien, "0");
      if (n0.isEmpty()) continue;
      String actualEnt = VistaGlobalStore.pieceOf(n0, "^", 1);
      int rank = rankAgainstChain(chain, actualEnt);
      if (rank < bestRank) {
        bestRank = rank;
        winningEnt = actualEnt;
      }
    }
    if (bestRank == Integer.MAX_VALUE || winningEnt.isEmpty()) return List.of();

    // Sort ascending by numeric IEN to match YottaDB $O(^XTV(8989.5,"AC",param,ent,inst,0)) lowest-IEN precedence
    List<String> orderedIens = new ArrayList<>(valIens);
    orderedIens.sort((a, b) -> {
      try {
        return Double.compare(Double.parseDouble(a), Double.parseDouble(b));
      } catch (NumberFormatException ex) {
        return a.compareTo(b);
      }
    });
    Map<String, String> byInst = new LinkedHashMap<>();
    for (String ien : orderedIens) {
      String n0 = store.get("XTV89895", ien, "0");
      if (n0.isEmpty()) continue;
      if (!winningEnt.equalsIgnoreCase(VistaGlobalStore.pieceOf(n0, "^", 1))) continue;
      String inst = VistaGlobalStore.pieceOf(n0, "^", 3);
      byInst.putIfAbsent(inst, store.get("XTV89895", ien, "1"));
    }
    List<String> sortedInsts = new ArrayList<>(byInst.keySet());
    sortedInsts.sort((a, b) -> {
      try {
        return Double.compare(Double.parseDouble(a), Double.parseDouble(b));
      } catch (NumberFormatException ex) {
        return a.compareTo(b);
      }
    });
    List<String> out = new ArrayList<>(sortedInsts.size());
    for (String inst : sortedInsts) {
      out.add(inst + "^" + byInst.get(inst));
    }
    return out;
  }

  /** GETLST^XPAR(LIST, ENTITY, PARAM_NAME) -> ordered List of "INSTANCE^VALUE" honoring entity precedence per instance */
  public List<String> xparGetList(String entity, String paramName) {
    String paramIen = findParamDefIen(paramName);
    if (paramIen.isEmpty()) return List.of();
    List<String> valIens = store.xparIndex().paramIenToValueIens().getOrDefault(paramIen, List.of());
    if (valIens.isEmpty()) return List.of();

    List<String> chain = parseEntityChain(entity);
    Map<String, Integer> bestRankByInst = new LinkedHashMap<>();
    Map<String, String> bestValByInst = new LinkedHashMap<>();

    for (String ien : valIens) {
      String n0 = store.get("XTV89895", ien, "0");
      if (n0.isEmpty()) continue;
      String actualEnt = VistaGlobalStore.pieceOf(n0, "^", 1);
      int rank = rankAgainstChain(chain, actualEnt);
      if (rank == Integer.MAX_VALUE) continue;
      String inst = VistaGlobalStore.pieceOf(n0, "^", 3);
      int prev = bestRankByInst.getOrDefault(inst, Integer.MAX_VALUE);
      if (rank < prev) {
        bestRankByInst.put(inst, rank);
        bestValByInst.put(inst, store.get("XTV89895", ien, "1"));
      }
    }

    List<String> sortedInsts = new ArrayList<>(bestValByInst.keySet());
    sortedInsts.sort((a, b) -> {
      try {
        return Double.compare(Double.parseDouble(a), Double.parseDouble(b));
      } catch (NumberFormatException ex) {
        return a.compareTo(b);
      }
    });
    List<String> out = new ArrayList<>(sortedInsts.size());
    for (String inst : sortedInsts) {
      out.add(inst + "^" + bestValByInst.get(inst));
    }
    return out;
  }

  private String resolveBestXparValueIen(String entity, String paramName, String instance) {
    if (paramName == null || paramName.isBlank()) return "";
    String paramIen = findParamDefIen(paramName);
    if (paramIen.isEmpty()) return "";
    List<String> valIens = store.xparIndex().paramIenToValueIens().getOrDefault(paramIen, List.of());
    if (valIens.isEmpty()) return "";

    String wantInst = (instance == null || instance.isBlank()) ? "1" : instance.trim();
    List<String> chain = parseEntityChain(entity);

    String bestIen = "";
    int bestRank = Integer.MAX_VALUE;
    for (String ien : valIens) {
      String n0 = store.get("XTV89895", ien, "0");
      if (n0.isEmpty()) continue;
      String inst = VistaGlobalStore.pieceOf(n0, "^", 3);
      if (!wantInst.equals(inst) && !(wantInst.equals("1") && inst.isEmpty())) continue;
      String actualEnt = VistaGlobalStore.pieceOf(n0, "^", 1);
      int rank = rankAgainstChain(chain, actualEnt);
      if (rank < bestRank) {
        bestRank = rank;
        bestIen = ien;
        if (bestRank == 0) break;
      }
    }
    return bestIen;
  }

  private String findParamDefIen(String paramName) {
    if (paramName == null || paramName.isBlank()) return "";
    String trimmed = paramName.trim();
    String target = trimmed.toUpperCase(Locale.ROOT);
    String byName = store.xparIndex().paramNameToIen().get(target);
    if (byName != null) return byName;
    // Allow direct numeric parameter IEN lookup (e.g. "42")
    if (store.exists("XTV898951", trimmed)) return trimmed;
    return "";
  }

  private List<String> parseEntityChain(String requested) {
    if (requested == null || requested.isBlank() || "ALL".equalsIgnoreCase(requested.trim())) {
      return DEFAULT_ALL_CHAIN;
    }
    String[] parts = requested.trim().split("\\^");
    List<String> chain = new ArrayList<>();
    for (String p : parts) {
      String tok = p.trim();
      if (tok.isEmpty()) continue;
      if ("ALL".equalsIgnoreCase(tok)) {
        chain.addAll(DEFAULT_ALL_CHAIN);
      } else {
        chain.add(tok);
      }
    }
    return chain.isEmpty() ? DEFAULT_ALL_CHAIN : chain;
  }

  private static String stripBacktick(String s) {
    String t = s == null ? "" : s.trim();
    return t.startsWith("`") ? t.substring(1).trim() : t;
  }

  private int rankAgainstChain(List<String> chain, String actualEnt) {
    if (actualEnt == null || actualEnt.isEmpty() || actualEnt.startsWith(";")) return Integer.MAX_VALUE;
    String kspDomain = store.piece("XTV89893", "1", "0", 1);
    String userService = store.piece("VA200", activeDuz, "5", 1);

    for (int i = 0; i < chain.size(); i++) {
      String spec = chain.get(i);
      if (spec.equalsIgnoreCase(actualEnt)) return i * 10;

      String upper = spec.toUpperCase(Locale.ROOT);
      // Explicit dot-qualified entity e.g. "USR.1", "USR.`1", "LOC.`23", "DIV.`500", "SRV.`5", "SYS.`400"
      if (upper.startsWith("USR.")) {
        String id = stripBacktick(spec.substring(4));
        if (actualEnt.equalsIgnoreCase(id + ";VA(200,")) return i * 10;
        continue;
      }
      if (upper.startsWith("LOC.")) {
        String id = stripBacktick(spec.substring(4));
        if (actualEnt.equalsIgnoreCase(id + ";SC(")) return i * 10;
        continue;
      }
      if (upper.startsWith("SRV.")) {
        String id = stripBacktick(spec.substring(4));
        if (actualEnt.equalsIgnoreCase(id + ";DIC(49,")) return i * 10;
        continue;
      }
      if (upper.startsWith("DIV.")) {
        String id = stripBacktick(spec.substring(4));
        if (actualEnt.equalsIgnoreCase(id + ";DIC(4,")) return i * 10;
        continue;
      }
      if (upper.startsWith("SYS.")) {
        String id = stripBacktick(spec.substring(4));
        if (actualEnt.equalsIgnoreCase(id + ";DIC(4.2,")) return i * 10;
        continue;
      }
      if (upper.startsWith("PKG.")) {
        if (actualEnt.contains(";DIC(9.4,")) return i * 10;
        continue;
      }

      // Standard VistA 3-letter entity class codes
      switch (upper) {
        case "USR" -> {
          if (actualEnt.equalsIgnoreCase(activeDuz + ";VA(200,")) return i * 10;
        }
        case "TEA" -> {
          // Only match TEA when explicitly requested (not in generic ALL without team context)
          if (chain.size() == 1 && actualEnt.contains(";OR(100.21,")) return i * 10 + 5;
        }
        case "LOC" -> {
          // Unqualified LOC in "ALL" does not invent a clinic context; only match when explicitly requested alone
          if (chain.size() == 1 && actualEnt.contains(";SC(")) return i * 10 + 5;
        }
        case "SRV" -> {
          if (!userService.isEmpty() && actualEnt.equalsIgnoreCase(userService + ";DIC(49,")) return i * 10;
        }
        case "DIV" -> {
          if (actualEnt.equalsIgnoreCase(activeDuz2 + ";DIC(4,")) return i * 10;
          if (chain.size() == 1 && actualEnt.contains(";DIC(4,")) return i * 10 + 5;
        }
        case "SYS" -> {
          if (!kspDomain.isEmpty() && actualEnt.equalsIgnoreCase(kspDomain + ";DIC(4.2,")) return i * 10;
          if (actualEnt.contains(";DIC(4.2,")) return i * 10 + 2;
        }
        case "PKG" -> {
          if (actualEnt.contains(";DIC(9.4,")) return i * 10;
        }
        default -> {
          // Handle raw variable pointer match already checked above
        }
      }
    }
    return Integer.MAX_VALUE;
  }

  // ==================== DIQ (GET1 / GETS) ====================

  /** $$GET1^DIQ(FILE, IEN, FIELD, FLAGS) for core VistA files */
  public String diqGet1(int fileNum, String ien, String fieldNum, String flags) {
    return diqGet1(String.valueOf(fileNum), ien, fieldNum, flags);
  }

  public String diqGet1(double fileNum, String ien, String fieldNum, String flags) {
    return diqGet1(String.valueOf(fileNum), ien, fieldNum, flags);
  }

  public String diqGet1(int fileNum, String ien, double fieldNum, String flags) {
    return diqGet1(String.valueOf(fileNum), ien, String.valueOf(fieldNum), flags);
  }

  public String diqGet1(int fileNum, String ien, String fieldNum) {
    return diqGet1(String.valueOf(fileNum), ien, fieldNum, "");
  }

  public String diqGet1(String fileNum, String ien, String fieldNum) {
    return diqGet1(fileNum, ien, fieldNum, "");
  }

  public String diqGet1(String fileNum, String ien, String fieldNum, String flags) {
    if (fileNum == null || ien == null || fieldNum == null) return "";
    String cleanIen = ien.endsWith(",") ? ien.substring(0, ien.length() - 1) : ien;
    String g = FILE_TO_GLOBAL.getOrDefault(fileNum.trim(), VistaGlobalStore.normalizeGlobalKey(fileNum));
    if (".01".equals(fieldNum.trim())) {
      return store.piece(g, cleanIen, "0", 1);
    }
    // Common File #2 (^DPT) fields
    if ("2".equals(fileNum.trim())) {
      return switch (fieldNum.trim()) {
        case ".02" -> store.piece("DPT", cleanIen, "0", 2);
        case ".03" -> {
          String raw = store.piece("DPT", cleanIen, "0", 3);
          yield (flags != null && flags.toUpperCase(Locale.ROOT).contains("I")) ? raw : fmte(raw, "");
        }
        case ".09" -> store.piece("DPT", cleanIen, "0", 9);
        case "991.01" -> store.piece("DPT", cleanIen, "MPI", 1);
        default -> store.get("DPT", cleanIen, "0");
      };
    }
    // Common File #200 (^VA(200)) fields
    if ("200".equals(fileNum.trim())) {
      return switch (fieldNum.trim()) {
        case "1" -> store.piece("VA200", cleanIen, "0", 2); // INITIAL
        case "8" -> store.piece("VA200", cleanIen, "0", 9); // TITLE
        default -> store.piece("VA200", cleanIen, "0", 1);
      };
    }
    // Generic fallback: if fieldNum is an integer piece on 0-node
    try {
      int p = Integer.parseInt(fieldNum.trim());
      if (p > 0) return store.piece(g, cleanIen, "0", p);
    } catch (NumberFormatException ignored) {}
    return store.piece(g, cleanIen, "0", 1);
  }

  // ==================== VADPT (DEM / ELIG / INP / ADD) ====================

  public record PatientDemographics(
      String dfn, String name, String ssn, String dobFm, String dobExt,
      int age, String sexCode, String sexName, String icn) {}

  /** DEM^VADPT against live ^DPT(DFN) */
  public PatientDemographics vadptDem(String dfn) {
    if (dfn == null || !store.exists("DPT", dfn)) {
      return new PatientDemographics(dfn == null ? "" : dfn, "", "", "", "", 0, "", "", "");
    }
    String n0 = store.get("DPT", dfn, "0");
    String name = VistaGlobalStore.pieceOf(n0, "^", 1);
    String sex = VistaGlobalStore.pieceOf(n0, "^", 2);
    String dobFm = VistaGlobalStore.pieceOf(n0, "^", 3);
    String ssn = VistaGlobalStore.pieceOf(n0, "^", 9);
    String icn = store.piece("DPT", dfn, "MPI", 1);
    LocalDate dob = parseFmDate(dobFm);
    int age = dob == null ? 0 : (int) ChronoUnit.YEARS.between(dob, LocalDate.of(2026, 12, 4));
    String sexName = "M".equalsIgnoreCase(sex) ? "MALE" : ("F".equalsIgnoreCase(sex) ? "FEMALE" : sex);
    return new PatientDemographics(dfn, name, ssn, dobFm, fmte(dobFm, "5Z"), age, sex, sexName, icn);
  }

  /** ADD^VADPT -> address pieces from ^DPT(DFN,".11") and phone from ^DPT(DFN,".13") */
  public Map<String, String> vadptAdd(String dfn) {
    String a11 = store.get("DPT", dfn, ".11");
    String a13 = store.get("DPT", dfn, ".13");
    Map<String, String> m = new LinkedHashMap<>();
    m.put("street1", VistaGlobalStore.pieceOf(a11, "^", 1));
    m.put("street2", VistaGlobalStore.pieceOf(a11, "^", 2));
    m.put("city", VistaGlobalStore.pieceOf(a11, "^", 4));
    m.put("state", VistaGlobalStore.pieceOf(a11, "^", 5));
    m.put("zip", VistaGlobalStore.pieceOf(a11, "^", 6));
    m.put("phone", VistaGlobalStore.pieceOf(a13, "^", 1));
    return m;
  }

  /** ELIG^VADPT -> eligibility / veteran / service-connected pieces */
  public Map<String, String> vadptElig(String dfn) {
    String vet = store.get("DPT", dfn, "VET");
    String n3 = store.get("DPT", dfn, ".3");
    String n36 = store.get("DPT", dfn, ".36");
    Map<String, String> m = new LinkedHashMap<>();
    m.put("veteran", VistaGlobalStore.pieceOf(vet, "^", 1));
    m.put("sc", VistaGlobalStore.pieceOf(n3, "^", 1));
    m.put("scPct", VistaGlobalStore.pieceOf(n3, "^", 2));
    m.put("primaryElig", VistaGlobalStore.pieceOf(n36, "^", 1));
    return m;
  }

  /** IN5^VADPT -> current inpatient ward/bed if present on ^DPT(DFN,".1") */
  public Map<String, String> vadptIn5(String dfn) {
    String ward = store.get("DPT", dfn, ".1");
    String bed = store.get("DPT", dfn, ".101");
    Map<String, String> m = new LinkedHashMap<>();
    m.put("ward", ward);
    m.put("roomBed", bed);
    m.put("admitted", ward.isEmpty() ? "0" : "1");
    return m;
  }

  /** $$GETICN^MPIF001(DFN) */
  public String mpifGetIcn(String dfn) {
    String icn = store.piece("DPT", dfn, "MPI", 1);
    return icn.isEmpty() ? "-1^NO ICN" : icn;
  }

  /** FileMan DIC lookup on B cross-reference */
  public List<String> dicFind(int fileNum, String prefix, int limit) {
    return dicFind(String.valueOf(fileNum), prefix, limit);
  }

  public List<String> dicFind(double fileNum, String prefix, int limit) {
    return dicFind(String.valueOf(fileNum), prefix, limit);
  }

  public List<String> dicFind(String fileNum, String prefix, int limit) {
    String g = FILE_TO_GLOBAL.getOrDefault(fileNum, VistaGlobalStore.normalizeGlobalKey(fileNum));
    return store.searchByNamePrefix(g, prefix, limit);
  }
}

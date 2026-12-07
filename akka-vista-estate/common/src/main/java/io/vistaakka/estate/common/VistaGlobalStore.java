package io.vistaakka.estate.common;

import io.vistaakka.estate.mumps.MumpsGlobalTree;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory FileMan global store loaded from live va-east auto-discovered globals
 * (va_east_globals_full.tsv), providing MUMPS-faithful $G, $P, $O, subnode, and "B" xref primitives.
 */
public final class VistaGlobalStore {

  // canonicalGlobalName (e.g. "DPT", "VA200", "XTV89895", "ORD10098") -> ien -> node -> raw value
  private final Map<String, Map<String, Map<String, String>>> globals;
  private volatile MumpsGlobalTree tree = MumpsGlobalTree.empty();

  public VistaGlobalStore(Map<String, Map<String, Map<String, String>>> globals) {
    this.globals = globals == null ? Map.of() : globals;
  }

  public void attachTree(MumpsGlobalTree tree) {
    this.tree = tree == null ? MumpsGlobalTree.empty() : tree;
  }

  public MumpsGlobalTree tree() {
    return tree;
  }

  /** Multi-subscript $G(^GLOBAL(s1,s2,...)) over Akka-projected FileMan tree (pure Java, zero MUMPS interpreter). */
  public String treeGet(String global, String... subs) {
    return tree.get(global, subs == null ? List.of() : List.of(subs));
  }

  /** Multi-subscript $D(^GLOBAL(s1,s2,...)) returning exact 0/1/10/11. */
  public int treeData(String global, String... subs) {
    return tree.data(global, subs == null ? List.of() : List.of(subs));
  }

  /** Multi-subscript $O(^GLOBAL(s1,...,lastSub), dir) returning next subscript (or "" at end). */
  public String treeOrder(String global, int dir, String... subs) {
    return tree.order(global, subs == null ? List.of("") : List.of(subs), dir);
  }

  /** Multi-subscript $P($G(^GLOBAL(s1,s2,...)), "^", piece). */
  public String treePiece(String global, int piece, String... subs) {
    return pieceOf(treeGet(global, subs), "^", piece);
  }

  /** Multi-subscript $P($G(^GLOBAL(s1,s2,...)), delim, piece). */
  public String treePieceDelim(String global, String delim, int piece, String... subs) {
    return pieceOf(treeGet(global, subs), delim, piece);
  }

  public static VistaGlobalStore empty() {
    return new VistaGlobalStore(Map.of());
  }

  /** Normalize any VistA global reference (^XTV(8989.5, or ^DPT( or DPT) to canonical short key. */
  public static String normalizeGlobalKey(String global) {
    if (global == null) return "";
    StringBuilder sb = new StringBuilder(global.length());
    for (int i = 0; i < global.length(); i++) {
      char c = global.charAt(i);
      if (Character.isLetterOrDigit(c) || c == '%') {
        sb.append(Character.toUpperCase(c));
      }
    }
    return sb.toString();
  }

  public static VistaGlobalStore loadTsv(Path path) throws IOException {
    Map<String, Map<String, Map<String, String>>> map = new LinkedHashMap<>();
    readTsvInto(path, map);
    // Auto-overlay complete va_east_xpar.tsv (ALL ^XTV(8989.5), ^XTV(8989.51), ^ORD(100.98), ^DIC(49), ^XTV(8989.3))
    Path siblingXpar = path.toAbsolutePath().resolveSibling("va_east_xpar.tsv");
    if (!path.toAbsolutePath().equals(siblingXpar) && Files.exists(siblingXpar)) {
      map.remove("XTV89895");
      map.remove("XTV898951");
      map.remove("ORD10098");
      map.remove("DIC49");
      map.remove("XTV89893");
      readTsvInto(siblingXpar, map);
    }
    return new VistaGlobalStore(map);
  }

  private static void readTsvInto(Path path, Map<String, Map<String, Map<String, String>>> map) throws IOException {
    try (BufferedReader br = Files.newBufferedReader(path, java.nio.charset.StandardCharsets.ISO_8859_1)) {
      String line;
      boolean first = true;
      while ((line = br.readLine()) != null) {
        if (first) {
          first = false;
          continue;
        }
        String[] cols = line.split("\t", 4);
        if (cols.length < 4) continue;
        String gKey = normalizeGlobalKey(cols[0]);
        map.computeIfAbsent(gKey, k -> new LinkedHashMap<>())
            .computeIfAbsent(cols[1], k -> new LinkedHashMap<>())
            .put(cols[2], cols[3]);
      }
    }
  }

  /** Lazily built O(1) XPAR index: paramName(UPPER) -> paramIen, and paramIen -> list of XTV89895 IENs. */
  public record XparIndex(Map<String, String> paramNameToIen, Map<String, List<String>> paramIenToValueIens) {}

  private volatile XparIndex cachedXparIndex;

  public XparIndex xparIndex() {
    XparIndex idx = cachedXparIndex;
    if (idx != null) return idx;
    synchronized (this) {
      if (cachedXparIndex != null) return cachedXparIndex;
      Map<String, String> nameToIen = new LinkedHashMap<>();
      var defs = resolveGlobal("XTV898951");
      if (defs != null) {
        for (var e : defs.entrySet()) {
          if ("0".equals(e.getKey())) continue;
          String n0 = e.getValue().getOrDefault("0", "");
          String name = pieceOf(n0, "^", 1).trim().toUpperCase(java.util.Locale.ROOT);
          if (!name.isEmpty()) {
            nameToIen.putIfAbsent(name, e.getKey());
          }
        }
      }
      Map<String, List<String>> byParam = new LinkedHashMap<>();
      var vals = resolveGlobal("XTV89895");
      if (vals != null) {
        for (var e : vals.entrySet()) {
          if ("0".equals(e.getKey())) continue;
          String n0 = e.getValue().getOrDefault("0", "");
          String pIen = pieceOf(n0, "^", 2);
          if (!pIen.isEmpty()) {
            byParam.computeIfAbsent(pIen, k -> new ArrayList<>()).add(e.getKey());
          }
        }
      }
      cachedXparIndex = new XparIndex(nameToIen, byParam);
      return cachedXparIndex;
    }
  }

  private Map<String, Map<String, String>> resolveGlobal(String global) {
    if (global == null || global.isEmpty()) return null;
    var g = globals.get(global);
    if (g != null) return g;
    return globals.get(normalizeGlobalKey(global));
  }

  /** MUMPS $G(^GLOBAL(IEN,NODE)) */
  public String get(String global, String ien, String node) {
    if (global == null || ien == null || node == null) return "";
    var g = resolveGlobal(global);
    if (g == null) return "";
    var rec = g.get(ien);
    if (rec == null) return "";
    return rec.getOrDefault(node, "");
  }

  /** Access 1-level numeric sub-entry dumped as sub:sub2 (e.g. ^ORD(100.98,18,1,1,0) -> node "1:1") */
  public String getSub(String global, String ien, String sub1, String sub2) {
    return get(global, ien, sub1 + ":" + sub2);
  }

  /** List all sub-entry values under a given sub1 prefix in numeric sub-key order (e.g. "2:1", "2:2", ..., "2:10") */
  public List<String> getSubEntries(String global, String ien, String sub1) {
    var g = resolveGlobal(global);
    if (g == null) return List.of();
    var rec = g.get(ien);
    if (rec == null) return List.of();
    String prefix = sub1 + ":";
    List<Map.Entry<String, String>> matched = new ArrayList<>();
    for (var e : rec.entrySet()) {
      if (e.getKey().startsWith(prefix)) {
        matched.add(e);
      }
    }
    matched.sort(Comparator.comparingDouble(e -> {
      try {
        return Double.parseDouble(e.getKey().substring(prefix.length()));
      } catch (NumberFormatException ex) {
        return Double.MAX_VALUE;
      }
    }));
    List<String> out = new ArrayList<>(matched.size());
    for (var e : matched) {
      out.add(e.getValue());
    }
    return out;
  }

  /** Return all nodes for a given IEN */
  public Map<String, String> getRecord(String global, String ien) {
    var g = resolveGlobal(global);
    if (g == null) return Map.of();
    return g.getOrDefault(ien, Map.of());
  }

  /** MUMPS $P($G(^GLOBAL(IEN,NODE)),"^",PIECE) (1-based piece) */
  public String piece(String global, String ien, String node, int piece) {
    return pieceOf(get(global, ien, node), "^", piece);
  }

  public String piece(String global, String ien, String node, String pieceStr) {
    try {
      return piece(global, ien, node, Integer.parseInt(pieceStr.trim()));
    } catch (Exception ex) {
      return "";
    }
  }

  /** MUMPS $P(STR,DELIM,PIECE) (1-based piece) */
  public static String pieceOf(String str, String delim, int piece) {
    if (str == null || str.isEmpty() || piece <= 0) return "";
    String regex = "^".equals(delim) ? "\\^" : java.util.regex.Pattern.quote(delim);
    String[] parts = str.split(regex, -1);
    return piece <= parts.length ? parts[piece - 1] : "";
  }

  /** MUMPS $D(^GLOBAL(IEN)) > 0 */
  public boolean exists(String global, String ien) {
    if (global == null || ien == null) return false;
    var g = resolveGlobal(global);
    return g != null && g.containsKey(ien);
  }

  /** MUMPS $O(^GLOBAL(IEN)) ordered numerically when possible (skips header "0") */
  public List<String> orderIens(String global) {
    var g = resolveGlobal(global);
    if (g == null || g.isEmpty()) return List.of();
    List<String> keys = new ArrayList<>();
    for (String k : g.keySet()) {
      if (!"0".equals(k)) keys.add(k);
    }
    keys.sort(Comparator.comparingDouble(k -> {
      try {
        return Double.parseDouble(k);
      } catch (NumberFormatException ex) {
        return Double.MAX_VALUE;
      }
    }));
    return Collections.unmodifiableList(keys);
  }

  /** Classic VistA "B" cross-reference prefix search on 0-node piece 1 */
  public List<String> searchByNamePrefix(String global, String prefix, int limit) {
    String pfx = prefix == null ? "" : prefix.toUpperCase();
    List<String> matches = new ArrayList<>();
    for (String ien : orderIens(global)) {
      String name = piece(global, ien, "0", 1);
      if (pfx.isEmpty() || name.toUpperCase().startsWith(pfx)) {
        matches.add(ien + "^" + name);
        if (limit > 0 && matches.size() >= limit) break;
      }
    }
    return matches;
  }

  /** Directional VistA long-list browser (FROM, DIR=1 forward or -1 reverse) over "B" xref */
  public List<String> browseByName(String global, String from, int dir, int limit) {
    String f = from == null ? "" : from.toUpperCase();
    List<Map.Entry<String, String>> entries = new ArrayList<>();
    for (String ien : orderIens(global)) {
      String name = piece(global, ien, "0", 1);
      if (!name.isEmpty()) entries.add(Map.entry(name, ien));
    }
    entries.sort(Comparator.comparing(e -> e.getKey().toUpperCase()));
    if (dir < 0) Collections.reverse(entries);
    List<String> out = new ArrayList<>();
    for (var e : entries) {
      int cmp = e.getKey().toUpperCase().compareTo(f);
      if ((dir >= 0 && (f.isEmpty() || cmp > 0)) || (dir < 0 && (f.isEmpty() || cmp < 0))) {
        out.add(e.getValue() + "^" + e.getKey());
        if (limit > 0 && out.size() >= limit) break;
      }
    }
    return out;
  }

  /** Format FileMan date (e.g. 2650314 -> 03/14/1965) */
  public static String formatFmDate(String fm) {
    if (fm == null || fm.length() < 7) return fm == null ? "" : fm;
    try {
      int yyy = Integer.parseInt(fm.substring(0, 3)) + 1700;
      String mm = fm.substring(3, 5);
      String dd = fm.substring(5, 7);
      return mm + "/" + dd + "/" + yyy;
    } catch (NumberFormatException ex) {
      return fm;
    }
  }

  public int globalCount() {
    return globals.size();
  }

  public Map<String, Map<String, Map<String, String>>> raw() {
    return globals;
  }
}

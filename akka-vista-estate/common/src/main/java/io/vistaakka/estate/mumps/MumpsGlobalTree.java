package io.vistaakka.estate.mumps;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * Pure Java 21 multi-subscript MUMPS global & local array tree with exact ANSI MUMPS
 * canonical subscript collation (canonical numbers first in numeric order, then ASCII strings).
 * Supports $G, $D (0/1/10/11), $O (forward & dir=-1), $Q, SET, KILL, MERGE, and $NA with zero YottaDB.
 */
public final class MumpsGlobalTree {

  /** ANSI MUMPS canonical subscript comparator: canonical numbers first (numeric), then ASCII strings. */
  public static final Comparator<String> MUMPS_COLLATOR = (a, b) -> {
    if (a.equals(b)) return 0;
    boolean aNum = isCanonicalNumber(a);
    boolean bNum = isCanonicalNumber(b);
    if (aNum && bNum) {
      return Double.compare(Double.parseDouble(a), Double.parseDouble(b));
    }
    if (aNum) return -1;
    if (bNum) return 1;
    return a.compareTo(b);
  };

  /** True iff s is a canonical MUMPS numeric string (e.g. "0", "-5", "100.98", ".5", "-.25", NOT "01" or "1.0"). */
  public static boolean isCanonicalNumber(String s) {
    if (s == null || s.isEmpty()) return false;
    if ("0".equals(s)) return true;
    int i = 0;
    int len = s.length();
    if (s.charAt(0) == '-') {
      i = 1;
      if (len == 1) return false;
    }
    int dotPos = -1;
    for (int j = i; j < len; j++) {
      char c = s.charAt(j);
      if (c == '.') {
        if (dotPos >= 0) return false;
        dotPos = j;
      } else if (c < '0' || c > '9') {
        return false;
      }
    }
    // Disallow lone "." or "-."
    if (dotPos == i && len == i + 1) return false;
    // Disallow leading zero before integer digits (e.g. "01", "-01", "0.5" -> canonical is ".5")
    if (s.charAt(i) == '0') return false;
    // Disallow trailing zero after decimal point or trailing dot (e.g. "1.", "1.0", ".50")
    if (dotPos >= 0 && (dotPos == len - 1 || s.charAt(len - 1) == '0')) return false;
    return true;
  }

  public static final class Node {
    public String value; // null if this node has no scalar data
    public TreeMap<String, Node> children;

    public boolean hasValue() {
      return value != null;
    }

    public boolean hasChildren() {
      return children != null && !children.isEmpty();
    }

    public int dataCode() {
      return (hasValue() ? 1 : 0) + (hasChildren() ? 10 : 0);
    }

    public TreeMap<String, Node> ensureChildren() {
      if (children == null) {
        children = new TreeMap<>(MUMPS_COLLATOR);
      }
      return children;
    }

    public Node deepCopy() {
      Node copy = new Node();
      copy.value = this.value;
      if (this.children != null && !this.children.isEmpty()) {
        copy.children = new TreeMap<>(MUMPS_COLLATOR);
        for (var e : this.children.entrySet()) {
          copy.children.put(e.getKey(), e.getValue().deepCopy());
        }
      }
      return copy;
    }
  }

  private final Map<String, Node> roots;

  public MumpsGlobalTree() {
    this.roots = new HashMap<>();
  }

  private MumpsGlobalTree(Map<String, Node> roots) {
    this.roots = roots;
  }

  public static MumpsGlobalTree empty() {
    return new MumpsGlobalTree();
  }

  /** Resolve va_east_global_tree.tsv.gz (preferred, GitHub-safe <10MB) or fallback va_east_global_tree.tsv. */
  public static Path resolveTreePath(Path dataDir) {
    if (dataDir == null) return null;
    Path gz = dataDir.resolve("va_east_global_tree.tsv.gz");
    if (Files.exists(gz)) return gz;
    Path raw = dataDir.resolve("va_east_global_tree.tsv");
    if (Files.exists(raw)) return raw;
    return null;
  }

  /** Load exported multi-subscript TSV or .tsv.gz (GNAME \t SUB1\x1FSUB2... \t VALUE) produced by ZVISTATREE.m */
  public static MumpsGlobalTree loadTreeTsv(Path path) throws IOException {
    MumpsGlobalTree tree = new MumpsGlobalTree();
    boolean isGz = path.getFileName().toString().toLowerCase(java.util.Locale.ROOT).endsWith(".gz");
    try (BufferedReader br = isGz
        ? new BufferedReader(
            new java.io.InputStreamReader(
                new java.util.zip.GZIPInputStream(new java.io.BufferedInputStream(Files.newInputStream(path), 65536), 65536),
                StandardCharsets.ISO_8859_1),
            65536)
        : Files.newBufferedReader(path, StandardCharsets.ISO_8859_1)) {
      String line;
      while ((line = br.readLine()) != null) {
        if (line.isEmpty()) continue;
        int t1 = line.indexOf('\t');
        if (t1 <= 0) continue;
        int t2 = line.indexOf('\t', t1 + 1);
        if (t2 < 0) continue;
        String gname = line.substring(0, t1);
        String subsRaw = line.substring(t1 + 1, t2);
        String val = line.substring(t2 + 1);
        List<String> subs = splitSubs(subsRaw);
        tree.set(gname, subs, val);
      }
    }
    return tree;
  }

  private static List<String> splitSubs(String subsRaw) {
    if (subsRaw.isEmpty()) return List.of();
    List<String> out = new ArrayList<>(4);
    int start = 0;
    int idx;
    while ((idx = subsRaw.indexOf('\u001f', start)) >= 0) {
      out.add(subsRaw.substring(start, idx));
      start = idx + 1;
    }
    out.add(subsRaw.substring(start));
    return out;
  }

  public int rootCount() {
    return roots.size();
  }

  public Node getRoot(String name) {
    return roots.get(normalizeRootName(name));
  }

  public static String normalizeRootName(String name) {
    if (name == null) return "";
    String s = name.trim();
    if (s.startsWith("^")) s = s.substring(1);
    return s;
  }

  public Node findNode(String rootName, List<String> subs) {
    Node cur = roots.get(normalizeRootName(rootName));
    if (cur == null) return null;
    if (subs == null || subs.isEmpty()) return cur;
    for (String sub : subs) {
      if (cur.children == null) return null;
      cur = cur.children.get(sub);
      if (cur == null) return null;
    }
    return cur;
  }

  /** MUMPS $G(root(subs...)) */
  public String get(String rootName, List<String> subs) {
    Node n = findNode(rootName, subs);
    return (n != null && n.value != null) ? n.value : "";
  }

  /** MUMPS $D(root(subs...)) -> 0, 1, 10, or 11 */
  public int data(String rootName, List<String> subs) {
    Node n = findNode(rootName, subs);
    return n == null ? 0 : n.dataCode();
  }

  /** MUMPS SET root(subs...) = val */
  public void set(String rootName, List<String> subs, String val) {
    String key = normalizeRootName(rootName);
    Node cur = roots.computeIfAbsent(key, k -> new Node());
    if (subs != null) {
      for (String sub : subs) {
        cur = cur.ensureChildren().computeIfAbsent(sub, k -> new Node());
      }
    }
    cur.value = val == null ? "" : val;
  }

  /** MUMPS KILL root(subs...) */
  public void kill(String rootName, List<String> subs) {
    String key = normalizeRootName(rootName);
    if (subs == null || subs.isEmpty()) {
      roots.remove(key);
      return;
    }
    Node root = roots.get(key);
    if (root == null) return;
    killRec(root, subs, 0);
    if (!root.hasValue() && !root.hasChildren()) {
      roots.remove(key);
    }
  }

  private void killRec(Node cur, List<String> subs, int idx) {
    if (cur.children == null) return;
    String sub = subs.get(idx);
    if (idx == subs.size() - 1) {
      cur.children.remove(sub);
      return;
    }
    Node next = cur.children.get(sub);
    if (next == null) return;
    killRec(next, subs, idx + 1);
    if (!next.hasValue() && !next.hasChildren()) {
      cur.children.remove(sub);
    }
  }

  /** MUMPS MERGE dst = src (deep-copies value and all descendants) */
  public void mergeFrom(String dstRoot, List<String> dstSubs, MumpsGlobalTree srcTree, String srcRoot, List<String> srcSubs) {
    Node srcNode = srcTree.findNode(srcRoot, srcSubs);
    if (srcNode == null) return;
    String key = normalizeRootName(dstRoot);
    Node dst = roots.computeIfAbsent(key, k -> new Node());
    if (dstSubs != null) {
      for (String sub : dstSubs) {
        dst = dst.ensureChildren().computeIfAbsent(sub, k -> new Node());
      }
    }
    mergeNodes(dst, srcNode);
  }

  private static void mergeNodes(Node dst, Node src) {
    if (src.value != null) {
      dst.value = src.value;
    }
    if (src.children != null) {
      for (var e : src.children.entrySet()) {
        Node childDst = dst.ensureChildren().computeIfAbsent(e.getKey(), k -> new Node());
        mergeNodes(childDst, e.getValue());
      }
    }
  }

  /** MUMPS $O(root(s1,...,sK), dir) where sK is the subscript being iterated */
  public String order(String rootName, List<String> subs, int dir) {
    if (subs == null || subs.isEmpty()) return "";
    List<String> parentSubs = subs.subList(0, subs.size() - 1);
    String curKey = subs.get(subs.size() - 1);
    Node parent = findNode(rootName, parentSubs);
    if (parent == null || parent.children == null || parent.children.isEmpty()) return "";
    NavigableMap<String, Node> map = parent.children;
    if (dir >= 0) {
      if (curKey.isEmpty()) {
        return map.firstKey();
      }
      String next = map.higherKey(curKey);
      return next == null ? "" : next;
    } else {
      if (curKey.isEmpty()) {
        return map.lastKey();
      }
      String prev = map.lowerKey(curKey);
      return prev == null ? "" : prev;
    }
  }

  /** MUMPS $Q(root(subs...)) -> full formatted next data-bearing reference, or "" */
  public String query(String rootName, List<String> subs, boolean isGlobal) {
    String cleanRoot = normalizeRootName(rootName);
    Node root = roots.get(cleanRoot);
    if (root == null) return "";
    List<String> path = new ArrayList<>();
    List<String> target = subs == null ? List.of() : subs;
    List<String> next = findNextQuery(root, target, 0, false, path);
    if (next == null) return "";
    return formatName((isGlobal ? "^" : "") + cleanRoot, next);
  }

  private List<String> findNextQuery(Node cur, List<String> target, int depth, boolean strictlyAfter, List<String> acc) {
    if (strictlyAfter && cur.hasValue()) {
      return new ArrayList<>(acc);
    }
    if (cur.children == null || cur.children.isEmpty()) return null;

    if (strictlyAfter) {
      for (var e : cur.children.entrySet()) {
        acc.add(e.getKey());
        List<String> found = findNextQuery(e.getValue(), target, depth + 1, true, acc);
        if (found != null) return found;
        acc.remove(acc.size() - 1);
      }
      return null;
    }

    if (depth >= target.size()) {
      // We are at the exact target node; any descendant is strictly after target
      for (var e : cur.children.entrySet()) {
        acc.add(e.getKey());
        List<String> found = findNextQuery(e.getValue(), target, depth + 1, true, acc);
        if (found != null) return found;
        acc.remove(acc.size() - 1);
      }
      return null;
    }

    String tKey = target.get(depth);
    Node exact = cur.children.get(tKey);
    if (exact != null) {
      acc.add(tKey);
      List<String> found = findNextQuery(exact, target, depth + 1, false, acc);
      if (found != null) return found;
      acc.remove(acc.size() - 1);
    }
    NavigableMap<String, Node> tail = cur.children.tailMap(tKey, false);
    for (var e : tail.entrySet()) {
      acc.add(e.getKey());
      List<String> found = findNextQuery(e.getValue(), target, depth + 1, true, acc);
      if (found != null) return found;
      acc.remove(acc.size() - 1);
    }
    return null;
  }

  /** MUMPS $NA(root(subs...)) canonical string formatting */
  public static String formatName(String rootWithPrefix, List<String> subs) {
    if (subs == null || subs.isEmpty()) return rootWithPrefix;
    StringBuilder sb = new StringBuilder(rootWithPrefix).append('(');
    for (int i = 0; i < subs.size(); i++) {
      if (i > 0) sb.append(',');
      String s = subs.get(i);
      if (isCanonicalNumber(s)) {
        sb.append(s);
      } else {
        sb.append('"').append(s.replace("\"", "\"\"")).append('"');
      }
    }
    sb.append(')');
    return sb.toString();
  }

  /** Lightweight per-RPC overlay over a shared read-only base tree (zero cross-RPC contamination). */
  public static final class Overlay {
    private final MumpsGlobalTree base;
    private final MumpsGlobalTree localWrites = new MumpsGlobalTree();
    private final java.util.Set<String> killedRoots = new java.util.HashSet<>();
    private final Map<String, List<List<String>>> killedPaths = new HashMap<>();

    public Overlay(MumpsGlobalTree base) {
      this.base = base == null ? MumpsGlobalTree.empty() : base;
    }

    private boolean isKilledInBase(String root, List<String> subs) {
      String r = normalizeRootName(root);
      if (killedRoots.contains(r)) return true;
      List<List<String>> kp = killedPaths.get(r);
      if (kp == null) return false;
      for (List<String> p : kp) {
        if (subs.size() >= p.size() && subs.subList(0, p.size()).equals(p)) {
          return true;
        }
      }
      return false;
    }

    public String get(String root, List<String> subs) {
      Node ln = localWrites.findNode(root, subs);
      if (ln != null && ln.hasValue()) return ln.value;
      if (isKilledInBase(root, subs)) return "";
      return base.get(root, subs);
    }

    public int data(String root, List<String> subs) {
      int ld = localWrites.data(root, subs);
      if (isKilledInBase(root, subs)) return ld;
      int bd = base.data(root, subs);
      int hasVal = ((ld & 1) != 0 || (bd & 1) != 0) ? 1 : 0;
      int hasChild = ((ld >= 10) || (bd >= 10)) ? 10 : 0;
      return hasVal + hasChild;
    }

    public void set(String root, List<String> subs, String val) {
      localWrites.set(root, subs, val);
    }

    public void kill(String root, List<String> subs) {
      String r = normalizeRootName(root);
      localWrites.kill(r, subs);
      if (subs == null || subs.isEmpty()) {
        killedRoots.add(r);
      } else {
        killedPaths.computeIfAbsent(r, k -> new ArrayList<>()).add(List.copyOf(subs));
      }
    }

    public String order(String root, List<String> subs, int dir) {
      if (subs == null || subs.isEmpty()) return "";
      String localNext = localWrites.order(root, subs, dir);
      List<String> parentSubs = subs.subList(0, subs.size() - 1);
      if (isKilledInBase(root, parentSubs)) {
        return localNext;
      }
      String baseNext = base.order(root, subs, dir);
      // Skip base keys that were individually killed
      while (!baseNext.isEmpty()) {
        List<String> probe = new ArrayList<>(parentSubs.size() + 1);
        probe.addAll(parentSubs);
        probe.add(baseNext);
        if (!isKilledInBase(root, probe)) break;
        baseNext = base.order(root, probe, dir);
      }
      if (localNext.isEmpty()) return baseNext;
      if (baseNext.isEmpty()) return localNext;
      int cmp = MUMPS_COLLATOR.compare(localNext, baseNext);
      return dir >= 0 ? (cmp <= 0 ? localNext : baseNext) : (cmp >= 0 ? localNext : baseNext);
    }

    public String query(String root, List<String> subs) {
      String r = normalizeRootName(root);
      String lq = localWrites.query(r, subs, true);
      if (killedRoots.contains(r)) return lq;
      String bq = base.query(r, subs, true);
      if (lq.isEmpty()) return bq;
      if (bq.isEmpty()) return lq;
      // Compare paths lexicographically in MUMPS collation order
      return compareGlobalRefs(lq, bq) <= 0 ? lq : bq;
    }

    private static int compareGlobalRefs(String a, String b) {
      List<String> sa = parseRefSubs(a);
      List<String> sb = parseRefSubs(b);
      int n = Math.min(sa.size(), sb.size());
      for (int i = 0; i < n; i++) {
        int c = MUMPS_COLLATOR.compare(sa.get(i), sb.get(i));
        if (c != 0) return c;
      }
      return Integer.compare(sa.size(), sb.size());
    }

    public static List<String> parseRefSubs(String ref) {
      int lp = ref.indexOf('(');
      int rp = ref.lastIndexOf(')');
      if (lp < 0 || rp <= lp) return List.of();
      String inner = ref.substring(lp + 1, rp);
      List<String> out = new ArrayList<>();
      StringBuilder cur = new StringBuilder();
      boolean inQ = false;
      for (int i = 0; i < inner.length(); i++) {
        char c = inner.charAt(i);
        if (inQ) {
          if (c == '"') {
            if (i + 1 < inner.length() && inner.charAt(i + 1) == '"') {
              cur.append('"');
              i++;
            } else {
              inQ = false;
            }
          } else {
            cur.append(c);
          }
        } else {
          if (c == '"') {
            inQ = true;
          } else if (c == ',') {
            out.add(cur.toString());
            cur.setLength(0);
          } else {
            cur.append(c);
          }
        }
      }
      out.add(cur.toString());
      return out;
    }

    public MumpsGlobalTree materializedCopy(String root, List<String> subs) {
      MumpsGlobalTree tmp = new MumpsGlobalTree();
      if (!isKilledInBase(root, subs)) {
        tmp.mergeFrom(root, subs, base, root, subs);
      }
      tmp.mergeFrom(root, subs, localWrites, root, subs);
      return tmp;
    }
  }
}

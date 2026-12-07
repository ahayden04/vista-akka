package io.vistaakka.estate.mumps;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Loads and parses VistA MUMPS (.m) routines lazily from a bundled zip archive
 * (vehu_tail_routines.zip), directory, or in-memory test map into indexed ParsedRoutine structures.
 */
public final class MumpsRoutineLoader {

  public record RoutineLine(
      int lineNo,
      String label,
      List<String> formals,
      int dotLevel,
      String code,
      String rawLine) {}

  public static final class ParsedRoutine {
    public final String name;
    public final List<RoutineLine> lines;
    public final Map<String, Integer> labelToIndex;

    public ParsedRoutine(String name, List<RoutineLine> lines, Map<String, Integer> labelToIndex) {
      this.name = name;
      this.lines = lines;
      this.labelToIndex = labelToIndex;
    }

    public int resolveOffset(String tag, int offset) {
      if (tag == null || tag.isEmpty()) {
        int idx = offset - 1;
        return (idx >= 0 && idx < lines.size()) ? idx : -1;
      }
      Integer base = labelToIndex.get(tag);
      if (base == null) return -1;
      int idx = base + offset;
      return (idx >= 0 && idx < lines.size()) ? idx : -1;
    }
  }

  private final ZipFile zipFile;
  private final Path dirPath;
  private final Map<String, String> inMemory = new ConcurrentHashMap<>();
  private final Map<String, ParsedRoutine> cache = new ConcurrentHashMap<>();
  private static final ParsedRoutine MISSING = new ParsedRoutine("", List.of(), Map.of());

  public MumpsRoutineLoader() {
    this.zipFile = null;
    this.dirPath = null;
  }

  public MumpsRoutineLoader(Path source) throws IOException {
    if (source != null && Files.isRegularFile(source) && source.toString().endsWith(".zip")) {
      this.zipFile = new ZipFile(source.toFile(), StandardCharsets.ISO_8859_1);
      this.dirPath = null;
    } else if (source != null && Files.isDirectory(source)) {
      this.zipFile = null;
      this.dirPath = source;
    } else {
      this.zipFile = null;
      this.dirPath = null;
    }
  }

  public void registerSource(String routineName, String mumpsSource) {
    String key = normalizeRoutine(routineName);
    inMemory.put(key, mumpsSource);
    cache.remove(key);
  }

  public static String normalizeRoutine(String name) {
    if (name == null) return "";
    String s = name.trim();
    if (s.startsWith("^")) s = s.substring(1);
    if (s.endsWith(".m")) s = s.substring(0, s.length() - 2);
    // Reject path traversal or non-identifier characters in directory-backed routine lookup
    if (s.contains("/") || s.contains("\\") || s.contains("..") || s.indexOf('\0') >= 0) {
      return "";
    }
    return s;
  }

  public ParsedRoutine load(String routineName) {
    String key = normalizeRoutine(routineName);
    if (key.isEmpty()) return null;
    ParsedRoutine pr = cache.get(key);
    if (pr != null) return pr == MISSING ? null : pr;
    String raw = readRawSource(key);
    if (raw == null) {
      cache.put(key, MISSING);
      return null;
    }
    ParsedRoutine parsed = parse(key, raw);
    cache.put(key, parsed);
    return parsed;
  }

  private String readRawSource(String key) {
    String mem = inMemory.get(key);
    if (mem != null) return mem;
    if (zipFile != null) {
      synchronized (zipFile) {
        ZipEntry ze = zipFile.getEntry(key + ".m");
        if (ze == null) ze = zipFile.getEntry(key.toUpperCase() + ".m");
        if (ze == null && key.startsWith("%")) {
          String under = "_" + key.substring(1);
          ze = zipFile.getEntry(under + ".m");
          if (ze == null) ze = zipFile.getEntry(under.toUpperCase() + ".m");
        }
        if (ze != null) {
          try (BufferedReader br = new BufferedReader(new InputStreamReader(zipFile.getInputStream(ze), StandardCharsets.ISO_8859_1))) {
            StringBuilder sb = new StringBuilder(2048);
            String ln;
            while ((ln = br.readLine()) != null) {
              sb.append(ln).append('\n');
            }
            return sb.toString();
          } catch (IOException ignored) {}
        }
      }
    }
    if (dirPath != null) {
      Path p = dirPath.resolve(key + ".m");
      if (!Files.exists(p) && key.startsWith("%")) {
        p = dirPath.resolve("_" + key.substring(1) + ".m");
      }
      if (Files.exists(p)) {
        try {
          return Files.readString(p, StandardCharsets.ISO_8859_1);
        } catch (IOException ignored) {}
      }
    }
    return null;
  }

  public static ParsedRoutine parse(String name, String source) {
    String[] rawLines = source.replace("\r\n", "\n").replace("\r", "\n").split("\n", -1);
    List<RoutineLine> lines = new ArrayList<>(rawLines.length);
    Map<String, Integer> labelMap = new HashMap<>();
    for (int i = 0; i < rawLines.length; i++) {
      String raw = rawLines[i];
      if (i == rawLines.length - 1 && raw.isEmpty()) break;
      String label = "";
      List<String> formals = List.of();
      int pos = 0;
      int len = raw.length();
      // Label starts at column 0 if not space/tab
      if (len > 0 && raw.charAt(0) != ' ' && raw.charAt(0) != '\t') {
        int start = 0;
        while (pos < len) {
          char c = raw.charAt(pos);
          if (c == ' ' || c == '\t' || c == '(' || c == ';') break;
          pos++;
        }
        label = raw.substring(start, pos);
        if (!label.isEmpty()) {
          labelMap.putIfAbsent(label, lines.size());
        }
        if (pos < len && raw.charAt(pos) == '(') {
          int close = raw.indexOf(')', pos);
          if (close > pos) {
            String fStr = raw.substring(pos + 1, close).trim();
            if (!fStr.isEmpty()) {
              List<String> fl = new ArrayList<>();
              for (String f : fStr.split(",")) {
                String ft = f.trim();
                if (!ft.isEmpty()) fl.add(ft);
              }
              formals = fl;
            }
            pos = close + 1;
          }
        }
      }
      // Skip leading whitespace after label
      while (pos < len && (raw.charAt(pos) == ' ' || raw.charAt(pos) == '\t')) pos++;
      // Count dot-block indentation level (". ", ".. ", ". . ", etc.)
      int dotLevel = 0;
      while (pos < len && raw.charAt(pos) == '.') {
        dotLevel++;
        pos++;
        while (pos < len && (raw.charAt(pos) == ' ' || raw.charAt(pos) == '\t')) pos++;
      }
      String code = pos < len ? raw.substring(pos) : "";
      lines.add(new RoutineLine(lines.size() + 1, label, formals, dotLevel, code, raw));
    }
    return new ParsedRoutine(name, lines, labelMap);
  }
}

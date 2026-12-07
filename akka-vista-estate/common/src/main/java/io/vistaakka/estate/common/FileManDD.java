package io.vistaakka.estate.common;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-typed FileMan ^DD schema metadata & bidirectional ^-piece global node mapper.
 */
public final class FileManDD {
  private FileManDD() {}

  public record FieldSpec(
      String fieldNum,
      String name,
      String javaField,
      String fmType,
      String node,
      String piece,
      String pointerFile,
      List<String> codes,
      boolean required) {}

  public record FileSchema(
      String fileNum,
      String name,
      String global,
      List<FieldSpec> fields) {

    /** Extract field values keyed by fieldNum from raw MUMPS ^GLOBAL(IEN, node) lines. */
    public Map<String, String> parseRawNodes(Map<String, String> rawNodes) {
      Map<String, String> out = new LinkedHashMap<>();
      if (rawNodes == null || rawNodes.isEmpty()) return out;
      for (FieldSpec f : fields) {
        if (f.node() == null || f.node().isEmpty() || f.piece() == null || f.piece().isEmpty()) continue;
        String raw = rawNodes.get(f.node());
        if (raw == null || raw.isEmpty()) continue;
        String val = extractPiece(raw, f.piece());
        if (val != null && !val.isEmpty()) {
          out.put(f.fieldNum(), val);
        }
      }
      return out;
    }

    /** Serialize field values keyed by fieldNum back into raw ^-delimited MUMPS nodes. */
    public Map<String, String> toRawNodes(Map<String, String> fieldValues) {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
      if (fieldValues == null) return Map.of();
      for (FieldSpec f : fields) {
        String val = fieldValues.get(f.fieldNum());
        if (val == null || val.isEmpty()) continue;
        int p = parsePositiveInt(f.piece());
        if (p <= 0 || f.node() == null || f.node().isEmpty()) continue;
        byNode.computeIfAbsent(f.node(), k -> new LinkedHashMap<>()).put(p, val);
      }
      Map<String, String> out = new LinkedHashMap<>();
      for (var entry : byNode.entrySet()) {
        int maxP = entry.getValue().keySet().stream().mapToInt(Integer::intValue).max().orElse(0);
        String[] parts = new String[maxP];
        for (int i = 0; i < maxP; i++) {
          parts[i] = entry.getValue().getOrDefault(i + 1, "");
        }
        out.put(entry.getKey(), String.join("^", parts));
      }
      return out;
    }

    /** Validate field values against real ^DD Set-of-Codes and numeric constraints. */
    public List<String> validate(Map<String, String> fieldValues) {
      List<String> errors = new ArrayList<>();
      if (fieldValues == null) return errors;
      for (FieldSpec f : fields) {
        String val = fieldValues.get(f.fieldNum());
        if (val == null || val.isEmpty()) continue;
        if ("NUMBER".equals(f.fmType())) {
          try {
            Double.parseDouble(val);
          } catch (NumberFormatException ex) {
            errors.add("Field " + f.fieldNum() + " (" + f.name() + ") expects NUMBER, got: " + val);
          }
        }
        if ("SET_OF_CODES".equals(f.fmType()) && f.codes() != null && !f.codes().isEmpty()) {
          boolean match = false;
          for (String c : f.codes()) {
            int idx = c.indexOf(':');
            String codeKey = idx > 0 ? c.substring(0, idx) : c;
            if (codeKey.equals(val) || c.equals(val)) {
              match = true;
              break;
            }
          }
          if (!match) {
            errors.add("Field " + f.fieldNum() + " (" + f.name() + ") invalid code: " + val);
          }
        }
      }
      return errors;
    }
  }

  public static String extractPiece(String raw, String pieceSpec) {
    if (raw == null || pieceSpec == null || pieceSpec.isEmpty()) return "";
    int p = parsePositiveInt(pieceSpec);
    if (p <= 0) return "";
    String[] parts = raw.split("\\^", -1);
    return (p <= parts.length) ? parts[p - 1] : "";
  }

  public static Double parseDoubleOrNull(String s) {
    if (s == null || s.isBlank()) return null;
    try {
      return Double.parseDouble(s.trim());
    } catch (NumberFormatException ex) {
      return null;
    }
  }

  public static String buildNodeFromPieces(Map<Integer, String> pieces) {
    if (pieces == null || pieces.isEmpty()) return "";
    int maxP = pieces.keySet().stream().mapToInt(Integer::intValue).max().orElse(0);
    String[] arr = new String[maxP];
    for (int i = 0; i < maxP; i++) {
      arr[i] = pieces.getOrDefault(i + 1, "");
    }
    return String.join("^", arr);
  }

  private static int parsePositiveInt(String s) {
    if (s == null || s.isEmpty()) return -1;
    try {
      return Integer.parseInt(s.trim());
    } catch (NumberFormatException ex) {
      return -1;
    }
  }
}

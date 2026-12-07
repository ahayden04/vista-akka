package main

import (
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"path/filepath"
	"sort"
	"strconv"
	"strings"
)

type FileInfo struct {
	FileNum     string `json:"file_num"`
	Name        string `json:"name"`
	Global      string `json:"global"`
	FieldCount  int    `json:"field_count"`
	RecordCount int    `json:"record_count"`
}

type RPCInfo struct {
	IEN     string `json:"ien"`
	Name    string `json:"name"`
	Tag     string `json:"tag"`
	Routine string `json:"routine"`
	Desc    string `json:"desc"`
}

type PackageNode struct {
	IEN          int        `json:"ien"`
	Name         string     `json:"name"`
	Prefix       string     `json:"prefix"`
	Description  string     `json:"description"`
	Tier         string     `json:"tier"`
	Wave         int        `json:"wave"`
	ParityStatus string     `json:"parity_status"`
	SpecSummary  string     `json:"spec_summary"`
	Files        []FileInfo `json:"files"`
	RPCs         []RPCInfo  `json:"rpcs"`
	RoutineCount int        `json:"routine_count"`
}

type PackageGraph struct {
	Summary  map[string]int `json:"summary"`
	Packages []PackageNode  `json:"packages"`
}

type DDField struct {
	FieldNum    string   `json:"field_num"`
	Name        string   `json:"name"`
	JavaField   string   `json:"java_field"`
	JavaType    string   `json:"java_type"`
	FMType      string   `json:"fm_type"`
	TypeSpec    string   `json:"type_spec"`
	PointerFile string   `json:"pointer_file,omitempty"`
	Codes       []string `json:"codes,omitempty"`
	Node        string   `json:"node"`
	Piece       string   `json:"piece"`
	Subfile     string   `json:"subfile,omitempty"`
	Required    bool     `json:"required,omitempty"`
}

type DDFileSchema struct {
	FileNum     string    `json:"file_num"`
	Name        string    `json:"name"`
	Global      string    `json:"global"`
	RecordCount int       `json:"record_count"`
	Fields      []DDField `json:"fields"`
}

type DDSchemaCatalog struct {
	TotalFilesWithDD int                     `json:"total_files_with_dd"`
	TotalFields      int                     `json:"total_fields"`
	PackagesWithDD   int                     `json:"packages_with_dd"`
	Files            map[string]DDFileSchema `json:"files"`
}

type TypedField struct {
	DDField
	SafeName string
	PieceInt int
}

func javaIdent(prefix string, ien int) string {
	var b strings.Builder
	for _, r := range strings.ToUpper(prefix) {
		if (r >= 'A' && r <= 'Z') || (r >= '0' && r <= '9') {
			b.WriteRune(r)
		}
	}
	s := b.String()
	if s == "" || (s[0] >= '0' && s[0] <= '9') {
		s = "Pkg" + s
	}
	return fmt.Sprintf("%s%d", s, ien)
}

func safeMethodSuffix(fileNum string) string {
	var b strings.Builder
	for _, r := range fileNum {
		if (r >= '0' && r <= '9') || (r >= 'A' && r <= 'Z') || (r >= 'a' && r <= 'z') {
			b.WriteRune(r)
		} else {
			b.WriteByte('_')
		}
	}
	return b.String()
}

func slugify(s string) string {
	var b strings.Builder
	prev := false
	for _, r := range strings.ToLower(s) {
		if (r >= 'a' && r <= 'z') || (r >= '0' && r <= '9') {
			b.WriteRune(r)
			prev = false
		} else if !prev {
			b.WriteByte('-')
			prev = true
		}
	}
	return strings.Trim(b.String(), "-")
}

func escJava(s string) string {
	var b strings.Builder
	for _, r := range s {
		switch r {
		case '\\':
			b.WriteString("\\\\")
		case '"':
			b.WriteString("\\\"")
		case '\n', '\r', '\t':
			b.WriteByte(' ')
		default:
			if r >= 32 && r < 127 {
				b.WriteRune(r)
			}
		}
	}
	return b.String()
}

func writeParentPom(root string, modules []string) {
	var mods strings.Builder
	for _, m := range modules {
		fmt.Fprintf(&mods, "        <module>%s</module>\n", m)
	}
	pom := fmt.Sprintf(`<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <groupId>io.vistaakka</groupId>
    <artifactId>akka-vista-estate</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>pom</packaging>
    <name>VistA Full Estate Strongly-Typed ^DD Akka SDK 3.7.3 Modules</name>
    <modules>
%s    </modules>
</project>
`, mods.String())
	_ = os.WriteFile(filepath.Join(root, "pom.xml"), []byte(pom), 0o644)
}

func writeCommonModule(root string) {
	dir := filepath.Join(root, "common")
	_ = os.MkdirAll(filepath.Join(dir, "src", "main", "java", "io", "vistaakka", "estate", "common"), 0o755)
	pom := `<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>io.akka</groupId>
        <artifactId>akka-javasdk-parent</artifactId>
        <version>3.7.3</version>
    </parent>
    <groupId>io.vistaakka.estate</groupId>
    <artifactId>akka-vista-common</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>
</project>
`
	_ = os.WriteFile(filepath.Join(dir, "pom.xml"), []byte(pom), 0o644)

	fileManSchema := `package io.vistaakka.estate.common;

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
`
	_ = os.WriteFile(filepath.Join(dir, "src", "main", "java", "io", "vistaakka", "estate", "common", "FileManDD.java"), []byte(fileManSchema), 0o644)

	rpcCommon := `package io.vistaakka.estate.common;

import java.util.List;
import java.util.Map;

/**
 * Shared contract for translated VistA MUMPS -> Akka Java RPC implementations and live shadow comparison.
 */
public final class VistaRpc {
  private VistaRpc() {}

  public record RpcRequest(
      String rpcName,
      String site,
      String duz,
      List<String> args,
      Map<String, Map<String, Map<String, String>>> globalSnapshot) {
    public String arg(int idx) {
      return (args != null && idx >= 0 && idx < args.size() && args.get(idx) != null) ? args.get(idx) : "";
    }
  }

  public record RpcResponse(
      String rpcName,
      String returnType,
      List<String> lines,
      String singleValue,
      boolean supported) {

    public static RpcResponse single(String rpcName, String val) {
      String v = val == null ? "" : val;
      return new RpcResponse(rpcName, "SINGLE", List.of(v), v, true);
    }

    public static RpcResponse array(String rpcName, List<String> lines) {
      List<String> safe = lines == null ? List.of() : List.copyOf(lines);
      return new RpcResponse(rpcName, "ARRAY", safe, safe.isEmpty() ? "" : safe.get(0), true);
    }

    public static RpcResponse unsupported(String rpcName, String reason) {
      return new RpcResponse(rpcName, "UNSUPPORTED", List.of(reason), reason, false);
    }
  }
}
`
	_ = os.WriteFile(filepath.Join(dir, "src", "main", "java", "io", "vistaakka", "estate", "common", "VistaRpc.java"), []byte(rpcCommon), 0o644)
}

func writeWavePom(dir, artifactId string) {
	pom := fmt.Sprintf(`<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>io.akka</groupId>
        <artifactId>akka-javasdk-parent</artifactId>
        <version>3.7.3</version>
    </parent>
    <groupId>io.vistaakka.estate</groupId>
    <artifactId>%s</artifactId>
    <version>1.0-SNAPSHOT</version>
    <packaging>jar</packaging>
    <dependencies>
        <dependency>
            <groupId>io.vistaakka.estate</groupId>
            <artifactId>akka-vista-common</artifactId>
            <version>1.0-SNAPSHOT</version>
        </dependency>
    </dependencies>
</project>
`, artifactId)
	_ = os.WriteFile(filepath.Join(dir, "pom.xml"), []byte(pom), 0o644)
}

func pickPrimaryFile(p PackageNode, dd DDSchemaCatalog) *DDFileSchema {
	var best *DDFileSchema
	for _, f := range p.Files {
		s, ok := dd.Files[f.FileNum]
		if !ok || len(s.Fields) == 0 {
			continue
		}
		sc := s
		if best == nil || (sc.RecordCount > best.RecordCount) || (sc.RecordCount == best.RecordCount && len(sc.Fields) > len(best.Fields)) {
			best = &sc
		}
	}
	return best
}

func selectTypedFields(schema *DDFileSchema) []TypedField {
	if schema == nil {
		return nil
	}
	reserved := map[string]bool{
		"ien": true, "site": true, "fileNum": true, "extendedFields": true,
		"class": true, "hashCode": true, "toString": true, "equals": true, "notify": true, "wait": true,
	}
	used := map[string]int{}
	var candidates []TypedField
	// Prioritize scalar fields on node "0" with positive piece numbers first, then other scalar fields
	for _, f := range schema.Fields {
		if f.FMType == "MULTIPLE" || f.FMType == "WORD_PROCESSING" || f.FMType == "COMPUTED" {
			continue
		}
		if f.JavaType != "String" && f.JavaType != "Double" {
			continue
		}
		pInt, _ := strconv.Atoi(strings.TrimSpace(f.Piece))
		name := f.JavaField
		if reserved[name] || name == "" {
			name = "fm" + safeMethodSuffix(f.FieldNum)
		}
		if c := used[name]; c > 0 {
			used[name] = c + 1
			name = fmt.Sprintf("%s_%d", name, c+1)
		} else {
			used[name] = 1
		}
		candidates = append(candidates, TypedField{DDField: f, SafeName: name, PieceInt: pInt})
	}
	sort.SliceStable(candidates, func(i, j int) bool {
		iZero := candidates[i].Node == "0" && candidates[i].PieceInt > 0
		jZero := candidates[j].Node == "0" && candidates[j].PieceInt > 0
		if iZero != jZero {
			return iZero
		}
		if iZero && jZero && candidates[i].PieceInt != candidates[j].PieceInt {
			return candidates[i].PieceInt < candidates[j].PieceInt
		}
		return false
	})
	if len(candidates) > 18 {
		candidates = candidates[:18]
	}
	return candidates
}

// Emit per-file FileManDD.FileSchema helper methods (chunked so no JVM method ever exceeds 64 KB)
func emitSchemaMethods(p PackageNode, dd DDSchemaCatalog) (string, string, int, int) {
	var methods strings.Builder
	var regCalls strings.Builder
	filesWithDD := 0
	totalFields := 0
	seenFile := map[string]bool{}

	for _, f := range p.Files {
		if seenFile[f.FileNum] {
			continue
		}
		seenFile[f.FileNum] = true
		s, ok := dd.Files[f.FileNum]
		if !ok || len(s.Fields) == 0 {
			continue
		}
		filesWithDD++
		totalFields += len(s.Fields)
		sfx := safeMethodSuffix(f.FileNum)

		// Split field additions into chunks of 80 fields per helper method to stay well under JVM 64KB bytecode cap
		chunkSize := 80
		numChunks := (len(s.Fields) + chunkSize - 1) / chunkSize
		for ci := 0; ci < numChunks; ci++ {
			start := ci * chunkSize
			end := min(len(s.Fields), start+chunkSize)
			fmt.Fprintf(&methods, "  private static void addFields_%s_%d(List<FileManDD.FieldSpec> list) {\n", sfx, ci)
			for _, fld := range s.Fields[start:end] {
				var codeList string
				if len(fld.Codes) > 0 {
					var cs []string
					for idx, c := range fld.Codes {
						if idx >= 12 {
							break
						}
						cs = append(cs, fmt.Sprintf("\"%s\"", escJava(c)))
					}
					codeList = "List.of(" + strings.Join(cs, ", ") + ")"
				} else {
					codeList = "List.of()"
				}
				fmt.Fprintf(&methods, "    list.add(new FileManDD.FieldSpec(\"%s\", \"%s\", \"%s\", \"%s\", \"%s\", \"%s\", \"%s\", %s, %t));\n",
					escJava(fld.FieldNum), escJava(fld.Name), escJava(fld.JavaField), escJava(fld.FMType),
					escJava(fld.Node), escJava(fld.Piece), escJava(fld.PointerFile), codeList, fld.Required)
			}
			methods.WriteString("  }\n\n")
		}
		fmt.Fprintf(&methods, "  private static FileManDD.FileSchema buildSchema_%s() {\n", sfx)
		fmt.Fprintf(&methods, "    List<FileManDD.FieldSpec> list = new ArrayList<>(%d);\n", len(s.Fields))
		for ci := 0; ci < numChunks; ci++ {
			fmt.Fprintf(&methods, "    addFields_%s_%d(list);\n", sfx, ci)
		}
		fmt.Fprintf(&methods, "    return new FileManDD.FileSchema(\"%s\", \"%s\", \"%s\", List.copyOf(list));\n  }\n\n",
			escJava(s.FileNum), escJava(s.Name), escJava(s.Global))
		fmt.Fprintf(&regCalls, "    map.put(\"%s\", buildSchema_%s());\n", escJava(s.FileNum), sfx)
	}
	return methods.String(), regCalls.String(), filesWithDD, totalFields
}

func generatePackageCode(waveDir, javaPkg string, p PackageNode, dd DDSchemaCatalog, isEntity bool) (int, int) {
	cls := javaIdent(p.Prefix, p.IEN)
	compId := "vista-" + slugify(fmt.Sprintf("%s-%d", p.Prefix, p.IEN))
	typePrefix := slugify(fmt.Sprintf("%s-%d", p.Prefix, p.IEN))

	primary := pickPrimaryFile(p, dd)
	typedFields := selectTypedFields(primary)
	schemaMethods, regCalls, filesWithDD, totalFields := emitSchemaMethods(p, dd)

	primaryFileNum := "FILEMAN_DEFAULT"
	primaryGlobal := "^TMP"
	if primary != nil {
		primaryFileNum = escJava(primary.FileNum)
		primaryGlobal = escJava(primary.Global)
	} else if len(p.Files) > 0 {
		primaryFileNum = escJava(p.Files[0].FileNum)
		primaryGlobal = escJava(p.Files[0].Global)
	}
	sampleRpc := escJava(p.Prefix) + "_DEFAULT_RPC"
	if len(p.RPCs) > 0 {
		sampleRpc = escJava(p.RPCs[0].Name)
	}

	// Build PrimaryRecord fields, fromFileManNodes(), toFileManNodes()
	var recParams, fromArgs, toNodeLines, testRecArgs, testNodeMap, testAsserts strings.Builder
	recParams.WriteString("      String ien,\n      String site,\n      String fileNum")
	fromArgs.WriteString("ien, site, \"" + primaryFileNum + "\"")
	testRecArgs.WriteString("\"1001\", \"va-east\", \"" + primaryFileNum + "\"")

	zeroNodePieces := map[int]string{}
	for _, tf := range typedFields {
		fmt.Fprintf(&recParams, ",\n      %s %s", tf.JavaType, tf.SafeName)
		nodeLit := escJava(tf.Node)
		pieceLit := escJava(tf.Piece)
		if tf.JavaType == "Double" {
			fmt.Fprintf(&fromArgs, ",\n          FileManDD.parseDoubleOrNull(FileManDD.extractPiece(rawNodes.getOrDefault(\"%s\", \"\"), \"%s\"))", nodeLit, pieceLit)
			fmt.Fprintf(&testRecArgs, ", 42.0")
			if tf.Node == "0" && tf.PieceInt > 0 && tf.PieceInt <= 30 {
				zeroNodePieces[tf.PieceInt] = "42.0"
				fmt.Fprintf(&testAsserts, "    assertThat(parsed.%s()).isEqualTo(42.0);\n", tf.SafeName)
			}
			if tf.Node != "" && tf.PieceInt > 0 {
				fmt.Fprintf(&toNodeLines, "      if (%s != null) byNode.computeIfAbsent(\"%s\", k -> new LinkedHashMap<>()).put(%d, String.valueOf(%s));\n",
					tf.SafeName, nodeLit, tf.PieceInt, tf.SafeName)
			}
		} else {
			fmt.Fprintf(&fromArgs, ",\n          FileManDD.extractPiece(rawNodes.getOrDefault(\"%s\", \"\"), \"%s\")", nodeLit, pieceLit)
			sampleVal := "VAL_" + strings.ToUpper(tf.SafeName)
			if tf.FMType == "SET_OF_CODES" && len(tf.Codes) > 0 {
				c := tf.Codes[0]
				if idx := strings.Index(c, ":"); idx > 0 {
					sampleVal = escJava(c[:idx])
				} else {
					sampleVal = escJava(c)
				}
			} else if tf.FMType == "DATE_FM" {
				sampleVal = "3261204"
			} else if tf.FMType == "POINTER" {
				sampleVal = "101"
			}
			fmt.Fprintf(&testRecArgs, ", \"%s\"", sampleVal)
			if tf.Node == "0" && tf.PieceInt > 0 && tf.PieceInt <= 30 {
				zeroNodePieces[tf.PieceInt] = sampleVal
				fmt.Fprintf(&testAsserts, "    assertThat(parsed.%s()).isEqualTo(\"%s\");\n", tf.SafeName, sampleVal)
			}
			if tf.Node != "" && tf.PieceInt > 0 {
				fmt.Fprintf(&toNodeLines, "      if (%s != null && !%s.isEmpty()) byNode.computeIfAbsent(\"%s\", k -> new LinkedHashMap<>()).put(%d, %s);\n",
					tf.SafeName, tf.SafeName, nodeLit, tf.PieceInt, tf.SafeName)
			}
		}
	}
	recParams.WriteString(",\n      Map<String, String> extendedFields")
	fromArgs.WriteString(",\n          ext")
	testRecArgs.WriteString(", Map.of(\"station\", \"500\")")

	if len(zeroNodePieces) > 0 {
		maxP := 0
		for k := range zeroNodePieces {
			if k > maxP {
				maxP = k
			}
		}
		parts := make([]string, maxP)
		for i := 1; i <= maxP; i++ {
			parts[i-1] = zeroNodePieces[i]
		}
		fmt.Fprintf(&testNodeMap, "Map.of(\"0\", \"%s\")", escJava(strings.Join(parts, "^")))
	} else {
		testNodeMap.WriteString("Map.of(\"0\", \"RECORD_01^ACTIVE\")")
	}

	var fileNums, rpcNames []string
	for i, f := range p.Files {
		if i >= 16 {
			break
		}
		fileNums = append(fileNums, fmt.Sprintf("\"%s:%s\"", escJava(f.FileNum), escJava(f.Global)))
	}
	for i, r := range p.RPCs {
		if i >= 16 {
			break
		}
		rpcNames = append(rpcNames, fmt.Sprintf("\"%s\"", escJava(r.Name)))
	}

	entityAnnotation := ""
	classHeader := fmt.Sprintf("public class %sSchema", cls)
	if isEntity {
		entityAnnotation = fmt.Sprintf("@Component(id = \"%s\")\n", compId)
		classHeader = fmt.Sprintf("public class %sEntity extends EventSourcedEntity<%sEntity.State, %sEntity.Event>", cls, cls, cls)
	}

	var body string
	if isEntity {
		body = fmt.Sprintf(`package %s;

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
 *   Prefix: %s | Name: %s | ^DIC(9.4) IEN: %d | Wave: %d
 *   Owned FileMan Files: %d (%d with live ^DD schemas, %d total ^DD fields) | Primary File: #%s (%s)
 *   Mapped RPCs: %d | MUMPS Routines: %d
 */
%s%s {

  public static final List<String> OWNED_FILEMAN_FILES = List.of(%s);
  public static final List<String> MAPPED_RPCS = List.of(%s);
  public static final String PRIMARY_FILE_NUM = "%s";
  public static final int DD_FILES_TYPED = %d;
  public static final int DD_FIELDS_TYPED = %d;

  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
%s    return Map.copyOf(map);
  }

%s  /** Strongly-typed Java 21 record generated directly from live VistA ^DD(%s) fields. */
  public record PrimaryRecord(
%s) {

    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          %s);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
%s      Map<String, String> out = new LinkedHashMap<>();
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
      return new State(id, "%s", %d, 0L, Map.of(), Map.of(), List.of());
    }
  }

  public sealed interface Event {
    @TypeName("%s-primary-upserted")
    record PrimaryRecordUpserted(PrimaryRecord record) implements Event {}

    @TypeName("%s-record-upserted")
    record RecordUpserted(RecordEntry entry) implements Event {}

    @TypeName("%s-rpc-executed")
    record RpcExecuted(String rpcName, String site, String outcome) implements Event {}
  }

  private final String entityId;

  public %sEntity(EventSourcedEntityContext context) {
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
`, javaPkg,
			escJava(p.Prefix), escJava(p.Name), p.IEN, p.Wave, len(p.Files), filesWithDD, totalFields, primaryFileNum, primaryGlobal, len(p.RPCs), p.RoutineCount,
			entityAnnotation, classHeader,
			strings.Join(fileNums, ", "), strings.Join(rpcNames, ", "), primaryFileNum, filesWithDD, totalFields,
			regCalls, schemaMethods, primaryFileNum, recParams.String(), fromArgs.String(), toNodeLines.String(),
			escJava(p.Prefix), p.IEN,
			typePrefix, typePrefix, typePrefix, cls)
	} else {
		body = fmt.Sprintf(`package %s;

import io.vistaakka.estate.common.FileManDD;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Strongly-Typed ^DD Schema & Bidirectional FileMan Node Mapper for Core/Platform VistA Package:
 *   Prefix: %s | Name: %s | ^DIC(9.4) IEN: %d | Tier: %s
 *   Owned FileMan Files: %d (%d with live ^DD schemas, %d total ^DD fields)
 */
public final class %sSchema {
  private %sSchema() {}

  public static final String PRIMARY_FILE_NUM = "%s";
  public static final int DD_FILES_TYPED = %d;
  public static final int DD_FIELDS_TYPED = %d;
  public static final Map<String, FileManDD.FileSchema> FILE_SCHEMAS = buildAllSchemas();

  private static Map<String, FileManDD.FileSchema> buildAllSchemas() {
    Map<String, FileManDD.FileSchema> map = new LinkedHashMap<>();
%s    return Map.copyOf(map);
  }

%s  public record PrimaryRecord(
%s) {
    public static PrimaryRecord fromFileManNodes(String ien, String site, Map<String, String> rawNodes) {
      FileManDD.FileSchema schema = FILE_SCHEMAS.get(PRIMARY_FILE_NUM);
      Map<String, String> ext = (schema != null) ? schema.parseRawNodes(rawNodes) : Map.of();
      return new PrimaryRecord(
          %s);
    }

    public Map<String, String> toFileManNodes() {
      Map<String, Map<Integer, String>> byNode = new LinkedHashMap<>();
%s      Map<String, String> out = new LinkedHashMap<>();
      for (var e : byNode.entrySet()) {
        out.put(e.getKey(), FileManDD.buildNodeFromPieces(e.getValue()));
      }
      return Map.copyOf(out);
    }
  }
}
`, javaPkg, escJava(p.Prefix), escJava(p.Name), p.IEN, escJava(p.Tier), len(p.Files), filesWithDD, totalFields,
			cls, cls, primaryFileNum, filesWithDD, totalFields, regCalls, schemaMethods, recParams.String(), fromArgs.String(), toNodeLines.String())
	}

	var testCode string
	if isEntity {
		testCode = fmt.Sprintf(`package %s;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class %sEntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityFor%s() {
    var testKit = EventSourcedTestKit.of("va-east-%d", %sEntity::new);

    var typed = new %sEntity.PrimaryRecord(%s);
    var r1 = testKit.method(%sEntity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(%sEntity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(%sEntity::recordRpcCall)
        .invoke(new %sEntity.RpcCommand("%s", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("%s");
    assertThat(state.packageIen()).isEqualTo(%d);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(%sEntity.FILE_SCHEMAS.size()).isEqualTo(%d);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-%d", %sEntity::new);
    Map<String, String> rawNodes = %s;
    var r = testKit.method(%sEntity::ingestRawFileManNodes)
        .invoke(new %sEntity.RawFileManNodeCommand("%s", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
%s    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-%d", %sEntity::new);
    var res = testKit.method(%sEntity::upsertRecord)
        .invoke(new %sEntity.RecordEntry("%s", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
`, javaPkg, cls, cls, p.IEN, cls, cls, testRecArgs.String(), cls, cls, cls, cls, sampleRpc,
			escJava(p.Prefix), p.IEN, cls, filesWithDD,
			p.IEN, cls, testNodeMap.String(), cls, cls, primaryFileNum, testAsserts.String(),
			p.IEN, cls, cls, cls, primaryFileNum)
	} else {
		testCode = fmt.Sprintf(`package %s;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class %sSchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(%sSchema.FILE_SCHEMAS.size()).isEqualTo(%d);
    Map<String, String> rawNodes = %s;
    var parsed = %sSchema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
%s    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
`, javaPkg, cls, cls, filesWithDD, testNodeMap.String(), cls, testAsserts.String())
	}

	pkgPath := strings.ReplaceAll(javaPkg, ".", string(filepath.Separator))
	suffix := "Schema"
	if isEntity {
		suffix = "Entity"
	}
	mainFile := filepath.Join(waveDir, "src", "main", "java", pkgPath, cls+suffix+".java")
	testFile := filepath.Join(waveDir, "src", "test", "java", pkgPath, cls+suffix+"Test.java")
	_ = os.MkdirAll(filepath.Dir(mainFile), 0o755)
	_ = os.MkdirAll(filepath.Dir(testFile), 0o755)
	_ = os.WriteFile(mainFile, []byte(body), 0o644)
	_ = os.WriteFile(testFile, []byte(testCode), 0o644)
	return filesWithDD, totalFields
}

func main() {
	graphPath := flag.String("graph", "docs/data/package_graph.json", "Path to package_graph.json")
	ddPath := flag.String("dd", "docs/data/dd_schemas.json", "Path to dd_schemas.json")
	outRoot := flag.String("out", "akka-vista-estate", "Output multi-module Maven estate root")
	flag.Parse()

	raw, err := os.ReadFile(*graphPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read graph: %v\n", err)
		os.Exit(1)
	}
	var graph PackageGraph
	if err := json.Unmarshal(raw, &graph); err != nil {
		fmt.Fprintf(os.Stderr, "parse graph: %v\n", err)
		os.Exit(1)
	}

	ddRaw, err := os.ReadFile(*ddPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read dd schemas: %v\n", err)
		os.Exit(1)
	}
	var dd DDSchemaCatalog
	if err := json.Unmarshal(ddRaw, &dd); err != nil {
		fmt.Fprintf(os.Stderr, "parse dd schemas: %v\n", err)
		os.Exit(1)
	}

	_ = os.RemoveAll(*outRoot)
	_ = os.MkdirAll(*outRoot, 0o755)
	writeCommonModule(*outRoot)

	byWave := map[int][]PackageNode{}
	var spineDDPkgs []PackageNode
	for _, p := range graph.Packages {
		if p.Tier == "factory_wave" {
			byWave[p.Wave] = append(byWave[p.Wave], p)
		} else if len(p.Files) > 0 {
			// Check if any file has ^DD schema
			for _, f := range p.Files {
				if _, ok := dd.Files[f.FileNum]; ok {
					spineDDPkgs = append(spineDDPkgs, p)
					break
				}
			}
		}
	}

	moduleNames := []string{"common", "spine-dd"}
	spineDir := filepath.Join(*outRoot, "spine-dd")
	_ = os.MkdirAll(spineDir, 0o755)
	writeWavePom(spineDir, "akka-vista-spine-dd")

	pkgsWithDD := 0
	totalFilesTyped := 0
	totalFieldsTyped := 0
	for _, p := range spineDDPkgs {
		nf, nfld := generatePackageCode(spineDir, "io.vistaakka.estate.spinedd", p, dd, false)
		if nf > 0 {
			pkgsWithDD++
			totalFilesTyped += nf
			totalFieldsTyped += nfld
		}
	}
	fmt.Printf("[codegen-factory] spine-dd: generated %d strongly-typed ^DD schema packages + JUnit 5 round-trip tests\n", len(spineDDPkgs))

	var waves []int
	for w := range byWave {
		waves = append(waves, w)
	}
	sort.Ints(waves)

	totalEntities := 0
	for _, w := range waves {
		mod := fmt.Sprintf("wave-%d", w)
		moduleNames = append(moduleNames, mod)
		waveDir := filepath.Join(*outRoot, mod)
		_ = os.MkdirAll(waveDir, 0o755)
		writeWavePom(waveDir, "akka-vista-"+mod)
		javaPkg := fmt.Sprintf("io.vistaakka.estate.wave%d", w)
		wFiles, wFields := 0, 0
		for _, p := range byWave[w] {
			nf, nfld := generatePackageCode(waveDir, javaPkg, p, dd, true)
			totalEntities++
			if nf > 0 {
				pkgsWithDD++
				wFiles += nf
				wFields += nfld
				totalFilesTyped += nf
				totalFieldsTyped += nfld
			}
		}
		fmt.Printf("[codegen-factory] %s: generated %d strongly-typed ^DD EventSourcedEntities + %d test suites (%d FileMan files, %d ^DD fields)\n",
			mod, len(byWave[w]), len(byWave[w]), wFiles, wFields)
	}
	writeParentPom(*outRoot, moduleNames)

	summary := map[string]any{
		"packages_with_dd_schemas":  pkgsWithDD,
		"unique_dd_files":           dd.TotalFilesWithDD,
		"unique_dd_fields":          dd.TotalFields,
		"entity_file_bindings":      totalFilesTyped,
		"entity_field_bindings":     totalFieldsTyped,
		"wave_entities_generated":   totalEntities,
		"spine_dd_schemas_generated": len(spineDDPkgs),
		"total_junit_tests":         totalEntities*3 + len(spineDDPkgs),
	}
	sb, _ := json.MarshalIndent(summary, "", "  ")
	_ = os.WriteFile("docs/data/dd_codegen_summary.json", sb, 0o644)

	fmt.Printf("[codegen-factory] TOTAL: %d strongly-typed EventSourcedEntities + %d spine-dd schemas (%d/%d FileMan-owning packages, %d unique FileMan files, %d unique ^DD fields, %d JUnit 5 tests) in %s/\n",
		totalEntities, len(spineDDPkgs), pkgsWithDD, dd.PackagesWithDD, dd.TotalFilesWithDD, dd.TotalFields, totalEntities*3+len(spineDDPkgs), *outRoot)
}

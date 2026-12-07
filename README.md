# VA VistA & IHS RPMS → Akka SDK 3.7.3 Modernization Platform

[![CI](https://github.com/ahayden04/vista-akka/actions/workflows/ci.yml/badge.svg)](https://github.com/ahayden04/vista-akka/actions/workflows/ci.yml)
[![Akka SDK](https://img.shields.io/badge/Akka%20SDK-3.7.3-0f172a?style=flat-square)](akka-vista/pom.xml)
[![Java](https://img.shields.io/badge/Java-21%20LTS-0f172a?style=flat-square)](akka-vista/pom.xml)
[![Live Parity](https://img.shields.io/badge/Live%20Parity%20Suite-32%2F32%20PASS-15803d?style=flat-square)](docs/data/parity_suite_report.json)
[![Estate Tests](https://img.shields.io/badge/Estate%20JUnit%205-1%2C308%2F1%2C308%20PASS-15803d?style=flat-square)](docs/data/estate_build_report.json)
[![Zero-YDB Parity](https://img.shields.io/badge/Zero--YDB%20RPC%20Parity-99.5%25%20Det%20%C2%B7%2097.7%25%20Raw%20%C2%B7%2091.3%25%20Held--Out-15803d?style=flat-square)](docs/data/hybrid_parity_report.json)
[![SIGKILL Chaos](https://img.shields.io/badge/0ms%20SIGKILL%20(PG%2017%20%C2%B7%20MUMPS%3D0)-1%2C628.7%20req%2Fs%20%C2%B7%200%20Lost-15803d?style=flat-square)](docs/data/chaos_load_report.json)
[![Formal Proofs](https://img.shields.io/badge/TLA%2B%20%26%20Lean%204-Verified%20(0%20sorry)-15803d?style=flat-square)](formal/VistaAkkaSafety.lean)
[![License](https://img.shields.io/badge/License-Apache--2.0-1d4ed8?style=flat-square)](LICENSE)

## What This Is

The U.S. Department of Veterans Affairs (VA) and Indian Health Service (IHS) run clinical operations across hundreds of hospitals on **VistA and RPMS** — 40-year-old MUMPS/FileMan systems where big-bang rip-and-replace efforts have cost over $16B and repeatedly stalled. Because each hospital operates an isolated MUMPS database, a life-threatening allergy recorded at an IHS clinic is invisible to a VA hospital prescribing a contraindicated drug.

This repository is a working, end-to-end **strangler-fig modernization platform** built on **Java 21 Akka SDK 3.7.3 + PostgreSQL 17.12 R2DBC** and verified live against **4 running YottaDB hospital containers** (3 VA medical centers + 1 IHS RPMS clinic). Instead of risky all-at-once cutovers, it extracts the complete FileMan schema estate, runs live differential `SHADOW` comparison against unmodified YottaDB hospitals, federates cross-agency clinical safety in real time, and shifts packages to Akka until **all 4 MUMPS containers are shut off (`MUMPS = 0`)** — backed by a machine-checked, zero-loss emergency rollback path if operators ever need to revert.

Everything below is backed by runnable code, automated regression tests, machine-checked TLA+ & Lean 4 formal proofs running in public GitHub Actions CI, and a hands-on [`Akka Specify` field report](docs/AKKA_SPECIFY_FIELD_REPORT.md) with 7 concrete product findings and a working VistA probe extension.

**Key Documents:**
- 📄 [**Executive Brief & NIST 800-53 / HIPAA Control Traceability**](docs/EXECUTIVE_BRIEF.md)
- 🛠️ [**Akka Specify Field Report (7 FDE Findings + Working VistA Probe Extension)**](docs/AKKA_SPECIFY_FIELD_REPORT.md)
- 🔬 [**Formal Verification Proofs (TLA+ TLC2 & Lean 4.36)**](formal/VistaAkkaSafety.lean)

---

## Verified Results at a Glance

| Dimension | Verified Result | Proof Artifact |
| :--- | :--- | :--- |
| **Estate Package Coverage** | **469 / 469 (100%)** `^DIC(9.4)` packages mapped (`2,932` files, `4,558` RPCs, `39,679` MUMPS routines, `3,348` dependency edges) | [`package_graph.json`](docs/data/package_graph.json) |
| **FileMan `^DD` Typed Schemas** | **303 / 303 (100%)** FileMan-owning packages → **2,858 files**, **45,741 real `^DD` fields** typed into Java 21 (**1,308 / 1,308** JUnit 5 tests) | [`estate_build_report.json`](docs/data/estate_build_report.json) |
| **Zero-YottaDB RPC Parity (80 Active Pkgs)** | **99.5% Deterministic (`2,424 / 2,437`)** · **97.7% Raw (`2,424 / 2,482`)** · **91.3% Strictly Held-Out (`230 / 252`)** — Tier-1 Idiomatic Akka (`73.7%`, `+169` auto-graduated, `0` regressions) + Tier-2 sandboxed JVM shim (`+24.0%`) | [`hybrid_parity_report.json`](docs/data/hybrid_parity_report.json) |
| **Live 4-Facility VA + IHS Parity** | **32 / 32 PASS** — `28/28` 0-diff `SHADOW` cells, `[XWB]` TCP proxy `:9435`, FHIR R4, `/mcp`, RS256/JWKS, HIPAA audit ledger, Prometheus `/metrics`, `3/3` cross-agency life-safety blocks | [`parity_suite_report.json`](docs/data/parity_suite_report.json) |
| **Zero-MUMPS Survival & `0ms` `SIGKILL` Chaos** | **7 / 7 PASS** with all 4 YottaDB containers stopped (`MUMPS = 0`) · **PostgreSQL 17.12 R2DBC (`synchronous_commit=on`)**: `1,040` ops @ **`1,628.7 req/s`** (`p50 7.1ms`, `p99 63.0ms`), **`260/260` writes recovered, `0` lost** after instant `kill -9` | [`chaos_load_report.json`](docs/data/chaos_load_report.json) |
| **Emergency Rollback & Formal Proofs** | **3 / 3 PASS** fenced zero-loss rollback (`GMRA`, `GMRV`, `OR`, `0` dup, `0` diff) · **TLA+ TLC2** (`132` states, `0` errors + unfenced bug caught `rc=12`) · **Lean 4.36** (`4` theorems, `0` `sorry`, `0` axioms) | [`rollback_drill_report.json`](docs/data/rollback_drill_report.json) |
| **Akka Specify Conformance** | **21 green · 0 red** (`a-la-carte --exit-conditions=honor`) + working `akka-specify-vista-probe` (**5 / 5 PASS**) + **7 FDE findings** | [`AKKA_SPECIFY_FIELD_REPORT.md`](docs/AKKA_SPECIFY_FIELD_REPORT.md) |

---

## System Architecture

![VA VistA & IHS RPMS to Akka SDK 3.7.3 Modernization Architecture](docs/assets/architecture.png)

---

## Formally Verified Strangler-Fig & Fenced Rollback Protocol

Every state transition between legacy YottaDB and Akka SDK 3.7.3 is enforced in [`cmd/strangler-proxy/main.go`](cmd/strangler-proxy/main.go) and machine-checked in [`formal/StranglerCutover.tla`](formal/StranglerCutover.tla) (TLA+ TLC2) and [`formal/VistaAkkaSafety.lean`](formal/VistaAkkaSafety.lean) (Lean 4.36, `0` `sorry`, `0` axioms):

![Formally Verified Strangler-Fig and Fenced Rollback Protocol](docs/assets/rollback-protocol.png)

---

## 2-Tier Zero-YottaDB RPC Parity Progression

All **2,482** live-callable RPCs across all **80** active packages are verified differentially against the clean `.XWBY` VistA RPC Broker oracle with **zero YottaDB on the Akka side**. Dynamic trace-guided graduation (`cmd/rpc-graduate`) automatically promotes verified RPCs from the sandboxed pure-JVM tail shim (`AkkaMumpsTailRuntime`) into idiomatic Akka Java (`+169` graduated across 57 shard waves, `0` regressions):

![2-Tier Zero-YottaDB RPC Semantic Parity Progression](docs/assets/parity-progression.png)

| Parity Slice | Result | Denominator Notes |
| :--- | :---: | :--- |
| **Blind Zero-Shot (Round 0)** | **36.0%** (`888 / 2,470`) | Baseline before 2-hop MUMPS slicing, `VistaKernelLib`, XPAR precedence, and graduation |
| **Tier 1 — Pure Idiomatic Akka Java** | **73.7%** (`1,828 / 2,482`) | Compiled Java 21 shards; grew `+169` RPCs via automated trace-guided graduation (`0` regressions) |
| **Tier 2 — Sandboxed Pure-JVM Tail Shim** | **+24.0%** (`+596 / 2,482`) | Pure-Java 21 `MumpsInterpreter` over 13 MB `va_east_global_tree.tsv.gz` (`1.66M` nodes, `0` budget exceeded) |
| **Raw Combined (Zero YottaDB)** | **97.7%** (`2,424 / 2,482`) | Live `MUMPS = 0` proof across Tier-1 & Tier-2 RPCs (`0.31ms`–`223.8ms`) |
| **Deterministic Read Parity** | **99.5%** (`2,424 / 2,437`) | `0` harness-alias exclusions; `45` genuinely non-deterministic OS/TaskMan/clock/PID RPCs classified; `13` deterministic diffs openly logged in [`nondet_classification.json`](docs/data/nondet_classification.json) |
| **Strictly Held-Out Generalization** | **91.3%** (`230 / 252`) | Unseen patients (`DFN=103/104/999999`), reverse paging (`DIR=-1` `100%`), empty args — zero repair |

---

## Complete 469-Package `^DIC(9.4)` Dependency Graph

Extracted directly from FileMan `^DIC(9.4)`, `^DD`, `^XWB(8994)`, and static analysis of **39,679 MUMPS routines** (`3,348` cross-package edges in `0.464s`):

![VA VistA Complete 469-Package Topological Dependency Graph](docs/assets/package-graph.png)

---

## Verification Scope & Remaining Production Work

| Layer | Scope | Live-Verified Proof | Remaining Production Work |
| :--- | :--- | :--- | :--- |
| **1. Clinical Spine & Safety** | `DG`, `GMRA`, `GMRV`, `PSO`, `LR`, `OR`, `TIU` + 8 Wave 2 entities + IHS RPMS | `32/32` live parity suite, `28/28` `SHADOW` cells, `3/3` cross-agency safety blocks, `3/3` Btrfs write parity, `7/7` Zero-MUMPS | Connect production VA PIV/OIDC IdP JWKS URL & multi-region PostgreSQL/CockroachDB HA |
| **2. Data Dictionary Schemas** | All `303` FileMan-owning packages (`2,858` files, `45,741` `^DD` fields) | Strongly-typed Java 21 records & `FileManDD` piece mappers (`1,308/1,308` JUnit 5 tests) | Bind sub-file multiples & computed MUMPS expressions during Wave 2+ cutover |
| **3. 2-Tier RPC Semantics** | All `80` active RPC packages (`4,340` live RPCs wired on Akka — zero YottaDB) | `97.7%` raw / `99.5%` deterministic / `91.3%` held-out; `+169` auto-graduated to Tier 1 | Resolve `13` logged deterministic diffs; wire `45` OS/TaskMan/clock RPCs to native Akka services |
| **4. Durability & Formal Safety** | Rootless PostgreSQL 17.12 R2DBC (`synchronous_commit=on`) + TLA+ & Lean 4 | `0ms`-barrier `SIGKILL` (`260/260` recovered, `0` lost @ `1,628.7 req/s`), `3/3` rollback, TLA+ `0` errors, Lean 4 `0` `sorry` | Multi-node Patroni/CockroachDB streaming replication + VA ATO documentation |
| **5. Federal Security & Observability** | RS256/JWKS + HS256 RBAC, HIPAA `164.312(b)` audit ledger, Prometheus `/metrics` | Zero-interpolation RPC/MUMPS execution, RS256→HS256 key-confusion blocked `401`, multi-format SSN guardrails, DOM-XSS escaped, GitHub Actions CI green | FIPS-140-3 validated JVM crypto provider & external OTLP collector integration |

---

## Quick Start

### 1. Run Verification Suite (Go Security Tests, Formal Proofs, Akka TestKit)

```bash
# Public zero-credential checks (identical to GitHub Actions CI)
go vet ./...
go test -v -race ./cmd/strangler-proxy ./internal/vista
(cd formal && lake build)

# Full end-to-end suite (requires Akka Maven token & live enclave mesh)
./scripts/verify-all.sh
```

### 2. Portable Local Stack (`compose.yaml`)

Boots **PostgreSQL 17 (`synchronous_commit=on`, `fsync=on`)** + **Akka SDK 3.7.3** (`application-postgres.conf`) + **Go Strangler Proxy (`:8095` / `:9435`)** with zero hardcoded secrets (requires Akka Maven credentials in `~/.m2/settings.xml` passed via BuildKit secret):

```bash
export AKKA_PG_PASSWORD="$(openssl rand -hex 20)"
export VISTA_JWT_SECRET="$(openssl rand -hex 32)"
docker compose up --build -d
```

### 3. Production Container Build (`Dockerfile`)

```bash
podman build --secret id=m2settings,src="$HOME/.m2/settings.xml" -t vista-akka:3.7.3 .
# or: docker build --secret id=m2settings,src="$HOME/.m2/settings.xml" -t vista-akka:3.7.3 .
```

---

## Repository Structure

```text
vista-akka/
├── Dockerfile                 # Podman/Docker-verified multi-stage Akka SDK 3.7.3 container build
├── Dockerfile.proxy           # Static Alpine Go Strangler-Fig & [XWB] TCP proxy container
├── compose.yaml               # Portable PostgreSQL 17 R2DBC + Akka SDK 3.7.3 + Proxy stack
├── .github/workflows/ci.yml   # Public CI: Go security tests, Lean 4 (0 sorry), TLA+ TLC2, link audit
├── akka-vista/                # Live Akka SDK 3.7.3 service (12 Entities, 5 Views, Workflow, Agent, Guardrails, FHIR R4, /mcp)
├── akka-vista-estate/         # 8 compiled Maven modules: 348 entities, 45,741 ^DD fields, 231 RPC shards, pure-JVM MUMPS tail runtime
├── formal/                    # Machine-checked TLA+ (StranglerCutover.tla + negative control) & Lean 4.36 (VistaAkkaSafety.lean)
├── cmd/                       # Go CLIs: strangler-proxy, parity-suite, rollback-drill, chaos-load-bench, rpc-graduate, vista-graph, docgen
├── internal/vista/            # YottaDB client, [XWB] & HL7 v2.5.1 wire codec, FileMan replay + injection security tests
├── ui/                        # TypeScript workbench (demo.ts) & 469-package interactive Canvas graph (graph.ts)
├── oracle/mumps/              # YottaDB/MUMPS extraction routines (ZVISTADD.m, ZVISTARPC.m, ZVISTASNAP2.m)
├── scripts/                   # start-demo-mesh.sh & verify-all.sh
└── docs/
    ├── EXECUTIVE_BRIEF.md           # 1-page technical brief + NIST 800-53 / HIPAA control mapping
    ├── AKKA_SPECIFY_FIELD_REPORT.md # 7 actionable FDE findings + shipped VistA probe extension
    ├── assets/                      # Crisp 2x Retina diagrams (architecture, rollback-protocol, parity-progression, package-graph)
    └── data/                        # Machine-readable JSON proof reports & compressed 13 MB global tree
```

## License

Licensed under the [Apache License 2.0](LICENSE).

# Akka Specify 3.0.86 & Akka SDK 3.7.3 — Brownfield Healthcare Modernization Field Report

**Author:** Adrian Hayden  
**Target Engagement:** VA VistA (469 `^DIC(9.4)` packages, 2,858 FileMan files, 45,741 `^DD` fields, 39,679 MUMPS routines, 4,510 RPCs) + Phase 2 IHS RPMS (`ihs-navajo` Station 600)  
**Environment:** Akka CLI `3.0.86` · Akka SDK `3.7.3` · Constitution `v1.1.0` · Profile `--agent agy` · Mode `a-la-carte --exit-conditions=honor`

---

## Executive Verdict

Akka SDK 3.7.3 and Akka Specify's Constitution-driven engineering model are **exceptionally strong** for greenfield and strangler-fig service synthesis:
- Following `.akka/constitution/akka-sdk-constitution.md` (v1.1.0) and `akka-context/` produced **first-try compiling Java 21 Akka SDK 3.7.3 services** across both the live clinical spine (`akka-vista/`: 12 Event Sourced Entities, 5 Views, 1 durable MPI Workflow, 1 closed-loop Consumer, 1 TimedAction replacing TaskMan, 1 Sovereign Agent, 2 fail-closed Runtime Guardrails, 5 HTTP/FHIR/RPC Endpoints, 1 MCP Endpoint) and **348 compiled Wave 2+ estate entities + 25 `spine-dd` schemas + 231 translated RPC shards**.
- Enabling honored exit conditions (`akka specify mode a-la-carte --exit-conditions=honor`) and running `akka specify conform --service-url http://127.0.0.1:9000` achieved **21 green · 0 red** (with 11 open manual/external sign-offs of 32 applicable), automatically discovering and running `PatientChartEntityInvariantTest`, validating `docs/adr/0001-strangler-fig-akka-sdk.md`, and checking 12 requirement rows in `specs/001-clinical-spine-mpi/spec.md`.

At the same time, dogfooding Akka Specify on a real legacy MUMPS/YottaDB federal healthcare modernization surfaced **7 concrete, high-leverage product improvements** that would immediately accelerate FDE enterprise brownfield engagements.

---

## Detailed Field Findings (`SPEC-01` – `SPEC-07`)

| ID | Stage | Verdict | Finding & Concrete Product Fix |
| :--- | :--- | :--- | :--- |
| **SPEC-01** | `init` | Verified | `--agent agy` cleanly installs `pom.xml` (SDK 3.7.3), 12 native skills, Constitution v1.1.0, and the complete `akka-context/` docs — including native `ModelProvider.openAi` support for local DeepSeek reasoning endpoints (`base-url` + `thinking=true`). |
| **SPEC-02** | `init` / brownfield | Actionable Gap | `akka specify init` emitted 13 missing-asset warnings on the `stable` marketplace bundle (`system-map`, `landscape`, `scan`, `understanding`, `behaviour`, `concepts`, `research`, `materials`, `mock-index`, `models`, `topic`, `notes`, and command `discover`). **Fix:** Promote brownfield discovery templates to `stable` (or gate CLI warnings by channel); `system-map` and `scan` are Day-1 FDE necessities on COBOL/MUMPS/mainframe estates. |
| **SPEC-03** | `auth` / headless CI | Actionable Gap | `akka code token` forces an interactive browser prompt (`Press enter to continue...`) even after `akka auth login`, blocking automated provisioning on remote build farms (`build-node` / `akka-node`). **Fix:** Add `akka code token --non-interactive` to write `~/.m2/settings.xml` directly from an authenticated CLI token. |
| **SPEC-04** | Onboarding / IAM | Actionable Gap | Split portals (`console.akka.io` for Akka Cloud CLI vs. `account.akka.io/token` for the Maven resolver) lack SSO, causing Day-1 login failures with no hint that a second account is required. **Fix:** Unify SSO across both portals or auto-issue the Maven download token from `console.akka.io`. |
| **SPEC-05** | Brownfield probes | **Closed with Working Extension** | All 19 built-in `akka specify probes` reported `Unavailable` on MUMPS/YottaDB because auto-detection lacks MUMPS (`.m`), FileMan (`^DIC`/`^DD`), and `[XWB]`/HL7 adapters. **Our Proof-of-Concept Fix:** We shipped a working Go probe extension ([cmd/akka-specify-vista-probe/main.go](../cmd/akka-specify-vista-probe/main.go)) wired into [akka-vista/.akka/exit-conditions.yaml](../akka-vista/.akka/exit-conditions.yaml) verifying live `[XWB]`/HL7 probes, 469-package estate ledger, HIPAA JWT `401` enforcement, HL7 FHIR R4, and JSON-RPC 2.0 `/mcp`. **Product Opportunity:** Ship official `akka specify extension` probe packs for healthcare/mainframe stacks. |
| **SPEC-06** | SDK ergonomics | Minor Footgun | Calling `commandContext().entityId()` inside `EventSourcedEntity.emptyState()` throws `IllegalStateException: CommandContext is only available when handling a command`. **Fix:** Document `EventSourcedEntityContext` constructor injection explicitly inside `AGENTS.md` and Constitution v1.2 so AI coding agents never trip on it. |
| **SPEC-07** | `conform` / `@McpEndpoint` | Actionable Gap | Running `akka specify conform --service-url http://127.0.0.1:9000` verified 51 HTTP endpoints cleanly, but flagged `POST /mcp` as *"the project source could not be matched to the endpoint"* because `SEC-AUTHZ-ENFORCED`'s static source matcher does not yet recognize SDK 3.7.3 `@McpEndpoint` annotations. Additionally, derived conditions created via `akka specify conditions author --consent-for vista` persist in `conditions list` but are omitted from the `conform` rollup unless a `discovery/` folder is present. **Fix:** Add `@McpEndpoint` AST matching to `SEC-AUTHZ-ENFORCED` and always evaluate approved derived exit conditions in `conform`. |

---

## Proof of Working MUMPS/VistA Probe Extension (`SPEC-05`)

Run locally against the live enclave mesh:
```bash
./bin/akka-specify-vista-probe --json
```
Verifies 5 live brownfield invariants in under 250ms:
1. `VISTA-WIRE-XWB-HL7` — 4/4 live VA + IHS containers answer binary `[XWB]` `accept` + HL7 MLLP.
2. `VISTA-DIC94-ESTATE` — 469/469 `^DIC(9.4)` packages persisted in Akka's durable PostgreSQL 17.12 R2DBC journal.
3. `VISTA-HIPAA-JWT-401` — Unauthenticated clinical write rejected with HTTP `401`.
4. `VISTA-FHIR-R4` — `GET /fhir/r4/Patient/1000000101V420101` returns valid HL7 FHIR R4 `Patient`.
5. `VISTA-MCP-JSONRPC` — `POST /mcp` (`tools/list`) returns live `checkOrderSafety` schema.

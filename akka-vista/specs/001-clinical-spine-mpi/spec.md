# Feature Specification: Multi-Hospital Clinical Spine, Federated MPI & Sovereign Clinical Safety Agent

**Feature Branch**: `001-clinical-spine-mpi`
**Created**: 2026-12-04
**Status**: Active (Dogfooding Akka Specify on Brownfield VistA Modernization)
**Input**: Incremental strangler-fig modernization of VA VistA's core clinical spine (`DG` Registration, `MPIF` Master Patient Index, `GMRA` Allergies, `GMRV` Vitals, `LR` Labs, `PSO` Outpatient Pharmacy + pluggable RxNorm/openFDA formulary, `OR` Orders, `TIU` Notes) across three federated VA hospitals (`va-east` Station 500, `va-west` Station 501, `va-south` Station 502) with live behavioral parity verification and an on-prem sovereign clinical safety & duplicate-patient triage agent.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Provable Behavioral Parity During Strangler-Fig Migration (Priority: P1)

A VA modernization engineer ingests live patient clinical records from `va-east`, `va-west`, and `va-south` into the modernized platform, toggles individual clinical capabilities (starting with Allergies `GMRA` and Registration `DG`) into `SHADOW` mode on the Strangler Proxy, and verifies 100% canonical parity (`0 diffs`) against the live VistA ground truth before flipping to `CUTOVER` mode.

**Why this priority**: Proves incremental, zero-downtime strangler-fig migration with mathematical behavioral parity rather than a risky big-bang rewrite.

**Independent Test**: Seed `va-east`, `va-west`, and `va-south`, synchronize records into the modernized platform, switch `GMRA` and `DG` to `SHADOW` mode, execute reads across all 31 seeded patients across all 3 sites, and verify `0` canonical diffs across 100% of calls.

**Acceptance Scenarios**:

1. **Given** `va-west` holds Elena Veteran's Penicillin anaphylaxis allergy (`^GMR(120.8,3001)`) and `GMRA` is in `SHADOW` mode, **When** a clinical client queries allergies for `va-west` DFN `201`, **Then** both VistA and the modernized platform execute in parallel, the canonical diff engine records `matched=true` (`0 diffs`), and the client receives the authoritative response.
2. **Given** `GMRA` has achieved verified parity in `SHADOW` mode, **When** an operator flips `GMRA` to `CUTOVER`, **Then** subsequent allergy reads and writes are served authoritatively by the modernized platform with an immutable event audit trail, while `OR` and `LR` continue running undisturbed on legacy VistA.

---

### User Story 2 - Federated Multi-Hospital Master Patient Index & Fuzzy Duplicate Reconciliation (Priority: P1)

A clinician or identity officer searches for a veteran across all three VA facilities (`va-east`, `va-west`, `va-south`) and receives a single unified clinical chart linking all facility-local DFNs under one canonical Master Patient Index (MPI) record, while deliberate fuzzy-duplicate registrations (nickname mismatch, hyphenated surname, 1-digit SSN transposition) automatically trigger a durable reconciliation workflow for review and merge.

**Why this priority**: Eliminates fragmented per-hospital VistA silos (the #1 clinical safety hazard across VA Medical Centers) while preserving auditability of every identity link/merge.

**Independent Test**: Ingest all 31 local patient records from the 3 hospitals and verify: (a) 3 known cross-hospital travelers automatically unify under their national ICN, and (b) all 3 deliberate fuzzy-duplicate pairs (`SMITH,ROBERT J`/`SMITH,BOB JAMES`, `GARCIA,MARIA ELENA`/`GARCIA-LOPEZ,MARIA`, `CHEN,DAVID K`/`CHEN,DAVE`) are detected with match scores and routed into durable reconciliation workflows that merge cleanly upon approval.

**Acceptance Scenarios**:

1. **Given** `VETERAN,ELENA M` (`ICN 1000000101V420101`) has local records at both `va-east` (DFN `101`) and `va-west` (DFN `201`), **When** a clinician requests her unified chart by ICN, **Then** the response merges Boston vitals/labs/meds/notes with Palo Alto allergies/meds/notes in under 200ms with full facility provenance.
2. **Given** `SMITH,BOB JAMES` registers at `va-south` (DFN `304`, no ICN) matching `SMITH,ROBERT J` at `va-east` (DFN `104`, same DOB + SSN), **When** MPI ingestion runs, **Then** a durable reconciliation workflow opens in `PENDING_REVIEW` state; when approved, both facility DFNs link under `1000000404V550404` and `va-east`'s severe Aspirin allergy becomes immediately visible to `va-south`.

---

### User Story 3 - Cross-Site Drug-Allergy & Drug-Drug Clinical Safety Guardrails with Pluggable RxNorm/openFDA (Priority: P1)

Before a new medication or contrast order is finalized at one VA hospital, the platform evaluates cross-site allergies and active prescriptions from all linked facilities using a pluggable formulary/interaction provider (backed by open RxNorm/openFDA clinical rules instead of proprietary licensed drug databases) and blocks or warns with grounded citations.

**Why this priority**: Directly demonstrates life-saving clinical value unlocked immediately by federating VistA onto an event-driven platform.

**Independent Test**: Submit an Amoxicillin order for `VETERAN,ELENA M` at `va-east` (where no local allergy exists) and verify the platform detects her `va-west` severe Penicillin anaphylaxis via RxNorm beta-lactam class mapping and returns a `CRITICAL_BLOCK` alert citing `va-west` FileMan `^GMR(120.8,3001)`. Similarly detect `JACKSON,MARCUS T`'s cross-site Warfarin (`va-west`) + Ibuprofen (`va-south`) GI bleed interaction.

**Acceptance Scenarios**:

1. **Given** `VETERAN,ELENA M` has a severe Penicillin allergy at `va-west` and zero local allergies at `va-east`, **When** a clinician at `va-east` orders `AMOXICILLIN 500MG CAP`, **Then** the safety workflow flags a `CRITICAL` beta-lactam cross-reactivity alert citing station `501` (`va-west`) and IEN `3001`.
2. **Given** `JACKSON,MARCUS T` has active `WARFARIN SODIUM 5MG` at `va-west` and `IBUPROFEN 800MG` at `va-south`, **When** a cross-site medication safety check runs, **Then** the pluggable RxNorm/openFDA interaction engine flags a `HIGH` anticoagulant+NSAID bleeding risk citing both prescriptions.

---

### User Story 4 - Sovereign On-Prem Clinical Summary & Duplicate-Triage Agent + MCP Exposure (Priority: P2)

A clinician asks an AI clinical assistant to summarize a veteran's cross-hospital chart or triage suspected duplicate patients. The assistant runs strictly on local on-prem inference (zero PHI leaving the enclave), fetches live clinical state via structured tools, enforces grounded verification rules (every clinical claim must cite a facility + FileMan IEN / event sequence), and also exposes safe read-only clinical tools over MCP.

**Why this priority**: Showcases Akka's Agentic AI Platform with sovereign on-prem LLM inference, grounded verification guardrails, and MCP interoperability.

**Acceptance Scenarios**:

1. **Given** a clinician asks *"Is it safe to prescribe Amoxicillin for Elena Veteran at VA Boston?"*, **When** the clinical safety agent executes against local on-prem inference, **Then** it invokes the unified chart + drug-allergy safety tools, cites `va-west` Station `501` Allergy IEN `3001` (`PENICILLIN - ANAPHYLAXIS`), and explicitly recommends against Amoxicillin.
2. **Given** an external AI assistant connects to `/mcp`, **When** it calls `getUnifiedPatientChart` or `checkOrderSafety`, **Then** it receives deterministic structured JSON grounded in live entity state.

---

### Edge Cases

- Duplicate ingestion of the same VistA record (idempotency): re-syncing `va-east` must not duplicate events, allergies, or MPI links.
- Missing ICN or transposed SSN digit (e.g., `CHEN,DAVE` `666660660` vs `CHEN,DAVID K` `666660606`): must never auto-merge silently; must route to human-approved reconciliation workflow with exact field-level evidence.
- Local inference endpoint temporarily unreachable: clinical safety checks (deterministic RxNorm/openFDA rules) must still execute and block unsafe orders with zero LLM dependency; agent endpoint must return a structured fallback message.
- PII protection: SSNs must be masked (`***-**-XXXX`) in all LLM prompts and agent responses while preserved for deterministic MPI matching inside domain entities.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST maintain an immutable, event-sourced clinical record per veteran (demographics, site links, allergies, vitals, medications, labs, orders, clinical notes) with full VA facility provenance (`site`, `station`, `dfn`, `fileman_ien`).
- **FR-002**: System MUST expose per-hospital, per-package read APIs matching canonical VistA ground-truth schemas for `DG`, `GMRA`, `GMRV`, `PSO`, `LR`, `OR`, and `TIU` so the Strangler Shadow Proxy can verify `0`-diff parity.
- **FR-003**: System MUST maintain a cross-hospital Master Patient Index (MPI) supporting exact ICN federation and probabilistic fuzzy-duplicate detection (Jaro/token name similarity + DOB + SSN/transposition distance).
- **FR-004**: System MUST execute a durable, resumable reconciliation workflow for suspected duplicate patients (`OPEN → PENDING_REVIEW → MERGED | REJECTED`), propagating merged links to unified chart views automatically.
- **FR-005**: System MUST define a pluggable `FormularySafetyProvider` interface with an open RxNorm/openFDA implementation detecting beta-lactam/penicillin cross-reactivity, sulfonamide/aspirin/contrast allergies, and high-risk drug-drug interactions (e.g., Warfarin + NSAID).
- **FR-006**: System MUST provide a grounded Clinical Safety & Triage Agent configured against the local on-prem OpenAI-compatible DeepSeek-V4.1-Flash endpoint (`llm-node:30000`), masking full SSNs before model invocation and enforcing citation grounding.
- **FR-007**: System MUST expose clinical query, safety check, and MPI triage capabilities via an MCP endpoint (`/mcp`).
- **FR-008**: System MUST provide a generalized, event-sourced `VistaPackageEntity` & `VistaPackageRegistryView` capable of hosting and verifying all remaining `^DIC(9.4)` factory-migrated packages with schema-validated FileMan record parity.

### Key Entities

- **PatientChart (`DG` + `GMRA` + `GMRV` + `PSO` + `LR` + `OR` + `TIU`)**: Canonical veteran clinical aggregate keyed by `canonicalPatientId` (ICN or provisional site-scoped ID), containing linked hospital identities and full clinical panels with FileMan IEN provenance.
- **MpiReconciliation (`MPIF`)**: Durable cross-hospital duplicate-patient workflow tracking candidate pair, deterministic match score & evidence, clinical safety risk preview, and clinician decision (`MERGED` / `REJECTED`).
- **VistaPackageRecord (Factory Estate)**: Event-sourced record & parity ledger per `^DIC(9.4)` package enabling 100% estate coverage.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% (`0 diffs`) canonical parity across all 7 Gold-Standard Clinical Spine packages (`DG`, `GMRA`, `GMRV`, `PSO`, `LR`, `OR`, `TIU`) in live `SHADOW` mode against `va-east`, `va-west`, and `va-south`.
- **SC-002**: 100% detection of all 3 cross-hospital travelers and all 3 deliberate fuzzy-duplicate pairs upon multi-hospital ingestion, with sub-second unified chart queries.
- **SC-003**: 100% deterministic detection of cross-site Penicillin/Amoxicillin anaphylaxis and Warfarin/Ibuprofen interaction hazards without proprietary licensed drug databases.
- **SC-004**: 100% sovereign on-prem execution of the Clinical Safety Agent with zero full-SSN leakage and explicit facility+IEN citations in every response.

## Requirement Traceability

| Requirement | Akka Component(s) | Verification Test / Evidence | Status |
| :--- | :--- | :--- | :--- |
| **FR-001** | `PatientChartEntity`, `PatientChart` | `PatientChartEntityInvariantTest`, `ClinicalSpineIntegrationTest`, `parity-suite` (32/32) | Verified |
| **FR-002** | `ClinicalStranglerEndpoint`, `PatientChartEntity` | `cmd/strangler-proxy` `SHADOW` parity (`0 diffs` across 28 hospital×package cells) | Verified |
| **FR-003** | `PatientIndexView`, `MpiMatcher`, `MpiAndSafetyEndpoint` | `MpiMatcherTest`, live 4-site scan (all 4 fuzzy-duplicate pairs detected) | Verified |
| **FR-004** | `MpiReconciliationWorkflow`, `MpiWorkflowsView` | `VistaClinicalPlatformIntegrationTest` (pause, merge & reject compensation) | Verified |
| **FR-005** | `FormularySafetyProvider`, `OpenRxNormSafetyProvider`, `SafetyAlertConsumer` | `OpenRxNormSafetyProviderTest`, `parity-suite` (VA+IHS Penicillin/Warfarin/Sulfa blocks) | Verified |
| **FR-006** | `ClinicalSafetyAgent`, `PhiModelInputGuardrail`, `ClinicalGroundingResponseGuardrail` | `VistaClinicalPlatformIntegrationTest` (fail-closed guardrails), live `llm-node:30000` proof | Verified |
| **FR-007** | `VistaClinicalMcpEndpoint` (`/mcp`) | `VistaClinicalPlatformIntegrationTest` & live `/mcp` endpoint | Verified |
| **FR-008** | `VistaPackageEntity`, `VistaPackageView`, `akka-vista-estate` (348 entities) | 696 `EventSourcedTestKit` tests on `build-node` + 469-package live ledger | Verified |
| **SC-001** | `ClinicalStranglerEndpoint`, `cmd/strangler-proxy` | `docs/data/parity_suite_report.json` (`32/32 PASS`, `0 diffs`) | Verified |
| **SC-002** | `MpiReconciliationWorkflow`, `PatientIndexView` | Live 4-facility ingestion + MPI duplicate scan (`va-east`, `va-west`, `va-south`, `ihs-navajo`) | Verified |
| **SC-003** | `OpenRxNormSafetyProvider`, `MpiAndSafetyEndpoint` | `OpenRxNormSafetyProviderTest` + live cross-agency order blocks | Verified |
| **SC-004** | `ClinicalSafetyAgent`, `PhiModelInputGuardrail`, `ClinicalGroundingResponseGuardrail` | Live SSN guardrail block (`parity-suite`) + grounded citation test | Verified |


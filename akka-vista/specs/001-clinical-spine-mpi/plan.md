# Implementation Plan: Multi-Hospital Clinical Spine, Federated MPI & Sovereign Clinical Safety Agent

**Branch**: `001-clinical-spine-mpi` | **Date**: 2026-12-04 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `specs/001-clinical-spine-mpi/spec.md`

## Summary

Build the Gold-Standard Clinical Spine, Federated Master Patient Index (MPI), Pluggable RxNorm/openFDA Safety Engine, Sovereign Local LLM Clinical Safety Agent, MCP Endpoint, and Factory Package Ledger on **Akka SDK 3.7.3 (Java 21)**, deployed to `akka-node:9000` and wired directly behind the live Go Strangler Shadow Proxy on `vista-node:8095`.

## Technical Context

**Language/Version**: Java 21 LTS (Akka SDK 3.7.3) + Go 1.24 (VistA Bridge / Strangler Proxy / Extractor / DocGen) + TypeScript (Live Control Plane UI)
**Primary Dependencies**: `io.akka:akka-javasdk-parent:3.7.3` (zero external third-party runtime dependencies; Constitution Principle I compliant)
**Storage**: Akka Event Sourced Entity journals & View projections (Akka local dev / cluster persistence)
**Testing**: JUnit 5 + `EventSourcedTestKit` + `TestKitSupport` + `TestModelProvider` + Live VistA Oracle Parity Harness (`vista-node`)
**Target Platform**: Linux x86_64 (`akka-node` runtime, `build-node` 72-core parallel test farm, `vista-node` VistA sandbox, `llm-node` SGLang inference)
**Performance Goals**: <200ms cross-hospital unified chart queries; 0-diff canonical parity in `SHADOW` mode
**Constraints**: Zero PHI leaves LAN; full SSNs masked before any LLM invocation; zero proprietary drug database licenses

## Constitution Check

- **Principle I (Akka SDK First)**: PASS — All stateful clinical records, MPI workflows, cross-hospital queries, reactive alerts, agents, and MCP tools use Akka SDK 3.7.3 primitives exclusively. Zero extra Maven dependencies added.
- **Principle II (Design Principles)**: PASS — Domain models (`domain/`), Akka components (`application/`), and REST/MCP APIs (`api/`) strictly separated. Every component choice justified in the table below.
- **Principle III (Test Coverage)**: PASS — Unit tests for domain logic & `EventSourcedTestKit` + integration tests via `TestKitSupport` & `TestModelProvider` + live 3-hospital VistA shadow-diff verification.
- **Principle IV (Simplicity)**: PASS — Single cohesive Akka service (`akka-vista`) with clear domain packages (`clinical`, `mpi`, `safety`, `agent`, `registry`), flat Java 21 `record` models, and direct `ComponentClient` calls.

## Project Structure

```text
akka-vista/src/main/java/io/vistaakka/
├── domain/
│   ├── ClinicalModels.java          # Immutable records: SiteIdentity, Allergy, Vital, Medication, Lab, ClinicalOrder, ClinicalNote, UnifiedChart
│   ├── PatientChartEvent.java       # Sealed @TypeName events for PatientChartEntity
│   ├── MpiMatchEngine.java          # Pure domain probabilistic fuzzy-duplicate scorer (name/DOB/SSN transposition)
│   ├── FormularySafetyProvider.java # Pluggable interface + OpenRxNormSafetyProvider (open RxNorm/openFDA rules)
│   ├── SafetyCheckResult.java       # Structured clinical alerts with facility + FileMan IEN citations
│   └── VistaPackageModels.java      # Models & sealed events for 100% ^DIC(9.4) Factory Package Registry
├── application/
│   ├── PatientChartEntity.java      # EventSourcedEntity<UnifiedChart, PatientChartEvent> (immutable HIPAA audit trail)
│   ├── SitePatientIndexView.java    # View mapping (site, dfn) -> canonicalPatientId + per-site resource queries
│   ├── UnifiedChartView.java        # View for cross-hospital search (name, ICN, site, allergy alerts)
│   ├── MpiReconciliationWorkflow.java # Durable Workflow<MpiReconciliationState> for duplicate triage & merge
│   ├── SafetyAlertConsumer.java     # Consumer reacting to new orders/meds/allergies for proactive safety alerts
│   ├── ClinicalSafetyAgent.java     # Akka Agent backed by local Local LLM DeepSeek-V4.1-Flash with SSN masking & citations
│   └── VistaPackageEntity.java      # EventSourcedEntity tracking per-package FileMan schema, records & oracle parity
└── api/
    ├── ClinicalStranglerEndpoint.java # @HttpEndpoint serving /api/{dg,gmra,gmrv,pso,lr,or,tiu}/{site}/{resource} + ingestion
    ├── MpiAndSafetyEndpoint.java      # @HttpEndpoint for unified chart, MPI duplicate workflows, order safety, and agent chat
    ├── PackageRegistryEndpoint.java   # @HttpEndpoint for 100% ^DIC(9.4) estate parity ledger
    └── VistaClinicalMcpEndpoint.java  # @McpEndpoint (/mcp) exposing grounded clinical tools
```

## Component Architecture

| Domain concept / process | Component | Why this component | Rejected alternative and why not (close-call decisions) |
|---|---|---|---|
| Veteran clinical chart (`DG`/`GMRA`/`GMRV`/`PSO`/`LR`/`OR`/`TIU`) | **Event Sourced Entity** (`PatientChartEntity`) | Immutable HIPAA-grade clinical audit trail, deterministic event replay, and downstream reactive safety checks are core EHR requirements | **Key Value Entity**: loses clinical mutation history and cannot drive reactive event-sourced safety consumers |
| Site-local DFN lookup & per-hospital strangler parity queries | **View** (`SitePatientIndexView`) | Queries across entities by non-ID attributes (`site`, `dfn`, `icn`, `lastName`) | **Direct Entity Read**: only works when caller already holds canonical `patientId` |
| Cross-hospital fuzzy-duplicate reconciliation (`MPIF`) | **Workflow** (`MpiReconciliationWorkflow`) | Multi-step durable process: detect → pause for clinician approval → execute cross-entity merge with recovery/compensation | **Consumer chain**: cannot pause for human review, expose workflow status, or compensate a failed partial merge |
| Proactive cross-site drug-allergy / drug-drug alert generation | **Consumer** (`SafetyAlertConsumer`) | Reacts asynchronously to persisted `AllergyRecorded`, `MedicationRecorded`, `OrderPlaced`, and `PatientMerged` events | **Synchronous check inside Entity handler**: violates single responsibility and blocks ingestion on cross-cutting safety rules |
| RxNorm/openFDA clinical safety rules & MPI fuzzy matching | **Plain Domain Classes** (`OpenRxNormSafetyProvider`, `MpiMatchEngine`) | Pure deterministic computation with zero mutable state or external I/O | **Akka Component**: unnecessary persistence/overhead for pure functions |
| Sovereign clinical summary & duplicate triage assistant | **Agent** (`ClinicalSafetyAgent`) | Request-response LLM reasoning with `@FunctionTool` chart/safety lookups, session memory, and native Local LLM OpenAI chat-completions provider | **AutonomousAgent**: clinical safety query is a bounded request-response with deterministic tool calls, not an open-ended multi-hour delegation graph |
| External AI tool interoperability | **MCP Endpoint** (`VistaClinicalMcpEndpoint`) | Exposes read-only unified chart, order safety, and MPI triage tools at `/mcp` | **HTTP Endpoint only**: lacks MCP schema discovery for external AI agents |
| Full `^DIC(9.4)` migration parity ledger (469 packages) | **Event Sourced Entity** (`VistaPackageEntity`) | Auditable history of spec generation, oracle test runs, self-repairs, and parity transitions per VistA package | **Key Value Entity**: loses migration wave / self-repair audit history |

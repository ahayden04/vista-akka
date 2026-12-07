# ADR-0001: Incremental Strangler-Fig Modernization of VA VistA & IHS RPMS on Akka SDK 3.7.3

- **Status:** Accepted
- **Date:** 2026-12-04
- **Context:** VA VistA (469 `^DIC(9.4)` packages, 2,932 FileMan files, 39,679 MUMPS routines) + IHS RPMS (`^AUPNPAT`, `^AUPNVSIT`, `^AUPNPROB`)

## Decision

We modernize VA VistA and IHS RPMS incrementally using a **Strangler-Fig Proxy (`LEGACY → SHADOW → CUTOVER`)** in front of the live YottaDB/MUMPS instances, backed by an **Akka SDK 3.7.3** Event-Sourced platform (`PatientChartEntity`, 8 deep Wave 2 entities, `VistaPackageEntity`, 348 generated Wave 2+ estate entities in `akka-vista-estate/`, `PatientIndexView`, `MpiWorkflowsView`, `VistaPackageView`, `MpiReconciliationWorkflow`, `SafetyAlertConsumer`, `TaskManReplacementTimedAction`, and `ClinicalSafetyAgent` with runtime-enforced `ModelCallGuardrail` + `AgentResponseGuardrail`).

1. **Zero-Downtime Verification (`SHADOW` mode):** Every clinical read executes concurrently against both live MUMPS/YottaDB and Akka, comparing canonical JSON via a deterministic diff engine before traffic flips to `CUTOVER`.
2. **Native Wire Interoperability (`[XWB]` + HL7 v2.5.1):** Legacy CPRS/VistA clients continue speaking VistA RPC Broker (`[XWB]`) and HL7 MLLP while Akka writes durably into its PostgreSQL 17.12 R2DBC event journal (`synchronous_commit=on`) and synchronizes dual-write allergy events back to MUMPS during coexistence.
3. **Deterministic Clinical Safety + Sovereign On-Prem AI:** Life-safety drug-allergy and drug-drug checks execute deterministically via a pluggable `FormularySafetyProvider` (`OpenRxNormSafetyProvider`, zero proprietary drug-DB lock-in). The `ClinicalSafetyAgent` runs strictly on-prem (`deepseek-v4.1-flash` on NVIDIA Local LLM) guarded by fail-closed `PhiModelInputGuardrail` and `ClinicalGroundingResponseGuardrail`.
4. **Honest 469-Package Accounting:** Every `^DIC(9.4)` entry is classified with verifiable artifacts: 11 Gold-Standard Clinical Spine packages, 348 active Wave 2+ packages with compiled Akka entities + `EventSourcedTestKit` suites, 24 platform-replaced infrastructure packages mapped to Akka Runtime/JVM equivalents, and 86 zero-footprint historical stubs verified retired.

## Consequences

- **Positive:** Eliminates big-bang EHRM cutover risk; unlocks federated multi-hospital VA + IHS clinical safety immediately; proves zero-MUMPS survival once a package enters `CUTOVER`.
- **Trade-offs:** Dual-mode operation requires maintaining canonical schema mappers and strict idempotency on VistA record ingestion until legacy sites decommission YottaDB.

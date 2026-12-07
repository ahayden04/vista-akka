-------------------------- MODULE StranglerCutover --------------------------
(*
 * Formal TLA+ specification of the VistA/RPMS -> Akka SDK 3.7.3 Strangler-Fig
 * Cutover & Emergency Zero-Loss Rollback Protocol (Phase 10).
 *
 * Models:
 *   - Package lifecycle: LEGACY <-> SHADOW <-> CUTOVER <-> ROLLBACK_FENCE
 *   - Concurrent clinician writes across LEGACY, SHADOW, and CUTOVER
 *   - Live MUMPS/YottaDB outage (vistaUp = FALSE, i.e., MUMPS=0) during CUTOVER
 *   - Fenced emergency rollback drain (CUTOVER -> ROLLBACK_FENCE -> SHADOW/LEGACY)
 *   - Comparison against an unfenced rollback (UseRollbackFence = FALSE) proving
 *     TLC detects split-brain committed write loss without the fence.
 *)
EXTENDS FiniteSets

CONSTANTS
    Writes,            \* Finite set of distinct clinician clinical writes (e.g. {w1, w2, w3})
    UseRollbackFence   \* TRUE for production fenced protocol; FALSE to verify TLC catches unfenced bug

VARIABLES
    mode,              \* Current strangler mode: "LEGACY" | "SHADOW" | "CUTOVER" | "ROLLBACK_FENCE"
    vistaStore,        \* Subset of Writes persisted in legacy YottaDB FileMan globals
    akkaStore,         \* Subset of Writes persisted in durable Akka PostgreSQL 17.12 R2DBC journal
    committed,         \* Subset of Writes acknowledged HTTP 200 to clinicians
    vistaUp,           \* TRUE when legacy YottaDB container is online; FALSE during MUMPS=0 outage
    rollbackVerified   \* TRUE after a rollback transitions back to SHADOW/LEGACY

vars == <<mode, vistaStore, akkaStore, committed, vistaUp, rollbackVerified>>

Modes == {"LEGACY", "SHADOW", "CUTOVER", "ROLLBACK_FENCE"}

ActiveStore ==
    IF mode \in {"LEGACY", "SHADOW"} THEN vistaStore ELSE akkaStore

TypeOK ==
    /\ mode \in Modes
    /\ vistaStore \subseteq Writes
    /\ akkaStore \subseteq Writes
    /\ committed \subseteq Writes
    /\ vistaUp \in BOOLEAN
    /\ rollbackVerified \in BOOLEAN

Init ==
    /\ mode = "LEGACY"
    /\ vistaStore = {}
    /\ akkaStore = {}
    /\ committed = {}
    /\ vistaUp = TRUE
    /\ rollbackVerified = FALSE

(* Clinician write in LEGACY: committed to YottaDB FileMan globals *)
LegacyWrite(w) ==
    /\ mode = "LEGACY"
    /\ vistaUp = TRUE
    /\ w \in Writes \ committed
    /\ vistaStore' = vistaStore \cup {w}
    /\ committed' = committed \cup {w}
    /\ rollbackVerified' = FALSE
    /\ UNCHANGED <<mode, akkaStore, vistaUp>>

(* Background sync from YottaDB to Akka while LEGACY or SHADOW *)
SyncVistaToAkka ==
    /\ mode \in {"LEGACY", "SHADOW"}
    /\ vistaUp = TRUE
    /\ vistaStore \ akkaStore # {}
    /\ akkaStore' = akkaStore \cup vistaStore
    /\ UNCHANGED <<mode, vistaStore, committed, vistaUp, rollbackVerified>>

(* Promote LEGACY -> SHADOW once Akka has caught up with all YottaDB records *)
PromoteLegacyToShadow ==
    /\ mode = "LEGACY"
    /\ vistaUp = TRUE
    /\ vistaStore \subseteq akkaStore
    /\ mode' = "SHADOW"
    /\ UNCHANGED <<vistaStore, akkaStore, committed, vistaUp, rollbackVerified>>

(* Clinician write in SHADOW: authoritative in YottaDB and mirrored to Akka *)
ShadowWrite(w) ==
    /\ mode = "SHADOW"
    /\ vistaUp = TRUE
    /\ w \in Writes \ committed
    /\ vistaStore' = vistaStore \cup {w}
    /\ akkaStore' = akkaStore \cup {w}
    /\ committed' = committed \cup {w}
    /\ rollbackVerified' = FALSE
    /\ UNCHANGED <<mode, vistaUp>>

(* Promote SHADOW -> CUTOVER only when 0-diff parity holds (vistaStore = akkaStore) *)
PromoteShadowToCutover ==
    /\ mode = "SHADOW"
    /\ vistaStore = akkaStore
    /\ mode' = "CUTOVER"
    /\ rollbackVerified' = FALSE
    /\ UNCHANGED <<vistaStore, akkaStore, committed, vistaUp>>

(* Clinician write in CUTOVER: committed durably to Akka PostgreSQL 17.12 R2DBC journal even when MUMPS=0 *)
CutoverWrite(w) ==
    /\ mode = "CUTOVER"
    /\ w \in Writes \ committed
    /\ akkaStore' = akkaStore \cup {w}
    /\ committed' = committed \cup {w}
    /\ UNCHANGED <<mode, vistaStore, vistaUp, rollbackVerified>>

(* Legacy YottaDB container outage (MUMPS=0) and recovery during CUTOVER *)
ToggleVistaOutage ==
    /\ mode = "CUTOVER"
    /\ vistaUp' = ~vistaUp
    /\ UNCHANGED <<mode, vistaStore, akkaStore, committed, rollbackVerified>>

(* Fenced Rollback Step 1: Enter ROLLBACK_FENCE (pauses new cutover mutations) *)
EnterRollbackFence ==
    /\ UseRollbackFence = TRUE
    /\ mode = "CUTOVER"
    /\ vistaUp = TRUE
    /\ mode' = "ROLLBACK_FENCE"
    /\ UNCHANGED <<vistaStore, akkaStore, committed, vistaUp, rollbackVerified>>

(* Fenced Rollback Step 2: Idempotently replay one Akka-only record into YottaDB *)
DrainWriteToVista(w) ==
    /\ mode = "ROLLBACK_FENCE"
    /\ vistaUp = TRUE
    /\ w \in akkaStore \ vistaStore
    /\ vistaStore' = vistaStore \cup {w}
    /\ UNCHANGED <<mode, akkaStore, committed, vistaUp, rollbackVerified>>

(* Fenced Rollback Step 3: Release fence to SHADOW or LEGACY once Akka delta is 100% drained *)
CompleteFencedRollback(target) ==
    /\ mode = "ROLLBACK_FENCE"
    /\ vistaUp = TRUE
    /\ target \in {"SHADOW", "LEGACY"}
    /\ akkaStore \subseteq vistaStore
    /\ mode' = target
    /\ rollbackVerified' = TRUE
    /\ UNCHANGED <<vistaStore, akkaStore, committed, vistaUp>>

(* Negative control (ONLY when UseRollbackFence = FALSE): unfenced direct mode flip *)
UnfencedRollbackBug(target) ==
    /\ UseRollbackFence = FALSE
    /\ mode = "CUTOVER"
    /\ vistaUp = TRUE
    /\ target \in {"SHADOW", "LEGACY"}
    /\ mode' = target
    /\ rollbackVerified' = TRUE
    /\ UNCHANGED <<vistaStore, akkaStore, committed, vistaUp>>

Next ==
    \/ \E w \in Writes : LegacyWrite(w)
    \/ SyncVistaToAkka
    \/ PromoteLegacyToShadow
    \/ \E w \in Writes : ShadowWrite(w)
    \/ PromoteShadowToCutover
    \/ \E w \in Writes : CutoverWrite(w)
    \/ ToggleVistaOutage
    \/ EnterRollbackFence
    \/ \E w \in Writes : DrainWriteToVista(w)
    \/ \E target \in {"SHADOW", "LEGACY"} : CompleteFencedRollback(target)
    \/ \E target \in {"SHADOW", "LEGACY"} : UnfencedRollbackBug(target)

Spec == Init /\ [][Next]_vars

(* ==================== SAFETY INVARIANTS ==================== *)

(* Invariant 1: Every committed clinician write exists in the active authoritative store *)
NoLostCommittedWrite ==
    committed \subseteq ActiveStore

(* Invariant 2: Single primary authority — no split-brain divergence in SHADOW or during fence *)
NoSplitBrainPrimary ==
    /\ (mode = "SHADOW" => vistaStore = akkaStore)
    /\ (mode = "CUTOVER" => vistaStore \subseteq akkaStore)
    /\ (mode = "ROLLBACK_FENCE" => vistaStore \subseteq akkaStore /\ committed \subseteq akkaStore)

(* Invariant 3: After emergency rollback completes, both stores hold exact 0-diff parity *)
RollbackRestoresZeroDiff ==
    rollbackVerified => (vistaStore = akkaStore /\ committed \subseteq vistaStore)

=============================================================================

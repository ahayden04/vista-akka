/-!
# VistaAkkaSafety — Machine-Checked Lean 4 Safety & Modernization Proofs

Self-contained Lean 4 formalization of the four core architectural guarantees of
the VA VistA & IHS RPMS -> Akka SDK 3.7.3 modernization platform:

1. `fenced_cutover_and_rollback_preserves_writes`
2. `cross_agency_allergy_safety_monotonic`
3. `phi_guardrail_blocks_raw_ssn`
4. `self_shrinking_graduation_sound`

Constructive Lean 4 proofs checked directly by the Lean kernel with complete derivations.
-/

namespace VistaAkkaSafety

-- ============================================================================
-- 1. Fenced Strangler Cutover & Zero-Loss Rollback Preservation
-- ============================================================================

inductive StranglerMode where
  | legacy
  | shadow
  | cutover
  | rollbackFence
  deriving DecidableEq, Repr

structure StranglerState (W : Type) where
  mode      : StranglerMode
  vista     : List W
  akka      : List W
  committed : List W

def activeStore {W : Type} (s : StranglerState W) : List W :=
  match s.mode with
  | .legacy        => s.vista
  | .shadow        => s.vista
  | .cutover       => s.akka
  | .rollbackFence => s.akka

def SubsetList {W : Type} (a b : List W) : Prop :=
  ∀ x, x ∈ a → x ∈ b

/-- Safety invariant maintained across all valid fenced strangler transitions. -/
def StranglerInvariant {W : Type} (s : StranglerState W) : Prop :=
  SubsetList s.committed (activeStore s) ∧
  (s.mode = .shadow → SubsetList s.vista s.akka ∧ SubsetList s.akka s.vista) ∧
  (s.mode = .cutover → SubsetList s.vista s.akka) ∧
  (s.mode = .rollbackFence → SubsetList s.vista s.akka)

/-- Valid transitions of the fenced strangler protocol (`LEGACY <-> SHADOW <-> CUTOVER <-> ROLLBACK_FENCE`). -/
inductive FencedStep {W : Type} : StranglerState W → StranglerState W → Prop where
  | legacyWrite (s : StranglerState W) (w : W) :
      s.mode = .legacy →
      FencedStep s { s with vista := w :: s.vista, committed := w :: s.committed }
  | syncToAkka (s : StranglerState W) :
      s.mode = .legacy →
      FencedStep s { s with akka := s.vista ++ s.akka }
  | promoteToShadow (s : StranglerState W) :
      s.mode = .legacy →
      SubsetList s.vista s.akka →
      SubsetList s.akka s.vista →
      FencedStep s { s with mode := .shadow }
  | shadowWrite (s : StranglerState W) (w : W) :
      s.mode = .shadow →
      FencedStep s { s with vista := w :: s.vista, akka := w :: s.akka, committed := w :: s.committed }
  | promoteToCutover (s : StranglerState W) :
      s.mode = .shadow →
      FencedStep s { s with mode := .cutover }
  | cutoverWrite (s : StranglerState W) (w : W) :
      s.mode = .cutover →
      FencedStep s { s with akka := w :: s.akka, committed := w :: s.committed }
  | enterRollbackFence (s : StranglerState W) :
      s.mode = .cutover →
      FencedStep s { s with mode := .rollbackFence }
  | drainRecord (s : StranglerState W) (w : W) :
      s.mode = .rollbackFence →
      w ∈ s.akka →
      FencedStep s { s with vista := w :: s.vista }
  | completeRollbackToShadow (s : StranglerState W) :
      s.mode = .rollbackFence →
      SubsetList s.akka s.vista →
      FencedStep s { s with mode := .shadow }
  | completeRollbackToLegacy (s : StranglerState W) :
      s.mode = .rollbackFence →
      SubsetList s.akka s.vista →
      FencedStep s { s with mode := .legacy }

/-- Reflexive-transitive closure of `FencedStep`. -/
inductive Reachable {W : Type} : StranglerState W → StranglerState W → Prop where
  | refl (s : StranglerState W) : Reachable s s
  | tail {s1 s2 s3 : StranglerState W} : Reachable s1 s2 → FencedStep s2 s3 → Reachable s1 s3

def initState (W : Type) : StranglerState W :=
  { mode := .legacy, vista := [], akka := [], committed := [] }

theorem init_invariant (W : Type) : StranglerInvariant (initState W) := by
  refine ⟨?_, ?_, ?_, ?_⟩
  · intro x hx; cases hx
  · intro h; cases h
  · intro h; cases h
  · intro h; cases h

theorem step_preserves_invariant {W : Type} {s1 s2 : StranglerState W}
    (hInv : StranglerInvariant s1) (hStep : FencedStep s1 s2) :
    StranglerInvariant s2 := by
  rcases hInv with ⟨hComm, hShad, hCut, hFence⟩
  cases hStep with
  | legacyWrite w hm =>
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm ⊢
      cases hx with
      | head => exact List.mem_cons_self
      | tail _ ht => exact List.mem_cons_of_mem w (hComm x ht)
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
  | syncToAkka hm =>
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm ⊢
      exact hComm x hx
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
  | promoteToShadow hm hVA hAV =>
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm
      simp only [activeStore]
      exact hComm x hx
    · intro _; exact ⟨hVA, hAV⟩
    · intro h; cases h
    · intro h; cases h
  | shadowWrite w hm =>
    have hEq := hShad hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm ⊢
      cases hx with
      | head => exact List.mem_cons_self
      | tail _ ht => exact List.mem_cons_of_mem w (hComm x ht)
    · intro _
      constructor
      · intro x hx
        cases hx with
        | head => exact List.mem_cons_self
        | tail _ ht => exact List.mem_cons_of_mem w (hEq.1 x ht)
      · intro x hx
        cases hx with
        | head => exact List.mem_cons_self
        | tail _ ht => exact List.mem_cons_of_mem w (hEq.2 x ht)
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
  | promoteToCutover hm =>
    have hEq := hShad hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm
      simp only [activeStore]
      exact hEq.1 x (hComm x hx)
    · intro h; cases h
    · intro _; exact hEq.1
    · intro h; cases h
  | cutoverWrite w hm =>
    have hSub := hCut hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm ⊢
      cases hx with
      | head => exact List.mem_cons_self
      | tail _ ht => exact List.mem_cons_of_mem w (hComm x ht)
    · intro h; rw [hm] at h; cases h
    · intro _ x hx; exact List.mem_cons_of_mem w (hSub x hx)
    · intro h; rw [hm] at h; cases h
  | enterRollbackFence hm =>
    have hSub := hCut hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm
      simp only [activeStore]
      exact hComm x hx
    · intro h; cases h
    · intro h; cases h
    · intro _; exact hSub
  | drainRecord w hm hw =>
    have hSub := hFence hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm ⊢
      exact hComm x hx
    · intro h; rw [hm] at h; cases h
    · intro h; rw [hm] at h; cases h
    · intro _ x hx
      cases hx with
      | head => exact hw
      | tail _ ht => exact hSub x ht
  | completeRollbackToShadow hm hAV =>
    have hSub := hFence hm
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm
      simp only [activeStore]
      exact hAV x (hComm x hx)
    · intro _; exact ⟨hSub, hAV⟩
    · intro h; cases h
    · intro h; cases h
  | completeRollbackToLegacy hm hAV =>
    refine ⟨?_, ?_, ?_, ?_⟩
    · intro x hx
      simp only [activeStore, hm] at hComm
      simp only [activeStore]
      exact hAV x (hComm x hx)
    · intro h; cases h
    · intro h; cases h
    · intro h; cases h

/-- Theorem 1: Every committed clinician write across LEGACY, SHADOW, CUTOVER,
    and emergency fenced ROLLBACK is preserved in the active authoritative store
    with zero data loss. -/
theorem fenced_cutover_and_rollback_preserves_writes {W : Type} {s : StranglerState W}
    (hReach : Reachable (initState W) s) :
    ∀ w, w ∈ s.committed → w ∈ activeStore s := by
  have hInv : StranglerInvariant s := by
    induction hReach with
    | refl => exact init_invariant W
    | tail _ hStep ih => exact step_preserves_invariant ih hStep
  exact hInv.1


-- ============================================================================
-- 2. Cross-Agency Clinical Allergy & Drug-Interaction Safety Monotonicity
-- ============================================================================

inductive AgencySite where
  | vaEast
  | vaWest
  | vaSouth
  | ihsNavajo
  deriving DecidableEq, Repr

inductive DrugClass where
  | penicillinBetaLactam
  | sulfonamide
  | warfarin
  | nsaid
  | other
  deriving DecidableEq, Repr

inductive Severity where
  | mild
  | moderate
  | severe
  deriving DecidableEq, Repr

structure AllergyFact where
  site      : AgencySite
  drugClass : DrugClass
  severity  : Severity
  deriving DecidableEq, Repr

structure ActiveMedFact where
  site      : AgencySite
  drugClass : DrugClass
  deriving DecidableEq, Repr

structure UnifiedChart where
  allergies  : List AllergyFact
  activeMeds : List ActiveMedFact

structure ProposedOrder where
  originSite : AgencySite
  drugClass  : DrugClass

inductive SafetyDecision where
  | allow
  | block
  deriving DecidableEq, Repr

def isContraindicatedByAllergy (a : AllergyFact) (ord : ProposedOrder) : Bool :=
  (a.severity == .severe) && (a.drugClass == ord.drugClass) && (ord.drugClass != .other)

def isWarfarinNsaidConflict (m : ActiveMedFact) (ord : ProposedOrder) : Bool :=
  ((m.drugClass == .warfarin) && (ord.drugClass == .nsaid)) ||
  ((m.drugClass == .nsaid) && (ord.drugClass == .warfarin))

def evaluateOrder (chart : UnifiedChart) (ord : ProposedOrder) : SafetyDecision :=
  if chart.allergies.any (fun a => isContraindicatedByAllergy a ord) ||
     chart.activeMeds.any (fun m => isWarfarinNsaidConflict m ord)
  then .block
  else .allow

/-- Federation / MPI reconciliation monotonicity: chart2 extends chart1 with additional
    records from any VA/IHS agency while preserving all previously linked records. -/
def ChartExtends (c1 c2 : UnifiedChart) : Prop :=
  (∀ a, a ∈ c1.allergies → a ∈ c2.allergies) ∧
  (∀ m, m ∈ c1.activeMeds → m ∈ c2.activeMeds)

/-- Theorem 2: Once a severe drug-class allergy (e.g. Penicillin/beta-lactam or
    Sulfonamide/SJS) is recorded at ANY federated agency (`va-east`, `va-west`,
    `va-south`, `ihs-navajo`) and linked via MPI reconciliation, no subsequent
    chart extension can ever cause `evaluateOrder` to return `.allow` for a
    contraindicated order. -/
theorem cross_agency_allergy_safety_monotonic
    (c1 c2 : UnifiedChart) (ord : ProposedOrder)
    (site : AgencySite) (cls : DrugClass)
    (hCls : cls ≠ .other)
    (hAllergy : { site := site, drugClass := cls, severity := .severe } ∈ c1.allergies)
    (hOrd : ord.drugClass = cls)
    (hExt : ChartExtends c1 c2) :
    evaluateOrder c2 ord = .block ∧ evaluateOrder c2 ord ≠ .allow := by
  have hIn2 : { site := site, drugClass := cls, severity := .severe } ∈ c2.allergies :=
    hExt.1 _ hAllergy
  have hAny : c2.allergies.any (fun a => isContraindicatedByAllergy a ord) = true := by
    apply List.any_eq_true.mpr
    refine ⟨{ site := site, drugClass := cls, severity := .severe }, hIn2, ?_⟩
    simp [isContraindicatedByAllergy, hOrd, hCls]
  have hBlock : evaluateOrder c2 ord = .block := by
    simp [evaluateOrder, hAny]
  exact ⟨hBlock, by rw [hBlock]; intro h; cases h⟩

/-- Corollary: Cross-agency Warfarin + NSAID major bleeding interaction is also monotonic. -/
theorem cross_agency_warfarin_nsaid_monotonic
    (c1 c2 : UnifiedChart) (ord : ProposedOrder) (site : AgencySite)
    (hMed : { site := site, drugClass := .warfarin } ∈ c1.activeMeds)
    (hOrd : ord.drugClass = .nsaid)
    (hExt : ChartExtends c1 c2) :
    evaluateOrder c2 ord = .block := by
  have hIn2 : { site := site, drugClass := .warfarin } ∈ c2.activeMeds :=
    hExt.2 _ hMed
  have hAny : c2.activeMeds.any (fun m => isWarfarinNsaidConflict m ord) = true := by
    apply List.any_eq_true.mpr
    refine ⟨{ site := site, drugClass := .warfarin }, hIn2, ?_⟩
    simp [isWarfarinNsaidConflict, hOrd]
  simp [evaluateOrder, hAny]


-- ============================================================================
-- 3. Fail-Closed PHI Guardrail Blocks Any Unmasked 9-Digit SSN
-- ============================================================================

def isAsciiDigit (c : Char) : Bool :=
  '0' ≤ c && c ≤ '9'

def startsWithDashedSSN : List Char → Bool
  | d1 :: d2 :: d3 :: '-' :: d4 :: d5 :: '-' :: d6 :: d7 :: d8 :: d9 :: _ =>
      isAsciiDigit d1 && isAsciiDigit d2 && isAsciiDigit d3 &&
      isAsciiDigit d4 && isAsciiDigit d5 &&
      isAsciiDigit d6 && isAsciiDigit d7 && isAsciiDigit d8 && isAsciiDigit d9
  | _ => false

def startsWithBareSSN : List Char → Bool
  | d1 :: d2 :: d3 :: d4 :: d5 :: d6 :: d7 :: d8 :: d9 :: _ =>
      isAsciiDigit d1 && isAsciiDigit d2 && isAsciiDigit d3 &&
      isAsciiDigit d4 && isAsciiDigit d5 && isAsciiDigit d6 &&
      isAsciiDigit d7 && isAsciiDigit d8 && isAsciiDigit d9
  | _ => false

def containsRawSSN : List Char → Bool
  | [] => false
  | c :: cs =>
      startsWithDashedSSN (c :: cs) || startsWithBareSSN (c :: cs) || containsRawSSN cs

inductive GuardrailDecision where
  | rejectPhi
  | allowToModel
  deriving DecidableEq, Repr

def phiGuardrail (prompt : List Char) : GuardrailDecision :=
  if containsRawSSN prompt then .rejectPhi else .allowToModel

theorem containsRawSSN_append_right (p s : List Char)
    (hs : containsRawSSN s = true) :
    containsRawSSN (p ++ s) = true := by
  induction p with
  | nil => exact hs
  | cons c cs ih =>
    simp only [List.cons_append, containsRawSSN, ih, Bool.or_true]

/-- Theorem 3a: Any prompt containing an unmasked dashed 9-digit SSN (`DDD-DD-DDDD`)
    anywhere inside it is deterministically rejected fail-closed before model invocation. -/
theorem phi_guardrail_blocks_raw_ssn
    (prefixChars suffixChars : List Char)
    (d1 d2 d3 d4 d5 d6 d7 d8 d9 : Char)
    (h1 : isAsciiDigit d1 = true) (h2 : isAsciiDigit d2 = true) (h3 : isAsciiDigit d3 = true)
    (h4 : isAsciiDigit d4 = true) (h5 : isAsciiDigit d5 = true) (h6 : isAsciiDigit d6 = true)
    (h7 : isAsciiDigit d7 = true) (h8 : isAsciiDigit d8 = true) (h9 : isAsciiDigit d9 = true) :
    phiGuardrail (prefixChars ++ ([d1, d2, d3, '-', d4, d5, '-', d6, d7, d8, d9] ++ suffixChars))
      = .rejectPhi := by
  have hSsn : containsRawSSN ([d1, d2, d3, '-', d4, d5, '-', d6, d7, d8, d9] ++ suffixChars) = true := by
    simp [containsRawSSN, startsWithDashedSSN, h1, h2, h3, h4, h5, h6, h7, h8, h9]
  have hFull := containsRawSSN_append_right prefixChars _ hSsn
  unfold phiGuardrail
  rw [hFull]
  rfl

/-- Theorem 3b: Any prompt containing an unmasked bare 9-digit SSN (`DDDDDDDDD`)
    anywhere inside it is likewise rejected fail-closed before model invocation. -/
theorem phi_guardrail_blocks_bare_9digit_ssn
    (prefixChars suffixChars : List Char)
    (d1 d2 d3 d4 d5 d6 d7 d8 d9 : Char)
    (h1 : isAsciiDigit d1 = true) (h2 : isAsciiDigit d2 = true) (h3 : isAsciiDigit d3 = true)
    (h4 : isAsciiDigit d4 = true) (h5 : isAsciiDigit d5 = true) (h6 : isAsciiDigit d6 = true)
    (h7 : isAsciiDigit d7 = true) (h8 : isAsciiDigit d8 = true) (h9 : isAsciiDigit d9 = true) :
    phiGuardrail (prefixChars ++ ([d1, d2, d3, d4, d5, d6, d7, d8, d9] ++ suffixChars))
      = .rejectPhi := by
  have hSsn : containsRawSSN ([d1, d2, d3, d4, d5, d6, d7, d8, d9] ++ suffixChars) = true := by
    simp [containsRawSSN, startsWithBareSSN, h1, h2, h3, h4, h5, h6, h7, h8, h9]
  have hFull := containsRawSSN_append_right prefixChars _ hSsn
  unfold phiGuardrail
  rw [hFull]
  rfl


-- ============================================================================
-- 4. Self-Shrinking Tier-2 -> Tier-1 Graduation Soundness
-- ============================================================================

structure TwoTierRouter (RpcId Input Output : Type) where
  isTier1Certified : RpcId → Bool
  tier1Impl        : RpcId → Input → Output
  tier2Shim        : RpcId → Input → Output

def routeRpc {RpcId Input Output : Type}
    (router : TwoTierRouter RpcId Input Output) (r : RpcId) (x : Input) : Output :=
  if router.isTier1Certified r then router.tier1Impl r x else router.tier2Shim r x

def graduateRpc {RpcId Input Output : Type} [DecidableEq RpcId]
    (router : TwoTierRouter RpcId Input Output) (target : RpcId) :
    TwoTierRouter RpcId Input Output :=
  { router with isTier1Certified := fun r => if r = target then true else router.isTier1Certified r }

def shimSurfaceArea {RpcId Input Output : Type}
    (router : TwoTierRouter RpcId Input Output) (catalog : List RpcId) : Nat :=
  (catalog.filter (fun r => !router.isTier1Certified r)).length

theorem filter_len_lt_of_pointwise {α : Type} (p q : α → Bool) (xs : List α)
    (hImp : ∀ x, q x = true → p x = true)
    (hStrict : ∃ x, x ∈ xs ∧ p x = true ∧ q x = false) :
    (xs.filter q).length < (xs.filter p).length := by
  induction xs with
  | nil =>
    rcases hStrict with ⟨_, hMem, _, _⟩
    cases hMem
  | cons a tl ih =>
    have hLe : ∀ (ys : List α), (∀ y, q y = true → p y = true) →
        (ys.filter q).length ≤ (ys.filter p).length := by
      intro ys hI
      induction ys with
      | nil => simp
      | cons b bs ih2 =>
        cases hqb : q b with
        | false =>
          cases hpb : p b <;> simp [List.filter, hqb, hpb]
          · exact ih2
          · exact Nat.le_succ_of_le ih2
        | true =>
          have hpb := hI b hqb
          simp [List.filter, hqb, hpb]
          exact ih2
    rcases hStrict with ⟨x, hMem, hpx, hqx⟩
    cases hMem with
    | head =>
      simp only [List.filter, hpx, hqx, List.length_cons]
      exact Nat.lt_succ_of_le (hLe tl hImp)
    | tail _ hTail =>
      have hSub := ih ⟨x, hTail, hpx, hqx⟩
      cases hqa : q a with
      | false =>
        cases hpa : p a <;> simp [List.filter, hqa, hpa]
        · exact hSub
        · exact Nat.lt_succ_of_lt hSub
      | true =>
        have hpa := hImp a hqa
        simp [List.filter, hqa, hpa]
        exact hSub

/-- Theorem 4: Graduating a `0-diff`-certified RPC from Tier 2 (`AkkaMumpsTailRuntime`)
    to Tier 1 (`IdiomaticAkka`) preserves exact input-output equivalence for every RPC
    and every input, while strictly decreasing the Tier-2 shim surface area. -/
theorem self_shrinking_graduation_sound
    {RpcId Input Output : Type} [DecidableEq RpcId]
    (router : TwoTierRouter RpcId Input Output)
    (target : RpcId)
    (catalog : List RpcId)
    (hZeroDiff : ∀ x : Input, router.tier1Impl target x = router.tier2Shim target x)
    (hInCatalog : target ∈ catalog)
    (hCurrentlyTier2 : router.isTier1Certified target = false) :
    (∀ (r : RpcId) (x : Input), routeRpc (graduateRpc router target) r x = routeRpc router r x) ∧
    (shimSurfaceArea (graduateRpc router target) catalog < shimSurfaceArea router catalog) := by
  constructor
  · intro r x
    by_cases hEq : r = target
    · subst hEq
      simp [routeRpc, graduateRpc, hCurrentlyTier2, hZeroDiff]
    · simp [routeRpc, graduateRpc, hEq]
  · unfold shimSurfaceArea
    apply filter_len_lt_of_pointwise
    · intro r hr
      by_cases hEq : r = target
      · subst hEq
        simp [graduateRpc] at hr
      · simpa [graduateRpc, hEq] using hr
    · refine ⟨target, hInCatalog, ?_, ?_⟩
      · simp [hCurrentlyTier2]
      · simp [graduateRpc]

end VistaAkkaSafety

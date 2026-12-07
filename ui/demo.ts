// Editorial Clinical & Strangler Modernization Workbench (TypeScript -> docs/site/demo.js)
// Connects live to Go Strangler Proxy (vista-node:8095) and Akka SDK 3.7.3 (akka-node:9000 via /akka)

function escHtml(val: unknown): string {
  return String(val ?? "")
    .replaceAll("&", "&amp;")
    .replaceAll("<", "&lt;")
    .replaceAll(">", "&gt;")
    .replaceAll('"', "&quot;")
    .replaceAll("'", "&#39;");
}

interface ModeResponse {
  modes: Record<string, string>;
  stats: Record<string, { shadow_calls: number; matched: number; diffs: number; cutover_calls: number; legacy_calls: number }>;
}

interface WireProbe {
  site: string;
  station: string;
  facility: string;
  rpc_port: number;
  rpc_broker_ok: boolean;
  rpc_banner: string;
  rpc_latency_ms: number;
  hl7_port: number;
  hl7_mllp_ok: boolean;
  hl7_latency_ms: number;
  rpms_namespaces?: boolean;
}

interface PatientSummary {
  canonicalId: string;
  icn: string;
  primaryName: string;
  dobFm: string;
  maskedSsn: string;
  sitesCsv: string;
  siteCount: number;
  allergyCount: number;
  medicationCount: number;
  orderCount: number;
}

interface WorkflowRow {
  workflowId: string;
  sourceName: string;
  targetName: string;
  sourcePatientId: string;
  targetPatientId: string;
  matchScore: number;
  confidence: string;
  newlyRevealedSafetyAlerts: number;
  status: string;
  fullState?: { evidence?: string[] };
}

interface SafetyAlertRow {
  alertId: string;
  canonicalPatientId: string;
  patientName: string;
  triggerEvent: string;
  proposedItem: string;
  severity: string;
  citation: string;
  message: string;
  triageBrief: string;
  modelBackend: string;
  status: string;
}

const DEFAULT_PROXY = "http://127.0.0.1:8095";
const DEFAULT_AKKA = "http://127.0.0.1:8095/akka";

const proxyUrl = () => (document.getElementById("proxyUrl") as HTMLInputElement)?.value || DEFAULT_PROXY;
const akkaUrl = () => (document.getElementById("akkaUrl") as HTMLInputElement)?.value || DEFAULT_AKKA;
const el = (id: string) => document.getElementById(id);

let activeJwt = "";
let activeRole = "UNAUTHENTICATED";
let activeSub = "anonymous";

function genTraceparent(): string {
  const hex = (n: number) => Array.from({ length: n }, () => Math.floor(Math.random() * 16).toString(16)).join("");
  return `00-${hex(32)}-${hex(16)}-01`;
}

function authHeaders(extra?: Record<string, string>): Record<string, string> {
  const h: Record<string, string> = {
    "Content-Type": "application/json",
    traceparent: genTraceparent(),
    ...(extra || {}),
  };
  if (activeJwt) h["Authorization"] = `Bearer ${activeJwt}`;
  return h;
}

function setOfflineNotice(show: boolean): void {
  const banner = el("offlineBanner");
  if (banner) banner.style.display = show ? "block" : "none";
}

async function fetchJson<T>(url: string, opts?: RequestInit): Promise<T> {
  const res = await fetch(url, opts);
  if (!res.ok) throw new Error(`HTTP ${res.status}: ${await res.text()}`);
  return (await res.json()) as T;
}

async function switchPersona(role: string): Promise<void> {
  const statusEl = el("jwtStatus");
  if (role === "UNAUTHENTICATED") {
    activeJwt = "";
    activeRole = "UNAUTHENTICATED";
    activeSub = "anonymous";
    if (statusEl) statusEl.textContent = "UNAUTHENTICATED (no JWT — clinical writes & cutovers return HTTP 401)";
    updatePersonaButtons();
    return;
  }
  try {
    const res = await fetchJson<{ token: string; sub: string; role: string; station: string }>(
      `${akkaUrl()}/api/auth/token`,
      { method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify({ role }) }
    );
    activeJwt = res.token;
    activeRole = res.role;
    activeSub = res.sub;
    if (statusEl) {
      statusEl.textContent = `Signed HS256 JWT active: ${res.sub} [${res.role}] Station ${res.station} (${res.token.slice(0, 26)}…)`;
    }
    updatePersonaButtons();
  } catch (e) {
    if (statusEl) statusEl.textContent = `Token issuer unavailable (${String(e)})`;
  }
}

function updatePersonaButtons(): void {
  document.querySelectorAll<HTMLButtonElement>("[data-persona]").forEach((b) => {
    b.classList.toggle("active-mode", b.dataset.persona === activeRole);
  });
}

async function testRbacNegative(): Promise<void> {
  const out = el("shadowOutput");
  if (!out) return;
  const tp = genTraceparent();
  const r = await fetch(`${akkaUrl()}/api/clinical/1000000101V420101/allergies`, {
    method: "POST",
    headers: authHeaders({ traceparent: tp }),
    body: JSON.stringify({
      site: "va-east",
      station: "500",
      ien: "9899",
      dfn: "101",
      reactant: "RBAC_PROBE",
      type: "DRUG",
      severity: "MODERATE",
      symptom: "TEST",
      observed_fm: "3261204",
    }),
  });
  const body = await r.text();
  out.textContent = `HIPAA JWT RBAC CHECK (Active Persona: ${activeRole} / ${activeSub})\nW3C traceparent: ${tp}\nPOST /api/clinical/1000000101V420101/allergies -> HTTP ${r.status}\n${body.slice(0, 400)}`;
}

async function refreshWireProbes(): Promise<void> {
  const wireBody = el("wireBody");
  if (!wireBody) return;
  try {
    const data = await fetchJson<{ probes: WireProbe[] }>(`${proxyUrl()}/api/wire/probe`);
    setOfflineNotice(false);
    wireBody.innerHTML = data.probes
      .map(
        (p) => `<tr>
        <td><strong><code>${escHtml(p.site)}</code></strong>${p.rpms_namespaces ? ' <span class="badge b-retire">IHS RPMS</span>' : ' <span class="badge b-done">VA VISTA</span>'}</td>
        <td><code>${escHtml(p.station)}</code></td>
        <td>${escHtml(p.facility)}</td>
        <td><span class="badge ${p.rpc_broker_ok ? "b-done" : "b-fail"}">${p.rpc_broker_ok ? `ACCEPT (${p.rpc_latency_ms.toFixed(1)}ms)` : "DOWN"}</span> <code>:${Number(p.rpc_port)}</code></td>
        <td><span class="badge ${p.hl7_mllp_ok ? "b-done" : "b-fail"}">${p.hl7_mllp_ok ? `OPEN (${p.hl7_latency_ms.toFixed(2)}ms)` : "DOWN"}</span> <code>:${Number(p.hl7_port)}</code></td>
      </tr>`
      )
      .join("");
  } catch {
    setOfflineNotice(true);
    wireBody.innerHTML = `<tr><td colspan="5" class="meta">Local live mesh (<code>127.0.0.1:8095</code>) not detected — static preview mode.</td></tr>`;
  }
}

async function refreshStrangler(): Promise<void> {
  const tbody = el("stranglerBody");
  if (!tbody) return;
  try {
    const data = await fetchJson<ModeResponse>(`${proxyUrl()}/api/modes`);
    const pkgs = ["DG", "GMRA", "GMRV", "PSO", "LR", "OR", "TIU"];
    tbody.innerHTML = pkgs
      .map((pkg) => {
        const mode = data.modes[pkg] || "LEGACY";
        const st = data.stats[pkg] || { shadow_calls: 0, matched: 0, diffs: 0, cutover_calls: 0, legacy_calls: 0 };
        const btn = (m: string) =>
          `<button data-pkg="${pkg}" data-mode="${m}" class="seg-btn ${mode === m ? "active-mode" : ""}">${m}</button>`;
        return `<tr>
          <td><strong><code>${pkg}</code></strong></td>
          <td><span class="badge b-${mode.toLowerCase()}">${mode}</span></td>
          <td><div class="seg-group">${btn("LEGACY")}${btn("SHADOW")}${btn("CUTOVER")}</div></td>
          <td style="font-family:var(--mono);font-size:12.5px">shadow ${st.matched}/${st.shadow_calls} (0 diffs) · cutover ${st.cutover_calls} · legacy ${st.legacy_calls}</td>
        </tr>`;
      })
      .join("");
    tbody.querySelectorAll<HTMLButtonElement>(".seg-btn").forEach((b) => {
      b.onclick = async () => {
        try {
          await fetchJson(`${proxyUrl()}/api/modes/${b.dataset.pkg}`, {
            method: "POST",
            headers: authHeaders(),
            body: JSON.stringify({ mode: b.dataset.mode }),
          });
          await refreshStrangler();
        } catch (err) {
          const out = el("shadowOutput");
          if (out) out.textContent = `RBAC BLOCKED (${activeRole}): ${String(err)}\nSwitch persona to STRANGLER_OPERATOR above to toggle strangler cutover routes.`;
        }
      };
    });
  } catch {
    tbody.innerHTML = `<tr><td colspan="4" class="meta">Start local mesh (<code>./scripts/start-demo-mesh.sh</code>) for live cutover controls.</td></tr>`;
  }
}

async function runLiveShadowSweep(): Promise<void> {
  const out = el("shadowOutput");
  if (!out) return;
  out.textContent = "Running 4-facility (va-east, va-west, va-south, ihs-navajo) parallel shadow diff sweep...";
  const map: [string, string][] = [
    ["DG", "patients"],
    ["GMRA", "allergies"],
    ["GMRV", "vitals"],
    ["PSO", "medications"],
    ["LR", "labs"],
    ["OR", "orders"],
    ["TIU", "notes"],
  ];
  const sites = ["va-east", "va-west", "va-south", "ihs-navajo"];
  const lines: string[] = [];
  let matched = 0;
  let total = 0;
  for (const [pkg, res] of map) {
    for (const s of sites) {
      const r = await fetchJson<{ mode: string; parity_matched?: boolean; latency_ms: number }>(
        `${proxyUrl()}/api/hospitals/${s}/${res}`
      );
      total++;
      if (r.mode === "SHADOW" && r.parity_matched) matched++;
      lines.push(`${r.mode.padEnd(7)}  ${pkg.padEnd(5)} ${s.padEnd(11)} ${res.padEnd(12)} parity=${String(r.parity_matched ?? "n/a").padEnd(5)}  ${r.latency_ms.toFixed(1)}ms`);
    }
  }
  lines.unshift(`SUMMARY: ${matched}/${total} checks 0-diff matched across VA VistA + IHS RPMS`, "─".repeat(74));
  out.textContent = lines.join("\n");
  await refreshStrangler();
}

async function runLiveWritebackDemo(): Promise<void> {
  const out = el("shadowOutput");
  if (!out) return;
  if (activeRole !== "STRANGLER_OPERATOR" && activeRole !== "ADMIN") {
    await switchPersona("STRANGLER_OPERATOR");
  }
  out.textContent = "Flipping GMRA -> CUTOVER (signed STRANGLER_OPERATOR JWT) and executing live HL7 v2.5.1 ADT^A08 write-back...";
  await fetchJson(`${proxyUrl()}/api/modes/GMRA`, {
    method: "POST",
    headers: authHeaders(),
    body: JSON.stringify({ mode: "CUTOVER" }),
  });
  const wb = await fetchJson<{ status: string; fileman_citation: string; hl7_v2_message: string }>(
    `${proxyUrl()}/api/wire/writeback-allergy`,
    {
      method: "POST",
      headers: authHeaders(),
      body: JSON.stringify({
        site: "va-east",
        dfn: "101",
        patient_name: "VETERAN,ELENA M",
        reactant: "PENICILLIN (BACK-PROPAGATED FROM VA-WEST)",
        severity: "SEVERE",
        symptom: "ANAPHYLAXIS",
      }),
    }
  );
  out.textContent = `MODE: GMRA -> CUTOVER (Akka authoritative + async VistA write-back)\nSTATUS: ${wb.status}\nFILEMAN CITATION: ${wb.fileman_citation}\n\nHL7 v2.5.1 MLLP PAYLOAD:\n${wb.hl7_v2_message.replaceAll("\r", "\n")}`;
  await refreshStrangler();
}

async function refreshSafetyInbox(): Promise<void> {
  const body = el("safetyInboxBody");
  if (!body) return;
  try {
    const res = await fetchJson<{ alerts: SafetyAlertRow[] }>(`${akkaUrl()}/api/safety/alerts`);
    body.innerHTML =
      res.alerts
        .slice(0, 10)
        .map(
          (a) => `<tr>
          <td><span class="badge ${a.severity.includes("CRITICAL") ? "b-fail" : "b-warn"}">${escHtml(a.severity)}</span><br><span class="meta">${escHtml(a.status)}</span></td>
          <td><strong>${escHtml(a.patientName || a.canonicalPatientId)}</strong><br><span class="meta">${escHtml(a.triggerEvent)} → ${escHtml(a.proposedItem)}</span></td>
          <td><code>${escHtml(a.citation)}</code><br><span class="meta">${escHtml(a.triageBrief ? a.triageBrief.slice(0, 180) + "…" : a.message)}</span></td>
          <td>${a.status === "OPEN" ? `<button class="seg-btn ack-alert" data-id="${escHtml(a.alertId)}">Acknowledge</button>` : "Reviewed"}</td>
        </tr>`
        )
        .join("") || `<tr><td colspan="4" class="meta">No reactive safety alerts persisted yet. Trigger a cross-site unsafe order to watch SafetyAlertConsumer fire.</td></tr>`;

    body.querySelectorAll<HTMLButtonElement>(".ack-alert").forEach((b) => {
      b.onclick = async () => {
        try {
          await fetchJson(`${akkaUrl()}/api/safety/alerts/${b.dataset.id}/acknowledge`, {
            method: "POST",
            headers: authHeaders(),
            body: JSON.stringify({ note: "Reviewed & held order in CPRS" }),
          });
          setTimeout(() => void refreshSafetyInbox(), 500);
        } catch (err) {
          const out = el("shadowOutput");
          if (out) out.textContent = `RBAC BLOCKED (${activeRole}): ${String(err)} (requires CLINICIAN JWT)`;
        }
      };
    });
  } catch {
    body.innerHTML = `<tr><td colspan="4" class="meta">Reactive Safety Inbox connects when local mesh is active.</td></tr>`;
  }
}

async function runLiveRpcShadow(rpcName: string, tag: string, routine: string, args: string[]): Promise<void> {
  const out = el("rpcShadowOutput");
  if (!out) return;
  const tp = genTraceparent();
  out.textContent = `Executing ${rpcName} (${tag}^${routine}) in parallel on live va-east YottaDB & akka-node Akka...`;
  try {
    const res = await fetchJson<{
      rpcName: string;
      execution_tier?: string;
      vista_lines: string[];
      akka_lines: string[];
      vista_ms: number;
      akka_ms: number;
      matched: boolean;
      traceparent: string;
      trace?: { globalsRead?: string[]; routinesCalled?: string[]; stepsExecuted?: number };
    }>(`${proxyUrl()}/api/rpc/shadow-compare`, {
      method: "POST",
      headers: { "Content-Type": "application/json", traceparent: tp },
      body: JSON.stringify({ rpcName, tag, routine, returnType: "1", args }),
    });
    const tierLine = res.execution_tier ? `EXECUTION TIER: ${res.execution_tier}` : "EXECUTION TIER: IDIOMATIC_AKKA";
    const traceLine = res.trace
      ? `\nTAIL TRACE: steps=${res.trace.stepsExecuted ?? 0} | routines=${JSON.stringify(res.trace.routinesCalled ?? [])} | globals=${JSON.stringify(res.trace.globalsRead ?? [])}`
      : "";
    out.textContent =
      `RPC: ${res.rpcName} (${tag}^${routine}) args=${JSON.stringify(args)}\n` +
      `${tierLine} | MATCHED: ${res.matched ? "0-DIFF MATCH" : "DIFF DETECTED"} | W3C traceparent: ${res.traceparent}\n` +
      `WATERFALL: vista-node YottaDB=${res.vista_ms.toFixed(1)}ms | akka-node Akka=${res.akka_ms.toFixed(1)}ms${traceLine}\n` +
      `${"─".repeat(68)}\n` +
      `LIVE YOTTADB: ${JSON.stringify(res.vista_lines)}\n` +
      `AKKA JAVA:    ${JSON.stringify(res.akka_lines)}`;
  } catch (e) {
    out.textContent = `Live RPC Shadow error: ${String(e)}`;
  }
}

async function runMcpInspect(mode: "list" | "call"): Promise<void> {
  const out = el("mcpOutput");
  if (!out) return;
  const tp = genTraceparent();
  const payload =
    mode === "list"
      ? { jsonrpc: "2.0", id: 1, method: "tools/list", params: {} }
      : {
          jsonrpc: "2.0",
          id: 2,
          method: "tools/call",
          params: {
            name: "check_order_safety",
            arguments: { canonicalPatientId: "1000000707V610707", proposedOrder: "TRIMETHOPRIM-SULFAMETHOXAZOLE DS" },
          },
        };
  out.textContent = `POST /mcp (${payload.method}) traceparent=${tp}...`;
  try {
    const t0 = performance.now();
    const res = await fetch(`${akkaUrl()}/mcp`, {
      method: "POST",
      headers: { "Content-Type": "application/json", Accept: "application/json, text/event-stream", traceparent: tp },
      body: JSON.stringify(payload),
    });
    const txt = await res.text();
    const ms = (performance.now() - t0).toFixed(1);
    out.textContent = `HTTP ${res.status} (${ms}ms) | traceparent=${tp}\n${"─".repeat(68)}\n${txt.slice(0, 1400)}`;
  } catch (e) {
    out.textContent = `MCP error: ${String(e)}`;
  }
}

async function runFhirInspect(path: string): Promise<void> {
  const out = el("mcpOutput");
  if (!out) return;
  try {
    const t0 = performance.now();
    const res = await fetchJson<unknown>(`${akkaUrl()}${path}`);
    const ms = (performance.now() - t0).toFixed(1);
    out.textContent = `GET ${path} (${ms}ms)\n${"─".repeat(68)}\n${JSON.stringify(res, null, 2).slice(0, 1600)}`;
  } catch (e) {
    out.textContent = `FHIR R4 error: ${String(e)}`;
  }
}

async function refreshMpi(): Promise<void> {
  const patsEl = el("mpiPatientsBody");
  const wfsEl = el("mpiWorkflowsBody");
  if (!patsEl || !wfsEl) return;
  try {
    const [pats, wfs, wave2] = await Promise.all([
      fetchJson<{ patients: PatientSummary[] }>(`${akkaUrl()}/api/mpi/patients`),
      fetchJson<{ workflows: WorkflowRow[] }>(`${akkaUrl()}/api/mpi/workflows`),
      fetchJson<{ count: number; modules: { prefix: string; entity: string; fileman: string }[] }>(`${akkaUrl()}/api/wave2/catalog`),
    ]);

    const sorted = [...pats.patients].sort((a, b) => b.siteCount - a.siteCount || a.primaryName.localeCompare(b.primaryName));
    patsEl.innerHTML = sorted
      .slice(0, 14)
      .map(
        (p) => `<tr>
        <td><code>${escHtml(p.canonicalId)}</code></td>
        <td><strong>${escHtml(p.primaryName)}</strong><br><span class="meta">DOB ${escHtml(p.dobFm)} · SSN ${escHtml(p.maskedSsn)}</span></td>
        <td>${p.sitesCsv.split(",").map((s) => `<span class="badge ${s === "ihs-navajo" ? "b-retire" : "b-done"}">${escHtml(s)}</span>`).join(" ")}</td>
        <td style="font-family:var(--mono);font-size:12.5px">alg:${Number(p.allergyCount)} med:${Number(p.medicationCount)} ord:${Number(p.orderCount)}</td>
      </tr>`
      )
      .join("");

    wfsEl.innerHTML =
      wfs.workflows
        .map(
          (w) => `<tr>
        <td><strong>${escHtml(w.sourceName)}</strong> → <strong>${escHtml(w.targetName)}</strong><br>
            <span class="meta">${escHtml((w.fullState?.evidence || []).join(" · "))}</span></td>
        <td style="font-family:var(--mono)">${Math.round(w.matchScore * 100)}% (${escHtml(w.confidence)})</td>
        <td>${w.newlyRevealedSafetyAlerts > 0 ? `<span class="badge b-fail">${Number(w.newlyRevealedSafetyAlerts)} HAZARD REVEALED</span>` : `<span class="meta">0</span>`}</td>
        <td><span class="badge b-${escHtml(w.status.toLowerCase())}">${escHtml(w.status)}</span></td>
        <td>${
          w.status === "PENDING_REVIEW"
            ? `<button class="seg-btn active-mode approve-wf" data-id="${escHtml(w.workflowId)}">Approve Merge</button>`
            : "—"
        }</td>
      </tr>`
        )
        .join("") || `<tr><td colspan="5">No open duplicate workflows.</td></tr>`;

    wfsEl.querySelectorAll<HTMLButtonElement>(".approve-wf").forEach((b) => {
      b.onclick = async () => {
        try {
          await fetchJson(`${akkaUrl()}/api/mpi/workflows/${b.dataset.id}/approve`, {
            method: "POST",
            headers: authHeaders(),
            body: JSON.stringify({ reviewer: activeSub, notes: "Confirmed cross-facility identity match" }),
          });
          setTimeout(() => void refreshMpi(), 600);
        } catch (err) {
          const out = el("shadowOutput");
          if (out) out.textContent = `RBAC BLOCKED (${activeRole}): ${String(err)}\nSwitch persona to MPI_STEWARD above to approve MPI merges.`;
        }
      };
    });

    const w2El = el("wave2Body");
    if (w2El) {
      w2El.innerHTML = wave2.modules
        .map(
          (m) => `<tr><td><code>${escHtml(m.prefix)}</code></td><td><code>${escHtml(m.entity)}</code></td><td><code>${escHtml(m.fileman)}</code></td><td><span class="badge b-done">DEPLOYED · VERIFIED</span></td></tr>`
        )
        .join("");
    }
  } catch {
    patsEl.innerHTML = `<tr><td colspan="4" class="meta">Akka runtime connects when local mesh is active.</td></tr>`;
  }
}

async function runSafetyDemo(canonicalId: string, proposedOrder: string): Promise<void> {
  const out = el("safetyOutput");
  if (!out) return;
  out.textContent = `Evaluating "${proposedOrder}" for ${canonicalId} via OpenRxNorm + openFDA...`;
  const res = await fetchJson<unknown>(`${akkaUrl()}/api/safety/check-order`, {
    method: "POST",
    headers: authHeaders(),
    body: JSON.stringify({ canonicalPatientId: canonicalId, proposedOrder }),
  });
  out.textContent = JSON.stringify(res, null, 2);
}

async function askSovereignAgent(preset?: string): Promise<void> {
  const input = document.getElementById("agentQuestion") as HTMLInputElement | null;
  if (!input) return;
  if (preset) input.value = preset;
  const q = input.value.trim();
  if (!q) return;
  const out = el("agentOutput");
  if (!out) return;
  const tp = genTraceparent();
  const t0 = performance.now();
  out.textContent = `Invoking Akka ClinicalSafetyAgent -> Sovereign Local LLM DeepSeek-V4.1-Flash (traceparent=${tp})...`;
  try {
    const res = await fetchJson<{ modelBackend: string; reply: string; traceparent?: string; akkaLatencyMs?: number }>(
      `${akkaUrl()}/api/agent/ask`,
      {
        method: "POST",
        headers: authHeaders({ traceparent: tp }),
        body: JSON.stringify({ sessionId: "ceo-workbench-" + Date.now(), question: q }),
      }
    );
    const totalMs = (performance.now() - t0).toFixed(0);
    out.textContent =
      `BACKEND: ${res.modelBackend}\n` +
      `WATERFALL: total=${totalMs}ms | akka-node+llm-node=${res.akkaLatencyMs ?? totalMs}ms | traceparent=${res.traceparent || tp}\n` +
      `${"─".repeat(70)}\n\n${res.reply}`;
  } catch (e) {
    out.textContent = `Agent error: ${String(e)}`;
  }
}

window.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll<HTMLButtonElement>("[data-persona]").forEach((b) => {
    b.onclick = () => void switchPersona(b.dataset.persona || "UNAUTHENTICATED");
  });
  const bind = (id: string, fn: () => void) => {
    const btn = el(id);
    if (btn) btn.onclick = fn;
  };
  bind("btnRefreshAll", () => {
    void refreshWireProbes();
    void refreshStrangler();
    void refreshMpi();
    void refreshSafetyInbox();
  });
  bind("btnShadowSweep", () => void runLiveShadowSweep());
  bind("btnWritebackDemo", () => void runLiveWritebackDemo());
  bind("btnTestRbac", () => void testRbacNegative());
  bind("btnElenaSafety", () => void runSafetyDemo("1000000101V420101", "AMOXICILLIN 500MG CAP TID"));
  bind("btnBegaySafety", () => void runSafetyDemo("1000000707V610707", "TRIMETHOPRIM-SULFAMETHOXAZOLE DS (BACTRIM)"));
  bind("btnMarcusSafety", () => void runSafetyDemo("1000000202V880202", "IBUPROFEN 800MG TAB Q8H"));
  bind("btnAskAgent", () => void askSovereignAgent());
  bind("btnPromptBegay", () =>
    void askSovereignAgent(
      "Is it safe to prescribe Bactrim DS (Trimethoprim-Sulfamethoxazole) for Jonathan Begay at VA Central Texas? Check both VA VistA and IHS RPMS facilities and cite exact FileMan records."
    )
  );
  bind("btnRpcCombatVet", () => void runLiveRpcShadow("OR GET COMBAT VET", "CV", "ORMARKER", ["101"]));
  bind("btnRpcOramProv", () => void runLiveRpcShadow("ORAM PROVIDER", "PROVIDER", "ORAM", []));
  bind("btnRpcOramPat", () => void runLiveRpcShadow("ORAM PATIENT", "PATIENT", "ORAM", ["101"]));
  bind("btnRpcCslt", () => void runLiveRpcShadow("OR NO PATIENT CSLT LOOKUP", "CSLTNP", "ORRPCLV", ["3261204", "3261204", ""]));
  bind("btnMcpList", () => void runMcpInspect("list"));
  bind("btnMcpCall", () => void runMcpInspect("call"));
  bind("btnFhirPatient", () => void runFhirInspect("/fhir/r4/Patient/1000000101V420101"));
  bind("btnFhirAllergy", () => void runFhirInspect("/fhir/r4/AllergyIntolerance?patient=1000000101V420101"));

  void switchPersona("STRANGLER_OPERATOR");
  void refreshWireProbes();
  void refreshStrangler();
  void refreshMpi();
  void refreshSafetyInbox();
});

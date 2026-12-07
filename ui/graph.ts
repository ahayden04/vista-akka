// High-DPI Interactive 469-Package VistA Dependency Graph Explorer (TypeScript -> docs/site/graph.js)
// Reads window.__VISTA_GRAPH__ (injected via graph_data.js so it works offline via file:// and over HTTP)

interface GraphNode {
  ien: number;
  prefix: string;
  name: string;
  tier: string;
  wave: number;
  status: string;
  files: number;
  rpcs: number;
  routines: number;
  slug: string;
  deps: number[];
  rev: number[];
  spec: string;
}

interface GraphPayload {
  nodes: GraphNode[];
}

declare global {
  interface Window {
    __VISTA_GRAPH__?: GraphPayload;
  }
}

interface LayoutNode extends GraphNode {
  x: number;
  y: number;
  r: number;
}

const TIER_COLORS: Record<string, string> = {
  tier1_clinical_spine: "#b45309",
  factory_wave: "#1d4ed8",
  retire: "#0f766e",
  stub_retired: "#9ca3af",
};

function initGraph(): void {
  const payload = window.__VISTA_GRAPH__;
  const canvas = document.getElementById("depGraphCanvas") as HTMLCanvasElement | null;
  const infoEl = document.getElementById("graphInspector");
  if (!payload || !canvas || !infoEl) return;

  const ctx = canvas.getContext("2d")!;
  let activeTier = "ALL";
  let hovered: LayoutNode | null = null;
  let selected: LayoutNode | null = null;
  let laidOut: LayoutNode[] = [];

  const byIen = new Map<number, LayoutNode>();

  function layout(): void {
    const rect = canvas!.getBoundingClientRect();
    const w = Math.max(760, rect.width || 1100);
    const h = 440;
    const dpr = window.devicePixelRatio || 1;
    canvas!.width = Math.round(w * dpr);
    canvas!.height = Math.round(h * dpr);
    canvas!.style.height = `${h}px`;
    ctx.setTransform(dpr, 0, 0, dpr, 0, 0);

    const visible = payload!.nodes.filter((n) => activeTier === "ALL" || n.tier === activeTier);
    const spineNodes = visible.filter((n) => n.tier === "tier1_clinical_spine");
    const nonSpineVisible = visible.filter((n) => n.tier !== "tier1_clinical_spine");
    const waves = new Map<number, GraphNode[]>();
    for (const n of nonSpineVisible) {
      const list = waves.get(n.wave) || [];
      list.push(n);
      waves.set(n.wave, list);
    }
    const sortedWaves = Array.from(waves.keys()).sort((a, b) => a - b);
    const padX = 56;
    const padY = 42;
    const usableW = w - padX * 2;
    const usableH = h - padY * 2;

    laidOut = [];
    byIen.clear();

    let wave2X = w * 0.45;
    sortedWaves.forEach((wave, wi) => {
      const group = waves.get(wave)!;
      const baseX = sortedWaves.length === 1 ? w / 2 : padX + (wi / (sortedWaves.length - 1)) * usableW;
      if (wave === 2) wave2X = baseX;
      // Arrange dense waves cleanly in subtle multi-column jitter bands so nodes never overlap into mud
      const cols = Math.min(4, Math.max(1, Math.ceil(group.length / 42)));
      group.forEach((n, idx) => {
        const col = idx % cols;
        const row = Math.floor(idx / cols);
        const rowsInCol = Math.ceil(group.length / cols);
        const colOffset = cols === 1 ? 0 : (col - (cols - 1) / 2) * 20;
        const y = rowsInCol <= 1 ? h / 2 : padY + (row / (rowsInCol - 1)) * usableH;
        const weight = n.files * 1.5 + n.rpcs * 0.25 + n.routines * 0.015;
        const r = Math.min(6.0, Math.max(2.6, 2.3 + Math.log1p(weight) * 0.65));
        const ln: LayoutNode = { ...n, x: baseX + colOffset, y, r };
        laidOut.push(ln);
        byIen.set(n.ien, ln);
      });
    });

    // Dedicated evenly-spaced vertical column for the 11 amber Clinical Spine packages (zero colliding labels)
    if (spineNodes.length > 0) {
      const sortedSpine = [...spineNodes].sort((a, b) => (b.rpcs + b.files * 5) - (a.rpcs + a.files * 5));
      const spineX = sortedWaves.length === 0 ? w / 2 - 20 : Math.max(padX + 70, wave2X - 92);
      const spinePadY = 46;
      const spineUsableH = h - spinePadY * 2;
      sortedSpine.forEach((n, idx) => {
        const y = sortedSpine.length === 1 ? h / 2 : spinePadY + (idx / (sortedSpine.length - 1)) * spineUsableH;
        const ln: LayoutNode = { ...n, x: spineX, y, r: 6.5 };
        laidOut.push(ln);
        byIen.set(n.ien, ln);
      });
    }

    draw(w, h, sortedWaves);
  }

  function draw(w: number, h: number, sortedWaves?: number[]): void {
    ctx.clearRect(0, 0, w, h);
    ctx.fillStyle = "#ffffff";
    ctx.fillRect(0, 0, w, h);

    // Subtle wave columns & labels
    const wavesSet = sortedWaves || Array.from(new Set(laidOut.filter((n) => n.tier !== "tier1_clinical_spine").map((n) => n.wave))).sort((a, b) => a - b);
    const padX = 56;
    const usableW = w - padX * 2;
    ctx.font = '500 11px "IBM Plex Mono", ui-monospace, monospace';
    ctx.textAlign = "center";
    wavesSet.forEach((wave, wi) => {
      const x = wavesSet.length === 1 ? w / 2 : padX + (wi / (wavesSet.length - 1)) * usableW;
      ctx.strokeStyle = "#f4f4f5";
      ctx.lineWidth = 1;
      ctx.beginPath();
      ctx.moveTo(x, 26);
      ctx.lineTo(x, h - 18);
      ctx.stroke();
      ctx.fillStyle = "#71717a";
      ctx.fillText(wave === 0 ? "W0 PLATFORM" : `WAVE ${wave}`, x, 17);
    });
    const firstSpine = laidOut.find((n) => n.tier === "tier1_clinical_spine");
    if (firstSpine) {
      ctx.strokeStyle = "rgba(180, 83, 9, 0.14)";
      ctx.lineWidth = 1;
      ctx.beginPath();
      ctx.moveTo(firstSpine.x, 26);
      ctx.lineTo(firstSpine.x, h - 18);
      ctx.stroke();
      ctx.fillStyle = "#b45309";
      ctx.font = '600 10.5px "IBM Plex Mono", ui-monospace, monospace';
      ctx.fillText("SPINE (11)", firstSpine.x, 17);
    }

    const focus = hovered || selected;

    // Background faint edges (sample when unfocused so canvas stays crisp)
    if (!focus) {
      ctx.strokeStyle = "rgba(24, 24, 27, 0.045)";
      ctx.lineWidth = 0.7;
      for (const n of laidOut) {
        if (n.tier === "stub_retired") continue;
        for (let i = 0; i < Math.min(n.deps.length, 4); i++) {
          const tgt = byIen.get(n.deps[i]);
          if (!tgt) continue;
          ctx.beginPath();
          ctx.moveTo(n.x, n.y);
          ctx.lineTo(tgt.x, tgt.y);
          ctx.stroke();
        }
      }
    } else {
      // Draw highlighted outgoing (depends on -> cobalt) and incoming (depended on by -> amber)
      for (const depIen of focus.deps) {
        const tgt = byIen.get(depIen);
        if (!tgt) continue;
        ctx.strokeStyle = "rgba(29, 78, 216, 0.65)";
        ctx.lineWidth = 1.3;
        ctx.beginPath();
        ctx.moveTo(focus.x, focus.y);
        ctx.lineTo(tgt.x, tgt.y);
        ctx.stroke();
      }
      for (const revIen of focus.rev) {
        const src = byIen.get(revIen);
        if (!src) continue;
        ctx.strokeStyle = "rgba(180, 83, 9, 0.55)";
        ctx.lineWidth = 1.1;
        ctx.beginPath();
        ctx.moveTo(src.x, src.y);
        ctx.lineTo(focus.x, focus.y);
        ctx.stroke();
      }
    }

    const neighborSet = new Set<number>();
    if (focus) {
      neighborSet.add(focus.ien);
      focus.deps.forEach((d) => neighborSet.add(d));
      focus.rev.forEach((d) => neighborSet.add(d));
    }

    // Draw nodes
    for (const n of laidOut) {
      const dimmed = focus && !neighborSet.has(n.ien);
      ctx.globalAlpha = dimmed ? 0.14 : 0.92;
      ctx.fillStyle = TIER_COLORS[n.tier] || "#52525b";
      ctx.beginPath();
      ctx.arc(n.x, n.y, focus && focus.ien === n.ien ? n.r + 2.5 : n.r, 0, Math.PI * 2);
      ctx.fill();
      if (n.tier === "tier1_clinical_spine" || (focus && focus.ien === n.ien)) {
        ctx.strokeStyle = "#18181b";
        ctx.lineWidth = 1.2;
        ctx.stroke();
      }
    }
    ctx.globalAlpha = 1;

    // Labels for Tier 1 Clinical Spine & focused node
    ctx.font = '600 11px "IBM Plex Mono", ui-monospace, monospace';
    ctx.textAlign = "left";
    for (const n of laidOut) {
      if (n.tier === "tier1_clinical_spine" || (focus && focus.ien === n.ien)) {
        ctx.fillStyle = "#18181b";
        ctx.fillText(n.prefix || `#${n.ien}`, n.x + n.r + 4, n.y + 3.5);
      }
    }
  }

  function escHtml(val: unknown): string {
    return String(val ?? "")
      .replaceAll("&", "&amp;")
      .replaceAll("<", "&lt;")
      .replaceAll(">", "&gt;")
      .replaceAll('"', "&quot;")
      .replaceAll("'", "&#39;");
  }

  function updateInspector(n: LayoutNode | null): void {
    if (!n) {
      infoEl!.innerHTML = `<span style="color:#71717a">Hover any of the 469 VistA packages to inspect FileMan + MUMPS dependency edges (blue = depends on, amber = depended on by). Click a node to open its dossier.</span>`;
      return;
    }
    infoEl!.innerHTML = `
      <div style="display:flex;justify-content:space-between;align-items:baseline;flex-wrap:wrap;gap:8px">
        <div>
          <strong style="font-family:var(--mono);font-size:14px">${escHtml(n.prefix || "IEN " + n.ien)}</strong>
          <span style="margin:0 6px;color:#a1a1aa">—</span>
          <strong>${escHtml(n.name)}</strong>
          <span class="badge b-${escHtml(n.tier)}" style="margin-left:8px">${escHtml(n.tier)}</span>
          <span class="badge b-${escHtml(n.status)}" style="margin-left:4px">${escHtml(n.status)}</span>
        </div>
        <a href="packages/${encodeURIComponent(n.slug)}.html" style="font-weight:600">Open full dossier →</a>
      </div>
      <div style="margin-top:6px;font-size:13px;color:#52525b">
        Wave ${Number(n.wave)} · ${Number(n.files)} FileMan files · ${Number(n.rpcs)} RPCs · ${Number(n.routines)} MUMPS routines · ${n.deps.length} upstream deps · ${n.rev.length} downstream dependents
      </div>
      <div style="margin-top:4px;font-size:13px;color:#18181b">${escHtml(n.spec || "")}</div>
    `;
  }

  function findNodeAt(mx: number, my: number): LayoutNode | null {
    let best: LayoutNode | null = null;
    let bestDist = 11;
    for (const n of laidOut) {
      const d = Math.hypot(n.x - mx, n.y - my);
      if (d < bestDist) {
        bestDist = d;
        best = n;
      }
    }
    return best;
  }

  canvas.addEventListener("mousemove", (e) => {
    const rect = canvas.getBoundingClientRect();
    const hit = findNodeAt(e.clientX - rect.left, e.clientY - rect.top);
    if (hit !== hovered) {
      hovered = hit;
      canvas.style.cursor = hit ? "pointer" : "default";
      updateInspector(hovered || selected);
      draw(rect.width, 440);
    }
  });

  canvas.addEventListener("click", (e) => {
    const rect = canvas.getBoundingClientRect();
    const hit = findNodeAt(e.clientX - rect.left, e.clientY - rect.top);
    if (hit) {
      if (selected && selected.ien === hit.ien) {
        window.location.href = `packages/${hit.slug}.html`;
      } else {
        selected = hit;
        updateInspector(hit);
        draw(rect.width, 440);
      }
    } else {
      selected = null;
      updateInspector(null);
      draw(rect.width, 440);
    }
  });

  document.querySelectorAll<HTMLButtonElement>("[data-tier-filter]").forEach((btn) => {
    btn.addEventListener("click", () => {
      activeTier = btn.dataset.tierFilter || "ALL";
      document.querySelectorAll("[data-tier-filter]").forEach((b) => b.classList.remove("active-mode"));
      btn.classList.add("active-mode");
      selected = null;
      hovered = null;
      layout();
      updateInspector(null);
    });
  });

  window.addEventListener("resize", () => layout());
  layout();
  updateInspector(null);
}

window.addEventListener("DOMContentLoaded", initGraph);

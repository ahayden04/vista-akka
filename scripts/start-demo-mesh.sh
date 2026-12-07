#!/usr/bin/env bash
# Starts the encrypted zero-firewall SSH mesh connecting Control Node <-> llm-node <-> akka-node <-> vista-node.
# Preserves host network isolation via loopback-only SSH tunnels (zero firewall changes).
set -euo pipefail

echo "[mesh] Establishing encrypted SSH tunnels..."
start_tunnel() {
  local pattern="$1"
  shift
  if pgrep -f "$pattern" >/dev/null 2>&1; then
    echo "  [ok] already active: $pattern"
  else
    ssh -fN -o ExitOnForwardFailure=yes -o ServerAliveInterval=30 "$@"
    echo "  [up] started: $pattern"
  fi
}

# 1. llm-node:30000 (DeepSeek-V4.1-Flash GPU 1) -> Mac :30000 -> akka-node :30000
start_tunnel "30000:127.0.0.1:30000 llm-node" -L 30000:127.0.0.1:30000 llm-node
start_tunnel "127.0.0.1:30000:127.0.0.1:30000 akka-node" -R 127.0.0.1:30000:127.0.0.1:30000 akka-node

# 2. akka-node:9000 (Akka SDK 3.7.3) -> Mac :9000
start_tunnel "9000:127.0.0.1:9000 akka-node" -L 9000:127.0.0.1:9000 akka-node

# 3. vista-node:8095 (Go Strangler Proxy) + vista-node:9435 (Binary [XWB] TCP Proxy) -> Mac :8095/:9435, and akka-node:9000 -> vista-node:9000
start_tunnel "8095:127.0.0.1:8095.*vista-node" \
  -L 8095:127.0.0.1:8095 \
  -L 9435:127.0.0.1:9435 \
  -R 127.0.0.1:9000:127.0.0.1:9000 \
  vista-node

echo "[mesh] Verifying live endpoints..."
curl -sf http://127.0.0.1:8095/health >/dev/null && echo "  [ok] vista-node Strangler Proxy :8095"
curl -sf http://127.0.0.1:9000/api/health >/dev/null && echo "  [ok] akka-node Akka SDK 3.7.3 :9000"
curl -sf http://127.0.0.1:30000/v1/models >/dev/null && echo "  [ok] llm-node DeepSeek-V4.1-Flash :30000"
echo "[mesh] Live portal ready at http://127.0.0.1:8095/docs/pitch.html"

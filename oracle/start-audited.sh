#!/usr/bin/env bash
# Audited VistA startup entrypoint (NO sshd, NO ydbgui, strict listener set)
set -euo pipefail

trap "/etc/init.d/vehuvista stop; exit 0" SIGTERM SIGINT

STATION_NUMBER="${VISTA_STATION_NUMBER:-500}"
SITE_NAME="${VISTA_SITE_NAME:-VA EAST MEDICAL CENTER}"
SITE_ID="${VISTA_SITE_ID:-va-east}"
SEED_FILE="/opt/vista-akka/seeds/${SITE_ID}.tsv"
INIT_MARKER="/home/vehu/log/.audited_seeded_${SITE_ID}"

echo "[vista-akka] Booting audited VistA instance: id=${SITE_ID} station=${STATION_NUMBER} name=${SITE_NAME}"

# Ensure clean DB journals & temp region before seeding
su - vehu -c "source /home/vehu/etc/env && mupip rundown -region '*' >/dev/null 2>&1 || true"
rm -f /home/vehu/g/temp.dat
su - vehu -c "source /home/vehu/etc/env && mupip create -region=TEMP >/dev/null 2>&1 || true"

if [ ! -f "$INIT_MARKER" ]; then
  echo "[vista-akka] First boot: purging pre-baked VEHU patients, stamping site identity, and seeding deterministic synthetic cohort..."
  su - vehu -c "source /home/vehu/etc/env && yottadb -run PURGE^ZVISTASEED"
  su - vehu -c "source /home/vehu/etc/env && yottadb -run %XCMD 'D SETSITE^ZVISTASEED(\"${STATION_NUMBER}\",\"${SITE_NAME}\")'"
  if [ -f "$SEED_FILE" ]; then
    su - vehu -c "source /home/vehu/etc/env && yottadb -run %XCMD 'D SEEDFILE^ZVISTASEED(\"${SEED_FILE}\")'"
  fi
  date -u +"%Y-%m-%dT%H:%M:%SZ" > "$INIT_MARKER"
  echo "[vista-akka] Deterministic initialization complete."
fi

echo "[vista-akka] Starting audited TCP listeners (RPC Broker :9430, HL7 :5001, VistALink :8001) — sshd DISABLED"
for svc in /home/vehu/etc/socat.d/*; do
  [ -x "$svc" ] || continue
  "$svc" &
done

echo "[vista-akka] Starting TaskMan & M Web Server (:9080)"
su - vehu -c "source /home/vehu/etc/env && cd /home/vehu/tmp && mumps -run START^ZTMB"
if [ -f /home/vehu/r/_webreq.m ] || [ -f /home/vehu/p/_webreq.m ]; then
  su - vehu -c "source /home/vehu/etc/env && cd /home/vehu/tmp && mumps -r %XCMD 'do job^%webreq(9080)'"
fi

echo "[vista-akka] Instance ${SITE_ID} (station ${STATION_NUMBER}) READY."
rm -f /tmp/vista.fifo
mkfifo /tmp/vista.fifo
exec 3<>/tmp/vista.fifo
read -r <&3 || true

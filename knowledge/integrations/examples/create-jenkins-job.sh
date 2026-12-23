#!/bin/sh
# Example only — read before adapting. Creates a real Jenkins job.
# Requires: JENKINS_URL JENKINS_USER JENKINS_TOKEN JOB_NAME JOB_CONFIG_XML
set -eu
[ "${1:-}" = "--allow-write" ] || { echo "usage: $0 --allow-write  # creates a real job" >&2; exit 64; }
: "${JENKINS_URL:?}" "${JENKINS_USER:?}" "${JENKINS_TOKEN:?}" "${JOB_NAME:?}" "${JOB_CONFIG_XML:?}"
[ -f "$JOB_CONFIG_XML" ] || { echo "missing XML: $JOB_CONFIG_XML" >&2; exit 69; }
encoded=$(python3 -c 'import sys,urllib.parse; print(urllib.parse.quote(sys.argv[1], safe=""))' "$JOB_NAME")
printf 'user = "%s:%s"\n' "$JENKINS_USER" "$JENKINS_TOKEN" |
  curl -fsS -K - -X POST -H 'Content-Type: application/xml' --data-binary "@$JOB_CONFIG_XML" \
    "${JENKINS_URL%/}/createItem?name=$encoded" -o /dev/null -w 'HTTP %{http_code}\n'

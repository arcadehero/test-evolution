#!/bin/sh
# Example only — queues a real build. JOB_PARAMS may be 'a=1&b=2' or empty.
set -eu
[ "${1:-}" = "--allow-write" ] || { echo "usage: $0 --allow-write  # queues a real build" >&2; exit 64; }
: "${JENKINS_URL:?}" "${JENKINS_USER:?}" "${JENKINS_TOKEN:?}" "${JENKINS_JOB:?}"
path=$(printf '%s' "$JENKINS_JOB" | awk -F/ '{for(i=1;i<=NF;i++) printf "/job/%s", $i}')
action=build; [ -z "${JOB_PARAMS:-}" ] || action=buildWithParameters
printf 'user = "%s:%s"\n' "$JENKINS_USER" "$JENKINS_TOKEN" |
  curl -fsS -K - -X POST ${JOB_PARAMS:+--data-urlencode "$JOB_PARAMS"} \
    "${JENKINS_URL%/}$path/$action" -o /dev/null -w '%{redirect_url}\n'

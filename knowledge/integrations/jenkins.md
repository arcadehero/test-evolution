# Jenkins integration slice

Verified against Jenkins 2.581 on qa.guru, 2026-09-10. This is a stable
boundary slice, not a complete Jenkins API specification.

## Authentication
- Browser SSO is for people. Machine access uses `user:api-token` Basic auth.
- Create/revoke a personal token at `<jenkins>/me/configure` (section **API Token**).
- API-token Basic auth does not need a Jenkins crumb for the endpoints below.
- Send credentials through a stdin curl config; never embed them in a URL or argv.

## Verify probe
```bash
printf 'user = "%s:%s"\n' "$JENKINS_USER" "$JENKINS_TOKEN" |
  curl -fsS -K - "$JENKINS_URL/api/json?tree=nodeName,mode"
```
HTTP 200 with JSON proves authentication and read access. It does not prove
permission to create, configure or trigger jobs.

## Stable endpoints used here
| Action | Method/path | Notes |
|---|---|---|
| inspect server | `GET /api/json?tree=nodeName,mode` | smallest read probe |
| inspect job | `GET /job/<name>/api/json?tree=name,url,color` | nested folders repeat `/job/<part>` |
| create job | `POST /createItem?name=<url-encoded>` | XML body, `Content-Type: application/xml` |
| trigger | `POST /job/<name>/build` or `buildWithParameters` | returns queue `Location`; no build number yet |
| build status | `GET /job/<name>/lastBuild/api/json?tree=number,result,building` | read-only poll after queue materializes |
| console | `GET /job/<name>/<build>/consoleText` | may be large; treat as evidence, not chat paste |

## UI paths
- personal API token: `<jenkins>/me/configure`
- job page: `<jenkins>/job/<folder>/job/<name>/`
- queue item: follow the `Location` header returned by a trigger

## Operational rules
- Read before write. Triggering or creating a job changes CI state and needs explicit approval.
- Job names in REST paths are URL-encoded segment by segment; spaces become `%20`, not `+` in path segments.
- Do not install plugins, change job XML or broaden permissions as a diagnostic shortcut.


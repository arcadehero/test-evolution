# Integration knowledge index

These notes are narrow stable slices, not complete API specifications.
Open only the service needed by the task, then follow the verified probe and
the least-privilege write gate. Each slice carries the version/date it was
checked against; re-verify before treating it as current operational truth.
Only the services selected for this project are emitted here.

| Slice | Scope | Verification stamp |
|---|---|---|
| [jenkins.md](jenkins.md) | auth, verify probe, UI paths, job create/trigger | Jenkins 2.581, 2026-09-10 |
| [examples/create-jenkins-job.sh](examples/create-jenkins-job.sh) | create one XML job explicitly | Jenkins 2.581, 2026-09-10 |
| [examples/trigger-jenkins-build.sh](examples/trigger-jenkins-build.sh) | trigger one existing job explicitly | Jenkins 2.581, 2026-09-10 |

Project-local runbooks such as `ci-jenkins.md` describe this generated
repository's exact tool wrapper. The library slice explains the service
boundary behind it. Read the runbook first for routine status/log work.
In a non-broker contour these slices are the manual credential guide:
each names the UI path where the user creates the token.


# Self-service provisioning playbooks

These playbooks create YOUR OWN resources (a CI job, a project repository)
in contour services using your personal credential. They do not mint tokens,
do not touch other people's resources and never weaken a permission refusal.

Whether your token may create anything is the contour's role model, not the
playbook's decision: a `403` is the contour saying no — stop and ask the
operator instead of working around it. School contours often pre-assign
jobs and repositories; provisioning is for contours that delegate it.

Write paths here are reviewed but NOT live-verified on shared infrastructure
(verification would create real resources); read-only auth probes are verified.

| Playbook | Creates | Verification stamp |
|---|---|---|
| [jenkins-job.md](jenkins-job.md) | create your own pipeline job | write paths not live-verified, 2026-12-07 |

No playbook exists for Allure TestOps projects or selenoid capacity: project
creation in TestOps is an administrator operation and farm capacity is contour
infrastructure — both go through the contour operator.


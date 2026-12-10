# Phase 8 — GitOps and advanced deployment

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-8--gitops-and-deployment) for reconciliation, promotion, drift, progressive delivery and secrets.

GitOps uses version-controlled desired state and an in-cluster or external controller to reconcile deployed state. Pull-based reconciliation can reduce inbound deployment credentials, but the controller's permissions and repository trust are critical. Drift detection identifies divergence; automatic correction can be disruptive if desired state is wrong.

Argo CD models Applications and ApplicationSets, observes health and sync status, and supports manual/automated sync policies. Flux provides a composable controller toolkit. Keep application source and environment configuration separated where access/promotion needs differ. Restrict which repositories and namespaces controllers may manage. Handle secrets with an approved encrypted or external secret workflow; never commit plaintext credentials.

Deployment strategies include rolling, recreate, blue-green and canary. Progressive delivery shifts traffic gradually using health/error signals. Feature flags separate code release from user exposure. Database changes need expand/contract or other compatibility planning because application rollback cannot always reverse data migration.

## Practical assessment

On a local cluster, reconcile an application from Git, introduce drift, observe detection/repair, and revert a bad desired-state change. Document how promotion, secret rotation and emergency stop work.

## References

Argo CD: <https://argo-cd.readthedocs.io/> · Flux: <https://fluxcd.io/flux/> · Argo Rollouts: <https://argo-rollouts.readthedocs.io/>

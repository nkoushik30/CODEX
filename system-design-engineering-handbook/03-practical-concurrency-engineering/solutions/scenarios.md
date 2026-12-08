# Practical concurrency engineering scenario responses

## PCE-01
Three attempts at each of three layers can yield up to 27 downstream attempts. Design one retry owner or propagate a shared budget/deadline; cap, jitter and avoid retrying unsafe calls.

## PCE-02
Success beyond caller deadline is failure from caller view. Bound queue by deadline/size, reject/load-shed early, provide async operation ID only for durable accepted work, monitor age.

## PCE-03
Hedge only safe idempotent reads, after a measured threshold, with strict hedge budget and spare capacity. Cancel losers and disable under saturation; compare tail against added load.

## PCE-04
Name service/team owner, page on age, classify/replay safely, repair source data, document audit and reconciliation, set retention and SLA. Track unresolved business effect, not only broker depth.

## PCE-05
Retention must exceed maximum client retry, queue redelivery and manual replay horizon or use durable business uniqueness. Delayed duplicate should reconcile to recorded operation, not execute again.

# Chaos Engineering scenario solutions

## Scenario 1

Stop at guardrail, restore cache and add request coalescing/admission/capacity then retest scoped.

## Scenario 2

Use independent out-of-band kill switch and redesign experiment limits before retry.

## Scenario 3

Treat freshness/security as hard SLI; improve invalidation/fail-closed behavior and add assertion.

## Scenario 4

Define hypothesis, baseline, measurable steady state and abort criteria before experiment.

## Scenario 5

Trigger stop, restore, communicate, preserve evidence, review scope/guardrails and pause similar tests.

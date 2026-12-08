# Java abstraction and interfaces scenario solutions

Compare with the [scenario briefs](../scenarios.md).

## PAY-01

Use PaymentGateway as the consumer type and compose the validation wrapper with each deterministic implementation. Assert same reference preservation and explicit accepted/declined outcomes. No live charging.

## PAY-02

Return a deliberately mismatched Declined value and assert the validation wrapper throws. Record a safe internal error category without exposing raw provider payloads.

## PAY-03

Use explicit decline for business policy outcomes. Propagate or map timeouts to a distinct retryable service failure. Add tests for both and ensure retry identity is separately designed.

## PAY-04

Update all switches and serializers under an explicit version plan. Compile consumer fixtures and add a dispute-specific test before rollout. Preserve old result interpretation through migration.

## PAY-05

Keep SDK types behind the adapter implementing a focused application interface. Describe session lifecycle and errors. Inject a fake in tests and verify no caller constructs SDK classes.

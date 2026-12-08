# Java concurrency scenarios

## JCONC-01 · Database saturation
Virtual threads increase request fan-out and exhaust DB connections. Enforce dependency admission and deadline behavior.

## JCONC-02 · Permit leak on exception
A downstream call throws before permit release and service throughput decays. Diagnose and fix lifecycle.

## JCONC-03 · Future starvation
Tasks submit dependent work to the same small executor and block waiting, deadlocking progress. Redesign composition.

## JCONC-04 · Cancellation after remote commit
Client cancels a future but the remote side effect still occurs. Define semantics and reconciliation.

## JCONC-05 · Shutdown loses requests
Process exits while queued work remains. Define durable acceptance and graceful drain boundary.

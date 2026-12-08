# Practical concurrency engineering scenarios

## PCE-01 · Retry multiplication
Gateway, service and SDK each retry three times during an outage. Calculate amplification and redesign shared budgets.

## PCE-02 · Queue hides overload
Requests succeed eventually but exceed client deadline while backlog grows. Choose queue/admission policy.

## PCE-03 · Hedging worsens outage
Tail latency hedging sends extra requests to an already saturated dependency. Define safe hedge conditions.

## PCE-04 · DLQ abandoned
Poison messages accumulate for weeks and business state diverges. Assign repair and reconciliation lifecycle.

## PCE-05 · Idempotency records expire early
A delayed retry arrives after dedupe retention expires and repeats a transfer. Set retention and recovery policy.

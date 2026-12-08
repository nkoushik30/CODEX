# Load Balancing scenario solutions

## Scenario 1

Use request-level latency/outlier signals with caution, bounded ejection and recover ramp; retain health checks.
## Scenario 2

Restrict retries to safe/transient calls, use budget/backoff/jitter and load shed.
## Scenario 3

Strip untrusted inbound header and set forwarding metadata only at trusted edge.
## Scenario 4

Drain connection/request and wait bounded grace before termination.
## Scenario 5

Use recoverable shared session or explicit user reauthentication; avoid hidden state dependency.

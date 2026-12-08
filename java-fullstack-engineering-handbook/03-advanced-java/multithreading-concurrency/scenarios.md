# Java concurrency scenarios

## CONC-01 · Lost account updates
Concurrent transfers lose balance updates. Define atomicity across debit/credit, locking order and transaction invariant.

## CONC-02 · Stale configuration
A worker continues seeing an old configuration after reload. Identify publication and visibility requirements.

## CONC-03 · Executor overload
Request latency rises while a fixed pool's unbounded queue grows. Bound admission and preserve caller deadlines.

## CONC-04 · Shutdown hangs
Application shutdown waits forever on a task blocked in I/O. Design interruption, deadline, cleanup and shutdown policy.

## CONC-05 · Virtual thread migration
A team moves all code to virtual threads and overwhelms a downstream database. Separate thread cost from resource capacity and cap concurrency.

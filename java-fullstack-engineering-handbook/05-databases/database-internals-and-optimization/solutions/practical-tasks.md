# Database internals practical answers

1. Root/internal pages guide key range to leaf entry, then row/page lookup as needed.
2. Selective predicate often favors index; broad match can favor sequential scan.
3. Estimates are planner prediction; actual rows/time/buffers require analyzed execution.
4. Log change records before data page writes so recovery can replay committed changes under configured durability.
5. Old snapshots retain row versions and delay cleanup/vacuum, increasing storage/work.
6. Transactions acquire A/B and B/A; let engine abort victim, retry whole idempotent transaction with bounded backoff.
7. Avoid pool demand exceeding effective DB concurrency; measure waits, queue and connection time.
8. Compare representative plan/latency, index size, write latency and maintenance cost.
9. Update where stock>0 and id matches; success iff one row changed.
10. Different parameter selectivity may make one plan unsuitable; inspect representative parameter cases.
11. Database wait/lock views, buffer metrics, temp spill and I/O latency.
12. SQLite in-memory tests omit storage engine, MVCC/locking and production scale specifics.

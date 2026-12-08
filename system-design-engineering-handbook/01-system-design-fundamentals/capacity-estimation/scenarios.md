# System Design capacity engineering scenarios

Use local fixtures and record results before checking the [reference decisions](solutions/scenarios.md).

## CAP-01 · Right-size a reservation launch

A county library estimates bookings from 40,000 DAU, with two sessions/day and ten calls/session. Its edge routes to two identical origins, and database maintenance removes one origin for a day. Expected peak is 4× mean. Assume 80% reads with a 70% read cache hit and 15 supported origin requests/s per worker. Deliver a capacity envelope and survival decision. Use the lab and no deployment. Verify traffic and origin math before adding headroom, and remove synthetic calculators afterward.

## CAP-02 · Develop a warm-cache sizing curve

A learning site runs 180 reads/s at peak and 30 writes/s. Origin supports 95 requests/s under the latency target. Its 40,000 hot keys average 900 B each including metadata. Cold restarts make latency jump. Provide hot working set with 70% occupancy target, minimum hit rate and a controlled warmup plan with origin admission. Validate with a local trace and justify hit-rate variability. No live traffic is needed.

## CAP-03 · Diagnose oversubscribed connection pools

A transit app has database stalls during deployment. Trace shows six normal pods, three surge pods and eight pool connections each. The DB supplies 60 usable connections total, with six reserved for admin. Endpoints use 100 ms average connection time at 120 origin requests/s. Deliver a before/after budget and checks for active versus queued connections. Keep operational access and test with dummy traffic and disposable pool settings.

## CAP-04 · Recalculate retention and recovery headroom

An appliance startup appends 3 events/s at 2,000 B/event, keeps 90 days and has one primary and two replicas. It budgets 22% extra for indexes but leaves no room for log bursts or restoration. Prepare an envelope including replication and a declared 75% storage occupancy ceiling. Keep synthetic rows and logs; validate calculations independently.

## CAP-05 · Plan growth with regional failure

A regional reservations service currently has 70 peak origin requests/s, anticipates 30% annual growth for two years and uses instances with a measured-for-this-exercise 20 requests/s at the chosen latency target. It deploys equally to two zones and requires service after losing either. Use safe modeled headroom of 70% of that rate, document conditional dependencies, and produce a two-year low/base/high case including cache degradation. Verify role of a lost zone, not only lost instance. Clean scenario scratch graphs when finished.

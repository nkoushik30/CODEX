# Low-Level Design Case Studies: Parking Lot practical task solutions

1. **Solution outline:** Identify driver, attendant/admin, vehicle/spot/ticket and park/exit/availability use cases; state lot size, concurrency and pricing scope assumptions.
2. **Solution outline:** A spot is assigned to at most one active ticket; active tickets refer to occupied spots; exits complete once.
3. **Solution outline:** Define addSpot, park, exit, lookup and availability; distinguish full, unknown ticket, duplicate and invalid input.
4. **Solution outline:** Represent spot/vehicle capabilities and use a deterministic compatible-spot selection strategy.
5. **Solution outline:** Compute fee from immutable entry/exit times, use idempotent payment intent and define compensation when payment fails.
6. **Solution outline:** Use atomic reservation/database uniqueness or lock at correct scope; test two callers competing for one spot.
7. **Solution outline:** Use transactional spot/ticket state, unique constraints and reconciliation of stale occupied spots.
8. **Solution outline:** Encode policy constraints and fairness explicitly; prevent ordinary requests from consuming reserved capacity when policy says otherwise.
9. **Solution outline:** Show ticket validation, fee calculation, payment, release, commit, timeout/reconciliation and notification.
10. **Solution outline:** Track available capacity, park/exit errors, stale tickets, payment failures, contention and reconciliation lag.
11. **Solution outline:** Cover empty/full lot, unknown spot/ticket, duplicate exit, incompatible vehicle, simultaneous park and payment failure.
12. **Solution outline:** It has no persistence, multi-lot routing, payment, size allocation, expiry, concurrent guarantee or production scale evidence.

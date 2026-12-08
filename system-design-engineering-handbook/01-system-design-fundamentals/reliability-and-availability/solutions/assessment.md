# Reliability and availability assessment answer key

Compare answers with the [assessment](../assessment.md). Give equivalent answers credit when the reasoning and assumptions are sound.

## Concepts

1. Sustained correct behavior during a specified interval and under specified conditions, such as persistent and unique charge confirmation.
2. The fraction of eligible opportunities or duration in which the measured contract is usable.
3. Persistence within a specified time horizon and fault model, including the acknowledgement and recovery conditions.
4. Effort and ability to diagnose, modify, repair and return to service safely.
5. Continue serving correctly after a defined fault, such as one lost zone when surviving capacity and dependencies can serve.
6. Contain harm, adapt, recover state and operations, and make then verify the return to normal.
7. An alternate resource can actually assume the required role under the specified fault while necessary shared paths remain usable.
8. Ability to restore usable service and correct state inside tested time and loss limits.
9. A common boundary of impact, such as a node, zone, shared dependency or deployment group.
10. Trace every required user path and test whether losing one dependency makes all valid paths fail.
11. The eligible population, good outcome threshold, observation location, window, and treatment of missing data and retries.
12. An SLO targets an indicator within a window. An SLA defines agreed obligations, coverage, evaluation terms and consequences.
13. The allowed bad fraction under the objective, applied to eligible counts and floored for whole bad requests.
14. Some definitions mean operating time and others mean elapsed time between failure starts, which can include recovery.
15. RTO bounds recovery duration. RPO bounds age of restored state relative to defined incident onset.

## Calculations

16. Allowed bad = 25. Remaining 10. Relative burn 15/25 = 0.6×.
17. 43,200 × 0.0005 = 21.6 minutes.
18. Down time is 13 + 2 = 15, so availability is 45/60 = 75%.
19. 0.99 × (1 − 0.02²) = 0.989604, equal to 98.9604%.
20. 480/500 = 96% under the stated alternating-cycle conditions.

## Architecture analysis

21. Both need the queue, so its availability bounds the relevant operation. Trace whether it is required at acceptance and evaluate durability when decoupling.
22. A read success metric with an explicit freshness bound and a write confirmation SLI with required completion and durability.
23. Involuntary node failures can affect them all. Place across failure domains with surviving capacity and test evacuation.
24. Required acknowledgements can add latency or reduce write availability during dependency faults. Verify configured acknowledgements, failover and fencing semantics.
25. A designated on-call role with independently reachable, audited emergency access and rehearsed runbooks. Validate that key backups and routing can be accessed during the modeled fault.

## Debugging

26. Demand weights vary. Compute separate eligible requests and usable time with their own definitions.
27. Use undefined for the zero denominator and monitor data health and user journey independently.
28. For a request-window ratio aggregate eligible/good counts. Use duration or other explicit weights only if they match the indicator.
29. Take the interval union. If fully within the window, the resulting duration is seventeen minutes.
30. Check data checkpoint and consistency, fencing, capacity and user-visible outcomes before calling service usable.

## Scenario design

31. Add client-side journey observation and synthetic requests, correlate provider coverage with ingress counts, isolate the provider failure domain and test alternative or degraded behavior.
32. Quantify observed budget and burn, set exposure stages with checkpoints, predefine stop and recovery criteria, and record any policy exception with an accountable owner.
33. Use independent versioned backups and logs, restore to an isolated environment and known checkpoint, verify acknowledgement and reconciliation, measure both time and state age.
34. Verify surviving capacity and dependencies under peak traffic using p95 or p99 and success, account for queues and unavailable dependencies, and reduce offered optional work or increase independent headroom.
35. Time fails by two minutes while restore point passes by one. Diagnose detection, failover or validation delays separately while preserving successful recovery integrity.

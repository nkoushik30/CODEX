# Requirements engineering assessment answers

1. Describes funded outcome, such as reduced wasted pickup trips.
2. Identifies who needs what and in which observable context.
3. Functional means observable behavior; quality means measurable properties of behavior and operation under conditions.
4. When an external platform, dependency, compliance or interface actually requires it and an owner can validate it.
5. Assumptions are working beliefs subject to validation. Constraints limit feasible solutions.
6. Actors, data, operations and deployment or failure boundaries.
7. Describe an observable result given explicit conditions and action; include side-effect evidence when relevant.
8. A requirement that gates the intended release, with an accountable owner and evidence.
9. Maintain business need, scope, requirement, decision, case and result links across changes.
10. It doesn't show whether behavior executed correctly, whether statement is sufficient or whether observed population is representative.
11. Indicator is observed, objective is its target and window, agreement has external terms and potential consequences.
12. Define authenticated valid attempts, true start and end, include route failures and timeouts according to the contract, and document exclusions.
13. Correct no-stock reply is expected service behavior; infrastructure failure or exceeding target is a bad outcome under the sample quality rule.
14. RTO is maximum recovery duration. RPO defines acceptable recoverable state age and loss exposure.
15. Observed workload, failure patterns, demand and available resources can invalidate initial estimates.
16. 150,000/day, approximately 1.736 attempts/s.
17. Approximately 20.833/s, often rounded to 21 for an integer first test.
18. `50,000×300×30×3 = 1,350,000,000` bytes, before overhead.
19. 11 bad exceeds the allowance of 10. Good is 9,989/10,000, or 99.89%.
20. No observation for that objective, report unknown and count 0.
21. Client → authorized reservation → authoritative commit. A separate durable intent admits notification asynchronously.
22. Requirement: same scoped identity, key and payload yields one effect. Decision: unique operation record and reserve mutation in one transaction.
23. Return an unknown or temporary status and guide retry with same key. Availability cannot be inferred from a lost reply.
24. Use two identities, one known other-owned key, assert the documented denied result and absence of private fields.
25. Inventory primary, replicas, backups, exports and logs, verify deployed location and contracts, and block unauthorized routes.
26. Count timeouts as eligible bad outcomes, avoid survivorship bias, and test a ledger containing a timeout with no duration.
27. Reject the stale trace and reconcile it against replacement requirement, updated case and scope version.
28. Define confirmed/pending/unknown precisely, verify authoritative data after failover and surface unavailable proof with safe retry instructions.
29. Break out group counts and uncertainty, prevent aggregate masking of a facility-specific target or issue.
30. Sample representative windows or explicitly document uncertainty and sensitivity. Measure actual ingress and operation rates before high-stakes capacity decisions.
31. Change story to expect accepted/pending before final outcome and add a status channel with timeout, duplicate and failed consumer cases. Never call admission confirmation.
32. Match authenticated staff identity and assignment to resource and expiry, assert allowed before expiration, denied after removal, denied foreign scope and no private content on failures.
33. RPO or a stricter committed-state promise is violated even if RTO passes. Improve data protection or explicitly revise what is promised.
34. Determine with users if the alternative is necessary to complete the service, elevate it as a release condition if appropriate, document exclusions and evidence.
35. Estimate incremental retained bytes and cost, review legal and privacy constraints, test old and new replay ages, verify reliable recovery, and define rollback preserving promised ongoing requests.

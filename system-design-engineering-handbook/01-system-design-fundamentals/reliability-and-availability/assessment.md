# Reliability and availability assessment

Complete each group and keep evidence from your work. Compare with the [answer key](solutions/assessment.md) after finishing.

## Concepts

1. Define reliability for a checkout workflow.
2. What does an availability SLI observe?
3. What does durability require for an acknowledged write?
4. Define maintainability in operational terms.
5. Explain fault tolerance with an example.
6. How does resilience show up after failure?
7. Under what condition does redundancy help?
8. Define recoverability.
9. What is a failure domain?
10. How do you identify a single point of failure?
11. What belongs in an SLI contract?
12. What distinguishes an SLO from an SLA?
13. Define a request error budget.
14. What ambiguity about MTBF affects formulas?
15. How do RTO and RPO differ?

## Calculations

16. For 25,000 eligible and 15 bad at 99.9%, determine remaining allowance and relative burn.
17. Compute minutes of downtime allowed at 99.95% over 30 days.
18. For window [0,60), compute availability with [1,12), [9,14), [58,65).
19. Two 98% conditionally independent replicas share a required 99% path. Find modeled end-to-end availability.
20. Mean repairable uptime is 480 minutes and mean recovery 20. Compute stable cycle approximation.

## Architecture analysis

21. A design duplicates API nodes and one shared queue persists in both request paths. Where is the ceiling?
22. A read service can return historical results when the write plane stops. What SLIs serve the two journeys?
23. A PDB is in place but all replicas run on one node. Which failures remain?
24. A team wants synchronous cross-zone commits to meet RPO. What does it give up?
25. Who can own recovery when primary identity is unavailable?

## Debugging

26. Why does 99.9% time availability not imply 99.9% success during an outage with concentrated demand?
27. A monitor sets availability to 100% when it receives no events. Fix the interpretation.
28. A budget gauge reports a long-run target miss by adding daily percentages. Diagnose it.
29. Two overlapping alarms each count ten minutes; the overlap is three. What check prevents overcounting?
30. A restore procedure records done as soon as the database process starts. What missing checks affect the recovery measurement?

## Scenario design

31. An upstream provider blocks some checkout attempts before they reach the service. Plan measurement and isolation.
32. A high-volume launch may consume a rolling budget. How should the team choose rollout controls?
33. Design a restore test for accidentally overwritten orders.
34. A zone loss leaves enough servers by count but checkout latency jumps. What does the design need?
35. The service is usable 12 minutes after impact and restored to four minutes before impact. Decide under RTO ten, RPO five, then act.

## Completion test and self-assessment

- Implement a clipped outage union and request budget calculator with tests for zero traffic, overlapping intervals and a 100% target.
- Calculate failover improvements under declared conditional independence and identify critical dependencies that invalidate the estimate.
- Write and assess a recovery exercise with user-visible checks, explicit data and time objectives and conditional design decisions. Run the Python lab to compare exact results.

Use this scale. Level 0 is unfamiliar. Level 1 identifies the terms. Level 2 explains the concepts with examples. Level 3 implements or designs with guidance. Level 4 independently implements or designs, tests and diagnoses failures.

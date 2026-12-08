# Reliability and availability practice

Run the [lab](lab/reliability_lab.py) for a second check after calculating manually. Consult [worked answers](solutions/practical-tasks.md) after attempting each problem.

1. **Set a checkout contract.** Define a good eligible checkout with deadline, correctness, observation boundary and explicit exclusions.
2. **Compute a request budget.** For 40,000 eligible requests, 52 failures and a 99.9% objective, calculate observed availability, remaining budget and burn.
3. **Handle sparse observations.** Evaluate the 99.9% SLO for zero eligible and then 200 eligible with one bad.
4. **Convert calendar commitments.** Find the minute allowance for 99.9% and 99.99% over 28 days.
5. **Merge clipped outages.** With window [20,80), find down time for [12,25), [24,30), [59,67), [65,83).
6. **Compare SLI types.** One minute of outage occurs during 60 high-volume minutes, with 800 requests in that minute and 1,200 elsewhere. Compute both measures.
7. **Spot a shared dependency.** For three 99%-available conditional independent app replicas and a 97% shared path, estimate end-to-end availability.
8. **Challenge independence.** Draw a common deployment fault that can disable all three apps even when the data path is healthy. State what evidence would justify a conditional calculation.
9. **Approximate repair availability.** Use mean uptime 720 hours and recovery 2 hours. Recalculate after reducing recovery to half an hour.
10. **Measure observed recovery.** Take impact at tick 15, backup at 13, detection at 19, restore usable at 27, RTO 10 and RPO 3. Evaluate both.
11. **Plan a safe zone exercise.** Name preconditions, observed metrics and exit criteria for a simulated single-zone loss.
12. **Separate objective and agreement.** Draft an internal request SLO and an SLA with a different outage window; give an example when they disagree without calculation error.
13. **Test edge cases.** Exercise `target=1`, zero traffic, and out-of-window intervals with automated assertions.
14. **Choose an investment.** Use the checkout worked example and compare an additional replica, reducing shared path downtime, and improving restore point evidence.

# Requirements engineering assessment

Document reasoning and observable evidence. Use the [reference answers](solutions/assessment.md) after independently completing the exercise.

## Concepts

1. Define a business requirement with an example.
2. What does a user need add to a business target?
3. Explain the difference between functional and quality requirements.
4. When can a technical choice be an imposed requirement?
5. Contrast assumptions and constraints.
6. Identify four boundaries to include in scope.
7. What is a good `Then` statement in an acceptance test?
8. What is a must-priority requirement?
9. What is traceability and which links are needed?
10. What does verifying a trace matrix fail to establish?
11. Compare SLI, SLO and contractual service agreement.
12. Define a denominator for a valid reservation latency indicator.
13. Explain business rejection vs service failure.
14. Distinguish RTO and RPO requirements.
15. Why review the assumptions after initial rollout?

## Calculations

16. 25,000 users × 6 attempts daily. Compute daily and average attempts/s.
17. Apply 12× peak factor to the result of 16.
18. Calculate storage for 50,000 outcomes/day, 300 bytes, 30 days, three copies.
19. 10,000 eligible, 7 slow and 4 timeouts with no overlap. Does 99.9% target pass?
20. A window includes 0 eligible observations. What SLO evidence does the window provide?

## Architecture and contract reasoning

21. Draw an authority boundary where notification does not determine confirmation.
22. State one requirement and one decision for same-key retries.
23. Choose status semantics after response loss and justify.
24. Specify a privacy test for showing outcome of a known operation key.
25. Outline release checks for region-restricted operational records.

## Debug

26. A report filters out timed-out attempts before dividing by total.
27. A trace test references a requirement removed last week.
28. A busy user cannot tell why a failover looks successful with no status details.
29. Global latency is good, but one branch sees high error counts.
30. A peak estimate uses ordinary average per-device data from quiet hours only.

## Scenarios

31. Product accepts eventual confirmation to reduce synchronous load. Modify the user story and acceptance cases.
32. A new feature exposes a cancellation action to delegated staff. Specify authorization and expiry tests.
33. A service can restore quickly but loses ten minutes of committed operations. Identify which objective must be renegotiated or repaired.
34. A backlog is prioritizing preference display above a communication alternative essential to some users. Explain how to make the decision.
35. Write an evidence plan for a policy change that extends retry retention from 24 hours to seven days.

## Practical evidence

Modify the lab fixture with one extra quality requirement and an independently written case. Use a scratch copy to prove the validator rejects it before the case is linked. Run the window scorer on boundary, empty and failure groups. Pass when you distinguish structural evidence from actual measured operational evidence and explain each source used.

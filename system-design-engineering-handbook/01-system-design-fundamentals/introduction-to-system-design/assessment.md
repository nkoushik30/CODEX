# System design introduction assessment

Answer first, then compare with [the answer key](solutions/assessment.md). Score one point per result with a correct technical explanation. Treat hypothetical estimates as planning evidence and explicitly state units.

## Concepts (15)

1. What is the job of system design?
2. Give a reason to design a system that runs in one JVM.
3. How does system design relate to software engineering and architecture?
4. What distinct questions do a context diagram and a deployment diagram answer?
5. Explain HLD and LLD using a reservation operation.
6. Define an invariant and give one for the stock case.
7. Which details belong behind the `ReservationStore` interface?
8. What makes a database an authoritative source for reservations?
9. Explain a requirement, constraint and assumption with examples.
10. Why does a stateless API need a stateful dependency for reservation?
11. What happens when a request key is reused with a changed command?
12. Why does a local JVM monitor protect less than a durable transaction?
13. Which evidence belongs in an ADR?
14. What is a failure domain?
15. Explain how capacity estimates and measured results should affect a design.

## Calculations (5)

16. Convert 864,000 daily attempts into average rate and peak rate at a factor of 8.
17. Estimate bytes for 24,000 confirmations/day, 250 bytes each, 14 days of retention and 2 copies.
18. Compute mean in-flight work at steady 150 requests/s and 20 ms mean duration.
19. A burst has 170 arrivals/s and 100 completed/s for 20 s. How many unprocessed requests accrue? If arrivals drop to 30/s, how long does it take to drain them at the same completion rate?
20. At 144,000 new confirmations per day, estimate a three-minute loss exposure at a steady rate. Explain why it fails as a worst-case bound.

## Architecture analysis (5)

21. Draw the request and notification flows with confirmation and reminder failures separated.
22. Identify the store needed to confirm a reservation in a deployment with two stateless API replicas.
23. Explain the difference between a second process on one host and a second operational failure domain.
24. Where would you validate authentication, replay identity and the stock invariant?
25. Compare synchronous confirmation, `PENDING` in a queue and per-region allocated inventory against the same product goal.

## Debugging (5)

26. Both users report reserving the final item. List the three traces most useful to distinguish duplicate replays from overselling.
27. API CPU is low but p95 rose after stock promotion. Which metrics would distinguish a hot row from a saturated application pool?
28. A worker retries with new keys after failures. Why can that create duplicate reservations and how would you reproduce it?
29. An outcome appears missing on a read replica 100 ms after a successful primary commit. What should the system verify and return?
30. Live stock changed unexpectedly after creating `InMemoryReservationStore` from a caller-owned map. Which adapter property and check matter?

## Scenario design (5)

31. A library's inventory calendar must accept last-copy reservations but can tolerate slow email. Describe the design and one test.
32. A shop changes its goal to accept a queue. Define accepted, pending, confirmed, rejected and unknown behaviors.
33. A service needs two sites but the network partitions. Propose a policy that avoids independent conflicting writers.
34. System status requests share a client-controlled identifier across tenants. Show a safe lookup and verification approach.
35. A product manager wants 90 days of replay retention. Describe the size, privacy and reliability questions that could change the decision.

## Java implementation competency

- [ ] Implement a scratch test for two clients racing for exactly one item.
- [ ] Verify that an identical replay returns the same result and changes no inventory.
- [ ] Add a test for changed quantity or SKU under a previously used key.
- [ ] Explain how the monitor and immutable request record support the tested behavior.
- [ ] List two tests that require a real database before the architecture can claim durable replay.

**Completion test.** Present a simple HLD and LLD for a new reservation domain, run the Java verifier, add one test to a scratch copy, show one sized design assumption and explain a realistic failure mode. Save your diagram, ADR and terminal output. Cleanup scratch artifacts afterward.

Level 0 recognizes none of the ideas. Level 1 recognizes the terminology. Level 2 explains fundamentals and scores at least 22/35. Level 3 completes the coding test with guidance. Level 4 completes it independently, explains evidence and scores at least 29/35. Level 5 also justifies a production design and the experiments required to test its weakest assumptions.

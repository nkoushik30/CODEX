# Rate Limiting interview questions and answers

1. **Question:** Explain: What is token bucket?
   **Answer:** A token store refilled at a rate, allowing bounded bursts up to capacity.

2. **Question:** Explain: What is a fixed-window boundary burst?
   **Answer:** Requests can consume limits in adjacent windows close together, producing near-double burst.

3. **Question:** Explain: Why use monotonic time locally?
   **Answer:** Wall clock adjustments should not create negative/extra elapsed time in refill calculations.

4. **Question:** Explain: What does 429 mean?
   **Answer:** Too Many Requests; clients may retry later according to server guidance.

5. **Question:** Explain: Why combine rate and concurrency limits?
   **Answer:** Rate bounds arrivals over time; concurrency bounds simultaneous resource occupancy.

6. **Question:** How would you test: What is token bucket?
   **Answer:** A token store refilled at a rate, allowing bounded bursts up to capacity.

7. **Question:** How would you test: What is a fixed-window boundary burst?
   **Answer:** Requests can consume limits in adjacent windows close together, producing near-double burst.

8. **Question:** How would you test: Why use monotonic time locally?
   **Answer:** Wall clock adjustments should not create negative/extra elapsed time in refill calculations.

9. **Question:** How would you test: What does 429 mean?
   **Answer:** Too Many Requests; clients may retry later according to server guidance.

10. **Question:** How would you test: Why combine rate and concurrency limits?
   **Answer:** Rate bounds arrivals over time; concurrency bounds simultaneous resource occupancy.

11. **Question:** What tradeoff applies to: What is token bucket?
   **Answer:** A token store refilled at a rate, allowing bounded bursts up to capacity.

12. **Question:** What tradeoff applies to: What is a fixed-window boundary burst?
   **Answer:** Requests can consume limits in adjacent windows close together, producing near-double burst.

13. **Question:** What tradeoff applies to: Why use monotonic time locally?
   **Answer:** Wall clock adjustments should not create negative/extra elapsed time in refill calculations.

14. **Question:** What tradeoff applies to: What does 429 mean?
   **Answer:** Too Many Requests; clients may retry later according to server guidance.

15. **Question:** What tradeoff applies to: Why combine rate and concurrency limits?
   **Answer:** Rate bounds arrivals over time; concurrency bounds simultaneous resource occupancy.

16. **Question:** What failure mode affects: What is token bucket?
   **Answer:** A token store refilled at a rate, allowing bounded bursts up to capacity.

17. **Question:** What failure mode affects: What is a fixed-window boundary burst?
   **Answer:** Requests can consume limits in adjacent windows close together, producing near-double burst.

18. **Question:** What failure mode affects: Why use monotonic time locally?
   **Answer:** Wall clock adjustments should not create negative/extra elapsed time in refill calculations.

19. **Question:** What failure mode affects: What does 429 mean?
   **Answer:** Too Many Requests; clients may retry later according to server guidance.

20. **Question:** What failure mode affects: Why combine rate and concurrency limits?
   **Answer:** Rate bounds arrivals over time; concurrency bounds simultaneous resource occupancy.

21. **Question:** What operational evidence helps with: What is token bucket?
   **Answer:** A token store refilled at a rate, allowing bounded bursts up to capacity.

22. **Question:** What operational evidence helps with: What is a fixed-window boundary burst?
   **Answer:** Requests can consume limits in adjacent windows close together, producing near-double burst.

23. **Question:** What operational evidence helps with: Why use monotonic time locally?
   **Answer:** Wall clock adjustments should not create negative/extra elapsed time in refill calculations.

24. **Question:** What operational evidence helps with: What does 429 mean?
   **Answer:** Too Many Requests; clients may retry later according to server guidance.

25. **Question:** What operational evidence helps with: Why combine rate and concurrency limits?
   **Answer:** Rate bounds arrivals over time; concurrency bounds simultaneous resource occupancy.

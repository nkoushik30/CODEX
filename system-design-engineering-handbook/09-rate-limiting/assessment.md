# Rate Limiting assessment

Answer briefly, state assumptions and failure cases; compare with the separate [answer key](solutions/assessment.md).

1. Explain: What is token bucket?
2. Explain: What is a fixed-window boundary burst?
3. Explain: Why use monotonic time locally?
4. Explain: What does 429 mean?
5. Explain: Why combine rate and concurrency limits?
6. How would you test: What is token bucket?
7. How would you test: What is a fixed-window boundary burst?
8. How would you test: Why use monotonic time locally?
9. How would you test: What does 429 mean?
10. How would you test: Why combine rate and concurrency limits?
11. What tradeoff applies to: What is token bucket?
12. What tradeoff applies to: What is a fixed-window boundary burst?
13. What tradeoff applies to: Why use monotonic time locally?
14. What tradeoff applies to: What does 429 mean?
15. What tradeoff applies to: Why combine rate and concurrency limits?
16. What failure mode affects: What is token bucket?
17. What failure mode affects: What is a fixed-window boundary burst?
18. What failure mode affects: Why use monotonic time locally?
19. What failure mode affects: What does 429 mean?
20. What failure mode affects: Why combine rate and concurrency limits?
21. What operational evidence helps with: What is token bucket?
22. What operational evidence helps with: What is a fixed-window boundary burst?
23. What operational evidence helps with: Why use monotonic time locally?
24. What operational evidence helps with: What does 429 mean?
25. What operational evidence helps with: Why combine rate and concurrency limits?
26. Outline a design for: Choose token bucket versus fixed window.
27. Outline a design for: Select rate-limit key and prevent spoofing.
28. Outline a design for: Implement distributed atomic counters.
29. Outline a design for: Define 429 and Retry-After response.
30. Outline a design for: Choose fail-open/closed for limiter outage.

# Production Frontend Development interview questions and answers

1. **Question:** Name a Core Web Vital.
   **Answer:** LCP, INP or CLS.

2. **Question:** Why route-level budget?
   **Answer:** It ties performance constraints to actual user path and prevents one route hiding another.

3. **Question:** What does code splitting do?
   **Answer:** Loads code in smaller chunks when needed.

4. **Question:** What makes asset cache safe?
   **Answer:** Immutable versioned filename plus appropriate cache lifetime.

5. **Question:** Why can old HTML break deployment?
   **Answer:** It can reference assets removed before clients refresh.

6. **Question:** What is INP related to?
   **Answer:** Responsiveness to user interactions.

7. **Question:** What is layout shift?
   **Answer:** Unexpected movement of page content during loading/interaction.

8. **Question:** When use web worker?
   **Answer:** Suitable CPU work that should not block main thread.

9. **Question:** Why is CSP not a full XSS fix?
   **Answer:** It is defense in depth; unsafe sinks and input handling still matter.

10. **Question:** What is a source-map risk?
   **Answer:** Exposes source, paths or sensitive implementation details.

11. **Question:** Why bound retries?
   **Answer:** Protect capacity and avoid user waits/amplification.

12. **Question:** What is staged rollout?
   **Answer:** Gradual release with health checks and stop/rollback criteria.

13. **Question:** What is real-user monitoring?
   **Answer:** Measurement from actual client sessions under diverse conditions.

14. **Question:** Why segment performance?
   **Answer:** Aggregate scores hide device/network/route groups that suffer.

15. **Question:** What should telemetry omit?
   **Answer:** Unnecessary personal data, credentials and sensitive payloads.

16. **Question:** What is CSRF protection for?
   **Answer:** State-changing requests authenticated by ambient browser cookies.

17. **Question:** Why test direct route refresh?
   **Answer:** Deep links may fail if server fallback/deployment routing is misconfigured.

18. **Question:** What is rollback readiness?
   **Answer:** Ability to return to known good frontend/API version safely.

19. **Question:** How reduce layout shifts?
   **Answer:** Reserve asset dimensions and avoid late unbounded insertion.

20. **Question:** What does a performance budget enforce?
   **Answer:** Defined upper limits for metrics/bundle/route costs.

21. **Question:** Why test keyboard flows?
   **Answer:** Pointer-only success does not establish keyboard access.

22. **Question:** What does immutable asset mean?
   **Answer:** Content-addressed/versioned resource whose URL changes when bytes change.

23. **Question:** What is report-only CSP?
   **Answer:** Observe policy violations before enforcement.

24. **Question:** Does helper measure LCP?
   **Answer:** No.

25. **Question:** What does production validation include?
   **Answer:** Build output, real browsers, accessibility, performance and failure paths.

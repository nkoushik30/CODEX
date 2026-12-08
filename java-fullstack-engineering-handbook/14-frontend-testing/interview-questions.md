# Frontend Testing interview questions and answers

1. **Question:** What is a unit frontend test?
   **Answer:** Checks pure logic/formatting/reducer without DOM.

2. **Question:** What is component testing?
   **Answer:** Renders component and interacts through user-facing queries/events.

3. **Question:** What is browser E2E test?
   **Answer:** Exercises a user journey in a real browser across routes/services.

4. **Question:** Why query by role?
   **Answer:** Matches accessible semantics users/assistive technologies rely on.

5. **Question:** Why avoid CSS selectors?
   **Answer:** They couple tests to visual implementation rather than behavior.

6. **Question:** How await async UI?
   **Answer:** Wait for observable state with bounded timeout.

7. **Question:** Why not arbitrary sleep?
   **Answer:** Timing-dependent, slow and flaky.

8. **Question:** What is Playwright?
   **Answer:** Browser automation framework for navigation, input, network and multi-engine checks.

9. **Question:** What does screenshot testing add?
   **Answer:** Visual regression evidence, not semantics or keyboard accessibility by itself.

10. **Question:** What should be tested by keyboard?
   **Answer:** Focus order, activation, escape and focus restoration.

11. **Question:** How test API error?
   **Answer:** Intercept response and assert visible recovery/error state.

12. **Question:** What is accessible name?
   **Answer:** Text/label/semantics identifying control to assistive technology.

13. **Question:** What is a flaky test?
   **Answer:** Pass/fail varies without intended behavior change.

14. **Question:** What evidence to preserve on failure?
   **Answer:** Trace, screenshot, console/network output and versions.

15. **Question:** Why test browser engines?
   **Answer:** Native behavior and rendering differ across engines.

16. **Question:** What does zoom test catch?
   **Answer:** Reflow/overflow and text scaling failures.

17. **Question:** What is contract test?
   **Answer:** Validates API shape independently of full end-to-end workflow.

18. **Question:** What does lab test?
   **Answer:** Pure input validation contract.

19. **Question:** Why is helper test insufficient?
   **Answer:** It never renders/labels/focuses an input.

20. **Question:** What should visual snapshot control?
   **Answer:** Fonts, data, time, viewport and animation.

21. **Question:** What is test isolation?
   **Answer:** A run has deterministic inputs and cleanup.

22. **Question:** What is keyboard trap?
   **Answer:** Focus cannot move out of a component/modal as expected.

23. **Question:** What is live region?
   **Answer:** Semantics for announcing dynamic content changes.

24. **Question:** Does Playwright being installed mean browser available?
   **Answer:** No; browser binaries are separate.

25. **Question:** What remains unverified here?
   **Answer:** Chromium rendering, accessibility tree, focus and viewport behavior.

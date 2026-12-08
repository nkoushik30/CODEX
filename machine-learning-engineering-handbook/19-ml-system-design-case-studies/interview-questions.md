# ML System Design Case Studies interview questions and answers

1. **Question:** What is a system design case study?
   **Answer:** Applied end-to-end architecture reasoning for a specified product and scale.

2. **Question:** What is candidate generation?
   **Answer:** Retrieve a manageable relevant item set for a ranking model.

3. **Question:** What is position bias?
   **Answer:** Observed clicks depend on item placement, not only relevance.

4. **Question:** What is exposure logging?
   **Answer:** Record what items/actions users could observe for evaluation.

5. **Question:** What is point-in-time feature?
   **Answer:** Feature value available at decision timestamp.

6. **Question:** What is conversion label?
   **Answer:** Outcome event following a click/impression/action within defined window.

7. **Question:** What is calibration?
   **Answer:** Predicted probabilities align with empirical outcome frequency.

8. **Question:** What is forecast horizon?
   **Answer:** Future period for which prediction is produced.

9. **Question:** What is backtesting?
   **Answer:** Chronological evaluation across historical forecast origins.

10. **Question:** What is uncertainty interval?
   **Answer:** Range expressing prediction uncertainty under a defined method.

11. **Question:** What is personalized search?
   **Answer:** Ranking incorporating user/context signals under privacy policy.

12. **Question:** What is moderation appeal?
   **Answer:** Human/user process to contest content policy decision.

13. **Question:** What is retrieval ACL?
   **Answer:** Access restriction applied to corpus items before generation.

14. **Question:** What is model fairness?
   **Answer:** Assessing outcomes across relevant groups and context.

15. **Question:** What is online experimentation?
   **Answer:** Controlled evaluation on live traffic with guardrails.

16. **Question:** Why not optimize only clicks?
   **Answer:** Proxy metric may harm satisfaction, safety or long-term value.

17. **Question:** What is selection bias?
   **Answer:** Observed training/evaluation data depends on prior policy/action.

18. **Question:** What is feature freshness?
   **Answer:** Delay from event to usable feature.

19. **Question:** What is human review queue?
   **Answer:** Workflow routing uncertain/high-impact decisions for accountable action.

20. **Question:** What is a cold start?
   **Answer:** New user/item lacks history.

21. **Question:** What is shadow evaluation?
   **Answer:** Run candidate invisibly against live-like traffic for comparison.

22. **Question:** Why data deletion in RAG?
   **Answer:** ACL/removal must propagate through index, cache and sources.

23. **Question:** What is model limitation?
   **Answer:** Known conditions where performance/use is unreliable or inappropriate.

24. **Question:** How evidence status should be presented?
   **Answer:** Label design, prototype, test, benchmark and production evidence distinctly.

25. **Question:** What is model system rollback?
   **Answer:** Restore compatible prior data/model/runtime/route configuration.

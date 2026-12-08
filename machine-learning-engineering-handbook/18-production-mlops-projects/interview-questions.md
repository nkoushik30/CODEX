# Production MLOps Projects interview questions and answers

1. **Question:** What is production MLOps project?
   **Answer:** End-to-end data/model/serving/monitoring workflow with governance and operations.

2. **Question:** Why define prediction time?
   **Answer:** Establishes point-in-time feature availability and valid target horizon.

3. **Question:** What is label horizon?
   **Answer:** Future period used to determine target outcome.

4. **Question:** What is a baseline?
   **Answer:** Simple transparent method for comparing candidate value.

5. **Question:** Why calibrate fraud score?
   **Answer:** Relate risk score to outcome probability/decision policy.

6. **Question:** What is decision threshold?
   **Answer:** Cutoff mapping score to action under business costs/capacity.

7. **Question:** What is human escalation?
   **Answer:** Route uncertain/high-impact prediction to accountable reviewer.

8. **Question:** What is online experiment?
   **Answer:** Controlled comparison of variants on live users/workload.

9. **Question:** Why randomize?
   **Answer:** Reduce confounding when estimating intervention effect.

10. **Question:** What is intervention effect?
   **Answer:** Change in outcome attributable to action, not prediction accuracy alone.

11. **Question:** What is production readiness?
   **Answer:** Evidence for owner, reliability, security, monitoring, rollback and support.

12. **Question:** Why model monitoring?
   **Answer:** Detect data, outcome, safety and service changes after deployment.

13. **Question:** What is lineage?
   **Answer:** Traceability from data/code/run to deployed prediction model.

14. **Question:** Why use an abstain option?
   **Answer:** Avoid confident unsupported decisions when evidence is inadequate.

15. **Question:** What is model risk?
   **Answer:** Potential harm from errors, misuse, bias, drift or operational failure.

16. **Question:** What is RAG citation validation?
   **Answer:** Check cited source existence and whether it supports claim.

17. **Question:** Why source ACL in RAG?
   **Answer:** Prevent restricted evidence disclosure through retrieval/generation.

18. **Question:** What is privacy review?
   **Answer:** Assess data purpose, minimization, access, retention and obligations.

19. **Question:** What is deployment canary?
   **Answer:** Serve limited traffic to candidate with guardrails.

20. **Question:** What is rollback?
   **Answer:** Restore known-good model/config when safety/quality/SLO fails.

21. **Question:** How estimate cost per decision?
   **Answer:** Include data, compute, storage, serving, review and operation per useful action.

22. **Question:** What is project evidence?
   **Answer:** Artifacts/tests/measurements supporting stated claims and limitations.

23. **Question:** Why report failure?
   **Answer:** Makes trade-offs and remaining risks auditable.

24. **Question:** What is model card?
   **Answer:** Intended use, evaluation, limitations and risk documentation.

25. **Question:** What cannot a unit test prove?
   **Answer:** Real model quality, production performance or safe deployment without broader evidence.

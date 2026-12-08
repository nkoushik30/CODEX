# Site Reliability Engineering interview questions and answers

1. **Question:** What is SRE?
   **Answer:** Applying software engineering and measurement to reliable operations.

2. **Question:** What is error budget policy?
   **Answer:** Rules for release/operational decisions based on SLO budget state.

3. **Question:** What is toil?
   **Answer:** Repetitive manual operational work that scales with service growth.

4. **Question:** How reduce toil?
   **Answer:** Automate reliable repeatable work and address underlying recurring causes.

5. **Question:** What is on-call?
   **Answer:** Operational responder duty for service incidents.

6. **Question:** Why sustainable on-call?
   **Answer:** Fatigue harms response, retention and reliability.

7. **Question:** What is blameless postmortem?
   **Answer:** Learning review focused on system conditions rather than individual blame.

8. **Question:** What belongs in postmortem?
   **Answer:** Impact, timeline, detection, response, contributing conditions and actions.

9. **Question:** What is incident command?
   **Answer:** Coordinated roles/decisions during high-impact incident.

10. **Question:** What is service ownership?
   **Answer:** Accountability for design, operations, reliability and support.

11. **Question:** What is reliability investment?
   **Answer:** Engineering work that reduces likelihood/impact or recovery time.

12. **Question:** Why use error budgets?
   **Answer:** Make reliability versus change velocity trade-off explicit.

13. **Question:** What happens when budget exhausted?
   **Answer:** Follow published policy to reduce risky changes and improve reliability.

14. **Question:** What is operational load?
   **Answer:** Ongoing effort for on-call, incidents, deployments and maintenance.

15. **Question:** What is escalation policy?
   **Answer:** Rules for bringing additional responders/authority.

16. **Question:** What is service catalog?
   **Answer:** Inventory of services, owners and dependencies.

17. **Question:** What is near miss?
   **Answer:** Event that could have caused harm but did not, useful for learning.

18. **Question:** How measure toil?
   **Answer:** Track hours/frequency and manual/repetitive nature per team.

19. **Question:** Why track action owners?
   **Answer:** Ensure reliability learning converts into implemented change.

20. **Question:** What is SLO review?
   **Answer:** Periodic check of target, measurement validity and user needs.

21. **Question:** What is error budget burn?
   **Answer:** Consumption of allowed unreliability over time.

22. **Question:** How avoid metric gaming?
   **Answer:** Tie objectives to user outcomes and review exclusions/correctness.

23. **Question:** What is operational readiness?
   **Answer:** Service has owner, monitoring, runbook, capacity and recovery process.

24. **Question:** Can SRE eliminate outages?
   **Answer:** No; it manages risk, detects, mitigates and learns.

25. **Question:** How handle competing priorities?
   **Answer:** Use impact/evidence and explicit stakeholder decision within budget policy.

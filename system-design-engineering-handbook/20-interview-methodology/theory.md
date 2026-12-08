# Interview Methodology

Technical interview performance combines problem solving, technical judgment and communication. The goal is a clear, defensible design under time constraints, not maximal component count. Treat the interviewer as a collaborator and keep assumptions visible.

## Round structure

1. Restate problem and clarify users, features, scale, latency, availability, consistency, privacy and non-goals.
2. State assumptions/estimates and invite correction.
3. Present a simple high-level design and walk a primary request/data path.
4. Deep-dive into the highest-risk bottleneck, consistency or failure path.
5. Compare alternatives and discuss security, operations, cost and validation.
6. Summarize decisions, residual risks and next experiment.

Timebox the round and adapt as interviewer feedback changes priority. Draw incrementally and label data ownership, sync/async calls and trust boundaries. Ask questions that materially change architecture; assume safely for low-impact unknowns. Acknowledge and incorporate hints. If unfamiliar with a named service, reason from requirements and documented guarantees; do not invent behavior.

## Communication and behavioral rounds

Use concise, structured answers. For incidents, describe context, your actions, impact, system conditions and learning without blame. For disagreements, identify shared objective and compare evidence. Correct an assumption explicitly and update affected decisions. Use remaining time to ask about role, team, operations and success.

## Practice loop

Run timed mocks, record the diagram/decision path, score requirement discovery, estimates, clarity, correctness, trade-offs, safety and pacing. Choose one or two improvement goals and repeat with a different problem. Feedback should cite observable behavior and a concrete next action.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [Exponent system design interview guide](https://www.tryexponent.com/guides/system-design-interview)
- [Google SRE Interview guide](https://sre.google/workbook/incident-response/)
- [STAR method](https://careerservices.fas.harvard.edu/resources/create-a-strong-resume/)

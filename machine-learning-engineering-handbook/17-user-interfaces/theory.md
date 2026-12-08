# User Interfaces for ML Systems

A model interface mediates between statistical output and human action. Design for the user’s task, domain knowledge, decision authority and harm of error. A polished score or explanation can increase over-reliance; communicate uncertainty, evidence, limitations and escalation clearly.

## Prediction presentation

Show what the model predicts, relevant evidence/source/time, model version and uncertainty in understandable form. Avoid false numerical precision unless calibrated and meaningful. Distinguish recommendation from decision and indicate abstention, stale data, partial result or failure. For high-impact action, enforce policy and human review outside presentation logic.

## Workflow and accessibility

Support pending/cancel/error states, preserve work, prevent duplicate actions and make human review efficient. Use semantic controls, keyboard access, screen-reader labels, contrast and non-color signals. Capture overrides and feedback with purpose, provenance, consent, access and retention limits; do not automatically retrain on unreviewed feedback.

## Evaluation

Test complete workflows with representative users and accessibility needs. Measure task completion, time, mistakes, reliance on wrong recommendations, override, subgroup outcomes and escalation. Monitor adoption and feedback loops while minimizing personal data. UI explanations should state their limitations; an explanation is not necessarily causal or faithful.

## References

- [W3C WCAG 2.2](https://www.w3.org/TR/WCAG22/)
- [Google People + AI Guidebook](https://pair.withgoogle.com/guidebook/)
- [Microsoft Human-AI Interaction Guidelines](https://www.microsoft.com/en-us/research/publication/guidelines-for-human-ai-interaction/)
- [NIST AI RMF](https://www.nist.gov/itl/ai-risk-management-framework)

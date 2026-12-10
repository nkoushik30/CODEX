# Capstone 01 — Secure enterprise network architecture

## Problem statement

Design a segmented enterprise network with identity-aware administration, monitored egress and recovery paths.

## Objectives and prerequisites

Apply the linked course chapters, basic diagramming and technical writing. Define scope, fictional organization, security goals, constraints and success criteria before design.

## Tools and architecture

Use a text editor, diagram tool and synthetic data. No cloud deployment or production changes are required.

```mermaid
flowchart LR
  A[Requirements and scope] --> B[Threat model]
  B --> C[Architecture and control design]
  C --> D[Evidence and review plan]
  D --> E[Report, limitations and next steps]
```

## Implementation approach

Create a fictional 300-person company topology, zone policy, logging plan and incident scenario.

1. Write the authorized scope and assumptions.
2. Inventory assets, identities, data flows and business impact.
3. Draw normal architecture and trust boundaries.
4. Record threat scenarios and existing controls.
5. Design preventive, detective and recovery measures with owners.
6. Prepare synthetic evidence, expected outcomes and failure cases.
7. Peer-review, document residual risk and define future improvement.

## Expected deliverables

Architecture diagram; assumptions and scope; threat/risk register; control mapping; safe configuration or code examples where appropriate; evidence plan; validation criteria for a future learner-led lab; cleanup and recovery plan; final report.

## Common mistakes

- Treating a diagram or scanner output as proof of security.
- Omitting the asset owner, recovery requirements or operational handoff.
- Adding controls with no evidence source or exception expiry.
- Including live credentials, personal data or unapproved targets.

## Portfolio presentation

Publish only sanitized, fictional artifacts. Explain the problem, decisions, trade-offs, limitations and what you would improve next.

**Resume description:** Designed a fictional secure enterprise network architecture concept, documented trust boundaries and risk controls, and delivered a reviewable architecture and evidence plan.

## Interview questions

1. What was in scope and how did you establish it?
2. Which assumption had the greatest effect on your design?
3. How would you detect control failure?
4. What residual risk remains and who accepts it?
5. How would you recover if a critical control failed?

## Future improvements

Add versioned standards references, reviewed implementation, peer feedback and a controlled tabletop or lab exercise. Validate independently before any operational use.

## Course chapters

02, 08, 16, 21

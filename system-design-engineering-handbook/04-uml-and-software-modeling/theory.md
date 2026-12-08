# UML and software modeling for system design

Models communicate structure, behavior and boundaries. UML supplies standardized diagram types, while lightweight sketches and C4-style views can be more useful in discussion. A diagram is a view with a purpose and scope, not a substitute for requirements, code or operational evidence. This chapter covers context/container/component views, class/domain models, sequence and state diagrams, activity flows, consistency and versioning. The package contains Mermaid and PlantUML examples that render as source; no diagram compiler is installed in this environment.

## Choose a diagram for a question

Context diagrams show actors and external systems. Container/component diagrams show deployable or logical responsibilities and dependencies. Class diagrams show key types and relationships, but should not imply database schema automatically. Sequence diagrams trace ordered calls, retries and failure points. State diagrams show legal lifecycle transitions and events. Activity diagrams show branching workflow. Deployment diagrams show runtime placement and trust boundaries. Choose the smallest view that answers the design question.

## Keep models precise and useful

Name the system boundary, actors, protocols, ownership, data direction and trust boundaries. Mark synchronous calls versus messages. Show cardinality and lifecycle where they affect invariants. Separate current from proposed state and label assumptions. Sequence diagrams should include timeout, retry, commit and compensation when those matter. State machines should enumerate terminal and invalid transitions. Avoid details that obscure the main decision.

## Maintain diagrams with implementation

Keep diagrams near the relevant design docs, name owners and review/update them when boundaries change. Use generated diagrams where model/compiler support is reliable; otherwise keep source text diffable. Link each diagram to requirements and validation evidence. Verify syntax/rendering in the target GitHub renderer. Diagrams do not prove API compatibility, transaction behavior or capacity.

This package provides a booking context, class model, reservation lifecycle and sequence flow. They are illustrative and do not describe a deployed service. [OMG UML](https://www.omg.org/spec/UML/), [C4 model](https://c4model.com/), [Mermaid syntax](https://mermaid.js.org/).

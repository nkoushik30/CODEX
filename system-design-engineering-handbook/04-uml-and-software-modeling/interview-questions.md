# UML and software modeling interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What question does context diagram answer? | Who interacts with system and external dependencies. | Internal class details. | Boundary? |
| 2 | What is a container diagram? | Deployable/runtime components and relationships in C4 vocabulary. | Docker container only. | Data ownership? |
| 3 | What does class diagram show? | Types, properties, operations and relationships. | Database schema automatically. | Multiplicity? |
| 4 | What does sequence diagram show? | Ordered interactions over time. | Complete implementation proof. | Failure point? |
| 5 | What does state diagram show? | States and legal event-driven transitions. | Persistence concurrency control. | Invalid edge? |
| 6 | What is activity diagram useful for? | Workflow branches and control/data flow. | System deployment. | Retry branch? |
| 7 | Why name scope and audience? | Prevent overloading diagram with irrelevant detail. | Universal model. | Decision? |
| 8 | How show sync vs async? | Distinct arrows/labels and ownership boundary. | Generic arrow. | Durability? |
| 9 | How show trust boundaries? | Zones, identity/protocol and crossing points. | Network cloud unlabeled. | TLS termination? |
| 10 | Why include failure in sequence? | Reveal timeout, retry, commit and compensation semantics. | Happy path only. | Ambiguous response? |
| 11 | What is multiplicity? | Cardinality of relationship endpoints. | One-to-one assumption. | Many? |
| 12 | How show entity identity? | Stable key/value identity explicitly in model. | Only mutable fields. | Lifecycle? |
| 13 | What does UML standardize? | Modeling notation/semantics to defined degree. | Guaranteeing architecture correctness. | Compiler? |
| 14 | What is C4? | Context/container/component/code abstraction views. | UML replacement in every case. | Choose level? |
| 15 | Why diffable diagram source? | Review history and changes. | Binary-only diagram. | Render? |
| 16 | What does diagram validation mean? | Syntax/render plus consistency with intended system version. | Diagram proves behavior. | Runtime? |
| 17 | How distinguish as-is and to-be? | Explicit labels, date, assumptions and owner. | Proposal as fact. | Unverified? |
| 18 | How model at-least-once? | Show possible repeat and dedupe boundary. | One arrow. | Retention? |
| 19 | How show transaction boundary? | Mark atomic DB operations/commit and external calls separately. | One end-to-end box. | Outbox? |
| 20 | What is an aggregate boundary? | Owner of invariant/transactional consistency in model. | Every table one aggregate. | Concurrent updates? |
| 21 | Why avoid over-detailed diagrams? | Main decision becomes hard to see and maintenance cost grows. | Include every method. | View selection? |
| 22 | How connect model to requirements? | Link elements/decisions to acceptance and evidence. | Draw in isolation. | Traceability? |
| 23 | What is a deployment diagram? | Runtime nodes/artifacts/connections. | Logical class model. | Trust zone? |
| 24 | Were provided diagrams rendered locally? | No local diagram compiler was available. | Claiming verified render. | Target host? |
| 25 | What do illustrative diagrams prove? | They communicate a proposed model only. | Production topology. | Evidence? |

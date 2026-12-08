# SOLID principles interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is SRP? | One coherent responsibility/reason to change. | One method per class. | Change axis? |
| 2 | What is OCP? | Extend behavior behind stable contract without fragile modification. | Never edit code. | Abstraction cost? |
| 3 | What is LSP? | Implementations preserve contract expectations. | Inheritance syntax only. | Error semantics? |
| 4 | What is ISP? | Keep client-facing interfaces focused. | Giant optional methods. | Split by consumer? |
| 5 | What is DIP? | High-level policy depends on abstraction, not unstable detail. | Add interface everywhere. | Injection? |
| 6 | How is DIP related to DI? | DI supplies dependencies; DIP is dependency-direction principle. | Treating as synonyms. | Constructor? |
| 7 | What does SRP not mean? | A rule that every class has one method. | Over-splitting. | Cohesion? |
| 8 | Why can OCP hurt? | Premature extension seams add indirection. | Abstract every variation. | Evidence? |
| 9 | Give LSP violation. | Subclass rejects input base accepted or breaks postcondition. | Override by name only. | Contract test? |
| 10 | Why split interfaces? | Clients depend only on operations they use. | One universal repository. | Adapter? |
| 11 | When is direct dependency simpler? | One stable implementation without meaningful substitution seam. | Interface for test mock alone. | Test approach? |
| 12 | What is policy vs detail? | Business decisions versus database/network mechanism. | Mix them in controller. | Boundary? |
| 13 | What is an abstraction seam? | Stable contract isolating a likely change. | Generic indirection. | Which change? |
| 14 | What is a strategy? | Interchangeable behavior behind a contract. | Strategy factory for one rule. | Extension? |
| 15 | Why contract-test strategies? | Validate shared semantic guarantees. | Test only method call. | Bounds? |
| 16 | How detect false SRP split? | Changes require coordinated edits across fragmented classes. | Count files. | Ownership? |
| 17 | What is a Boolean flag smell? | API has unrelated modes/invalid combinations. | Keep adding flags. | Replace? |
| 18 | Does DI require a framework? | No; constructor injection can suffice. | Framework ceremony. | Lifecycle? |
| 19 | How apply ISP to events? | Consumers depend on minimal event contract they need. | Broad mutable event service. | Versioning? |
| 20 | What does repository abstraction hide? | Persistence mechanism behind defined semantics. | Hiding transaction guarantees. | Contract? |
| 21 | How does SOLID support testing? | Clear ownership/contracts permit focused tests. | Mock every object. | Integration? |
| 22 | How avoid over-abstraction? | Tie seam to actual change/ownership, remove unused layers. | Design for any future. | Reversibility? |
| 23 | What is policy extension in fixture? | Inject different discount calculation. | Editing total flow. | Invalid result? |
| 24 | What does SOLID say about microservices? | Principles apply to modules; they do not mandate service splitting. | One class equals service. | Boundary? |
| 25 | What does local lab prove? | Composable discount policy behavior and bounds. | Long-term maintainability. | Review evidence? |

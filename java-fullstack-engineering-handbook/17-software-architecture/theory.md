# Software Architecture for Java Engineers

Software architecture organizes components, decisions and deployment to meet quality attributes over time. It spans structure, dependencies, runtime, data, security, operations and evolution. Choose architecture from business boundaries and measurable constraints; diagrams and patterns are models, not the running system.

## Structures and boundaries

Layered architectures separate presentation, application/domain and infrastructure. Hexagonal/clean approaches keep policy independent of adapters. Modular monoliths use explicit modules and ownership within one deployment. Microservices introduce network and independent release boundaries. Event-driven designs decouple through messages, with consistency, replay and observability costs. Ports/adapters, package visibility, module systems and architectural tests can enforce dependency direction. A package hierarchy alone does not create a boundary.

## Quality attributes and decisions

Availability, latency, throughput, security, modifiability, testability, operability and cost can conflict. Translate each into scenarios with stimulus, environment, response and measurable response measure. Use architecture decision records for context, options, decision, consequences, assumptions and revisit triggers. Make quality tradeoffs explicit: synchronous calls simplify result flow but couple latency/availability; asynchronous queues buffer and decouple but add lag/duplicates; shared DB simplifies transactions but couples ownership.

## Java implementation and evolution

Use modules to protect APIs, constructor injection for explicit dependencies, immutable values for safety, and clear transaction boundaries. Keep framework annotations at boundaries where possible. Avoid cyclic dependencies, shared mutable globals, leaking ORM/entity types and unbounded extension mechanisms. Architecture fitness checks can enforce allowed dependencies, module API stability, cycles, forbidden packages and security rules. Evolve incrementally with migration paths, observability, compatibility and rollback; document deviations and retire obsolete decisions.

## Architecture review

Inspect context/container/component/code and deployment views. Trace critical workflows, data ownership, trust boundaries, failure modes and recovery. Validate risky quality attributes with load, fault, security or deploy experiments. Revisit when business, team, scale or risk changes. A well-structured architecture makes important decisions visible and keeps change local where possible.

## References

- [C4 model](https://c4model.com/)
- [ISO/IEC 25010 overview](https://iso25000.com/index.php/en/iso-25000-standards/iso-25010)
- [Architecture Decision Records](https://adr.github.io/)

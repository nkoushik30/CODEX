# System Design Engineering Handbook

A practical handbook for connecting software requirements, Java low-level design, data and infrastructure decisions, and the evidence needed to operate a system. The first topic follows a last-copy reservation from a user promise to an architecture, a state transition, a Java implementation and failure tests.

Start with [System Design Fundamentals](01-system-design-fundamentals/README.md) and the [introduction](01-system-design-fundamentals/introduction-to-system-design/README.md). The [prerequisites](PREREQUISITES.md) explain how to reproduce the local labs.

```sh
./scripts/verify-foundations.sh
```

This compiles the Java 21 examples and test harness in a temporary directory and asserts the demonstration output. The reservation and replay behaviors are tested within one JVM. The deployment and database alternatives are design exercises.

## Study and reference

- [Full curriculum](ROADMAP.md), [study schedules](STUDY-PLAN.md), and [skill matrix](SKILL-MATRIX.md)
- [Learning progress](PROGRESS-TRACKER.md), [content status](CONTENT-GENERATION-STATUS.md), and [generation manifest](GENERATION-MANIFEST.md)
- [Validation report](VALIDATION-REPORT.md), [versions](TECHNOLOGY-VERSIONS.md), [glossary](GLOSSARY.md), [resources](RESOURCES.md), and [papers](RESEARCH-PAPERS.md)

Study chapters and practice now cover all 20 phases at phase level. Use the [phase study index](PHASE-STUDY-INDEX.md) to navigate them and the [topic depth audit](TOPIC-DEPTH-AUDIT.md) to see where dedicated chapters remain incomplete.

**Executable companion:** [Runnable Java design labs](labs/README.md).

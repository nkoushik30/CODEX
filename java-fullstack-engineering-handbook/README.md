# Java Full Stack Engineering Handbook

A textbook and code companion for learning Java from the runtime up through Spring, relational data, React, testing, distributed systems and deployment. The first material teaches you to compile an application, locate its entry class, inspect bytecode and diagnose why a packaged program fails on another runtime.

## Start here

1. Install a JDK and check your terminal environment using the [prerequisites](PREREQUISITES.md).
2. Work through [Core Java](01-core-java/README.md), starting with [the Java ecosystem and architecture](01-core-java/java-ecosystem-and-architecture/README.md).
3. Finish the [practical tasks](01-core-java/java-ecosystem-and-architecture/practical-tasks/README.md), then take the [assessment](01-core-java/java-ecosystem-and-architecture/assessment.md) and record your learning evidence in the [progress tracker](PROGRESS-TRACKER.md).

```sh
./scripts/verify-runtime.sh
```

This command builds and exercises the first topic's dependency free examples from a shell with JDK 21 and Bash. It uses a disposable directory and returns nonzero on failure. It checks behavior including JAR entry points, class versions and initialization order.

## Plan and references

- [Full curriculum](ROADMAP.md) and [90, 180 and 365 day study plans](STUDY-PLAN.md)
- [Skill matrix](SKILL-MATRIX.md) and [technology versions](TECHNOLOGY-VERSIONS.md)
- [Glossary](GLOSSARY.md) and [source index](RESOURCES.md)
- [Content status](CONTENT-GENERATION-STATUS.md), [generation manifest](GENERATION-MANIFEST.md) and [validation report](VALIDATION-REPORT.md)

Study chapters and practice now cover all 18 phases at phase level. Use the [phase study index](PHASE-STUDY-INDEX.md) to navigate them and the [topic depth audit](TOPIC-DEPTH-AUDIT.md) to see where dedicated chapters remain incomplete.

**Executable companion:** [Local full stack capstone](projects/catalog/README.md).

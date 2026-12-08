# Technology version record

Checked on 2026-12-08 for the opening topic.

| Component | Baseline | Evidence and intended use |
|---|---|---|
| Java | JDK 21 with a maintained vendor patch | Compile and launch the dependency free examples. The validation run used Debian OpenJDK 21.0.13+9, with the matching compiler package. |
| Java target comparison | `javac --release 17` from JDK 21 | Used in the compatibility exercise. The observed output is class format 61. Java 17 execution is a separate test. |
| Java diagnostics | HotSpot from OpenJDK 21 | Compilation and GC log switches in the chapters describe this VM. Exact output depends on flags and environment. |
| Build and test dependencies | None for the opening Java examples | The verifier uses Bash, Unix utilities, `rg` and standard JDK tools. |

Eclipse Adoptium's current Java 21 release metadata was accessible and showed a 21.0.13.1 update at verification time. The exercises target the Java 21 feature line and do not require using the older maintenance patch from the validation environment. Check your organization's tested vendor release and patch cadence. [Adoptium release metadata](https://api.github.com/repos/adoptium/temurin21-binaries/releases/latest)

Spring, Maven, Gradle, database, Node, TypeScript, React, container and AWS versions remain unpinned until their compatibility requirements can be verified against actual runnable chapters. The [syllabus](ROADMAP.md) names the future integrations and [the source index](RESOURCES.md) distinguishes research completed from planned references.

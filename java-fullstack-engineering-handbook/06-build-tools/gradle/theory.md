# Gradle for Java projects

Gradle combines a task graph with a build lifecycle and a programmable build model. Build scripts declare plugins, dependencies and tasks; the wrapper pins the Gradle distribution. This chapter covers Groovy/Kotlin DSL, configuration versus execution, task inputs/outputs, dependency configurations, convention plugins, caching, multi-project builds and build scans. A build is reproducible only when its toolchain, plugins, dependencies and inputs are controlled.

## Model and lifecycle

The initialization phase discovers settings and projects, configuration creates tasks and their relationships, and execution runs selected tasks. Avoid expensive work during configuration. Declare inputs/outputs so Gradle can determine up-to-date and cacheable tasks; tasks with undeclared side effects undermine caching. Prefer standard plugins and convention plugins over large imperative build scripts.

## Dependencies, toolchains and reproducibility

Use the Gradle Wrapper and pin plugin versions. Declare repositories centrally, constrain dependency versions according to policy, and inspect the dependency insight report when resolution differs. Use a Java toolchain or explicit release target so developer JDK differences do not silently alter artifacts. Dependency locking and verification metadata can make resolution repeatable and detect changed artifacts. Keep credentials out of build files and use controlled repository credentials.

## Testing and performance

Separate unit, integration and functional tests by task and source set. Ensure CI invokes verification tasks and that task dependencies are explicit. Build cache keys depend on declared inputs; do not mark unsafe tasks cacheable. Use configuration cache only after validating plugin compatibility. Measure configuration time, task execution, cache hit rates and critical path rather than optimizing from intuition.

The lab includes a minimal Kotlin DSL build and Java source. Gradle itself is not installed in this environment; the script performs a JDK compilation and JAR smoke check while the build file is documented for execution with a wrapper in a Gradle-enabled environment. References: [Gradle build lifecycle](https://docs.gradle.org/current/userguide/build_lifecycle.html), [Gradle dependency verification](https://docs.gradle.org/current/userguide/dependency_verification.html), [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html).

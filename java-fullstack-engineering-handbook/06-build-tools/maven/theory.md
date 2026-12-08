# Maven for Java projects

Maven describes a project with a POM and executes a lifecycle of plugins. The POM declares coordinates, dependencies, plugin configuration and packaging; effective behavior also depends on parent POMs, profiles, settings, plugin versions and repositories. This lesson covers coordinates, dependency scopes, lifecycle phases, plugins, dependency convergence, reproducibility, testing and release artifacts. The lab is a small dependency-free JAR build.

## Coordinates and dependency resolution

Coordinates are group, artifact and version, with packaging and classifier where relevant. Dependency scope affects compile and runtime classpaths; `provided` dependencies are supplied by the runtime, while `test` dependencies should not leak into production. Pin plugin versions because lifecycle defaults can change with Maven distributions. Prefer released versions over ranges and snapshots for reproducible builds. Inspect the dependency tree and convergence when multiple transitive versions appear; do not resolve conflicts by arbitrary exclusion without compatibility evidence.

## Lifecycle and plugins

Maven's default lifecycle connects phases such as validate, compile, test, package, verify and install. Invoking a later phase executes earlier phases in order. Plugins implement lifecycle goals; pin their versions and configure source/target or `release` explicitly. Put fast unit tests in `test`, integration checks in an appropriate later phase and enforce quality gates in CI. Profiles can be activated by properties, JDK, OS or settings, so record profile inputs and avoid hidden machine-specific activation.

## Reproducible builds and supply chain

Use a wrapper to standardize the Maven distribution; pin JDK and plugin versions; control repositories; verify dependency checksums/signatures where policy requires; and generate an SBOM. Avoid storing repository credentials in the POM or committed settings. Build from a clean checkout and compare artifact hashes. Separate local `install` from release publication. Keep the produced artifact immutable and promote the same bytes between environments.

The local fixture compiles and packages a Java 21 application with a pinned compiler plugin. It does not test external dependency resolution, plugin mirroring or artifact signing. References: [Maven lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html), [POM reference](https://maven.apache.org/pom.html), [Maven Wrapper](https://maven.apache.org/wrapper/).

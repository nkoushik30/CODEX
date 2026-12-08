# Java ecosystem and architecture

| Field | Value |
|---|---|
| Phase | 1 · Core Java |
| Difficulty and priority | Beginner to intermediate, P0 |
| Time | 8–12 hours for chapters, practice and assessment |
| Prerequisites | Basic programming, command line navigation and a full JDK 21 |
| Version | Java SE 21 language and class format, HotSpot for implementation diagnostics |
| Roles | Java developer, Spring developer, full stack engineer, build or release engineer |
| Verification date | 2026-12-08. See [source notes](references.md) and [validation report](../../VALIDATION-REPORT.md) for scope. |

A Java application travels through source, class files, packaging and runtime. Each step produces different evidence when it fails. A compiler can prove that names and types agree at build time, the launcher can verify an entry point is accessible, and a runtime check can show whether the actual process supports the packaged classes. An engineer who can identify that boundary can make a smaller, more reliable repair than one who changes the JDK or classpath by trial and error.

## Learning objectives

By the end you should be able to reproduce a compile and launch without an IDE, read the structure of a class file, explain loader identity and static initialization, and interpret the different memory costs of a running Java service. You will also choose evidence needed to ship an artifact safely across two runtime releases.

## Chapters and runnable code

| Chapter | Implementation and evidence |
|---|---|
| [The Java platform and toolchain](chapters/01-platform-and-toolchain.md) | [HelloRuntime](examples/src/handbook/runtime/HelloRuntime.java) runs via classpath, source launcher and JAR. |
| [Class files, class loaders and initialization](chapters/02-class-files-and-loading.md) | [LoaderProbe](examples/src/handbook/runtime/LoaderProbe.java) loads a fixed marker twice and compares identities. |
| [Runtime memory, execution and release compatibility](chapters/03-memory-execution-and-release.md) | [WorkloadProbe](examples/src/handbook/runtime/WorkloadProbe.java) illustrates execution and bounded retention. [ReleaseGate](examples/src/handbook/runtime/ReleaseGate.java) detects incompatible class headers. |

From the repository root run `./scripts/verify-runtime.sh`. From this topic directory build changes with the commands under each chapter. Use the [practical tasks](practical-tasks/README.md) before consulting their [solutions](solutions/practical-tasks.md). Try the [timed coding drills](coding-problems/README.md). Prepare for interviews with [25 questions and answers](interview-questions.md), and test your knowledge with the [assessment](assessment.md). See [references](references.md) for exact source and verification status.

## KEY NOTES FOR REVISION

### Must remember

- A JDK includes the runtime and development tools. The VM executes class files.
- The argument to a classpath launch is a binary class name such as `handbook.runtime.HelloRuntime`.
- `--release` controls source rules, class format and supported Java platform APIs together.
- Java 21 emits major version 65 and Java 17 emits major version 61.

### Must understand

- A class file has a version, constant pool, members and attributes. Bytecode is only part of it.
- Method frames contain slots for local values and an operand stack for intermediate values.
- A class definition is identified by its binary name and defining loader.
- Loading, linking and initialization are distinct. A class literal does not initialize the referenced class.

### Must practice

- Confirm both `java -version` and `javac -version` against the actual toolchain.
- Inspect class metadata and bytecode with `javap -v -c` on the output under investigation.
- Compare explicitly targeted Java 17 and 21 outputs in separate directories.
- Reproduce a classpath failure and correct the root relative to the package path.

### Frequently asked interview concepts

- The heap and stacks have different roles. A returned reference can keep its object reachable.
- HotSpot can compile hot bytecode and later deoptimize when its assumptions change.
- Garbage collection is reachability based and does not reliably close external resources for you.

### Common production mistakes

- Treating heap limits as total process memory limits.
- Assuming a successful local class launch covers every deployed dependency.
- Using static initialization for I/O when failure needs an explicit recovery path.
- Comparing cold startup to fully warmed execution in the same chart without labeling them.

## Additional practical scenarios

Work through [the five enterprise scenarios](scenarios/README.md) on packaging, bounded retention, version mismatch, safe diagnostics and plugin type identity. Their [worked solutions](solutions/scenarios.md) contain runnable local examples and verification instructions.

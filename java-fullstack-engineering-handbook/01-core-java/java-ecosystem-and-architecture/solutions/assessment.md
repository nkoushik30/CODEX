# Java runtime assessment solutions

1. `javac` processes source into class files. A launcher starts a JVM, which loads and executes compatible classes.
2. Native code, OS and filesystem behavior, environment settings and provider differences can change outcomes despite class format compatibility.
3. Compilation and other development tools such as `javac`, `jar`, `javap` and `jshell`, plus build resources such as platform API symbols.
4. They let a runtime enforce supported binary formats and identify release scoped preview class files.
5. Examples include numeric constants, string constants, names, type descriptors and symbolic member references.
6. Locals hold argument and working values. Instructions push and pop operand values as they compute and call methods.
7. Loading creates the runtime class representation. Linking verifies and prepares it, and resolves references as needed. Initialization runs static initialization code under JVM coordination.
8. A class literal or `Class.forName` with `initialize=false` can retrieve the representation without active initialization.
9. The binary name together with the defining loader identifies an ordinary named JVM class.
10. A returned reference or reachable field can preserve access after the allocating frame is gone. Without a relevant path from roots, the object can become collectible.
11. HotSpot uses profiles and compilation policy, including activity such as method invocations and loop execution, to inform tier changes and optimization.
12. Metaspace holds class metadata in native memory. `-Xmx` limits the Java heap and does not bound the whole process.
13. A group that points to itself is collectible when no GC root can reach it along a relevant path.
14. GC timing is not a resource release contract. Try with resources closes files, sockets and other closeable resources at a program boundary.
15. Patch promptly within the supported feature line. Plan upgrades to another LTS or feature line as a separate compatibility change. Vendor schedules govern support.
16. `Hello, .` and status zero. The empty string is a single argument and replaces the default.
17. `Hello, Ada.` and status zero. The example reads only `args[0]`.
18. Only `seen`. Computing the name has no output and does not initialize `Probe` here.
19. `true` for same binary name and `false` for same type. Defining loaders differ.
20. `Rejected: class version 65.0 for Java 17` on stderr, status 1. Java 17's maximum in this gate is 61.
21. There may be only a runtime package or a misordered `PATH`. Check `java.home`, look in that JDK's `bin` and check the shell's resolution of both tool names.
22. Use `java -cp out com.demo.Main`. `out` is the root relative to package directories.
23. Preserve the first stack trace and locate the exception thrown from initialization. Fix the underlying error and restart to verify.
24. The build can permit newer APIs when only `-target` is used. Even with `--release`, check that the correct versions of third party libraries are selected at runtime.
25. Compare container termination messages and memory events with process RSS and native costs. Reserve enough headroom for those costs instead of treating `-Xmx` as the RSS budget.
26. Run a smoke test and native library load in the actual ARM runtime image. Verify architecture of native artifacts and pin deployment platform metadata.
27. Use a fresh process per cold run, measuring from launch until service readiness or first response. Warm one process or use multiple benchmark forks and collect steady state samples with representative inputs.
28. Have the parent define the shared interface, avoid a duplicate interface in child artifacts and compare `Class.getClassLoader()` and cast results in an integration fixture.
29. Compare post-GC live sets over time under the same workload and correlate allocation rate. If live memory grows, examine retained references with a controlled diagnostic.
30. Patch within the supported line and gate updates on compatibility tests and a staged rollout. Record effective patch deployment and rollback options separately from larger LTS migrations.

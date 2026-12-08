# Java runtime competency assessment

Answer without tooling first. Then verify predictions and use the [separate answer key](solutions/assessment.md). The written portion has 30 questions. Score each for a correct answer and a technical reason.

## Conceptual (15)

1. Draw the boundary between Java source, a class file and the JVM.
2. When can the same JAR behave differently on two compatible runtimes?
3. What gets added to a runtime in a JDK developer distribution?
4. Why do class files carry format version fields?
5. Describe two things stored in a constant pool.
6. What do the operand stack and local variable slots do?
7. Explain load, link and initialize in terms of observable effects.
8. Why may initialization not happen when you obtain a `Class` object?
9. What identifies a named class at run time?
10. Where can a local reference lead after the allocating invocation ends?
11. How does a VM decide which parts of a program deserve JIT work?
12. In what sense is metaspace different from `-Xmx` heap memory in HotSpot?
13. How can a cyclic object graph become eligible for GC?
14. Why doesn't `System.gc()` replace deterministic closing?
15. How do patch releases and a vendor LTS lifecycle interact?

## Output and behavior prediction (5)

For each question predict status or output and explain which rule causes it.

16. Execute `java -cp build/classes handbook.runtime.HelloRuntime ''`.
17. Run the same program with `Ada Grace` passed as two arguments.
18. `Probe.class.getName()` is called before `System.out.println("seen")`. `Probe` has a static block that prints `ready` and has never been initialized. What prints?
19. In `LoaderProbe`, two `Class<?>` values come from the same bytes and different defining loaders. What are the same name and same type results?
20. Execute `ReleaseGate 17` on the real class file produced by `javac --release 21` with preview disabled.

## Debugging (5)

21. `java` can run the project, but `javac` is missing. Identify two explanations and a discriminating check.
22. A package is `com.demo`, but `java -cp out/com/demo com.demo.Main` fails. Repair it.
23. One process reports `ExceptionInInitializerError` only on the first call, then `NoClassDefFoundError`. Where do you start?
24. A build uses target 17 but fails with `NoSuchMethodError` on Java 17. What can compiler settings miss?
25. After setting `-Xmx` close to the container memory limit, the app is killed without a Java exception. What do you inspect?

## Scenarios (5)

26. An app built on x64 passes local tests, yet a native reporting library fails on ARM. Propose a compatibility gate.
27. A startup optimization improves throughput after 20 minutes but breaches cold-start latency. Design two measurements to show the effect.
28. A plugin's `Renderer` name matches the host interface but casting fails. Propose a class loading arrangement and a check.
29. GC gets more frequent during an import. Design a measurement to distinguish high allocation from a leak.
30. A build team proposes skipping security patches until its next LTS upgrade. What alternative release process would you use?

## Completion test

From an empty scratch directory, compile the greeting with two release targets, explain header values from `javap`, produce one runnable JAR, and show a pass and a failure using `ReleaseGate`. Reproduce the wrong classpath root and repair it. Run the isolated loader example and explain why initialization prints once. Capture exact commands, versions and exit statuses. Clear the scratch directory after saving your evidence.

- [ ] I can distinguish the compiler JDK and actual deployment runtime.
- [ ] I can explain the bytecode branch and link it to observed outputs.
- [ ] I can diagnose classpath, class identity and class version failures.
- [ ] I can interpret runtime memory signals without assuming every allocation is retained.
- [ ] I can choose staged verification for a JVM target or patch change.

Level 0 means unfamiliar. Level 1 means I recognize terminology. Level 2 means I can explain the concepts and score at least 18/30. Level 3 means I can complete the practical test with help. Level 4 means I can complete it unaided, explain failures from evidence and score at least 24/30. Level 5 means I can additionally design and justify an operational compatibility or performance check and evaluate its limits. Reading alone does not meet the practical levels.

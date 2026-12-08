# Docker for Java Engineers assessment answer key

1. **Expected answer:** Isolated process using host-kernel features and image filesystem.
2. **Expected answer:** Container shares kernel; VM runs guest OS on virtualized hardware.
3. **Expected answer:** Read-only filesystem change layer composing image.
4. **Expected answer:** Keep build dependencies out of runtime image.
5. **Expected answer:** Excludes files from build context.
6. **Expected answer:** Make exact base image identity reproducible.
7. **Expected answer:** Direct process invocation allowing proper signal delivery.
8. **Expected answer:** Signal handling and child reaping semantics differ.
9. **Expected answer:** Kernel mechanism for resource accounting/limits.
10. **Expected answer:** Kernel isolation of process/network/mount views.
11. **Expected answer:** Explicit durable volume or external state service.
12. **Expected answer:** Limit impact of process compromise.
13. **Expected answer:** Credential supplied securely at execution and not baked into image.
14. **Expected answer:** No, earlier image layer may retain it.
15. **Expected answer:** Ephemeral changes on top of image filesystem.
16. **Expected answer:** Configured health command outcome, not full service correctness.
17. **Expected answer:** Integrates with container log collection lifecycle.
18. **Expected answer:** Inventory of included software components.
19. **Expected answer:** Detect known vulnerabilities and update exposure.
20. **Expected answer:** Content-addressed immutable identifier for image bytes.
21. **Expected answer:** Bind/publish required port and route through network policy.
22. **Expected answer:** Heap is only part of total RSS/cgroup memory.
23. **Expected answer:** Controls runtime response to process exit.
24. **Expected answer:** No, share kernel and need layered host/runtime controls.
25. **Expected answer:** Check namespace, DNS, routes, listener, published port and firewall.
26. **Expected answer:** Build artifact in JDK stage; copy only JAR to pinned JRE runtime and run as non-root.
27. **Expected answer:** Add target, build output, VCS and local secrets to .dockerignore.
28. **Expected answer:** Use exec form and verify JVM shutdown hooks complete within platform grace period.
29. **Expected answer:** Mount managed volume or external database; do not rely on writable container layer.
30. **Expected answer:** Choose memory/CPU based on JVM heap, native memory, concurrency and measured load.

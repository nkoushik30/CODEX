# Docker for Java Engineers practical task solutions

1. **Solution:** Build artifact in JDK stage; copy only JAR to pinned JRE runtime and run as non-root.
2. **Solution:** Add target, build output, VCS and local secrets to .dockerignore.
3. **Solution:** Use exec form and verify JVM shutdown hooks complete within platform grace period.
4. **Solution:** Mount managed volume or external database; do not rely on writable container layer.
5. **Solution:** Choose memory/CPU based on JVM heap, native memory, concurrency and measured load.
6. **Solution:** Inject runtime through secret mechanism; avoid build args, env dumps and image layers.
7. **Solution:** Publish only required port and use isolated network service DNS.
8. **Solution:** Inspect exit code, logs, entrypoint, permissions, limits and health events.
9. **Solution:** Use supported immutable digest/version, scan and update through controlled pipeline.
10. **Solution:** Create explicit UID/GID and match mounted directory ownership.
11. **Solution:** Separate process liveness from readiness to accept traffic.
12. **Solution:** Namespaces/cgroups isolate resources but share host kernel.

# Docker for Java Engineers interview questions and answers

1. **Question:** What is a container?
   **Answer:** Isolated process using host-kernel features and image filesystem.

2. **Question:** Container versus VM?
   **Answer:** Container shares kernel; VM runs guest OS on virtualized hardware.

3. **Question:** What is image layer?
   **Answer:** Read-only filesystem change layer composing image.

4. **Question:** Why multi-stage build?
   **Answer:** Keep build dependencies out of runtime image.

5. **Question:** What is .dockerignore?
   **Answer:** Excludes files from build context.

6. **Question:** Why pin digest?
   **Answer:** Make exact base image identity reproducible.

7. **Question:** What is exec-form entrypoint?
   **Answer:** Direct process invocation allowing proper signal delivery.

8. **Question:** Why PID 1 matters?
   **Answer:** Signal handling and child reaping semantics differ.

9. **Question:** What is cgroup?
   **Answer:** Kernel mechanism for resource accounting/limits.

10. **Question:** What is namespace?
   **Answer:** Kernel isolation of process/network/mount views.

11. **Question:** Where should persistent state live?
   **Answer:** Explicit durable volume or external state service.

12. **Question:** Why non-root?
   **Answer:** Limit impact of process compromise.

13. **Question:** What is runtime secret?
   **Answer:** Credential supplied securely at execution and not baked into image.

14. **Question:** Does deleting secret in later layer remove it?
   **Answer:** No, earlier image layer may retain it.

15. **Question:** What is container writable layer?
   **Answer:** Ephemeral changes on top of image filesystem.

16. **Question:** What does health check indicate?
   **Answer:** Configured health command outcome, not full service correctness.

17. **Question:** Why log stdout/stderr?
   **Answer:** Integrates with container log collection lifecycle.

18. **Question:** What is image SBOM?
   **Answer:** Inventory of included software components.

19. **Question:** Why scan base image?
   **Answer:** Detect known vulnerabilities and update exposure.

20. **Question:** What is digest?
   **Answer:** Content-addressed immutable identifier for image bytes.

21. **Question:** How expose service port?
   **Answer:** Bind/publish required port and route through network policy.

22. **Question:** Why JVM container memory sizing?
   **Answer:** Heap is only part of total RSS/cgroup memory.

23. **Question:** What does restart policy do?
   **Answer:** Controls runtime response to process exit.

24. **Question:** Are containers secure boundary?
   **Answer:** No, share kernel and need layered host/runtime controls.

25. **Question:** How debug networking?
   **Answer:** Check namespace, DNS, routes, listener, published port and firewall.

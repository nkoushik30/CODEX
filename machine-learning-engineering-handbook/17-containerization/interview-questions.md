# Containerization interview questions and answers

1. **Question:** What is a container image?
   **Answer:** Immutable layered filesystem/config defining runtime environment.

2. **Question:** What is a container?
   **Answer:** Isolated process running from an image under host kernel controls.

3. **Question:** Why use nonroot?
   **Answer:** Limit privileges if application is compromised.

4. **Question:** What is image digest?
   **Answer:** Content-addressed identifier for exact image bytes.

5. **Question:** Why pin base image digest?
   **Answer:** Avoid silently changing inherited runtime/dependencies.

6. **Question:** What is multi-stage build?
   **Answer:** Build artifacts in one stage and copy minimal runtime into final image.

7. **Question:** What is SBOM?
   **Answer:** Inventory of image software components/dependencies.

8. **Question:** What is image provenance?
   **Answer:** Evidence about source and build process producing image.

9. **Question:** What is read-only root filesystem?
   **Answer:** Runtime cannot alter root image layer.

10. **Question:** Why drop Linux capabilities?
   **Answer:** Reduce kernel privilege available to container process.

11. **Question:** What is seccomp?
   **Answer:** System-call filtering profile limiting process kernel interface.

12. **Question:** What is readiness probe?
   **Answer:** Indicates container can receive traffic.

13. **Question:** What is startup probe?
   **Answer:** Allows slow initialization before liveness checks apply.

14. **Question:** What is graceful termination?
   **Answer:** Stop accepting work, drain requests and exit before deadline.

15. **Question:** Where store model weights?
   **Answer:** Immutable versioned artifact store/mount with verification and access control.

16. **Question:** Why avoid secrets at build time?
   **Answer:** They can persist in image layers/logs and provenance.

17. **Question:** What is container registry?
   **Answer:** Repository for versioned container images.

18. **Question:** How patch image?
   **Answer:** Rebuild from trusted base/dependencies, test, attest and rollout by digest.

19. **Question:** What is resource limit?
   **Answer:** Control bounding CPU/memory/accelerator usage.

20. **Question:** Why use init/warmup?
   **Answer:** Validate model load and kernels before receiving user traffic.

21. **Question:** What is image layer cache?
   **Answer:** Reusable build layers that can speed builds but may retain sensitive files.

22. **Question:** What does scanner prove?
   **Answer:** Known findings under scanner database/rules, not overall security.

23. **Question:** What is admission policy?
   **Answer:** Cluster-side rule controlling which workloads/images can run.

24. **Question:** Why use minimal image?
   **Answer:** Reduce attack surface, size and unnecessary packages.

25. **Question:** How debug nonroot failure?
   **Answer:** Inspect required file/socket access and grant narrow ownership/permission.

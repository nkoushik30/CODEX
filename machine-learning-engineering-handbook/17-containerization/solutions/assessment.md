# Containerization assessment answer key

1. **Expected answer:** Immutable layered filesystem/config defining runtime environment.
2. **Expected answer:** Isolated process running from an image under host kernel controls.
3. **Expected answer:** Limit privileges if application is compromised.
4. **Expected answer:** Content-addressed identifier for exact image bytes.
5. **Expected answer:** Avoid silently changing inherited runtime/dependencies.
6. **Expected answer:** Build artifacts in one stage and copy minimal runtime into final image.
7. **Expected answer:** Inventory of image software components/dependencies.
8. **Expected answer:** Evidence about source and build process producing image.
9. **Expected answer:** Runtime cannot alter root image layer.
10. **Expected answer:** Reduce kernel privilege available to container process.
11. **Expected answer:** System-call filtering profile limiting process kernel interface.
12. **Expected answer:** Indicates container can receive traffic.
13. **Expected answer:** Allows slow initialization before liveness checks apply.
14. **Expected answer:** Stop accepting work, drain requests and exit before deadline.
15. **Expected answer:** Immutable versioned artifact store/mount with verification and access control.
16. **Expected answer:** They can persist in image layers/logs and provenance.
17. **Expected answer:** Repository for versioned container images.
18. **Expected answer:** Rebuild from trusted base/dependencies, test, attest and rollout by digest.
19. **Expected answer:** Control bounding CPU/memory/accelerator usage.
20. **Expected answer:** Validate model load and kernels before receiving user traffic.
21. **Expected answer:** Reusable build layers that can speed builds but may retain sensitive files.
22. **Expected answer:** Known findings under scanner database/rules, not overall security.
23. **Expected answer:** Cluster-side rule controlling which workloads/images can run.
24. **Expected answer:** Reduce attack surface, size and unnecessary packages.
25. **Expected answer:** Inspect required file/socket access and grant narrow ownership/permission.
26. **Expected answer:** Use pinned base/dependencies, copy only required artifact/runtime files and scan contents/provenance.
27. **Expected answer:** Set explicit numeric user/group, writable paths only where needed and verify UID at runtime.
28. **Expected answer:** Use immutable mounted/downloaded artifact with checksum, controlled cache and avoid bloating image layers.
29. **Expected answer:** Bound CPU/memory/GPU, requests/limits, shared memory, concurrency and graceful termination.
30. **Expected answer:** Separate startup/readiness/liveness and ensure readiness waits for model load and warmup.

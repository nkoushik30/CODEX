# Containerization practical task solutions

1. **Solution:** Use pinned base/dependencies, copy only required artifact/runtime files and scan contents/provenance.
2. **Solution:** Set explicit numeric user/group, writable paths only where needed and verify UID at runtime.
3. **Solution:** Use immutable mounted/downloaded artifact with checksum, controlled cache and avoid bloating image layers.
4. **Solution:** Bound CPU/memory/GPU, requests/limits, shared memory, concurrency and graceful termination.
5. **Solution:** Separate startup/readiness/liveness and ensure readiness waits for model load and warmup.
6. **Solution:** Inject short-lived identity at runtime, not build args/image/env dumps; redact logs.
7. **Solution:** Read-only root, drop capabilities, seccomp policy, restrict egress and mount minimal volumes.
8. **Solution:** Pin image digest/toolchain, lock dependencies, produce SBOM/provenance and signed artifact.
9. **Solution:** Measure dependency/model load, layer caching and prefetch without weakening verification.
10. **Solution:** Check inference contract, nonroot permissions, resource cap, signal handling and vulnerability baseline.
11. **Solution:** Use immutable digest, admission policy, canary, health gate and rollback.
12. **Solution:** Map SBOM to deployed digests, prioritize exposure, rebuild/patch, verify provenance and replace.

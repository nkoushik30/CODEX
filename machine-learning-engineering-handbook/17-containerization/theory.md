# Containerization for ML

A container packages process environment, not necessarily model artifact, data or accelerator driver. A production ML image should be reproducible, traceable, least-privileged and compatible with serving hardware/runtime. Immutable image digest and model artifact version are separate identities.

## Build and supply chain

Pin base images and dependencies, use lockfiles, minimize packages, exclude credentials/data from build context and scan the final image. Produce SBOM and provenance; sign/promote artifact through controlled registry. Multi-stage builds can keep compilers out of runtime. Model weights are large and may be separately mounted/downloaded from an authenticated immutable registry after digest verification.

## Runtime security and reliability

Run nonroot, use read-only root filesystem, drop capabilities, constrain syscalls/resources, restrict network egress and mount only required paths. Supply short-lived workload identity at runtime rather than embedding secrets. Bound CPU/memory/GPU, batch/parallelism, shared memory and shutdown grace. Startup/readiness/liveness probes should reflect model initialization and safe serving; handle termination by draining requests.

## Deployment

Test exact image/model/runtime combination on target platform. Verify nonroot file permissions, signals, health, resource limits and inference contract. Use immutable digest, policy admission, staged rollout and rollback. Map CVEs through SBOM to deployed images and replace with a verified rebuild.

## References

- [Docker build best practices](https://docs.docker.com/build/building/best-practices/)
- [Kubernetes security context](https://kubernetes.io/docs/tasks/configure-pod-container/security-context/)
- [OCI Image Specification](https://github.com/opencontainers/image-spec)
- [SLSA](https://slsa.dev/)

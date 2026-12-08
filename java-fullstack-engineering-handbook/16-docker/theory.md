# Docker for Java Engineers

Docker images package a filesystem and metadata executed as an isolated process using container runtime primitives. Containers share the host kernel; they are not virtual machines or a security boundary by themselves. Build reproducible, minimal images, run as a non-root UID, constrain resources and keep secrets outside image layers.

## Images and build

Use a small trusted base image pinned by version/digest, multi-stage build to separate build tools from runtime, and copy only required artifacts. Order layers to improve cache reuse without copying secrets/source unnecessarily. `.dockerignore` keeps irrelevant files out of build context. Pin dependencies and record provenance/SBOM. Do not use mutable `latest` tags for controlled release. Scan base and dependencies, sign artifacts where required, and rebuild for security updates. A JAR should use a supported JRE/JDK and configured heap/container awareness for actual runtime.

## Runtime and networking

A container has filesystem, PID, network and mount namespaces plus cgroup resource limits. PID 1 signal handling matters: use exec-form entrypoint or init/reaper as needed; handle SIGTERM and graceful shutdown. Publish only necessary ports; use service DNS and networks rather than hard-coded container IP. Persist state through explicit volumes, not container writable layer. Readiness/liveness, logs to stdout/stderr, secrets, user IDs, health, restart behavior and resource limits belong in deployment config. A writable root filesystem and dropped Linux capabilities reduce attack surface.

## Operations

Inspect image layers, container status/logs, exit code, mount, DNS, port, limits and runtime before rebuilding blindly. Distinguish build-time ARG from runtime secret. Never bake passwords or tokens into layers; deleting a secret later leaves it in prior layers. Pin and verify image digest. Test shutdown, resource pressure and host architecture compatibility. Containers are disposable; durable data and recovery need separate design.

## References

- [Docker build best practices](https://docs.docker.com/build/building/best-practices/)
- [Dockerfile reference](https://docs.docker.com/reference/dockerfile/)
- [OWASP Docker Security Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Docker_Security_Cheat_Sheet.html)

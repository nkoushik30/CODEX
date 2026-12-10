# Phase 4 — Containerization

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-4--containerization) for Dockerfiles, image security, networking, resources and failure scenarios.

Containers package a process and its user-space dependencies into an image, while sharing the host kernel. They improve packaging consistency but do not provide a complete security boundary by themselves. The host, runtime, image provenance, privileges, network and mounted data still matter.

## Docker workflow

1. Build from a small, maintained base image with a reviewed Dockerfile.
2. Use multi-stage builds to keep compilers and build dependencies out of runtime images.
3. Pin dependencies and record image digests; rebuild to incorporate base-image security fixes.
4. Run as a non-root user, drop unnecessary capabilities, set resource limits and define health behavior.
5. Scan images and publish to a controlled registry such as Amazon ECR.
6. Use Compose for local multi-service development, not as a substitute for production orchestration.

A container image consists of ordered layers; containers add a writable layer. Bind mounts expose host paths and need careful permissions. Volumes are managed storage. Container networking supplies virtual interfaces and mappings; published ports can expose a service beyond localhost depending on configuration.

## Security and operations

Avoid secrets in Dockerfile `ARG`/`ENV` or image layers. Use build secrets for build-time credentials and runtime secret delivery for service credentials. Prefer small trusted images, verify provenance, scan continuously, and test container shutdown under signals. Read-only filesystems and non-root execution reduce impact but may require explicit writable paths.

## Local lab

Build a simple web app image, inspect its layers and user, run it with a localhost-only port mapping, set CPU/memory limits, verify health, stop it gracefully, then remove the container and image. No AWS resources are necessary.

## References

Docker docs: <https://docs.docker.com/> · OCI image spec: <https://github.com/opencontainers/image-spec> · ECR docs: <https://docs.aws.amazon.com/AmazonECR/latest/userguide/>

## Networking deep dive

[Docker bridge, namespaces, EXPOSE and published ports](../01-engineering-foundations/networking/chapters/07-cloud-container-network-paths.md) · [Port reference](../01-engineering-foundations/networking/chapters/05-computer-network-ports.md).

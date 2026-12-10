# Container isolation, namespaces and capabilities

Containers package processes with filesystem and dependency layers while sharing a host kernel. Linux namespaces provide views of resources such as process IDs, mounts, networking and users. Control groups account for and limit resource use. Linux capabilities divide some root powers into smaller privileges. These mechanisms reduce exposure but do not provide the same kernel boundary as a separate virtual machine; a kernel flaw or dangerous runtime configuration can affect the host.

A container image is a layered filesystem plus metadata. The runtime mounts layers and starts a process under configured namespaces, cgroups, capabilities, mounts and network rules. Running as root inside a container, mounting the host socket, using privileged mode or exposing sensitive host paths can weaken isolation substantially.

## Safer baseline

Prefer a trusted minimal image, pin image digests, run as a non-root user, drop unneeded capabilities, use read-only filesystems where possible, set CPU/memory limits, avoid host namespace sharing, scan dependencies, protect secrets outside image layers and restrict egress. Sign and verify build artifacts.

```yaml
securityContext:
  runAsNonRoot: true
  allowPrivilegeEscalation: false
  readOnlyRootFilesystem: true
  capabilities:
    drop: ["ALL"]
```

This is illustrative Kubernetes YAML; it may need application-specific writable volumes, user IDs and capability exceptions. Review with the cluster’s supported policy and version.

## Exercise

Review a fictional manifest for root execution, privileged mode, host mounts, missing limits and broad service account. Document risk and a least-authority correction.

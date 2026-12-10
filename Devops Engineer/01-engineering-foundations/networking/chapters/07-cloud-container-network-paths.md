# Network paths in Docker, Kubernetes and AWS

**Priority:** P0/P1 · **Goal:** trace the actual destination address, port and policy at every hop. A single “open port” check is not an end-to-end diagnosis.

## Docker: listener, container port and published host port

A container normally has its own network namespace. `localhost` refers to that namespace. A process listening only on container `127.0.0.1:8000` will generally not accept traffic arriving through its container interface. Listen on the intended container interface, then restrict external exposure at the host and network boundaries.

```text
Host client -> 127.0.0.1:8080 (published host endpoint)
            -> container-interface:8000 (application listener)
```

Illustrative disposable local command, not executed in this update:

```bash
docker run --rm --name net-demo -p 127.0.0.1:8080:8000 \
  python:3.12-alpine python -m http.server 8000 --bind 0.0.0.0
# Another terminal:
curl --connect-timeout 3 --max-time 5 http://127.0.0.1:8080/
docker port net-demo
# Cleanup:
docker stop net-demo
```

Image access/download and local Docker permissions are prerequisites; image contents and support should be reviewed before use. The example serves an image directory, not a mounted personal directory. Host port 8080 must be unused.

`-p HOST_IP:HOST_PORT:CONTAINER_PORT` publishes the mapping; append `/udp` for UDP. Dockerfile `EXPOSE` documents intended ports but does not publish them by itself. Omitting HOST_IP can publish on all host addresses according to Docker configuration. Prefer an explicit loopback bind for a local lab and a current patched runtime; publication/firewall details are platform/version dependent. Docker firewall chains can interact with host firewall tooling, so an assumed host deny rule is not sufficient evidence of protection.

Containers on the same user-defined bridge can resolve service/container names and use the other container’s port directly; they do not need the host’s published port for that path. A bridge is local to its Docker network, not automatically cross-host. Host networking changes isolation/mapping behavior and is platform dependent; do not assume published mappings apply to it in the same way.

## Kubernetes: each port field has a different job

```yaml
apiVersion: v1
kind: Service
metadata:
  name: web
spec:
  selector:
    app: web
  ports:
    - name: http
      protocol: TCP
      port: 80
      targetPort: 8080
  type: ClusterIP
```

This illustrative Service routes its port **80** to selected ready endpoints on port **8080**; it does not deploy a Pod or make an application listen. A Pod’s `containerPort` declaration is metadata, not a command that opens a listener. Named target ports must resolve against matching container port definitions. Selectors and readiness influence EndpointSlices; an empty/mismatched endpoint set can fail while DNS still resolves the Service name.

| Field / endpoint | Meaning |
|---|---|
| Application bind | Actual process listener inside Pod network namespace |
| containerPort | Declared container port metadata; useful for named references |
| targetPort | Endpoint port to which Service traffic is directed |
| Service port | Port clients use at Service IP/DNS |
| nodePort | Node-facing allocated port when that service type uses it |
| Ingress/Gateway listener | External implementation’s frontend; routes to a backend Service |

Typical path:

```text
client -> LB:443 -> ingress/gateway -> Service:80 -> ready PodIP:8080
```

TLS may terminate at the load balancer, ingress or application; each hop has its own protocol, identity and timeout. Some implementations route directly to Pod endpoints rather than literally forwarding through the ClusterIP; reason from the deployed data plane. A ClusterIP normally belongs to the cluster virtual service network and is not directly reachable from an arbitrary laptop. `kubectl port-forward` is an authenticated debugging tunnel, not evidence that the production ingress path works.

Read-only diagnostic examples, requiring your configured cluster access:

```bash
kubectl get service web -o yaml
kubectl get endpointslices -l kubernetes.io/service-name=web
kubectl get pods -l app=web -o wide
kubectl get networkpolicy
```

Service DNS is commonly provided by CoreDNS through the cluster DNS Service on UDP/TCP 53; check actual configuration. NetworkPolicy requires a supporting network implementation. With standard policy semantics, selected ingress/egress policies are additive; once isolated in a direction, a Pod needs an allowed flow in that direction. If both ends are isolated, source egress and destination ingress must allow the flow. Policies do not create Services, DNS records or listeners, and translation/policy ordering can be implementation-specific.

CNI supplies Pod network connectivity/IP management; kube-proxy or another service data plane implements Service behavior; ingress handles application routing. An eBPF implementation may replace parts of kube-proxy. Overlay encapsulation, VPC-routed Pods, service meshes and encrypted tunnels have different routes, overhead and required endpoints. Consult the actual CNI/mesh/provider’s documentation rather than opening a universal “Kubernetes port list.”

## AWS: requests, replies and two separate connections

Example architecture:

```text
user:ephemeral -> ALB frontend:443
ALB private-address:ephemeral -> application:8080
application:ephemeral -> database:5432
```

The load balancer terminates/re-originates connections in this example; the target’s peer is the ALB side of its connection, not necessarily the original user socket. Application HTTP forwarded-header handling is a separate trust decision. Health checks can use another configured port/path/protocol and need their own valid path.

| Boundary | Example least-privilege intent |
|---|---|
| Public ALB security group | Inbound TCP 443 from intended clients; outbound required target/health endpoints |
| App security group | Inbound app/health ports from the ALB security group where that reference is supported; database egress as required |
| Database security group | Inbound TCP 5432 from application security group where supported; no blanket public access |
| Network ACLs | Allow required request and response tuples in each traversed subnet; account for effective ephemeral ports |
| Routes | Required forward and return targets; security groups cannot repair missing routes |

This is a design example, not a deployable security policy. Security-group references have topology/support constraints and do not mean “copy the other group’s rules.” Inspect actual associations, endpoint policies and provider service behavior. Use [VPC guide](../../../03-aws-cloud-engineering/vpc-networking/README.md) for routing context.

A public-subnet workload ordinarily needs appropriate public addressing, an Internet Gateway route and policy/listener to receive internet traffic. A private IPv4 subnet can initiate internet traffic through a correctly placed NAT gateway and routes. A NAT gateway is not a general unsolicited inbound path. For IPv6, an egress-only Internet Gateway can support outbound-only internet connectivity without IPv4-style NAT, subject to design/support.

Interface VPC endpoints create private service connectivity through endpoint interfaces, DNS and security groups for supported services; endpoint policies and application IAM still matter. Gateway endpoints for supported services use routing mechanisms. A private DNS answer alone does not prove the endpoint is reachable or authorized. Peering is nontransitive; VPN/Transit Gateway connectivity needs explicit routes and nonoverlapping address planning. Hybrid DNS requires a resolver/forwarding design as well as IP connectivity.

## Trace a failure by layer

1. Record source environment/namespace, hostname, resolved IP family, transport and destination port.
2. Confirm the process actually listens on that namespace’s intended address/port.
3. Inspect container mapping or Service selector/targetPort/EndpointSlices.
4. Confirm routes, network policy, host/cloud filtering and return path.
5. Inspect NAT/source-port capacity and MTU if connections stall intermittently.
6. Distinguish transport success from TLS identity and HTTP/proxy/upstream errors.
7. Compare application, ingress/LB and Flow Log evidence at matching timestamps; Flow Logs contain metadata, not packet payload or a complete application trace.

**Worked case:** frontend 443 is healthy but requests return a gateway error. The Service forwards 80→8080 while the app listens on 8000. Identify the mismatch using endpoint/listener configuration, then align the workload and Service through the normal reviewed deployment process. Opening more public ports does not repair this mismatch.

**Boundary case:** an app answers from inside the Pod at loopback but not via Pod IP. Inspect bind address first. A successful local response did not traverse the Pod interface, Service, ingress or cloud policy.

## Exercises

- Draw request/reply five-tuples for user→ALB, ALB→app and app→database.
- Explain why EXPOSE 8080 and containerPort 8080 do not start a listener.
- Diagnose a Service with DNS but zero ready endpoints.
- Explain why a successful port-forward is insufficient to close an ingress incident.
- Compare security groups, NACLs and NetworkPolicy, including direction and state behavior.

[Ports](05-computer-network-ports.md) · [Coverage review](../NETWORKING-COVERAGE.md) · [Networking index](../README.md)

## References and research status

[Docker port publishing](https://docs.docker.com/engine/network/port-publishing/), [Kubernetes Services](https://kubernetes.io/docs/concepts/services-networking/service/), [NetworkPolicy](https://kubernetes.io/docs/concepts/services-networking/network-policies/), [Kubernetes ports](https://kubernetes.io/docs/reference/networking/ports-and-protocols/), [AWS security groups](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-security-groups.html), [NACLs](https://docs.aws.amazon.com/vpc/latest/userguide/vpc-network-acls.html). Relevant fetch attempts on2026-12-10 were blocked by proxy tunnel403. No cloud resources, containers or cluster changes were executed for this update; examples are instructional.

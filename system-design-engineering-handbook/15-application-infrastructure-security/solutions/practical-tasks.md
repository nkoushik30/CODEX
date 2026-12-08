# Application and Infrastructure Security practical task solutions

1. **Solution:** Bound size/type, store outside web root, scan safely, isolate parser and authorize access to uploaded object.
2. **Solution:** Validate schema/length, parameterize queries, apply rate limits and bound CPU/memory/decompression.
3. **Solution:** Use short-lived federated credentials, secret scanning, protected environments and least privilege.
4. **Solution:** Use minimal pinned image, nonroot user, read-only filesystem, dropped capabilities and resource limits.
5. **Solution:** Restrict ingress/egress by service identity, private endpoints and explicit destination allowlists.
6. **Solution:** Pin/verify packages, scan SBOM, validate provenance and plan emergency patch response.
7. **Solution:** Scope principal/resource/actions, separate deploy/runtime roles and detect wildcard privilege.
8. **Solution:** Use metadata protections, hop limits and outbound controls; avoid SSRF paths to credentials.
9. **Solution:** Capture actor/action/resource/outcome, protect integrity, restrict access and set retention.
10. **Solution:** Triage exploitability/exposure, patch or mitigate, verify deployment and communicate risk.
11. **Solution:** Cover control plane, build system, secrets, network, storage, backup and privileged operators.
12. **Solution:** Run negative authorization tests, image/dependency scans and configuration checks in CI and staging.

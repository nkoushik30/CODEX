# Interview Preparation

## Answer structure

For a technical scenario: clarify scope and impact; state assumptions; describe normal operation; identify evidence; explain prioritized risk; give prevention, detection and response actions; call out limitations; finish with ownership and validation. Do not claim certainty unsupported by evidence.

## Foundation questions

1. **How do confidentiality, integrity and availability differ?** They are security objectives for preventing disclosure, unauthorized change and loss of access; a control may support one or more, with trade-offs.
2. **Threat vs vulnerability vs risk?** A threat can cause harm, a vulnerability is a weakness, and risk combines likelihood and impact in context; controls modify risk.
3. **Why is least privilege useful?** It limits what an account or service can access if misused, while requiring review of operational needs.
4. **What does defense in depth mean?** Independent, layered measures reduce reliance on one control and include prevention, detection and recovery.
5. **What is a trust boundary?** A point where data or authority moves between components with different assumptions or privileges.

## Scenario practice

- Repeated failed sign-ins followed by success: preserve identity logs, correlate device/location/session context, verify with account owner through trusted channel, revoke sessions if evidence supports compromise, then remediate cause.
- Public cloud storage discovery: validate scope using approved configuration evidence, restrict access promptly, preserve audit records, assess actual access and exposed data, follow legal/notification process.
- Vulnerable dependency in a production service: identify affected versions and exposure, compare exploit evidence and business impact, patch or mitigate, validate regression, record residual risk.
- Suspicious endpoint alert: follow playbook, establish scope, isolate if justified, preserve telemetry, correlate identity/network events, remediate and recover from known-good state.
- CI pipeline uses static long-lived credentials: rotate affected secrets, inspect usage, migrate to short-lived workload identity, restrict permissions, audit artifacts and logs.

## Portfolio and mock interview

Present a sanitized project with problem statement, architecture, scope, decision log, reproducible synthetic evidence, controls, limitations, outcome and next steps. Explain what you personally did. Never include customer data, credentials or unauthorized findings. Use chapters 32 and 31 for domain-specific practice.

# Design Monitoring and Operations practical task solutions

1. **Solution:** Specify event, good/total criteria, measurement source, aggregation window, exclusions and owner.
2. **Solution:** Calculate error budget from eligible time and define burn alerts/rollout policy; state exact window and scope.
3. **Solution:** Use fast and slow burn rates to detect urgent budget consumption and sustained degradation without paging on noise.
4. **Solution:** Show user journey RED metrics, dependency/service health, saturation, deploy markers and links to traces/logs.
5. **Solution:** Page only on urgent user impact with owner, runbook, severity, deduplication and recovery signal.
6. **Solution:** Include symptom, impact, safe diagnostics, mitigation, escalation, rollback and verification; avoid destructive commands.
7. **Solution:** Use readiness/liveness carefully, synthetic user-path checks and canary comparison with stop criteria.
8. **Solution:** Propagate trace context and stable request IDs; avoid secrets/PII in spans and control cardinality.
9. **Solution:** Remove unbounded identifiers from metric labels; use logs/traces with access and retention limits.
10. **Solution:** Document timeline, impact, contributing conditions, detection gaps and owner-backed actions without blame.
11. **Solution:** Alert on projected exhaustion and saturation before customer impact; test that thresholds map to action.
12. **Solution:** Track actionable page rate, missed incidents, duplicate/noise and time-to-detect; tune with on-call feedback.

# Deployment Reliability practical task solutions

1. **Solution:** Specify artifact promotion, validation, shadow/canary percentage, observation window and rollback trigger.
2. **Solution:** Compare user-facing error, latency, quality/safety and resource/cost by cohort with minimum samples.
3. **Solution:** Use expand/migrate/contract with backward-compatible app versions and reversible checkpoints.
4. **Solution:** Separate process liveness/readiness from end-to-end synthetic correctness and dependency startup.
5. **Solution:** Ensure old/new replicas and migration jobs fit quota and avoid synchronized cold-start overload.
6. **Solution:** Identify code/config/data changes safe to revert and forward-fix-only cases; preserve state compatibility.
7. **Solution:** Bind release to image/artifact digest, config, dependencies, approvals and provenance.
8. **Solution:** Force health gate/traffic shift failure in staging and verify automatic halt/rollback and alert.
9. **Solution:** Use owner/expiry, safe default and migration plan; avoid hidden long-lived branching.
10. **Solution:** Use compatible contracts, readiness gates and explicit dependency order; avoid all-at-once assumptions.
11. **Solution:** Compare baseline and canary with deploy marker, user SLIs, saturation and model quality/safety.
12. **Solution:** Track rollback, incidents, time-to-restore and recurring causes; improve test/release process.

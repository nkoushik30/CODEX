# Chaos Engineering practical task solutions

1. **Solution:** Name expected user-visible SLI, injected fault, blast radius, control and recovery time before experiment.
2. **Solution:** Start in isolated/staging or small cohort, exclude critical windows and define explicit stop conditions.
3. **Solution:** Inject bounded delay and verify deadlines, concurrency bounds, fallback and recovery.
4. **Solution:** Drain/remove one failure domain and validate capacity, routing, data integrity and alerts.
5. **Solution:** Restore isolated sample and confirm application consistency, permissions and measured recovery objective.
6. **Solution:** Choose user-facing success/latency/error metric and baseline confidence for expected operation.
7. **Solution:** Provide independent operator mechanism and verify it stops experiment promptly.
8. **Solution:** Coordinate roles, communications, runbooks, observers and evidence without production surprise.
9. **Solution:** Stop safely, preserve telemetry, restore service and map control assumptions that failed.
10. **Solution:** Prioritize experiments tied to known risk and measurable hypothesis; randomization only with safeguards.
11. **Solution:** Verify experiment itself can be stopped and recovery does not depend on injected component.
12. **Solution:** Assign action owner/deadline, update architecture/runbooks and rerun regression experiment.

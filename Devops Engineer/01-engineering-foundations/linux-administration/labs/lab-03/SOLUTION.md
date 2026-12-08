# Lab 03 — Solution notes

The diagnosis should begin with status and logs, then inspect the resolved unit and application config. A representative root cause could be a port value outside the service's valid range or a malformed config; it must be derived from the observed evidence, not assumed. Validate config, make a narrow edit, reload systemd only if the unit changed, restart once, and verify service state, socket bind address and application health independently.

If the service exits with a nonzero status, inspect the journal around that exact start time. If it runs but remote clients cannot reach it, inspect its bind interface and then local/network firewalls and routes. Preserve a copy/diff before repair. Remove only the lab unit/process and confirm it is inactive and absent from the listener table. Actual output depends on Linux distribution and unit configuration.

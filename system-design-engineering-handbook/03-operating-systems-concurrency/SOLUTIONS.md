# Phase 3 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Expected occupancy is `95 × 0.12 = 11.4`, close to 12, and variability can produce significant queueing. Bound the service's pending work and allow a smaller pool of callers or a fast rejection threshold based on latency measurements. The time to borrow a connection must fit the residual request deadline. In a shutdown test stop admission, let active calls finish up to the deadline, cancel remaining work where safe and verify no lock or connection is retained.

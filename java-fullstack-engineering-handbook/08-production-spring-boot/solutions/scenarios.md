# Production Spring Boot scenario solutions

## Scenario 1

Restrict and secure only required endpoints; validate network/auth boundary.
## Scenario 2

Decouple liveness from transient dependencies; readiness can remove instance from traffic while recovery proceeds.
## Scenario 3

Configure drain grace, stop new traffic, bound in-flight operations and test transactional completion.
## Scenario 4

Use expand/contract rollout and support overlapping application versions.
## Scenario 5

Separate probe meanings and avoid restart loops for external dependency failure.

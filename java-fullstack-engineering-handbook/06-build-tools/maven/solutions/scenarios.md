# Maven scenario solutions

## Scenario 1

Pin the wrapper, JDK and plugin versions, inspect effective POM/settings and rerun from a clean checkout.
## Scenario 2

Replace the range with a fixed tested release and record the dependency tree/SBOM.
## Scenario 3

Do not commit the secret; rotate it if exposed, use managed settings/secret injection and restrict repository access.
## Scenario 4

Inspect dependency mediation and tree, choose a compatible version intentionally, and run integration/compatibility tests.
## Scenario 5

Pin all inputs, normalize timestamps where supported, control repositories and compare build provenance/SBOM before claiming reproducibility.

# Professional Python practice solutions

1. Record the supported interpreter and create/use one virtual environment consistently.
2. Build a wheel or selected artifact, install it without the source tree on import path, then import and run tests.
3. Use a source package directory, separate tests and examples, and one documented build config.
4. Declare the dependency in pyproject metadata and verify install in an empty environment.
5. Requirements files may lock a job environment. Explain platform and resolver assumptions.
6. Inject a fake implementing the storage contract and assert output and selected calls.
7. Use disposable local data with deterministic teardown. Keep cloud calls separately gated.
8. Pin tool versions, use one configuration, and run on all changed source files.
9. Parse once at startup, validate the value and avoid printing secret values in errors.
10. Store immutable run metadata and test the record is sufficient to reproduce the synthetic configuration.

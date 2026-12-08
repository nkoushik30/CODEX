# Professional Python development

A Python project should make its supported runtime, dependencies, tests and configuration reviewable. Use an isolated virtual environment for development and invoke its interpreter explicitly in automation. Record the Python version and choose one environment creation path. `pip` installs Python distributions. Conda can manage packages and environment libraries. Document which tool owns the environment and test creation from a clean state.

Declare project metadata and build configuration in `pyproject.toml`. Runtime dependencies belong with the project. Requirements files can capture a resolved install set for a particular job. Keep direct dependencies and version constraints maintainable and review how they resolve transitives. Build and install the artifact into a clean environment to verify layout and dependencies. A `src/` project layout helps tests avoid accidentally importing an uninstalled working tree.

Keep package modules, tests, examples and configuration separate. Use unit tests for deterministic behavior and integration tests for component boundaries. Mocks can replace network or storage edges, but assert behavior that callers rely on rather than duplicating every internal call. Select `unittest` or `pytest` consistently. Format and lint with configured tools such as Ruff. Run checks before focused Git commits and review changes that update dependencies or configuration.

Validate environment variables and files when the program starts. Define precedence among defaults, environment and configuration. Keep credentials in a protected runtime source. Do not commit or log them. Reproducible ML experiments additionally record code revision, interpreter and dependency resolution, seeds, data version and configuration. A fixed seed improves repeatability for deterministic algorithms but does not make every asynchronous or numerical execution bit-identical.

The adjacent exception lab passes four tests on Python 3.12. A separate [installable project](lab/package-demo/README.md) includes `pyproject.toml`, `requirements-dev.txt`, a `src/` package, environment-driven validated configuration, a mockable data edge, and a seeded sample experiment. Five tests pass; a wheel builds, installs into a separate target directory and runs with `python -m professional_ml`. This verifies one local packaging path. Conda, pytest/Ruff commands and cross-platform or bit-identical numerical reproducibility were not exercised.

## Sources

[Python virtual environments](https://docs.python.org/3.12/library/venv.html) · [Python packaging guide](https://packaging.python.org/en/latest/guides/writing-pyproject-toml/) · [pip requirements files](https://pip.pypa.io/en/stable/reference/requirements-file-format/) · [Python unittest](https://docs.python.org/3.12/library/unittest.html) · [pytest fixtures](https://docs.pytest.org/en/stable/explanation/fixtures.html)

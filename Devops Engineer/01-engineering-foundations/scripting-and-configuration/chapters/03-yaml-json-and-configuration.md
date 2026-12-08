# YAML, JSON and configuration engineering

**Priority:** P0 · **Prerequisites:** data types, shell and application configuration. **Goal:** write unambiguous, validated configuration and keep secrets separate from ordinary settings.

## Data formats

JSON represents objects, arrays, strings, numbers, booleans and null with strict syntax. It is widely interoperable and has no comments in the standard format. YAML supports mappings, sequences, scalars, anchors/aliases and multiple document forms; indentation is structural and parser behavior can vary by YAML version. TOML and INI are also used for settings. Choose based on tooling, schema support and operator readability.

A syntactically valid document may be semantically invalid. Validate required fields, types, ranges, enum values, unknown-key policy and cross-field constraints against the application's schema. Quote strings that may be parsed ambiguously, such as values resembling booleans, numbers or dates. Avoid YAML features (anchors, implicit types, custom tags) when they reduce portability or make review difficult.

## Configuration lifecycle

Separate defaults, environment-specific configuration and secret values. Define precedence explicitly (for example command-line override > environment variable > config file > default) and validate at startup. Fail fast for invalid required settings. Configuration should be version-controlled when nonsecret and reviewed for change impact. Keep credentials in a managed secrets system or short-lived identity flow; environment variables can still leak through process inspection, crash dumps and logs.

Mounting a Kubernetes Secret or reading a file does not automatically make access safe; enforce least privilege and encryption/rotation. Never commit `.env` with real values. Provide a sample file containing placeholders only.

## Parsing safely

Treat configuration as untrusted input when sourced from users, repositories or external systems. Set size/depth limits where parser supports them. Do not enable arbitrary object construction/custom tags for untrusted YAML. Validate paths and URLs before use. Avoid string interpolation into shell or SQL. Preserve types when converting YAML to JSON and test conversion for null, booleans, number-like strings, Unicode and nested arrays.

## Example JSON configuration

```json
{
  "service": {"name": "worker", "port": 8080},
  "features": {"dry_run": true},
  "model": {"provider": "example", "max_output_tokens": 500}
}
```

A schema should require `service.port` to be an integer in the allowed range and constrain provider/model names. The sample contains no credentials. Do not silently use 0 as a default when it could mean a real value or disable a safety limit.

## Practical tasks

1. Define a JSON Schema or equivalent validator for service configuration; test missing keys, invalid type, range and unknown values.
2. Convert YAML to JSON using a safe parser and verify type equivalence for ambiguous scalars.
3. Build explicit config precedence and test that secrets never appear in logs or committed sample files.
4. Add a schema version and migration for a renamed field while preserving backwards compatibility during rollout.

## Troubleshooting

- **YAML parse succeeds but app rejects:** syntax is valid; inspect application schema/types and semantic constraints.
- **Boolean parsed from string-like value:** quote explicitly and test the actual parser/version.
- **Works locally, fails in CI:** compare config precedence, environment and working directory.
- **Secret appears in logs:** rotate it, restrict logs, remove value printing and use a secret provider.
- **Old config breaks new release:** provide schema migration/default strategy and staged rollout.

## References

[JSON RFC 8259](https://www.rfc-editor.org/rfc/rfc8259), [YAML 1.2.2 specification](https://yaml.org/spec/1.2.2/), [TOML](https://toml.io/en/), and [OWASP Secrets Management Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Secrets_Management_Cheat_Sheet.html). Sources could not be fetched because of HTTP tunnel 403; parser behavior depends on the installed library/version.

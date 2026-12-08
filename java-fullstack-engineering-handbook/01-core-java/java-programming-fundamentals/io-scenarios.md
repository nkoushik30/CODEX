# Java text and I/O scenarios

Use synthetic files and no production data. Compare with the [reference outcomes](solutions/io-scenarios.md) after exercise.

1. **Encoding mismatch.** A shipment producer changes from UTF-8 to a legacy code page. The reader reports readable but changed SKU labels. Decide explicit encoding, strict failure and rollout evidence. Verify malformed bytes and Unicode samples.
2. **Customer label truncation.** One store allows 32 characters, while the upload enforces 32 bytes. Define independent unit and display policies. Test ASCII, supplementary code points and a combining sequence.
3. **Invisible field loss.** A TSV intake using default `split` loses a blank final count, and the operator cannot distinguish malformed width from explicit absence. Design field-count and empty-value validation with deterministic error categories.
4. **Command wrapper masks failure.** A shell pipeline always exits successfully while `ShipmentCli` reports malformed input. Explain how to capture component statuses safely and prove stdout doesn't contain a success summary.
5. **Oversized line incident.** A single long record triggers memory pressure before validation. Design and test bounded decoded lines and total input bytes while preserving ownership of files and pipe streams. Include early stop and reporting behavior.

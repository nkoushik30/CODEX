# Validation report

Validation performed on 2026-12-07 against generated files in this directory.

| Check | Result |
|---|---:|
| Roadmap phases indexed | 14 |
| Generated Markdown files | 59 |
| Phase guides | 4 |
| Phase 1 topic guides | 4 |
| Phase 2 introductory topic guides | 5 |
| Phase 3 introductory topic guides | 4 |
| Local labs and independent solution files | 5 each |
| Scenario cases with solution notes | 20 |
| Broken relative Markdown links | 0 |
| Shell syntax checks (`bash -n`) | 1 passed |
| AWS resources provisioned | 0 |
| Runtime checks claimed | 0 |
| Complete phases | 0 |
| Missing/incomplete phases | 14 (Phases 1–4 partial; Phases 5–14 not generated) |

The Markdown checker confirmed that local link targets exist. The shell syntax check passed for `01-engineering-foundations/linux-administration/examples/host-inventory.sh`; the script was not run against a target host. Remote URLs, Mermaid rendering, and product-specific examples were not validated. See [generation manifest](GENERATION-MANIFEST.md) for remaining coverage and next planned file.

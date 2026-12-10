# Command Cheat Sheet — Defensive and Read-Only Examples

These are illustrative local inspection commands. Paths and flags vary by platform. Do not execute against systems outside your authority. No commands were run during generation.

| Purpose | Example | Interpretation / caution |
|---|---|---|
| Read existing packet capture | `tcpdump -r sample.pcap -nn` | Reads a file; packet captures may contain sensitive data. |
| Query DNS | `dig example.com` | Uses configured resolver; results depend on resolver/cache. |
| Inspect local TLS certificate | `openssl x509 -in cert.pem -noout -subject -issuer -dates` | Shows identity and validity metadata; does not validate full application configuration. |
| Hash a local file | `sha256sum sample.bin` | Hash is an integrity identifier, not proof that content is benign. |
| Linux permissions | `stat -c '%A %U:%G %n' -- ./file` | Inspect only owned/authorized paths; review ACLs and mount options too. |
| Linux listening sockets | `ss -lntup` | Requires privileges for some process details; compare with approved baseline. |
| Linux system journal | `journalctl --since '1 hour ago'` | Time range and available logs vary; preserve original evidence. |
| Windows event query | `Get-WinEvent -LogName Security -MaxEvents 20` | Requires access rights; event coverage depends on audit policy and retention. |
| Windows service inventory | `Get-Service` | Inventory view; validate service configuration and permissions separately. |
| HTTP response headers | `curl -I https://example.com` | Sends a request to destination; use only approved services. |
| Local file inventory | `find ./sample -type f -print` | Scope to a lab directory and review results before processing. |

## Safer command habits

Prefer read-only commands, explicit paths, sample data and captured output. Avoid piping untrusted content to shells, running downloaded scripts, or exposing tokens in terminal history. Confirm scope, data sensitivity and cleanup before collecting.

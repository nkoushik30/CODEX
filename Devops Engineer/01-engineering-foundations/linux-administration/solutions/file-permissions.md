# File permissions task solution notes

## Shared directory

Create the test directory with a dedicated owner/group and mode such as `2770` so owner and group can traverse/write while others cannot; the SGID bit causes group inheritance on typical Linux filesystems. If group members need predictable access despite their individual umask, add a default ACL with the minimum required entries and inspect its mask using `getfacl`. Test new files and subdirectories as each identity. Delete the test users/group and directory only after confirming the paths are the lab's.

## Service access

Use a service-owned read-only config file, e.g. owner `root`, group `worker`, mode `0640` only if the service legitimately belongs to that group; use a dedicated secret mechanism for sensitive content rather than broad operator access. Create a cache directory owned by the service account with mode `0750` or narrower according to collaborators. Grant operator log access through a dedicated log group or a named ACL on the log path, while ensuring parent traversal and ACL mask. Verify denied write-to-config and denied world access as well as intended read/write operations. Record current owner/mode/ACL before change and restore from that record for rollback.

Exact modes depend on the workload's users, groups, logging architecture, secrets and policy; the table is an example, not a universal production prescription.

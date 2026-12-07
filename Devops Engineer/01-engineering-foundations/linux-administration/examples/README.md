# Linux administration examples

## Read-only host inventory

Run `./host-inventory.sh` in a learning VM. It reports OS/kernel identity, current user, filesystem capacity, memory and listening sockets using standard inspection commands. It makes no configuration changes and does not require root for most output. Some fields can reveal host details, so avoid publishing its output from a sensitive system.

The wrapper handles missing commands and continues when an inspection command fails. A production inventory agent should use structured output, explicit platform support, privacy controls and centralized access policy.

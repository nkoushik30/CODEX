# Linux users, groups and service accounts

**Priority:** P0 · **Prerequisites:** file permissions and process identity. **Goal:** manage human and workload identities with least privilege and diagnose identity-related access failures.

## Identity records

Linux processes carry numeric user IDs (UIDs) and group IDs (GIDs); names are a human-readable mapping. The local `/etc/passwd` file commonly maps login name, UID, primary GID, descriptive fields, home directory and shell. Password hashes are normally stored in a protected shadow database such as `/etc/shadow`, not the passwd entry. `/etc/group` maps group names/GIDs and supplementary member lists. Name Service Switch (NSS) can also resolve identities from LDAP, SSSD or other sources, so a local file alone may not show the complete identity database. `getent passwd NAME` and `getent group NAME` query configured NSS sources.

A process has real, effective, saved and filesystem IDs, plus supplementary groups and potentially Linux capabilities. Permission checks use process credentials, not simply the username typed in a terminal. A long-running process usually keeps the credentials it had at start; editing group membership does not retroactively change that process. Inspect a process's status/groups as permitted, or restart it through the approved service workflow.

## Primary and supplementary groups

A user has a primary group and may belong to supplementary groups. New files typically use the process's effective group, influenced by directory SGID behavior and ACLs. `id USER` displays identity and groups. `groups USER` is a convenient summary but may resolve differently through NSS. Check active process credentials when service behavior contradicts a new group assignment.

## Account lifecycle commands

`useradd` creates an account, `usermod` changes attributes/group membership, `userdel` removes an account (and optionally home data), `groupadd/groupdel` manage groups, and `passwd` changes password state. Flags/defaults vary by distribution; read the installed man page and local policy before use. Account deletion can leave files owned by a now-unmapped numeric UID. Never run recursive home deletion without confirming exact path and backup/retention requirements.

```bash
getent passwd service-user
id service-user
getent group app-runtime
sudo useradd --system --home-dir /nonexistent --shell /usr/sbin/nologin app-worker
sudo usermod -aG app-runtime app-worker
```

Illustrative only: system-account flags, nologin path and policy differ. `-aG` appends supplementary groups; omitting `-a` while specifying `-G` can replace the supplementary group list. Verify with `id` after changes. Changes do not automatically update already-running processes.

## Service accounts

A workload should normally run under a dedicated nonhuman identity with no interactive login, a controlled home/state path, minimal groups and only the required capabilities. Avoid sharing one service account among unrelated workloads because attribution and containment become difficult. Prefer managed workload identity or short-lived credentials for external systems; local account identity does not itself provide AWS permissions.

System services may use systemd directives such as `User=`, `Group=`, `SupplementaryGroups=` and sandbox settings. Validate the unit configuration and filesystem access before restarting. Container UID/GID mapping may differ from host identities; numeric ownership on mounted volumes can be surprising. Test access from the actual workload namespace/user.

## Privilege elevation and PAM

`sudo` delegates selected commands under policy and records activity according to configuration. Grant command-scoped privilege rather than broad unrestricted access when possible. Use `visudo` or the distribution's supported policy tooling to validate changes; syntax errors can lock out administrators. Pluggable Authentication Modules (PAM) provide configurable authentication/account/session policy for many services. A change to PAM, NSS or sudo policy can affect login for the whole host and requires a safe rollback/access path.

## Troubleshooting identity failures

1. Identify the actual process and namespace; do not assume the interactive user's identity.
2. Inspect numeric UID/GID, primary and supplementary groups (`id`, `/proc/PID/status` when allowed).
3. Resolve the identity through NSS (`getent`) and inspect local source files only as one layer.
4. Check parent path permissions and ACLs (`namei -l`, `getfacl`).
5. Check service unit identity, container UID mapping, mount ownership, SELinux/AppArmor and capabilities.
6. Apply a narrow change, restart only if necessary, and verify allowed and denied operations.

Common failures include user exists locally but NSS returns another identity; service process still has old groups; account shell/home differs from expected; group list was replaced instead of appended; mounted file ownership uses numeric IDs; sudoers/PAM syntax denies all access.

## Practical task 1 — Guided service account

In a disposable VM, create a noninteractive service account, dedicated group and state directory. Grant only required access; verify it cannot read a protected unrelated fixture and cannot log in interactively. Run a harmless command as that identity, inspect UID/GID, then remove the test account and files safely.

## Practical task 2 — Independent group-access incident

A service newly added to `app-readers` still receives permission denied. Diagnose the running process identity, NSS group resolution, service restart state, path traversal, ACL and container mount mapping. Deliver a root-cause note and a reversible fix; do not grant `sudo` or world access.

## Security and production notes

Disable or lock unused human accounts per policy; keep break-glass access managed and audited. Do not share passwords or SSH private keys. Avoid direct edits to identity databases while management tools are available. Make account lifecycle auditable and remove credentials at offboarding. Protect `/etc/shadow`, SSH authorized keys, sudo policy and identity-provider configuration. A no-login shell is one control, not complete isolation; process capabilities, filesystem access and network policy still matter.

## Assessment

1. Why are UIDs/GIDs numeric even when commands display names?
2. What is the difference between primary and supplementary groups?
3. Why might a service not see a group added moments ago?
4. What can NSS change about `getent` results?
5. Why must `usermod -aG` include append semantics?
6. What risk does a shared service account create?
7. Why is a no-login shell not sufficient by itself?
8. How can container volumes create ownership surprises?
9. Why should sudo policy be edited with validation tooling?
10. What cleanup risk exists when deleting an account with files left behind?

## Key notes

- Kernel permission checks use numeric process credentials.
- Names are resolved through NSS, which may be remote.
- Processes retain credentials from their start context.
- Primary group and supplementary group behavior differ.
- `usermod -aG` appends; `-G` without append can replace membership.
- Account tool defaults vary; consult local manual pages.
- Service identities should be dedicated, noninteractive and least privileged.
- A shell setting is not full process isolation.
- Numeric UID/GID mapping matters across containers and mounts.
- Sudo grants should be narrow and auditable.
- PAM/NSS changes can impact all logins.
- Account deletion can leave files with unmapped numeric ownership.
- Validate access as the real process identity.
- Do not store cloud credentials in local account files or command lines.
- Keep a safe recovery path when changing authentication policy.

## References and research status

[Linux `useradd(8)`](https://man7.org/linux/man-pages/man8/useradd.8.html), [`usermod(8)`](https://man7.org/linux/man-pages/man8/usermod.8.html), [`passwd(5)`](https://man7.org/linux/man-pages/man5/passwd.5.html), [`group(5)`](https://man7.org/linux/man-pages/man5/group.5.html), [sudo manual](https://www.sudo.ws/docs/man/). Network access returned HTTP tunnel 403; confirm flags and policy with the installed distribution documentation.

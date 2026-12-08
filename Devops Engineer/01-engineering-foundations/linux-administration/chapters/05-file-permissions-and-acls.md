# Linux file permissions, ownership and ACLs

**Priority:** P0 · **Prerequisites:** users/groups and filesystem paths. **Goal:** explain why a process can or cannot access a path and apply the narrowest permission change.

## Discretionary access control

Linux discretionary access control (DAC) associates an inode with an owner user ID, owner group ID and permission bits. For ordinary access, the kernel compares the process's credentials with the file's owner/group/other categories, then checks requested operations. Capabilities and security modules can add checks; DAC bits are not the entire security model. A process running as root has broad privilege, subject to capabilities, namespaces, mounts and other policy.

For regular files, read means contents can be read, write means contents can be modified, and execute means the file may be executed (subject to format, mount and policy). For directories, read permits listing names, write permits creating/removing/renaming directory entries when combined with required permissions, and execute means traversal/search by name. A user may need execute on every parent directory even when the final file is readable. Deleting a file is primarily controlled by its parent directory, not the file's write bit; sticky-bit and ACL rules can further constrain it.

The permission check uses owner bits if the process identity matches the inode owner; otherwise group bits if a matching group applies; otherwise other bits. Filesystems, ACLs, supplementary groups and capabilities affect the complete result. Use `id`, `stat`, `namei` and ACL tools to inspect rather than guessing.

## Symbolic and octal notation

Each read/write/execute bit has value 4/2/1. A triplet sums for owner, group and other. `0640` means owner read/write, group read, other no access. A leading zero documents that this is a permission mode; special bits occupy a higher octal digit. `0750` is owner rwx, group rx, other none. The displayed first character from `ls -l` is file type, followed by permission symbols; it is not itself one of the three classes.

`chmod` changes mode bits. Symbolic form (`u`, `g`, `o`, `a`, `+`, `-`, `=`) can express a narrow change, such as `chmod g-w file`; numeric form replaces all ordinary bits. Verify with `stat -c '%A %a %U:%G %n' PATH` and `ls -ld PATH`. `chmod -R` traverses a tree and can destroy executable/data distinctions; inspect a file list and test on a copy before recursive changes.

```bash
chmod 0640 app.conf
chmod u+x deploy.sh
stat -c '%A %a %U:%G %n' app.conf
```

Illustrative output for a file owned by user `alice`, group `app`:

```text
-rw-r----- 640 alice:app app.conf
```

This indicates owner read/write, group read and no access through the other class. It does not prove which identity a service uses or whether ACLs/SELinux/mount policy permit access.

## Ownership and groups

`chown USER:GROUP PATH` changes owner and optionally group; `chgrp GROUP PATH` changes group. Changing ownership can alter application behavior and may be restricted on some filesystems. Use explicit paths, verify the service's actual identity, and avoid `chown -R` on broad/system paths. A process can have primary and supplementary groups; check them with `id USER` or `/proc/PID/status` where permitted. A long-running process may need restart/re-exec to pick up group membership changes.

Shared directories commonly use a dedicated group and SGID directory bit so new children inherit the directory group. This reduces group drift but does not automatically grant group write; default ACLs or umask determine child mode.

## umask and creation modes

The process umask clears permission bits from the mode requested by the creating program. A typical `umask 022` yields files requested as 0666 becoming 0644 and directories requested as 0777 becoming 0755. The program's requested mode matters; executable files are not automatically created with execute bits by normal file creation. Inspect with `umask -S` or `umask` in the relevant shell/process. A cron/service manager may have a different umask. Do not set a permissive global umask to solve one application's access issue.

## Special mode bits

- **SUID (4000):** for executable files, the effective user identity can become the file owner at exec time, subject to filesystem/kernel/security rules. It increases privilege and must be audited. Linux generally ignores SUID on scripts; do not rely on it for script security.
- **SGID (2000):** on an executable, can set effective group; on a directory, commonly causes new children to inherit the directory's group. Verify platform/filesystem semantics.
- **Sticky bit (1000):** on a shared writable directory, limits deletion/rename of entries to the file owner, directory owner or privileged user. `/tmp` commonly uses it.

Uppercase `S`/`T` in `ls -l` can indicate a special bit set without the corresponding execute bit. A mode such as `4755` grants owner SUID and ordinary 755 permissions; never use it casually. Inspect special modes with `find PATH -perm /6000 -type f -ls` on a scoped filesystem and investigate each result.

## Access control lists

An ACL adds named-user and named-group entries beyond the owner/group/other mode triplets. `getfacl PATH` displays access ACL and optional default ACL; `setfacl` modifies them. The ACL mask limits effective permissions for named users/groups and the owning group; an entry may visually say `rwx` while the effective permission is narrower. `ls -l` group bits often represent the ACL mask when an extended ACL exists, not simply the owning group's entry.

A default ACL on a directory is inherited by newly created children, constrained by the creation mode supplied by the application. ACLs are useful for controlled sharing without changing a file's owner group, but they add complexity. Document them and inspect with `getfacl`; copying, archiving, syncing or moving across filesystems may preserve ACLs differently depending on tools/options.

```bash
getfacl -p /srv/app
setfacl -m u:observer:r-- /srv/app/logs/current.log
getfacl -p /srv/app/logs/current.log
```

The example grants a named user read permission on one file; it does not grant traversal to parent directories. Confirm the user can reach the file and that the ACL mask includes read. Remove the added entry with `setfacl -x u:observer PATH` when no longer needed.

## Permission decision flow

```mermaid
flowchart TD
  A[Process requests path operation] --> B{Can traverse every parent directory?}
  B -- No --> D[Deny: inspect x bits and ACLs]
  B -- Yes --> C{Identity matches owner, group or ACL entry?}
  C --> E[Select applicable mode/ACL permissions]
  E --> F{Requested operation allowed after ACL mask and policy?}
  F -- No --> G[Check DAC, ACL, capabilities, mount and security policy]
  F -- Yes --> H[Access may proceed]
```

The kernel can still deny access after DAC/ACL checks due to read-only mounts, SELinux/AppArmor, namespaces, immutable attributes or application-level policy. Conversely, root/capabilities may bypass some DAC restrictions. Interpret this diagram as a troubleshooting model, not a complete kernel algorithm for every filesystem/security module.

## SSH and service account examples

SSH private keys should be readable only by their owner; OpenSSH may reject overly broad private-key permissions. A common local configuration is `chmod 700 ~/.ssh` and `chmod 600 ~/.ssh/id_ed25519`, but validate against the installed client and organization's policy. Do not make private keys group-readable for convenience.

For an application service, prefer a dedicated account and group-owned data paths. Grant only required traversal/read/write access. Keep executable code read-only to the service when possible; isolate writable cache/temp/data directories. Test as the service identity rather than as root. Logs may require append access through group/ACL policy or a logging service.

## Systematic diagnosis

1. Confirm the exact process identity (`id`, service unit, `/proc/PID/status` groups).
2. Walk every path component using `namei -l PATH` and check directory traversal.
3. Inspect owner, mode, ACL and mask with `stat`/`getfacl`.
4. Check mount flags, read-only state, SELinux/AppArmor denials, container UID mapping and capabilities.
5. Compare a working path and failed path, then make the narrowest change.
6. Test as the real service user and verify both allowed and denied operations.

Representative error `Permission denied` is not enough to identify which component denied access. An ACL mask, missing parent traversal, service sandbox or read-only mount can produce the same visible symptom.

## Practical task 1 — Guided shared directory

In a temporary directory, create a dedicated group, two test users if permitted, and a shared directory owned by that group. Apply owner/group mode, SGID, and a default ACL only if needed. Test create/read/write as both intended users and a third user. Capture `id`, `stat`, `namei`, `getfacl` and umask. Remove temporary users/group and directory after the exercise.

## Practical task 2 — Independent service access

A service running as `worker` must read `/srv/model/config.json` and write under `/srv/model/cache`, while operators can read logs. Design owner/group/mode/ACL settings that give the service no write access to config, operators no access to secrets, and no world access. Deliver a permissions table, commands on a disposable copy, positive/negative tests and rollback. Do not modify `/srv` on a production host.

## Common mistakes

1. **Using `chmod 777`:** hides the identity/path issue and grants broad access. Identify the actual service user and narrow the grant.
2. **Checking only the final file:** parent directories also need traversal; inspect the full path.
3. **Assuming group bits are the full ACL:** an ACL mask may limit effective permissions; inspect `getfacl`.
4. **Recursive ownership changes without scope:** can break package/service ownership; preview paths and preserve backups.
5. **Assuming file write allows deletion:** parent directory controls namespace changes, with sticky/ACL rules.
6. **Ignoring umask:** scheduled/service processes may create files with different permissions than an interactive shell.
7. **Treating root as proof:** root may bypass DAC but not all security layers; test as the workload identity.
8. **Using SUID scripts:** unsafe and not a portable privilege design; use narrowly scoped helpers/capabilities/service APIs.
9. **Adding ACL but forgetting parent traversal:** named user still cannot reach the target.
10. **Changing permissions before capturing state:** loses evidence of the original owner/mode/ACL; record first.

## Key notes for revision

- DAC evaluates owner/group/other and may be supplemented by ACLs and security modules.
- Read/write/execute mean different things on files and directories.
- Directory execute is path traversal; parent components matter.
- `0640` means owner rw, group r, other none.
- `chmod` changes mode; `chown` changes owner/group; `chgrp` changes group.
- umask clears requested creation bits; it does not grant permissions.
- SGID directories help group inheritance; default ACLs can shape child access.
- SUID changes effective identity for applicable executables and is high risk.
- Sticky directories constrain deletion/rename, not file reading.
- ACL masks can limit named/group effective permissions.
- `stat`, `namei -l`, `getfacl`, and `id` answer different diagnostic questions.
- File deletion is generally governed by parent directory permissions.
- Root/capabilities do not necessarily bypass SELinux/AppArmor or read-only mounts.
- Test as the service identity, not only as an administrator.
- Keep credentials, model artifacts and logs scoped to least privilege.

## References and research status

Official references: [GNU Coreutils file permissions](https://www.gnu.org/software/coreutils/manual/html_node/File-permissions.html), Linux [`chmod(2)`](https://man7.org/linux/man-pages/man2/chmod.2.html), [`acl(5)`](https://man7.org/linux/man-pages/man5/acl.5.html), [`umask(2)`](https://man7.org/linux/man-pages/man2/umask.2.html), and [OpenSSH `ssh(1)`](https://man.openbsd.org/ssh). External sources returned HTTP tunnel 403 in this generation pass; check the local distribution documentation and verify version-specific semantics.

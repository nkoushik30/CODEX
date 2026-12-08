# Linux filesystems, mounts and storage troubleshooting

**Priority:** P0 · **Prerequisites:** Linux paths, devices and permissions. **Goal:** understand how devices become mounted filesystems and diagnose capacity/access failures without risking data.

## Filesystem hierarchy and path model

Linux presents one directory tree rooted at `/`. Common conventions place configuration under `/etc`, variable state/logs under `/var`, user files under `/home`, runtime state under `/run`, kernel/process views under `/proc` and `/sys`, and device nodes under `/dev`; distributions and containers vary. A path resolves component by component, and each parent directory needs traversal permission.

A filesystem organizes names, metadata and data blocks on storage. A directory entry maps a name to inode-like metadata; implementation differs by filesystem. Hard links commonly reference the same inode; symbolic links contain a path and can cross filesystem boundaries. A mount attaches a filesystem at a directory, hiding its former contents while mounted.

## Capacity: blocks, inodes and open-unlinked files

`df -hT` reports filesystem capacity/type; `df -i` reports inode use. `du -xhd1 PATH` estimates reachable directory use without crossing filesystems on supported implementations. Results can differ due to sparse files, reserved blocks, metadata, snapshots, mount boundaries, permissions and deleted-but-open files. A process holding an unlinked file descriptor keeps storage allocated until it closes the descriptor.

```bash
df -hT
df -i
findmnt -T /var/log
lsblk -f
```

Use command variants supported by the distribution. Do not delete unfamiliar paths in `/var`, `/var/lib` or container storage as a quick fix; identify the owning service and use its cleanup/rotation process.

## Devices, partitions and mounts

Storage may be physical, cloud-backed, virtual, loop or device-mapper. A partition table describes ranges; a filesystem is created on a partition or whole device; then it is mounted. `lsblk -f` shows block-device relationships and filesystem metadata; `blkid` identifies signatures; `findmnt` shows sources and mount options. Formatting, partitioning, `mkfs`, `wipefs` and `dd` can irreversibly destroy data. Never use them without verified device identity, a tested backup and an approved plan.

`/etc/fstab` defines persistent mounts. Prefer stable UUIDs to assuming device names stay fixed. A malformed entry can complicate boot. Validate changes in a recovery-capable lab; use `findmnt --verify` where supported. Options such as `ro`, `noexec`, `nodev` and `nosuid` affect security and compatibility.

## LVM and cloud storage

Logical Volume Manager layers physical volumes, volume groups and logical volumes for flexible allocation. Filesystem and volume resizing are separate operations; grow/shrink sequence depends on filesystem and direction. Shrinking can require unmounting and can destroy data if ordered incorrectly. Back up and follow the exact filesystem's documented procedure.

Expanding an AWS EBS volume does not necessarily expand the guest partition/filesystem automatically. Cloud volume modification and guest OS growth are distinct steps. NFS/EFS introduces network latency, identity mapping and mount-helper concerns. EBS is block storage; S3 is accessed through object APIs and is not a POSIX block filesystem. Select from access pattern, latency, sharing and recovery needs.

## Safe troubleshooting sequence

1. Identify affected mount and workload impact; don't run repair tools on production without change control.
2. Inspect `findmnt`, `df -hT`, `df -i`, `lsblk -f` and relevant kernel/journal messages.
3. Determine whether the problem is bytes, inodes, read-only state, device mapping, I/O latency or permissions.
4. Compare `du` with `df`; check mount boundaries, snapshots and deleted-open files (`lsof +L1` if installed).
5. For latency, inspect device and process I/O metrics and correlate them with workload.
6. Record device identity and backup/restore status before resize or repair.
7. Apply one approved action and verify mount state and application behavior.

| Symptom | Evidence | Caution |
|---|---|---|
| `df` full but `du` lower | Deleted-open files, reserved blocks, snapshots, mounts | Don't truncate arbitrary logs or kill unknown processes |
| Cannot create files despite free bytes | `df -i`, inode-heavy directories | Clean only identified disposable entries |
| Mount becomes read-only | `findmnt`, kernel I/O/filesystem errors | May be protective; don't remount rw blindly |
| Device name changed after reboot | UUID, `lsblk -f`, fstab | Confirm exact source before changing mount config |
| High I/O wait | Device latency/queue, process I/O, cloud metrics | More capacity may not fix hot files/concurrency |

## Practical tasks

### Guided: capacity investigation

In a temporary directory, create a few disposable files. Observe `df`, `du` and inode counts, remove only those files and verify recovery. Explain what each command measures. Optionally, in a disposable VM, hold an unlinked file open and observe why `df` remains high until the descriptor closes; do not do this on shared hosts.

### Independent: mount review

Review sample fstab and `lsblk`/`findmnt` output. Identify source UUID, mountpoint, filesystem, options, boot dependency and failure mode. Deliver a safe validation and rollback procedure. Do not run `mkfs`, partition, resize or mount changes on real data.

## Security and production practice

Use least privilege for device access and mounts. Apply encryption as required and preserve key availability for recovery. Restrict `nosuid`, `nodev` and `noexec` where compatible. Monitor bytes, inodes, mount state, latency, queue depth and errors. Test backup restore. In cloud systems, account for volume, IOPS, throughput, snapshot and transfer pricing.

## Key notes for revision

- A mount overlays a path; unmounting reveals prior contents.
- `df` reports filesystem allocation; `du` walks reachable files.
- Inodes can exhaust before bytes do.
- Deleted-open files remain allocated until closed.
- UUIDs are safer than assumed device names for persistent mounts.
- A block device is not a filesystem or mount.
- LVM and filesystem resize are distinct layers.
- EBS expansion may require guest partition/filesystem growth.
- S3 object storage is not block storage.
- Read-only remount may indicate an I/O/filesystem fault.
- Destructive disk commands need verified identity and tested backups.
- Check filesystem type and exact tool support before resize.
- Monitor IOPS/latency, not only capacity.
- `findmnt`, `lsblk`, `df`, `du` answer different questions.
- Restore testing is required to trust backups.

## References and research status

Linux [`mount(8)`](https://man7.org/linux/man-pages/man8/mount.8.html), [`fstab(5)`](https://man7.org/linux/man-pages/man5/fstab.5.html), [`lsblk(8)`](https://man7.org/linux/man-pages/man8/lsblk.8.html), [LVM documentation](https://sourceware.org/lvm2/), [AWS EBS User Guide](https://docs.aws.amazon.com/ebs/latest/userguide/). Sources could not be fetched in this pass due to HTTP tunnel 403; verify current distribution/AWS procedures before applying them.

"""Build the revised PDF edition. It never runs the educational examples."""
from pathlib import Path
from urllib.parse import quote
import subprocess, re, json, importlib.util
from pypdf import PdfReader, PdfWriter
BASE=Path(__file__).resolve().parent
ROOT=BASE.parent
REPO=ROOT.parent
BUILD=ROOT/'build-v2'
BUILD.mkdir(exist_ok=True)
# Load only source definitions from the first generator, not its PDF-production loop.
old=(BASE/'course_data.py').read_text()
namespace={'__file__':str(BASE/'course_data.py')}
exec(compile(old,str(BASE/'course_data.py'),'exec'),namespace)
PHASES=namespace['PHASES']; SCENARIOS=namespace['SCENARIOS']; PROJECTS=namespace['PROJECTS']; CAPSTONES=namespace['CAPSTONES']; CAPSTONE_DETAILS=namespace['CAPSTONE_DETAILS']

SRC={
3:['01-engineering-foundations/linux-administration/chapters/06-users-groups-and-accounts.md','01-engineering-foundations/linux-administration/chapters/05-file-permissions-and-acls.md'],
4:['01-engineering-foundations/linux-administration/chapters/04-processes-signals-and-services.md'],
5:['01-engineering-foundations/linux-administration/chapters/07-filesystems-and-storage.md'],
6:['01-engineering-foundations/networking/chapters/'+x for x in ['06-computer-network-fundamentals.md','01-ip-addressing-and-routing.md','02-dns-tcp-http-and-tls.md','03-network-diagnostic-tools.md','04-firewalls-nat-and-proxies.md','07-cloud-container-network-paths.md']],
7:['01-engineering-foundations/scripting-and-configuration/chapters/'+x for x in ['01-bash-safe-scripting.md','02-python-automation.md','03-yaml-json-and-configuration.md']]+['01-engineering-foundations/git-and-github/chapters/01-git-internals-and-workflows.md'],
8:['01-engineering-foundations/linux-administration/chapters/08-logging-and-journald.md','02-application-fundamentals/apis-configuration-and-health/chapters/02-health-checks-and-runtime-configuration.md'],
9:['02-application-fundamentals/web-data-and-caching/chapters/01-reverse-proxies-and-data-stores.md','02-application-fundamentals/distributed-systems-and-resilience/chapters/01-timeouts-retries-and-idempotency.md'],
10:['02-application-fundamentals/distributed-systems-and-resilience/chapters/02-circuit-breakers-and-bulkheads.md']}

DIAGRAMS={
1:['Application|Shell and libraries|System call boundary|Linux kernel|Hardware or virtual devices'],
2:['Shell expansion|Process arguments|Standard streams and pipes|VFS and inodes|Filesystem blocks'],
3:['Identity and groups|sudo or PAM|Mode bits and ACL|SELinux or AppArmor|Protected resource'],
4:['Firmware and bootloader|Kernel and initramfs|systemd target graph|Service process|User-facing endpoint'],
5:['Application path|Mounted filesystem|LVM or partition|Linux block device|EBS or physical media'],
6:['DNS answer|Client route|VPC and security group|Host firewall and socket|Application protocol'],
7:['Reviewed source|Ansible or script|Scoped identity|Target host|Verification and rollback'],
8:['User symptom|Metric or trace|Service logs|Host and cgroup evidence|Corrective action'],
9:['AWS control plane|EC2 guest Linux|Container runtime|Pod or service|CloudWatch and backups'],
10:['SLO and change|Deployment and capacity|Backup and failover|Incident command|Postmortem actions']}

def draw_diagram(n):
 nodes=DIAGRAMS[n][0].split('|')
 dot=['digraph G {','graph [rankdir=TB, bgcolor="white", margin=0.15, nodesep=0.22, ranksep=0.24];','node [shape=box, style="rounded,filled", fillcolor="#e9f3f4", color="#0c6475", fontname="DejaVu Sans", fontsize=12, width=3.6, margin="0.18,0.10"];','edge [color="#0c6475", penwidth=1.3, arrowsize=0.7];']
 for i,x in enumerate(nodes):dot.append(f'n{i} [label="{x}"];')
 for i in range(len(nodes)-1):dot.append(f'n{i} -> n{i+1};')
 dot.append('}')
 out=BUILD/f'phase-{n:02d}-architecture.pdf'
 subprocess.run(['dot','-Tpdf','-o',str(out)],input='\n'.join(dot),text=True,check=True)
 return out

def ref_block(n):
 refs=[('Linux kernel administration guide','https://docs.kernel.org/admin-guide/index.html'),('Linux man-pages','https://man7.org/linux/man-pages/'),('Ubuntu Server guide','https://ubuntu.com/server/docs/') ] if n==1 else PHASES[n]['refs']
 return '\n'.join(f'- [{label}]({url})' for label,url in refs)

def clean_existing(md,source_path):
 md=re.sub(r'```mermaid\n.*?```','',md,flags=re.S)
 md=md.replace('Process: 1234 ExecStart=/usr/local/bin/example --config /etc/example.yml (code=exited, status=2)','Process: 1234 ExecStart=/usr/local/bin/example\n         --config /etc/example.yml\n         (code=exited, status=2)')
 md=re.sub(r'^# .*?\n','',md,count=1)
 md=re.sub(r'^\*\*Priority:.*?\n','',md,flags=re.M)
 md=re.sub(r'^## References and research status.*','',md,flags=re.S|re.M)
 def link_target(match):
  target=match.group(2)
  if target.startswith(('http://','https://','#','mailto:')):return match.group(0)
  resolved=(source_path.parent/target).resolve()
  try:relative=resolved.relative_to(REPO)
  except ValueError:return match.group(0)
  return f'[{match.group(1)}](https://github.com/nkoushik30/CODEX/blob/main/{quote(str(relative))})'
 md=re.sub(r'\[([^\]]+)\]\(([^)]+)\)',link_target,md)
 # Move source subheadings one level down within the phase chapter.
 md=re.sub(r'^(#{2,5}) ',lambda m:'#'+m.group(1)+' ',md,flags=re.M)
 return md.strip()

def cover(n,title,days):
 phase=f'PHASE {n:02d}' if n else 'COMPLETE HANDBOOK'
 return rf'''\begin{{titlepage}}
\pagecolor{{white}}
\vspace*{{28mm}}
{{\sffamily\color{{marine}}\Large FIELD EDITION 2026 \hfill {phase}\par}}
\vspace{{24mm}}
{{\sffamily\bfseries\color{{ink}}\fontsize{{31}}{{37}}\selectfont Linux for Cloud\\Operations Engineering\par}}
\vspace{{12mm}}
{{\sffamily\color{{marine}}\fontsize{{17}}{{22}}\selectfont {title}\par}}
\vfill
\noindent\color{{marine}}\rule{{\linewidth}}{{1.4pt}}\\[5mm]
{{\sffamily\large A practical course for headless Linux servers and AWS operations\par}}
{{\sffamily\normalsize 60-day study program \quad | \quad {days} \quad | \quad Ubuntu Server LTS and Amazon Linux 2023\par}}
\vspace{{13mm}}
{{\sffamily\small Source and example status: diagrams and commands are educational; illustrative evidence is explicitly labeled.\par}}
\end{{titlepage}}
'''

def exercises(n,topic,one,two):
 return f'''### Lab A — {topic}: observe and explain

**Objective and level:** Beginner; 25–40 minutes. **Prerequisites:** a disposable Ubuntu Server LTS VM, a non-root account, and a snapshot. **Tools:** the commands in this section. Do not use a production host.

1. Read each command and predict which layer it observes. Record the expected input, output stream and privilege level.
2. {one}
3. Capture a time-stamped observation. Write what the evidence establishes and what it does not establish.
4. Compare the result with the theory, then restore or remove only objects created in the lab.

**Common error:** mistaking a plausible command output for proof that the whole service works. **Recovery:** revert the lab snapshot or restore the saved configuration if the result differs from your prediction.

### Lab B — {topic}: diagnose a change

**Objective and level:** Intermediate; 45–60 minutes. **Prerequisites:** Lab A and a separate lab snapshot. **Tools:** the same read-only commands plus the relevant service or configuration validator.

1. State a failure hypothesis and an alternative. Predict an observation that would distinguish them.
2. {two}
3. Write a corrective change, its approval boundary and a rollback procedure before applying it in the disposable lab.
4. Re-run the original observation, check service health, and clean up the lab state.

**Expected outcome:** a short incident note with evidence, causal reasoning, corrective action and recovery verification. All example output in this book is illustrative, not captured from this environment.
'''

PHASE1_CASES=[
 ('Wrong CPU architecture','An ARM64 guest returns Exec format error for an x86-64 binary.','Compare uname -m with file on the binary.','Deploy a matching build or choose a compatible VM image; verify the service starts and responds.'),
 ('Volatile service state','Files under /run/app disappear after reboot.','Identify the mounted filesystem and the service data path.','Move persistent state under /var/lib with approved ownership and backup; reboot the lab to verify.'),
 ('PATH mismatch','A scheduled job cannot find an executable that works interactively.','Compare the scheduler environment and command -v result.','Use an explicit trusted path and minimal environment, then verify the next run.'),
 ('Kernel version change','After reboot uname -r differs, while /etc/os-release is the same.','Separate active kernel from user-space release.','Review boot and package history, reproduce in staging and roll back only through the approved process.'),
 ('Inventory contradiction','Hostname resolves to an old IP although the VM interface has a new address.','Compare local interface state and DNS or hosts resolution.','Correct the responsible record or local override and verify from another client.')]

def scenario_section(n):
 out=['## Production diagnosis workshop','All five cases below are **fictional training scenarios**. Their evidence is illustrative. For each, preserve the first failing observation, identify a discriminating test, and verify the user-facing result after mitigation.']
 cases=SCENARIOS[n] if n>1 else PHASE1_CASES
 for i,(name,evidence,hint,solution) in enumerate(cases,1):
  out.append(f'''### Case {i}: {name}

**Symptom and evidence:** {evidence} This evidence is synthetic. **Initial hypotheses:** a change at the named layer, a dependency failure, or an observation taken from the wrong host. **Discriminating check:** {hint}

**Resolution path:** {solution} Avoid a broad restart or policy change until the evidence supports it. **Rollback:** restore the previous known-good configuration or image if the targeted repair causes a regression. **Verification:** repeat the failing action, check logs and resource metrics, and confirm that the original user impact has ended. **Prevention:** add the missing inventory, validation, monitoring or change-control check to the runbook.
''')
 return '\n'.join(out)

def interview(n):
 topics=PHASES[n]['topics'] if n>1 else [('Linux distribution','The distribution combines a kernel with user-space tools and release policy.','','',''),('System call','A system call is a controlled entry into kernel services.','','',''),('Virtual machine','A VM runs a guest kernel on virtualized hardware.','','',''),('Shell','A shell parses commands and starts processes.','','',''),('Filesystem','A filesystem maps names to metadata and data.','','','')]
 out=['## Interview and self-assessment']
 for i,(title,theory,commands,*_) in enumerate(topics):
  out += [f'**Q{2*i+1}. Explain {title.lower()} to a new operator.** {theory}',f'**Q{2*i+2}. How would you investigate a failure involving {title.lower()}?** Start with a read-only observation, identify the relevant boundary, compare a second independent signal, choose the least disruptive correction, and repeat the user-facing check.']
 return '\n\n'.join(out)
PHASE1_MD=r'''
## 1.1 What a Linux server is

An operating system arbitrates hardware and provides processes, virtual memory, filesystems, networking and security boundaries. Linux is the kernel, not a complete server installation. Ubuntu Server, Debian, RHEL, Rocky Linux, Amazon Linux 2023 and Alpine combine that kernel with different packages, defaults and maintenance policies. A distribution choice is therefore an operational commitment: it determines update tooling, library compatibility, support lifetime and the vendor documentation you can rely on.

UNIX predates Linux and influenced its interfaces; Linux was developed separately. Portable shell scripts use the POSIX `sh` subset when they must run across UNIX-like systems, while Bash scripts can deliberately use arrays and `[[ ]]` when Bash is guaranteed. Windows Server serves many of the same workloads through a different kernel, service manager and access model. Avoid translating a Windows command literally into Linux operations without checking the underlying mechanism.

**Cloud example.** An EC2 instance launched from an Ubuntu AMI is still a guest Linux server. AWS maintains the physical host and hypervisor; the account owner remains responsible for users, packages, application configuration, guest firewall and data protection. An AMI is a regional launch image; its ID, publisher and architecture belong in an inventory. A tag saying “Ubuntu” is not enough to reproduce a host. Amazon Linux 2023 uses RPM and DNF, not APT. RHEL and Rocky also use RPM/DNF but differ in vendor support arrangements. Alpine uses musl libc and apk, making binary compatibility a real deployment concern.

**Worked decision.** A vendor supports its monitoring agent only on RHEL 9 x86-64. Choosing an ARM64 Ubuntu image because it is cheaper may make the agent impossible to run. Start with vendor requirements, then image support horizon, architecture, patch cadence and team recovery skills. Record the trade-off and the end-of-life date.

| Distribution | Package family | Common cloud consideration |
|:--|:--|:--|
| Ubuntu Server LTS / Debian | `.deb`, APT | Large package ecosystem; verify release and support window. |
| RHEL / Rocky Linux | RPM, DNF | Enterprise application compatibility; support terms differ. |
| Amazon Linux 2023 | RPM, DNF | AWS-focused image defaults and release lifecycle. |
| Alpine Linux | apk, musl | Small footprint; glibc binary assumptions need review. |

### Practice: image selection

In a disposable lab plan, compare two AMIs on region, release, publisher, CPU architecture and support horizon. Explain one reason to reject each. No EC2 resource needs to be launched for this exercise.

## 1.2 The execution path: user space to hardware

A shell is a user-space program. When it starts another program, the kernel creates or replaces a process image, assigns a process identifier, maps memory and schedules CPU time. A program may call a library such as libc; the library may invoke a system call to request privileged work. The system call boundary checks arguments and credentials before the kernel touches a filesystem, socket or device. This boundary is central to troubleshooting: an application error may originate in its own logic, a denied syscall, a filesystem, a driver or a virtual device.

Linux is called a monolithic kernel because core scheduling, virtual memory, VFS, network stack and many drivers execute in kernel space. Loadable modules can add functionality without rebuilding the entire kernel. A faulty kernel module can affect the whole machine, unlike a normal isolated process crash. CPU privilege modes keep ordinary processes from freely changing page tables or device state. An interrupt is asynchronous hardware or timer notification; a system call is a program's deliberate request. A context switch saves one task's execution state and restores another's so CPUs can share time among runnable work.

```text
Application request: write("/var/log/app.log")
  -> libc wrapper -> system call boundary -> credential check
  -> virtual filesystem -> mounted filesystem -> block layer
  -> virtual device driver -> cloud or physical storage
  <- result, byte count or errno
```

**Worked diagnosis.** “Cannot write log” is not a single failure. `EACCES` suggests credentials or traversal permissions; `ENOSPC` may mean blocks or inodes; `EROFS` suggests a read-only mount; `EIO` points toward a lower storage fault. Read the actual error, find the mount source and check only the layer implicated. A cloud volume being “healthy” does not establish that the guest filesystem has free inodes.

### Practice: trace and classify

Draw the path from a shell command reading `/etc/os-release` to the disk. Mark the privilege transition and the exact point where pathname permissions matter. Then classify a shell syntax error, a kernel panic, a missing mount and a network timeout by their first likely investigation layer.

## 1.3 Build a recovery-friendly learning lab

A physical installation runs Linux directly on hardware. A VM presents virtual hardware to a guest kernel; a Type 1 hypervisor runs on a host platform and a Type 2 desktop hypervisor runs within another OS. KVM supplies Linux virtualization facilities, and QEMU provides virtual devices or emulation. VirtualBox and VMware desktop tools are convenient for local study. WSL2 uses a real Linux kernel in a managed lightweight VM, but its integration and boot/device behavior differ from a conventional server. Use a conventional VM for boot, mount and systemd recovery practice.

**Lab setup.** Obtain a current Ubuntu Server LTS ISO from its publisher and verify the published checksum through a trusted channel. Allocate about two virtual CPUs, 4 GiB of RAM and a 25 GiB disk if the host can spare them. Install a minimal, headless server; create a named non-root administrator; update from signed repositories; record the network mode and take a snapshot. Attach a separate disposable virtual disk for future storage exercises. Keep a path to the VM console, because an SSH configuration mistake can remove remote access.

**Optional EC2 design only.** Select an AMI and instance type with matching x86-64 or ARM64 architecture. Restrict inbound SSH to a known source, use a key pair whose private half remains off the server, define a budget and record a termination plan. Compute, EBS storage and public IPv4 may incur charges. The book does not provision cloud resources. A snapshot of a local VM helps reverse a lab mistake; it is not a substitute for a tested application backup.

### Practice: recovery rehearsal

Document how to reach the console, restore the snapshot, recover from a bad network setting and identify the VM's attached disks. Do this before any later experiment changes boot or network configuration.

## 1.4 Shells, environment and streams

A terminal displays a session; Bash parses commands and starts processes. `sh` may be another shell implementation; Zsh has different interactive behavior. A login shell and interactive shell read different startup files. Bash commonly reads `/etc/profile` plus a user profile for login and `~/.bashrc` for interactive non-login sessions; inspect the target configuration rather than assuming every image is identical. Non-interactive scripts may see a small `PATH`, a different working directory and no aliases. `HOME` names the user's home and should not be presumed to equal `/root` after a privilege transition.

The shell searches `PATH` from left to right for a command without a slash. A writable directory early in `PATH` can cause an unintended executable to run. `type` understands builtins and functions; `command -v` checks command resolution in the current shell. `man` and `--help` expose syntax, though shell builtins may be documented under Bash help. An exit code of zero conventionally indicates success, while nonzero has command-specific meaning. Do not collapse all failures into the same interpretation.

File descriptors 0, 1 and 2 normally represent standard input, output and error. A pipeline connects stdout of one process to stdin of another; stderr remains separate unless redirected. This is why `grep pattern missing-file | wc -l` can print `0` while `grep` failed. Bash `set -o pipefail` changes the pipeline status to reveal a failed stage. Quoting an expansion preserves spaces; unquoted text may be split and globbed.

```bash
printf '%s\n' "$HOME" "$PATH"
type cd
command -v ls
man 1 ls
printf 'exit=%s\n' "$?"
```

These commands are examples for a disposable lab, not executed output. Predict which line names a shell builtin and which resolves to a file before running them. Never paste a command containing secrets into interactive history.

## 1.5 One filesystem tree, many storage sources

Linux pathnames begin at `/`. A mount attaches another filesystem to a directory, temporarily hiding any pre-existing contents beneath that mount point. Modern merged-`/usr` systems often link `/bin`, `/sbin` and `/lib` into `/usr`; inspect links on the running release. `/proc` and `/sys` expose kernel interfaces, not ordinary files on a persistent disk. `/dev` contains device nodes. `/run` is normally volatile runtime state. `/var` contains variable logs, caches and service state and is a common capacity risk.

| Path | Typical contents | Production consequence of careless changes |
|:--|:--|:--|
| `/etc` | Host and service configuration | A malformed file can prevent service startup or remote access. |
| `/boot` | Kernel and bootloader data | Full storage can block kernel updates and recovery. |
| `/usr` | Packaged programs and libraries | Manual edits can conflict with the package manager. |
| `/var` | Logs, spool, caches and persistent service state | Growth can exhaust capacity; deleting unknown state can lose data. |
| `/tmp` and `/run` | Temporary and runtime data | Contents may be cleared; do not keep durable application data here. |
| `/dev`, `/proc`, `/sys` | Device and kernel interfaces | Writes may change live device or kernel behavior. |
| `/home`, `/root` | Human and root account homes | Permissions protect credentials and administrative history. |
| `/opt`, `/srv` | Optional software and served data | Define ownership, update and backup policy. |
| `/mnt`, `/media` | Temporary and removable mounts | Confirm mount source before writing or deleting files. |

**Worked example.** An application is configured for `/data/uploads`. After reboot, `/data` exists as an ordinary directory but the EBS-backed mount failed. The application writes uploads to the root filesystem, filling it. `ls -ld /data` proves only that a directory exists. `findmnt -T /data` identifies whether the intended filesystem is mounted. Recovery requires stopping writes, preserving files written to the wrong location, repairing the mount and reconciling data.

## 1.6 Inventory as an evidence report

Inventory records a timestamped observation. `uname -r` reports the running kernel, whereas `/etc/os-release` reports the user-space distribution. `lscpu` and `lsmem` describe resources visible to the guest; they do not reveal the physical host's full hardware. `lsblk` maps block devices and mountpoints, while `df` reports filesystem usage. `hostnamectl` can show static and transient names. `uptime` is time since the running kernel booted. `who` and `w` summarize login sessions, not all possible access paths. `timedatectl` establishes timezone and synchronization context for log comparison.

```bash
cat /etc/os-release
uname -r; uname -m
hostnamectl
lscpu; lsmem
lsblk -o NAME,TYPE,SIZE,FSTYPE,MOUNTPOINTS
ip -brief address
uptime; date -Is; timedatectl
```

`lspci` and `lsusb` enumerate visible buses; a VM may expose few devices. `dmidecode` reads firmware tables and often requires privilege; it is not a billing or IAM source. `/proc/cpuinfo` and `/proc/meminfo` provide more detailed kernel views. Write an inventory with host identity, image provenance, collection time, CPU architecture and count, memory, storage topology, interface names, address scope, kernel and OS versions, uptime and open uncertainties. Keep internal addresses and serial numbers in an appropriately protected report.

### Phase 01 mini-project

Produce a one-page infrastructure inventory and a diagram from client to VM to disk. Annotate every fact with its command or image catalog source and time. Have a second learner reproduce two facts. State what changes after a reboot, disk resize or image replacement.
'''
PHASE2_MD=r'''
## 2.1 Names, metadata and safe file operations

The shell expands a glob before a command sees it. In a directory containing `a.log` and `b.log`, `rm *.log` receives two path arguments. Hidden names do not usually match `*`. An absolute pathname starts at `/`; a relative pathname is resolved against the current working directory. `.` means the current directory and `..` its parent. Before a recursive copy or deletion, use `pwd`, `realpath` and `ls -ld -- TARGET` to inspect the intended target. The `--` delimiter prevents a name beginning with `-` from being treated as an option on commands that support it.

An inode holds metadata and data references; a directory maps a name to an inode. `stat` exposes owner, mode, link count and timestamps. `mtime` changes when file content changes; `ctime` changes when inode metadata changes; `atime` tracks access subject to mount policy. `touch` can create a file or update timestamps, but should not be used as a substitute for inspecting a production change. `cp -a` attempts to preserve structure and metadata, while a cross-filesystem `mv` is effectively a copy followed by removal. Check free space and permissions before moving large service data.

```bash
pwd
ls -la -- /var/log
stat -- /etc/hosts
file -- /usr/bin/ssh
realpath -- ./config/app.conf
```

**Worked production case.** A deploy script runs from an unexpected working directory and copies `config/` to the wrong path. An absolute destination and a preflight `realpath` check remove ambiguity. A dry run should display resolved source and destination, and a post-copy checksum should validate the artifact.

## 2.2 Reading streams and comparing versions

`cat` prints a whole file and can flood a terminal; `less` pages through it and searches without requiring an editor. `head` and `tail` select ends, and `tail -f` follows a growing file but may lose track across rotation depending on invocation and replacement behavior. `nl` numbers lines for review. `wc -l` counts newline characters, which is not always identical to logical records if the last line lacks a newline. `sort | uniq -c` groups repeated adjacent lines; without sorting, identical entries separated by other lines remain separate. Sorting can be locale-dependent, so set a stable locale for repeatable reports.

`cut` extracts delimiter-separated fields but does not understand quoted CSV. `paste` and `join` combine records using their own ordering assumptions. `diff -u` shows context around line changes and is suitable for configuration review; `cmp` finds the first byte difference. `tee` both displays and saves a stream; be cautious with secret output. `tr` translates characters; `comm` compares two sorted inputs; `split` divides large files without understanding application record boundaries.

```bash
head -n 20 app.log
tail -n 50 app.log
LC_ALL=C sort events.txt | uniq -c | sort -nr
diff -u old.conf new.conf
```

**Illustrative input**, not observed output: `2026-12-14T09:00:00Z ERROR api status=503 request=abc`. An error count by text is useful triage but cannot establish whether every user request failed; log sampling, rotation and schema changes can all bias it.

## 2.3 Search deliberately

`grep -F` treats its pattern literally. `grep -E` interprets extended regular expressions. `^` and `$` anchor the start and end of a line; `[45]` matches one of two characters; `+` repeats one or more times in extended syntax. A recursive search can traverse secrets or large mounted trees, so restrict its root and exclude known generated directories. `find` asks live filesystem metadata questions such as type, size, mode and modification time. `locate` asks a periodically built database and may return a deleted path or omit a new one. `which` can miss shell builtins; `type` and `command -v` describe shell resolution.

```bash
grep -F 'ERROR' app.log
grep -n -E '^(WARN|ERROR)' app.log
find /var/log -type f -mtime -1
find /var/log -type f -size +100M
command -v nginx
```

`-mtime -1` means a 24-hour age bucket in `find`'s day-based evaluation, not “since local midnight.” For a time boundary, prefer a carefully chosen `-newermt` where supported. Never pass unreviewed `find` matches directly to `-delete` on a production host. Inspect the list, its mount boundaries and its owner first.

## 2.4 awk, sed and structured formats

`awk` reads records, splits fields and runs pattern-action rules. Its default whitespace field splitting is useful for simple logs but not a general CSV parser. `sed` applies stream edits; without `-i`, output goes to stdout, which makes review safer. `jq` parses JSON into typed values instead of matching braces with regular expressions. Several incompatible programs use the name `yq`; record which implementation and version a procedure requires. YAML indentation is semantic, so text replacement can silently change meaning.

**Five grep patterns** (synthetic `app.log`):

```bash
grep -F 'ERROR' app.log
grep -n -F 'timeout' app.log
grep -E '^(WARN|ERROR)' app.log
grep -E 'status=[45][0-9][0-9]' app.log
grep -v -F 'healthcheck' app.log
```

These respectively find literal severity, add line numbers, match two anchored severities, select an illustrative 4xx/5xx token, and omit health checks. Retain the raw log because a filter can hide relevant evidence.

**Five awk reports** (the CSV example is deliberately simple and unquoted):

```bash
awk '{print $1}' access.txt
awk '$3 >= 500 {print $1,$3}' access.txt
awk -F, 'NR>1 {count[$2]++} END {for (k in count) print k,count[k]}' simple.csv
awk 'NF < 3 {print NR,$0}' access.txt
awk 'END {print NR}' access.txt
```

The first extracts a field; the second compares a numeric status; the third counts a field; the fourth flags malformed short rows; the last counts input records. A real quoted CSV requires a CSV library.

**Five sed transformations:**

```bash
sed -n '1,20p' app.log
sed -n '/ERROR/p' app.log
sed 's/DEBUG/INFO/g' lab.conf
sed '/^#/d' lab.conf
sed -E 's/[[:space:]]+$//' lab.conf
```

The examples print a range, select matching lines, replace each match per line, omit comment lines, and trim trailing whitespace. Write a changed configuration to a new file, inspect `diff -u`, run its service-specific syntax check, then deploy under change control.

## 2.5 File descriptors, pipes and exit status

A process normally starts with descriptors 0 (stdin), 1 (stdout) and 2 (stderr). `>` replaces a file with stdout; `>>` appends; `<` supplies input. `2>` captures errors separately. In `command >out 2>&1`, stderr is duplicated to the already redirected stdout. In `command 2>&1 >out`, stderr still points to the original terminal because duplication happened first. A here document supplies multiple lines of input; quoting its delimiter prevents expansion. Command substitution `$(...)` captures stdout and strips trailing newlines. A subshell `( ... )` isolates directory and variable changes from the parent shell.

```bash
set -o pipefail
grep -F ERROR app.log | sort | uniq -c
printf '%s\n' "$value" > report.txt
command >stdout.txt 2>stderr.txt
```

Bash normally reports the exit status of the final pipeline command. `pipefail` makes an earlier failure visible, though the status still needs interpretation. `&&` runs the next command only after success; `||` runs it after failure. Do not use `A && B || C` as a universal if/else replacement because a failure in `B` also triggers `C`.

## 2.6 Links, archiving and editors

A hard link is another directory entry for the same inode and ordinarily cannot cross filesystems. A symbolic link stores a path; it can cross filesystems and become dangling. Deleting a pathname removes one link, but an open file descriptor can keep the inode and its blocks allocated until the process closes it. This explains one form of `df` versus `du` mismatch. `df -i` checks inode capacity separately from block capacity.

`tar` combines files and metadata in an archive; gzip, xz and zstd compress bytes. Inspect an untrusted archive with `tar -tf` before extracting it. Reject absolute paths, `..` traversal and suspicious links. `sha256sum` detects byte changes when the expected digest is trusted; a checksum from the same compromised download site is not proof of authenticity. Nano edits directly; Vim uses normal mode for navigation, insert mode for text and command mode for actions such as `:wq`. For system configuration, copy or version the original, edit a candidate and run a validator before replacing the live file.

```bash
stat file hardlink
df -i
tar -tf backup.tar
sha256sum backup.tar
```

### Phase 02 mini-project

Create a read-only report from synthetic HTTP and application logs. It must give the time range, status-class counts, top repeated errors, malformed record count, raw-file checksums and the exact parser assumptions. Test the report by hand against a five-line sample. Explain how rotation or missing records could change the conclusion.
'''
PHASE9_MD=r'''
## 9.1 Map the AWS responsibility boundary

An EC2 instance is a guest computer specified by an AMI, instance type, network placement, IAM instance profile and block devices. AWS operates the physical facilities and hypervisor; the account owner still controls the guest OS, application, identity and data. A healthy EC2 status check is evidence about a narrow layer, not proof that SSH, DNS or the application works. Start a diagnosis by naming the boundary: control plane, VPC path, guest network, host firewall, process listener, proxy or application.

A VPC route table determines where packets go. A security group is stateful filtering attached to an interface; a network ACL is a subnet-level filter with separate inbound and outbound rules. The Linux host can add nftables, ufw or firewalld policy. A connection timeout may occur at any of these layers. An authentication error, by contrast, proves the transport reached SSH and moves the investigation to user identity, key selection and daemon policy.

**Illustrative incident.** `ssh` times out to a public address, while EC2 system checks are green. Record the operator's current public source IP, confirm the instance's address and route, then review the security group source rule and NACL. Use SSM Session Manager or the serial console if available to inspect the host firewall and `ss -lntp`. Do not widen SSH to the entire internet simply to prove the path.

## 9.2 Provisioning, cloud-init and instance identity

An AMI provides the initial root filesystem and launch settings; user data can pass a cloud-init configuration that runs in stages during boot. Instance launch success does not mean bootstrap success. `cloud-init status --long`, its journal and output log reveal stage and command errors. Bootstrapping should be idempotent or, preferably, replaceable by a new instance from a corrected image. Treat a server manually repaired after a failed bootstrap as drift until its definition is updated.

The EC2 instance metadata service can provide temporary credentials for the attached IAM role. IMDSv2 uses a token exchange and should be preferred. The role's policy must permit only the necessary actions and resources. Static access keys in user data, AMIs or shell history are exposure risks. An `AccessDenied` response should be analyzed by caller identity, action, resource ARN, explicit denies and possible organization controls rather than solved by granting administrator access.

```bash
cloud-init status --long
journalctl -u cloud-init -b
aws sts get-caller-identity
```

These commands are examples; they were not executed. The AWS CLI command requires a configured identity and endpoint access. The output should be redacted before sharing.

## 9.3 EBS, EFS, S3 and operational telemetry

EBS is block storage attached to a guest in one Availability Zone. Growing its cloud volume does not necessarily grow the guest partition, LVM logical volume or filesystem. EFS is shared file storage over the network; latency, DNS, mount helper and identity mapping matter. S3 stores objects via an API and should not be assumed to have POSIX rename, locking or filesystem behavior. Choose by access pattern and recovery design, not only nominal capacity.

CloudWatch basic EC2 metrics do not include every guest metric. A guest agent can publish memory and filesystem measurements; its absence can leave a dashboard looking healthy while `/var` fills. Systems Manager can provide inventory and controlled remote execution without broad SSH exposure, but its instance role, agent and network endpoints are dependencies. CloudTrail records API activity, useful when a volume or security group was changed unexpectedly. A restore plan should include data, application version and encryption keys, then be rehearsed in isolation.

## 9.4 Reverse proxies and TLS

Nginx can terminate a client connection and proxy to an application socket. A 502 Bad Gateway means the proxy did not obtain a valid upstream response; possibilities include no listener, wrong port, protocol mismatch, premature close or resource exhaustion. Check `nginx -t`, proxy error log, `ss -lntp`, application unit and a direct local request to the upstream. A 502 is not repaired by blindly opening a firewall if the upstream binds to loopback as intended.

TLS certificates bind an identity to a public key through a trust chain and have validity dates. A broken renewal job, wrong certificate path or unsynchronized clock can cause an outage. Verify the certificate actually presented at the public endpoint, not only a file on disk. Keep the private key protected and plan a reload that preserves live traffic. Record certificate owner and alert before expiry.

## 9.5 Containers are Linux processes

A container shares the host kernel. Namespaces create separate views of processes, mounts and networking; cgroups account for and limit CPU, memory and I/O. A container image is a layered filesystem artifact with an entrypoint and metadata. A writable container layer is not a durable database location. Docker commonly uses a daemon; Podman supports a daemonless and rootless model. Rootless execution narrows some risks but does not make an untrusted image safe.

An image architecture must match the host or a supported emulation path. Pin a base image by an approved digest when reproducibility matters, scan dependencies and run with a non-root identity where possible. For a restart loop, inspect exit code, previous logs, entrypoint, environment and mounted volume permissions. A container killed at its cgroup memory limit may coexist with free host memory. Raising the restart count hides the symptom without correcting the failing process.

```text
Host kernel
  +-- namespaces: PID / mount / network / user views
  +-- cgroups: CPU / memory / I/O limits
  +-- container runtime: image layers + writable layer
  +-- process: application and its open descriptors
```

## 9.6 Kubernetes from the node outward

A Pod is one or more co-scheduled containers with shared network and storage context. A Deployment reconciles replicas; a Service gives a stable discovery and routing abstraction; an ingress layer may expose HTTP. Requests guide scheduling while limits constrain runtime. A readiness probe controls whether a Pod receives traffic, while a liveness probe can trigger restarts. A failing readiness probe is not always a process failure; its endpoint, dependency and timeout must be examined.

`DiskPressure` is a node condition tied to local storage thresholds. Image layers, container logs and ephemeral volumes are common contributors. Inspect node conditions, events, the container runtime storage path and workload ephemeral-storage settings. Deleting unknown runtime directories can corrupt the node. Cordon or drain only with a capacity and disruption plan. After cleanup or expansion, verify that the condition clears and replacement Pods schedule normally.

## 9.7 Infrastructure as code and change review

Terraform records desired cloud resources and compares them to provider state in a plan. A plan can reveal a destructive replacement, but it does not validate application compatibility or backup quality. State may contain secrets and needs protected, locked storage. A production plan should have a specific target environment, peer review, cost and security evaluation, a backup checkpoint and a rollback strategy. Manual cloud-console edits create drift unless reconciled into source.

### Phase 09 mini-project

Design a fictional web service on EC2 with a trusted AMI, scoped IAM role, security groups, EBS data volume, cloud-init or image bootstrap, reverse proxy, containerized application, metrics and backup. Draw the path from client DNS to application and the path from application to storage. Provide an SSH outage runbook and a container restart-loop runbook. No cloud resource is required.
'''
PHASE10_MD=r'''
## 10.1 Operate a server through its whole life

Production responsibility starts before a VM is created. An owner chooses the image and support window, defines application and data ownership, establishes a patch and access policy, configures monitoring and backups, and records how to replace the host. A deployed host should be reproducible from versioned source. A manual hotfix may restore service, but the desired-state definition must be corrected or the next replacement can reintroduce the defect.

A change plan names the target cohort, user impact, pre-change baseline, validation, rollback trigger and communication owner. Start with a canary where possible. If latency or error rate worsens, pause rollout and compare the exact artifact and configuration version. Decommissioning is an operational change too: retain required data, revoke credentials, remove DNS and monitoring, and verify no clients still depend on the host.

## 10.2 Recovery objectives make backups testable

Recovery point objective (RPO) is the maximum acceptable data loss measured back from an incident; recovery time objective (RTO) is the maximum acceptable time to restore service. An hourly backup can imply up to roughly one hour of data loss under ideal scheduling, but a failed backup or unreplicated write can make the actual RPO worse. A snapshot of a live database may be crash-consistent rather than application-consistent. Some systems require database-native backup or a coordinated quiesce.

A robust recovery design includes off-host copies, retention, encryption-key availability, access control and a restore runbook. Cross-account or cross-region copies may address threats beyond a single AZ. A successful snapshot API call is not a successful restore. Restore into an isolated environment, verify data integrity and application behavior, measure elapsed time, then update the runbook. If the key needed to decrypt a backup is lost, the backup may be unusable.

**Worked calculation.** If backups run at 00:00, 01:00 and 02:00 and an incident destroys primary data at 02:55, the last known good 02:00 backup leaves up to 55 minutes of loss. If detection takes 20 minutes and restore plus validation takes 70 minutes, the observed recovery time is 90 minutes. These are illustrative timings, not an actual exercise result.

## 10.3 Availability requires independent failure domains

Two application replicas behind a load balancer still share failure modes: one database, one IAM policy, one bad release, one DNS record or one exhausted account quota. Multi-AZ deployment reduces some infrastructure failures but does not protect against logical corruption or a fleet-wide configuration mistake. Health checks should represent useful service behavior without making a transient dependency failure trigger a destructive restart cascade.

Plan enough remaining capacity to carry traffic after one node or AZ fails. Test failover under representative load and observe latency, errors and data consistency. A quorum-based database may reject writes during a partition to protect consistency; the architecture must say which behavior it prefers. Error budgets connect measured service-level indicators (SLIs) to a service-level objective (SLO), making reliability trade-offs explicit.

## 10.4 Incident command and learning

During an incident, establish an incident commander, communications owner, technical responders and a timestamped decision log. State user impact before debating root cause. Preserve logs, metrics and deployment history. Form hypotheses, run checks that distinguish them, and apply the least disruptive mitigation. A restart may restore traffic while destroying evidence; it does not explain the mechanism. Communicate verified observations and uncertainty separately.

A postmortem reconstructs the timeline, contributing conditions and why detection or defenses failed. Avoid “human error” as a terminal explanation. Ask which interface, alert, review, default or rollback path made the action likely or made its impact large. Assign corrective actions with owners and verification methods. A runbook change that no one rehearses is not a strong preventive control.

## 10.5 How to study a published incident

Use the incident publisher's original postmortem. Record its date, affected service, timeline, explicitly stated root cause, contributing factors and mitigation. Do not infer internal architecture from a headline or retell an unverified anecdote as fact. Then build a separate **fictional analogue** and mark every invented detail. This edition's incident workshop remains fictional because direct access to original public reports was blocked in this environment; the research status is recorded in the repository manifest.

### Phase 10 mini-project

Prepare an operations readiness review for a fictional two-AZ service. Include an SLO, capacity and failover assumptions, backup and isolated restore procedure, patch canary, incident roles, stakeholder update template, a retirement plan and a list of unresolved risks. The five capstones following the main phases extend this review into design exercises.
'''

def phase_body(n):
 title='Linux Fundamentals, Architecture and Operating System Internals' if n==1 else PHASES[n]['title']
 lines=[f'# Phase {n:02d} — {title}',f'![]({draw_diagram(n)})',f'*Figure {n}.1 — A system boundary map. Read top to bottom when tracing a request; read bottom to top when isolating a failure.*']
 if n==1:lines += [PHASE1_MD,lab_cards(PHASE1_LABS,1)]
 elif n==2:lines += [PHASE2_MD,lab_cards(PHASE2_LABS,2)]
 else:
  lines.append('## Learning contract\n\nThis phase develops the mechanisms behind real operations work. Each section names the boundary, a read-only starting observation, two practical tasks and a recovery check. Commands are examples for a disposable lab; do not execute them on a production server without authorization.\n')
  for i,(name,theory,commands,lab1,lab2) in enumerate(PHASES[n]['topics'],1):
   lines.append(f'## {n}.{i} {name}\n\n{theory}\n\n**Inspection and example syntax**\n\n```bash\n{commands.replace("; ",chr(10))}\n```\n\n**Interpretation.** Identify which command observes the guest, which contacts a service or cloud API, and which can change state. On Ubuntu Server LTS, Amazon Linux 2023 and RHEL/Rocky, verify installed versions and file locations before using an example. A command returning zero does not by itself prove user-facing health.\n\n{exercises(n,name,lab1,lab2)}')
  if n in SRC:
   lines.append('## Extended field chapters\n\nThe following chapters adapt material already present in this repository. They add process models, command interpretation, diagrams, lab tasks and troubleshooting sequences to the core explanations above. References inside these chapters are reading targets unless explicitly marked as checked in the research log.\n')
   for src in SRC[n]:
    path=REPO/'Devops Engineer'/src
    lines.append(f'### Field chapter: {path.stem.replace("-"," ")}\n\n'+clean_existing(path.read_text(),path))
  if n==9:lines.append(PHASE9_MD)
  if n==10:lines.append(PHASE10_MD)
  lines.append('## Phase mini-project\n\n'+PROJECTS[n]+'\n\n**Deliverables:** architecture or process diagram; command plan; expected evidence marked illustrative; validation criteria; failure handling; rollback; and a written review of security and data risk.')
 lines.append(scenario_section(n))
 lines.append(interview(n))
 lines.append('## References and source status\n\nResearch date: 14 December 2026. Several direct documentation sites returned proxy 403; selected official source files on GitHub were accessible and are identified in the repository research log. The examples were not executed. Consult the target release manuals before a production change.\n\n'+ref_block(n))
 return '\n\n'.join(lines).replace('\\\\n','\\n')

def write_and_build(name,md,cover_title,phase_num=None,days='60-day course'):
 src=BUILD/(name+'.md');src.write_text(md)
 cover_path=BUILD/(name+'-cover.tex');cover_path.write_text(cover(phase_num,cover_title,days))
 out=BUILD/(name+'.pdf')
 cmd=['pandoc',str(src),'-f','markdown+raw_tex','-o',str(out),'--pdf-engine=xelatex','--template',str(BASE/'template.tex'),'--include-in-header',str(BASE/'header.tex'),'--include-before-body',str(cover_path),'--toc','--toc-depth=2','-V','documentclass=report','-V','papersize=a4','-V','geometry:margin=23mm','-V','geometry:headheight=15pt','-V','fontsize=11pt','-V','mainfont=DejaVu Serif','-V','sansfont=DejaVu Sans','-V','monofont=DejaVu Sans Mono','-V','linestretch=1.2','-V','colorlinks=true','-V','linkcolor=marine','-V','urlcolor=marine']
 subprocess.run(cmd,cwd=BUILD,check=True,stdout=subprocess.DEVNULL,stderr=(BUILD/(name+'.log')).open('w'))
 return out


def capstone_text():
 out=['## Five capstone design projects','These are extensive design and tabletop exercises. The 60-day schedule reserves time to begin them; completing implementation and a real restore or failover exercise may require additional supervised practice.']
 for i,((name,desc),(scope,deliver,accept)) in enumerate(zip(CAPSTONES,CAPSTONE_DETAILS),1):
  out.append(f'''### Capstone {i}: {name}

**Problem and outcome.** {desc}

**Scope and reasoning.** {scope}

**Artifacts.** {deliver}

**Failure exercise and acceptance.** {accept}

**Review questions.** What assumption is least certain? Which user-facing SLI shows failure first? Which observation distinguishes the two leading hypotheses? Who authorizes mitigation? Which check proves the recovered system can serve real work?''')
 return '\n\n'.join(out)

# Replace the main block above with the command-line runner below in future editions;
# it is kept above for a simple phase-only build when invoked directly.
def full_build():
 phase_md={n:phase_body(n)+(('\n\n'+capstone_text()) if n==10 else '') for n in range(1,11)}
 phase_outputs={}
 for n in range(1,11):
  title='Linux Fundamentals, Architecture and Operating System Internals' if n==1 else PHASES[n]['title']
  days='Days 1–4' if n==1 else 'Days '+PHASES[n]['days']
  out=write_and_build(f'phase-{n:02d}',phase_md[n],title,n,days)
  phase_outputs[n]=out
  print('phase',n,len(PdfReader(out).pages),flush=True)
 handbook=write_and_build('complete-handbook','\n\n'.join(phase_md[n] for n in range(1,11)),'Complete Beginner-to-Advanced Practical Handbook',None,'60-day course')
 print('handbook',len(PdfReader(handbook).pages),flush=True)
 return phase_outputs,handbook


def section_page(reader,needle):
 # The first four pages are the cover and consolidated contents; headings there
 # are index entries, not the chapter locations used by the daily schedule.
 for i,p in enumerate(reader.pages[4:],5):
  text=re.sub(r'[^a-z0-9]','',(p.extract_text() or '').lower())
  target=re.sub(r'[^a-z0-9]','',needle.lower())
  if target in text:return i
 return 1

def supplemental_build(phases,handbook,only=None):
 import ast
 tree=ast.parse(old)
 def literal(name):
  for node in tree.body:
   if isinstance(node,ast.Assign) and any(isinstance(t,ast.Name) and t.id==name for t in node.targets):
    try:return ast.literal_eval(node.value)
    except Exception:pass
  raise KeyError(name)
 runbook=literal('runbook');configs=literal('configs');terms=literal('terms')
 totalreader=PdfReader(handbook)
 ranges=[(1,4),(5,10),(11,15),(16,21),(22,27),(28,34),(35,41),(42,48),(49,56),(57,60)]
 sched=['# 60-Day Study Schedule','Each day budgets 3–4 hours: 70 minutes for mechanisms and diagrams, 60 minutes for a disposable lab or paper design, 50 minutes for diagnosis, and 30–40 minutes for revision and notes. Capstone implementation can continue after day 60. Completing this program does not replace production experience.']
 for n,(start,end) in enumerate(ranges,1):
  title='Linux fundamentals' if n==1 else PHASES[n]['title']
  sched.append(f'## Phase {n:02d}: {title} — days {start}–{end}')
  topics=[('Linux and distributions','uname -r; cat /etc/os-release'),('Architecture and lab','lscpu; lsblk'),('Shell and filesystems','pwd; type cd'),('Inventory','hostnamectl; uptime')] if n==1 else [(x[0],x[2].split(';')[0]) for x in PHASES[n]['topics']]
  for d in range(start,end+1):
   idx=(d-start)%len(topics);rev=d==end and 1<n<10
   topic,command=topics[idx]
   sec=f'{n}.{([1,3,4,6][idx] if n==1 else idx+1)}'
   page=section_page(totalreader,f'{n}.{idx+1} {topic}') if n>1 else section_page(totalreader, '1.1 What a Linux server is' if idx==0 else '1.3 Build a recovery-friendly learning lab' if idx==1 else '1.4 Shells, environment and streams' if idx==2 else '1.6 Inventory as an evidence report')
   task='Rework incomplete exercises and explain the corrected reasoning.' if rev else f'Complete the two practical tasks for {topic.lower()} and keep a time-stamped lab note.'
   case='Review a prior incident and refine the rollback step.' if rev else ('Classify a synthetic layer failure.' if n==1 else f'Analyze the synthetic {SCENARIOS[n][idx%5][0].lower()} case.')
   sched.append(f'''### Day {d} — {'revision and catch-up' if rev else topic}  [ ]

**Read:** handbook phase {n:02d}, section {sec}, around PDF page {page}. **Command practice:** `{command}`. **Exercise:** {task} **Diagnosis:** {case} **Revision:** define the mechanism without notes and state an observation that would disprove your first hypothesis. **Outcome:** a reviewable note or diagram. **Time:** 3–4 hours. **Complete:** [ ].''')
 sched.append('Day 57–60 emphasizes production operations, capstone design and review. Full implementation of every capstone may require additional practice.')
 out={}
 if only in (None,'schedule'):
  out['60-Day-Study-Schedule.pdf']=write_and_build('schedule','\n\n'.join(sched),'60-Day Study Schedule',None,'Daily practice and revision')
 if only=='schedule':return out
 # A compact but explanatory command reference, grouped by operational layer.
 cheat=['# Linux Commands Cheat Sheet','Commands are grouped by task. Syntax and paths are examples for a disposable lab; inspect `--help` or the target host manual before a production change. Read-only inspection is distinguished from changes in each entry.']
 for n in range(2,11):
  cheat.append(f'## {PHASES[n]["title"]}')
  for title,theory,commands,_,_ in PHASES[n]['topics']:
   cheat += [f'### {title}',theory,f'```bash\n{commands.replace("; ",chr(10))}\n```','**Interpretation:** identify the target and expected state before acting. Preserve original evidence and record the change path for commands that mutate configuration.']
 cheat.append('## Foundational host inventory\n\n```bash\ncat /etc/os-release\nuname -r\nhostnamectl\nlscpu\nlsblk -f\nip -brief address\nuptime\n```\n\nThese report different layers: distribution, running kernel, host identity, guest-visible CPU, block topology, interface addresses and boot duration. None alone proves application health.')
 if only is None:out['Linux-Commands-Cheat-Sheet.pdf']=write_and_build('cheat-sheet','\n\n'.join(cheat),'Linux Commands Cheat Sheet',None,'Field reference')
 rb=['# Production Troubleshooting Runbook','Establish incident command and affected scope first. Preserve a timestamped baseline. Use read-only checks to separate layers. Announce a mitigation and rollback before changing state. The examples below are starting procedures; adapt them to the service and security policy.']
 for name,commands,branch in runbook:
  rb.append(f'''## {name} failure decision path

**Symptom gate.** Confirm the user-facing failure and whether it is confined to one host, service, AZ or client network. Preserve the exact error and its time.

**Initial observations:**

```bash
{commands.replace('; ',chr(10))}
```

**Branch:** {branch}

**Response:** choose the smallest reversible action supported by evidence. If the host is unreachable, use an approved out-of-band path rather than making speculative network changes. **Verification:** repeat the original failing request, inspect logs and metrics for recurrence, and record the cause separately from mitigation.''')
 rb.append('## Fifty synthetic practice cases')
 for n in range(1,11):
  cases=SCENARIOS[n] if n>1 else PHASE1_CASES
  for name,evidence,hint,solution in cases:
   rb.append(f'### Phase {n:02d}: {name}\n\n**Illustrative evidence:** {evidence} **Discriminating clue:** {hint} **Safe response:** {solution} **Confirm:** rerun the failed user action and inspect the relevant service and host signals.')
 out['Production-Troubleshooting-Runbook.pdf']=write_and_build('runbook','\n\n'.join(rb),'Production Troubleshooting Runbook',None,'Decision paths and recovery')
 if only=='runbook':return out
 cf=['# Linux Configuration Files Reference','Configuration files are interfaces to services, not interchangeable text blobs. Identify the owner, take a versioned copy, edit a candidate, validate syntax with the specific service, apply a controlled reload and verify runtime state. Ubuntu, Amazon Linux 2023, RHEL and Rocky can use different managers or drop-in paths.']
 for path,purpose,safe in configs:
  cf.append(f'## `{path}`\n\n**Role.** {purpose}\n\n**Safe procedure.** {safe} Determine whether a package manager, systemd drop-in or cloud-init owns the file. Preserve mode and ownership, compare the diff, use a syntax validator, keep a console recovery path for remote-access and mount changes, and check the effective runtime setting after reload.')
 out['Linux-Configuration-Files-Reference.pdf']=write_and_build('config-reference','\n\n'.join(cf),'Linux Configuration Files Reference',None,'Safe editing and distribution notes')
 iq=['# Linux Interview Preparation','These questions test explanation and diagnosis, not memorized command lists. State assumptions, layer boundaries, evidence, safe correction and verification.']
 for n in range(1,11):
  iq.append(f'## Phase {n:02d}')
  iq.append(interview(n))
  for name,evidence,hint,solution in (SCENARIOS[n] if n>1 else []):
   iq.append(f'### Scenario: {name}\n\n**Question:** {evidence} What would you test first?\n\n**Model answer:** {hint} Then {solution} Verify the original symptom and describe one preventive control.')
 out['Linux-Interview-Preparation.pdf']=write_and_build('interview','\n\n'.join(iq),'Linux Interview Preparation',None,'Concepts, commands and scenarios')
 gl=['# Linux Cloud Operations Glossary','A concise definition is a starting point; the phase chapters explain each term in context.']
 for name,meaning in sorted(terms.items(),key=lambda x:x[0].lower()):gl.append(f'## {name}\n\n{meaning}')
 out['Linux-Cloud-Operations-Glossary.pdf']=write_and_build('glossary','\n\n'.join(gl),'Linux Cloud Operations Glossary',None,'Key terminology')
 return out


PHASE1_LABS=[
('Distribution evidence','Record /etc/os-release and uname -r from a disposable VM; explain why each reports a different layer.','Compare Ubuntu Server LTS with an Amazon Linux 2023 image catalog entry on package manager, architecture and support window; justify a workload choice.'),
('Kernel boundary','Sketch a read syscall through VFS, filesystem and virtual device; mark where credentials are checked.','Given synthetic EACCES, ENOSPC and EROFS write failures, select a read-only command for each and explain what result would reject your hypothesis.'),
('Virtual machine lab','Create a local VM snapshot and record CPU, RAM, disk and console recovery steps.','Draft an optional EC2 launch plan with AMI provenance, source-restricted SSH, costs and cleanup, without launching resources.'),
('Shell execution','Compare type cd, command -v ls and the current PATH; identify builtin versus executable.','Show on paper how stdout, stderr and exit status differ for a missing file, then design separate redirections and a pipeline failure check.'),
('Filesystem hierarchy','Use findmnt to identify whether /run, /proc and /tmp share the root filesystem in the lab.','Investigate a synthetic missing /data mount and explain how writes could fill root; plan data reconciliation after restoring the mount.'),
('Inventory report','Collect OS, kernel, CPU, memory, disks, hostname, interfaces and uptime with a timestamp.','Have another learner verify two claims from your report and identify what changes after reboot or EBS expansion.')]
PHASE2_LABS=[
('Paths and metadata','Create a disposable tree with a hidden file; predict glob expansion and inspect modes and timestamps with stat.','Copy the tree with cp -a, compare metadata, and explain the difference between an in-filesystem rename and a cross-filesystem move.'),
('Text streams','Use head, tail, wc and nl on five synthetic log records; state the effect of a missing final newline.','Count repeated severities with sort and uniq -c; compare against a manual count and explain the sorting assumption.'),
('Search','Compare grep -F and grep -E on a pattern containing brackets; explain why they differ.','Search a disposable tree by type, age and size with find, then validate results without deleting anything.'),
('awk, sed and JSON','Run the five printed grep/awk/sed examples on a hand-written synthetic file and predict each output first.','Produce a JSON summary with jq from synthetic instance data; compare a reviewed sed candidate to its source with diff -u.'),
('Pipelines','Draw descriptors 0, 1 and 2 for a two-process pipeline; predict where stderr goes.','Compare the two orders of stdout/stderr redirection and explain why pipefail changes a pipeline status.'),
('Links and archives','Create hard and symbolic links in a disposable directory and compare inode numbers.','Inspect an archive listing for path traversal and design a safe extraction plan; verify a trusted checksum.'),]

def lab_cards(items,phase):
 out=[f'## Phase {phase:02d} practical lab cards','Each card has a local beginner task and an intermediate diagnosis/design task. Use only a disposable VM or paper design; record the setup, command meaning, illustrative expected output, actual observation if performed, mistakes and cleanup.']
 for i,(title,a,b) in enumerate(items,1):
  out.append(f'''### Card {i}: {title}

**Lab A — beginner, 25–40 minutes.** {a} Prerequisites: a non-root account and a lab snapshot. Before acting, write the expected observation. Afterward, explain each command's arguments and why its output supports or weakens the hypothesis. Clean up only your own lab artifacts.

**Lab B — intermediate, 45–60 minutes.** {b} List one alternative cause, a discriminating check and the rollback or recovery path. The deliverable is a short technical note with a diagram or annotated evidence. No example output in this book claims to have been captured from a real host.''')
 return '\n\n'.join(out)

if __name__=='__main__' and '--full' in __import__('sys').argv:
 phase_outputs,handbook=full_build()
 extras=supplemental_build(phase_outputs,handbook)
 mapping={1:'01-Linux-Fundamentals.pdf',2:'02-Linux-Commands-and-Filesystems.pdf',3:'03-Users-Permissions-and-Security.pdf',4:'04-Process-and-Service-Management.pdf',5:'05-Storage-Administration.pdf',6:'06-Networking-and-SSH.pdf',7:'07-Shell-Scripting-and-Automation.pdf',8:'08-Monitoring-and-Troubleshooting.pdf',9:'09-AWS-and-Container-Operations.pdf',10:'10-Production-Operations-and-Projects.pdf'}
 for n,p in phase_outputs.items():(ROOT/mapping[n]).write_bytes(p.read_bytes())
 (ROOT/'Linux-Cloud-Operations-Complete-Handbook.pdf').write_bytes(handbook.read_bytes())
 for name,p in extras.items():(ROOT/name).write_bytes(p.read_bytes())
 metrics={'edition':'Field Edition 2026','pdf_count':17,'phase_pages':{str(n):len(PdfReader(p).pages) for n,p in phase_outputs.items()},'handbook_pages':len(PdfReader(handbook).pages),'supplement_pages':{name:len(PdfReader(p).pages) for name,p in extras.items()},'research_limit':'Direct official documentation sites returned proxy 403; selected official GitHub source documents were checked.'}
 metrics['total_pages_including_repeated_handbook_content']=sum(metrics['phase_pages'].values())+metrics['handbook_pages']+sum(metrics['supplement_pages'].values())
 (ROOT/'METRICS.json').write_text(json.dumps(metrics,indent=2)+'\n')
 print(json.dumps(metrics,indent=2),flush=True)


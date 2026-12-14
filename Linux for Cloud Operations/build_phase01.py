"""Generate the first course volume. This is document-generation code only."""
from pathlib import Path
from xml.sax.saxutils import escape
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, PageBreak, Preformatted, Table, TableStyle, KeepTogether
from reportlab.lib import colors
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.enums import TA_CENTER
from reportlab.lib.pagesizes import A4
from reportlab.pdfbase.ttfonts import TTFont
from reportlab.pdfbase import pdfmetrics

ROOT = Path(__file__).parent
OUT = ROOT / '01-Linux-Fundamentals.pdf'
font = '/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf'
mono = '/usr/share/fonts/truetype/dejavu/DejaVuSansMono.ttf'
pdfmetrics.registerFont(TTFont('DejaVu', font))
pdfmetrics.registerFont(TTFont('DejaVuMono', mono))
S = getSampleStyleSheet()
S.add(ParagraphStyle(name='TitleX', fontName='DejaVu', fontSize=25, leading=32, textColor=colors.HexColor('#17324d'), spaceAfter=20))
S.add(ParagraphStyle(name='SubX', fontName='DejaVu', fontSize=14, leading=21, textColor=colors.HexColor('#37627b'), spaceAfter=15))
S.add(ParagraphStyle(name='H1X', fontName='DejaVu', fontSize=19, leading=25, textColor=colors.HexColor('#17324d'), spaceBefore=20, spaceAfter=10, keepWithNext=True))
S.add(ParagraphStyle(name='H2X', fontName='DejaVu', fontSize=13, leading=19, textColor=colors.HexColor('#22536c'), spaceBefore=16, spaceAfter=7, keepWithNext=True))
S.add(ParagraphStyle(name='BodyX', fontName='DejaVu', fontSize=10.7, leading=15.3, spaceAfter=8))
S.add(ParagraphStyle(name='CodeX', fontName='DejaVuMono', fontSize=8.7, leading=12, backColor=colors.HexColor('#f2f5f7'), borderPadding=8, spaceBefore=5, spaceAfter=9))
S.add(ParagraphStyle(name='SmallX', fontName='DejaVu', fontSize=9, leading=13, spaceAfter=5))
story=[]
def p(t, style='BodyX'): story.append(Paragraph(t, S[style]))
def h(t, level=1): p(t, 'H1X' if level==1 else 'H2X')
def code(t): story.append(Preformatted(t, S['CodeX']))
def bullets(items):
    for x in items: p('&#8226; '+x)
def ref(label,url): p('<link href="'+url+'" color="#21618c">'+label+'</link>', 'SmallX')
def exercise(title,task,check):
    h(title,2); p('<b>Task.</b> '+task); p('<b>Check.</b> '+check)
def scenario(title,evidence,hint,solution):
    h(title,2); p('<b>Problem and illustrative evidence.</b> '+evidence); p('<b>Hint.</b> '+hint); p('<b>Diagnosis and response.</b> '+solution)

p('LINUX FOR CLOUD OPERATIONS ENGINEERING','TitleX')
p('Complete Beginner-to-Advanced Practical Handbook<br/>Phase 01 - Linux Fundamentals, Architecture and Operating System Internals','SubX')
p('First edition | 60-day course | Days 1-4 | Primary platform: Ubuntu Server LTS', 'BodyX')
p('A server is a stack: hardware supplies CPU, memory, and devices; the kernel allocates them; user-space services turn them into useful work. Operations engineering means understanding each boundary well enough to identify where a failure begins.', 'BodyX')
story.append(Spacer(1,35))
diagram=[['APPLICATIONS / SHELL / SERVICES'],['SYSTEM LIBRARIES AND UTILITIES'],['SYSTEM CALL INTERFACE'],['LINUX KERNEL: scheduler | memory | VFS | networking | drivers'],['CPU | RAM | DISKS | NETWORK ADAPTERS']]
t=Table(diagram,colWidths=[425],rowHeights=[35]*5)
t.setStyle(TableStyle([('BACKGROUND',(0,0),(-1,0),colors.HexColor('#d9e8ef')),('BACKGROUND',(0,1),(-1,3),colors.HexColor('#eef4f7')),('BACKGROUND',(0,4),(-1,4),colors.HexColor('#d9e8ef')),('BOX',(0,0),(-1,-1),1,colors.HexColor('#486b80')),('INNERGRID',(0,0),(-1,-1),0.5,colors.HexColor('#9db4c2')),('ALIGN',(0,0),(-1,-1),'CENTER'),('VALIGN',(0,0),(-1,-1),'MIDDLE'),('FONTNAME',(0,0),(-1,-1),'DejaVu'),('FONTSIZE',(0,0),(-1,-1),9)]))
story.append(t); p('Figure 1.1. The request path from user space to hardware.', 'SmallX')
story.append(PageBreak())
h('Contents')
for title in ['1.1 Linux in cloud operations','1.2 Architecture and execution path','1.3 Build a learning environment','1.4 Shell fundamentals','1.5 Filesystem hierarchy','1.6 Inventory a Linux server','1.7 Production diagnosis practice','1.8 Interview and revision','References and verification notes']:
    p(title)
p('Learning outcome: explain what the kernel does, build an isolated practice server, navigate a shell, identify key directories, and produce an inventory with evidence. Run examples only in your own disposable lab unless an operations change is approved.', 'SmallX')

h('1.1 Linux in cloud operations')
p('An operating system mediates hardware access and supplies a process model, memory management, filesystems, networking, security boundaries and common interfaces. Linux is the kernel. A Linux distribution combines that kernel with user-space utilities, a package manager, an init system and a release policy. GNU supplies many familiar commands and the Bash shell; a server image also includes software from many other projects.')
p('UNIX is a family and specification lineage; Linux is a separately developed, UNIX-like kernel. The distinction matters when a script assumes a GNU option absent on another UNIX system. Windows Server uses a different kernel, service model, permissions model and default administration tools. Both run services and virtual machines; operational procedures are not interchangeable.')
p('Open source permits inspection, modification and redistribution under the applicable license. It does not mean every component has the same license or that downloaded packages are trustworthy. In production, select signed repositories, track provenance and patch support windows.')
h('Distribution selection',2)
p('Ubuntu Server LTS and Debian use .deb packages and APT. Ubuntu LTS emphasizes a published long support cycle. RHEL and Rocky Linux use RPM packages and DNF; RHEL adds a commercial support model. Amazon Linux 2023 is an AWS-focused RPM/DNF distribution with its own release lifecycle and repository choices. Alpine uses musl libc and apk, so binaries compiled for glibc may not run unchanged. Select an image based on application compatibility, security update cadence, vendor support, available skills and the required CPU architecture. Record the exact image release; names alone are insufficient for reproducibility.')
p('A long-term-support release reduces major platform churn, but support still ends. Keep an inventory of image versions and retirement dates. A cloud provider maintaining the hypervisor does not patch packages inside a guest VM for you. Shared responsibility shifts at the guest operating system boundary.')
exercise('Practice 1 - Compare distributions','In documentation, compare Ubuntu Server LTS, Amazon Linux 2023 and Rocky Linux for package format, init system, release support and default cloud use. Explain which image you would choose for a vendor-certified RPM application.','Your answer names a support and compatibility reason, not only personal familiarity.')
exercise('Practice 2 - Record image provenance','For a disposable VM or a published cloud image catalog, record distribution, release, architecture, image ID or ISO checksum and support status.','A teammate could reproduce your image choice without guessing.')

h('1.2 Architecture and execution path')
p('A user types a command into a shell, which parses it and starts a process. Many commands call a C library, but the security boundary is the system call interface. The kernel checks credentials and permissions, then schedules CPU time, maps memory, accesses files through the virtual filesystem or sends packets through the network stack. A device driver speaks to a specific device or virtual device. The application receives a result or an error code; it never directly owns the hardware.')
p('Linux is commonly called a monolithic kernel because core subsystems execute in kernel space, while loadable modules extend it. This does not mean one source file or one process. A bad kernel module can destabilize the entire machine; a crashed user process is usually isolated. Privilege levels enforced by the CPU separate user and kernel execution. A system call changes privilege in a controlled way, whereas an interrupt asynchronously asks the kernel to handle a hardware or timer event.')
p('The scheduler performs a context switch when it pauses one runnable task and resumes another, saving and restoring architectural state. Switching has cost, but it allows multiple processes to share CPUs. Linux threads are scheduled tasks that can share address space. Hardware virtualization adds a hypervisor boundary below the guest kernel; an EC2 guest sees virtual devices and cannot administer the host.')
code('shell command -> process -> library call -> system call\n             -> kernel VFS -> filesystem driver -> block device\n             <- result or errno <- kernel <- process')
p('For an application failing to write a log, trace the same path backward: application error, process credentials, pathname and mount, filesystem free blocks and inodes, then block device health. A permission denial and a full filesystem can look similar to users while demanding different repairs.')
exercise('Practice 3 - Trace a read','Draw the path of a process reading /etc/os-release from shell through system call, virtual filesystem and storage. Name where access control is checked.','Your diagram locates the kernel boundary and distinguishes a pathname from a physical disk address.')
exercise('Practice 4 - Classify failures','Classify an application crash, kernel panic, full disk and unavailable virtual network device by the layer most likely to investigate first.','For each, identify one observation that could disprove your first hypothesis.')

h('1.3 Build a learning environment')
p('A physical install puts Linux directly on a machine. A virtual machine gives a guest its own kernel and virtual hardware. A Type 1 hypervisor runs directly on a host platform; a Type 2 product runs as an application on another operating system. KVM uses Linux kernel virtualization facilities, while QEMU can provide virtual hardware and emulation. VirtualBox and VMware desktop products are convenient learning environments. WSL2 runs a Linux kernel in a lightweight managed VM, but its integration, boot behavior and device model differ from a conventional server VM. Use a full VM for boot, systemd, disk and network labs.')
p('Obtain an Ubuntu Server LTS ISO from the official publisher and verify its checksum. Create a VM with roughly two virtual CPUs, 4 GiB RAM and a 25 GiB virtual disk if the host can spare them. Attach the ISO, install the minimal server, create a non-root administrative user, enable SSH only on a trusted network, apply package updates, and take a snapshot. Keep a second expendable virtual disk for storage practice. A snapshot is a lab rollback point, not a production backup.')
p('An optional AWS EC2 lab uses an approved account and budget. Choose a current Ubuntu or Amazon Linux 2023 AMI whose architecture matches the instance type; identify its AMI ID and publisher. Restrict SSH in the security group to your own source IP, select an appropriate key pair, and stop or terminate resources when finished. EC2 costs can include compute, EBS and public IPv4. Never place a private key in a repository. No cloud infrastructure was provisioned for this book.')
p('An ISO is installation media; an AMI is a region-specific launch template for an EC2 instance. x86-64 and ARM64 differ in instruction set and binary compatibility. A headless server omits a graphical desktop, so administration relies on a serial console, terminal or SSH. Record the console recovery path before relying exclusively on SSH.')
exercise('Practice 5 - Build a disposable VM','Create and snapshot a minimal Ubuntu Server LTS VM following the preceding checklist. Record the VM CPU, RAM, disk and network mode.','You can log in as a non-root user, identify the release and restore the snapshot.')
exercise('Practice 6 - Review an EC2 design','Without launching anything, draft an EC2 lab plan with region, AMI provenance, instance architecture, SSH source restriction, EBS size, budget and cleanup steps.','The plan identifies all billable resources and a recovery access method.')

h('1.4 Shell fundamentals')
p('A terminal is the interface that displays input and output; a shell is the command interpreter running behind it. Bash is common on Ubuntu; sh names a portable shell interface and may resolve to a different implementation. Zsh has its own interactive conveniences and syntax extensions. A login shell reads login startup configuration, an interactive non-login shell reads interactive configuration, and a non-interactive shell executes commands without a prompt. Exact startup files depend on the shell and distribution; Bash commonly reads /etc/profile and a user profile for login, and ~/.bashrc for interactive non-login use.')
p('The shell searches PATH, a colon-separated list of directories, when a command has no slash. A malicious or accidental writable directory early in PATH can change what runs. HOME names the current user’s home directory; do not assume it equals /root during sudo. Shell history aids recall but can expose pasted secrets. Use command completion and man or --help to inspect syntax. The exit status 0 conventionally means success; nonzero indicates failure or a program-specific condition.')
code('printf "%s\\n" "$HOME"\nprintf "%s\\n" "$PATH"\ntype cd\ncommand -v ls\nls --help\nman 1 ls\nprintf "%s\\n" "$?"')
p('Standard input is file descriptor 0, standard output is 1 and standard error is 2. A pipeline connects one command’s standard output to another command’s input. Error output remains separate unless redirected. A prompt such as user@host:~$ is context, not part of the command. Never paste an illustrative root prompt as a command.')
exercise('Practice 7 - Observe shell context','In your lab, inspect $SHELL, $HOME and $PATH; compare type cd with command -v ls. Open the Bash manual or local help for one builtin.','You can explain why cd is a shell builtin and where ls is found.')
exercise('Practice 8 - Interpret status and streams','Run a successful harmless command and a lookup of a nonexistent filename, then inspect their exit statuses and identify which stream carries the error.','You can describe the observed status without assuming all nonzero values mean the same thing.')

h('1.5 Filesystem hierarchy')
p('Linux exposes one pathname tree rooted at /. A mount attaches a filesystem at a directory in that tree. Modern merged-/usr layouts often make /bin, /sbin and /lib symbolic links into /usr; use the path visible on the actual host. Paths in /proc and /sys are kernel interfaces, not ordinary persistent files. A directory’s purpose is a convention, while its actual contents and mount source must be inspected before a change.')
rows=[('Path','Purpose and production caution'),('/', 'Root of namespace; filling its backing filesystem can block services.'),('/etc','Host configuration; preserve ownership and review diffs before editing.'),('/home, /root','User homes and root home; protect credentials and avoid broad permissions.'),('/usr, /bin, /sbin, /lib','Installed programs and libraries; package manager owns most files.'),('/var','Variable logs, caches and state; growth often causes outages.'),('/tmp, /run','Temporary data; /run is usually volatile across reboot.'),('/dev','Device nodes; wrong target can destroy data.'),('/proc, /sys','Kernel and device views; writing controls may change live behavior.'),('/boot','Kernel and bootloader artifacts; fullness can block upgrades.'),('/opt, /srv','Optional software and served data; establish ownership policy.'),('/mnt, /media','Temporary or removable mounts; verify source before writing.')]
tab=Table([[Paragraph(escape(a),S['SmallX']),Paragraph(escape(b),S['SmallX'])] for a,b in rows],colWidths=[105,320],repeatRows=1)
tab.setStyle(TableStyle([('BACKGROUND',(0,0),(-1,0),colors.HexColor('#d9e8ef')),('GRID',(0,0),(-1,-1),0.3,colors.HexColor('#b9cbd4')),('VALIGN',(0,0),(-1,-1),'TOP'),('LEFTPADDING',(0,0),(-1,-1),7),('RIGHTPADDING',(0,0),(-1,-1),7)]))
story.append(tab); p('Table 1.1. Common paths and the operational consequence of careless changes.','SmallX')
p('Examples: /etc/ssh/sshd_config controls SSH daemon behavior; /var/log holds many logs; /usr/bin contains packaged executables; /dev/nvme0n1 may identify a block device; /proc/meminfo exposes memory counters. On Ubuntu, network configuration may live in /etc/netplan. On Amazon Linux 2023, network configuration follows its own image defaults. Check the running host before assuming a path.')
exercise('Practice 9 - Map mounts','Use findmnt and ls -ld on /, /tmp, /run, /proc and /sys in a lab. Note which are separate mounts and which are virtual.','Your report distinguishes a directory path from its mounted filesystem.')
exercise('Practice 10 - Explain a risky edit','Choose /etc, /boot and /var. For each, describe a realistic change, its failure mode and a safer change procedure.','You include backup or rollback and a service-specific validation step.')

h('1.6 Inventory a Linux server')
p('An inventory is a time-stamped observation, not a permanent truth. Capture OS release, kernel, architecture, CPU count, memory, block devices, mounts, hostname, interfaces, boot time and uptime. Do not publish internal addresses or serial numbers indiscriminately. In a cloud VM, DMI data can identify a virtual platform but is not a reliable source of cloud authorization or billing details.')
code('cat /etc/os-release\nuname -r; uname -m\nhostnamectl\nlscpu\nlsmem\nlsblk -o NAME,TYPE,SIZE,FSTYPE,MOUNTPOINTS\nuptime; date -Is; timedatectl\nip -brief address')
p('uname reports kernel information, not distribution version. /etc/os-release describes the user-space OS. hostnamectl reports hostname and platform details on systemd hosts. lscpu and lsmem summarize visible guest resources, which may differ from physical host hardware. lsblk lists block topology; it does not prove filesystem free space. uptime reports how long the current kernel has been running. who and w show sessions; neither proves all remote access paths are healthy. lspci and lsusb enumerate visible buses; a VM may expose few devices. dmidecode reads firmware tables and may require privilege. /proc/cpuinfo and /proc/meminfo provide lower-level details whose fields are architecture-dependent.')
p('Record network interfaces with ip, then check address scope and routing separately. A hostname does not imply DNS records are correct. Date and timedatectl establish clock and synchronization context, critical when comparing logs across systems.')
h('Mini-project - server inventory and infrastructure report',2)
p('On the disposable lab VM, produce a one-page report with collection time and timezone, image provenance, OS and kernel versions, CPU architecture and vCPU count, memory, devices and mountpoints, hostname, network interface names and addresses, uptime, and uncertainties. Annotate which facts came from which command. Include a small topology diagram: client -> virtual network -> VM -> attached disk. Do not include private keys or secrets. Have another learner reproduce two claims from the recorded commands.')
exercise('Practice 11 - Collect and reconcile','Compare the CPU architecture reported by uname -m and lscpu, and compare lsblk mountpoints with findmnt.','Explain any naming difference and identify the active root filesystem.')
exercise('Practice 12 - Write the report','Complete the mini-project and add an operational note about how the inventory would change after a reboot or disk resize.','Every numerical fact has a collection time and command provenance.')

h('1.7 Production diagnosis practice')
p('All evidence in the following scenarios is synthetic and illustrative. Form a hypothesis, inspect the least disruptive evidence first, and choose a reversible response. Do not treat the example strings as real command output from this environment.')
scenario('Scenario 1 - Release mismatch after deployment','A package built for Ubuntu is copied to an Amazon Linux 2023 VM; installation reports an unsupported package format.','Identify OS and package ecosystem before examining application code.','Inspect /etc/os-release and the package extension. Obtain an RPM build or a distribution-neutral deployment artifact from a trusted source. Record the correct AMI in the deployment definition; do not force an incompatible package install.')
scenario('Scenario 2 - Service writes to the wrong location','A service expects /var/lib/app to persist, but its data appears under /run/app and vanishes after reboot.','Which paths are volatile?','Inspect the unit configuration and findmnt for both paths. Move persistent state to an owned directory under /var/lib, adjust the service configuration and permissions, validate on a lab reboot, and add backup coverage.')
scenario('Scenario 3 - Wrong CPU architecture','An x86-64 binary on an ARM64 instance returns “Exec format error.”','Compare the binary format and guest architecture.','Use uname -m and file on the executable. Build or obtain a signed ARM64 artifact, or choose a compatible instance architecture. Avoid assuming container images automatically match the host.')
scenario('Scenario 4 - Unexplained post-reboot change','A VM reports a newer kernel after reboot although the application package was unchanged.','Separate kernel and distribution facts.','Record uname -r, /etc/os-release, boot time and package history. Identify whether an installed kernel update became active at reboot. Reproduce the issue in a staging image and use the approved rollback procedure if compatibility is affected.')
scenario('Scenario 5 - Shell command not found','A script works interactively but a scheduled job cannot find the executable.','Check the environment and command lookup.','Compare PATH in both contexts using safe logging. Use an explicit trusted executable path or set a minimal PATH in the job; do not append writable directories. Verify the scheduler user and permissions.')

h('1.8 Interview and revision')
questions=['What is the difference between the Linux kernel and a distribution?','Why can a user process not directly read arbitrary hardware?','What is a system call, and where is permission checking performed?','How does an interrupt differ from a system call?','What state changes during a process context switch?','Why might WSL2 behave differently from a conventional VM in a boot lab?','What is the difference between an ISO and an EC2 AMI?','Why are uname -r and /etc/os-release both needed in inventory?','What is the operational risk of storing persistent state under /run?','How would you distinguish an ARM64 binary mismatch from a missing shell command?']
for i,q in enumerate(questions,1): p(str(i)+'. '+q)
p('<b>Revision check.</b> Draw the architecture stack without notes. Explain one failure at each boundary. Build a clean lab VM, collect the inventory, and explain every command before moving to Phase 02. The first four days allocate roughly 3-4 hours daily: theory and architecture on day 1, lab setup on day 2, shell and hierarchy on day 3, inventory and scenarios on day 4.')

h('References and verification notes')
p('Drafted 14 December 2026. External documentation endpoints were inaccessible from the generation environment (HTTP proxy 403). The links below are authoritative reading targets but were not live-verified in this run. Command syntax should be checked against the target host’s installed manual before production use. No educational commands were executed to produce this volume.')
ref('Linux kernel administration guide','https://docs.kernel.org/admin-guide/index.html')
ref('Linux man-pages project','https://man7.org/linux/man-pages/')
ref('GNU Bash reference manual','https://www.gnu.org/software/bash/manual/bash.html')
ref('Ubuntu Server documentation','https://ubuntu.com/server/docs/')
ref('Amazon EC2 user guide','https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/concepts.html')
ref('Filesystem Hierarchy Standard','https://refspecs.linuxfoundation.org/FHS_3.0/fhs/index.html')

def page(c,doc):
    c.setStrokeColor(colors.HexColor('#c2d2db')); c.line(54,44,541,44)
    c.setFont('DejaVu',8); c.setFillColor(colors.HexColor('#456475'))
    c.drawString(54,31,'Linux for Cloud Operations Engineering | Phase 01')
    c.drawRightString(541,31,str(doc.page))

doc=SimpleDocTemplate(str(OUT),pagesize=A4,rightMargin=54,leftMargin=54,topMargin=58,bottomMargin=58,title='Linux for Cloud Operations Engineering - Phase 01',author='Codex')
doc.build(story,onFirstPage=page,onLaterPages=page)
print(OUT)

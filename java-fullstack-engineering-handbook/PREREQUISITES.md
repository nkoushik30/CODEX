# Prerequisites and local environment

You should be able to read a small program, navigate directories, edit plain text and recognize process exit statuses. In the opening module you will compile Java before relying on an IDE or build tool. Use Git to keep each working exercise and its evidence reviewable.

Install a JDK 21 from a distribution with an update policy, then check `java -version`, `javac -version`, `jar --version`, `javap -version` and `jshell --version`. Set your terminal and editor to the same JDK, although part of the chapter asks you to diagnose a deliberately mismatched installation. Bash, `mktemp`, `ripgrep` (`rg`), and standard Unix file commands run the verification script. On Windows, use a WSL shell with its own JDK, or Git Bash and a JDK that Bash can invoke. Use the appropriate OS path and classpath separator when adding more than one path.

The first lessons require no database, Node packages, Docker service, AWS account or credentials. Later lessons will specify local dependencies when needed. In the [version record](TECHNOLOGY-VERSIONS.md), each actual dependency will be recorded alongside the evidence used to select it.

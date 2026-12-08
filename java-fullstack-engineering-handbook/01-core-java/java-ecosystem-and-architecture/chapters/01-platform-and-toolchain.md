# The Java platform and toolchain

## From source to a running program

Java is a language and a platform. The language defines expressions, types, classes and statements. Java SE also defines an execution environment and standard APIs. The JVM consumes class files, which can be produced by Java compilers and by compilers for languages such as Kotlin. OpenJDK is an upstream implementation. A vendor distribution such as Eclipse Temurin or Amazon Corretto builds and packages an implementation for particular systems and maintains it on its release schedule. Those layers explain how two distributions can run the same application yet differ in the patches they ship, their default policies and their support terms.

Java first appeared in the 1990s with a portable runtime and class library. Java 5 added generics and annotations, which became foundational to typed collections and framework configuration. Java 8 added lambdas and streams, changing how application code expresses operations on data. Java 9 introduced the Java Platform Module System and JShell. Modular packaging also enabled custom runtime images instead of distributing the same runtime contents everywhere. Java 17, 21 and 25 are examples of releases for which major vendors offer long term support. The handbook uses Java 21 for the first chapter so the learner can inspect both traditional class launches and a modern modular runtime. Keep the maintenance patch current within the vendor's supported line. An LTS label describes a support commitment from the chosen vendor, with dates and terms that can vary.

Platform independence means that one compatible class file can run on different supported OS and CPU combinations. Each machine still needs a suitable VM built for that platform, and input, scheduling and resource limits can differ. JNI extensions, bundled native executables, filesystem case sensitivity, timezone assumptions and platform specific shell commands can reduce portability. Use explicit character encodings for persistent or network data, `Path` for filesystem paths, a documented locale or timezone where the application requires one, and a compatibility check against the deployment runtime.

## JDK, runtime image and JVM

| Layer | Role | Practical signal |
|---|---|---|
| JDK | Runtime plus development tools such as `javac`, `jar`, `javap` and `jshell` | A build host can turn source into a packaged artifact and inspect bytecode. |
| JRE or runtime image | VM, standard modules or libraries, launcher and runtime support files | A runtime host can start an artifact if its required modules and dependencies are present. |
| JVM | Execution engine with class loading, linking, initialization and run time services | HotSpot is the JVM implementation used in the chapter's OpenJDK build. |

Older documentation often assumes a separately installed JRE or a `jre` directory inside a JDK. The runtime concept remains useful with current distributions, including vendor runtime packages and images assembled with `jlink`. Check the actual image and tools rather than deriving layout from an old tutorial. A slim runtime reduces the files shipped, but an omitted module or diagnostic tool can complicate operations. Choose the contents explicitly and test startup, probes and maintenance procedures against that image.

```mermaid
flowchart LR
    S[Java source] --> C[javac resolves types and emits class files]
    C --> B[Class files with bytecode and metadata]
    B --> P[Optional packaged JAR]
    P --> L[java launcher starts JVM and locates entry class]
    B --> L
    L --> I[Load, link and initialize needed classes]
    I --> E[Invoke entry method and run application]
```

## Installation and editor setup

Install a **JDK 21** for your operating system and architecture from your organization's approved package manager or vendor. If you install from an archive, compare the vendor's digest or signature before unpacking. Set `JAVA_HOME` to the JDK directory and put its `bin` directory on `PATH`. In IntelliJ IDEA set the project SDK to that JDK, set language level to 21 and confirm the run configuration uses the same JDK. In VS Code select the project's Java runtime through **Java: Configure Java Runtime**. When Maven and Gradle arrive later, also verify the build tool's JVM and target toolchain. IDE settings and the terminal can legitimately select different Java installations, so inspect both.

```sh
java -version
javac -version
java -XshowSettings:properties -version
```

The two version commands should identify compatible installed tools. The settings output goes to standard error and lists `java.home`, `java.version`, OS information and more. It can expose local paths, so trim the output before sharing. On some Linux systems the shell resolves symlinks through an alternatives mechanism. `command -v java` identifies the executable seen by a POSIX shell, but `java.home` tells you the runtime's installation path. Prefer a consistent JDK selection in CI and check the runtime inside the image that will actually execute the artifact.

## Compile, run and inspect the beginner example

From the topic directory, use a POSIX shell. The example has one package and no dependencies outside `java.base`.

```sh
mkdir -p build/classes
javac --release 21 -d build/classes examples/src/handbook/runtime/HelloRuntime.java
java -cp build/classes handbook.runtime.HelloRuntime Ada
javap -classpath build/classes -c -p handbook.runtime.HelloRuntime
jar --create --file build/hello.jar --main-class handbook.runtime.HelloRuntime -C build/classes .
java -jar build/hello.jar Ada
```

`javac` reads the source, resolves names, checks types and emits class files. `-d` specifies the output root and the compiler lays out class files beneath it by package. `--release 21` selects Java 21 source rules, supported platform APIs and the target class format. It does not certify that third party libraries can run on Java 21, so dependency compatibility remains a separate check. Both runtime launches print `Hello, Ada.`. The classpath root is `build/classes`, one directory above `handbook/`. Pass the entry class by its binary name without a `.class` suffix. `jar --main-class` writes a manifest entry. A JAR stores class and resource files and may include metadata. Dependencies are still resolved according to the launch mechanism. `java -jar` uses the selected JAR and its manifest class path, so adding `-cp` to that invocation does not turn a thin JAR into a self contained artifact.

The conventional entry method in this handbook is `public static void main(String[] args)`. The `String[]` contains command arguments after the class or JAR. `static` lets the launcher call the method without constructing the class. The sample chooses a default when no argument is provided and uses only the first greeting name. On failure, `javac` and `java` return a nonzero process status. A Java exception can fail a launch, but scripts should inspect both status and diagnostic output because different failures surface at different stages.

Java 21 also supports running a simple source file directly with `java HelloRuntime.java Ada`. In source mode the launcher compiles for that run and does not write the normal class output tree. Use it for a fast experiment. Explicit compile and package steps leave an inspectable artifact for CI or production. A reproducible build additionally pins inputs, dependencies and build tools and records the artifact digest before promotion.

### JShell

```text
jshell
jshell> int perPage = 25;
jshell> int pages = 3;
jshell> perPage * pages
$3 ==> 75
jshell> /vars
jshell> /exit
```

This is an illustrative transcript. JShell evaluates Java snippets and retains their state in a session. Scratch variables such as `$3` depend on session history. Use it to probe an API or see a type conversion before writing a test. A REPL session can retain imports and values that a source file does not have. Save reusable logic in source control with explicit imports, inputs and tests. Treat snippets from unknown sources as executable code.

## Command reference

| Tool and syntax | Use and outcome | Common failure |
|---|---|---|
| `javac --release 21 -d build/classes File.java` | Emits class files or reports source or dependency errors. | Wrong source root, compiler missing, or JDK older than target. |
| `java -cp build/classes pkg.Main arg` | Starts the VM and calls the entry method. | Passing a file path instead of a binary class name. |
| `java -jar app.jar arg` | Starts the manifest entry class. | Missing `Main-Class` or unavailable application dependencies. |
| `javap -v -c -p -classpath build/classes pkg.Main` | Prints metadata, bytecode and private members. | Inspecting stale output from another build. |
| `jar --list --file app.jar` | Lists entries without running them. | A class is nested under an unintended output root. |
| `jshell --class-path build/classes` | Opens a REPL with access to project classes. | Running against stale bytecode or a different JDK. |

As a developer, reproduce a toolchain failure at the smallest entry point first. Compare source, compiled output, package entries and runtime configuration in that order. Startup logs alone cannot establish which JDK produced a class file or whether every dependency will resolve later.

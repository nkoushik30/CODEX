# Java runtime practical tasks

Run the guided tasks from the topic directory with Bash and JDK 21. Use a new `work` directory under the topic for all generated files, and remove it when finished. Each row of the syllabus covered here has a guided task and an independent task. The challenge implementations are in a [separate solution file](../solutions/practical-tasks.md).

## Platform, history and portability

### RT-01 Guided · package one artifact for two hosts

Compile [HelloRuntime](../examples/src/handbook/runtime/HelloRuntime.java) and package it with the commands in the [toolchain chapter](../chapters/01-platform-and-toolchain.md), substituting `work` for `build`. Run `java -jar work/hello.jar Ada` from the topic directory and an unrelated working directory using the absolute JAR path. Save the output and digest of the artifact from both locations. On Linux use `sha256sum`, and on macOS use `shasum -a 256`. Expect `Hello, Ada.` in both cases and identical digests. If a JVM on another OS or architecture is available, copy the same artifact there and repeat. Record which platforms were actually exercised. A compile on each host cannot demonstrate that one artifact travels unchanged.

### RT-02 Independent · remove encoding dependence from a report writer

An export service writes the single line `café` to a path supplied as its first argument. Some hosts use a different default under explicit JVM settings, and the receiving service expects UTF-8. Write a Java class that accepts exactly one path and writes UTF-8 text with LF, overwriting an existing file. Verify hexadecimal `63 61 66 c3 a9 0a` after normal and nondefault encoding launches. Reject missing or extra arguments and report a write failure with a nonzero exit. Handle a parent directory that does not exist without silently creating the wrong path. Submit source and commands that compare bytes. The task is constant time and space for this fixed report line.

## JDK, JRE, IDE and environment selection

### RT-03 Guided · identify the runtime behind a launcher

Use `command -v java`, `java -XshowSettings:properties -version` and `javac -version`. Run [HelloRuntime](../examples/src/handbook/runtime/HelloRuntime.java) once with the absolute `$JAVA_HOME/bin/java` after compiling with `$JAVA_HOME/bin/javac`. Capture the Java home path and version from the terminal and the project SDK from your editor. In a new shell with deliberately invalid `JAVA_HOME`, check whether an unqualified `java -version` can still succeed via `PATH`. Acceptance requires identifying which executable was run in each case and restoring the shell configuration. An invalid `JAVA_HOME` alone need not affect an unqualified command.

### RT-04 Independent · fail fast on a mismatched build JDK

A CI build uses whatever `java` happens to be first on `PATH`. Write a small Bash preflight that requires `JAVA_HOME`, uses its `java` and `javac` executables, and rejects builds when either reports a feature version other than 21. Accept Java 21 maintenance versions, and support a JDK path containing spaces. Print both tool versions on success and an actionable error on failure. Supply checks for unset `JAVA_HOME`, missing binaries, incompatible versions and a quoted location. Mock executables are acceptable for mismatches. The task calls each tool a bounded number of times.

## Compilation, launch and JShell

### RT-05 Guided · locate a Java entry point

Compile the greeting source into `work/classes`. First run `java -cp work/classes/handbook/runtime handbook.runtime.HelloRuntime Ada` and record the expected launch failure. Change only the classpath root to `work/classes` and run again. Compile a JAR with the main class declared and compare `java -jar` output. Finally use `jshell` to evaluate `"Ada".length()` and then `/exit`. Acceptance requires a reproduced failure, the precise root directory rule, the greeting output and a JShell result of `3`.

### RT-06 Independent · script a repeatable local smoke check

Package a command line greeting using the provided Java source. Write a Bash script that works from any current directory, builds into a disposable directory, runs `java -jar` with a name containing spaces and fails when the output differs from `Hello, Ada Lovelace.`. Keep program stdout intact for comparison and propagate failed compilation, packaging and launch status. Do not leave build files behind on success or failure. Supply evidence from normal execution and an injected compiler failure. Runtime depends on external tool startup, while temporary disk use is proportional to the artifact built.

## Bytecode, class format and disassembly

### RT-07 Guided · correlate a source branch with bytecode

Compile the greeting with `--release 21`. Use `javap -classpath work/classes -c -v handbook.runtime.HelloRuntime` and note major version `65`. Find the instruction that reads the argument array's length, the branch and the two possible values used for the name. Run the class with zero and one argument to connect disassembly to observable output. Repeat compilation into a different output directory with `--release 17` and confirm major version `61`. Keep the output directories separate so the inspection cannot pick up the wrong file.

### RT-08 Independent · distinguish invalid headers and incompatible versions

Use the policy of [ReleaseGate](../examples/src/handbook/runtime/ReleaseGate.java) to build a regression script. Provide an accepted Java 21 class, a Java 21 class rejected for Java 17, invalid magic, and a truncated header. Use `printf` to write the damaged cases in a temporary directory. Assert both status and diagnostic category. Add a preview header fixture and verify rejection under both targets. Keep the group deterministic and delete the fixtures. The combined fixture size is bounded apart from the input class file, and the gate reads at most eight bytes.

## Class loading and initialization

### RT-09 Guided · prove that class name alone does not define a type

Build the examples with `javac --release 21 -d work/classes examples/src/handbook/runtime/*.java examples/src/handbook/runtime/plugins/*.java`. Run `java -cp work/classes handbook.runtime.LoaderProbe`. It must print `same binary name: true` and `same type: false`. Add HotSpot's `-Xlog:class+load=info` in a second run and filter for `PluginMarker`. Identify why the initializer prints once even when initialization is requested twice. The order of the probe's own lines matters. VM trace formatting can vary.

### RT-10 Independent · defer expensive initialization until first use

A reporting plugin currently prints `registered` as soon as you discover it. Build a nested class with a static initializer that prints the marker and a `run()` method that prints `executed`. An outer main method must discover the plugin class by name while leaving the initializer dormant, print `discovered`, then start it and invoke it twice. Acceptance is the ordered trace `discovered`, `registered`, `executed`, `executed`. Verify that the class literal alone keeps initialization deferred and that `Class.forName` with its single argument changes the order. Submit a runnable comparison.

## Runtime memory

### RT-11 Guided · distinguish variable lifetime and object reachability

Create `work/Reachability.java` with the following program and run `java work/Reachability.java`. Trace the local, static field and return value that reach the same list. Add a second call to `remember()` and explain what keeps the original list reachable until its last use. This is an aliasing demonstration. It does not measure GC timing.

```java
import java.util.ArrayList;
import java.util.List;

class Reachability {
    static List<String> active;

    static List<String> remember() {
        List<String> local = new ArrayList<>();
        local.add("invoice");
        active = local;
        return local;
    }

    public static void main(String[] args) {
        List<String> caller = remember();
        active = null;
        System.out.println(caller.size());
    }
}
```

Acceptance is `1`, plus a drawing of the reference path before and after clearing `active`. Never use a fixed number of `System.gc()` calls as verification of object death.

### RT-12 Independent · eliminate a recursive import failure

An importer computes the sum of `1..n` recursively. Replace it with an iterative routine that uses `long`, handles zero, rejects negatives, and processes `100000` without depending on stack size. Compare results for `0`, `1`, `10` and `100000`. For the loop version, support `Integer.MAX_VALUE` without an `int` counter wrapping. Analyze the difference between `O(n)` loop time, `O(1)` extra space and one frame per recursive call. A formula is a valid alternative with documented overflow bounds.

## Interpreter and JIT observation

### RT-13 Guided · compare interpreter mode and normal HotSpot execution

Build [WorkloadProbe](../examples/src/handbook/runtime/WorkloadProbe.java). Run `java -cp work/classes handbook.runtime.WorkloadProbe` and `java -Xint -cp work/classes handbook.runtime.WorkloadProbe`. Both must print `checksum=102299296`. Try `-XX:+PrintCompilation` under normal execution and search the log for `WorkloadProbe`. Describe a compile event if observed. No fixed event count or timing is required. Restore normal VM settings after the experiment.

### RT-14 Independent · design a cold and warm measurement

One landing page API has a cold start requirement and a steady state service target. Use the provided computation as a stand in. Write a harness that records time from process launch to exit for at least five separate processes and records elapsed time for repeated work in one process after a defined warmup. Retain or print checksums so the measured work has a visible result. Report raw samples and median, JVM version and run conditions. Acceptance requires separate cohorts and an explicit note that the measurement includes launch costs only in the first cohort. Treat this as exploratory rather than a general performance benchmark.

## Garbage collection and release management

### RT-15 Guided · observe bounded retention under load

Build [WorkloadProbe](../examples/src/handbook/runtime/WorkloadProbe.java) and run `java -Xms32m -Xmx32m -Xlog:gc -cp work/classes handbook.runtime.WorkloadProbe allocate > work/gc.log`. Confirm the final marker `retained_blocks=64 checksum=2016`. Identify collector and pause information if the VM reports it. Explain why the rotating `byte[][]` retains only the most recent block per slot. Recompile the example for `--release 17` in a separate directory and inspect the class header before noting a target change in a release record. Avoid relying on the number of GC events as a portability check.

### RT-16 Independent · gate a release with a recorded target

A team is shipping a small Java tool whose runtime contract is Java 17. Create a release script using JDK 21, explicitly target 17, check the resulting class header with `ReleaseGate`, package the artifact and emit a digest plus the requested target. Substitute a class compiled for 21 and verify that your gate stops promotion. Include empty or invalid source handling and keep the previous artifact available after a failure. This exercise scopes the gate to one application class. Document how a real build would account for the rest of its dependencies and where testing on Java 17 belongs.

## JShell and reproducible experiments

### RT-17 Guided · capture one repeatable REPL result

Create `work/cart.jsh` with `int price = 125;`, `int quantity = 4;`, `System.out.println("total=" + price * quantity);` and `/exit`, one item per line. Run `jshell work/cart.jsh`. Repeat in a fresh session and verify one `total=500` line. Change `quantity` to `0` and confirm `total=0`. Keep product code out of the Java preferences and snippet history folders. A plain saved script gives another learner a clean reproduction independent of scratch variable names.

### RT-18 Independent · extract a REPL calculation into a Java program

The team wants to replace a REPL experiment that multiplies unit cents by quantity. Implement a single source CLI taking two nonnegative `int` arguments and printing `total=<cents>` using `long` arithmetic. Test `125 4`, `0 7`, `2147483647 2`, missing arguments and an invalid negative value. Run the first calculation in JShell as a cross-check, then run the Java program from a fresh shell with no REPL variables. Deliver the program, expected outputs and verification commands. The arithmetic uses constant time and space for fixed width operands.

## History and compatibility policy

### RT-19 Guided · locate a language feature on its release timeline

Save `record OrderId(long value) {}` as `work/OrderId.java`. Compile it with `javac --release 17 -d work/v17 work/OrderId.java` and `javac --release 11 -d work/v11 work/OrderId.java`. The first succeeds and the second fails because records were finalized after Java 11. Inspect the generated accessor and constructor with `javap -classpath work/v17 OrderId`. Write a migration note with the earliest allowed target in this experiment and explain why “Java SE 17 accepts it” does not say precisely when a feature first appeared.

### RT-20 Independent · replace a newer API without changing semantics

A team uses Java 21's `Math.clamp(long value, int min, int max)` with an `int` input but needs to keep Java 17 support. Implement a replacement for an interval with ordered integer bounds and throw `IllegalArgumentException` for reversed bounds. Run boundary cases, extreme integers and invalid ranges. Verify compilation with `--release 17` and verify equivalence on Java 21 for at least five cases. Document the weakness of compiling against a newer platform library while selecting only an old class format. Cost is constant for each call.

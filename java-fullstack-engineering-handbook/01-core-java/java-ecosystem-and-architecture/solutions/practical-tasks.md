# Independent practical task solutions

The solutions use the topic directory as the working directory. Keep generated outputs in `work/`. The chapter's automated verifier covers the shared example implementations. These solution variations are practice code and are independently classified in the validation report.

## RT-02 · explicit UTF-8 export

```java
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

class Export {
    public static void main(String[] args) throws java.io.IOException {
        if (args.length != 1) {
            System.err.println("Usage: Export <path>");
            System.exit(2);
            return;
        }
        Files.writeString(Path.of(args[0]), "caf\u00e9\n", StandardCharsets.UTF_8);
    }
}
```

Save as `Export.java`. Run `java Export.java work/export.txt`, then `java -Dfile.encoding=COMPAT Export.java work/export.txt` and inspect each result with `od -An -tx1 work/export.txt`. The Unicode escape removes a source file encoding variable. `Files.writeString` recreates or truncates the file by default and throws on an inaccessible destination. A buffered writer is useful for larger output. Use the same charset for either route. Cost is proportional to encoded content length, which is fixed here.

## RT-04 · check the intended JDK

```bash
#!/usr/bin/env bash
set -euo pipefail
: "${JAVA_HOME:?Set JAVA_HOME to a JDK 21 installation}"
for tool in java javac; do
    executable="$JAVA_HOME/bin/$tool"
    if [[ ! -x $executable ]]; then
        printf 'Missing executable %s\n' "$executable" >&2
        exit 1
    fi
    if ! version=$("$executable" --version 2>&1); then
        printf '%s failed: %s\n' "$tool" "$version" >&2
        exit 1
    fi
    first_line=${version%%$'\n'*}
    if [[ ! $first_line =~ ^(java|openjdk|javac)[[:space:]]21([.[:space:]+-]|$) ]]; then
        printf 'Expected Java 21 from %s, received %s\n' "$executable" "$first_line" >&2
        exit 1
    fi
    printf '%s\n' "$first_line"
done
```

The program uses `--version`, whose first line has an unquoted version in the tested OpenJDK build. An enterprise tool can use a supported toolchain resolver instead of parsing vendor output. A mock can emit `javac 17.0.12` and return 0 to test mismatch detection. The regex includes a boundary so a hypothetical feature 210 is rejected. Quote all executable paths.

## RT-06 · temporary build and smoke check

Put this script in the topic directory. It resolves the sibling source tree through its own real working location.

```bash
#!/usr/bin/env bash
set -euo pipefail
base=$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)
output=$(mktemp -d)
trap 'rm -rf -- "$output"' EXIT
javac --release 21 -d "$output/classes" "$base/examples/src/handbook/runtime/HelloRuntime.java"
jar --create --file "$output/hello.jar" --main-class handbook.runtime.HelloRuntime -C "$output/classes" .
actual=$(java -jar "$output/hello.jar" 'Ada Lovelace')
if [[ $actual != 'Hello, Ada Lovelace.' ]]; then
    printf 'Unexpected greeting: %s\n' "$actual" >&2
    exit 1
fi
printf '%s\n' "$actual"
```

Run from the topic and from `/tmp` using the script's absolute path. Put a temporary `javac` executable ahead of the real tool on `PATH` that returns 42. The `set -e` build stops and the `EXIT` trap still removes the work directory. Pipeline packaging with Maven would provide a more scalable dependency and build model.

## RT-08 · class header regression

Use the `assert_failure` helper and release gate block in [verify-runtime.sh](../../../scripts/verify-runtime.sh) as the full test implementation. Its compile step provides actual 65.0 and 61.0 class files. To test the extra Java 17 preview path, append `assert_failure 1 'Rejected: class version 65.65535 for Java 17' "${gate[@]}" 17 "$work/preview.header"` to the class gate cases. The preview fixture is a deliberately header-only byte sequence. Accepted classes must be real classes elsewhere in verification. Reading eight bytes has constant time and space with respect to the file's full size.

## RT-10 · preserve lazy class initialization

```java
class Deferred {
    static class Plugin {
        static { System.out.println("registered"); }
        static void run() { System.out.println("executed"); }
    }

    public static void main(String[] args) throws ClassNotFoundException {
        String binaryName = Plugin.class.getName();
        Class.forName(binaryName, false, Deferred.class.getClassLoader());
        System.out.println("discovered");
        Plugin.run();
        Plugin.run();
    }
}
```

Save as `Deferred.java` and execute `java Deferred.java`. The class literal and name lookup identify the class without executing its static block. Calling the static method actively uses it. Replace the three-argument lookup with `Class.forName(binaryName)` for an ordered comparison. In an application, an explicit initialization method keeps dependencies and error handling clear and makes unit testing easier.

## RT-12 · bounded stack use for a sum

```java
class ImportSum {
    static long sum(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be nonnegative");
        }
        long total = 0;
        for (long i = 1; i <= n; i++) {
            total += i;
        }
        return total;
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: ImportSum <n>");
        }
        System.out.println(sum(Integer.parseInt(args[0])));
    }
}
```

Input `0`, `1`, `10`, `100000` produces `0`, `1`, `55`, `5000050000`. The loop uses `O(n)` time and `O(1)` extra space. A `long` loop counter terminates for the largest `int` input, though that loop is expensive. The alternative `((long) n * (n + 1L)) / 2` has constant time and the product fits for all valid inputs here. A recursive version grows stack usage and offers no advantage for this operation.

## RT-14 · separate process and in-process timing

Create `work/Timing.java` and use the same JDK for cold and warm measurements.

```java
class Timing {
    static long work(int seed) {
        long sum = 0;
        for (int i = 0; i < 200_000; i++) {
            sum += ((i + seed) * 31) & 1023;
        }
        return sum;
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println(work(0));
            return;
        }
        long check = 0;
        for (int i = 0; i < 200; i++) {
            check ^= work(i);
        }
        for (int i = 0; i < 5; i++) {
            long start = System.nanoTime();
            check ^= work(i + 200);
            System.out.println(System.nanoTime() - start);
        }
        System.out.println("checksum=" + check);
    }
}
```

Compile once with `javac --release 21 -d work work/Timing.java`. Run `for n in 1 2 3 4 5; do time java -cp work Timing; done` and record `real` duration per process. Run `java -cp work Timing warm` once and use the first five output lines as nanosecond samples after warmup. Sort each cohort and take its middle value separately. Both modes make work visible. Reporting OS, CPU, VM version and sample count matters more than small differences between samples. Use JMH for repeatable application performance analysis.

## RT-16 · stage a checked artifact

Run this from the topic directory after making `releases/`. The staging folder is inside `releases/` so final artifact promotion by rename occurs on one filesystem. The exercises assume POSIX shell tools, `sha256sum` on Linux, and a controlled local release directory.

```bash
#!/usr/bin/env bash
set -euo pipefail
mkdir -p releases
stage=$(mktemp -d releases/.stage.XXXXXX)
trap 'rm -rf -- "$stage"' EXIT
source=examples/src/handbook/runtime
javac --release 21 -d "$stage/tools" "$source/ReleaseGate.java"
javac --release 17 -d "$stage/classes" "$source/HelloRuntime.java"
java -cp "$stage/tools" handbook.runtime.ReleaseGate 17 \
    "$stage/classes/handbook/runtime/HelloRuntime.class"
jar --create --file "$stage/hello.jar" --main-class handbook.runtime.HelloRuntime -C "$stage/classes" .
digest=$(sha256sum "$stage/hello.jar")
digest=${digest%% *}
mv -f -- "$stage/hello.jar" releases/hello.jar
printf 'target=17 sha256=%s\n' "$digest"
```

Change only the second compile target to 21 and confirm the gate rejects it before the `mv`. A bad source path fails in `javac` and does not overwrite the prior artifact. The program does not release a signature, and the digest alone does not demonstrate trusted provenance. In CI compile each module against its declared target, inspect dependencies, exercise a runtime 17 job and keep immutable artifacts by digest instead of a mutable filename. CPU and storage costs are dominated by compilation and artifact size rather than the header read.

## RT-18 · move the calculation out of JShell

```java
class CartTotal {
    public static void main(String[] args) {
        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: CartTotal <unit-cents> <quantity>");
        }
        int cents = Integer.parseInt(args[0]);
        int quantity = Integer.parseInt(args[1]);
        if (cents < 0 || quantity < 0) {
            throw new IllegalArgumentException("Values must be nonnegative");
        }
        System.out.println("total=" + ((long) cents * quantity));
    }
}
```

Run `java CartTotal.java 125 4`, `java CartTotal.java 0 7` and `java CartTotal.java 2147483647 2` for totals `500`, `0` and `4294967294`. Missing, negative and nonnumeric values fail visibly. In JShell use `(long) 125 * 4` to compare the first result. Casting the operands after multiplication would allow the `int` product to overflow before widening. An endpoint could parse and validate input in the request layer and keep the multiplication in a reusable method.

## RT-20 · preserve clamp behavior at target Java 17

```java
class Clamp17 {
    static int clamp(int value, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min must be <= max");
        }
        return Math.max(min, Math.min(value, max));
    }

    public static void main(String[] args) {
        if (args.length != 3) {
            throw new IllegalArgumentException("Usage: Clamp17 <value> <min> <max>");
        }
        System.out.println(clamp(Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2])));
    }
}
```

Compile `javac --release 17 -d work Clamp17.java`. Use the tuples `(-1,0,10)`, `(0,0,10)`, `(4,0,10)`, `(11,0,10)` and `(-2147483648,1,2147483647)`. Expect `0`, `0`, `4`, `10` and `1`. Compare those results with `Math.clamp` on JDK 21 and test a reversed range with both implementations. Comparison avoids subtraction overflow at extreme values. Users of `--release 17` catch the Java 21 API reference during compilation, even for an artificially low class format target.

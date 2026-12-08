# Java runtime scenario solutions

Commands are for a POSIX shell. Create a fresh scratch directory with `mktemp -d` and run commands inside it. Save each Java snippet to the filename given, and remove the directory when you finish. Where the directions use previous chapter sources or compiled classes, reference their absolute paths.

## SC-01 · runnable inventory JAR

`Inventory.java`:

```java
public class Inventory {
    public static void main(String[] args) {
        if (args.length > 1) {
            System.err.println("Usage: Inventory [location]");
            System.exit(2);
        }
        System.out.println("inventory=" + (args.length == 0 ? "all" : args[0]));
    }
}
```

```sh
javac --release 21 -d classes Inventory.java
jar --create --file inventory.jar --main-class Inventory -C classes .
artifact="$PWD/inventory.jar"
test "$(java -jar "$artifact")" = 'inventory=all'
mkdir -p 'different directory'
(cd 'different directory' && test "$(java -jar "$artifact" 'North Hub')" = 'inventory=North Hub')
status=0
java -jar "$artifact" extra extra 2> error.log || status=$?
test "$status" -eq 2
test "$(cat error.log)" = 'Usage: Inventory [location]'
```

The manifest establishes the entry point. The `-C` path keeps the package root inside the artifact and changing working directory verifies the launcher contract independently of source layout.

## SC-02 · preserve the result while removing retention

`Reconcile.java`:

```java
import java.util.ArrayList;
import java.util.List;

class Reconcile {
    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2 || (args.length == 2 && !args[1].equals("old"))) {
            throw new IllegalArgumentException("Usage: Reconcile <count> [old]");
        }
        int count = Integer.parseInt(args[0]);
        if (count < 0) {
            throw new IllegalArgumentException("count must be nonnegative");
        }
        long checksum = 0;
        if (args.length == 2) {
            List<byte[]> reports = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                byte[] report = new byte[4096];
                report[0] = (byte) (i & 63);
                reports.add(report);
            }
            for (byte[] report : reports) {
                checksum += report[0];
            }
        } else {
            for (int i = 0; i < count; i++) {
                checksum += i & 63;
            }
        }
        System.out.println(checksum);
    }
}
```

Compile with `javac --release 21 Reconcile.java`. Assert equivalence with `test "$(java Reconcile 0 old)" = "$(java Reconcile 0)"` and `test "$(java Reconcile 70 old)" = "$(java Reconcile 70)"`. The expected outputs are `0` and `2031`. The old path stores exactly the input values to the new sum, all within 0–63, so the addition order and sign match. Run `java -Xmx32m Reconcile 40000` and expect `1260000`. Keep real report production if it serves other consumers. In that setting aggregate as each report arrives and let it go out of scope afterward. Time stays linear, and extra retention falls from linear in report count to constant.

## SC-03 · diagnose and protect a Java 17 rollout

Compile the same source twice and preserve the directories. Run the following from the topic directory, with a new `work` folder.

```sh
source=examples/src/handbook/runtime
javac --release 21 -d work/tools "$source/ReleaseGate.java"
javac --release 21 -d work/too-new "$source/HelloRuntime.java"
javac --release 17 -d work/fixed "$source/HelloRuntime.java"
status=0
java -cp work/tools handbook.runtime.ReleaseGate 17 work/too-new/handbook/runtime/HelloRuntime.class || status=$?
test "$status" -eq 1
java -cp work/tools handbook.runtime.ReleaseGate 17 work/fixed/handbook/runtime/HelloRuntime.class
jar --create --file work/fixed.jar --main-class handbook.runtime.HelloRuntime -C work/fixed .
```

If `JAVA17_HOME` is configured, execute `"$JAVA17_HOME/bin/java" -jar work/fixed.jar Ada` and expect `Hello, Ada.`. Preserve the original first failure and record the two major versions, 65 and 61. Restore the last known compatible artifact in a live incident, then verify a freshly built artifact in a Java 17 CI job. The single header check is a fast precondition. A runtime test is needed because dependency and linkage problems can survive that check.

## SC-04 · log only explicitly selected metadata

`RuntimeInventory.java`:

```java
class RuntimeInventory {
    static String singleLine(String value) {
        StringBuilder safe = new StringBuilder(value.length());
        value.codePoints().forEach(codePoint -> {
            if (Character.isISOControl(codePoint) || codePoint == 0x2028 || codePoint == 0x2029) {
                safe.append(' ');
            } else {
                safe.appendCodePoint(codePoint);
            }
        });
        return safe.toString();
    }

    public static void main(String[] args) {
        if (!singleLine("first\nsecond\rthird\u2028fourth").equals("first second third fourth")) {
            throw new IllegalStateException("single line fixture failed");
        }
        System.out.println("runtime_feature=" + Runtime.version().feature());
        System.out.println("vm_name=" + singleLine(System.getProperty("java.vm.name", "unknown")));
        System.out.println("max_heap_bytes=" + Runtime.getRuntime().maxMemory());
    }
}
```

Run `java -Dhandbook.syntheticSecret=fixture-only RuntimeInventory.java > inventory.log`. Check three lines with `test "$(wc -l < inventory.log | tr -d ' ')" -eq 3` and assert `! grep -Eq 'handbook[.]syntheticSecret|fixture-only' inventory.log`. In production put the sanitizer fixture in a test and use structured fields with a vetted logger. Explicit selection removes dependence on remembering every sensitive property name.

## SC-05 · load two known compatible implementations

Make `shared/Renderer.java` and `shared/Host.java`:

```java
package shared;
public interface Renderer { String render(); }
```

```java
package shared;

import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

public class Host {
    public static void main(String[] args) throws ReflectiveOperationException, java.io.IOException {
        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: Host <old classes> <candidate classes>");
        }
        ClassLoader parent = Host.class.getClassLoader();
        URL oldPath = Path.of(args[0]).toUri().toURL();
        URL newPath = Path.of(args[1]).toUri().toURL();
        try (var oldLoader = new URLClassLoader(new URL[] {oldPath}, parent);
             var newLoader = new URLClassLoader(new URL[] {newPath}, parent)) {
            Class<? extends Renderer> oldType = oldLoader.loadClass("plugins.LocalRenderer").asSubclass(Renderer.class);
            Class<? extends Renderer> newType = newLoader.loadClass("plugins.LocalRenderer").asSubclass(Renderer.class);
            if (oldType == newType) {
                throw new IllegalStateException("Expected separate implementation types");
            }
            String oldOutput = oldType.getConstructor().newInstance().render();
            String newOutput = newType.getConstructor().newInstance().render();
            if (!oldOutput.equals("old") || !newOutput.equals("candidate")) {
                throw new IllegalStateException("Unexpected renderer output");
            }
            System.out.println(oldOutput);
            System.out.println(newOutput);
        }
    }
}
```

Create `old/plugins/LocalRenderer.java` and `candidate/plugins/LocalRenderer.java` with the following code. Change `old` to `candidate` in the second source file.

```java
package plugins;
public class LocalRenderer implements shared.Renderer {
    public String render() { return "old"; }
}
```

```sh
javac --release 21 -d host shared/Renderer.java shared/Host.java
javac --release 21 -cp host -d old-classes old/plugins/LocalRenderer.java
javac --release 21 -cp host -d new-classes candidate/plugins/LocalRenderer.java
java -cp host shared.Host old-classes new-classes
```

The host classpath contains only the parent classes. The parent's contract identity lets both plugin instances implement the same interface. Keep signed or otherwise authenticated artifacts and retain a known good renderer selection to roll back. Closing a URL loader releases associated resources where applicable. The classes can remain live if the application still holds instances or their loader. If code is untrusted, move it to a separate process with constrained permissions.

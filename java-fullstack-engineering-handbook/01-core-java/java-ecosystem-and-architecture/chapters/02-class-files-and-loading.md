# Class files, class loaders and initialization

## What the compiler writes

A class file is a binary format with a magic value (`0xCAFEBABE`), minor and major format versions, a constant pool, class and interface information, fields, methods and attributes. Method bytecode is an instruction sequence for a stack based abstract machine. Instructions change a frame's operand stack and local variables, branch or call other methods. The constant pool includes symbolic references and other constants used by the class. Entries and attributes also help the JVM verify the file, resolve methods and preserve metadata used by debuggers and frameworks. The JVM checks file format and verification constraints before safely relying on the bytecode.

Look at `HelloRuntime.main` with `javap -c`. `aload_0` loads the reference to the argument array into the operand stack, `arraylength` replaces that reference with its length, a conditional branch selects the route, and a later method call consumes the selected name. With the Java 21 compiler, string concatenation in the example can appear as `invokedynamic`. That output is a compiler choice. Explain the branch and method calls based on the actual disassembly instead of relying on offsets from another compiler version. JVM instructions are portable. The machine code produced later by a JIT depends on architecture and execution profile.

A Java 21 class file has major version 65, while Java 17 uses 61. An older runtime will reject unsupported class formats, often with `UnsupportedClassVersionError`. The deployment repair is to select a compatible runtime or rebuild the application and its dependencies for the intended release. `--release 17` is appropriate only if source, platform APIs and third party libraries all work at that target. Preview features require explicit compiler and runtime opt in and are bound to the matching feature release, so they are disabled in these examples.

## Where classes come from

In a typical modern JVM, bootstrap loads essential platform classes, the platform loader handles other platform classes, and the application loader handles the application class path and other appropriately configured user code. Built in module loading also follows module visibility rules. A custom loader can control where explicitly scoped classes come from. The inherited `ClassLoader.loadClass` implementation checks for an already loaded class, asks its parent (or bootstrap when there is no parent), and calls `findClass` when delegation does not find the class. Deliberately change delegation only for classes that require isolated loading. Broad child first loading can duplicate shared interfaces and break their packages or module constraints.

```mermaid
flowchart TD
    R[Resolve binary name using a loader] --> X{Already loaded by this loader?}
    X -->|Yes| Y[Reuse Class object]
    X -->|No| P[Delegate to parent or bootstrap]
    P --> Q{Found?}
    Q -->|Yes| Y
    Q -->|No| F[findClass may read bytes and define class]
    F --> W[Verify and prepare]
    W --> D[Resolve symbolic references as required]
    D --> I[Initialize at active use]
```

For ordinary named classes, runtime identity includes the binary name and the defining loader. Two definitions of `handbook.runtime.plugins.PluginMarker` can coexist when two loaders define the bytes. A cast between those types fails even though their names are identical. In a real plugin design, put the shared interface in the parent loader and have plugin implementations loaded by children. A class loader is an isolation mechanism for names and linkage. It does not constrain filesystem access or credentials. Run untrusted third party code outside the trusted process with a dedicated isolation boundary.

## Loading, linking, initialization

Loading finds or derives a binary representation and creates the runtime class representation. Linking includes verification, preparation and resolution. Verification checks structural constraints and the expected use of types. Preparation sets static fields to zero values where applicable and prepares runtime structures. Resolution maps symbolic class, field and method references to actual runtime entities. A JVM may resolve references lazily when first used or earlier according to specification constraints. Initialization runs class initialization logic such as static field initializer expressions and static initializer blocks after its initialization prerequisites are satisfied. Code reading a compile time constant may use the inlined value without initializing the declaring class. Java also coordinates initialization across threads so concurrent first use does not run it repeatedly.

Use `Class.forName("pkg.Type", false, loader)` when you need to locate metadata without triggering that class's initialization. Calling it with `true` requests initialization. A `ClassNotFoundException` typically indicates a failed explicit lookup. `NoClassDefFoundError` may indicate that the VM cannot define a needed class or that a prior initialization failed. A faulty first attempt can produce `ExceptionInInitializerError`, with subsequent active use in the same process producing `NoClassDefFoundError`. Preserve the earliest exception and avoid network calls and other fallible I/O in static initializers when a service can validate dependencies at an explicit startup boundary.

## Intermediate implementation

[LoaderProbe.java](../examples/src/handbook/runtime/LoaderProbe.java) loads [PluginMarker.java](../examples/src/handbook/runtime/plugins/PluginMarker.java) through the application loader and through one deliberately isolated loader. The isolated loader overrides `loadClass` for exactly one class name, synchronizes use of `findLoadedClass` and checks whether resolution was requested. Every other name delegates to the parent. It reads a fixed, bundled resource and closes the stream. The first two lookups use `initialize=false`. A third lookup initializes only the isolated class. The verification script checks the one initialization line and the identity results.

An enterprise event processor with a payment plugin could use the same architectural idea for independently versioned implementations. Measure the lifecycle and memory effects before adopting dynamic loading. Threads, caches or metrics callbacks that retain a loader can also retain its classes, preventing class unloading. One process per plugin provides stronger failure and trust isolation with more deployment and communication overhead.

## Production diagnostics

First check JAR entries, qualified names, module readability and actual launch options. Use `java -Xlog:class+load=info` in a small reproduction to record HotSpot class load origins. This flag and its output are implementation specific. Avoid permanently adding that volume of logs to production. If a library is present but resolution fails, compare both dependency versions and the loader that requests the class. A `NoSuchMethodError` can mean that code compiled against one library version loaded a different version at runtime. Runtime tracing and compiler success answer different questions.

# Runtime memory, execution and release compatibility

## Runtime areas

| JVM concept | Sharing and purpose | What to investigate |
|---|---|---|
| Heap | Shared area for Java objects and arrays in the JVM's abstract model | Retained object graph, allocation pressure, GC behavior and heap limits. |
| JVM stack | Separate per thread with invocation frames containing locals and an operand stack | Recursion depth, stack size and the number of active threads. |
| Program counter | Each thread tracks its current JVM instruction where defined | In debugging, look at the particular thread and frame. |
| Method area and run time constant pools | Shared logical area for structures associated with loaded classes | Class count, loader churn and metadata lifetime. |
| Native execution and memory | Native calls, buffers, stacks, VM structures and libraries may consume memory outside the Java heap | Process RSS and container limits alongside heap metrics. |

A local variable can contain a primitive or a reference. The reference may be held in a frame while the referenced object remains reachable from that frame or from other roots. A returned object need not disappear when the allocating method returns because another frame or a reachable field can retain it. HotSpot may eliminate an allocation or scalar replace an object when it proves the relevant behavior can be preserved. Treat the JVM specification as an abstract execution model and avoid deriving physical placement for individual values from source alone. HotSpot uses native memory for class metadata (metaspace) and a native code cache for compiled methods. These implementation details differ from the logical method area in the specification.

`StackOverflowError` commonly arises from excessively deep recursion. `OutOfMemoryError` is a family of failures that can involve the Java heap, native thread creation, direct buffers or metaspace. A container can also terminate the process at the operating system level, potentially leaving no Java exception. Inspect the error text, container event, thread count, heap size and available process memory before changing limits. Increasing `-Xmx` may leave less room for native costs under the same container memory limit.

## Interpreter and JIT

HotSpot can interpret bytecode and collect execution profiles. Frequently executed methods or loops may be compiled to machine code. With tiered compilation, code can go through different compilation levels as execution continues. An optimization such as inlining can depend on observed receiver types. When the VM's assumptions stop holding, it can deoptimize and continue with a safe execution path. Optimizations can remove dead work, reuse values or eliminate some object allocations. Native code may differ by CPU, VM version, options and workload. A single stopwatch measurement around an unused calculation is weak evidence of performance.

[WorkloadProbe.java](../examples/src/handbook/runtime/WorkloadProbe.java) runs a small fixed computation and prints a checksum so the work has a visible result. Start with its default output and use HotSpot's `-XX:+PrintCompilation` in a second run. Which methods appear and when can vary. This is an observation exercise. For a performance decision, use a benchmark harness such as JMH with warmup, forks and realistic input distributions, then confirm the effect on application latency, throughput and resource use under representative load. For startup sensitive workloads, measure cold starts separately from steady state.

## Reachability and garbage collection

An object is eligible for ordinary collection once it has no relevant path from a GC root, subject to the semantics of special reference types. Live stack references, static fields of live classes and native references can participate in reachability. A cycle with no path from roots is collectible. Eligibility does not promise prompt reclamation. Many collectors exploit lifetime patterns such as objects dying soon after allocation. Some collection phases stop application threads while others can do useful work concurrently. The time spent, frequency and memory headroom depend on the collector, allocation rate, live set and configuration.

`-Xlog:gc` is a HotSpot diagnostic option. `-Xms` and `-Xmx` select initial and maximum Java heap sizes, with actual behavior subject to the chosen VM and platform. The workload example keeps only a rotating fixed set of references during the allocation mode. An allocation counter may be high without a leak. For a suspected leak, compare retained memory after comparable GC cycles and identify paths from roots before changing collector flags. Logs alone rarely identify the offending objects. Heap dumps can contain secrets and user data. Use controlled local reproductions or handle production dumps under the system's data access rules.

Garbage collection handles managed memory. It cannot replace deterministic `close()` for input streams, sockets and similar resources. Use try with resources where available. `System.gc()` is a request whose treatment depends on the runtime and its configuration. The sample never needs it. Arbitrary forced collections can hurt latency and distort performance measurements.

## Advanced example and release practice

[ReleaseGate.java](../examples/src/handbook/runtime/ReleaseGate.java) reads the first eight bytes of a local `.class` file with `DataInputStream`. It checks magic, rejects a truncated header, reads version fields as unsigned values, and checks the expected Java 17 or 21 maximum. It rejects preview minor version `65535` for this policy. The CLI returns status 0 for an accepted header, 1 for a rejected or unreadable file and 2 for bad usage. The gate demonstrates one narrow build policy. It doesn't validate bytecode, authenticate provenance, examine every JAR entry or verify dependency APIs. For a real release, walk the full dependency closure with tools appropriate to the build and run integration tests on the deployable runtime image. Multi-release JARs need an entry selection policy that mirrors the target runtime.

Version changes are an operational event. Record the JDK used for compilation, target release, runtime distribution and patch, operating system and image digest. Move updates through CI, a staging test and a controlled rollout with a recent rollback target. Compare behavior on TLS clients, locale sensitive transformations, error paths and warmup. Java releases follow a regular feature cadence, with vendor update policies for maintenance and LTS lines. Plan feature upgrades separately from routine security patches. A support policy should explain who owns JVM updates and what evidence a release needs.

## Troubleshooting sequence

1. Inspect the running process or image's Java version and settings. Confirm it matches the intended release and distribution.
2. For version or classpath errors, inspect the failing class file, artifact entry path, dependency set and launch mode before changing startup flags.
3. For crashes or stalls, capture a minimal reproduction with matching inputs and preserve the first failure, JVM logs and container resource signals.
4. Compare warm versus cold behavior and heap usage versus total process memory. Change one variable at a time and rerun the same workload.
5. Check recovery on the actual deployable artifact. An IDE run against a different local JDK does not cover the production launch configuration.

# Glossary

| Term | Meaning in the handbook |
|---|---|
| Artifact | The named build output that moves from CI to deployment, such as an executable JAR. |
| Binary name | A Java class name used by the runtime, including the package and `$` separators in ordinary nested class binary names. |
| Bytecode | Instructions encoded for the JVM's abstract machine. |
| Classpath | Locations searched for application classes and resources under the selected launch mode. |
| Defining loader | Loader responsible for defining a class and contributing to its runtime identity. |
| Frame | Runtime state for a method invocation, including locals and operand stack. |
| GC root | Starting point the collector uses to decide which objects are reachable. |
| HotSpot | The JVM implementation used by the OpenJDK distribution tested in this handbook. |
| JAR | Java archive containing class and resource entries and possibly a manifest. |
| JDK | Java Development Kit, including the runtime and development tools. |
| JIT | Just in time compilation of executing code to native machine code. |
| JVM | Java Virtual Machine, which defines and implements the class execution environment. |
| Linkage | Verification, preparation and reference resolution that connects loaded classes to the runtime. |
| Metaspace | HotSpot's native memory area for class metadata. |
| Runtime image | Packaged JVM, libraries, platform modules and support files necessary to run an application. |
| Warmup | Time needed for the JVM and application to exercise typical code paths and reach representative behavior. |

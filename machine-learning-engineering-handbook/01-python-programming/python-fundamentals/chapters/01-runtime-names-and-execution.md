# CPython execution, names and object identity

| Field | Value |
|---|---|
| Phase and module | 1 · Python programming for machine learning, Python fundamentals |
| Level and priority | Beginner to intermediate, P0 |
| Practice time | 6–9 hours including case work |
| Prerequisites | Read a small program, change directories and run a command |
| Environment | CPython 3.12, examples use only the standard library |
| Related roles | ML engineer, data scientist, data engineer, model serving engineer |
| Verification date | 2026-12-08, against the [CPython source](../references.md) and local interpreter |

## Learning objectives

Explain how Python source reaches execution, identify where names bind, distinguish equality from identity, and use a file based run to reproduce a stateful notebook failure. Inspect a function's code and defaults and validate a small data boundary before releasing a profile to another stage.

## Python and CPython

Python specifies language behavior. CPython is an implementation and the runtime used in this chapter. A developer can rely on defined evaluation order, function argument rules and binding semantics across compatible implementations. Details such as bytecode opcodes, stack layout, specialization thresholds and immediate reclamation under reference counting belong to particular runtime designs. Machine learning environments commonly pair CPython with native extensions such as NumPy. Python still sequences the pipeline even when an array operation or accelerator kernel executes elsewhere. Reproducing a run requires its interpreter, application revision, dependency environment and declared input. Capturing only `python --version` leaves many of those inputs unstated.

`python path.py` treats the file as the main script. `python -m package.module` locates the module with Python's import machinery and then executes it as the program's main entry. Module execution is useful when relative imports and project package structure matter. `python -c 'code'` executes a provided command string. The interactive interpreter evaluates input while retaining definitions in its session. These invocation patterns can have different imports and runtime metadata. In a script, `if __name__ == "__main__":` lets you run a command line entry point while keeping reusable functions available on import without triggering the CLI.

## What runs when

CPython tokenizes and parses source, constructs syntax structures, and compiles a code block into a code object. Code objects carry bytecode and metadata, including constant tables, referenced names, local variable information and source positions. A function's code object describes execution of the body. The function object adds the module global namespace, defaults and closure information. Executing a `def` creates and binds that function to a name. The body runs later when called. A module that invokes model training at top level can cause side effects merely by being imported. Guard orchestration or provide an explicit function so that a profiling or testing tool can import the component without triggering a job.

An execution frame holds the state needed for a particular use of a code block. It provides access to globals, local slots and temporary operands while the implementation moves through the code. In CPython 3.12 the internal interpreter frame can exist without an immediately materialized Python frame object. An investigation using `inspect` or a traceback can expose the Python level view. That view can retain local objects. Keeping large tracebacks or frames alive in a service can keep associated data and buffers reachable. Use lightweight failure information for telemetry and handle real trace details in a restricted diagnostic path.

```mermaid
flowchart LR
    S[Source text] --> P[Tokenizer and parser]
    P --> C[Compiler and code object]
    C --> M[Execute module code in namespace]
    M --> F[Define function with defaults and code object]
    F --> R[Call function with arguments in execution frame]
    R --> O[Return value or exception]
```

The intermediate [bytecode demo](../examples/bytecode_demo.py) uses `compile` with mode `exec` to create a code object from a fixed source string. `exec` executes that definition in the demo namespace. The definition binds `scale`. Calling it pushes the selected input and default factor through a multiplication and a return in the interpreter's model. `dis.dis(scale)` shows implementation details such as `LOAD_FAST` and `BINARY_OP` in CPython 3.12. Adaptive specialization can change the representation observed after repeated calls when `adaptive=True` is selected. Avoid treating disassembly text or instruction numbers as stable interfaces. The demo uses known source bundled with the program. It is inappropriate to run `eval` or `exec` on data received from a dataset, browser or model output. Keep data as values and use a parser for the expected format.

Imported modules may use a validated `.pyc` cache, depending on the loader and runtime settings. Bytecode caching avoids some compilation work on import and is implementation and version sensitive. A `.pyc` file is not a trained model, a proof of source integrity or a sandbox. Keep reproducible source and dependency records with the deployment. Inspect `sys.executable` when an import fails and the same command appears to work in another shell. An editor kernel or executable can select a different package environment from an activated terminal.

## Objects, names and references

An object has identity, a type and a value. A Python name binds to an object. Assignment of the form `alias = original` binds another name to the object already found under `original`. It performs no automatic deep copy. Mutating a list through either name changes the shared list. Rebinding one name makes that name point to another object and does not move other references. The [binding demo](../examples/binding_demo.py) starts with one list, takes a shallow list copy, appends through an alias and rebinds the alias. The result shows the mutation in the base list but not in the copy.

```mermaid
flowchart LR
    B[base] --> L[Feature list with latency and bytes]
    A[alias after rebinding] --> E[Independent errors list]
    S[snapshot] --> C[Shallow copy with latency]
```

`is` checks whether two references refer to the same object. `==` asks the types to compare values and can have type specific behavior. Use `is None` for the unique absence sentinel. Two equal mutable lists can be separate and safe to mutate independently at the top level. A shallow copy replicates an outer container and reuses its element references. If its elements are mutable dictionaries or lists, both copies can still mutate a shared child. A deep copy can duplicate nested state, respecting memoization and type hooks. It costs time and memory and is inappropriate as a universal pipeline rule, especially when the graph includes large arrays, model handles or open resources. Prefer clear ownership, immutable configurations where practical, and explicit copies at boundaries where mutation is intended.

Mutable defaults illustrate definition versus call time. `def collect(x, values=[]):` creates one list at function definition, and calls using that default share it. A feature extractor tested once can pass and still leak prior batch state in a worker. Use an immutable default or a sentinel when a new per call object is needed. `None` works when it is not itself a meaningful input. Create `[]` inside the function only after noticing that no list was supplied. A caller supplied mutable object can also be shared, so document whether you mutate, copy or consume it.

## Scope, binding and failure

A function usually resolves ordinary names through local, enclosing function, global and built-in namespaces. This lookup is often taught as LEGB. It is a mnemonic and does not cover every class and comprehension detail. If a function binds `count` anywhere in the body, ordinary access to that name in the same function is local unless declared `global` or `nonlocal`. Reading that local before an assignment raises `UnboundLocalError`. `global` targets the module namespace. `nonlocal` targets an existing enclosing function binding and is useful in closures with deliberately private state. An ordinary class suite is an execution block with its own namespace. Methods do not capture its attributes as bare enclosing function names. Use `self`, `cls` or an explicit class name to select an attribute.

```python
count = 7

def broken_update():
    count = count + 1
    return count

def next_count(count):
    return count + 1
```

`broken_update()` raises `UnboundLocalError`. Assignment marks `count` local to that function, so the right hand side reads a local before initialization. `next_count(7)` returns `8` because the parameter binds a local before the body evaluates it. Passing data explicitly supports testing, makes job retries easier to reason about, and avoids cross request mutation in model servers. Use a small test that calls the same function twice with the same inputs and compares results. For a legitimate stateful component, test sequence, reset and partition behavior separately.

## Diagnostics and alternatives

| Symptom | First evidence | Engineering repair |
|---|---|---|
| Notebook works after running a later cell first | Restart the kernel and run once top to bottom | Move definitions and inputs earlier or import tested functions. |
| `ModuleNotFoundError` appears only in a worker | Log `sys.executable`, run command, package build and working directory | Use the intended environment and supported package entry point. |
| Feature list changes across independent runs | Compare object identities and inspect defaults and in place operations | Build fresh configuration or copy at a documented boundary. |
| Bytecode output changes after Python update | Compare implementation and feature versions | Assert semantic output. Use disassembly as diagnosis rather than a portable contract. |
| A failing job leaves a large allocation rich traceback | Check retention of caught errors and frames | Preserve necessary metadata and discard unintended references. |

A REPL is effective for checking a hypothesis about one expression. A command line script creates a repeatable entry point and exit status. A notebook is useful for annotated exploration and visual analyses when run order, dependency versions and data are explicit. A library module is better when several training or serving paths need the same validated transformation. Prefer a simple deployment interface and shift exploratory dependencies out of a minimal runtime environment.

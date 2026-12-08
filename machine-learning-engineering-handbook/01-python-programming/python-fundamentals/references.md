# Python runtime source verification

Checked on 2026-12-08 against the version tagged CPython 3.12.14 repository and local executable behavior.

| Topic | Primary material examined | Evidence |
|---|---|---|
| Execution frames and name binding | [Execution model](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/executionmodel.rst) | Blocks, frames, local binding and name resolution rules. |
| Identity and function representation | [Data model](https://github.com/python/cpython/blob/v3.12.14/Doc/reference/datamodel.rst) | Object identity and type, code object attributes and user defined functions. |
| Bytecode and dispatch | [dis module](https://github.com/python/cpython/blob/v3.12.14/Doc/library/dis.rst), [interpreter evaluation source](https://github.com/python/cpython/blob/v3.12.14/Python/ceval.c) | Version specific disassembly, adaptive options and interpreter frame behavior. |
| CLI and entry | [Command line reference](https://github.com/python/cpython/blob/v3.12.14/Doc/using/cmdline.rst) | Distinction between `-m`, `-c` and script invocation. |
| Defaults and argument binding | [Control flow and functions](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/controlflow.rst) | Argument binding and definition time defaults. |
| Copy semantics | [Copy library documentation](https://github.com/python/cpython/blob/v3.12.14/Doc/library/copy.rst) | Assignment versus shallow and deep copy. |
| Parsing and file paths | [JSON library](https://github.com/python/cpython/blob/v3.12.14/Doc/library/json.rst), [Pathlib documentation](https://github.com/python/cpython/blob/v3.12.14/Doc/library/pathlib.rst) | `object_pairs_hook`, repeated key behavior, decode and file access APIs. |

The direct `docs.python.org` execution model URL returned HTTP tunnel 403. Its version matched documentation was retrieved from CPython's upstream repository. PEP 659 in the research index is additional reading. Local output from the tests and notebook is recorded in the [validation report](../../VALIDATION-REPORT.md).

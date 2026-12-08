# Python functions, collections and reproducible work

Names bind objects. Assignment to a collection does not copy it. Use a new list when transferring ownership, and understand shallow copies retain nested child references. Use dictionaries for keyed lookup, sets for membership, tuples for simple immutable records and generators when you need lazy streaming. A function's default argument is evaluated at definition time. Use `None` plus local allocation for mutable optional inputs. Specify exception boundary, explicit input units and type hints. Type hints assist tools and do not validate input at runtime.

Use a dataclass or ordinary class to combine behavior and data when it provides a real invariant. Composition keeps policy independently testable. Iterators can be exhausted, and context managers should close resources on success and failure. Threads can be appropriate for concurrent I/O, while Python computation may need native vectorization or processes. Document platform-specific behavior, and measure workload before optimizing. Test pure functions with controlled fixtures and verify CLI failures separately. Record interpreter, environment, input, seeds and dependency lock. Always restart the notebook kernel when checking reproducibility.

## Interview and revision

Explain when iterators are consumed, why default mutable parameters leak state and why copying only an outer list can still alter shared records.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [CPython 3.12.14 control flow and functions](https://raw.githubusercontent.com/python/cpython/v3.12.14/Doc/tutorial/controlflow.rst)

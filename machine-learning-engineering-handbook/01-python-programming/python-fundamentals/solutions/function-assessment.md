# Python functions assessment answers

1. `def` binds a function and evaluates defaults; body executes on a call.
2. Argument is the supplied input, parameter is the bound name or variadic slot.
3. Passing objects shares references; parameter rebinding changes only the local binding.
4. Comma-separated return values form a tuple, which can be unpacked into matching names.
5. `/` marks preceding positions as positional-only, `*` starts keyword-only, ordinary intermediate slots accept appropriate names or positions.
6. `*values` and `**opts` collect tuple and mapping in definitions. In calls they expand the iterable and mapping into arguments.
7. Missing, unexpected, duplicate and forbidden position/key can fail at binding.
8. A mutable default is shared across omitted calls and can leak state.
9. When explicit None is already a valid meaning distinct from omitted.
10. Check local, enclosing, global module, then built-ins for typical function names.
11. Assignment marks the name local in that scope. Reading it before a local assignment fails.
12. `global` targets module binding; `nonlocal` targets an enclosing function binding.
13. Closure resolves captured binding at invocation; a loop may have left one shared last value.
14. It holds frozen training statistics and applies a formula only.
15. Tuple storage enables a two-pass calculation. Online or merged statistics require an alternative numerical method and merge policy.
16. Mean 2; population scale 1.
17. `(9−2)/1 = 7`.
18. Scale fallback 1, transform 1.
19. 2.0 and TypeError respectively.
20. TypeError because value is positional-only.
21. None.
22. `[2,2,2]`.
23. `(1,5)`, `(1,0)`, `(2,6)`.
24. Accumulated lengths 1 and 2. If holding both references and inspecting later, both may point to length 2.
25. Mean 2, scale 2, result -2.
26. With positional-only `train`, keyword call should fail. Verify actual callable signature and wrapper forwarding.
27. Avoid local reassignment by passing the value or use a correctly scoped declaration, then test binding visibility.
28. Keep argument contract failure distinct from domain numeric errors and preserve cause safely in diagnostics.
29. Use explicit per-run factories or sentinel allocation. Check explicit shared-history policy separately.
30. Refit has been accidentally coupled to transform. Fit only on training, persist frozen stats, and assert held-out/serve calls can't alter them.
31. Verify artifact digest, trusted provenance, version, fields and finite positive scale. Parse data, then reconstruct a known function locally.
32. Reproduce fitting on `[1,3]`, change held sample and original training list after fit, and assert fitted count, mean and scale unchanged.
33. Example: `measure(value, /, *, allow_zero=True, unit="seconds")` with explicit validation and tests for invalid unit and omitted policy.
34. A local closure can collect per-run counters; use locks or a managed thread-safe metric, then merge independently keyed worker results with retry semantics.
35. Combine weighted `count×mean` under the chosen precision policy. Averaging fold means without weights differs when sizes differ. A mean alone gives no sample count or correct variance merge inputs.

# CPython execution and data boundaries assessment

Answer before consulting [the key](solutions/assessment.md). Score one point per explanation with the right mechanism or correct calculation. For predictions, say which behavior comes from the language and which observation depends on CPython.

## Concepts (15)

1. Separate the Python language from CPython's implementation role.
2. What changes between source, code object and active frame?
3. How does a function object differ from its code object?
4. What is the default argument evaluation time?
5. Distinguish module import from running a module as main.
6. Explain how `python -m` helps with package entry points.
7. Why can disassembly differ while the result stays the same?
8. Compare assignment, shallow copy and deep copy.
9. Explain the purpose of `is None`.
10. Describe why a local name can be unbound despite a global of the same spelling.
11. How does a closure retain state that a factory's caller can use later?
12. Why is the byte cap enforced before UTF-8 decoding?
13. Why use exact integer checking for a strict JSON schema?
14. Describe how a generator retains work state between items.
15. How can you prove the program has no partial output after a late failure?

## Calculations (5)

16. Compute count, sum, min, max and mean for `[12,25,31,32]`.
17. Combine partitions of counts 2 and 5 and totals 8 and 52. Compare the result to their unweighted average of means.
18. Compute the combined mean of one empty partition and `[1,2,6]`.
19. At byte cap 16,384 including newline, how many spaces can a 16 byte record add before a single newline?
20. With `B=16,384` as max line bytes and `n` valid rows bounded by 1,000,000 each, give a bound for total and discuss streaming extra memory.

## Code output (5)

21. What happens after `x=[1]; y=x; y.append(2); y=[]; print(x,y)`?
22. How many values does calling a default list appender twice retain if both calls omit the list?
23. What do `isinstance(False,int)` and `type(False) is int` return?
24. A `def f(): return hidden` is executed before `hidden=4`. What does a later call return in the same module?
25. What happens when `def f(): value = value + 1` is called while `value=10` exists in module scope?

## Debugging an ML pipeline (5)

26. A fresh notebook cannot import a preprocessing library that worked yesterday. What evidence do you need first?
27. Validation accuracy changes when feature cells run twice. How would you isolate a mutable config leak?
28. A batch reader gets killed despite a small number of rows. What size assumptions should you review?
29. Partitions report the expected mean but the overall dashboards disagree. Where do you inspect the aggregation?
30. An inference worker reports success after a traceback appeared in logs. How do you test status and output semantics?

## Engineering scenarios (5)

31. A deployment compares CPython bytecode text across patch releases. Propose a stronger compatibility check.
32. A training and serving path disagree on boolean feature values. What contract should they share?
33. A consumer needs median latency but receives only min, max, count and mean. What are its design choices?
34. A retry can deliver a partial summary twice. How do you keep merge arithmetic correct?
35. A scientist wants to share error examples from a real corpus. What should be in a test fixture and diagnostic event?

## Completion test and proficiency

Build a repeatable probe that profiles a synthetic batch, rejects a malformed final row, and independently compares the valid result to a hand calculation. Describe the difference between import, compilation and invocation. Demonstrate a shallow alias and a corrected configuration boundary. Execute the notebook from a clean kernel and share interpreter version, commands, outputs and assumptions.

- [ ] I can reproduce execution from a clean process.
- [ ] I can distinguish object identity, copy and scope behavior.
- [ ] I can validate a strict data boundary and assert failure handling.
- [ ] I can compute and merge summaries for uneven partitions.
- [ ] I can show how the first two checks transfer to a preprocessing job.

Level 0 is unfamiliar. Level 1 recognizes terms. Level 2 explains mechanisms and earns at least 22/35. Level 3 implements the test with guidance. Level 4 completes it independently and earns at least 29/35. Level 5 additionally designs and verifies an operational data contract with a justified resource and failure policy. The scores alone do not meet the implementation levels.

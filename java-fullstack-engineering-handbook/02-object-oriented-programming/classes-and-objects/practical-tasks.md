# Classes and objects practice

Use an isolated copy of the example when changing source. Run `./verify.sh` before and after experiments and compare with [worked answers](solutions/practical-tasks.md).

1. **Read a transition.** Start with four units. Take three, add two, and take four. Record the return values and final units.
2. **Create two objects.** Construct two lots with the same fields. Mutate one and prove the other is a separate receiver.
3. **Test an alias.** Assign one lot to two variables. Take one through the alias and assert the original variable sees it.
4. **Keep a snapshot.** Hold the value returned before a mutation. Check it against a value from a newly constructed matching lot.
5. **Exercise argument validation.** Try blank SKU, a zone containing punctuation, and negative or excessive initial units. Record the exception type.
6. **Test construction delegation.** Compare both public constructors when the full constructor receives zero. Trace where validation takes place.
7. **Separate denial from misuse.** Compare a withdrawal larger than available stock with a withdrawal of zero.
8. **Prove overflow safety.** Start at one and try to add `Integer.MAX_VALUE`. Check that quantity stays at one.
9. **Read initialization output.** Predict which lines occur once and twice. Confirm by running the verifier.
10. **Compile a diagnostic.** In a scratch class, declare a parameterized-only base constructor and omit the child call. Fix the source and recompile at release 21.
11. **Review a mutable field.** Sketch a lot with a `final List<String>` of tags. Supply a construction copy and a read method that avoids representing mutable list state externally.
12. **Contrast an oracle and implementation.** Create an independent reference model with a `long` intermediate. Design a deterministic sequence for denied and successful adds and takes and compare every resulting state.

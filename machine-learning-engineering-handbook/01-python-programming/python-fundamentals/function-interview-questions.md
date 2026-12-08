# Python functions and scope interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What does `def` execute? | It creates and binds the function and evaluates defaults. Body runs on call. | Assume defaults wait until first call. | When does a default clock read happen? |
| 2 | Argument vs parameter? | Arguments are call inputs. Parameters are names bound in the signature. | Equate position with name. | What does an unexpected keyword do? |
| 3 | Are arguments copied deeply? | Calls bind references to objects. Rebinding has local scope; reachable mutation may be shared. | Copy on every call. | How do you protect training input lists? |
| 4 | What if a function has no return? | Falling off the end returns None. | Expect implicit last expression. | How catch this in tests? |
| 5 | How return two results? | Return a tuple and unpack it explicitly. | Think multiple result slots exist independently. | When is a dataclass clearer? |
| 6 | What does `/` mean? | Earlier parameter slots are positional-only. | Pass `value=...` to a positional-only callable. | Why preserve freedom to rename? |
| 7 | What does bare `*` mean? | Following parameters must be supplied by name. | Think it consumes a series. | How make `limit` explicit? |
| 8 | What is `*values` in a definition? | Captures extra positional values into a tuple. | Expect list of keys. | Compare with `*values` in a call. |
| 9 | What is `**options`? | Captures extra keywords into a mapping of names and values. | Forward unknown options without policy. | What happens for duplicate key arguments? |
| 10 | When can binding raise TypeError? | Before body for missing, extra, duplicate or wrong-position inputs. | Catch changing a numeric guard only. | How distinguish body validation? |
| 11 | Why is a mutable default risky? | Same object is shared by omitted-argument calls. | Each call gets empty list. | Implement a sentinel replacement. |
| 12 | Does None always mean omitted? | Only when design chooses it unambiguously. | Erase None as a valid data value. | How would you make a private sentinel? |
| 13 | How does LEGB guide lookup? | Local, enclosing function, global module, built-in for typical function names. | Every assignment always changes global. | Explain UnboundLocalError. |
| 14 | What makes a name local? | A binding in a function generally makes it local unless declared global/nonlocal. | Read a global before local assignment and assume it automatically works. | How replace using explicit input? |
| 15 | `global` vs `nonlocal`? | Rebind module vs an existing enclosing function name. | Global means cross-process state. | What scope has a returned counter? |
| 16 | Do closures copy captured data? | They reference bindings and can share mutable objects. | Assume a deep snapshot. | Which fields of Fit are safe here? |
| 17 | Why do loop lambdas often all use the last value? | They resolve a shared loop binding at call time. | Think function source is compiled once per numeric value. | Fix with a factory. |
| 18 | What if you mutate an enclosing list? | Rebinding is unnecessary for method mutation, while assigning to that name changes the binding context. | Always declare nonlocal for `.append`. | Explain aliasing. |
| 19 | Are separately made counters independent? | Factory invocations create separate enclosing state under this implementation. | Global count with one shared object. | How merge metrics across workers? |
| 20 | Why separate fit and transform? | Fit learns stats from training; transform must reuse those values. | Learn from validation batch. | Detect refitting in a test. |
| 21 | Population versus sample spread? | Population formula uses n; sample variance typically uses n−1. | Switch denominators without contract. | Compute for [1,3]. |
| 22 | How handle nearly zero std? | Use a defined constant feature policy such as fallback scale one. | Divide by zero or amplify noise silently. | Persist learned policy in a model artifact. |
| 23 | Is `frozen=True` a recursive freeze? | It prevents ordinary field assignment; children can remain mutable. | Pass shared list into frozen record and assume isolated. | Why are scalar stats okay here? |
| 24 | What are complexity bounds for fit and transform here? | Fit O(n) time and memory; fixed-bounded serving is O(1) per value. | Claim constant memory because input may be iterable. | What would streaming fitting require? |
| 25 | How restore a fitted callable safely? | Validate data-only stats and version, reconstruct a trusted transform. | Load arbitrary serialized code. | What signature and provenance would you verify? |

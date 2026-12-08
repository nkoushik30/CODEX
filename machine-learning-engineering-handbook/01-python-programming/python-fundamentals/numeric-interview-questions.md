# Python numerics and control flow interview bank

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is dynamic typing? | A name can bind different object types. Operations still depend on actual types. | No runtime type restrictions. | What does a type hint change? |
| 2 | Is `bool` an `int` subclass? | Yes. A generic integer test can admit flags as counts. | Accept `True` as a domain quantity by accident. | How would you enforce exact built-in integers? |
| 3 | Why collide `1` and `True` as keys? | They compare equal and obey matching hash behavior. | Assuming dictionary distinguishes by type automatically. | How would you tag cases that must remain separate? |
| 4 | Does assignment copy a collection? | It binds another reference to the same object. | Treating assignment as a deep copy. | Which mutations should be visible? |
| 5 | What does `is None` test? | Identity with the absence sentinel. | Treating it as any falsy feature. | Compare 0 with `None`. |
| 6 | Why is `bool("False")` true? | A nonempty string is truthy; the content is not a parser instruction. | Using bool conversion to interpret text tokens. | What grammar would be accepted? |
| 7 | Are Python integers limited to 64 bits? | Ordinary `int` can grow, but conversion or output contracts may be bounded. | Ignoring fixed-width NumPy casts. | What happens converting a huge int to float? |
| 8 | Does `int(-2.9)` floor? | It truncates toward zero to -2. | Confusing with `//`. | How would a schema reject fractional fields? |
| 9 | What is the result of `-7//3`? | -3, so the quotient is floored. | Returning -2. | Verify the remainder identity. |
| 10 | Can `float("NaN")` parse? | Yes. Validate finiteness separately before model or JSON output. | Assuming parsing validates domain. | What about `float("inf")`? |
| 11 | Why parse with `Decimal` first? | Keep exact source-bound checks before the final approximation. | Assuming all floats preserve decimal text. | Which scale belongs in a learned feature? |
| 12 | Why bound input grammar? | Control schema meaning, compatibility and resource use. | Accept every form swallowed by a permissive parser. | Should exponents and Unicode digits be accepted? |
| 13 | What does `0 or 5` yield? | 5, because `or` short-circuits on truthiness and returns an operand. | Treat it as missing-only default. | Use a missing sentinel to preserve 0. |
| 14 | Does `and` always return bool? | It returns an operand under truth rules. | Store arbitrary operand as a Boolean label without validating. | Evaluate `[] and 4`. |
| 15 | Difference between `and` and `&`? | The first can skip its right side; the second is an operator with type-defined bit or vector semantics. | Replace a guarded access with `&`. | How to combine NumPy masks? |
| 16 | What is `-2**2`? | -4; exponent expression binds before unary minus in this form. | Expecting positive 4. | How to force squaring a negative base? |
| 17 | How does chained comparison evaluate? | It can short circuit and evaluates the middle operand once. | Repeating an expensive or mutable middle computation. | Is this a type check? |
| 18 | What is `False == 0`? | True under numeric equality. Their domain roles can still differ. | Use equality as type validation. | What if a model feature must distinguish them? |
| 19 | Why use guards with `match`? | A guard refines a matching pattern. Order and successful guard evaluation determine an arm. | Treat a bare name as comparison to an arbitrary variable. | When is a simple if clearer? |
| 20 | What does `break` end? | It exits the innermost loop. A return exits the function. | Assuming nested loops all stop. | Show a proper first-match search. |
| 21 | When does loop `else` run? | After normal completion without an executed break, even with zero iterations. | Associating it with an `if` inside the loop. | Which fixture covers the empty case? |
| 22 | Is a generator reusable as input? | A given iterator is consumed; a fresh source or materialization is needed. | Double-pass on a one-shot generator. | What is the storage cost of fixing it? |
| 23 | Why use `enumerate(..., start=1)`? | Report stable source row indices, independent of filtered samples. | Reindex after removing rejects. | How would this change for partitions? |
| 24 | Is a list of valid results a streaming aggregate? | Input can be streamed while output retention still grows with result count. | Claim constant memory because input is an iterator. | Which metrics could remain fixed-size? |
| 25 | How do you detect parser drift between training and serving? | Share documented schema, synthetic fixtures and version identity; compare counts and transformations end to end. | Rely on aggregate missingness alone. | How would you expose type-specific errors without leaking data? |

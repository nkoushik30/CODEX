# Java program structure and types interview bank

Give the short answer, then justify it with the concrete mechanism. The follow-up changes one assumption to test transfer.

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a package? | A namespace for declared types that informs resolution and access. The classpath must contain its root. | Treating the package directory as the classpath. | How does `javac -d` arrange output? |
| 2 | Do imports load code? | They enable source name resolution. Runtime class loading has separate triggers. | Saying import installs a library. | What if two imported classes share a simple name? |
| 3 | Why is traditional `main` static? | It is invoked without an instance by the Java 21 ordinary launcher. | Assuming `new Main()` happens automatically. | Why not call `System.exit` inside a library? |
| 4 | Name versus keyword? | A reserved keyword participates in the grammar. `true` and `null` are literals. | Treating all reserved spellings as variable names. | Can `_` be an ordinary identifier? |
| 5 | Is `var` dynamic? | No. It infers a compile-time local type from an initializer. | Assign unrelated values after inference. | Why does `var x = null` fail? |
| 6 | Is `final List` immutable? | The reference cannot be reassigned. The list content can change. | Treating final as deep freeze. | What does `List.copyOf` protect? |
| 7 | Are all static final values inlined? | Only compile-time constants qualify for constant-expression treatment. A call or object initialization may not. | Assuming configuration fields are always live. | What changes for precompiled clients? |
| 8 | Primitive versus reference assignment? | Primitive values copy directly; reference values copy an object reference. | Assuming assignment clones an object. | What does a method parameter receive? |
| 9 | How many chars for one code point? | One BMP code point often fits one UTF-16 unit. Supplementary code points require two units. | Counting char values as complete user characters. | How would you count code points in a string? |
| 10 | What is `42L`? | A long literal. Suffix affects operand type before computation. | Thinking receiving variable changes literal evaluation. | Compare `1 << 40` with `1L << 40`. |
| 11 | Why does a long result still wrap? | `int + int` wraps before result widening. | Blame `long` itself. | Where should a cast occur? |
| 12 | What type is `byte + byte`? | Both operands promote to int. | Expecting byte result automatically. | Which constant assignments can fit a byte? |
| 13 | What does `(byte)130` produce? | `-126`, because only low eight bits survive, interpreted signed. | Expecting checked overflow. | Recover the unsigned value. |
| 14 | Difference between parse and cast? | Parse interprets text; cast converts already typed values. | Casting a string to int. | When would `Math.toIntExact` be useful? |
| 15 | Why guard an `Integer`? | Null unboxing fails. Guard predicate and iteration first. | Comparing null to a primitive value. | Can Boolean null also unbox? |
| 16 | What does `==` compare for wrappers? | Two reference operands use identity unless context requires primitive conversion. | Caching means identity is value equality. | Compare `Integer.equals(Long)`. |
| 17 | What does `Objects.equals` do with null? | It compares identical references first and otherwise calls equals when possible. | Thinking it converts numeric types. | What does this imply for DTO assertions? |
| 18 | What is `"x" + 1 + 2`? | `x12` because additive operators group left to right and concatenate. | Assuming addition before prefix implicitly. | How to obtain `x3`? |
| 19 | Logical `&&` versus `&`? | `&&` can skip evaluation; boolean `&` evaluates both. | Treating them as interchangeable guards. | Show a nullable counterexample. |
| 20 | How differs `>>` from `>>>`? | Arithmetic right shift preserves sign; unsigned right shift uses zeros. | Confusing signed pattern with unsigned value type. | What is `-1 >>> 30`? |
| 21 | How is shift distance handled? | It is masked to 5 bits for int and 6 for long. | Expecting large distance automatically zeroes input. | Evaluate `1<<32`. |
| 22 | How detect unknown flag bits? | After range checking use `(flags & ~allowed) != 0`. | Combining with XOR blindly. | How would you clear a single flag? |
| 23 | How does ordinary int division handle negatives? | Truncates toward zero. `floorDiv` rounds toward negative infinity. | Assuming Python's floor behavior. | Compare remainders through the two methods. |
| 24 | How avoid intermediate money overflow? | Split safe integer products or use decimal; check exact final result and rounding separately. | Cast to long after an overflowing multiplication. | Why could cents plus tax still overflow? |
| 25 | How verify conversion policy? | Use fixed fixtures for syntax, range, rounding and errors, and compare to a reference calculation. | Testing only values a UI currently sends. | Which fixture would catch Unicode digits and narrowing? |

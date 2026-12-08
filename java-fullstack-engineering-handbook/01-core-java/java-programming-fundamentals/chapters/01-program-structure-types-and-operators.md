# Program structure, types and operators

**Prerequisites:** compile and run a Java class, locate a package on the classpath, and read basic arithmetic. **Scope:** standard Java 21 source without preview features. **Outcome:** convert untrusted text into numbers safely, express a quote in integer minor units, and predict calculations before running them. The example's small flag field exists to teach bitwise operations. In a larger domain, prefer names and types such as `EnumSet` when their storage and API semantics fit.

## From a source file to an entry point

A compilation unit can declare a package, imports, and types. Use `package handbook.fundamentals;` at the start of the quote tool's source. The intended classpath starts above `handbook`. Imports let you refer to `PrintStream` and `Locale` without repeating fully qualified names. They do not install dependencies or run code. `java.lang` is available without an explicit import. When two types have the same simple name, qualify at least one in a context where the name is ambiguous. Public top-level classes in these examples match their source file names, and the `-d` compiler option writes output in its package hierarchy.

The conventional `public static void main(String[] args)` is accessible to the launcher without constructing an instance. `String[]` holds shell arguments already split and delivered by the shell, and its length is separate from the contents of any individual argument. Think of `main` as the composition boundary. It passes `args`, an output stream and an error stream into the testable `run` method. Normal return represents success here. A nonzero status lets a calling script distinguish invalid input (`2`) from an overflowed quote (`1`). `System.exit` appears only in `main`; calling it deep inside pricing code would make it difficult to reuse and test.

Keywords are part of the grammar, such as `public`, `class`, `long` and `return`. `true`, `false` and `null` are literals rather than ordinary names. A Java identifier can use more than English letters, but leading digits are invalid and a single underscore is reserved. Prefer clear consistent names for application code, and use an explicit ASCII protocol when cross-language text fields require that restriction. `var` works for a local with an initializer of inferable type in this chapter. It still assigns a static compile-time type, and neither a missing initializer nor a bare `null` gives `var` a useful type. `static` controls class membership, not immutability. `final` prevents reassignment, but a final reference can still refer to a mutable object. A `static final` primitive initialized by a constant expression can be a compile-time constant, while a final field initialized at run time is not necessarily in that category. Constants inlined into clients can require recompiling callers when a library value changes.

## Primitive and reference behavior

| Type | Shape and typical role | Boundary to check |
|---|---|---|
| `byte`, `short`, `int`, `long` | Signed integers with 8, 16, 32 and 64 bits. Use `int` for small bounded counts and `long` for larger units. | Values can overflow. Use exact arithmetic when wrapping is an error. |
| `char` | Unsigned 16-bit UTF-16 code unit. | A supplementary Unicode character requires a surrogate pair, so a char is not always a full code point. |
| `float`, `double` | IEEE binary floating point with 32 and 64 bits in this context. | Most decimal fractions are approximate. Nonfinite values and signed zero exist. |
| `boolean` | `true` or `false`. Its language semantics are separate from integers. | No implicit numeric truth test. Check conditions explicitly. |
| References | Locate objects such as strings, arrays, records or wrappers, or hold `null`. | Copying a reference does not copy the object. Access through null fails. |

A local declaration introduces a variable with scope. Assign before reading it on every compiled control path. Fields receive default values when applicable, but local variables must be definitely assigned. In the JVM abstract execution model, active method frames hold local slots and an operand stack. Java source establishes the observable value and reference behavior. Optimizing runtimes can eliminate allocations or represent values differently without changing that behavior. A new object referenced by two locals can be observed through either. Reassigning one local changes its binding, not the other's. Method arguments pass values, including copies of references, so a callee can mutate a jointly referenced list but cannot rebind the caller's variable by reassigning its parameter.

Wrapper classes such as `Integer` allow a numeric value to occupy a reference-typed context, for example a collection or nullable column outcome. Autoboxing can select or create a wrapper. Unboxing uses its primitive value and throws `NullPointerException` on `null`. Avoid `==` between wrapper references when you want equal values. Sharing or caching of some wrapper identities is allowed and can make an identity comparison look correct on a subset of values. Use `Objects.equals(a,b)` for null-safe object value comparison of like types, or validate null and unbox when you actually want primitive comparison. `Integer.valueOf(5).equals(Long.valueOf(5))` is false. Cross-type value identity is a separate domain policy.

## Literals, promotion and conversion

`42` has type `int`. `42L` has type `long`. Hex and binary literals such as `0x80` and `0b1000_0000` denote the same int value. Numeric underscores can improve readability where permitted. `0.25` is `double`; `0.25F` is `float`. `'A'` is a `char`, while `"A"` is a reference to `String`. An expression's left hand assignment type does not necessarily widen its intermediate operators. For `int n = Integer.MAX_VALUE`, `long wrong = n + 1` first computes in `int` and then widens the wrapped result. `long right = (long) n + 1` selects `long` arithmetic from the start. For most binary arithmetic on smaller integral types, such as `byte + byte`, the operands promote to `int`. Java permits some assignment conversions for representable constant `int` expressions, while a runtime `int` value generally needs an explicit narrowing conversion. For example `byte size = 127` is acceptable and `byte narrowed = (byte) 130` yields `-126`.

Conversion is a language operation on a typed value. Parsing translates a representation such as `"130"` and can fail. The quote CLI first limits input to plain ASCII digits and then uses `Long.parseLong`. Parsing a long and calling `Math.toIntExact` checks representability rather than truncating the higher bits. `Integer.parseInt` is another option when the receiving range should always be int. A narrowing cast from integral 130 to byte keeps the low eight bits and interprets their signed pattern. A floating-point-to-int cast truncates finite in-range values toward zero, maps NaN to zero in this context, and saturates values beyond the representable range. That is unsuitable for schema validation. Validate finiteness and bounds before any conversion whose loss is not permitted. Widening an `int` to `long` is exact, whereas widening some integers to binary floating point can lose precision.

## Arithmetic, logic and bit operations

Multiplication and division bind more tightly than addition, and shifts bind more tightly than relational comparisons but less tightly than additive operators. Add parentheses to make intent reviewable. `"total=" + 2 + 3` forms `total=23`, while `"total=" + (2 + 3)` forms `total=5`. Associativity describes grouping within precedence. It does not determine when a side effect is safe. Java generally evaluates operands left to right. `a != null && a > 0` uses short-circuit logic and skips the unboxing when null. `&` has a distinct integral bitwise meaning and, on booleans, evaluates both operands. `||` short-circuits when its left operand is true.

On int values, `&` keeps bits present in both operands. `|` sets a bit from either operand. `^` toggles differing bits, and `~` flips all bits. `<<` shifts left, `>>` preserves the sign when shifting right, and `>>>` fills with zero. The runtime masks shift distance to the low 5 bits for int or 6 bits for long, so `1 << 32` is `1`, not zero. Read shifted masks with a parenthesized comparison, such as `(flags & TAXABLE) != 0`, where unknown bits are rejected with `(flags & ~ALLOWED_FLAGS) != 0`. Avoid granting authorization from flags supplied by an untrusted client. Here flags only select a synthetic arithmetic policy.

Normal int/long arithmetic can wrap. `Math.addExact`, `multiplyExact` and `toIntExact` convert certain overflows into exceptions. Ordinary integer division truncates toward zero (`-7 / 3 == -2`), while `Math.floorDiv(-7,3)` returns `-3`. Ordinary `%` follows the sign behavior of truncating division, and `Math.floorMod` pairs with floor division. The minimum signed value divided by `-1` is a special overflow case for ordinary division. Test numeric bounds for your concrete domain. For currency, cents and a specified rounding step produce reproducible representation. This exercise accepts nonnegative prices, applies an eligible wholesale discount, rounds it, then computes tax on the discounted total. Business or jurisdiction-specific rounding rules can differ and must be sourced separately.

## Implementation at three levels

**Beginner:** run [TypeProbe](../examples/src/handbook/fundamentals/TypeProbe.java) through the verifier. Explain each output, then change a casting position in a scratch copy. Widening before addition yields `2147483648`, while the ordinary int sum wraps to `-2147483648`. With `new String("book")`, identity is false and content equality is true.

**Intermediate:** [OrderQuote](../examples/src/handbook/fundamentals/OrderQuote.java) validates quantity and rate bounds, then computes discount and tax with round-half-up. To avoid overflow in `amount * bps`, split `amount` into quotient and remainder using 10,000, multiply the quotient by the rate and round the small remainder product. For nonnegative `amount` and `bps <= 10,000`, the quotient product is at most `amount`, the remainder product is strictly below 100 million, and the rounded contribution produces a result no larger than `amount`. The final discounted cents plus tax is separately checked with `Math.addExact`. Computation uses constant auxiliary storage for fixed-width inputs.

**Advanced:** [QuoteCli](../examples/src/handbook/fundamentals/QuoteCli.java) separates parsing from the pure calculation and returns stable exit statuses. Its verifier crosses real JDK compilation, printable output and an independent `BigDecimal` oracle. Keeping errors off stdout lets a shell consumer fail safely rather than parse an error as a quote. The CLI uses bounded input grammar and avoids including the raw invalid token in diagnostics. In a service, keep request length and authentication concerns at the API boundary and pass only validated domain primitives to the calculation.

```mermaid
flowchart LR
    L[Java launcher] --> C[QuoteCli parses and validates text]
    C --> D[OrderQuote applies rates and checked arithmetic]
    C --> E[Invalid or overflow status on stderr]
    D --> O[Quote values on stdout]
```

From the module directory, run `./verify.sh`. Finished fixture output includes `subtotal=3597 discount=360 tax=267 total=3504` for `1199 3 1000 825 3`. Integer division, tax eligibility, invalid flags and overflow are covered in the [checks](../tests/handbook/fundamentals/QuoteChecks.java). Keep isolated work files for experiments.

## Guide to diagnosing a wrong result

| Symptom | Inspect first | Evidence to collect |
|---|---|---|
| Positive amount becomes negative | Operand types before assigning to the wider type | Run minimum/maximum cases and inspect checked method result. |
| A null check throws anyway | Order of tests, use of `&` or eager unboxing | Compare two guarded calls with null and non-null values. |
| A correct input is rejected | Exact text contract, radix and narrowing bounds | Record a synthetic token and expected representation. |
| Discount differs by a cent | Rounding point, discount before tax, and units | Recalculate each component using the declared rounding and fixture. |
| A flag unexpectedly resets | Mask value, AND versus XOR, and shift distance | Print binary strings and test one bit at a time. |

## KEY NOTES FOR REVISION

- Declarations, imports and package namespaces organize code. `main` is the launcher contract.
- `var` is static inference. `final` protects a variable binding.
- Int arithmetic can happen before long assignment. Widen before an operation or use an exact arithmetic method.
- A cast, a parser and range validation do different jobs.
- Check null before unboxing. Use content equality for intended value comparisons.
- `&&` and `||` short-circuit. Boolean `&` and `|` evaluate both operands.
- Use cents and named basis point constants for this bounded quote. Test rounding, eligibility and overflow independently.
- Shift distance is masked. Unknown flags can be detected without interpreting them as authorization.

Then attempt [independent practice](../practical-tasks.md) [workplace scenarios](../scenarios.md), and the [assessment](../assessment.md).

## Sources

Verified on 2026-12-08. The JLS conversion page was inaccessible directly from this environment. Checked behavior against the OpenJDK compiler and library sources and executed examples on JDK 21. [JLS conversion chapter](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html) · [OpenJDK compiler operator promotion](https://github.com/openjdk/jdk21u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/Operators.java) · [Integer parsing](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/Integer.java) · [Math exact arithmetic](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/lang/Math.java) · [Objects equality](https://github.com/openjdk/jdk21u/blob/master/src/java.base/share/classes/java/util/Objects.java)

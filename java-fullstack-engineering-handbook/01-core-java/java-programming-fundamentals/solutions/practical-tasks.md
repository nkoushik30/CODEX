# Java fundamentals independent exercise solutions

## JPF-02 · checked units

Use the class package `study.units` and compile with `javac -d output UnitCli.java`. Call `java -cp output study.units.UnitCli 2`. A simple reusable core is below. Validate grammar before `parseLong`, use `Math.multiplyExact` for computation, and catch the two error classes at CLI boundary. Overflow is value-dependent even when parse succeeds.

```java
static long seconds(String text) {
    if (text.length() > 19 || !text.matches("[0-9]+")) {
        throw new IllegalArgumentException("Invalid minutes");
    }
    return Math.multiplyExact(Long.parseLong(text), 60L);
}
```

Expected for `2` and `0` are `120` and `0`; missing/negative return 2 and maximum long returns 1. `longValueExact` or `BigInteger` validation is preferable if supporting unbounded textual counts with a bounded destination, but the CLI contract here already rejects long tokens.

## JPF-04 · copy value and own mutable state

Given `List<String> caller = new ArrayList<>(List.of("a"));`, use a helper with `p.add("b"); p = new ArrayList<>(List.of("c"));`. The caller sees `[a,b]`, while another separately allocated list stays unchanged. A second reference to `caller` observes the same `[a,b]`. An `int` stored in each object changes only if code assigns that object's field. An immutable `record Snapshot(List<String> items)` can assign `items = List.copyOf(items)` in its compact constructor. Because this list has immutable strings, the shallow copy isolates later caller list changes. If elements were mutable, copy or convert them separately. Test by altering caller after constructing the snapshot.

## JPF-06 · explicit import contract

```java
static short calories(String input) {
    if (input.isEmpty() || input.length() > 5 || !input.matches("[0-9]+")) {
        throw new IllegalArgumentException("Invalid calorie representation");
    }
    int decoded = Integer.parseInt(input);
    if (decoded > 5_000) throw new IllegalArgumentException("Calories out of range");
    return (short) decoded;
}
```

State the auxiliary length bound as part of the format. `0005 → 5`, `5000 → 5000`, and the other requested values fail. Cast only after range checking. If the source contract needs unlimited leading zeros, normalize first under a separate bounded request size policy.

## JPF-08 · guard safely

```java
static boolean permitted(Integer count, Boolean override) {
    return count != null && (count > 0 || (count == 0 && Boolean.TRUE.equals(override)));
}
```

Null count is always false. Negative count is false for all override values. Zero is true only for `Boolean.TRUE`. Positive count is true regardless of override. Using `override` directly in a boolean expression can unbox null. `Boolean.TRUE.equals` avoids that issue. Precedence is made visible even where unnecessary for the compiler.

## JPF-10 · exact deposit

An eighth of a cent yields a convenient specialized fraction. Compute `cents / 8 + (cents % 8 >= 4 ? 1 : 0)` for a nonnegative amount. It never multiplies the input, so intermediates fit. Four cents becomes 1 by half-up, `Long.MAX_VALUE` becomes `1152921504606846976`, zero stays zero and negative is rejected. Test adjacency around 4 and 8 cents and compare against `BigDecimal.valueOf(cents).divide(BigDecimal.valueOf(8), 0, RoundingMode.HALF_UP)`. For arbitrary rates use a checked decomposition such as the quote module, or `BigDecimal` with the declared rounding and `longValueExact()`.

## JPF-12 · accepted mask

```java
static int parseFlags(int wire) {
    int allowed = 0b1000_0001;
    if (wire < 0 || wire > 255 || (wire & ~allowed) != 0) {
        throw new IllegalArgumentException("Invalid mask");
    }
    return wire;
}
```

The first four given values are accepted, 2 is an unsupported bit and 256 is out of byte range. `(byte)128` is `-128`. `Byte.toUnsignedInt((byte)128)` recovers `128`. Do not perform masking before range validation if accepting a larger incoming int would be invalid.

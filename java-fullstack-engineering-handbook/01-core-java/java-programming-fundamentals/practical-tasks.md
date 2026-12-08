# Practical tasks: Java program structure, types and operators

Use JDK 21 and a scratch directory. Pair each guided task with its independent task. Save a source file and a small input/output transcript. Use the [separate solutions](solutions/practical-tasks.md) after trying each challenge. The checked quote module can support ideas without becoming your answer.

## Package, entry point and diagnostic boundaries

**JPF-01 Guided.** Compile `QuoteCli` and its companion with `javac -d output` and run `java -cp output handbook.fundamentals.QuoteCli 1199 3 1000 825 3`. Repeat using the package directory itself as `-cp` and explain the different outcome. Capture nonzero status and output streams for an argument-count failure.

**JPF-02 Independent.** Build a `UnitCli` in `study.units` that accepts one quantity in minutes and outputs seconds. Support nonnegative ASCII integers and checked multiplication. Use distinct statuses for input validation and overflow. Test `2`, missing, `-1`, `0`, and `Long.MAX_VALUE` through the entry point.

## Literal, variable and reference semantics

**JPF-03 Guided.** In a scratch `Demo`, compile expressions that show why a local `int before;` cannot be printed before assignment. Then compile `final List<String> names = new ArrayList<>(); names.add("book");` and attempt to reassign the binding. Save only successful code and record compiler errors separately.

**JPF-04 Independent.** Use two objects holding mutable item lists and a shared primitive item count. Write a method that reassigns its list parameter after adding to the caller-visible list. Test which objects and fields reflect change. Then design a detached read DTO using an immutable record and a defensive copy.

## Promotion, parsing and narrowing

**JPF-05 Guided.** Use `TypeProbe` to predict the ordinary `int` wrap, long-widened result and narrowed byte. Calculate the low eight bits for 130 and record how unsigned reinterpretation differs from a signed narrow conversion.

**JPF-06 Independent.** An importer reads whole-number calories with a supported range 0–5,000. Define a format that accepts ASCII digits and leading zero, rejects surrounding whitespace, and checks the range before returning a `short`. Test `0005`, `5000`, `5001`, empty, Unicode digit `٣` and 19 ASCII digits.

## Wrappers, logic and precedence

**JPF-07 Guided.** Compare `qty != null && qty > 0` with `qty != null & qty > 0` for `Integer qty = null` and `qty = -3`. Also compare `new String("book") == "book"` and content equality. Explain why the expression group could change runtime evaluation.

**JPF-08 Independent.** A request includes nullable `Integer` inventory and nullable Boolean `override`. Write a guard that permits a quote only when the count is positive, or the override is explicitly true and the count is zero. None of missing, negative and Boolean null should throw. Test the full small truth table.

## Arithmetic, rounding and overflow

**JPF-09 Guided.** Derive the quote for 1,199 cents × 3, 1,000 discount bps and 825 tax bps with both flags. Compare it to the verifier. Then calculate the 50% discount for 1 cent and the final tax under a one-cent boundary.

**JPF-10 Independent.** Implement a refundable optional deposit with a 12.5% rate, round-half-up and no unsupported overflow in the intermediate calculation for amounts in `[0, Long.MAX_VALUE]`. Test 4 cents, `Long.MAX_VALUE`, zero and a negative value.

## Masks, shifts and unsupported flags

**JPF-11 Guided.** Starting `flags = 3`, clear the low bit, toggle the second bit and test whether the result contains a bit outside the allowed mask. Predict `1 << 32` and `-1 >>> 30`. Run a scratch program to compare.

**JPF-12 Independent.** Implement a wire parser for a one-byte feature mask with only bit 0 and bit 7 assigned. Accept values 0–255 but reject unknown bits. For an accepted 128, show the representation as an unsigned int and as a signed byte. Supply expected outcomes for 0, 1, 128, 129, 2 and 256.

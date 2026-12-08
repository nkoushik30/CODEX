# Worked practice

Start with the [tasks](../practical-tasks.md).

1. Taking three returns true with one remaining. Adding two leaves three. The final take returns false and leaves three.
2. Create `a` and `b` using two `new StockLot("BK-1", "A1", 4)` expressions. After `a.take(1)`, assert quantity 3 for a and 4 for b. `a == b` is false.
3. Set `var alias = a`. If a starts at four, `alias.take(1)` returns true and a's snapshot has three. `a == alias` is true.
4. With a starting at four, keep `var before = a.snapshot()`. After `a.take(1)`, before still reports four and equals the snapshot of a fresh matching four-unit lot.
5. Use `new StockLot("", "A1", 0)`, `new StockLot("BK-1", "A!", 0)`, and the same valid identifiers with −1 and 10,001. Each throws `IllegalArgumentException`. No reference to a valid new lot is received.
6. Assert equal snapshots for `new StockLot("BK-1", "A1")` and `new StockLot("BK-1", "A1", 0)`. The first constructor delegates through `this(sku, zone, 0)`; the full constructor validates the fields.
7. On a lot holding three, `take(4)` returns false because stock is insufficient. `take(0)` throws `IllegalArgumentException`. Assert three after each.
8. The add guard compares against `MAX_UNITS - 1`, so the addition never happens and the call throws `IllegalStateException`. The current quantity remains one.
9. The base and child static field and block lines occur once each. Their instance initializer and body lines occur per allocation. The delegating body runs after the target constructor. Compare the literal assertions in [the verifier](../verify.sh).
10. Compile `class P { P(int size) {} } class C extends P { C() {} }` with `javac --release 21 Constructors.java`. The implicit `super()` cannot be applied. Use `C() { super(1); }`.
11. With immutable non-null string tags, bind `this.tags = List.copyOf(tags)` and return `tags`. For mutable elements, define deep ownership or expose immutable projection values. Test by changing the caller-owned list after construction.
12. For adds, compute `long proposed = (long) expected + units` and accept only positive inputs with a proposal at most 10,000. For takes, compute when enough units remain. Alternate small, capacity and excessive inputs, compare success or exception type and quantity after every action, and retain the failure index to replay.

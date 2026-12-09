# Stacks — revision sheet

| Pattern | Invariant / transition | Cost |
|---|---|---|
| Fixed/linked stack | top is newest live value | O(1) structural operations; fixed capacity/linked allocations |
| ArrayDeque stack | consistently operate at head; no null | amortized O(1) push/pop |
| Balanced delimiters | stack is unmatched openings | O(n) time/space |
| Min Stack | each frame saves prefix minimum, including equals | O(1) query; amortized O(1) pushes |
| Infix→postfix | emit higher precedence; also equal for left-associative operators | O(tokens) structural time/space |
| Postfix / reverse-prefix | pop right/left versus left/right | O(tokens), plus checked power steps |
| Strict greater neighbor | pop≤current; query side determines scan direction | O(n) time/space |
| Strict smaller neighbor | pop≥current | O(n) time/space |
| Span / temperatures | i−prevGreater / nextGreater−i | O(n) |
| Histogram | increasing indices; popped width=i−left−1; end flush | O(n), long area |
| Matrix rectangle | consecutive-one column heights at every bottom row | O(RC) time/O(C) core space |
| Asteroids | no unresolved approaching pair in survivor prefix | O(n) time/space |
| Decode | frames save enclosing prefix/repetition | count all materialized copies; per-builder budget |

Core expression grammar: nonnegative long literals,binary+−*/^,no unary;^right associative,division truncates toward zero,0^0=1,checked intermediates.150adapter has signed int literals and no power. Decode is ASCII letters/positive counts, no raw brackets. Underflow APIs differ explicitly; no int payload sentinel is used in core structures.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

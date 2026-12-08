# Java control flow, methods and arrays interview bank

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Why does `if (count)` fail? | Java's condition must be boolean. Compare explicitly. | Expecting numeric truthiness. | How can a wrapper null affect the condition? |
| 2 | What is a guard clause? | Early branch returning or failing for a special case. | Checking bounds after accessing. | Which guard should run first? |
| 3 | `if` twice or `if` plus `else if`? | Independent checks can both run. An else chain selects at most one. | Duplicating state changes. | What if conditions overlap? |
| 4 | When is switch exhaustive? | A switch expression must cover possibilities allowed by the selector's type and rules. | Omitting a default for unconstrained text. | How does an enum help? |
| 5 | Arrow versus colon labels? | Arrow rules use one arm; statement groups can fall through. | Adding break by habit to every arrow. | When is deliberate fall-through risky? |
| 6 | `yield` versus `return`? | Yield supplies a value to a switch expression arm. Return exits a method or lambda body as applicable. | Use return for a block arm's value. | How does default reject commands? |
| 7 | `while` versus `do-while`? | Condition-first can run zero times. Do-while executes once before the test. | Accidentally processing empty input. | Name a deliberate once-minimum use. |
| 8 | What runs after `continue` in a for loop? | Its update runs before checking condition again. | Forget increment inside while. | Show an accidental infinite loop. |
| 9 | What does unlabelled break leave? | Innermost eligible switch or loop; it does not necessarily leave the outer loop. | Overwrite first result in another row. | When would a helper return be clearer? |
| 10 | What is a loop invariant? | A property preserved through each iteration. | Assume only final output matters. | State the invariant of first-positive search. |
| 11 | Can an enhanced for expose indices? | It supplies element values, not an index variable automatically. | Assigning loop variable to replace array entry. | What if element is a mutable reference? |
| 12 | Scope of `for (int i=...)`? | Loop-local to its declaration context. | Reading `i` after the loop. | How would you report end index? |
| 13 | Does Java pass arrays by reference? | It passes the reference value. The caller reference cannot be rebound by assigning the parameter. | Believe callee assignment replaces caller variable. | Can element mutation persist? |
| 14 | Static methods and `this`? | A static method has no receiver binding. | Make state static to bypass constructor choices. | Why is static not thread-safety? |
| 15 | Overload versus override? | Overload choice examines declared call types. Overriding involves instance dispatch. | Resolve overload by runtime type. | What about int widening and boxing? |
| 16 | Can return type alone overload? | No. Same name and parameters need one signature in that declaration. | Expect assignment target to pick arbitrary overload. | How can a renamed method improve API? |
| 17 | Why can uncast null be ambiguous? | It matches unrelated reference parameter types with no unique most specific choice. | Expecting one-dimensional array wins automatically. | Does a cast make null valid at runtime? |
| 18 | Default values in arrays? | Primitive numeric zero, boolean false and null references. | Assuming newly allocated reference entries have objects. | What about unassigned local variables? |
| 19 | Length of a jagged room? | Outer length counts rows. Each row has independent length. | Using first row length globally. | What constitutes a visited empty row? |
| 20 | What happens reading index `length`? | It is outside range and throws. | Treat one-past-end as an element. | Can that index still be a loop sentinel? |
| 21 | Does outer clone copy all inner data? | It copies row references. Clone each row for detachment. | Assume snapshot is independent. | How to snapshot with concurrent writers? |
| 22 | What is array covariance risk? | An `Object[]` reference may point to `String[]`; unrelated insertion fails at runtime. | Runtime array element type follows the variable's static type. | Does `int[]` work the same way? |
| 23 | Why return `Optional<Position>`? | No match is normal and needs explicit representation. | Let null silently grow through callers. | When is -1 similarly clear? |
| 24 | How does early search differ from validation? | First result can skip invalid suffix. Full validation visits declared scope. | Publish successful import on the first qualifying element. | Combine both in one traversal? |
| 25 | Complexity of a room scan? | O(rows + bins) time including empty rows, constant extra counters. | Call it rectangular `rows×first row length`. | How does snapshot change memory use? |

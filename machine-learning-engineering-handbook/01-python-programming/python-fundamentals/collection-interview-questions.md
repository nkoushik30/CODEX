# Python collections, slicing and copying interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | List versus tuple? | Both ordered. The list permits item changes, tuple outer slots don't. | Tuple means all children immutable. | What if it contains a list? |
| 2 | Can a tuple be a dict key? | Only when its elements are hashable. | All tuples always hashable. | Example with a nested list. |
| 3 | Is dict ordered? | Preserves insertion order under language contract. | Automatically sorted. | What happens on update? |
| 4 | Are sets sorted? | No defined ordering fit for label assignment. | Enumerate raw set for a deployed map. | How ensure reproducibility? |
| 5 | Why does `{True,1}` contain one item? | The numeric values compare equal and hash consistently. | Keys distinguished by class always. | How would you preserve both meanings? |
| 6 | What is a hashable key? | Stable hash and compatible equality. | Use mutable list directly. | When convert into tuple? |
| 7 | Does list slice deep copy? | It builds a new outer list referencing original elements. | Nested edits isolated. | Show one shared child. |
| 8 | `str` index versus byte offset? | Index uses Unicode code points rather than UTF-8 bytes. | Slice encoded bytes to arbitrary visible width. | Where does grapheme segmentation differ? |
| 9 | What does `s[1:4:2]` select? | Indices 1 and 3 when both available. | Include stop at 4. | How would `[::-1]` behave? |
| 10 | Slice step zero? | Raises ValueError. | Empty slice. | How about an out-of-bounds stop? |
| 11 | Negative index versus negative step? | Index relative to end vs change traversal direction. | Same operation. | Predict `seq[-1]` and `seq[::-1]`. |
| 12 | What does `a,*rest,z` return? | First and last elements plus a new list of middle elements. | Preserve middle tuple type automatically. | What minimum length? |
| 13 | Default zip unequal lengths? | Stops when one ends. | Always raises. | When use strict=True? |
| 14 | When does strict zip raise? | On consumption when mismatch is observed, possibly after earlier pairs. | Entire input validated at iterator creation. | How prevent partial publication? |
| 15 | Duplicate keys in dict comprehension? | Later mapped value wins for equal keys. | Detects conflict automatically. | How reject a conflicting duplicate ID? |
| 16 | Comprehension order? | List follows traversal; set gives unique values with no promised traversal order. | Preserve training index on a set. | How build sorted label map? |
| 17 | `setdefault` behavior? | Return stored value, inserting default only if key absent. | Replace existing every time. | Why compare returned row? |
| 18 | `a=b` versus `b.copy()`? | Reference alias vs new outer collection. | Both recursively clone values. | Mutate child as a test. |
| 19 | Why does deepcopy use memo? | To manage visited nodes and preserve alias topology under copy semantics. | Every occurrence gets separate object. | What about cycles? |
| 20 | Is deepcopy always safe to apply? | Depends on object semantics, resources and hooks. Can be expensive. | Use against any arbitrary object state. | Explicit freeze alternative? |
| 21 | Frozen dataclass meaning? | Prevents ordinary assignment to fields. Mutable children may still change. | Recursive immutable graph. | What makes Row safe here? |
| 22 | Why validate schema before freezing? | Locks in declared field and numeric meaning, rejecting unexpected values. | Freeze arbitrary unknown schema. | Should bool be accepted as float? |
| 23 | Where fit label vocabulary? | Training only. Preserve ordered learned map at inference. | Re-sort from each serving batch. | Unknown label policy? |
| 24 | Stream dedup complexity? | Expected scan cost includes reading features, retained memory grows with unique rows. | Iterator means constant memory. | How partition duplicates safely? |
| 25 | How verify feature attribution? | Reject arity/duplicates, preserve explicit order, compare schema/version against trained state. | Compare value sets and lose order. | Show strict zip regression case. |

# Functional Java interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a functional interface? | Interface with one abstract method. | Counting default methods. | Give an annotation. |
| 2 | What is a lambda? | Expression implementing a compatible functional target. | Assuming it has standalone type. | What supplies target? |
| 3 | What is a method reference? | Shorthand for compatible existing behavior. | Using it when clarity falls. | Name a form. |
| 4 | What does Predicate model? | T to boolean condition. | Using Function unnecessarily. | Compose how? |
| 5 | What does Function model? | T to R transformation. | Confusing Consumer. | Give a method. |
| 6 | What does Consumer model? | Accept T and return no result. | Assuming pure behavior. | Example? |
| 7 | What can a lambda capture? | Final or effectively final local variables. | Assuming captured object is immutable. | Thread safety? |
| 8 | What are stream pipeline stages? | Source, intermediate operations, terminal operation. | Expecting eager map. | When executes? |
| 9 | What does map do? | One-to-one transformation. | Using flatMap semantics. | Example? |
| 10 | What does flatMap do? | Transform and flatten nested streams. | Returning nested streams. | Example? |
| 11 | Is a stream reusable? | No; a stream is consumed once. | Storing pipeline for reuse. | Recreate from source. |
| 12 | What does distinct use? | Equality semantics. | Assuming identity uniqueness. | Mutable element risk? |
| 13 | What is reduce for? | Associative combination into a result. | Using non-associative parallel reduction. | Give identity. |
| 14 | Why use a collector? | Structured accumulation with combiner/finisher behavior. | Mutating external state. | Which grouping collector? |
| 15 | How handle duplicate keys in toMap? | Supply a merge function or reject deliberately. | Assuming overwrite silently. | What if conflicts? |
| 16 | What mutability does Stream.toList return? | Unmodifiable list. | Assuming ArrayList. | Mutable alternative? |
| 17 | What is Optional intended for? | Representing an optional return value. | Replacing all nullable state. | `orElseGet`? |
| 18 | Why can orElse be costly? | Its fallback expression evaluates eagerly. | Calling it lazy. | Alternative? |
| 19 | Is peek for required side effects? | No; it is mainly diagnostic. | Relying on lazy intermediate execution. | Safer pattern? |
| 20 | What does parallel stream change? | Execution can be partitioned across threads. | Assuming faster. | What risks arise? |
| 21 | What must a parallel reduction satisfy? | Associative compatible accumulation and combination. | Ignoring grouping change. | Why addition works? |
| 22 | Is common pool suitable for blocking I/O? | Not by default; blocking can starve shared work. | Assuming dedicated capacity. | Alternative? |
| 23 | How should checked exceptions be handled in lambdas? | Adapt explicitly or move boundary; do not hide semantics. | Wrapping blindly. | What context preserve? |
| 24 | How benchmark streams? | JMH with warmup, forks and representative workload. | One timing run. | Profile what else? |
| 25 | What do the local checks prove? | Fixture output and immutability only. | Claiming performance. | What test next? |

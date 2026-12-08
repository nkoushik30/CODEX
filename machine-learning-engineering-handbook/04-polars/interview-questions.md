# Polars interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Eager vs lazy? | Immediate execution versus deferred query plan. | Assuming lazy always faster. | collect? |
| 2 | What is a Polars expression? | Declarative column operation evaluated in query context. | Python row loop. | Context? |
| 3 | What is projection pushdown? | Read only needed columns when possible. | Loading every column. | Scan? |
| 4 | What is predicate pushdown? | Apply filter nearer data source when supported. | Assuming all filters push. | Explain? |
| 5 | What does LazyFrame.collect do? | Executes plan and materializes DataFrame. | Calling repeatedly. | Sink? |
| 6 | What is schema inference risk? | Input samples may misinfer types. | Trusting schema silently. | Explicit schema? |
| 7 | NaN vs null? | Floating NaN is value; null is missing marker. | Treating identical. | is_nan? |
| 8 | Why validate casts strictly? | Avoid silent invalid-to-null/coercion behavior. | Unchecked cast. | Error policy? |
| 9 | How preserve row identity? | Carry explicit key and validate joins/order. | Implicit row index. | Join count? |
| 10 | Why validate join cardinality? | Catch duplicate dimension keys and fanout. | Trust key name. | Unique? |
| 11 | What is streaming execution? | Bounded/streamed processing for supported plans. | Assuming any lazy plan streams. | Fallback? |
| 12 | Why inspect explain? | See optimized operators/pushdown. | Assuming optimization. | Profile? |
| 13 | What is materialization? | Compute/store intermediate result. | Collect every helper. | Memory? |
| 14 | How does group null handling matter? | Missing keys may be excluded/grouped per operation semantics. | Default. | Set explicitly? |
| 15 | What is columnar execution? | Process contiguous columns efficiently. | No memory cost. | Cache? |
| 16 | How fit transforms leakage-safe? | Split then learn on train only. | Aggregate whole dataset first. | Group/time? |
| 17 | What can conversion to NumPy change? | Nulls, dtype, shape and copy behavior. | Zero-copy assumption. | Assert? |
| 18 | How profile peak memory? | Process RSS/resource tooling and workload profile. | DataFrame estimated size only. | Concurrency? |
| 19 | Why pin Polars version? | API/type/optimizer behavior evolves. | Unlocked latest. | CI? |
| 20 | Does lazy execution guarantee streaming? | No, operator support and plan dictate. | Confusing lazy and streaming. | Sink? |
| 21 | How handle unmatched left join? | Preserve null and explicit policy or report unmatched. | Drop silently. | Coverage? |
| 22 | What does stable sort require? | Explicit ordering/tie-break and contract. | Rely on incidental order. | Row key? |
| 23 | What is the fixture's lazy boundary? | Group plan materializes at final collect. | Mid-pipeline collect. | Explain? |
| 24 | Were local tests run? | They were skipped because Polars is unavailable. | Claim pass. | Next step? |
| 25 | What evidence supports speed claim? | Version-pinned large workload benchmarks/profile. | Small unit test. | Peak RSS? |

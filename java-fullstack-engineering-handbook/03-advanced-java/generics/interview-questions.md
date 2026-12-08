# Java generics interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Why use generics? | Reusable APIs with compile-time type checks and fewer casts. | Claiming runtime element validation. | Show a typed collection. |
| 2 | What does `T` mean? | A declared type parameter whose concrete type is selected by use. | Treating T as a runtime class. | Contrast with `Class<T>`. |
| 3 | What is a bounded type parameter? | A parameter restricted by an upper bound such as `T extends Number`. | Using bound and wildcard interchangeably. | Give a useful operation. |
| 4 | Are `List<Integer>` and `List<Number>` related by subtyping? | No; generics are invariant. | Assuming collection covariance. | Why is invariance safe? |
| 5 | Why are arrays covariant? | Java permits subtype array references and checks stores at runtime. | Ignoring ArrayStoreException. | Contrast generic lists. |
| 6 | What does `List<?>` allow? | Read as Object; only null can be added. | Treating it as `List<Object>`. | When is it useful? |
| 7 | Explain PECS. | Producer extends, consumer super. | Applying wildcards without flow analysis. | Write a copy signature. |
| 8 | What does `? extends Number` provide? | A producer of some unknown Number subtype. | Adding an arbitrary Number. | What can be read? |
| 9 | What does `? super Integer` provide? | A consumer capable of accepting Integer values. | Assuming reads are Integer. | What is its read type? |
| 10 | What is a generic method? | A method with its own declared type parameter. | Confusing it with a generic class. | Show syntax. |
| 11 | How does diamond inference work? | Compiler infers constructor type arguments from context and arguments. | Assuming inference overrides constraints. | Where can target typing help? |
| 12 | What is a raw type? | A generic type used without its arguments, bypassing checks. | Calling it equivalent to wildcard use. | How handle legacy API? |
| 13 | What does erasure do? | Replaces type variables with bounds/Object in runtime representation. | Assuming full generic metadata remains. | What is a bridge method? |
| 14 | Can you create `new T()`? | No; T has no generally available runtime constructor. | Using an unchecked cast as a factory. | Alternatives? |
| 15 | Can you create `new T[]`? | No; generic array creation is restricted by erasure. | Ignoring heap pollution. | Prefer which type? |
| 16 | Can you test `instanceof List<String>`? | No; use `List<?>` then validate contents. | Claiming erased argument is checked. | What can Class.cast validate? |
| 17 | What is heap pollution? | A variable of parameterized type refers to a value inconsistent with that type. | Limiting it to arrays only. | How prevent it? |
| 18 | Why cannot static fields use class T? | The static field is shared across all instantiations. | Expecting a per-parameterized static copy. | Where declare a type parameter? |
| 19 | What is a bridge method? | Compiler-generated method preserving overriding across erased signatures. | Assuming source explicitly declared it. | Inspect with which tool? |
| 20 | Why use `Comparable<? super T>`? | It accepts comparison defined on T or a supertype. | Using only `Comparable<T>` unnecessarily. | Provide example use. |
| 21 | What is capture conversion? | A wildcard is treated as a fresh hidden type for a helper operation. | Assuming wildcard has no identity. | Why use a helper? |
| 22 | How model runtime generic types? | Use class tokens for raw classes or a type-token pattern plus validation. | Claiming Class carries nested arguments. | State the limit. |
| 23 | Do generic parameters affect overload signatures after erasure? | Erasure can make distinct source overloads clash. | Checking only source spellings. | How avoid collision? |
| 24 | Should every parameter use wildcards? | No; add variance when it improves caller flexibility. | Over-generalizing the API. | State when invariant is clearer. |
| 25 | How test a generic API? | Compile-time usage examples plus runtime behavior and boundary tests. | Testing only a successful happy path. | Add a compile-fail case. |

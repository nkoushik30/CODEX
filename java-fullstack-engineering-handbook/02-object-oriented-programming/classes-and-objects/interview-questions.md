# Java classes and objects interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | Class versus object? | The class defines the members and contract. Each instance carries own state and identity. | Expect all lot instances to share quantity. | Where does a static field belong? |
| 2 | What does a constructor establish? | It initializes a valid instance and checks preconditions before normal return. | Assume every instance can be fixed after publication. | When might a constructor throw? |
| 3 | What is a class invariant? | A condition required for every valid observable instance state. | Check it only on reads. | Name the lot quantity invariant. |
| 4 | When does Java generate a default constructor? | When the class supplies no constructor declarations, with superclass accessibility still required. | Expect one next to a parameterized constructor. | What if the base lacks an accessible no-arg constructor? |
| 5 | What does this.sku mean? | It accesses the current receiver's field, which may be shadowed by a parameter. | Assign the parameter to itself. | What changes in a static context? |
| 6 | What does this(...) do? | It invokes another constructor in the same class for the current object. | Allocate a second instance. | Where does that call appear on Java 21? |
| 7 | What does super(...) do? | It selects a superclass constructor in the construction chain. | Call an overridden body through dynamic dispatch. | What happens if an implicit call cannot resolve? |
| 8 | Can constructors override each other? | Constructor signatures overload within the declaring class and constructors are not inherited. | Add Override to a constructor. | How does method overriding differ? |
| 9 | What is constructor overloading for? | Provide multiple valid initial states or convenient forms through one checked initialization path. | Duplicate validation in every constructor. | How does the zero-unit constructor delegate? |
| 10 | Why guard a mutable field? | The class owns its representation and allowed transitions. | Expose every field for convenience. | Which methods can change quantity? |
| 11 | Can a public setter violate an invariant? | It can permit transitions the domain contract forbids even if value bounds are checked. | Validate only the numeric range and assume domain correctness. | Why prefer reserve or add? |
| 12 | What is package access? | Without a modifier, access is allowed within the declaring package under normal Java access rules. | Confuse a nested package with the same package. | Where are stocks and their checks located? |
| 13 | Does private authenticate a caller? | It defines source or runtime access relationships within the language and platform. | Treat it as application authorization. | Where would you enforce a warehouse role? |
| 14 | When are assignments aliases? | When two variables acquire references to the same object. | Assume variable names determine identity. | How can a test observe the alias? |
| 15 | How do equal snapshots relate to lot identity? | Snapshots compare values. Two equal snapshots can come from distinct lot instances. | Assume equal snapshot IDs imply a shared JVM object. | How could a persistent identity be defined? |
| 16 | Does final make a List immutable? | It prevents rebinding the reference while the object can still allow changes. | Return a mutable field because it is final. | What protection does List.copyOf offer? |
| 17 | Why use a value snapshot? | It captures selected fields for external use without exposing the live receiver. | Return the original lot to freeze a report. | Which mutable children would require copying? |
| 18 | What triggers static initialization? | Certain active uses cause initialization of the class under JVM rules. | Assume declaring a reference always initializes the class. | What about a compile-time constant? |
| 19 | How do static initializers order? | The relevant superclass initializes first, then this class runs its static initializers in textual order. | Assume last declaration always runs first. | What changes on a second allocation? |
| 20 | When are instance initializers executed? | For each allocation in the demonstrated chain, after the superclass returns and before that constructor's own statements. | Run them only on first use. | How does delegation affect repetition? |
| 21 | Why avoid virtual calls in a constructor? | An override can see default subclass state before subclass initialization finishes. | Assume the override waits for completion. | How would explicit startup help? |
| 22 | What does leaking this risk? | Another callback or thread can observe partly initialized state. | Register the receiver before validating fields. | How can the caller publish a finished object? |
| 23 | How can a range guard avoid overflow? | Test units against remaining capacity after checking positivity. | Test the int sum after it can wrap. | Show the input one plus Integer.MAX_VALUE. |
| 24 | What separates denied from invalid operations? | Insufficient valid stock returns false. Malformed units throw under the lot's documented policy. | Use the same quiet signal for every failure. | Which caller responses follow? |
| 25 | Does encapsulation prevent a race? | Concurrent compound reads and writes still need coordination. | Assume private fields make updates atomic. | How would database-backed ownership differ? |

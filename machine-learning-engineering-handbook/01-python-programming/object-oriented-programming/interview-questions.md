# Object-oriented Python interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What does calling a class do? | Normally allocates an instance through new and initializes it through init. | Have init return the new object. | Where does row validation run? |
| 2 | What does a bound method contain? | The callable behavior associated with a receiver for the call. | Think self is global. | Show an equivalent explicit class call. |
| 3 | Class attribute versus instance attribute? | Class values are class-associated; instance values normally belong to the instance. | Use a shared class list for per-instance cache. | How could instance shadow work? |
| 4 | What is a descriptor's role? | It can define behavior of attribute access such as a property or bound method. | Assume only dictionary search rules apply. | What does an instance method retrieve? |
| 5 | What does classmethod bind? | The class used for lookup, allowing subclass-aware construction. | Bind a configured instance. | Why does Scale.halve return specialized instances? |
| 6 | What does staticmethod bind? | No implicit receiver. | Expect cls or self to be populated. | When is a standalone function clearer? |
| 7 | What does an underscore communicate? | An implementation ownership convention. | Treat it as runtime authorization. | How should caller dependencies be managed? |
| 8 | What is name mangling for? | Reduce accidental collisions by qualifying some double-underscore names. | Hide secrets. | Can subclasses still inspect the underlying object? |
| 9 | What does dataclass generate? | Configured init, repr and comparisons among other methods depending on options. | Assume annotations enforce runtime types. | How does post-init enforce the feature policy? |
| 10 | What does frozen enforce? | Ordinary field rebinding and removal are blocked. | Assume full graph immutability. | What about a list member? |
| 11 | What does slots mean for layout? | Generate slot declarations for dataclass fields subject to inheritance details. | Guarantee every subclass lacks a dictionary. | What if a base has a dictionary? |
| 12 | Where are special methods used? | Language protocols dispatch operations such as len and iteration. | Set len as an arbitrary instance field for built-in behavior. | What does FeatureRow.__len__ express? |
| 13 | What is class or value equality good for? | Deterministic comparison when fields define a logical observation. | Use mutable feature lists as immutable keys. | What conditions make hashing safe? |
| 14 | What is an ABC? | A base can declare abstract required behavior and block direct abstract construction. | Assume implementation correctness follows. | How test wrong widths? |
| 15 | What is polymorphic apply? | A single operation dispatched to each stage's implementation. | Cast or branch on every class name. | What happens as stages grow? |
| 16 | What is substitutability? | Compatible stages preserve required behavior for admitted inputs. | Change shape despite the contract. | How can Pipeline check postconditions? |
| 17 | What does composition do in a pipeline? | Combine configured stage objects in explicit order. | Build a class for every ordered sequence. | What outputs prove order matters? |
| 18 | What controls a Python diamond lookup? | C3 linearization determines an MRO that respects hierarchy requirements. | Follow the first parent recursively without considering the second. | How can you print the MRO? |
| 19 | Where does super look? | It searches after the defining class in the receiver's actual MRO. | Assume the statically named parent always runs next. | Which classes run under AuditedSchema? |
| 20 | How keep mixins cooperative? | Use compatible signatures and forward the call with super where required. | Directly call both parents and double a shared step. | How would you test the terminal method? |
| 21 | What does single responsibility suggest? | Keep representation, stage behavior, orchestration and I/O reasons to change separate. | Put dataset publication in FeatureRow. | Which object owns order? |
| 22 | What does open/closed suggest? | Compose a new stage without editing established stages when its contract suffices. | Change every branch on class names. | What are extension trade-offs? |
| 23 | What does interface segregation suggest? | Require only needed behaviors such as apply. | Require logging and modeling in every stage. | When might a fittable transformer need a separate contract? |
| 24 | What does dependency inversion suggest? | Supply implementations of a contract to the policy consumer. | Make pipeline construct only Scale. | How can a stub verify the call? |
| 25 | How verify train and serving use one transform? | Preserve ordered versioned config and compare fixture values and shape. | Compare only number of stages. | What if two stages swap? |

# Creational patterns interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is Factory Method? | Delegates product creation to creator/subclass/replaceable implementation. | A switch is always GoF factory method. | Variation? |
| 2 | What is Abstract Factory? | Creates families of related compatible products. | One factory per trivial class. | Product family? |
| 3 | What is Builder? | Stepwise construction of complex object. | Mutable final object. | Validate? |
| 4 | What is Prototype? | Create by copying existing instance. | Undefined shallow copy. | Mutable nested field? |
| 5 | What is Singleton? | Restrict one instance in a defined scope. | Global state is free. | DI alternative? |
| 6 | When is constructor best? | Simple required state and straightforward invariants. | Pattern for everything. | Named factory? |
| 7 | When use static factory? | Named alternatives, caching or validation. | Public constructor only. | Subtype return? |
| 8 | Why builder immutable result? | Safe use after validation and construction. | Expose builder mutability. | Thread safe? |
| 9 | What is Abstract Factory tradeoff? | Family consistency versus more interface/implementation complexity. | Use without families. | Versioning? |
| 10 | How select runtime implementation? | Explicit mapping/DI config with validation. | Reflection by user string. | Allowlist? |
| 11 | What does factory own? | Defined created object's setup/lifecycle depending contract. | No close owner. | Transfer? |
| 12 | Why avoid Singleton? | Hidden global state, test coupling and lifecycle difficulty. | Thread-safe implies good. | Scope? |
| 13 | How handle singleton resources with DI? | Application-scoped bean/lifecycle and explicit injection. | Static mutable holder. | Shutdown? |
| 14 | What is copy depth? | Whether nested mutable state is duplicated or shared. | Clone name implies deep. | Contract? |
| 15 | How validate a builder? | Required-field and cross-field checks at construction. | Invalid partial object. | Fail timing? |
| 16 | What is telescoping constructor problem? | Many overloads obscure optional argument meaning. | Add more overloads. | Builder? |
| 17 | How prevent abstract product mismatch? | Factory returns family through one configured dialect. | Mix adapters. | Test? |
| 18 | Does Factory Method require inheritance? | Classic form may; practical factory can use composition. | Pattern names dogma. | Simpler option? |
| 19 | Why use named constructor? | Clarify semantic variant. | Ambiguous boolean args. | Example? |
| 20 | What is object lifecycle? | Creation, use, ownership and cleanup boundaries. | Only constructor. | Failure? |
| 21 | When is pattern overengineering? | Added indirection does not support real variation/lifecycle. | Apply catalog mechanically. | Remove? |
| 22 | How test creation mapping? | Each config/channel yields expected compatible type/behavior. | Only default test. | Invalid config? |
| 23 | Why validate before resource creation? | Avoid leaks/partial initialization. | Acquire then reject. | Cleanup? |
| 24 | What does local fixture use? | Enum factory and validated retry-options builder. | Plugin registry. | Scope? |
| 25 | What does it validate? | Formatting selection and configuration bounds. | Maintainability proof. | Review? |

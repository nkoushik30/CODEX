# SOLID principles in system design

SOLID summarizes five design principles intended to manage change and substitutability. They are heuristics applied to concrete risks, not mandatory class-count rules. This chapter covers Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation and Dependency Inversion with service examples. The fixture composes discount policies behind a small contract; it illustrates extension without editing checkout arithmetic, but does not prove the design is optimal for every system.

## Five principles

Single Responsibility asks a module to have one coherent reason to change. It is about cohesive ownership, not one method per class. Open/Closed favors extending behavior through stable seams while preserving existing contract; excessive abstraction can make simple changes harder. Liskov Substitution requires an implementation to honor expectations of its abstraction, including error and state semantics.

Interface Segregation keeps interfaces focused on client needs so implementations do not inherit irrelevant operations. Dependency Inversion places high-level policy behind abstractions instead of depending directly on unstable low-level details. Dependency injection is one way to supply implementations. Both principles can add indirection; apply them where change, test or team boundaries justify it.

## Apply with evidence

Identify a likely change axis, place rule ownership, define contract, and test implementations against that contract. Avoid Boolean-flag APIs that collect unrelated modes and giant interfaces with optional methods. Keep business policy independent from database/HTTP frameworks when it reduces change coupling. Don't introduce a factory/strategy/plugin registry for a behavior with one stable rule unless extension is expected.

The fixture defines a DiscountPolicy and composes implementations into Checkout, checking unchanged total calculation with different policies. The test validates local composition only; it does not measure maintainability or prove future changes. [SOLID principles overview](https://martinfowler.com/bliki/SolidPrinciples.html), [Dependency inversion (Martin)](https://web.archive.org/web/20150905072034/http://www.objectmentor.com/resources/articles/dip.pdf).

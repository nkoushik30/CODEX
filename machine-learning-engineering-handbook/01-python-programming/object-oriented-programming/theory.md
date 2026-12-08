# Object-oriented Python for feature processing

Follow the [Python fundamentals package](../python-fundamentals/README.md). This chapter teaches when state belongs to an instance, how Python binds methods and searches a class hierarchy, and how to compose tested feature transformations. Use CPython 3.12 and the [local example](lab/feature_pipeline.py). Inputs and metrics are synthetic.

## Instances own state

A class statement creates a class object and its namespace. Calling a class normally invokes object construction through `__new__` and initialization through `__init__`. Inside an instance method `self` is the first argument convention. A bound method associates an instance with the underlying function. `row.__len__()` and `FeatureRow.__len__(row)` express that association for the example. Prefer the built-in `len(row)` at the call site because the data model defines how implicit special methods are looked up on the type.

An instance attribute is normally bound to a single instance. A class attribute is defined on the class and can be inherited by instances. A mutable class-level dictionary is shared unless an instance shadows it with separate state. A cache per pipeline should be owned by that instance and initialized explicitly. A class constant such as `Transform.api_version` describes the shared API generation. `ClassVar` communicates intent to a type checker and dataclass processor. Assigning an instance attribute of the same name can shadow a class attribute in classes that allow it. Descriptors, including methods and properties, participate in lookup and can change this simple rule. Verify the observable interface instead of assuming that access merely checks two dictionaries.

| Form | Receives | Example |
|---|---|---|
| Instance method | Bound instance | `stage.apply(row)` uses stage configuration. |
| Class method | Bound lookup class | `Scale.halve(2)` calls `cls(2, 0.5)` and preserves a compatible subclass when called through it. |
| Static method | Explicit arguments only | `Transform.require_width(row, 2)` checks the contract without binding a receiver. |

Encapsulation describes ownership and public behavior. `Pipeline._stages` signals internal implementation by convention. Name mangling with a double leading underscore helps prevent accidental name collisions in some inheritance paths. Python-level visibility conventions give application collaborators an API boundary and do not supply authorization. Flexible dataclass initialization and special methods are useful when the contract has clear scope and can be tested. [Python classes and methods](https://github.com/python/cpython/blob/v3.12.14/Doc/tutorial/classes.rst)

## Value objects and special methods

`FeatureRow` is a frozen, slotted dataclass around a nonempty tuple of bounded real values. It rejects unsupported values, booleans, infinities and NaNs, then normalizes accepted numerics to floats in `__post_init__`. A dataclass may generate `__init__`, `__repr__`, equality and other methods depending on the options. Dataclass field annotations describe intended types and need separate runtime validation when the data boundary requires it. A frozen dataclass blocks ordinary field assignment using generated methods. Immutable tuple elements make the fixture's captured contents stable. A stored mutable list would remain mutable even under frozen field assignment. `slots=True` controls generated slots. Inheritance can still affect object layout depending on the base class. Do not assume privacy or a universal memory gain.

Special methods are invoked through operations in the language data model. `__len__` supports `len`; define a meaningful length and preserve nonnegative integer results. The fixture uses dataclass equality to compare transformed feature values. Keep logically different operations distinct, especially when an equality or hash affects dictionaries or deduplication. Avoid unexpected I/O in representation, equality or attribute access. Define `__repr__` or provide a summary when full data would be costly or reveal sensitive values. The bundled example runs only with tiny public fixtures. [Python dataclasses](https://github.com/python/cpython/blob/v3.12.14/Doc/library/dataclasses.rst)

## Abstract contracts, dispatch and composition

`Transform` is an abstract base class with an abstract `apply` method. A direct construction attempt raises TypeError. Subclasses implement the contract for their configured schema. A width-specific transform can reject input outside the advertised schema. In general keep compatible accepted inputs, output validity and side-effect expectations. An ABC can enforce that an implementation declares required methods. A contract suite verifies behavior.

The caller invokes `stage.apply(row)` with the same operation for any compatible transform. Dynamic lookup on the stage selects its implementation. The pipeline checks that each returned value is a FeatureRow with the original width, and never modifies the source values. Tests run both orderings to expose the effect of composition. With input (4, −1), halve then clamp gives (1, −0.5). Clamp then halve gives (0.5, −0.5). Train and inference systems must agree on order, configuration, feature width and names. This lab models order and width only. Production training lineage and statistics are covered in later modules. [Python ABCs](https://github.com/python/cpython/blob/v3.12.14/Doc/library/abc.rst)

```mermaid
flowchart LR
    Input[FeatureRow 4 and -1] --> Scale[Scale by 0.5]
    Scale --> Clamp[Clamp to unit interval]
    Clamp --> Result[FeatureRow 1 and -0.5]
```

Favor composition when parts vary independently. A pipeline holds transform instances and arranges their order. Inheritance here declares what a stage can do. A third stage can be composed without requiring an entire subclass for every combination of order and feature policy.

## Multiple inheritance and method resolution

Python allows multiple base classes. The C3 method resolution order (MRO) linearizes the hierarchy while preserving its consistency rules, including local base order and monotonicity. Inspect `Class.__mro__` or `Class.mro()` when method resolution is disputed. `super()` continues lookup after the defining class in the receiver's actual MRO. Cooperative methods should use compatible call signatures and pass the operation onward where their contract expects it. Explicitly invoking both parents can call a common ancestor twice. `AuditedSchema(Auditable, SchemaChecked)` linearizes as AuditedSchema, Auditable, SchemaChecked, Trace, object. Both overrides add a label and call `super().steps()`, so the fixture emits audit then schema. Reversing base order reverses these additions and can change effective semantics. Contradictory base order declarations cause class construction to raise TypeError. [Python MRO](https://github.com/python/cpython/blob/v3.12.14/Doc/howto/mro.rst)

## SOLID in a small pipeline

| Principle | Consequence for the example |
|---|---|
| Single responsibility | FeatureRow enforces the value contract. The pipeline owns stage order and result verification. Parsing and persistence can remain at entry boundaries. |
| Open/closed | A new stage implementing the same contract can be composed into the pipeline without editing previous stages. |
| Liskov substitution | A stage advertises compatible input width. For such rows, every implementation preserves width and source values. |
| Interface segregation | A transform provides apply and does not require consumers to implement unrelated fitting or logging methods. |
| Dependency inversion | The pipeline depends on the Transform contract. A caller supplies concrete policy objects. |

Check the trade-off between named objects and plain functions. A one-off pure numeric operation may be a function. Classes help when configuration is stable, a contract has multiple implementations or a lifecycle needs coordinated ownership. Use a small abstract interface and tests before adding hierarchy or mixins.

## Execute and inspect

From `lab` run `python feature_pipeline.py` and `python -m unittest discover -s tests -v`. The eight checks cover basic modeling and deliberate invalid paths, including incompatible feature width, attempted dataclass assignment, superclass construction, cooperative MRO and incompatible stage output. The output preserves the original input and shows the exact two-step result. It does not establish model quality or production performance. Research was checked on 2026-12-08 against CPython 3.12.14 sources linked above.

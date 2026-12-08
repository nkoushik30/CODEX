# Java inheritance and polymorphism assessment answer key

Compare answers with the [assessment](../assessment.md). Give equivalent answers credit when the reasoning and assumptions are sound.

## Concepts

1. A class extends one direct superclass and gains accessible inherited behavior under Java's rules.
2. It keeps the documented input, output and state/effect guarantees expected through the base type.
3. The reference values can point to the same object, while declared types affect source-visible members and selected overloads.
4. One class indirectly extends an ancestor through another subclass in its superclass chain.
5. Several direct or indirect siblings share a base type, such as locker and cold-chain policies.
6. A class chooses one direct superclass. Java allows several interfaces as applicable.
7. The compiler uses available signatures, compile-time types and resolution rules.
8. Runtime dispatch chooses by the receiver's actual class for the already selected instance signature.
9. No. A distinct parameter signature or name is needed.
10. It defines a different method signature.
11. An overriding instance method can use a compatible subtype of the original reference return type.
12. It cannot narrow accessibility promised by the overridden method.
13. The compiler detects a declaration that fails to override, which catches unintended overloads and misspellings.
14. A subclass can declare static behavior that hides a compatible superclass static declaration under source lookup rules.
15. An object holds or delegates to a collaborator while both can vary independently.

## Output prediction

16. 4 + ceil(2.5) = 7 credits.
17. Urgent adds 8 and 5 to 7, giving 20. Locker subtracts 2, giving 5.
18. The general signature is selected. Override returns cold-chain shipment.
19. The specialized signature is selected. Its inherited implementation returns standard chilled shipment.
20. Quote has the general signature in this lab. Method dispatch returns 7 + 8 = 15.

## Diagnosis

21. It narrows the argument type and has a different signature from quote(Shipment).
22. The private method cannot be overridden through inheritance. The subclass's new declaration is separate.
23. Trace selected signature and receiver for the inner call. Review documented extension points and adjust contract or use final/private behavior where appropriate.
24. Two unrelated reference overloads can both accept null with neither more specific. Compile a scratch reproduction and choose an explicit type or separate public operation names.
25. The override may not add that checked exception. Declare an appropriate common contract or translate failures as documented within the existing contract.

## Design scenarios

26. Choose a separate narrower service contract or represent supported status in the base contract deliberately. Do not place the stricter policy behind the existing full-domain quote contract unchanged.
27. Compose a policy or primitive rate calculator with configured adjustment objects and a shared output validator.
28. Define a single method for which the policy receiver controls the result, with distinct names for specialized shipment diagnostics.
29. Inherited behavior can define a common contract. Versioned configuration and an injected tariff provider own time-dependent prices and evidence.
30. Use common base-typed tests across all valid input partitions and edge cases, verify fee specifics and failure behavior, and run the route consumer contract test.

# Low-level design under competing operations

Start with use cases, invariants and the transitions that compete, then draw the smallest object model and API that can exercise them. For a parking facility, the authoritative unit is a slot. A ticket associates a vehicle, slot, entry time and rate. Transitions include reserve, occupy, close and release. Pricing is a policy that consumes the duration and zone, while execution checks whether the ticket is active. A unified repository transaction can check and modify both ticket and slot. A timer-triggered release must compete under the same invariant as a user-triggered completion.

For an elevator group, distinguish task selection from safety enforcement. A controller distributes requests to cars using current direction, position and load policy. Car state should prevent movement while a door is open. The scheduler cannot claim a car accepted an instruction without acknowledgment. For a library, inventory and member loan limits interact. For a vending example, model stock, price and credit separately and handle partial fulfillment when a dispense adapter fails. The same methodology applies across cases. Inputs and transitions should drive the model more than a broad inheritance hierarchy.

## Interview and revision

Demonstrate a transition table before writing class names. Explain which test proves a losing request has no side effects.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [OpenJDK ConcurrentHashMap concurrency contract](https://raw.githubusercontent.com/openjdk/jdk21u/master/src/java.base/share/classes/java/util/concurrent/ConcurrentHashMap.java)

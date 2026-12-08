# Abstraction and interfaces interview bank

| # | Question | Short answer | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What should a payment client depend on? | A focused PaymentGateway contract. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 2 | What can an abstract class share? | State, guarded behavior and an abstract extension point. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 3 | How many functional abstract methods? | One. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 4 | Do interface defaults count as abstract? | No. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 5 | How call a static interface method? | Qualify it with the declaring interface. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 6 | How resolve conflicting defaults? | Implement the method explicitly. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 7 | What does sealed permits constrain? | Which direct subtype implementations are allowed. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 8 | Does a record guarantee deep immutability? | No, mutable components remain mutable. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 9 | Why inject a gateway? | Replace providers at a composition boundary. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 10 | What does a fake prove? | Local behavior against its declared fake contract. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 11 | How represent an expected decline? | An explicit Declined result. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 12 | What response invariant does wrapper check? | The result reference matches the request reference. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 13 | Name a failure distinct from decline. | A provider timeout. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 14 | What does an adapter do? | Maps provider details into the application contract. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 15 | Define interface segregation. | Keep consumer contracts focused. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 16 | Define dependency inversion. | Policy depends on abstractions supplied from the boundary. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 17 | LocalGateway on 2500 cents returns? | Accepted. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 18 | LocalGateway on 75000 cents returns? | Declined with policy_declined. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 19 | Zero cents request behavior? | IllegalArgumentException in record construction. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 20 | Wrong output reference behavior? | IllegalStateException from validated wrapper. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 21 | Can a functional interface have static methods? | Yes. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 22 | Can a concrete class omit an abstract operation? | No, unless that class is abstract. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 23 | What happens if a result subtype is added? | Consumers and exhaustive switches must be reviewed and recompiled. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 24 | Should provider timeouts be mapped to Declined? | No, model retryable/unavailable outcomes separately. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |
| 25 | What does Receipt record equality compare? | Its record component values. | Conflate a local contract with a deployment guarantee. | Give a boundary case. |

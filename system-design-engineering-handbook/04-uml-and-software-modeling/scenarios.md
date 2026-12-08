# UML and software modeling scenarios

## UML-01 · Diagram implies exactly-once
A sequence shows one message arrow and reviewers assume no duplicates. Add delivery and dedupe behavior.

## UML-02 · Stale deployment view
Operations uses a diagram that omits a new TLS termination proxy. Restore current trust/data path.

## UML-03 · Over-detailed class diagram
Reviewers miss a cross-region consistency decision among dozens of methods. Choose an appropriate view.

## UML-04 · State diagram misses concurrent confirm/cancel
Two requests race and both terminal outcomes are recorded. Model version/atomic transition boundary.

## UML-05 · Proposed view read as deployed
Architecture proposal is mistaken for current production topology. Label status and evidence.

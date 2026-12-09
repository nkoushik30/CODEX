# Queue/deque judge adapters

Five standalone conventional interfaces:225MyStack,232MyQueue,622MyCircularQueue,641MyCircularDeque,542Solution. Each includes an isolated local JudgeChecks. Shared239 remains canonical in Chapter05. No online acceptance is claimed.

225/232empty queries follow the judge's nonempty-operation preconditions.622/641translate core OptionalInt absence to conventional−1observations;core supports every int value.542extends the usual at-least-one-zero domain with−1when nozero exists. Ring bounds/validation and binary rectangular grid contract remain explicit. Full structural/model/shortest-distance tests reside in the chapter tests.

[Lessons](../README.md) · [Answers](../SOLUTIONS.md) · [Validation](../../scripts/README.md)

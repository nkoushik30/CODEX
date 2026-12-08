# Java exception handling interview bank

| # | Question | Answer | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | What is a checked exception? | An exception requiring catch or throws at compile time. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 2 | Is RuntimeException checked? | No, it is unchecked. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 3 | What are Errors for? | Serious failures generally outside routine recovery. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 4 | What does throw do? | Raises an exception instance. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 5 | What does throws do? | Declares possible exceptions in a method signature. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 6 | What is exception chaining? | Preserving a lower-level cause when translating context. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 7 | Why define a domain exception? | Represent a failure understood by its caller. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 8 | When catch IOException? | At a boundary that can recover or map it. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 9 | What does finally do? | Runs during ordinary exit from a try construct. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 10 | Why avoid return from finally? | It can override a pending result or exception. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 11 | How does try-with-resources close? | Closes owned resources in reverse initialization order. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 12 | Where are close failures stored if body failed? | As suppressed exceptions on the primary exception. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 13 | Should an import continue after a malformed required row? | Only if contract explicitly supports partial acceptance. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 14 | What does getCause return? | The exception preserved as causal context. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 15 | What should be logged? | Safe error category, row and correlation context. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 16 | Should catch Exception hide every error? | No, catch only failures with a meaningful policy. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 17 | How propagate a checked failure? | Declare it with throws. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 18 | How handle an invalid argument? | Use a documented argument validation exception. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 19 | What does the import lab ensure on bad row? | Typed row error and nonzero boundary status. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 20 | What is a suppressed exception? | A secondary failure recorded during resource close. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 21 | Why separate parser and CLI handling? | Library callers can choose their own process policy. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 22 | Can finally itself throw? | Yes, potentially masking prior failure. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 23 | What tests exception mapping? | Valid, rejected, I/O and cleanup paths. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 24 | When translate NumberFormatException? | At parser boundary when adding row context. | Confuse a teaching model with full runtime behavior. | Give a failure case. |
| 25 | Should a close error be silently ignored? | No, preserve it for diagnosis. | Confuse a teaching model with full runtime behavior. | Give a failure case. |

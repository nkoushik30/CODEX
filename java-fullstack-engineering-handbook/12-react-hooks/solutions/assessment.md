# React Hooks assessment answer key

1. **Expected answer:** Unconditionally at the top level of components or custom hooks.
2. **Expected answer:** Rendering computes UI from inputs without side effects or mutation.
3. **Expected answer:** They derive next state from latest queued prior state.
4. **Expected answer:** A callback/effect reads values captured by an older render.
5. **Expected answer:** Reactive values captured by the effect.
6. **Expected answer:** Unsubscribes, aborts, clears or otherwise reverses synchronization.
7. **Expected answer:** When transitions are coupled or explicit actions clarify state changes.
8. **Expected answer:** Persistent mutable value that does not itself trigger rerender, often DOM/imperative handle.
9. **Expected answer:** Changing it does not render the new visible output.
10. **Expected answer:** No semantic guarantee; it is a performance cache and may be discarded.
11. **Expected answer:** To preserve component identity across insertion/reordering.
12. **Expected answer:** Usually no; calculate it from source state during render.
13. **Expected answer:** A function composing reusable hook logic while following hook rules.
14. **Expected answer:** When a layout synchronization must happen before paint.
15. **Expected answer:** Provider updates can rerender many consumers.
16. **Expected answer:** May replay setup/cleanup to surface unsafe effects.
17. **Expected answer:** AbortController in effect cleanup and handle AbortError.
18. **Expected answer:** A result completes out of order and overwrites newer state.
19. **Expected answer:** React may not observe expected identity change and shared references mutate unexpectedly.
20. **Expected answer:** Usually event handler/action path rather than an effect inferred from state.
21. **Expected answer:** Unmount and assert subscription/timer/request cleanup occurred.
22. **Expected answer:** No.
23. **Expected answer:** The reactive values whose changes require effect resynchronization.
24. **Expected answer:** They create extra state synchronization and timing complexity.
25. **Expected answer:** Semantic markup, keyboard behavior, labels, focus and assistive-technology validation.
26. **Expected answer:** Use functional setter when next value depends on prior state.
27. **Expected answer:** Use a reducer with explicit actions and legal state shapes.
28. **Expected answer:** Declare all captured dependencies or restructure the effect around a stable external API.
29. **Expected answer:** Abort with AbortController in effect cleanup and ignore late completion.
30. **Expected answer:** Return cleanup that unsubscribes the exact registered callback.

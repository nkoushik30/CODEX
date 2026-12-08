# React Hooks interview questions and answers

1. **Question:** When must hooks be called?
   **Answer:** Unconditionally at the top level of components or custom hooks.

2. **Question:** What is render purity?
   **Answer:** Rendering computes UI from inputs without side effects or mutation.

3. **Question:** Why use functional state updates?
   **Answer:** They derive next state from latest queued prior state.

4. **Question:** What is a stale closure?
   **Answer:** A callback/effect reads values captured by an older render.

5. **Question:** What belongs in effect dependencies?
   **Answer:** Reactive values captured by the effect.

6. **Question:** What does effect cleanup do?
   **Answer:** Unsubscribes, aborts, clears or otherwise reverses synchronization.

7. **Question:** When use a reducer?
   **Answer:** When transitions are coupled or explicit actions clarify state changes.

8. **Question:** What is useRef for?
   **Answer:** Persistent mutable value that does not itself trigger rerender, often DOM/imperative handle.

9. **Question:** Why not use ref for displayed state?
   **Answer:** Changing it does not render the new visible output.

10. **Question:** What does useMemo guarantee?
   **Answer:** No semantic guarantee; it is a performance cache and may be discarded.

11. **Question:** Why use stable list keys?
   **Answer:** To preserve component identity across insertion/reordering.

12. **Question:** Should derived data live in state?
   **Answer:** Usually no; calculate it from source state during render.

13. **Question:** What is a custom hook?
   **Answer:** A function composing reusable hook logic while following hook rules.

14. **Question:** When useLayoutEffect?
   **Answer:** When a layout synchronization must happen before paint.

15. **Question:** Why can broad context hurt performance?
   **Answer:** Provider updates can rerender many consumers.

16. **Question:** What does StrictMode do for effects in development?
   **Answer:** May replay setup/cleanup to surface unsafe effects.

17. **Question:** How cancel fetch on unmount?
   **Answer:** AbortController in effect cleanup and handle AbortError.

18. **Question:** What is a race in async UI?
   **Answer:** A result completes out of order and overwrites newer state.

19. **Question:** Why avoid in-place mutation?
   **Answer:** React may not observe expected identity change and shared references mutate unexpectedly.

20. **Question:** Where put user-triggered POST?
   **Answer:** Usually event handler/action path rather than an effect inferred from state.

21. **Question:** How test cleanup?
   **Answer:** Unmount and assert subscription/timer/request cleanup occurred.

22. **Question:** Does a reducer test mount React?
   **Answer:** No.

23. **Question:** What does a dependency array mean?
   **Answer:** The reactive values whose changes require effect resynchronization.

24. **Question:** Why avoid unnecessary effects?
   **Answer:** They create extra state synchronization and timing complexity.

25. **Question:** What does accessibility require beyond hooks?
   **Answer:** Semantic markup, keyboard behavior, labels, focus and assistive-technology validation.

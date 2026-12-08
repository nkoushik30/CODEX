# State Management interview questions and answers

1. **Question:** What is server state?
   **Answer:** Remote authoritative data plus freshness/loading/invalidation concerns.

2. **Question:** What is derived state?
   **Answer:** A value computable from existing authoritative state.

3. **Question:** Why normalize entities?
   **Answer:** Simplifies id-based updates and avoids duplicated records.

4. **Question:** What should a reducer do?
   **Answer:** Map current state plus intent action to next state while preserving invariants.

5. **Question:** What is optimistic update?
   **Answer:** Show a presumed result before server confirmation, with rollback/reconciliation.

6. **Question:** What makes optimistic write safe?
   **Answer:** Idempotent operation or defined conflict/rollback semantics.

7. **Question:** What belongs in URL?
   **Answer:** Navigation state users may share, reload or traverse with history.

8. **Question:** What is cache invalidation?
   **Answer:** Mark or refresh cached values made stale by a mutation.

9. **Question:** Why scope a cache by user?
   **Answer:** Prevent personalized data crossing identity boundaries.

10. **Question:** Does cancellation guarantee server stopped work?
   **Answer:** No.

11. **Question:** Why use stable keys?
   **Answer:** Preserve entity/component identity across ordering changes.

12. **Question:** What is normalized state?
   **Answer:** Entities stored by id with a separate ordered identifier list.

13. **Question:** Why avoid storing derived values twice?
   **Answer:** Duplicated state can drift out of sync.

14. **Question:** What is a stale snapshot?
   **Answer:** An async callback sees an older render/state value.

15. **Question:** How avoid stale state updates?
   **Answer:** Functional update, reducer or request identity guard.

16. **Question:** What must persisted browser data be treated as?
   **Answer:** Untrusted, possibly stale input.

17. **Question:** What is a cache key dimension?
   **Answer:** A request parameter affecting response identity, such as user, filter or locale.

18. **Question:** Why profile before optimizing state?
   **Answer:** Avoid adding complexity without measured cost.

19. **Question:** What does selector granularity improve?
   **Answer:** Limits rerendering to consumers of changed values.

20. **Question:** What is a synchronization rule?
   **Answer:** Explicit ownership and propagation policy between duplicated representations.

21. **Question:** What should happen after account switch?
   **Answer:** Clear or re-scope sensitive caches and state.

22. **Question:** What does immutable update mean?
   **Answer:** Create updated references for changed structures while preserving unchanged values.

23. **Question:** Should every value be global?
   **Answer:** No; keep ownership close to use and share only with a need.

24. **Question:** What does the lab verify?
   **Answer:** Entity upsert/removal, unique ids and preservation of prior state.

25. **Question:** Does it test server cache freshness?
   **Answer:** No.

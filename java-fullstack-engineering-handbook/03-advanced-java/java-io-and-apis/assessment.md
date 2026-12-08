# Java I/O and APIs assessment

1. Contrast byte and character streams.
2. Why specify a charset?
3. Why must reads loop to EOF?
4. What separate byte and character limits mean?
5. What does try-with-resources do?
6. Define suppressed exception.
7. Define borrowed resource ownership.
8. Why is available() not total length?
9. What does Path normalize provide?
10. Why can symlinks defeat path validation?
11. What is TOCTOU?
12. When can atomic move fail to be supported?
13. Does atomic move imply durable data?
14. What is a short read?
15. What should bound untrusted allocation size?
16. Why decode UTF-8 across chunk boundaries?
17. What does flush do and not do?
18. Why can native object serialization be dangerous?
19. What does ObjectInputFilter constrain?
20. Why prefer explicit versioned formats?
21. What is a ByteBuffer's flip operation for?
22. Give a use case for a channel.
23. How report errors safely?
24. How replace a file robustly?
25. What should upload endpoint cleanup do on failure?
26. Name a security risk from path string concatenation.
27. What does the local I/O lab verify?
28. What filesystem behavior remains untested?
29. What design assumption should be documented about resource ownership?
30. What evidence is required to validate this design?

## Completion check
Run the Java fixture and propose disk-backed tests for short read, limit enforcement, crash replacement and hostile paths.

# Creational pattern practical answers

1. Name methods by semantic variant and return validated instance.
2. Constructor/record validates required fields; builder provides optional settings and immutable build result.
3. Creator selects implementation behind contract; keep mapping explicit and tested.
4. Abstract factory only if products must be compatible as a family and switch together.
5. Copy nested mutable members when deep isolation required; document shared references.
6. Let application composition root create one shared instance and inject dependencies; avoid hidden global state.
7. Validate first, then acquire and ensure cleanup if later initialization fails.
8. Cover every enum/config choice, invalid names and no unintended fallback.
9. Use direct constructor if only one stable implementation/no lifecycle variation.
10. Specify whether caller or factory owns resource, shutdown and failure cleanup.
11. Encode required values in builder constructor or validate at build and make failure explicit.
12. State expected change, added indirection/testability benefit and maintenance cost.

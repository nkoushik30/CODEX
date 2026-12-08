# Troubleshooting this design

| Symptom | First evidence to collect | Fix to verify |
|---|---|---|
| `javac` missing or rejects `--release 21` | `java -version`, `javac -version`, `JAVA_HOME` and tool location | Use a full JDK 21 for both compiler and runner. Reproduce with the repo verifier. |
| Two successes under one replay key | Compare payload, caller scope and stock before and after | Distinguish legitimate replay from duplicate mutation. Assert inventory as well as status. |
| Two distinct requests oversell in two replicas | Query writer ownership and committed outcomes | Replace independent process state with shared transactional authority or a verified exclusive owner. |
| Timeout hides a committed reservation | Trace response, commit and operation key | Look up the original key against trusted current data and avoid generating a fresh intent. |
| p95 rises for one SKU | Check lock duration and wait per operation, arrival skew, connection pool and queue telemetry | Compare admitted rate for hot and cold SKUs under a controlled workload. |
| Retry misses after recovery | Read primary or recovered replication position and retention settings | Verify RPO exposure, expiration behavior and required reconciliation before local reprocessing. |
| Confirmation succeeds but email is late | Compare booking commit and delivery worker lag | Inspect the notification path separately and preserve the committed booking outcome. |

When recording failures, include time window, request class, versions, topology and assumptions. Handle logs with the same tenant and privacy rules as the data they describe. Run the smallest relevant reproduction before changing architecture.

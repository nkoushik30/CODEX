# Requirements engineering interview bank

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a business requirement? | An outcome justifying investment, such as fewer wasted pickup visits. | Presenting a storage engine as a business goal. | How would you measure progress? |
| 2 | What is a user requirement? | A user or actor need in context, such as recovering status after interruption. | Giving a UI implementation before discovering need. | What if the user cannot use that channel? |
| 3 | What is a functional requirement? | Observable system behavior. For example, a successful reservation changes stock once. | Stating “fast” as functional behavior. | Name an unsuccessful but correct outcome. |
| 4 | What makes an interface a technical requirement? | A specific imposed integration contract, such as stable retry keys. | Calling every first design choice a mandate. | Who owns the interface version? |
| 5 | Define a constraint. | A limit such as regulated storage region or budget that restricts feasible solutions. | Treating a guessed peak as a legal limit. | Which dependencies inherit it? |
| 6 | How manage an assumption? | Record a falsifiable statement, owner, basis and review point. | Converting guesses into facts in the design. | What observation replaces it? |
| 7 | How define scope? | Name actors, operations, data, and exclusions. | Scope as a list of available tools. | Give a boundary error example. |
| 8 | Is a user story a test? | It describes purpose and context; acceptance states observable checks. | Closing a story with no test of the outcome. | Give a negative case. |
| 9 | What is an acceptance criterion? | Stated precondition, action and verifiable result for a requirement. | Checking only internal fields when user behavior is unspecified. | Which extra internal check would still be valuable? |
| 10 | SLI versus SLO? | A measured indicator versus a target under time window and eligibility rules. | Using a p95 number without a population. | How would service agreement differ? |
| 11 | When do timeouts count? | When the attempt is eligible under the indicator policy. Define the timing boundary before exclusion. | Omitting every attempt with a missing duration. | What if the user cancels? |
| 12 | Can a correct business rejection be a service success? | Yes under the defined outcome contract. An accurate out-of-stock reply is service-correct. | Classifying every business rejection as an outage. | How should support measure business outcomes separately? |
| 13 | Calculate error budget at 99.9%. | For 10,000 eligible attempts, 10 may be bad. | Compute budget on good attempts only. | What if no requests are eligible? |
| 14 | What should a latency target state? | Population, threshold or percentile, period, workload, timing boundary and outcome handling. | “Everything responds in 100 ms.” | How do retries affect measurement? |
| 15 | What is capacity planning? | Size traffic, storage, memory and compute under explicit models and tests. | Treat daily total as peak per second. | Which result can validate the peak factor? |
| 16 | Why distinguish workloads by key? | A single popular resource can saturate while global capacity looks sufficient. | Use only aggregate CPU. | What load test isolates it? |
| 17 | How state security requirements? | Name actor, resource, permitted action and denial behavior. | “Secure all APIs.” | What does authorization test verify besides code? |
| 18 | Why check backups in residency? | Derived and copied records still carry the constraint. | Approve a region by inspecting only the primary. | How verify log export? |
| 19 | What is a requirement priority? | A release decision with consequence and ownership, often must/should/could. | Negotiate away mandatory privacy using a score. | What makes accessibility a must? |
| 20 | What trace do you preserve? | Outcome → need → behavior → case → verified evidence. | Marking a case as proof before it runs. | How trace a changed contract? |
| 21 | What distinguishes pending from confirmed? | Pending indicates admission without a terminal commitment. Confirmation reflects durable authority. | Equating queue success with reserve success. | Give an unknown result case. |
| 22 | How verify retry safety? | Simulate lost response after commit, repeat scoped key and assert same outcome and one effect. | Test repeat response only. | What about same key with different payload? |
| 23 | What can an automated trace checker prove? | It validates linkage and specified shape. It cannot validate business truth or deployment behavior. | Announce all requirements satisfied after linting. | What would a conformance test need? |
| 24 | Why avoid averaging p99 across instances? | That aggregation ignores traffic weights and distributions. | Assume a single percentile arithmetic mean is the fleet percentile. | How use compatible histograms? |
| 25 | What if priorities or requirements change? | Record the decision, update affected tests, telemetry and compatibility plans, verify release evidence. | Change only the story description. | How demonstrate old caller compatibility? |

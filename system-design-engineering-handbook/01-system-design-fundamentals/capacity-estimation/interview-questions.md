# System Design capacity estimation interview bank

| # | Question | Short answer and reasoning | Common error | Follow-up |
|---:|---|---|---|---|
| 1 | Define DAU and MAU. | Count distinct qualifying users for daily and chosen monthly windows. | Add daily counts to obtain distinct monthly users. | What qualifies as active? |
| 2 | Which metric captures concurrency? | Number simultaneously present at a boundary, tied to arrival and duration. | Treat DAU as simultaneous users. | How apply Little's Law? |
| 3 | What is average request rate? | Eligible requests divided by observed seconds. | Use minutes without converting. | What is 864,000/day in RPS? |
| 4 | How estimate peak rate? | Use observed bins or an explicit multiplier with scope and burst notes. | Size only from the daily mean. | How would regional peaks interact? |
| 5 | Why split read and write rates? | Different paths and processing or data costs. | Apply cache hit rate to writes. | What is four reads per write as a share? |
| 6 | What can traffic fan-out change? | One edge request can call multiple downstream operations. | Keep every component's demand at edge RPS. | Where add retries? |
| 7 | When is retained volume proportional to daily writes? | Steady append-only load with bounded retention and timely expiry. | Treat updates as equally retained extra rows without evidence. | What if delete cleanup lags? |
| 8 | How include replicas in storage? | Multiply applicable per-copy data and index bytes by total copies. | Count only backups or miss the primary. | What is one primary plus two replicas? |
| 9 | What consumes space beyond rows? | Indexes, logs, free space, backups, overhead and maintenance. | Size only from uncompressed payload length. | Which measurements calibrate this? |
| 10 | How compute peak bandwidth? | Payload or transaction size times peak work at a particular direction and boundary. | Treat bytes/s and bits/s as equal. | Convert 100,000 B/s. |
| 11 | What can replication add to network? | Payload or log bytes per change times planned streaming destinations and rate. | Ignore replication on cross-zone links. | What if writes are compressed? |
| 12 | How estimate cache memory? | Hot keys multiplied by estimated bytes per item plus overhead, then occupancy policies. | Multiply by request hit rate. | What is 60,000 × 640 bytes? |
| 13 | How does hit rate reduce origin demand? | Eligible read requests miss at 1 minus hit rate, plus other origin load. | Apply hits to all operations. | What happens after invalidation? |
| 14 | Why estimate process memory separately? | Workers have baselines and in-flight state independent of cache residency. | Use one total to size every component equally. | How include runtime allocation? |
| 15 | What is headroom? | Capacity reserved above modeled usage for uncertainty and operational needs. | Add overlapping fractions repeatedly. | How compare additive margin and target utilization? |
| 16 | When round capacity estimates? | Round up whole deployable units or allocated storage after calculating assumptions. | Round per-user rate too early. | What if demand equals a unit boundary? |
| 17 | How build a compute estimate? | Divide demand by usable per-unit capacity and apply failure scenario. | Use max throughput without latency constraints. | What needs benchmarking? |
| 18 | What is a capacity bound under zone loss? | Enough capacity exists among survivors, including routing and dependence. | Assume losing one instance models every zone. | How would a two-zone count behave? |
| 19 | What does growth compound? | A recurring relative growth factor multiplies across periods. | Add 20 percentage points twice to compound forecast. | What is two years at 20%? |
| 20 | How model maximum pool exposure? | Sum configured pool limits across all potentially active owners, including rollout surge. | Treat mean in-use connections as configured upper bound. | How verify server reservations? |
| 21 | How estimate average active connections? | Multiply matching scoped connection use arrival rates and mean hold times under stability. | Use request latency if only part holds a connection. | What if a request opens multiple connections? |
| 22 | What are resource requests and limits for? | Platform-specific scheduling and enforcement controls with separate meanings. | Use CPU measurements as memory quantities. | How validate memory requests and limits? |
| 23 | What's a sensitivity analysis? | Vary high-impact assumptions and compare required capacity and surviving margin. | Change parameters but report the same rounded estimate only. | Which variables dominate the case? |
| 24 | What distinguishes a capacity estimate and benchmark? | An estimate maps assumptions to an envelope. A benchmark measures a configured workload. | Report synthetic numbers as measured. | What exact experiment could calibrate it? |
| 25 | What validates a scalable plan? | Representative workload, explicit thresholds, known configuration and failure scenarios. | One tiny successful run proves future readiness. | Which growth assumptions still need evidence? |

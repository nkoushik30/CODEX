# EDA interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is EDA for? | Inspect quality/distributions and generate testable hypotheses. | Treating plots as proof. | Confirm? |
| 2 | Why record provenance? | Interpret sampling, labels and deployment relevance. | Dataset is context-free. | Label latency? |
| 3 | What is missingness? | Unobserved values with mechanism and pattern. | Always random. | Diagnose? |
| 4 | Why check duplicate IDs? | Detect repeated entities/leakage and invalid records. | Row count only. | Split? |
| 5 | What is target leakage? | Feature contains future/target-derived information unavailable at inference. | Only direct target column. | Point-in-time? |
| 6 | Why use group split? | Keep related entities within one partition. | Random rows. | User example? |
| 7 | Why use time split? | Simulate forward deployment and avoid future leakage. | Shuffle. | Horizon? |
| 8 | What is class imbalance? | Unequal class prevalence. | Accuracy sufficient. | Metrics? |
| 9 | How treat outliers? | Investigate source/domain and run sensitivity; don't drop blindly. | Improve score by deletion. | Tail risk? |
| 10 | What does histogram depend on? | Binning, scale and sample composition. | Visual as exact. | Counts? |
| 11 | Why report subgroup sample size? | Uncertainty and stability depend on denominator. | Compare raw rates. | Interval? |
| 12 | Does correlation imply causation? | No. | Feature importance causal. | Confounding? |
| 13 | What is data drift? | Input/label/relationship change over time/population. | One universal statistic. | Monitor? |
| 14 | Why immutable raw snapshot? | Reproducibility and auditable transformations. | Overwrite cleaned data. | Version? |
| 15 | What is point-in-time join? | Use only data available by prediction timestamp. | Latest value leakage. | Event time? |
| 16 | Why inspect missingness by source? | Find upstream collection/version defects. | Global mean hides. | Action? |
| 17 | What is sensitivity analysis? | Compare conclusions under reasonable data/metric choices. | One pipeline only. | Outliers? |
| 18 | Why multiple testing in EDA? | Searching many segments increases chance findings. | Treat discovered patterns confirmatory. | Holdout? |
| 19 | What is sample selection bias? | Observed cases differ systematically from target population. | More rows always solve. | Weighting? |
| 20 | How keep EDA reproducible? | Code, data version, environment and seeds. | Screenshots only. | Report? |
| 21 | What does missing rate summary not show? | Missingness mechanism or downstream impact. | Infer cause from frequency. | Investigate? |
| 22 | How evaluate label quality? | Sample audit, agreement, timing and definition checks. | Treat label as truth. | Noise? |
| 23 | How handle post-outcome feature? | Remove or point-in-time reconstruct. | Keep due high score. | Split? |
| 24 | What does profile() fixture report? | Rows, duplicate keys, missing counts and numeric ranges. | Statistical inference. | Limit? |
| 25 | What does it not establish? | Cause, fairness, representativeness or model quality. | Overclaim EDA. | Evidence? |

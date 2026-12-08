# Statistics interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Population vs sample? | Target process/set versus observed subset. | Assuming sample representative. | Sampling mechanism? |
| 2 | Estimand vs estimator? | Target quantity versus rule estimating it. | Confusing with estimate. | Realized estimate? |
| 3 | Why divide sample variance by n−1? | Corrects bias under IID finite variance. | Claiming universal unbiasedness. | Dependence? |
| 4 | What is standard error? | Sampling variability estimate of estimator. | Confusing with data spread. | Formula for mean? |
| 5 | Interpret 95% CI. | Procedure covers fixed target in 95% repeats under assumptions. | Posterior probability interpretation. | Assumptions? |
| 6 | What is bootstrap? | Resample observed units to approximate sampling distribution. | Resampling dependent rows. | Unit? |
| 7 | What does p-value mean? | Tail probability under null model and assumptions. | Probability null true. | Effect size? |
| 8 | Statistical vs practical significance? | Evidence threshold versus decision-relevant magnitude. | Treating p<.05 as impact. | Cost? |
| 9 | What is multiple testing? | Many hypothesis tests inflate false-positive opportunities. | Selecting one uncorrected result. | Control options? |
| 10 | What is Type I error? | Rejecting true null under test definition. | Confusing with Type II. | Power? |
| 11 | What is Type II error? | Failing to reject false null. | Ignoring sample size. | Power relation? |
| 12 | What is power? | Probability detect specified effect under assumptions. | Saying probability study is correct. | Design? |
| 13 | Why paired model comparison? | Controls example-level variation when predictions align. | Treating samples as independent. | Difference score? |
| 14 | What is selection bias? | Inclusion/selection changes observed relation/sample. | Blaming model only. | Sampling plan? |
| 15 | Why group split? | Prevent entity leakage across partitions. | Random row split. | User example? |
| 16 | Why temporal split? | Matches forward deployment ordering. | Shuffling future into training. | Embargo? |
| 17 | What does calibration evaluate? | Agreement between predicted probabilities and frequencies. | Ranking only. | Calibration plot? |
| 18 | What does discrimination evaluate? | Ability to rank/separate positive and negative cases. | Probability correctness. | AUC caveat? |
| 19 | What is p-hacking? | Adaptive analysis choices to obtain desired significance. | Treating all exploration as confirmation. | Prevent how? |
| 20 | What is preregistration? | Document planned hypotheses/analysis before outcomes. | Eliminating all bias. | Exploratory follow-up? |
| 21 | What is confidence interval width affected by? | Variability, sample size and procedure. | Only sample size. | Design effect? |
| 22 | Why cluster bootstrap? | Resample independent clusters to preserve within-cluster dependence. | Sampling rows independently. | Cluster count? |
| 23 | What is an effect size? | Magnitude in a defined scale/metric. | Reporting p-value only. | Domain threshold? |
| 24 | Why reserve test data? | Reduce adaptive model selection bias. | Repeatedly tuning on test. | Fresh cohort? |
| 25 | What does the lab CI assume? | Independent observations and a suitable normal approximation. | Treating it universal. | More robust method? |

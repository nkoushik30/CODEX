# Information theory for Machine Learning

Information theory quantifies uncertainty and the information carried by observations. It connects probability models, coding, classification losses, representation learning and privacy. This chapter covers self-information, entropy, conditional entropy, cross-entropy, KL divergence, mutual information and data-processing intuition. Log base determines units: base 2 yields bits, natural log yields nats. The fixture uses finite discrete distributions only and makes no empirical representation-learning claim.

## Self-information and entropy

An outcome with probability p>0 has self-information −log p: rarer outcomes carry more information under that model. Entropy H(X)=−Σₓp(x)log p(x) is expected self-information and measures uncertainty of a distribution, not the semantic value of data. A deterministic variable has zero entropy; a uniform K-way variable has log K. Conditional entropy H(X|Y) is expected remaining uncertainty after observing Y and cannot exceed H(X) in the standard finite setting.

## Cross-entropy and KL divergence

Cross-entropy H(P,Q)=−ΣP(x)log Q(x) measures coding cost when data follow P but code/model uses Q. Minimizing cross-entropy over Q is equivalent to minimizing KL divergence when P is fixed. KL divergence D_KL(P||Q)=ΣP(x)log(P(x)/Q(x)) is nonnegative under valid distributions, is zero when distributions agree, and is asymmetric. If Q assigns zero probability where P has positive mass, divergence is infinite. Never swap arguments casually.

## Mutual information and data processing

Mutual information I(X;Y)=Σp(x,y)log[p(x,y)/(p(x)p(y))] measures statistical dependence and equals H(X)−H(X|Y). It is zero for independent variables. High mutual information does not imply causal influence or useful representation under downstream objective. The data-processing inequality says processing Y through a function/channel cannot increase information about X in the standard Markov chain. Estimating mutual information from finite high-dimensional samples is difficult and estimator bias matters.

## ML connections and limitations

Categorical cross-entropy trains predicted class probabilities against target labels; label smoothing changes the target distribution. KL terms appear in variational objectives and distillation, with direction and reduction conventions affecting behavior. Perplexity exponentiates average natural-log loss for language models; compare only with consistent tokenization and evaluation. Information bottleneck and privacy motivations require an explicit threat model and empirical tests; entropy alone is not a privacy guarantee.

The lab computes entropy, cross-entropy, KL and mutual information for normalized finite arrays. A separate low-cardinality categorical fixture estimates entropy and mutual information from aligned observations, with optional additive pseudocount smoothing. Six tests check exact distributions, independent samples, invalid inputs and a seeded sample. The plug-in mutual-information estimate is positively biased in sparse/high-cardinality settings; pseudocount smoothing changes the estimator and does not automatically remove bias. Continuous/high-dimensional estimation requires explicit representation, sample-size analysis and estimator-specific calibration. The exercises do not establish causal or privacy properties. [Cover & Thomas information theory text](https://www.wiley.com/en-us/Elements+of+Information+Theory%2C+2nd+Edition-p-9780471241959), [scikit-learn log loss](https://scikit-learn.org/stable/modules/generated/sklearn.metrics.log_loss.html).

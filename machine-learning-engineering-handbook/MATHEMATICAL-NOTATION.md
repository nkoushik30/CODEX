# Mathematical notation

For the opening streaming example, (x_i) is observation (i), (n) is the number of observations, and (S = \sum_{i=1}^n x_i) is their exact sum for integer inputs. For (n > 0), the arithmetic mean is (\bar{x} = S/n). For (n=0), the sum is zero and the mean is undefined. Store a missing value such as `None` for an empty mean.

If partitions have counts (n_j) and sums (S_j), the combined mean is $\frac{\sum_j S_j}{\sum_j n_j}$ when the total count is positive. This follows because summing a disjoint partition's sums counts each original observation once. The unweighted average of partition means generally differs when sizes differ. Keeping counts and sums lets you defer rounding to the final division.

The input bound (0 \leq x_i \leq 10^6$ gives (0 \leq S \leq n \cdot 10^6$. A fixed number of Python integer accumulators does not imply fixed bit width. The bits for the sum grow logarithmically in (n) when the maximum per observation is fixed.

Matrix and vector notation will be introduced with the mathematics phase. The [worked example](01-python-programming/python-fundamentals/chapters/02-batch-boundaries-and-streaming.md) applies the current notation to the included fixture.

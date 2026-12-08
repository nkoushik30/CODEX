"""Small statistical summaries for a binomial proportion exercise."""
from math import sqrt


def proportion(successes: int, trials: int) -> float:
    if trials <= 0 or successes < 0 or successes > trials:
        raise ValueError("require 0 <= successes <= trials and trials > 0")
    return successes / trials


def wilson_interval(successes: int, trials: int, z: float = 1.96) -> tuple[float, float]:
    """Return the Wilson score interval for a binomial proportion."""
    p = proportion(successes, trials)
    if z <= 0:
        raise ValueError("z must be positive")
    z2 = z * z
    denom = 1 + z2 / trials
    center = (p + z2 / (2 * trials)) / denom
    margin = z * sqrt(p * (1 - p) / trials + z2 / (4 * trials * trials)) / denom
    return max(0.0, center - margin), min(1.0, center + margin)


if __name__ == "__main__":
    successes, trials = 42, 100
    print(f"estimate={proportion(successes, trials):.3f}")
    low, high = wilson_interval(successes, trials)
    print(f"approximate 95% Wilson interval=({low:.3f}, {high:.3f})")

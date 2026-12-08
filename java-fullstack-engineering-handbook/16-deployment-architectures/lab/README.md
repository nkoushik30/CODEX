# Canary rollout guard

Run `python -m unittest -v`. The helper checks whether a canary cohort exceeds configured error/latency thresholds. It does not model statistical significance or platform traffic routing.

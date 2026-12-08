# Prompt evaluation fixture

Run `python -m unittest -v`. The helper aggregates numeric, fixed-set prompt evaluation records by prompt version and cohort; it checks record shape and safety-score bounds. It does not call a model, validate evaluation labels, establish statistical significance or prove safe behavior.

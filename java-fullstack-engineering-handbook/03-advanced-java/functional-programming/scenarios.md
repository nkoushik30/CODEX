# Functional Java scenarios

## FP-01 · Duplicate aggregation bug
A `toMap` collector fails on duplicate customer IDs. Define whether duplicates sum, overwrite or conflict; test the selected rule.

## FP-02 · Side effect happens zero times
A developer adds logging to `peek` but sees no log because the stream has no terminal operation. Explain evaluation and place required effects correctly.

## FP-03 · Parallel output corruption
A parallel stream writes into one ArrayList and intermittently loses items. Reproduce, replace the shared mutation and test exact output.

## FP-04 · Optional fallback is expensive
A cache fallback call runs even when the Optional has a value. Show why and correct the eager evaluation.

## FP-05 · Slow stream refactor
A loop-to-stream rewrite is slower and harder to diagnose. Define a representative benchmark and choose clear boundaries.

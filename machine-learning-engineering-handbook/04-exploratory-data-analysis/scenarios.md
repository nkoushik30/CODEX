# EDA scenarios

## EDA-01 · Sudden missingness shift
One source stops populating a key feature and model quality changes. Localize by time/source and define response.

## EDA-02 · Duplicate users across split
Rows for the same customer occur in train and validation. Quantify leakage and rebuild split.

## EDA-03 · Outlier removal boosts score
Removing extreme values improves metric but removes rare costly failures. Evaluate impact responsibly.

## EDA-04 · Target leak through timestamp
Feature timestamp is written after the target event. Enforce availability-time contract.

## EDA-05 · Small subgroup false alarm
A tiny subgroup shows extreme error and team claims bias. Report uncertainty and plan follow-up.

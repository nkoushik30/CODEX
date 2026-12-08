# Pandas scenarios

## PD-01 · Duplicate join fanout
A user table has duplicate IDs and merge multiplies event rows. Detect and resolve source semantics.

## PD-02 · Missing values become zero
Unknown income is filled with zero and classifier treats it as real income. Restore semantic distinction.

## PD-03 · Index alignment surprise
Series assignment aligns labels rather than positions and produces missing values. Correct alignment contract.

## PD-04 · Time leakage from random split
Rows from future periods train the model while earlier rows test. Redesign temporal evaluation.

## PD-05 · Object dtype memory spike
Millions of repeated category strings dominate memory. Choose compact representation without losing semantics.

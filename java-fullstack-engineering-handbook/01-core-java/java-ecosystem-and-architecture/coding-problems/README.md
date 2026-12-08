# Coding drills for Java runtime and toolchain

These exercises reuse independent tasks as timed interview drills. Start from a blank file and explain assumptions out loud before coding.

## CP-01 · sum with bounded stack and overflow analysis

Use [RT-12](../practical-tasks/README.md#rt-12-independent--eliminate-a-recursive-import-failure). Compare the recursive baseline, the iterative accumulator and a constant time formula. Explain what separates algorithm space from maximum JVM stack depth. Demonstrate the formula for `Integer.MAX_VALUE`, whose result is `2305843008139952128`. Allow 15 minutes and check [the solution](../solutions/practical-tasks.md#rt-12--bounded-stack-use-for-a-sum).

## CP-02 · return a value within a closed interval

Use [RT-20](../practical-tasks/README.md#rt-20-independent--replace-a-newer-api-without-changing-semantics). Explain the result when the interval has one value, the input and maximum are `Integer.MAX_VALUE`, and the bounds are reversed. Do not enumerate range values. Allow 10 minutes and check [the solution](../solutions/practical-tasks.md#rt-20--preserve-clamp-behavior-at-target-java-17).

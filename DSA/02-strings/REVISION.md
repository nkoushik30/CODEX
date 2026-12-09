# Strings — active recall and reassessment

These are learner tasks, not precompleted progress. Keep your own dates, error notes and test results.

- [ ] Explain UTF-16 units, code points and graphemes with `A😀é`; show a malformed pair.
- [ ] Demonstrate immutable replacement and builder snapshot independence; explain buffer method locking.
- [ ] Prove count equality for anagrams and mirrored-pair correctness for palindromes. Give a set-collision counterexample.
- [ ] Distinguish substring, subsequence, prefix and rotation; prove greedy matching and XY/YX doubling.
- [ ] Trace in-place compression and length-framed decoding with embedded # and empty strings.
- [ ] Derive signed-int overflow guards, including MIN_VALUE. Compare strict versus prefix grammars.
- [ ] Trace nested brackets and explain why counts cannot enforce nesting order.
- [ ] Trace abba with last-seen left and repeated target aa with coverage deficits.
- [ ] Rebuild pi for ababaca; explain every fallback and overlapping matches.
- [ ] Rebuild Z for aabcaab and aaaaa; state the half-open window invariant and separator policy.
- [ ] Derive both hash equations, force a collision and state verified search's true worst case.
- [ ] Trace odd ababa and even abba radii, tie handling, long occurrence count and a range query.

At day+1 reproduce one normal/one boundary trace for each studied algorithm. At+3 implement without notes and run a small independent oracle. At+7 mix tasks: choose the method and contract before coding. At+14 explain a correctness proof aloud. At+30 revisit your failed cases and compare a brute-force versus improved implementation.

Exit criterion: solve an unseen representative task with a precise symbol/grammar contract, prove the invariant, explain actual Java allocation costs, and reproduce output on a boundary case. Passing local checks is evidence about tested inputs, not proof of full mastery or online acceptance.

[Exercises](EXERCISES.md) · [Worked answers](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md)

# Trie cheat sheet

| Structure | Alphabet/state | Benefit | Important contract |
|---|---|---|---|
| Counting array trie | lowercase26 | direct edges/counts | occurrences versus distinct suggestions |
| MapTrie | valid Unicode scalars | sparse dictionary/prefix DP | code-point order, no normalization |
| Board trie | lowercase/path stack | shared prefix pruning | no cell reuse per path |
| Binary multiset |32bits | unsigned XOR greedy | results long, duplicate counts |
| Persistent binary | prefix versions | half-open index ranges | count differences |
| Radix set | raw UTF-16 labels | compress unary chains | partial edge is not exact word |
| Patricia set | discriminating bit | O(distinct keys) nodes | full leaf key comparison |
| Aho automaton | fixed alphabet/failure state | linear multi-pattern scan | output links, overlaps/IDs |

Word-break DP advances covered text positions; empty words are ignored for progress. Trie is not universally smaller/faster than HashMap. New generated code/manual examples are untested at user request; old evidence stays historical. [Lessons](README.md) · [Exercises](EXERCISES.md)

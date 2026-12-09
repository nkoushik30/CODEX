# Backtracking cheat sheet

| Task | State / progress | Safe prune | Emission |
|---|---|---|---|
| Unique subsets | next index increases | skip equal siblings | every prefix snapshot |
| Unique permutations | used count increases | equal predecessor must be used | full-length snapshot |
| Combinations | increasing1..n | enough values must remain | size k |
| Positive sum | remaining strictly decreases | sorted value>remaining | remaining0 |
| Queens | next row | column/two diagonals occupied | n rows / count1 |
| Sudoku | unassigned count decreases | any zero domain | first full solution |
| Maze routes | simple path grows | blocked/outside/current-path visited | destination |
| Word search | matched prefix grows | wrong char/current-path visited | full target |
| Palindrome cuts | start index increases | nonpalindromic interval | all units covered |
| Parentheses | length increases | closes>opens or opens>n | n closes |
| Coloring | assignments increase | zero available colors | all vertices colored |
| Hamiltonian | used count increases | missing edge/reused vertex | n vertices |
| Minimum path | same, with exact cost | admissible lower bound≥incumbent | incumbent after full proof |

Choose → explore → unchoose in finally. Copy mutable answers. No silent truncation. Count recursive frames and output separately. Positive-target and bound assumptions are part of correctness. Empty input may have one empty answer. Inputs unchanged except successful Sudoku commit. Raw char APIs match UTF-16 units, not grapheme clusters.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Answers](SOLUTIONS.md)

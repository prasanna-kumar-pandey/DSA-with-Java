# 07. Recursion and Backtracking

_Recursion patterns, subsequences and backtracking._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Recursive Implementation of atoi() | Striver #154 | [`Q001_AtoiRecursive.java`](Q001_AtoiRecursive.java) |
| 2 | Remove Invalid Parentheses | Babbar #257 | [`Q002_RemoveInvalidParentheses.java`](Q002_RemoveInvalidParentheses.java) |
| 3 | Pow(x, n) | Striver #155 · Striver #196 | [`Q003_PowXN.java`](Q003_PowXN.java) |
| 4 | The Knight’s tour problem | Babbar #262 | [`Q004_KnightsTour.java`](Q004_KnightsTour.java) |
| 5 | Count Good numbers | Striver #156 | [`Q005_CountGoodNumbers.java`](Q005_CountGoodNumbers.java) |
| 6 | Tug of War | Babbar #263 | [`Q006_TugOfWar.java`](Q006_TugOfWar.java) |
| 7 | Sort a stack using recursion | Striver #157 · Babbar #287 | [`Q007_SortStackRecursion.java`](Q007_SortStackRecursion.java) |
| 8 | Find shortest safe route in a path with landmines | Babbar #264 | [`Q008_ShortestSafeRoute.java`](Q008_ShortestSafeRoute.java) |
| 9 | Reverse a stack using recursion | Striver #158 · Babbar #285 · Babbar #286 | [`Q009_ReverseStackRecursion.java`](Q009_ReverseStackRecursion.java) |
| 10 | Find Maximum number possible by doing at-most K swaps | Babbar #266 | [`Q010_MaxNumberKSwaps.java`](Q010_MaxNumberKSwaps.java) |
| 11 | Generate all binary strings | Striver #159 | [`Q011_GenerateBinaryStrings.java`](Q011_GenerateBinaryStrings.java) |
| 12 | Find if there is a path of more than k length from a source | Babbar #268 · Babbar #364 | [`Q012_PathMoreThanK.java`](Q012_PathMoreThanK.java) |
| 13 | Generate Paranthesis | Striver #160 | [`Q013_GenerateParentheses.java`](Q013_GenerateParentheses.java) |
| 14 | Longest Possible Route in a Matrix with Hurdles | Babbar #269 | [`Q014_LongestRouteHurdles.java`](Q014_LongestRouteHurdles.java) |
| 15 | Print all subsequences/Power Set | Striver #161 · Babbar #56 | [`Q015_PowerSetSubsequences.java`](Q015_PowerSetSubsequences.java) |
| 16 | Print all possible paths from top left to bottom right of a mXn matrix | Babbar #270 | [`Q016_AllPathsMatrix.java`](Q016_AllPathsMatrix.java) |
| 17 | Learn All Patterns of Subsequences (Theory) | Striver #162 | [`Q017_SubsequencePatterns.java`](Q017_SubsequencePatterns.java) |
| 18 | Partition of a set intoK subsets with equal sum | Babbar #271 | [`Q018_PartitionKEqualSubsets.java`](Q018_PartitionKEqualSubsets.java) |
| 19 | Count all subsequences with sum K | Striver #163 | [`Q019_CountSubsequencesSumK.java`](Q019_CountSubsequencesSumK.java) |
| 20 | Find the K-th Permutation Sequence of first N natural numbers | Babbar #272 | [`Q020_KthPermutationSequence.java`](Q020_KthPermutationSequence.java) |
| 21 | Check if there exists a subsequence with sum K | Striver #164 · Babbar #261 | [`Q021_SubsequenceSumKExists.java`](Q021_SubsequenceSumKExists.java) |
| 22 | Combination Sum | Striver #165 · Babbar #265 | [`Q022_CombinationSum.java`](Q022_CombinationSum.java) |
| 23 | Combination Sum-II | Striver #166 | [`Q023_CombinationSumII.java`](Q023_CombinationSumII.java) |
| 24 | Subset Sum-I | Striver #167 · Babbar #122 | [`Q024_SubsetSumsI.java`](Q024_SubsetSumsI.java) |
| 25 | Subset Sum-II | Striver #168 | [`Q025_SubsetsII.java`](Q025_SubsetsII.java) |
| 26 | Combination Sum –III | Striver #169 | [`Q026_CombinationSumIII.java`](Q026_CombinationSumIII.java) |
| 27 | Letter Combinations of a Phone number | Striver #170 | [`Q027_LetterCombinationsPhone.java`](Q027_LetterCombinationsPhone.java) |
| 28 | Palindrome Partitioning | Striver #171 · Babbar #260 | [`Q028_PalindromePartitioning.java`](Q028_PalindromePartitioning.java) |
| 29 | Word Search | Striver #172 | [`Q029_WordSearch.java`](Q029_WordSearch.java) |
| 30 | N Queen | Striver #173 · Babbar #255 | [`Q030_NQueens.java`](Q030_NQueens.java) |
| 31 | Rat in a Maze | Striver #174 · Babbar #254 · Babbar #335 | [`Q031_RatInAMaze.java`](Q031_RatInAMaze.java) |
| 32 | Word Break | Striver #175 · Babbar #63 · Babbar #256 · Babbar #416 | [`Q032_WordBreak.java`](Q032_WordBreak.java) |
| 33 | M Coloring Problem | Striver #176 · Babbar #259 · Babbar #353 · Babbar #365 | [`Q033_MColoring.java`](Q033_MColoring.java) |
| 34 | Sudoko Solver | Striver #177 · Babbar #258 | [`Q034_SudokuSolver.java`](Q034_SudokuSolver.java) |
| 35 | Expression Add Operators | Striver #178 | [`Q035_ExpressionAddOperators.java`](Q035_ExpressionAddOperators.java) |

## 📘 Concepts

**Backtracking template** — choose, explore, un-choose:
```java
void solve(int index, List<Integer> current) {
    if (index == n) { record(current); return; }
    current.add(a[index]);            // pick
    solve(index + 1, current);
    current.remove(current.size() - 1);   // undo the pick (backtrack)
    solve(index + 1, current);        // not pick
}
```
- Subsets of n elements: 2ⁿ leaves → O(2ⁿ · n).
- To avoid duplicate combinations: sort, and at each level skip a value equal to the previous one at the same level (`if (i > start && a[i] == a[i-1]) continue;`).
- To **count** instead of list, return 0/1 from the base case and add the results of the branches. To **stop at the first** answer, return a boolean and stop as soon as a branch returns true.

## 📝 Questions in detail

### 1. Recursive Implementation of atoi()  ·  Striver #154

Implement atoi (string to 32-bit integer with leading spaces, an optional sign, digits until a non-digit, and clamping) using recursion for the digit-reading part.

**Approach:** Skip spaces and read the sign iteratively, then call parse(i, acc): if s[i] is not a digit return acc; otherwise acc = acc·10 + digit, clamp as soon as it passes the int range, and recurse on i + 1.

**Complexity:** Time O(n), Space O(n) recursion  ·  **Code:** [`Q001_AtoiRecursive.java`](Q001_AtoiRecursive.java)

### 2. Remove Invalid Parentheses  ·  Babbar #257

Remove the minimum number of parentheses to make the string valid; return all possible results (sorted).

**Approach:** BFS by number of removals: level 0 is the string itself; each level removes one more character. Stop at the first level that contains valid strings and return all of them (a set avoids duplicates).

**Complexity:** Time O(n · 2^n) worst, Space O(2^n)  ·  **Code:** [`Q002_RemoveInvalidParentheses.java`](Q002_RemoveInvalidParentheses.java)

### 3. Pow(x, n)  ·  Striver #155 · Striver #196

Compute x raised to the power n (n can be negative or as small as Integer.MIN_VALUE).

**Approach:** Fast (binary) exponentiation: xⁿ = (x²)^(n/2) for even n, and x·xⁿ⁻¹ for odd n. For negative n compute (1/x)^|n| — store n in a long because -Integer.MIN_VALUE overflows int.

**Complexity:** Time O(log n), Space O(log n) recursive / O(1) iterative  ·  **Code:** [`Q003_PowXN.java`](Q003_PowXN.java)

### 4. The Knight’s tour problem  ·  Babbar #262

Find a sequence of knight moves that visits every square of an n×n board exactly once (starting at the top-left corner).

**Approach:** Backtracking with Warnsdorff's heuristic: try the next squares in increasing order of their number of onward moves (visit hard-to-reach squares first). This finds a tour almost without backtracking; plain backtracking would also work but is exponentially slower.

**Complexity:** Exponential worst case; near O(n²) with the heuristic  ·  **Code:** [`Q004_KnightsTour.java`](Q004_KnightsTour.java)

### 5. Count Good numbers  ·  Striver #156

A digit string is good if digits at even indexes are even (0,2,4,6,8: 5 choices) and digits at odd indexes are prime (2,3,5,7: 4 choices). Count good strings of length n modulo 1e9+7 (n up to 10^15).

**Approach:** There are ⌈n/2⌉ even positions and ⌊n/2⌋ odd positions, so the answer is 5^⌈n/2⌉ · 4^⌊n/2⌋ mod p, computed with modular fast exponentiation.

**Complexity:** Time O(log n), Space O(1)  ·  **Code:** [`Q005_CountGoodNumbers.java`](Q005_CountGoodNumbers.java)

### 6. Tug of War  ·  Babbar #263

Split n numbers into two subsets of sizes ⌊n/2⌋ and ⌈n/2⌉ so that the difference of their sums is minimum.

**Approach:** Backtracking: choose ⌊n/2⌋ elements for the first subset, tracking the current sum; prune when not enough elements remain. Record the best difference.

**Complexity:** Time O(C(n, n/2)), Space O(n)  ·  **Code:** [`Q006_TugOfWar.java`](Q006_TugOfWar.java)

### 7. Sort a stack using recursion  ·  Striver #157 · Babbar #287

Sort a stack so the largest element is on top, using only recursion (no loops and no other data structure).

**Approach:** sort(stack): pop the top, sort the rest recursively, then insertSorted(top). insertSorted(x): if the stack is empty or its top ≤ x, push x; otherwise pop the top, insert x recursively, and push the popped value back.

**Complexity:** Time O(n²), Space O(n) recursion  ·  **Code:** [`Q007_SortStackRecursion.java`](Q007_SortStackRecursion.java)

### 8. Find shortest safe route in a path with landmines  ·  Babbar #264

In a grid, 0 is a landmine and the 4 cells around a mine are unsafe too. Find the minimum number of moves from any safe cell of the first column to any safe cell of the last column (-1 if impossible).

**Approach:** Mark unsafe cells, then multi-source BFS starting from every safe cell in the first column.

**Complexity:** Time O(R·C), Space O(R·C)  ·  **Code:** [`Q008_ShortestSafeRoute.java`](Q008_ShortestSafeRoute.java)

### 9. Reverse a stack using recursion  ·  Striver #158 · Babbar #285 · Babbar #286

Reverse a stack using recursion only. (This needs "insert at the bottom of a stack", which is Love Babbar's problem #285.)

**Approach:** insertAtBottom(x): if empty push x; else pop the top, insert x at the bottom recursively, push the top back. reverse(stack): pop the top, reverse the rest, insert the popped element at the bottom.

**Complexity:** Time O(n²), Space O(n) recursion  ·  **Code:** [`Q009_ReverseStackRecursion.java`](Q009_ReverseStackRecursion.java)

### 10. Find Maximum number possible by doing at-most K swaps  ·  Babbar #266

Find the largest number obtainable from a digit string by at most k swaps of two digits.

**Approach:** Backtracking: at position i find the maximum digit in the suffix; if it is larger than s[i], try swapping it with each occurrence of that maximum (using one swap) and recurse; if s[i] is already the maximum, move on without spending a swap.

**Complexity:** Time O(n^k) worst, much less in practice; Space O(n)  ·  **Code:** [`Q010_MaxNumberKSwaps.java`](Q010_MaxNumberKSwaps.java)

### 11. Generate all binary strings  ·  Striver #159

Generate all binary strings of length n that have no two consecutive 1s, in increasing order.

**Approach:** Build character by character: we can always append '0'; we can append '1' only if the last character is not '1'.

**Complexity:** Time O(Fib(n) · n) — the count of valid strings is a Fibonacci number, Space O(n)  ·  **Code:** [`Q011_GenerateBinaryStrings.java`](Q011_GenerateBinaryStrings.java)

### 12. Find if there is a path of more than k length from a source  ·  Babbar #268 · Babbar #364

In a weighted undirected graph, is there a simple path from the source whose total weight is at least k?

**Approach:** Backtracking DFS over simple paths with a visited array; return true as soon as the accumulated weight reaches k.

**Complexity:** Time O(n!) worst, Space O(n)  ·  **Code:** [`Q012_PathMoreThanK.java`](Q012_PathMoreThanK.java)

### 13. Generate Paranthesis  ·  Striver #160

Generate all combinations of n pairs of well-formed parentheses.

**Approach:** Add '(' while open < n; add ')' only while close < open. Every leaf at length 2n is valid.

**Complexity:** Time O(Catalan(n) · n), Space O(n)  ·  **Code:** [`Q013_GenerateParentheses.java`](Q013_GenerateParentheses.java)

### 14. Longest Possible Route in a Matrix with Hurdles  ·  Babbar #269

Find the length of the longest simple path from source to destination in a grid where 0 cells are hurdles (moves in 4 directions); -1 if unreachable.

**Approach:** Backtracking DFS: mark the cell, try 4 neighbours, unmark; keep the maximum path length that reaches the destination.

**Complexity:** Time O(4^(R·C)) worst, Space O(R·C)  ·  **Code:** [`Q014_LongestRouteHurdles.java`](Q014_LongestRouteHurdles.java)

### 15. Print all subsequences/Power Set  ·  Striver #161 · Babbar #56

Return all subsets (the power set) of an array of distinct numbers, and all subsequences of a string.

**Approach:** Pick / not-pick recursion: at each index either include the element or skip it; at the end record the current subset. 2ⁿ subsets. (The bit-mask method is in Step 8.)

**Complexity:** Time O(2ⁿ · n), Space O(n) recursion  ·  **Code:** [`Q015_PowerSetSubsequences.java`](Q015_PowerSetSubsequences.java)

### 16. Print all possible paths from top left to bottom right of a mXn matrix  ·  Babbar #270

Print all paths from the top-left to the bottom-right of an m×n matrix moving only down or right.

**Approach:** Recursion appending the current cell; at the bottom-right corner record the path; otherwise go down, then right, and backtrack.

**Complexity:** Time O(C(m+n−2, m−1) · (m+n)), Space O(m+n)  ·  **Code:** [`Q016_AllPathsMatrix.java`](Q016_AllPathsMatrix.java)

### 17. Learn All Patterns of Subsequences (Theory)  ·  Striver #162

Learn the three variations of the subsequence pattern on one example — subsequences with sum K: (1) print all of them, (2) print only the first one, (3) count them.

**Approach:** Same pick / not-pick tree in all three. (1) record at every leaf where sum == K. (2) return a boolean and stop the recursion as soon as a branch returns true. (3) return 1 / 0 from the leaf and return left + right.

**Complexity:** Time O(2ⁿ), Space O(n)  ·  **Code:** [`Q017_SubsequencePatterns.java`](Q017_SubsequencePatterns.java)

### 18. Partition of a set intoK subsets with equal sum  ·  Babbar #271

Can the array be partitioned into k subsets with equal sums?

**Approach:** Target = total / k (must divide). Sort descending (big numbers first fail faster) and place each number into a bucket that still has room, backtracking. Skip buckets with the same current sum as a previous bucket (symmetry pruning).

**Complexity:** Time O(k^n) worst, heavily pruned; Space O(n)  ·  **Code:** [`Q018_PartitionKEqualSubsets.java`](Q018_PartitionKEqualSubsets.java)

### 19. Count all subsequences with sum K  ·  Striver #163

Count the subsequences of an array of non-negative numbers whose sum equals K.

**Approach:** Pick / not-pick returning counts. Because numbers are non-negative, a branch whose sum already exceeds K can be cut. (Step 16 turns this into DP: O(n·K).)

**Complexity:** Time O(2ⁿ), Space O(n)  ·  **Code:** [`Q019_CountSubsequencesSumK.java`](Q019_CountSubsequencesSumK.java)

### 20. Find the K-th Permutation Sequence of first N natural numbers  ·  Babbar #272

Return the k-th permutation (1-based, lexicographic) of 1..n.

**Approach:** Factorial number system: with (n−1)! permutations per leading digit, the first digit is the ((k−1) / (n−1)!)-th remaining number; continue with k = (k−1) % (n−1)! + 1 on the remaining numbers.

**Complexity:** Time O(n²), Space O(n)  ·  **Code:** [`Q020_KthPermutationSequence.java`](Q020_KthPermutationSequence.java)

### 21. Check if there exists a subsequence with sum K  ·  Striver #164 · Babbar #261

Decide whether some subsequence of the array sums to K (the subset sum problem, solved by backtracking).

**Approach:** Pick / not-pick returning a boolean; stop as soon as one branch succeeds. Prune when the running sum passes K (non-negative values).

**Complexity:** Time O(2ⁿ) worst, Space O(n)  ·  **Code:** [`Q021_SubsequenceSumKExists.java`](Q021_SubsequenceSumKExists.java)

### 22. Combination Sum  ·  Striver #165 · Babbar #265

Given distinct candidates and a target, return all unique combinations where candidates may be used any number of times and sum to target.

**Approach:** At index i either take a[i] again (stay at i, target reduced) if a[i] ≤ target, or move to i + 1. Record when target reaches 0.

**Complexity:** Time O(2^(target/min) · k) roughly, Space O(target/min)  ·  **Code:** [`Q022_CombinationSum.java`](Q022_CombinationSum.java)

### 23. Combination Sum-II  ·  Striver #166

Candidates may contain duplicates and each may be used once. Return all unique combinations that sum to target.

**Approach:** Sort. At each level loop i from start; skip a[i] if it equals a[i-1] at the same level (i > start) to avoid duplicate combinations; stop when a[i] > target (sorted); recurse with i + 1.

**Complexity:** Time O(2ⁿ · k), Space O(n)  ·  **Code:** [`Q023_CombinationSumII.java`](Q023_CombinationSumII.java)

### 24. Subset Sum-I  ·  Striver #167 · Babbar #122

Return the sums of all 2ⁿ subsets of an array, sorted in increasing order.

**Approach:** Pick / not-pick passing the running sum; add it at every leaf, then sort.

**Complexity:** Time O(2ⁿ log 2ⁿ), Space O(2ⁿ)  ·  **Code:** [`Q024_SubsetSumsI.java`](Q024_SubsetSumsI.java)

### 25. Subset Sum-II  ·  Striver #168

Return all unique subsets of an array that may contain duplicates.

**Approach:** Sort, then at every recursion level record the current subset and try each next element from start, skipping a value equal to the previous one at the same level.

**Complexity:** Time O(2ⁿ · n), Space O(n)  ·  **Code:** [`Q025_SubsetsII.java`](Q025_SubsetsII.java)

### 26. Combination Sum –III  ·  Striver #169

Find all combinations of k distinct numbers from 1..9 that add up to n.

**Approach:** Try numbers from start to 9 in increasing order; stop when the combination has k numbers or the sum goes negative.

**Complexity:** Time O(C(9, k) · k), Space O(k)  ·  **Code:** [`Q026_CombinationSumIII.java`](Q026_CombinationSumIII.java)

### 27. Letter Combinations of a Phone number  ·  Striver #170

Given digits 2–9, return all letter combinations they could represent on a phone keypad.

**Approach:** For the digit at index i, try each of its letters and recurse on i + 1; record when all digits are used.

**Complexity:** Time O(4ⁿ · n), Space O(n)  ·  **Code:** [`Q027_LetterCombinationsPhone.java`](Q027_LetterCombinationsPhone.java)

### 28. Palindrome Partitioning  ·  Striver #171 · Babbar #260

Partition a string so that every part is a palindrome; return all such partitions.

**Approach:** From index start try every end; if s[start..end] is a palindrome, take it as the next part and recurse from end + 1.

**Complexity:** Time O(2ⁿ · n), Space O(n)  ·  **Code:** [`Q028_PalindromePartitioning.java`](Q028_PalindromePartitioning.java)

### 29. Word Search  ·  Striver #172

Return true if a word exists in a grid of letters, formed by sequentially adjacent cells (up/down/left/right), each cell used at most once.

**Approach:** DFS from every cell that matches the first letter; mark the cell visited (temporarily change it), explore the four neighbours for the next letter, and restore it while backtracking.

**Complexity:** Time O(m·n·4^L), Space O(L)  ·  **Code:** [`Q029_WordSearch.java`](Q029_WordSearch.java)

### 30. N Queen  ·  Striver #173 · Babbar #255

Place n queens on an n×n board so that no two attack each other. Return all solutions (each as a list of row strings).

**Approach:** Place one queen per column (or row). Keep three boolean arrays for used rows, used "/" diagonals (r + c) and used "\" diagonals (r - c + n - 1) so each safety check is O(1).

**Complexity:** Time O(n!), Space O(n²) for the board  ·  **Code:** [`Q030_NQueens.java`](Q030_NQueens.java)

### 31. Rat in a Maze  ·  Striver #174 · Babbar #254 · Babbar #335

A rat starts at (0,0) of an n×n maze (1 = open, 0 = blocked) and must reach (n-1, n-1) moving D, L, R, U without revisiting a cell. Return all paths as direction strings in lexicographic order.

**Approach:** DFS trying directions in the order D, L, R, U (alphabetical), marking cells visited and unmarking on backtrack.

**Complexity:** Time O(4^(n²)) worst, Space O(n²)  ·  **Code:** [`Q031_RatInAMaze.java`](Q031_RatInAMaze.java)

### 32. Word Break  ·  Striver #175 · Babbar #63 · Babbar #256 · Babbar #416

(a) Can the string be segmented into a sequence of dictionary words? (b) Print all ways to break it into dictionary words separated by spaces (Love Babbar's backtracking version).

**Approach:** (a) dp[i] = true if s[0..i) can be segmented: dp[i] = OR over j < i of dp[j] && dict contains s[j..i). (b) Backtracking: try every dictionary prefix and recurse on the rest; memoise results per start index for speed.

**Complexity:** (a) Time O(n² · L), Space O(n). (b) Exponential in the number of sentences  ·  **Code:** [`Q032_WordBreak.java`](Q032_WordBreak.java)

### 33. M Coloring Problem  ·  Striver #176 · Babbar #259 · Babbar #353 · Babbar #365

Can the vertices of an undirected graph be coloured with at most m colours so that no edge joins two vertices of the same colour?

**Approach:** Colour vertices one by one; for vertex v try colours 1..m that no already-coloured neighbour uses, recurse, and undo on failure.

**Complexity:** Time O(mⁿ), Space O(n)  ·  **Code:** [`Q033_MColoring.java`](Q033_MColoring.java)

### 34. Sudoko Solver  ·  Striver #177 · Babbar #258

Fill a 9×9 Sudoku so that each row, column and 3×3 box contains 1–9 exactly once ('.' marks empty cells).

**Approach:** Find the next empty cell, try digits 1–9 that are valid in its row, column and box, recurse, and undo on failure. Boolean tables rows[r][d], cols[c][d], boxes[b][d] make each check O(1).

**Complexity:** Time O(9^(empty cells)) worst, much faster in practice; Space O(81)  ·  **Code:** [`Q034_SudokuSolver.java`](Q034_SudokuSolver.java)

### 35. Expression Add Operators  ·  Striver #178

Insert the operators +, -, * between the digits of num so that the expression evaluates to target. Return all such expressions (no operands with leading zeros).

**Approach:** Backtracking over where the next operand ends. Track the running value and the last operand so '*' can be applied with the right precedence: value - last + last * cur.

**Complexity:** Time O(4ⁿ · n), Space O(n)  ·  **Code:** [`Q035_ExpressionAddOperators.java`](Q035_ExpressionAddOperators.java)

---

[🏠 Home](../README.md)

# 12. Greedy Algorithms

_Greedy choices, intervals, scheduling and classic greedy contest problems._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Assign Cookies | Striver #258 | [`Q001_AssignCookies.java`](Q001_AssignCookies.java) |
| 2 | Huffman Coding | Babbar #221 | [`Q002_HuffmanCoding.java`](Q002_HuffmanCoding.java) |
| 3 | Fractional Knapsack Problem | Striver #259 · Babbar #223 | [`Q003_FractionalKnapsack.java`](Q003_FractionalKnapsack.java) |
| 4 | Water Connection Problem | Babbar #222 | [`Q004_WaterConnection.java`](Q004_WaterConnection.java) |
| 5 | Greedy algorithm to find minimum number of coins | Striver #260 · Babbar #224 | [`Q005_MinimumCoinsGreedy.java`](Q005_MinimumCoinsGreedy.java) |
| 6 | Maximum trains for which stoppage can be provided | Babbar #225 | [`Q006_MaxTrainsStoppage.java`](Q006_MaxTrainsStoppage.java) |
| 7 | Lemonade Change | Striver #261 | [`Q007_LemonadeChange.java`](Q007_LemonadeChange.java) |
| 8 | Buy Maximum Stocks if i stocks can be bought on i-th day | Babbar #227 | [`Q008_BuyMaximumStocks.java`](Q008_BuyMaximumStocks.java) |
| 9 | Valid Paranthesis Checker | Striver #262 | [`Q009_ValidParenthesisString.java`](Q009_ValidParenthesisString.java) |
| 10 | Find the minimum and maximum amount to buy all N candies | Babbar #228 | [`Q010_CandyStoreMinMax.java`](Q010_CandyStoreMinMax.java) |
| 11 | N meetings in one room | Striver #263 · Babbar #219 · Babbar #232 | [`Q011_NMeetingsOneRoom.java`](Q011_NMeetingsOneRoom.java) |
| 12 | Minimize Cash Flow among a given set of friends who have borrowed money from each other | Babbar #229 · Babbar #371 | [`Q012_MinimizeCashFlow.java`](Q012_MinimizeCashFlow.java) |
| 13 | Jump Game | Striver #264 | [`Q013_JumpGame.java`](Q013_JumpGame.java) |
| 14 | Minimum Cost to cut a board into squares | Babbar #230 · Babbar #247 | [`Q014_BoardCuttingSquares.java`](Q014_BoardCuttingSquares.java) |
| 15 | Jump Game 2 | Striver #265 · Babbar #10 · Babbar #407 | [`Q015_JumpGameII.java`](Q015_JumpGameII.java) |
| 16 | Check if it is possible to survive on Island | Babbar #231 | [`Q016_SurviveOnIsland.java`](Q016_SurviveOnIsland.java) |
| 17 | Minimum number of platforms required for a railway | Striver #266 · Babbar #226 | [`Q017_MinimumPlatforms.java`](Q017_MinimumPlatforms.java) |
| 18 | Maximum product subset of an array | Babbar #233 | [`Q018_MaxProductSubset.java`](Q018_MaxProductSubset.java) |
| 19 | Job sequencing Problem | Striver #267 · Babbar #220 | [`Q019_JobSequencing.java`](Q019_JobSequencing.java) |
| 20 | Maximize array sum after K negations | Babbar #234 | [`Q020_MaximizeSumKNegations.java`](Q020_MaximizeSumKNegations.java) |
| 21 | Candy | Striver #268 | [`Q021_Candy.java`](Q021_Candy.java) |
| 22 | Maximize the sum of arr[i]*i | Babbar #235 | [`Q022_MaximizeSumIndexProduct.java`](Q022_MaximizeSumIndexProduct.java) |
| 23 | Program for Shortest Job First (or SJF) CPU Scheduling | Striver #269 · Babbar #239 | [`Q023_ShortestJobFirst.java`](Q023_ShortestJobFirst.java) |
| 24 | Maximum sum of absolute difference of an array | Babbar #236 · Babbar #237 | [`Q024_MaxSumAbsDifference.java`](Q024_MaxSumAbsDifference.java) |
| 25 | Program for Least Recently Used (LRU) Page Replacement Algorithm | Striver #270 · Babbar #240 | [`Q025_LRUPageReplacement.java`](Q025_LRUPageReplacement.java) |
| 26 | Minimum sum of absolute difference of pairs of two arrays | Babbar #238 | [`Q026_MinSumAbsDiffPairs.java`](Q026_MinSumAbsDiffPairs.java) |
| 27 | Insert Interval | Striver #271 | [`Q027_InsertInterval.java`](Q027_InsertInterval.java) |
| 28 | Smallest subset with sum greater than all other elements | Babbar #241 | [`Q028_SmallestSubsetGreaterSum.java`](Q028_SmallestSubsetGreaterSum.java) |
| 29 | Non-overlapping Intervals | Striver #273 | [`Q029_NonOverlappingIntervals.java`](Q029_NonOverlappingIntervals.java) |
| 30 | DEFKIN -Defense of a Kingdom | Babbar #243 | [`Q030_DefenseOfKingdom.java`](Q030_DefenseOfKingdom.java) |
| 31 | DIEHARD -DIE HARD | Babbar #244 | [`Q031_DieHard.java`](Q031_DieHard.java) |
| 32 | GERGOVIA -Wine trading in Gergovia | Babbar #245 | [`Q032_WineTradingGergovia.java`](Q032_WineTradingGergovia.java) |
| 33 | Picking Up Chicks | Babbar #246 | [`Q033_PickingUpChicks.java`](Q033_PickingUpChicks.java) |
| 34 | ARRANGE -Arranging Amplifiers | Babbar #248 | [`Q034_ArrangingAmplifiers.java`](Q034_ArrangingAmplifiers.java) |
| 35 | K Centers Problem | Babbar #249 | [`Q035_KCentersProblem.java`](Q035_KCentersProblem.java) |
| 36 | Find smallest number with given number of digits and sum of digits | Babbar #251 | [`Q036_SmallestNumberDigitsSum.java`](Q036_SmallestNumberDigitsSum.java) |
| 37 | Find maximum sum possible equal sum of three stacks | Babbar #253 | [`Q037_EqualSumThreeStacks.java`](Q037_EqualSumThreeStacks.java) |

## 📘 Concepts

Greedy works when a locally optimal choice never hurts the final answer (the **greedy-choice property**). Prove it with an exchange argument ("if an optimal solution did something else, swapping to the greedy choice is no worse") — or find a counter-example and switch to DP. Classic keys: sort intervals by **end time** to fit the most of them; sort items by **value/weight ratio** for fractional knapsack; sort jobs by **profit**.

## 📝 Questions in detail

### 1. Assign Cookies  ·  Striver #258

Child i is content with a cookie of size ≥ g[i]. Each child gets at most one cookie. Maximise the number of content children.

**Approach:** Sort both. Give each child (smallest greed first) the smallest cookie that satisfies them, with two pointers.

**Complexity:** Time O(n log n + m log m), Space O(1)  ·  **Code:** [`Q001_AssignCookies.java`](Q001_AssignCookies.java)

### 2. Huffman Coding  ·  Babbar #221

Build Huffman codes for characters with given frequencies and print them in preorder of the Huffman tree.

**Approach:** Min-heap of trees by frequency: repeatedly merge the two least frequent trees into a new node. The left edge is '0' and the right edge '1'; a leaf's code is its root-to-leaf path. The total encoded length Σ freq·len is the minimum possible for a prefix code.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q002_HuffmanCoding.java`](Q002_HuffmanCoding.java)

### 3. Fractional Knapsack Problem  ·  Striver #259 · Babbar #223

Items have values and weights; you may take fractions of items. Maximise the value that fits into capacity W.

**Approach:** Sort by value/weight in decreasing order; take whole items while they fit, then the fitting fraction of the next one.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q003_FractionalKnapsack.java`](Q003_FractionalKnapsack.java)

### 4. Water Connection Problem  ·  Babbar #222

Houses are joined by one-way pipes (each house has at most one pipe in and one pipe out, with a diameter). Install a tank at every house with an outgoing but no incoming pipe and a tap at the end of its chain. Report (tank, tap, minimum diameter on the chain), ordered by tank.

**Approach:** Record each house's outgoing pipe and whether it has an incoming one. For every house with out but no in, follow the chain to the end tracking the minimum diameter.

**Complexity:** Time O(n + p), Space O(n)  ·  **Code:** [`Q004_WaterConnection.java`](Q004_WaterConnection.java)

### 5. Greedy algorithm to find minimum number of coins  ·  Striver #260 · Babbar #224

Using Indian currency denominations {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000} (unlimited supply), make amount V with the fewest notes/coins.

**Approach:** Take the largest denomination that fits repeatedly. This is optimal for canonical coin systems like this one; for arbitrary coins (e.g. {1, 3, 4} for 6) greedy fails and DP is needed (Step 16).

**Complexity:** Time O(V / smallest) worst, O(number of coins in the answer) in practice  ·  **Code:** [`Q005_MinimumCoinsGreedy.java`](Q005_MinimumCoinsGreedy.java)

### 6. Maximum trains for which stoppage can be provided  ·  Babbar #225

A station has n platforms. Each train has an arrival time, a departure time and the platform it wants. A platform can hold one train at a time. Maximise the number of trains that can stop.

**Approach:** Platforms are independent: for each platform run activity selection — sort its trains by departure and greedily take a train whose arrival is not earlier than the last chosen departure.

**Complexity:** Time O(m log m), Space O(m)  ·  **Code:** [`Q006_MaxTrainsStoppage.java`](Q006_MaxTrainsStoppage.java)

### 7. Lemonade Change  ·  Striver #261

Lemonade costs 5. Customers pay with 5, 10 or 20 in order; you start with no change. Can you give everyone correct change?

**Approach:** Count 5s and 10s. For 10 give a 5. For 20 prefer 10 + 5 (keeps 5s, which are more flexible), else 5 + 5 + 5.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q007_LemonadeChange.java`](Q007_LemonadeChange.java)

### 8. Buy Maximum Stocks if i stocks can be bought on i-th day  ·  Babbar #227

On day i (1-based) the stock price is price[i] and at most i stocks can be bought. With k money, maximise the number of stocks bought.

**Approach:** Sort the days by price and buy from the cheapest day: take min(limit, money / price) stocks there, then continue.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q008_BuyMaximumStocks.java`](Q008_BuyMaximumStocks.java)

### 9. Valid Paranthesis Checker  ·  Striver #262

A string has '(', ')' and '*', where '*' may be '(', ')' or empty. Is it a valid parentheses string?

**Approach:** Track the range [lo, hi] of possible open counts. '(' → both +1; ')' → both −1; '*' → lo −1, hi +1. If hi < 0 fail; clamp lo at 0. Valid if lo == 0 at the end.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q009_ValidParenthesisString.java`](Q009_ValidParenthesisString.java)

### 10. Find the minimum and maximum amount to buy all N candies  ·  Babbar #228

For every candy bought you get up to K other candies free. Find the minimum and the maximum money needed to get all N candies.

**Approach:** Sort. Minimum: buy the cheapest remaining candy and take the K most expensive ones free. Maximum: buy the most expensive and take the K cheapest free. Each purchase removes K + 1 candies.

**Complexity:** Time O(n log n), Space O(1)  ·  **Code:** [`Q010_CandyStoreMinMax.java`](Q010_CandyStoreMinMax.java)

### 11. N meetings in one room  ·  Striver #263 · Babbar #219 · Babbar #232

Meetings have start and end times; one room. Select the maximum number of non-overlapping meetings (a meeting cannot start at the exact end time of the previous one). The activity selection problem is the same.

**Approach:** Sort by end time and greedily pick each meeting that starts after the last picked one ends — finishing early leaves the most room for the rest.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q011_NMeetingsOneRoom.java`](Q011_NMeetingsOneRoom.java)

### 12. Minimize Cash Flow among a given set of friends who have borrowed money from each other  ·  Babbar #229 · Babbar #371

graph[i][j] is the money person i owes person j. Settle all debts with the minimum number of transactions (greedy version).

**Approach:** Compute every person's net amount (received − paid). Repeatedly let the biggest debtor pay the biggest creditor min(|debt|, credit); at least one of them is settled each time, so there are at most n − 1 transactions.

**Complexity:** Time O(n²), Space O(n)  ·  **Code:** [`Q012_MinimizeCashFlow.java`](Q012_MinimizeCashFlow.java)

### 13. Jump Game  ·  Striver #264

a[i] is the maximum jump length from index i. Starting at index 0, can you reach the last index?

**Approach:** Track the farthest reachable index; if i ever exceeds it you are stuck.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q013_JumpGame.java`](Q013_JumpGame.java)

### 14. Minimum Cost to cut a board into squares  ·  Babbar #230 · Babbar #247

Cut an m×n board into 1×1 squares. Each vertical line i costs X[i] and each horizontal line j costs Y[j] per piece it crosses. Minimise the total cost. (SPOJ CHOCOLA is the same problem.)

**Approach:** Sort both cost lists descending and always make the most expensive remaining cut first: a cut's cost is multiplied by the number of pieces in the other direction, so expensive cuts should be done while there are few pieces.

**Complexity:** Time O(m log m + n log n), Space O(1)  ·  **Code:** [`Q014_BoardCuttingSquares.java`](Q014_BoardCuttingSquares.java)

### 15. Jump Game 2  ·  Striver #265 · Babbar #10 · Babbar #407

Return the minimum number of jumps to reach the last index (-1 if impossible — the GFG version).

**Approach:** BFS by levels on ranges: the current range [l, r] is reachable in `jumps` jumps; the next range ends at the farthest i + a[i] for i in [l, r].

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q015_JumpGameII.java`](Q015_JumpGameII.java)

### 16. Check if it is possible to survive on Island  ·  Babbar #231

You must survive S days needing M units of food per day. The only shop sells at most N units per day and is closed on Sundays (day 1 is Monday). Find the minimum number of days you must shop, or -1.

**Approach:** Impossible if N < M, or if S ≥ 7 and six shopping days cannot cover a week (6N < 7M). Otherwise buy as early as possible: days = ceil(S·M / N).

**Complexity:** O(1)  ·  **Code:** [`Q016_SurviveOnIsland.java`](Q016_SurviveOnIsland.java)

### 17. Minimum number of platforms required for a railway  ·  Striver #266 · Babbar #226

Given train arrival and departure times, find the minimum number of platforms so no train waits.

**Approach:** Sort arrivals and departures separately and merge: an arrival before (or at the same time as) the next departure needs a new platform; otherwise a platform is freed. Track the maximum in use.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q017_MinimumPlatforms.java`](Q017_MinimumPlatforms.java)

### 18. Maximum product subset of an array  ·  Babbar #233

Find the maximum product of a non-empty subset of the array.

**Approach:** Multiply all non-zero numbers; if the count of negatives is odd, drop the negative closest to zero. Edge cases: all zeros → 0; a single negative and the rest zeros → 0; a single negative alone → itself.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q018_MaxProductSubset.java`](Q018_MaxProductSubset.java)

### 19. Job sequencing Problem  ·  Striver #267 · Babbar #220

Each job takes one unit of time and has a deadline and a profit. Schedule jobs to maximise profit; return [number of jobs, total profit].

**Approach:** Sort by profit descending; put each job in the latest free slot at or before its deadline (a disjoint-set "next free slot" makes it near O(n)).

**Complexity:** Time O(n log n + n·α(n)), Space O(max deadline)  ·  **Code:** [`Q019_JobSequencing.java`](Q019_JobSequencing.java)

### 20. Maximize array sum after K negations  ·  Babbar #234

Exactly K times, negate any element (the same one may be chosen again). Maximise the array sum.

**Approach:** Sort; negate negatives from the smallest while K lasts. If K is still odd afterwards, negate the element with the smallest absolute value once.

**Complexity:** Time O(n log n), Space O(1)  ·  **Code:** [`Q020_MaximizeSumKNegations.java`](Q020_MaximizeSumKNegations.java)

### 21. Candy  ·  Striver #268

Children stand in a line with ratings. Each gets at least one candy; a child with a higher rating than a neighbour gets more than that neighbour. Minimise the total.

**Approach:** Left pass: if rating rises, candy = left + 1. Right pass: if rating rises to the left, candy = max(candy, right + 1). Sum.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q021_Candy.java`](Q021_Candy.java)

### 22. Maximize the sum of arr[i]*i  ·  Babbar #235

Rearrange the array to maximise Σ a[i]·i (mod 1e9+7).

**Approach:** By the rearrangement inequality the largest values should get the largest indexes: sort ascending.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q022_MaximizeSumIndexProduct.java`](Q022_MaximizeSumIndexProduct.java)

### 23. Program for Shortest Job First (or SJF) CPU Scheduling  ·  Striver #269 · Babbar #239

Non-preemptive Shortest Job First CPU scheduling: all processes arrive at time 0 with given burst times. Return the average waiting time (floored).

**Approach:** Run the shortest jobs first: sort the bursts; each job waits for the sum of the bursts before it.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q023_ShortestJobFirst.java`](Q023_ShortestJobFirst.java)

### 24. Maximum sum of absolute difference of an array  ·  Babbar #236 · Babbar #237

Arrange the numbers in a circle to maximise the sum of absolute differences of adjacent elements.

**Approach:** Sort and interleave smallest and largest: a0, a(n−1), a1, a(n−2), … Every small number sits between large ones, which maximises the sum (each number contributes twice, with the right sign).

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q024_MaxSumAbsDifference.java`](Q024_MaxSumAbsDifference.java)

### 25. Program for Least Recently Used (LRU) Page Replacement Algorithm  ·  Striver #270 · Babbar #240

Simulate LRU page replacement: with c frames and a reference string of pages, count the page faults.

**Approach:** A LinkedHashSet keeps the pages in order of last use: on a hit move the page to the end; on a miss, if full remove the first (least recently used) page, then add the new one.

**Complexity:** Time O(n), Space O(c)  ·  **Code:** [`Q025_LRUPageReplacement.java`](Q025_LRUPageReplacement.java)

### 26. Minimum sum of absolute difference of pairs of two arrays  ·  Babbar #238

Pair every element of a with one element of b (same size) to minimise Σ |a_i − b_pair(i)|.

**Approach:** Sort both arrays and pair them index by index (crossing pairs can always be uncrossed without increasing the sum).

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q026_MinSumAbsDiffPairs.java`](Q026_MinSumAbsDiffPairs.java)

### 27. Insert Interval  ·  Striver #271

Insert a new interval into a sorted list of non-overlapping intervals, merging where needed.

**Approach:** Three phases: copy intervals that end before the new one starts; merge all that overlap it (min start, max end); copy the rest.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q027_InsertInterval.java`](Q027_InsertInterval.java)

### 28. Smallest subset with sum greater than all other elements  ·  Babbar #241

Find the size of the smallest subset whose sum is strictly greater than the sum of all remaining elements.

**Approach:** Sort descending and take the largest elements until the taken sum exceeds the rest.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q028_SmallestSubsetGreaterSum.java`](Q028_SmallestSubsetGreaterSum.java)

### 29. Non-overlapping Intervals  ·  Striver #273

Return the minimum number of intervals to remove so the rest do not overlap (touching ends are fine).

**Approach:** Keep the maximum number of non-overlapping intervals by sorting by end and picking greedily (like N meetings); the answer is n − kept.

**Complexity:** Time O(n log n), Space O(1)  ·  **Code:** [`Q029_NonOverlappingIntervals.java`](Q029_NonOverlappingIntervals.java)

### 30. DEFKIN -Defense of a Kingdom  ·  Babbar #243

(SPOJ DEFKIN) A W×H grid has crossbow towers; each tower guards its whole row and column. Find the largest rectangle of cells not guarded by any tower.

**Approach:** The free rectangle lies between two consecutive tower columns and two consecutive tower rows. Add 0 and W+1 (H+1) as sentinels, sort, find the largest gap − 1 in each direction, and multiply.

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q030_DefenseOfKingdom.java`](Q030_DefenseOfKingdom.java)

### 31. DIEHARD -DIE HARD  ·  Babbar #244

(SPOJ DIEHARD) Health H, armour A. Each time unit you are in one place: air (+3 H, +2 A), water (−5 H, −10 A) or fire (−20 H, +5 A). You may not stay in the same place two units in a row and die when H or A reaches ≤ 0. Maximise the time survived.

**Approach:** Memoised recursion over (H, A, last place): try both allowed places and keep the best. Greedy insight (also checked): always go to air after water/fire, because air only helps.

**Complexity:** Time O(H·A) states, Space O(H·A)  ·  **Code:** [`Q031_DieHard.java`](Q031_DieHard.java)

### 32. GERGOVIA -Wine trading in Gergovia  ·  Babbar #245

(SPOJ GERGOVIA) Houses on a line want a[i] bottles (positive = buy, negative = sell; Σ a = 0). Moving one bottle between neighbours costs 1 unit of work. Find the minimum total work.

**Approach:** Whatever is not settled at house i must be carried across the edge (i, i+1). So the work is Σ |prefix sums|.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q032_WineTradingGergovia.java`](Q032_WineTradingGergovia.java)

### 33. Picking Up Chicks  ·  Babbar #246

(Code Jam 2010) N chicks run right towards a barn at B at their own speeds; a faster chick behind a slower one must wait unless you lift the slower one over (a swap). Find the minimum swaps so at least K chicks reach the barn within T, or -1.

**Approach:** Scan from the chick nearest the barn. A chick that could make it alone (X + V·T ≥ B) needs one swap for every slow chick in front of it that cannot make it. Take the first K capable chicks, summing their swaps.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q033_PickingUpChicks.java`](Q033_PickingUpChicks.java)

### 34. ARRANGE -Arranging Amplifiers  ·  Babbar #248

(SPOJ ARRANGE) A signal starting at 1 passes through amplifiers in the chosen order; an amplifier with number A turns signal X into A^X, so the order a1 a2 … an produces an^(…^(a2^a1)). Numbers greater than 1 are distinct (1 may repeat). Print the order with the largest output (ties: larger numbers first).

**Approach:** 1s contribute nothing as exponents at the top, so put all 1s first. For numbers ≥ 2 a larger exponent beats a larger base, so sort the rest in descending order. The only exception: exactly the two numbers 2 and 3 → "2 3" (3² = 9 > 2³ = 8).

**Complexity:** Time O(n log n), Space O(n)  ·  **Code:** [`Q034_ArrangingAmplifiers.java`](Q034_ArrangingAmplifiers.java)

### 35. K Centers Problem  ·  Babbar #249

Choose k of n cities as centres to minimise the largest distance from any city to its nearest centre (greedy 2-approximation; the exact problem is NP-hard).

**Approach:** Farthest-first traversal: pick any city, then repeatedly pick the city farthest from the chosen centres. The resulting radius is at most twice the optimal radius (triangle inequality).

**Complexity:** Time O(n·k), Space O(n)  ·  **Code:** [`Q035_KCentersProblem.java`](Q035_KCentersProblem.java)

### 36. Find smallest number with given number of digits and sum of digits  ·  Babbar #251

Find the smallest number with d digits whose digits sum to s (-1 if impossible).

**Approach:** Fill from the last digit: put 9s at the end while the remaining sum allows, keeping at least 1 for the first digit.

**Complexity:** Time O(d), Space O(d)  ·  **Code:** [`Q036_SmallestNumberDigitsSum.java`](Q036_SmallestNumberDigitsSum.java)

### 37. Find maximum sum possible equal sum of three stacks  ·  Babbar #253

Three stacks of positive numbers (top first). Remove some top elements so all three stacks have the same sum, as large as possible.

**Approach:** Compute each stack's sum; repeatedly pop from the stack with the largest sum until all three sums are equal (or a stack is empty → 0).

**Complexity:** Time O(n1 + n2 + n3), Space O(1)  ·  **Code:** [`Q037_EqualSumThreeStacks.java`](Q037_EqualSumThreeStacks.java)

---

[🏠 Home](../README.md)

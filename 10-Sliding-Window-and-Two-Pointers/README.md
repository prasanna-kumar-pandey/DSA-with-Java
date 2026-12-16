# 10. Sliding Window and Two Pointers

_Fixed and variable size windows, two pointers._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Longest Substring Without Repeating Characters | Striver #229 | [`Q001_LongestSubstringNoRepeat.java`](Q001_LongestSubstringNoRepeat.java) |
| 2 | Max Consecutive Ones III | Striver #230 | [`Q002_MaxConsecutiveOnesIII.java`](Q002_MaxConsecutiveOnesIII.java) |
| 3 | Fruit Into Baskets | Striver #231 | [`Q003_FruitIntoBaskets.java`](Q003_FruitIntoBaskets.java) |
| 4 | longest repeating character replacement | Striver #232 | [`Q004_LongestRepeatingReplacement.java`](Q004_LongestRepeatingReplacement.java) |
| 5 | Binary subarray with sum | Striver #233 | [`Q005_BinarySubarraysWithSum.java`](Q005_BinarySubarraysWithSum.java) |
| 6 | Count number of nice subarrays | Striver #234 | [`Q006_CountNiceSubarrays.java`](Q006_CountNiceSubarrays.java) |
| 7 | Number of substring containing all three characters | Striver #235 | [`Q007_SubstringsWithAllThree.java`](Q007_SubstringsWithAllThree.java) |
| 8 | Maximum point you can obtain from cards | Striver #236 | [`Q008_MaxPointsFromCards.java`](Q008_MaxPointsFromCards.java) |
| 9 | Longest Substring with At Most K Distinct Characters | Striver #237 | [`Q009_LongestSubstringKDistinct.java`](Q009_LongestSubstringKDistinct.java) |
| 10 | Subarray with k different integers | Striver #238 | [`Q010_SubarraysKDifferentIntegers.java`](Q010_SubarraysKDifferentIntegers.java) |
| 11 | Minimum Window Substring | Striver #239 · Babbar #83 | [`Q011_MinimumWindowSubstring.java`](Q011_MinimumWindowSubstring.java) |
| 12 | Minimum Window Subsequence | Striver #240 | [`Q012_MinimumWindowSubsequence.java`](Q012_MinimumWindowSubsequence.java) |

## 📘 Concepts

**Variable window template** (longest / count of valid windows):
```java
int l = 0;
for (int r = 0; r < n; r++) {
    add(a[r]);
    while (windowInvalid()) remove(a[l++]);
    best = max(best, r - l + 1);        // or: count += r - l + 1 (all windows ending at r)
}
```
- "Exactly K" = atMost(K) − atMost(K − 1).
- "Minimum window that contains …": expand right until valid, then shrink left while it stays valid, recording the answer.

## 📝 Questions in detail

### 1. Longest Substring Without Repeating Characters  ·  Striver #229

Return the length of the longest substring without repeating characters.

**Approach:** Sliding window with last-seen positions: when s[r] was seen inside the window, jump l to lastSeen + 1. Record r - l + 1.

**Complexity:** Time O(n), Space O(charset)  ·  **Code:** [`Q001_LongestSubstringNoRepeat.java`](Q001_LongestSubstringNoRepeat.java)

### 2. Max Consecutive Ones III  ·  Striver #230

In a binary array, return the longest run of 1s if you may flip at most k zeros.

**Approach:** Window with at most k zeros: extend r, count zeros, shrink l while zeros > k.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q002_MaxConsecutiveOnesIII.java`](Q002_MaxConsecutiveOnesIII.java)

### 3. Fruit Into Baskets  ·  Striver #231

Trees in a row bear fruit types fruits[i]. With two baskets (each holds one type), pick from a contiguous run of trees; return the maximum number of fruits — the longest subarray with at most 2 distinct values.

**Approach:** Sliding window with a count map; shrink while the map has more than 2 types.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q003_FruitIntoBaskets.java`](Q003_FruitIntoBaskets.java)

### 4. longest repeating character replacement  ·  Striver #232

You may replace at most k characters of an upper-case string. Return the length of the longest substring of one repeated letter you can get.

**Approach:** A window is valid if (length − count of its most frequent letter) ≤ k. Keep maxFreq as the best count seen (it never needs to decrease for the answer to stay correct); shrink by one when invalid.

**Complexity:** Time O(n), Space O(26)  ·  **Code:** [`Q004_LongestRepeatingReplacement.java`](Q004_LongestRepeatingReplacement.java)

### 5. Binary subarray with sum  ·  Striver #233

Count the non-empty subarrays of a binary array with sum equal to goal.

**Approach:** exactly(goal) = atMost(goal) − atMost(goal − 1); atMost uses the sliding window adding r − l + 1 for each r.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q005_BinarySubarraysWithSum.java`](Q005_BinarySubarraysWithSum.java)

### 6. Count number of nice subarrays  ·  Striver #234

Count subarrays containing exactly k odd numbers.

**Approach:** Map each number to 1 if odd else 0 — it becomes "binary subarrays with sum k": atMost(k) − atMost(k − 1).

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q006_CountNiceSubarrays.java`](Q006_CountNiceSubarrays.java)

### 7. Number of substring containing all three characters  ·  Striver #235

Count substrings of a string over {a, b, c} that contain at least one of each letter.

**Approach:** For every end index r, track the last positions of a, b and c. Every start ≤ min(last) gives a valid substring, so add min(last) + 1.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q007_SubstringsWithAllThree.java`](Q007_SubstringsWithAllThree.java)

### 8. Maximum point you can obtain from cards  ·  Striver #236

Take exactly k cards, each from the left end or the right end of a row; maximise the total points.

**Approach:** The taken cards are some i from the left and k − i from the right. Start with all k from the left and slide: remove one left card, add one right card, k times.

**Complexity:** Time O(k), Space O(1)  ·  **Code:** [`Q008_MaxPointsFromCards.java`](Q008_MaxPointsFromCards.java)

### 9. Longest Substring with At Most K Distinct Characters  ·  Striver #237

Return the length of the longest substring with at most k distinct characters.

**Approach:** Window with a frequency array and a distinct counter; shrink while distinct > k.

**Complexity:** Time O(n), Space O(charset)  ·  **Code:** [`Q009_LongestSubstringKDistinct.java`](Q009_LongestSubstringKDistinct.java)

### 10. Subarray with k different integers  ·  Striver #238

Count subarrays with exactly k distinct integers.

**Approach:** atMost(k) − atMost(k − 1), each a sliding window with a count map.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q010_SubarraysKDifferentIntegers.java`](Q010_SubarraysKDifferentIntegers.java)

### 11. Minimum Window Substring  ·  Striver #239 · Babbar #83

Return the smallest substring of s that contains every character of t (with multiplicity), or "".

**Approach:** need[c] counts what t requires; `missing` = total characters still needed. Expand r (decrementing need; if it was positive, missing--). When missing == 0, shrink l as far as possible, record the window, then release s[l] and continue.

**Complexity:** Time O(|s| + |t|), Space O(charset)  ·  **Code:** [`Q011_MinimumWindowSubstring.java`](Q011_MinimumWindowSubstring.java)

### 12. Minimum Window Subsequence  ·  Striver #240

Return the shortest substring of s1 that contains s2 as a subsequence (leftmost if there are ties), or "".

**Approach:** Scan forward matching s2 as a subsequence; when the whole of s2 is matched at end e, scan backwards from e to find the latest start that still contains s2 — that gives the shortest window ending at e. Continue scanning from start + 1.

**Complexity:** Time O(|s1| · |s2|), Space O(1)  ·  **Code:** [`Q012_MinimumWindowSubsequence.java`](Q012_MinimumWindowSubsequence.java)

---

[🏠 Home](../README.md)

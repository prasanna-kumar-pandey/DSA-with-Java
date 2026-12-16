# 18. Advanced String Algorithms

_Hashing, Rabin-Karp, Z-function, KMP and hard string problems._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Minimum number of bracket reversals needed to make an expression balanced | Striver #446 · Babbar #67 | [`Q001_MinBracketReversals.java`](Q001_MinBracketReversals.java) |
| 2 | Count and say | Striver #447 · Babbar #53 | [`Q002_CountAndSay.java`](Q002_CountAndSay.java) |
| 3 | Hashing In Strings | Theory | Striver #448 | [`Q003_StringHashing.java`](Q003_StringHashing.java) |
| 4 | Rabin Karp | Striver #449 · Babbar #64 | [`Q004_RabinKarp.java`](Q004_RabinKarp.java) |
| 5 | Z-Function | Striver #450 | [`Q005_ZFunction.java`](Q005_ZFunction.java) |
| 6 | KMP algo / LPS(pi) array | Striver #451 · Babbar #65 | [`Q006_KmpLps.java`](Q006_KmpLps.java) |
| 7 | Shortest Palindrome | Striver #452 · Babbar #81 | [`Q007_ShortestPalindrome.java`](Q007_ShortestPalindrome.java) |
| 8 | Longest happy prefix | Striver #453 | [`Q008_LongestHappyPrefix.java`](Q008_LongestHappyPrefix.java) |
| 9 | Count palindromic subsequence in given string | Striver #454 · Babbar #68 · Babbar #420 | [`Q009_CountPalindromicSubsequences.java`](Q009_CountPalindromicSubsequences.java) |

## 📘 Concepts

- Naive pattern search is O(n·m). The linear-time tools:
  - **Rolling hash / Rabin-Karp**: compare hashes of windows; slide the window in O(1). Verify on a hash match (collisions).
  - **Z-function**: z[i] = length of the longest common prefix of s and s[i..]. Search pattern in text with z on `pattern + "$" + text`.
  - **KMP / LPS (π) array**: lps[i] = length of the longest proper prefix of s[0..i] that is also a suffix. It lets the search never move backwards in the text.
- Many "palindrome at the start/end" and "border" problems reduce to one LPS array of a cleverly built string.

## 📝 Questions in detail

### 1. Minimum number of bracket reversals needed to make an expression balanced  ·  Striver #446 · Babbar #67

A string of '{' and '}' must be made balanced by reversing brackets. Return the minimum reversals, or -1 if impossible (odd length).

**Approach:** Cancel matched pairs with a counter; what remains is `close` unmatched '}' followed by `open` unmatched '{'. Each pair of the same kind needs one reversal, a mixed pair needs two: ceil(open/2) + ceil(close/2).

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q001_MinBracketReversals.java`](Q001_MinBracketReversals.java)

### 2. Count and say  ·  Striver #447 · Babbar #53

countAndSay(1) = "1"; each next term reads the previous term aloud ("21" → "one 2, one 1" → "1211"). Return the n-th term.

**Approach:** Simulate: group equal consecutive digits and append count + digit.

**Complexity:** Time O(total length of all terms), Space O(length)  ·  **Code:** [`Q002_CountAndSay.java`](Q002_CountAndSay.java)

### 3. Hashing In Strings | Theory  ·  Striver #448

Learn polynomial string hashing: compute prefix hashes so the hash of any substring can be obtained in O(1), and use it to compare substrings.

**Approach:** h[i+1] = h[i]·B + s[i] (mod M); hash(l, r) = h[r] − h[l]·B^(r−l) (mod M). Two equal substrings always have equal hashes; unequal ones collide with probability ≈ 1/M (use a large prime M, or two moduli).

**Complexity:** O(n) preprocessing, O(1) per substring hash  ·  **Code:** [`Q003_StringHashing.java`](Q003_StringHashing.java)

### 4. Rabin Karp  ·  Striver #449 · Babbar #64

Return all starting indexes where pattern occurs in text (Rabin-Karp).

**Approach:** Hash the pattern and the first window; slide: remove the leading character's contribution, multiply by the base, add the new character. On equal hashes confirm with a direct comparison.

**Complexity:** Average O(n + m), worst O(n·m) with many collisions  ·  **Code:** [`Q004_RabinKarp.java`](Q004_RabinKarp.java)

### 5. Z-Function  ·  Striver #450

Compute the Z-array of a string and use it to find all occurrences of a pattern in a text.

**Approach:** Maintain the window [l, r) of the rightmost prefix match found so far. Inside it, z[i] starts from min(r − i, z[i − l]); then extend by direct comparison. Every comparison moves r forward, so the total is linear. For search, positions in `pat + "$" + txt` with z == |pat| are matches.

**Complexity:** Time O(n + m), Space O(n + m)  ·  **Code:** [`Q005_ZFunction.java`](Q005_ZFunction.java)

### 6. KMP algo / LPS(pi) array  ·  Striver #451 · Babbar #65

Build the LPS (prefix function, π) array and use KMP to find all occurrences of a pattern in a text.

**Approach:** lps[i]: extend the previous border if the next characters match; otherwise fall back len = lps[len − 1] and retry. KMP search walks the text once, on a mismatch falling back in the pattern via lps instead of moving the text pointer back.

**Complexity:** Time O(n + m), Space O(m)  ·  **Code:** [`Q006_KmpLps.java`](Q006_KmpLps.java)

### 7. Shortest Palindrome  ·  Striver #452 · Babbar #81

Add characters only in front of s to make the shortest palindrome (Love Babbar: the minimum number of characters to add in front).

**Approach:** Find the longest palindromic prefix of s: it is the LPS value at the end of `s + "#" + reverse(s)`. Prepend the reverse of the remaining suffix.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q007_ShortestPalindrome.java`](Q007_ShortestPalindrome.java)

### 8. Longest happy prefix  ·  Striver #453

Return the longest proper prefix of s that is also a suffix ("happy prefix").

**Approach:** That is exactly lps[n − 1] of the KMP prefix function.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q008_LongestHappyPrefix.java`](Q008_LongestHappyPrefix.java)

### 9. Count palindromic subsequence in given string  ·  Striver #454 · Babbar #68 · Babbar #420

Count the palindromic subsequences of a string (subsequences at different index sets count separately), modulo 1e9+7.

**Approach:** Interval DP: if s[i] == s[j], dp[i][j] = dp[i+1][j] + dp[i][j−1] + 1 (the two overlapping halves plus every inner palindrome wrapped by the pair, plus the pair itself); otherwise dp[i][j] = dp[i+1][j] + dp[i][j−1] − dp[i+1][j−1] (inclusion–exclusion).

**Complexity:** Time O(n²), Space O(n²)  ·  **Code:** [`Q009_CountPalindromicSubsequences.java`](Q009_CountPalindromicSubsequences.java)

---

[🏠 Home](../README.md)

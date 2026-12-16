# 17. Tries

_Prefix trees for words and bits._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Implement TRIE | INSERT | SEARCH | STARTSWITH | Striver #439 · Babbar #373 | [`Q001_TrieImplementation.java`](Q001_TrieImplementation.java) |
| 2 | Find shortest unique prefix for every word in a given list | Babbar #374 | [`Q002_ShortestUniquePrefix.java`](Q002_ShortestUniquePrefix.java) |
| 3 | Implement Trie – 2 (Prefix Tree) | Striver #440 | [`Q003_TrieII.java`](Q003_TrieII.java) |
| 4 | Word Break Problem | (Trie solution) | Babbar #375 | [`Q004_WordBreakTrie.java`](Q004_WordBreakTrie.java) |
| 5 | Longest String with All Prefixes | Striver #441 | [`Q005_LongestWordAllPrefixes.java`](Q005_LongestWordAllPrefixes.java) |
| 6 | Implement a Phone Directory | Babbar #377 | [`Q006_PhoneDirectory.java`](Q006_PhoneDirectory.java) |
| 7 | Number of Distinct Substrings in a String | Striver #442 | [`Q007_DistinctSubstrings.java`](Q007_DistinctSubstrings.java) |
| 8 | Print unique rows in a given boolean matrix | Babbar #378 | [`Q008_UniqueRowsBooleanMatrix.java`](Q008_UniqueRowsBooleanMatrix.java) |
| 9 | Bit PreRequisites for TRIE Problems | Striver #443 | [`Q009_BitPrerequisitesTrie.java`](Q009_BitPrerequisitesTrie.java) |
| 10 | Maximum XOR of two numbers in an array | Striver #444 | [`Q010_MaximumXorTwoNumbers.java`](Q010_MaximumXorTwoNumbers.java) |
| 11 | Maximum XOR With an Element From Array | Striver #445 | [`Q011_MaximumXorWithElement.java`](Q011_MaximumXorWithElement.java) |

## 📘 Concepts

- A **trie** stores strings character by character: each node has up to 26 children and an end-of-word flag. Insert, search and prefix search all take O(length of the word), independent of how many words are stored.
- Extra counters in each node (how many words pass through, how many end here) answer "count words equal to / starting with" queries.
- A **binary trie** stores numbers bit by bit from the most significant bit (31 → 0). To maximise x XOR y, at each bit walk towards the opposite bit when it exists.

## 📝 Questions in detail

### 1. Implement TRIE | INSERT | SEARCH | STARTSWITH  ·  Striver #439 · Babbar #373

Implement a Trie with insert(word), search(word) and startsWith(prefix).

**Approach:** Each node has `Node[26] next` and `boolean end`. Insert creates missing nodes and marks the last; search walks the word and checks `end`; startsWith only needs the walk to succeed.

**Complexity:** O(L) per operation, O(total characters · 26) space  ·  **Code:** [`Q001_TrieImplementation.java`](Q001_TrieImplementation.java)

### 2. Find shortest unique prefix for every word in a given list  ·  Babbar #374

For every word find the shortest prefix that identifies it uniquely among the words (no word is a prefix of another).

**Approach:** Insert all words into a trie with a counter of how many words pass through each node. A word's answer ends at the first node on its path whose counter is 1.

**Complexity:** Time O(total length), Space O(total length · 26)  ·  **Code:** [`Q002_ShortestUniquePrefix.java`](Q002_ShortestUniquePrefix.java)

### 3. Implement Trie – 2 (Prefix Tree)  ·  Striver #440

Implement a Trie supporting insert(word), countWordsEqualTo(word), countWordsStartingWith(prefix) and erase(word) (duplicates allowed).

**Approach:** Each node keeps `pass` (words going through it) and `end` (words ending here). Insert increments both along the path; erase decrements them; counts are read at the last node of the walk.

**Complexity:** O(L) per operation  ·  **Code:** [`Q003_TrieII.java`](Q003_TrieII.java)

### 4. Word Break Problem | (Trie solution)  ·  Babbar #375

Can a string be segmented into dictionary words? Solve it with a trie.

**Approach:** Put the dictionary in a trie. dp[i] = can s[i..] be segmented. For each i walk the trie from s[i]; every word end met at position j with dp[j+1] true makes dp[i] true. The trie walk stops as soon as no word continues.

**Complexity:** Time O(n · maximum word length), Space O(dictionary + n)  ·  **Code:** [`Q004_WordBreakTrie.java`](Q004_WordBreakTrie.java)

### 5. Longest String with All Prefixes  ·  Striver #441

Find the longest string in the list such that every prefix of it is also in the list (ties → lexicographically smallest; "None" if no such string).

**Approach:** Insert all words into a trie. A word is valid if every node on its path has the end flag set. Check each word and keep the best.

**Complexity:** O(total characters)  ·  **Code:** [`Q005_LongestWordAllPrefixes.java`](Q005_LongestWordAllPrefixes.java)

### 6. Implement a Phone Directory  ·  Babbar #377

For each prefix of the query string, list the distinct contacts that start with it in sorted order (["0"] if none).

**Approach:** Insert the contacts into a trie whose nodes keep a sorted set of the contacts passing through them. Walk the query one character at a time; once a character is missing, every longer prefix also has no match.

**Complexity:** Time O(total length · log n), Space O(total length · n) worst  ·  **Code:** [`Q006_PhoneDirectory.java`](Q006_PhoneDirectory.java)

### 7. Number of Distinct Substrings in a String  ·  Striver #442

Count the distinct substrings of a string (including the empty string, as in the Striver/CodeStudio version).

**Approach:** Insert every suffix into a trie; every newly created node is a new distinct substring (a distinct path from the root). Answer = new nodes + 1 for the empty string.

**Complexity:** Time O(n²), Space O(n²)  ·  **Code:** [`Q007_DistinctSubstrings.java`](Q007_DistinctSubstrings.java)

### 8. Print unique rows in a given boolean matrix  ·  Babbar #378

Print the unique rows of a boolean matrix in the order of their first appearance.

**Approach:** Insert each row into a binary trie (one level per column); if the row's path ends at a node that was not a row end before, the row is new.

**Complexity:** Time O(R·C), Space O(R·C)  ·  **Code:** [`Q008_UniqueRowsBooleanMatrix.java`](Q008_UniqueRowsBooleanMatrix.java)

### 9. Bit PreRequisites for TRIE Problems  ·  Striver #443

Bit basics needed for binary-trie problems: read the i-th bit of a number, set it, and see why choosing the opposite bit from the top maximises XOR.

**Approach:** `(x >> i) & 1` reads bit i; `x | (1 << i)` sets it. XOR of two bits is 1 when they differ, and a 1 at a higher bit outweighs all lower bits together (2^i > 2^i − 1), so the greedy choice from bit 31 down is optimal.

**Complexity:** O(32) per number  ·  **Code:** [`Q009_BitPrerequisitesTrie.java`](Q009_BitPrerequisitesTrie.java)

### 10. Maximum XOR of two numbers in an array  ·  Striver #444

Return the maximum of nums[i] XOR nums[j] over all pairs.

**Approach:** Insert every number into a binary trie (bits 31 → 0). For each number walk the trie preferring the opposite bit; every time the opposite bit exists, that bit of the answer is 1.

**Complexity:** Time O(32 · n), Space O(32 · n)  ·  **Code:** [`Q010_MaximumXorTwoNumbers.java`](Q010_MaximumXorTwoNumbers.java)

### 11. Maximum XOR With an Element From Array  ·  Striver #445

For each query (x, m) return the maximum x XOR a over array elements a ≤ m, or -1 if no element is ≤ m.

**Approach:** Offline: sort the array and the queries by m. For each query insert all array elements ≤ m into the binary trie, then answer with the greedy opposite-bit walk.

**Complexity:** Time O((n + q) · 32 + sorting), Space O(32 · n)  ·  **Code:** [`Q011_MaximumXorWithElement.java`](Q011_MaximumXorWithElement.java)

---

[🏠 Home](../README.md)

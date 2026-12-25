![DSA with Java cover: a tree of 648 nodes](images/cover.png)

# ☕ DSA with Java — Striver A2Z + Love Babbar 450

Complete, **tested** Java solutions to **every question** of the two most popular DSA sheets:

| Sheet | Questions covered |
|-------|-------------------|
| **Striver's A2Z DSA Sheet** (classic list) | **454 / 454** |
| **Striver's A2Z — items added in the newest online version** (22 separate patterns + new questions) | **27 / 27** |
| **Love Babbar's 450 DSA Cracker Sheet** | **448 / 448** |

**648 Java programs, in one line.** There are no separate Striver and Babbar folders: every topic has a single folder where the questions follow one after another — a Striver question, then a Love Babbar question, then Striver again, and so on. Files are numbered (`Q001_…`, `Q002_…`) so you can go straight down the list. A question that is in both sheets appears only once and is tagged with both sheet numbers.

- 📋 [`STRIVER-A2Z-INDEX.md`](STRIVER-A2Z-INDEX.md): every Striver question in sheet order, linked to its Java file.
- 📋 [`LOVE-BABBAR-450-INDEX.md`](LOVE-BABBAR-450-INDEX.md): every Love Babbar question in sheet order, linked to its Java file.

## ✨ What every file contains

Each `.java` file is a single self-contained program:

1. **Header comment**: the problem, which sheet(s) it belongs to, the question in plain words, the approach and the time/space complexity.
2. **Solution code**: clean, commented Java (often more than one approach, e.g. brute force → better → optimal, or memoisation → tabulation → space-optimised).
3. **A `main` method with tests**: known examples plus, for many problems, hundreds of random inputs cross-checked against a brute-force solution. A wrong answer stops the program with an `AssertionError`.

```
  -> [2, 3, 1]   [OK]
  -> 3   [OK]
  200 random arrays match the O(n^2) brute force   [OK]
```

## ▶️ How to run

You only need **JDK 11 or newer**. No build tool, no dependencies.

```bash
git clone https://github.com/prasanna-kumar-pandey/DSA-with-Java.git
cd DSA-with-Java

# run any single program directly (Java 11+ "source-file mode")
java 03-Arrays-and-Matrix/Q034_KadaneMaxSubarray.java
```

Or open the folder in IntelliJ IDEA / VS Code and press ▶ on any file.

Run every program in a folder (Linux / macOS / Git Bash):

```bash
for f in $(find 16-Dynamic-Programming -name "*.java"); do java "$f" > /dev/null && echo "OK   $f" || echo "FAIL $f"; done
```

Windows PowerShell:

```powershell
Get-ChildItem -Recurse -Filter *.java 16-Dynamic-Programming | ForEach-Object { java $_.FullName > $null; if ($LASTEXITCODE -eq 0) { "OK   $($_.Name)" } else { "FAIL $($_.Name)" } }
```

✅ All 648 programs compile with `javac -Xlint:all` without a single warning and pass their own tests.

## 🗺️ Suggested study plan (about 6 months)

| Weeks | Folders |
|-------|---------|
| 1–2 | 01–02: Basics, maths, patterns, hashing, sorting |
| 3–5 | 03–04: Arrays & Matrix, Binary Search & Searching/Sorting |
| 6–7 | 05–06: Strings, Linked List |
| 8–9 | 07–08: Recursion & Backtracking, Bits & Maths |
| 10–11 | 09–12: Stack & Queue, Sliding Window, Heaps, Greedy |
| 12–14 | 13–14: Binary Trees, BST |
| 15–17 | 15: Graphs |
| 18–22 | 16: Dynamic Programming |
| 23–24 | 17–18: Tries, advanced string algorithms |

Tip: read the question in the header, try it yourself first, then compare with the solution and run the tests.

## 📝 Notes

- Striver A2Z: all **454** questions of the classic list, **plus** the 27 items that the newest online version (≈474 entries) adds: each of the 22 patterns listed separately, *Largest Subarray with Sum 0*, *Count primes in range L to R*, *Check if the Array is Sorted II*, *Painter's Partition* and *Search in a 2D matrix II*. They appear at the end of the Striver index. (Titles that the new sheet only renamed, e.g. *Minimum Cost to Connect Sticks* = *Connect n ropes*, point to the same file.)
- Love Babbar's "450" sheet really contains **448** questions (Array 36, Matrix 10, String 43, Searching & Sorting 36, Linked List 36, Binary Tree 35, BST 22, Greedy 35, Backtracking 19, Stack & Queue 38, Heap 18, Graph 44, Trie 6, DP 60, Bit Manipulation 10). All of them are solved.
- SPOJ / HackerEarth / Code Jam questions from Babbar's sheet are solved with the original problem logic plus sample tests.

## 👤 Author

**Prasanna Kumar Pandey**, PhD Scholar (Electrical Engineering, Artificial Neural Networks), NIT Kurukshetra · GitHub: [@prasanna-kumar-pandey](https://github.com/prasanna-kumar-pandey) · LinkedIn: [prasanna-kumar-pandey](https://www.linkedin.com/in/prasanna-kumar-pandey)

### More courses by me

| Repository | Topic |
|------------|-------|
| [Python-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/Python-Zero-to-Advanced) | Python, day-wise |
| [Machine-Learning-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/Machine-Learning-Zero-to-Advanced) | Machine Learning |
| [Java-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/Java-Zero-to-Advanced) | Java language |
| [CPP-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/CPP-Zero-to-Advanced) | C++ |
| [C-Programming-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/C-Programming-Zero-to-Advanced) | C |
| [SQL-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/SQL-Zero-to-Advanced) | SQL |
| [MATLAB-Zero-to-Advanced](https://github.com/prasanna-kumar-pandey/MATLAB-Zero-to-Advanced) | MATLAB |
| [AgentML-Studio](https://github.com/prasanna-kumar-pandey/AgentML-Studio) | Multi-agent AutoML and RAG app |

⭐ If this repo helps you, please give it a star!

## 📚 Contents (one line, topic by topic)

| # | Topic | Questions |
|---|-------|-----------|
| 01 | [Basics and Maths](01-Basics-and-Maths/README.md) | 30 |
| 02 | [Sorting Techniques](02-Sorting-Techniques/README.md) | 7 |
| 03 | [Arrays and Matrix](03-Arrays-and-Matrix/README.md) | 56 |
| 04 | [Binary Search, Searching and Sorting](04-Binary-Search-Searching-and-Sorting/README.md) | 50 |
| 05 | [Strings](05-Strings/README.md) | 38 |
| 06 | [Linked List](06-Linked-List/README.md) | 47 |
| 07 | [Recursion and Backtracking](07-Recursion-and-Backtracking/README.md) | 35 |
| 08 | [Bit Manipulation and Maths](08-Bit-Manipulation-and-Maths/README.md) | 20 |
| 09 | [Stack and Queue](09-Stack-and-Queue/README.md) | 50 |
| 10 | [Sliding Window and Two Pointers](10-Sliding-Window-and-Two-Pointers/README.md) | 12 |
| 11 | [Heaps](11-Heaps/README.md) | 23 |
| 12 | [Greedy Algorithms](12-Greedy-Algorithms/README.md) | 37 |
| 13 | [Binary Trees](13-Binary-Trees/README.md) | 49 |
| 14 | [Binary Search Trees](14-Binary-Search-Trees/README.md) | 26 |
| 15 | [Graphs](15-Graphs/README.md) | 62 |
| 16 | [Dynamic Programming](16-Dynamic-Programming/README.md) | 86 |
| 17 | [Tries](17-Tries/README.md) | 11 |
| 18 | [Advanced String Algorithms](18-Advanced-String-Algorithms/README.md) | 9 |

---

Made with ❤️ by **Prasanna Kumar Pandey** · [github.com/prasanna-kumar-pandey](https://github.com/prasanna-kumar-pandey)

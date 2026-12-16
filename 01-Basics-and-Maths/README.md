# 01. Basics and Maths

_Language basics, patterns, basic maths, basic recursion and hashing._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | User Input / Output | Striver #1 | [`Q001_UserInputOutput.java`](Q001_UserInputOutput.java) |
| 2 | Data Types | Striver #2 | [`Q002_DataTypes.java`](Q002_DataTypes.java) |
| 3 | If Else statements | Striver #3 | [`Q003_IfElseStatements.java`](Q003_IfElseStatements.java) |
| 4 | Switch Statement | Striver #4 | [`Q004_SwitchStatement.java`](Q004_SwitchStatement.java) |
| 5 | What are arrays, strings? | Striver #5 | [`Q005_ArraysAndStrings.java`](Q005_ArraysAndStrings.java) |
| 6 | For loops | Striver #6 | [`Q006_ForLoops.java`](Q006_ForLoops.java) |
| 7 | While loops | Striver #7 | [`Q007_WhileLoops.java`](Q007_WhileLoops.java) |
| 8 | Functions (Pass by Reference and Value) | Striver #8 | [`Q008_FunctionsPassByValue.java`](Q008_FunctionsPassByValue.java) |
| 9 | Time Complexity [Learn Basics, and then analyse in next Steps] | Striver #9 | [`Q009_TimeComplexity.java`](Q009_TimeComplexity.java) |
| 10 | Patterns | Striver #10 · Striver #460 · Striver #461 · Striver #462 · Striver #463 · Striver #464 · Striver #465 · Striver #466 · Striver #467 · Striver #468 · Striver #469 · Striver #470 · Striver #471 · Striver #472 · Striver #473 · Striver #474 · Striver #475 · Striver #476 · Striver #477 · Striver #478 · Striver #479 · Striver #480 · Striver #481 | [`Q010_Patterns.java`](Q010_Patterns.java) |
| 11 | Java Collections or C++ STL | Striver #11 | [`Q011_JavaCollections.java`](Q011_JavaCollections.java) |
| 12 | Count Digits | Striver #12 | [`Q012_CountDigits.java`](Q012_CountDigits.java) |
| 13 | Reverse a Number | Striver #13 | [`Q013_ReverseNumber.java`](Q013_ReverseNumber.java) |
| 14 | Check Palindrome | Striver #14 | [`Q014_PalindromeNumber.java`](Q014_PalindromeNumber.java) |
| 15 | GCD Or HCF | Striver #15 | [`Q015_GcdHcf.java`](Q015_GcdHcf.java) |
| 16 | Armstrong Numbers | Striver #16 | [`Q016_ArmstrongNumber.java`](Q016_ArmstrongNumber.java) |
| 17 | Print all Divisors | Striver #17 | [`Q017_PrintAllDivisors.java`](Q017_PrintAllDivisors.java) |
| 18 | Check for Prime | Striver #18 | [`Q018_CheckPrime.java`](Q018_CheckPrime.java) |
| 19 | Understand recursion by print something N times | Striver #19 | [`Q019_RecursionBasics.java`](Q019_RecursionBasics.java) |
| 20 | Print name N times using recursion | Striver #20 | [`Q020_PrintNameNTimes.java`](Q020_PrintNameNTimes.java) |
| 21 | Print 1 to N using recursion | Striver #21 | [`Q021_PrintOneToN.java`](Q021_PrintOneToN.java) |
| 22 | Print N to 1 using recursion | Striver #22 | [`Q022_PrintNToOne.java`](Q022_PrintNToOne.java) |
| 23 | Sum of first N numbers | Striver #23 | [`Q023_SumOfFirstN.java`](Q023_SumOfFirstN.java) |
| 24 | Factorial of N numbers | Striver #24 | [`Q024_FactorialRecursion.java`](Q024_FactorialRecursion.java) |
| 25 | Reverse an array | Striver #25 · Babbar #1 | [`Q025_ReverseArrayRecursion.java`](Q025_ReverseArrayRecursion.java) |
| 26 | Check if a string is palindrome or not | Striver #26 · Babbar #48 | [`Q026_ValidPalindromeRecursion.java`](Q026_ValidPalindromeRecursion.java) |
| 27 | Fibonacci Number | Striver #27 | [`Q027_FibonacciNumber.java`](Q027_FibonacciNumber.java) |
| 28 | Hashing Theory | Striver #28 | [`Q028_HashingTheory.java`](Q028_HashingTheory.java) |
| 29 | Counting frequencies of array elements | Striver #29 | [`Q029_CountFrequencies.java`](Q029_CountFrequencies.java) |
| 30 | Find the highest/lowest frequency element | Striver #30 | [`Q030_HighestLowestFrequency.java`](Q030_HighestLowestFrequency.java) |

## 📘 Concepts

Every problem in this repo is one Java file you can run directly with `java FileName.java` (Java 11+; Java 21 recommended). Each file contains the question in simple words, the approach, the time and space complexity, the solution and test cases that check the answers.

How to read complexities: **O(1)** constant, **O(log n)** halves each step, **O(n)** one pass, **O(n log n)** sorting, **O(n²)** nested loops. For n = 10⁵, O(n²) = 10¹⁰ operations is too slow (about 10⁸ simple operations run per second), so interviews expect O(n log n) or better.

**Build-up Logical Thinking (Patterns)**

Pattern problems train nested loops: the **outer loop counts rows**, the **inner loops print what one row needs** (spaces, then stars/numbers). For each pattern write down, for row i, how many spaces and how many symbols it has — then the code writes itself.

**Know Basic Maths**

Digit problems use two operations: `n % 10` gives the last digit and `n / 10` removes it. A number n has ⌊log₁₀ n⌋ + 1 digits, so digit loops are O(log n). Divisors come in pairs (i, n/i), so checking up to √n is enough.

**Learn Basic Recursion**

A recursive function calls itself on a smaller input. It needs a **base case** (stop) and a **recursive step** that moves towards it. Each call takes stack space; Java's default stack overflows around 10⁴–10⁵ deep calls (`StackOverflowError`). Draw the **recursion tree** to understand the flow: calls go down, results come back up.

**Learn Basic Hashing**

**Hashing** = pre-storing counts or positions so that each query is O(1) instead of scanning the array again. Use an **array** as a hash when values are small integers or characters (`int[26]` for lower-case letters, `int[256]` for ASCII), and a **HashMap** for large or negative values. HashMap is O(1) on average; the worst case with many collisions is slower (Java converts long bucket chains to trees, so O(log n)).

## 📝 Questions in detail

### 1. User Input / Output  ·  Striver #1

Read input from the user and print output. Learn `Scanner` for simple programs and `BufferedReader` + `StringTokenizer` for fast input in coding contests.

**Approach:** `Scanner` is easy but slow for 10⁵+ numbers. `BufferedReader` reads whole lines; `StringTokenizer` splits them. For output, `StringBuilder` + one `System.out.print` is much faster than printing in a loop. Here the input comes from a string so the program runs without typing.

**Complexity:** O(total characters) time  ·  **Code:** [`Q001_UserInputOutput.java`](Q001_UserInputOutput.java)

### 2. Data Types  ·  Striver #2

Know Java's primitive types, their sizes and ranges, and the overflow traps that cause wrong answers in DSA problems.

**Approach:** `int` is 32-bit (about ±2.1×10⁹); `long` is 64-bit (about ±9.2×10¹⁸). The product of two ints overflows silently, so cast one operand to `long` first. Use `Integer.MAX_VALUE` as infinity in min-problems. `char` is a 16-bit unsigned number, so `'a' + 1` is 98. Compare `Integer` objects with `.equals`, never `==` (only -128..127 are cached).

**Complexity:** O(1)  ·  **Code:** [`Q002_DataTypes.java`](Q002_DataTypes.java)

### 3. If Else statements  ·  Striver #3

Use if / else if / else to classify a student's marks into grades and to check a leap year.

**Approach:** Check conditions from the most specific to the least; the first true branch runs. A leap year is divisible by 400, or divisible by 4 but not by 100.

**Complexity:** O(1)  ·  **Code:** [`Q003_IfElseStatements.java`](Q003_IfElseStatements.java)

### 4. Switch Statement  ·  Striver #4

Given a day number 1–7, print the day name; given an operator character, compute the result. Use the classic `switch` and the modern arrow `switch` expression.

**Approach:** Classic switch needs `break` to stop fall-through. Java 14+ switch expressions (`case 1 -> ...`) return a value and never fall through.

**Complexity:** O(1)  ·  **Code:** [`Q004_SwitchStatement.java`](Q004_SwitchStatement.java)

### 5. What are arrays, strings?  ·  Striver #5

Understand arrays (fixed-size, same type, index from 0) and strings (immutable sequences of characters) and their most used operations.

**Approach:** Array access is O(1) by index. `String` is immutable: every `+` makes a new string, so build long strings with `StringBuilder` (O(n) total instead of O(n²)). `s.charAt(i)`, `s.length()`, `s.substring(i, j)` (j excluded), `s.toCharArray()`, `String.valueOf(chars)`.

**Complexity:** Access O(1); building a string of n characters with StringBuilder O(n)  ·  **Code:** [`Q005_ArraysAndStrings.java`](Q005_ArraysAndStrings.java)

### 6. For loops  ·  Striver #6

Use for loops to print a multiplication table and to sum the even numbers from 1 to n.

**Approach:** A `for` loop has init; condition; update. Use it when the number of iterations is known. The enhanced for (`for (int x : arr)`) walks over every element.

**Complexity:** O(n)  ·  **Code:** [`Q006_ForLoops.java`](Q006_ForLoops.java)

### 7. While loops  ·  Striver #7

Use while and do-while loops: count how many times a number can be halved until it becomes 1, and find the first power of 2 greater than a given number.

**Approach:** `while` checks the condition first (may run zero times); `do-while` runs at least once. Use them when the number of iterations is not known in advance.

**Complexity:** O(log n)  ·  **Code:** [`Q007_WhileLoops.java`](Q007_WhileLoops.java)

### 8. Functions (Pass by Reference and Value)  ·  Striver #8

Understand how Java passes arguments to methods: is it pass by value or pass by reference?

**Approach:** Java is **always pass by value**. For primitives the value is copied, so changes inside the method are lost. For objects the *reference* is copied, so the method can change the object's contents (an array element, a list), but reassigning the parameter does not affect the caller.

**Complexity:** O(1)  ·  **Code:** [`Q008_FunctionsPassByValue.java`](Q008_FunctionsPassByValue.java)

### 9. Time Complexity [Learn Basics, and then analyse in next Steps]  ·  Striver #9

Learn to estimate time complexity by counting how often the innermost statement runs, and compare O(n), O(n²), O(log n) and O(√n) loops by counting operations.

**Approach:** Drop constants and lower-order terms: 3n² + 5n + 2 → O(n²). Loops that halve or double run log n times. Nested independent loops multiply. Space complexity counts extra memory (arrays, recursion stack). Here we count the actual iterations to see the growth.

**Complexity:** As printed for each loop  ·  **Code:** [`Q009_TimeComplexity.java`](Q009_TimeComplexity.java)

### 10. Patterns  ·  Striver #10 · Striver #460 · Striver #461 · Striver #462 · Striver #463 · Striver #464 · Striver #465 · Striver #466 · Striver #467 · Striver #468 · Striver #469 · Striver #470 · Striver #471 · Striver #472 · Striver #473 · Striver #474 · Striver #475 · Striver #476 · Striver #477 · Striver #478 · Striver #479 · Striver #480 · Striver #481

Print the 22 classic star and number patterns for a given n (square, right triangles, pyramids, diamonds, number and letter triangles, hollow square, symmetric butterfly, concentric number square).

**Approach:** Each pattern is a function returning the lines as a string so it can be printed and tested. For row i (0-based) derive the count of spaces and symbols, e.g. pyramid row i has n-i-1 spaces and 2i+1 stars.

**Complexity:** O(n²) for each pattern  ·  **Code:** [`Q010_Patterns.java`](Q010_Patterns.java)

### 11. Java Collections or C++ STL  ·  Striver #11

Learn the Java Collections Framework — the Java equivalent of C++ STL — that every DSA solution uses: ArrayList, LinkedList, ArrayDeque (stack/queue), PriorityQueue (heap), HashMap/HashSet, TreeMap/TreeSet, and the Arrays/Collections helpers.

**Approach:** | Need | Class | Key operations (cost) |
|------|-------|----------------------|
| dynamic array | `ArrayList` | get/set O(1), add at end O(1) amortised |
| stack / queue / deque | `ArrayDeque` | push/pop/offer/poll O(1) |
| min-heap (max with reverse order) | `PriorityQueue` | offer/poll O(log n), peek O(1) |
| unordered map / set | `HashMap`, `HashSet` | O(1) average |
| sorted map / set | `TreeMap`, `TreeSet` | O(log n), floor/ceiling/first/last |
| insertion-ordered map | `LinkedHashMap` | O(1), keeps order (LRU cache) |
Avoid the old `Stack` and `Vector` classes; use `ArrayDeque`.

**Complexity:** As in the table  ·  **Code:** [`Q011_JavaCollections.java`](Q011_JavaCollections.java)

### 12. Count Digits  ·  Striver #12

Given a positive integer n, return how many digits it has. (A variant also asked: count the digits that evenly divide n.)

**Approach:** Repeatedly remove the last digit with n /= 10 and count the steps. Alternatively use ⌊log10(n)⌋ + 1. For the variant, check each digit d ≠ 0 with n % d == 0.

**Complexity:** Time O(log₁₀ n), Space O(1)  ·  **Code:** [`Q012_CountDigits.java`](Q012_CountDigits.java)

### 13. Reverse a Number  ·  Striver #13

Reverse the digits of a 32-bit signed integer. If the reversed value overflows the int range, return 0.

**Approach:** Build the answer digit by digit: rev = rev * 10 + n % 10. Before multiplying, check that rev will not exceed Integer.MAX_VALUE / 10 (or go below MIN_VALUE / 10). Java's % keeps the sign, so negatives work automatically.

**Complexity:** Time O(log n), Space O(1)  ·  **Code:** [`Q013_ReverseNumber.java`](Q013_ReverseNumber.java)

### 14. Check Palindrome  ·  Striver #14

Return true if an integer reads the same forwards and backwards (negative numbers are not palindromes).

**Approach:** Reverse only the second half of the number: keep moving digits from x to rev until rev ≥ x. Then x == rev (even length) or x == rev / 10 (odd length). No overflow is possible.

**Complexity:** Time O(log n), Space O(1)  ·  **Code:** [`Q014_PalindromeNumber.java`](Q014_PalindromeNumber.java)

### 15. GCD Or HCF  ·  Striver #15

Find the greatest common divisor (HCF) of two numbers, and from it their LCM.

**Approach:** Euclid's algorithm: gcd(a, b) = gcd(b, a % b) and gcd(a, 0) = a. Each step at least halves the larger number every two steps. LCM = a / gcd × b (divide first to avoid overflow).

**Complexity:** Time O(log min(a, b)), Space O(1)  ·  **Code:** [`Q015_GcdHcf.java`](Q015_GcdHcf.java)

### 16. Armstrong Numbers  ·  Striver #16

A k-digit number is an Armstrong number if the sum of its digits each raised to the power k equals the number (e.g. 153 = 1³ + 5³ + 3³). Check a number, and list all Armstrong numbers below 10000.

**Approach:** Count the digits k, then sum digit^k over all digits and compare.

**Complexity:** Time O(log n) per number, Space O(1)  ·  **Code:** [`Q016_ArmstrongNumber.java`](Q016_ArmstrongNumber.java)

### 17. Print all Divisors  ·  Striver #17

Return all divisors of n in increasing order.

**Approach:** Divisors come in pairs (i, n / i) with i ≤ √n. Loop i from 1 while i·i ≤ n, add i and n / i (once if they are equal), then sort.

**Complexity:** Time O(√n + d log d) where d is the number of divisors, Space O(d)  ·  **Code:** [`Q017_PrintAllDivisors.java`](Q017_PrintAllDivisors.java)

### 18. Check for Prime  ·  Striver #18

Check whether n is a prime number (exactly two divisors: 1 and itself).

**Approach:** n < 2 is not prime. Otherwise try divisors from 2 up to √n; if none divides n, it is prime. Skipping even numbers halves the work.

**Complexity:** Time O(√n), Space O(1)  ·  **Code:** [`Q018_CheckPrime.java`](Q018_CheckPrime.java)

### 19. Understand recursion by print something N times  ·  Striver #19

Understand recursion by printing something n times, and see what happens without a base case.

**Approach:** `print(count, n)` prints and calls `print(count + 1, n)`; it stops when count > n (base case). Without a base case, calls never end until the stack overflows — which we catch here to demonstrate.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q019_RecursionBasics.java`](Q019_RecursionBasics.java)

### 20. Print name N times using recursion  ·  Striver #20

Print a name n times using recursion (no loops).

**Approach:** f(i, n): if i > n stop; print the name; call f(i + 1, n).

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q020_PrintNameNTimes.java`](Q020_PrintNameNTimes.java)

### 21. Print 1 to N using recursion  ·  Striver #21

Print the numbers 1 to n using recursion — once by going forward, and once by **backtracking** (printing after the recursive call).

**Approach:** Forward: print i, then recurse with i + 1. Backtracking: recurse with n - 1 first, then print n — the prints happen while the calls return, so they come out in increasing order.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q021_PrintOneToN.java`](Q021_PrintOneToN.java)

### 22. Print N to 1 using recursion  ·  Striver #22

Print the numbers from n down to 1 using recursion, both directly and by backtracking.

**Approach:** Direct: print n then recurse with n - 1. Backtracking: f(i, n) recurses with i + 1 first and prints i afterwards, so the largest is printed first.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q022_PrintNToOne.java`](Q022_PrintNToOne.java)

### 23. Sum of first N numbers  ·  Striver #23

Find the sum 1 + 2 + … + n using recursion — in the parameterised way and the functional way.

**Approach:** Parameterised: carry the running sum as an argument, sum(i, acc) → sum(i - 1, acc + i). Functional: return n + sum(n - 1), with sum(0) = 0. Check against the formula n(n + 1)/2.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q023_SumOfFirstN.java`](Q023_SumOfFirstN.java)

### 24. Factorial of N numbers  ·  Striver #24

Compute n! recursively, and list all factorials that are ≤ a given limit.

**Approach:** n! = n × (n - 1)!, with 0! = 1. Use `long`: 20! is the largest factorial that fits; 21! overflows.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q024_FactorialRecursion.java`](Q024_FactorialRecursion.java)

### 25. Reverse an array  ·  Striver #25 · Babbar #1

Reverse an array in place using recursion.

**Approach:** Two-pointer recursion: swap a[l] and a[r], then recurse on (l + 1, r - 1) until l ≥ r. A single-pointer version swaps a[i] with a[n - 1 - i] until i ≥ n / 2.

**Complexity:** Time O(n), Space O(n) stack  ·  **Code:** [`Q025_ReverseArrayRecursion.java`](Q025_ReverseArrayRecursion.java)

### 26. Check if a string is palindrome or not  ·  Striver #26 · Babbar #48

Check whether a string is a palindrome using recursion, ignoring case and every character that is not a letter or digit ("A man, a plan, a canal: Panama" is a palindrome).

**Approach:** Clean the string once (keep letters/digits, lower-case), then recursively compare s[i] with s[n - 1 - i] until the middle.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q026_ValidPalindromeRecursion.java`](Q026_ValidPalindromeRecursion.java)

### 27. Fibonacci Number  ·  Striver #27

Return the n-th Fibonacci number, F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2).

**Approach:** Plain recursion makes two calls per level → O(2ⁿ) (the same values are recomputed again and again). Memoising gives O(n); iterating with two variables gives O(n) time and O(1) space.

**Complexity:** Recursive O(2ⁿ); memo / iterative O(n) time, iterative O(1) space  ·  **Code:** [`Q027_FibonacciNumber.java`](Q027_FibonacciNumber.java)

### 28. Hashing Theory  ·  Striver #28

Given an array and many queries "how many times does x appear?", answer each query fast. Also count characters of a string.

**Approach:** Brute force scans the array for every query: O(n·q). Pre-compute once: for small values use an int array `hash[value]++`; for big values use `HashMap`. Then each query is O(1). Division-method hashing (`key % size`) and collisions (chaining) are what HashMap does inside.

**Complexity:** Pre-computation O(n), each query O(1) average  ·  **Code:** [`Q028_HashingTheory.java`](Q028_HashingTheory.java)

### 29. Counting frequencies of array elements  ·  Striver #29

Count how many times every element occurs in an array and print each distinct element with its frequency in the order of first appearance.

**Approach:** Brute force uses a visited array and a nested loop: O(n²). With a `LinkedHashMap` (keeps insertion order) one pass is enough.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q029_CountFrequencies.java`](Q029_CountFrequencies.java)

### 30. Find the highest/lowest frequency element  ·  Striver #30

Find the element with the highest frequency and the element with the lowest frequency in an array (on ties, return the smaller element).

**Approach:** Build a frequency map in one pass, then scan the map once keeping the best candidates.

**Complexity:** Time O(n), Space O(n)  ·  **Code:** [`Q030_HighestLowestFrequency.java`](Q030_HighestLowestFrequency.java)

---

[🏠 Home](../README.md)

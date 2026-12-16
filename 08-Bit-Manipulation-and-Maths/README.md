# 08. Bit Manipulation and Maths

_Bit tricks, primes, divisors and number theory basics._

Questions are in one line: a Striver question, then a Love Babbar question, and so on. A question that is in both sheets appears once.

| # | Question | Sheets | Java file |
|---|----------|--------|-----------|
| 1 | Introduction to Bit Manipulation [Theory] | Striver #179 | [`Q001_BitManipulationIntro.java`](Q001_BitManipulationIntro.java) |
| 2 | Copy set bits in a range | Babbar #445 | [`Q002_CopySetBitsRange.java`](Q002_CopySetBitsRange.java) |
| 3 | Check if the i-th bit is set or not | Striver #180 | [`Q003_CheckIthBit.java`](Q003_CheckIthBit.java) |
| 4 | Calculate square of a number without using *, / and pow() | Babbar #447 | [`Q004_SquareWithoutMultiply.java`](Q004_SquareWithoutMultiply.java) |
| 5 | Check if a number is odd or not | Striver #181 | [`Q005_CheckOdd.java`](Q005_CheckOdd.java) |
| 6 | Check if a number is power of 2 or not | Striver #182 · Babbar #443 · Babbar #444 | [`Q006_PowerOfTwo.java`](Q006_PowerOfTwo.java) |
| 7 | Count the number of set bits | Striver #183 · Babbar #439 · Babbar #442 | [`Q007_CountSetBits.java`](Q007_CountSetBits.java) |
| 8 | Set/Unset the rightmost unset bit | Striver #184 | [`Q008_RightmostUnsetBit.java`](Q008_RightmostUnsetBit.java) |
| 9 | Swap two numbers | Striver #185 | [`Q009_SwapWithXor.java`](Q009_SwapWithXor.java) |
| 10 | Divide two integers without using multiplication, division and mod operator | Striver #186 · Babbar #446 | [`Q010_DivideTwoIntegers.java`](Q010_DivideTwoIntegers.java) |
| 11 | Count number of bits to be flipped to convert A to B | Striver #187 · Babbar #441 | [`Q011_MinBitFlips.java`](Q011_MinBitFlips.java) |
| 12 | Find the number that appears odd number of times | Striver #188 | [`Q012_OddOccurringNumber.java`](Q012_OddOccurringNumber.java) |
| 13 | Power Set | Striver #189 · Babbar #448 | [`Q013_PowerSetBitmask.java`](Q013_PowerSetBitmask.java) |
| 14 | Fnd xor of numbers from L to R | Striver #190 | [`Q014_XorLToR.java`](Q014_XorLToR.java) |
| 15 | Find the two numbers appearing odd number of times | Striver #191 · Babbar #440 | [`Q015_TwoOddOccurring.java`](Q015_TwoOddOccurring.java) |
| 16 | Print Prime Factors of a Number | Striver #192 | [`Q016_PrimeFactors.java`](Q016_PrimeFactors.java) |
| 17 | All Divisors of a Number | Striver #193 | [`Q017_AllDivisors.java`](Q017_AllDivisors.java) |
| 18 | Sieve of Eratosthenes | Striver #194 | [`Q018_SieveOfEratosthenes.java`](Q018_SieveOfEratosthenes.java) |
| 19 | Find Prime Factorisation of a Number using Sieve | Striver #195 | [`Q019_PrimeFactorisationSieve.java`](Q019_PrimeFactorisationSieve.java) |
| 20 | Count primes in range L to R | Striver #456 | [`Q020_CountPrimesInRange.java`](Q020_CountPrimesInRange.java) |

## 📘 Concepts

| Operation | Code |
|-----------|------|
| check bit i | `(n >> i) & 1` or `(n & (1 << i)) != 0` |
| set bit i | `n \| (1 << i)` |
| clear bit i | `n & ~(1 << i)` |
| toggle bit i | `n ^ (1 << i)` |
| remove the lowest set bit | `n & (n - 1)` |
| isolate the lowest set bit | `n & -n` |
| power of two | `n > 0 && (n & (n - 1)) == 0` |
XOR facts: `a ^ a = 0`, `a ^ 0 = a`, XOR is commutative and associative — so pairs cancel. Java ints are 32-bit two's complement: `-x = ~x + 1`. `>>` keeps the sign, `>>>` fills with zeros. Built-ins: `Integer.bitCount`, `Integer.toBinaryString`, `Integer.numberOfTrailingZeros`, `Integer.highestOneBit`.

## 📝 Questions in detail

### 1. Introduction to Bit Manipulation [Theory]  ·  Striver #179

Learn binary conversion, the bitwise operators (&, |, ^, ~, <<, >>, >>>) and two's complement representation of negative numbers.

**Approach:** Decimal → binary: repeatedly take n % 2 and divide by 2 (read the remainders backwards). Binary → decimal: Σ bit·2^i. Negative numbers: invert all bits and add 1 (two's complement), so -1 is all 1s.

**Complexity:** O(log n) per conversion  ·  **Code:** [`Q001_BitManipulationIntro.java`](Q001_BitManipulationIntro.java)

### 2. Copy set bits in a range  ·  Babbar #445

Copy the set bits of y in the bit range [l, r] (1-based, from the least significant bit) into x.

**Approach:** Build a mask with ones exactly in positions l..r: ((1 << (r − l + 1)) − 1) << (l − 1). Then x | (y & mask).

**Complexity:** O(1)  ·  **Code:** [`Q002_CopySetBitsRange.java`](Q002_CopySetBitsRange.java)

### 3. Check if the i-th bit is set or not  ·  Striver #180

Check whether the i-th bit (0-based from the right) of n is set; also set, clear and toggle it.

**Approach:** Shift a 1 to position i and use &, |, & ~ and ^.

**Complexity:** O(1)  ·  **Code:** [`Q003_CheckIthBit.java`](Q003_CheckIthBit.java)

### 4. Calculate square of a number without using *, / and pow()  ·  Babbar #447

Compute n² without using *, / or pow().

**Approach:** With m = n >> 1: if n is even, n² = 4·m² = (square(m) << 2); if n is odd, n² = 4·m² + 4·m + 1 = (square(m) << 2) + (m << 2) + 1. Recursion on m halves n each time.

**Complexity:** Time O(log n), Space O(log n)  ·  **Code:** [`Q004_SquareWithoutMultiply.java`](Q004_SquareWithoutMultiply.java)

### 5. Check if a number is odd or not  ·  Striver #181

Check whether a number is odd using bits.

**Approach:** The last bit of an odd number is 1: (n & 1) == 1. Works for negatives too, unlike n % 2 == 1 (which is -1 for negative odd numbers in Java).

**Complexity:** O(1)  ·  **Code:** [`Q005_CheckOdd.java`](Q005_CheckOdd.java)

### 6. Check if a number is power of 2 or not  ·  Striver #182 · Babbar #443 · Babbar #444

Check whether n is a power of two; and (Love Babbar) if n has exactly one set bit, return that bit's 1-based position, else -1.

**Approach:** A power of two has exactly one set bit, so n & (n - 1) removes it and gives 0. Position: count trailing zeros + 1.

**Complexity:** O(1)  ·  **Code:** [`Q006_PowerOfTwo.java`](Q006_PowerOfTwo.java)

### 7. Count the number of set bits  ·  Striver #183 · Babbar #439 · Babbar #442

Count the set bits of n; and (Love Babbar) count the total set bits in all numbers from 1 to n.

**Approach:** Brian Kernighan: n &= n - 1 removes one set bit per step. For 1..n: let x be the highest power of two ≤ n (2^k). Numbers 0..2^k - 1 contain k·2^(k-1) set bits; the numbers 2^k..n add (n - 2^k + 1) leading ones, plus the bits of 0..n - 2^k recursively.

**Complexity:** Per number O(set bits); 1..n: O(log n)  ·  **Code:** [`Q007_CountSetBits.java`](Q007_CountSetBits.java)

### 8. Set/Unset the rightmost unset bit  ·  Striver #184

Set the rightmost unset (0) bit of n; also unset the rightmost set bit.

**Approach:** n | (n + 1) sets the lowest 0 bit (adding 1 turns it to 1 and clears the 1s below it, which the OR restores). n & (n - 1) clears the lowest 1 bit.

**Complexity:** O(1)  ·  **Code:** [`Q008_RightmostUnsetBit.java`](Q008_RightmostUnsetBit.java)

### 9. Swap two numbers  ·  Striver #185

Swap two numbers without a temporary variable.

**Approach:** a = a ^ b; b = a ^ b (gives the original a); a = a ^ b (gives the original b). (Do not use it when a and b are the same memory location.)

**Complexity:** O(1)  ·  **Code:** [`Q009_SwapWithXor.java`](Q009_SwapWithXor.java)

### 10. Divide two integers without using multiplication, division and mod operator  ·  Striver #186 · Babbar #446

Divide two 32-bit integers without using *, / or %, truncating towards zero; clamp the overflow case (-2³¹ / -1) to 2³¹ - 1.

**Approach:** Work with positive longs. Repeatedly subtract the largest divisor·2^k (found by shifting) that fits into the dividend, adding 2^k to the quotient. Apply the sign at the end.

**Complexity:** Time O(log² n) (O(32²)), Space O(1)  ·  **Code:** [`Q010_DivideTwoIntegers.java`](Q010_DivideTwoIntegers.java)

### 11. Count number of bits to be flipped to convert A to B  ·  Striver #187 · Babbar #441

Count the bits that must be flipped to convert a into b.

**Approach:** Bits that differ are exactly the set bits of a ^ b; count them.

**Complexity:** O(number of bits)  ·  **Code:** [`Q011_MinBitFlips.java`](Q011_MinBitFlips.java)

### 12. Find the number that appears odd number of times  ·  Striver #188

Every number occurs an even number of times except one that occurs an odd number of times. Find it.

**Approach:** XOR of all elements: even occurrences cancel to 0.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q012_OddOccurringNumber.java`](Q012_OddOccurringNumber.java)

### 13. Power Set  ·  Striver #189 · Babbar #448

Generate the power set of a string or array using bit masks.

**Approach:** Every number mask from 0 to 2ⁿ - 1 describes one subset: element i is included if bit i of mask is set.

**Complexity:** Time O(2ⁿ · n), Space O(n) per subset  ·  **Code:** [`Q013_PowerSetBitmask.java`](Q013_PowerSetBitmask.java)

### 14. Fnd xor of numbers from L to R  ·  Striver #190

Compute L ^ (L+1) ^ … ^ R.

**Approach:** XOR from 1 to n follows a cycle of 4: n % 4 == 0 → n, 1 → 1, 2 → n + 1, 3 → 0. Then XOR(L..R) = f(R) ^ f(L - 1).

**Complexity:** O(1)  ·  **Code:** [`Q014_XorLToR.java`](Q014_XorLToR.java)

### 15. Find the two numbers appearing odd number of times  ·  Striver #191 · Babbar #440

Two numbers occur an odd number of times (or once) and all others an even number of times (or twice). Find the two numbers (larger first).

**Approach:** XOR everything to get x = a ^ b (non-zero). Its lowest set bit separates a from b; XOR the elements with that bit set into one bucket and the rest into another — each bucket yields one number.

**Complexity:** Time O(n), Space O(1)  ·  **Code:** [`Q015_TwoOddOccurring.java`](Q015_TwoOddOccurring.java)

### 16. Print Prime Factors of a Number  ·  Striver #192

Return the distinct prime factors of n in increasing order.

**Approach:** Trial division up to √n: whenever i divides n, record i and divide it out completely. Whatever remains above 1 is a prime factor too.

**Complexity:** Time O(√n), Space O(log n)  ·  **Code:** [`Q016_PrimeFactors.java`](Q016_PrimeFactors.java)

### 17. All Divisors of a Number  ·  Striver #193

Return all divisors of n in sorted order (n up to about 10⁹).

**Approach:** Pair divisors (i, n / i) for i ≤ √n; collect small ones ascending and large ones descending, then join.

**Complexity:** Time O(√n), Space O(number of divisors)  ·  **Code:** [`Q017_AllDivisors.java`](Q017_AllDivisors.java)

### 18. Sieve of Eratosthenes  ·  Striver #194

Count (and list) all primes less than n.

**Approach:** Mark all numbers prime, then for each prime p starting at 2 mark its multiples from p·p as composite. Each composite is crossed out by its prime factors only.

**Complexity:** Time O(n log log n), Space O(n)  ·  **Code:** [`Q018_SieveOfEratosthenes.java`](Q018_SieveOfEratosthenes.java)

### 19. Find Prime Factorisation of a Number using Sieve  ·  Striver #195

Answer many queries "give the prime factorisation of x" (x ≤ 10⁵ or 10⁶) quickly.

**Approach:** Pre-compute the smallest prime factor spf[x] with a sieve. Then factorise x by repeatedly dividing by spf[x] — O(log x) per query.

**Complexity:** Pre-computation O(N log log N), each query O(log x)  ·  **Code:** [`Q019_PrimeFactorisationSieve.java`](Q019_PrimeFactorisationSieve.java)

### 20. Count primes in range L to R  ·  Striver #456

Answer many queries "how many primes lie in [L, R]?" for R up to about 10^6.

**Approach:** Build a Sieve of Eratosthenes once up to the maximum R, then a prefix count cnt[x] = number of primes ≤ x. Each query is cnt[R] − cnt[L − 1] in O(1).

**Complexity:** Preprocessing O(N log log N), O(1) per query, Space O(N)  ·  **Code:** [`Q020_CountPrimesInRange.java`](Q020_CountPrimesInRange.java)

---

[🏠 Home](../README.md)

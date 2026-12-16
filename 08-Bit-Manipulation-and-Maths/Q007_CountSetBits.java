/*
 * Problem   : Count the number of set bits
 * Sheets    : Striver A2Z #183 (Step 8.1: Learn Bit Manipulation) · Love Babbar 450 #439 (Bit Manipulation) · Love Babbar 450 #442 (Bit Manipulation)
 *
 * QUESTION
 * Count the set bits of n; and (Love Babbar) count the total set bits in all numbers from 1 to n.
 *
 * APPROACH
 * Brian Kernighan: n &= n - 1 removes one set bit per step. For 1..n: let x be the highest power of two ≤ n (2^k). Numbers 0..2^k - 1 contain k·2^(k-1) set bits; the numbers 2^k..n add (n - 2^k + 1) leading ones, plus the bits of 0..n - 2^k recursively.
 *
 * COMPLEXITY: Per number O(set bits); 1..n: O(log n)
 *
 * Run: java Q007_CountSetBits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_CountSetBits {
    static int countBits(int n) {
        int c = 0;
        while (n != 0) { n &= n - 1; c++; }
        return c;
    }

    static long totalBitsUpTo(long n) {
        if (n <= 0) return 0;
        int k = 63 - Long.numberOfLeadingZeros(n);                  // 2^k <= n
        long pow = 1L << k;
        return k * (pow >> 1) + (n - pow + 1) + totalBitsUpTo(n - pow);
    }

    public static void main(String[] args) {
        check(countBits(13), 3);
        check(countBits(-1), 32);
        check(countBits(0), 0);
        check(totalBitsUpTo(4), 5L);
        check(totalBitsUpTo(17), 35L);
        long brute = 0;
        for (int i = 1; i <= 1000; i++) brute += Integer.bitCount(i);
        check(totalBitsUpTo(1000), brute);
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}

/*
 * Problem   : Fibonacci Number
 * Sheets    : Striver A2Z #27 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://leetcode.com/problems/fibonacci-number/
 *
 * QUESTION
 * Return the n-th Fibonacci number, F(0) = 0, F(1) = 1, F(n) = F(n-1) + F(n-2).
 *
 * APPROACH
 * Plain recursion makes two calls per level → O(2ⁿ) (the same values are recomputed again and again). Memoising gives O(n); iterating with two variables gives O(n) time and O(1) space.
 *
 * COMPLEXITY: Recursive O(2ⁿ); memo / iterative O(n) time, iterative O(1) space
 *
 * Run: java Q027_FibonacciNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_FibonacciNumber {
    static long calls = 0;
    static long fibRecursive(int n) {
        calls++;
        if (n <= 1) return n;
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    static long fibMemo(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        return memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
    }

    static long fibIterative(int n) {
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) { long t = a + b; a = b; b = t; }
        return a;
    }

    public static void main(String[] args) {
        check(fibRecursive(10), 55L);
        System.out.println("  plain recursion needed " + calls + " calls for n = 10");
        check(fibMemo(50, new long[51]), 12586269025L);
        check(fibIterative(0), 0L);
        check(fibIterative(1), 1L);
        check(fibIterative(90), 2880067194370816120L);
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

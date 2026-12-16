/*
 * Problem   : Time Complexity [Learn Basics, and then analyse in next Steps]
 * Sheets    : Striver A2Z #9 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Learn to estimate time complexity by counting how often the innermost statement runs, and compare O(n), O(n²), O(log n) and O(√n) loops by counting operations.
 *
 * APPROACH
 * Drop constants and lower-order terms: 3n² + 5n + 2 → O(n²). Loops that halve or double run log n times. Nested independent loops multiply. Space complexity counts extra memory (arrays, recursion stack). Here we count the actual iterations to see the growth.
 *
 * COMPLEXITY: As printed for each loop
 *
 * Run: java Q009_TimeComplexity.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_TimeComplexity {
    static long linear(int n) { long c = 0; for (int i = 0; i < n; i++) c++; return c; }
    static long quadratic(int n) { long c = 0; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) c++; return c; }
    static long triangle(int n) { long c = 0; for (int i = 0; i < n; i++) for (int j = 0; j < i; j++) c++; return c; }   // n(n-1)/2 -> still O(n^2)
    static long logarithmic(int n) { long c = 0; for (int i = 1; i < n; i *= 2) c++; return c; }
    static long sqrtLoop(int n) { long c = 0; for (int i = 1; (long) i * i <= n; i++) c++; return c; }
    static long nLogN(int n) { long c = 0; for (int i = 0; i < n; i++) for (int j = 1; j < n; j *= 2) c++; return c; }

    public static void main(String[] args) {
        int n = 1024;
        check(linear(n), 1024L);
        check(quadratic(n), 1_048_576L);
        check(triangle(n), 523_776L);
        check(logarithmic(n), 10L);
        check(sqrtLoop(n), 32L);
        check(nLogN(n), 10_240L);
        System.out.println("For n = 10^5: O(n) = 10^5, O(n log n) ~ 1.7*10^6, O(n^2) = 10^10 (too slow)");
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

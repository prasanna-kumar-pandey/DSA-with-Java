/*
 * Problem   : Climbing Stars
 * Sheets    : Striver A2Z #384 (Step 16.2: 1D DP)
 * Practice  : https://leetcode.com/problems/climbing-stairs/
 *
 * QUESTION
 * You can climb 1 or 2 steps at a time. In how many distinct ways can you climb n steps?
 *
 * APPROACH
 * ways(n) = ways(n − 1) + ways(n − 2) — the last move is 1 or 2 steps. Fibonacci with ways(0) = ways(1) = 1.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q003_ClimbingStairs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_ClimbingStairs {
    static long climbStairs(int n) {
        long a = 1, b = 1;
        for (int i = 2; i <= n; i++) { long c = a + b; a = b; b = c; }
        return b;
    }

    public static void main(String[] args) {
        check(climbStairs(2), 2L);
        check(climbStairs(3), 3L);
        check(climbStairs(45), 1836311903L);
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

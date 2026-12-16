/*
 * Problem   : Dynamic Programming Introduction
 * Sheets    : Striver A2Z #383 (Step 16.1: Introduction to DP)
 * Practice  : https://takeuforward.org/data-structure/dynamic-programming-introduction/
 *
 * QUESTION
 * Learn the three DP forms on Fibonacci: memoisation, tabulation and space optimisation.
 *
 * APPROACH
 * Memoisation stores each f(n) the first time it is computed (O(n) time, O(n) memo + O(n) stack). Tabulation fills dp[0..n] iteratively (no recursion). Space optimisation keeps only the last two values.
 *
 * COMPLEXITY: O(n) time; O(n) / O(n) / O(1) space
 *
 * Run: java Q001_DpIntroduction.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_DpIntroduction {
    static long memo(int n, long[] dp) {
        if (n <= 1) return n;
        if (dp[n] != -1) return dp[n];
        return dp[n] = memo(n - 1, dp) + memo(n - 2, dp);
    }

    static long tab(int n) {
        long[] dp = new long[Math.max(2, n + 1)];
        dp[1] = 1;
        for (int i = 2; i <= n; i++) dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }

    static long optimised(int n) {
        long prev2 = 0, prev = 1;
        if (n == 0) return 0;
        for (int i = 2; i <= n; i++) { long cur = prev + prev2; prev2 = prev; prev = cur; }
        return prev;
    }

    public static void main(String[] args) {
        long[] dp = new long[51];
        Arrays.fill(dp, -1);
        check(memo(50, dp), 12586269025L);
        check(tab(50), 12586269025L);
        check(optimised(50), 12586269025L);
        check(optimised(0) + "," + optimised(1) + "," + optimised(2), "0,1,1");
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

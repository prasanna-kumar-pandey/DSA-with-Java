/*
 * Problem   : Egg Dropping Problem
 * Sheets    : Love Babbar 450 #401 (Dynamic Programming)
 *
 * QUESTION
 * With n eggs and k floors, find the minimum number of drops that always identifies the critical floor.
 *
 * APPROACH
 * Invert the question: f[m][e] = how many floors can be resolved with m drops and e eggs = f[m−1][e−1] (egg breaks: floors below) + f[m−1][e] (egg survives: floors above) + 1. The answer is the smallest m with f[m][n] ≥ k. (The classic O(n·k²) DP gives the same result and is used as a check.)
 *
 * COMPLEXITY: Time O(n · answer), Space O(n)
 *
 * Run: java Q028_EggDropping.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_EggDropping {
    static int eggDrop(int n, int k) {
        long[] f = new long[n + 1];
        int m = 0;
        while (f[n] < k) {
            m++;
            for (int e = n; e >= 1; e--) f[e] = f[e] + f[e - 1] + 1;
        }
        return m;
    }

    static int classic(int n, int k) {
        int[][] dp = new int[n + 1][k + 1];
        for (int j = 1; j <= k; j++) dp[1][j] = j;
        for (int i = 2; i <= n; i++)
            for (int j = 1; j <= k; j++) {
                dp[i][j] = Integer.MAX_VALUE;
                for (int x = 1; x <= j; x++) dp[i][j] = Math.min(dp[i][j], 1 + Math.max(dp[i - 1][x - 1], dp[i][j - x]));
            }
        return dp[n][k];
    }

    public static void main(String[] args) {
        check(eggDrop(2, 10), 4);
        check(eggDrop(1, 2), 2);
        check(eggDrop(3, 14), 4);
        check(eggDrop(2, 100), 14);
        for (int n = 1; n <= 4; n++) for (int k = 1; k <= 60; k++) if (eggDrop(n, k) != classic(n, k)) throw new AssertionError(n + "," + k);
        System.out.println("  fast DP matches the classic O(n k^2) DP   [OK]");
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

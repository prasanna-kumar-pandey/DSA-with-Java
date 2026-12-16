/*
 * Problem   : Maximize The Cut Segments
 * Sheets    : Love Babbar 450 #391 (Dynamic Programming)
 *
 * QUESTION
 * Cut a rod of length n into pieces of lengths x, y or z only (no waste). Maximise the number of pieces (0 if impossible).
 *
 * APPROACH
 * dp[i] = max pieces for length i (−1 if impossible); dp[i] = 1 + max(dp[i−x], dp[i−y], dp[i−z]) over valid options.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q016_MaximizeCutSegments.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_MaximizeCutSegments {
    static int maximizeTheCuts(int n, int x, int y, int z) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int i = 1; i <= n; i++)
            for (int c : new int[]{x, y, z})
                if (c <= i && dp[i - c] != -1) dp[i] = Math.max(dp[i], dp[i - c] + 1);
        return Math.max(dp[n], 0);
    }

    public static void main(String[] args) {
        check(maximizeTheCuts(4, 2, 1, 1), 4);
        check(maximizeTheCuts(5, 5, 3, 2), 2);
        check(maximizeTheCuts(7, 4, 4, 4), 0);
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

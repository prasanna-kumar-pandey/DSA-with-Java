/*
 * Problem   : Word Wrap Problem [VERY IMP].
 * Sheets    : Love Babbar 450 #59 (String) · Love Babbar 450 #430 (Dynamic Programming)
 *
 * QUESTION
 * Words of given lengths must be written in order on lines of width k (one space between words on a line). The cost of a line is (extra spaces at its end)², except the last line which costs nothing. Minimise the total cost.
 *
 * APPROACH
 * dp[i] = minimum cost to arrange words i..n−1. Try putting words i..j on the first line while they fit: cost = 0 if j is the last word, else (k − width)² + dp[j + 1].
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q016_WordWrap.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_WordWrap {
    static int solveWordWrap(int[] w, int k) {
        int n = w.length;
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = Integer.MAX_VALUE;
            int len = -1;
            for (int j = i; j < n; j++) {
                len += w[j] + 1;
                if (len > k) break;
                int cost = j == n - 1 ? 0 : (k - len) * (k - len) + dp[j + 1];
                dp[i] = Math.min(dp[i], cost);
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        check(solveWordWrap(new int[]{3, 2, 2, 5}, 6), 10);
        check(solveWordWrap(new int[]{3, 2, 2}, 4), 5);
        check(solveWordWrap(new int[]{1}, 5), 0);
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

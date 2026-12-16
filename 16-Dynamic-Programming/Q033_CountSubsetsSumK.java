/*
 * Problem   : Count Subsets with Sum K (DP – 17)
 * Sheets    : Striver A2Z #399 (Step 16.4: DP on Subsequences)
 * Practice  : https://takeuforward.org/data-structure/count-subsets-with-sum-k-dp-17/
 *
 * QUESTION
 * Count the subsets with sum K (numbers may include 0), modulo 1e9+7.
 *
 * APPROACH
 * dp[s] counts subsets with sum s: for each element add dp[s − x] going downwards. Starting with dp[0] = 1 handles zeros correctly (each zero doubles the counts).
 *
 * COMPLEXITY: Time O(n · K), Space O(K)
 *
 * Run: java Q033_CountSubsetsSumK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_CountSubsetsSumK {
    static int countSubsets(int[] a, int k) {
        long mod = 1_000_000_007;
        long[] dp = new long[k + 1];
        dp[0] = 1;
        for (int x : a) for (int s = k; s >= x; s--) dp[s] = (dp[s] + dp[s - x]) % mod;
        return (int) dp[k];
    }

    public static void main(String[] args) {
        check(countSubsets(new int[]{2, 3, 5, 6, 8, 10}, 10), 3);
        check(countSubsets(new int[]{1, 2, 3, 4, 5}, 10), 3);
        check(countSubsets(new int[]{0, 0, 1}, 1), 4);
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

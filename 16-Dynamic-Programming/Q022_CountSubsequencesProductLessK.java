/*
 * Problem   : Count all subsequences having product less than K
 * Sheets    : Love Babbar 450 #398 (Dynamic Programming)
 *
 * QUESTION
 * Count the non-empty subsequences of a positive array whose product is less than K.
 *
 * APPROACH
 * dp[p] = number of subsequences (of the prefix processed so far) with product exactly p, for p < K. For each element x add, for every p with p·x < K, dp[p] to dp[p·x] (iterate p downward so x is used once). Plus x on its own.
 *
 * COMPLEXITY: Time O(n·K), Space O(K)
 *
 * Run: java Q022_CountSubsequencesProductLessK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_CountSubsequencesProductLessK {
    static long countSubsequences(int[] a, int k) {
        long[] dp = new long[k];
        for (int x : a) {
            for (int p = k - 1; p >= 1; p--) if (dp[p] > 0 && (long) p * x < k) dp[p * x] += dp[p];
            if (x < k) dp[x]++;
        }
        long total = 0;
        for (long c : dp) total += c;
        return total;
    }

    static long brute(int[] a, int k) {
        long c = 0;
        for (int m = 1; m < (1 << a.length); m++) { long p = 1; for (int i = 0; i < a.length; i++) if ((m >> i & 1) == 1) p *= a[i]; if (p < k) c++; }
        return c;
    }

    public static void main(String[] args) {
        check(countSubsequences(new int[]{1, 2, 3, 4}, 10), 11L);
        check(countSubsequences(new int[]{4, 8, 7, 2}, 50), 9L);
        Random r = new Random(20);
        for (int t = 0; t < 200; t++) {
            int[] a = r.ints(1 + r.nextInt(10), 1, 6).toArray();
            int k = 1 + r.nextInt(60);
            if (countSubsequences(a, k) != brute(a, k)) throw new AssertionError();
        }
        System.out.println("  200 random cases match the 2^n brute force   [OK]");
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

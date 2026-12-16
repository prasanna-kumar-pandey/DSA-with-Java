/*
 * Problem   : Count Balanced Binary Trees of Height h
 * Sheets    : Love Babbar 450 #412 (Dynamic Programming)
 *
 * QUESTION
 * Count the balanced binary trees (heights of the two subtrees of every node differ by at most 1) of height h, modulo 1e9+7.
 *
 * APPROACH
 * A tree of height h has subtree heights (h−1, h−1), (h−1, h−2) or (h−2, h−1): dp[h] = dp[h−1]² + 2·dp[h−1]·dp[h−2], with dp[0] = dp[1] = 1.
 *
 * COMPLEXITY: Time O(h), Space O(1)
 *
 * Run: java Q044_CountBalancedBinaryTrees.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_CountBalancedBinaryTrees {
    static long countBT(int h) {
        long mod = 1_000_000_007L, a = 1, b = 1;          // dp[0], dp[1]
        for (int i = 2; i <= h; i++) { long c = b * ((2 * a + b) % mod) % mod; a = b; b = c; }
        return b;
    }

    public static void main(String[] args) {
        check(countBT(2), 3L);
        check(countBT(3), 15L);
        check(countBT(4), 315L);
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

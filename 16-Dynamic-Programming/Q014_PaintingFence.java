/*
 * Problem   : Painting the Fenceproblem
 * Sheets    : Love Babbar 450 #390 (Dynamic Programming)
 *
 * QUESTION
 * Paint n fence posts with k colours so that at most two adjacent posts share a colour. Count the ways (mod 1e9+7).
 *
 * APPROACH
 * same = ways where the last two posts match, diff = ways where they differ. new same = old diff (repeat the last colour); new diff = (same + diff)·(k − 1).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q014_PaintingFence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_PaintingFence {
    static long countWays(int n, int k) {
        long mod = 1_000_000_007L;
        if (n == 1) return k;
        long same = k, diff = (long) k * (k - 1) % mod;
        for (int i = 3; i <= n; i++) {
            long ns = diff, nd = (same + diff) % mod * (k - 1) % mod;
            same = ns; diff = nd;
        }
        return (same + diff) % mod;
    }

    public static void main(String[] args) {
        check(countWays(3, 2), 6L);
        check(countWays(2, 4), 16L);
        check(countWays(1, 3), 3L);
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

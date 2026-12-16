/*
 * Problem   : Bishu and Soldiers
 * Sheets    : Love Babbar 450 #108 (Searching & Sorting)
 *
 * QUESTION
 * (HackerEarth) Bishu fights all soldiers whose power is ≤ his power M. For each query M print how many soldiers he defeats and the sum of their powers.
 *
 * APPROACH
 * Sort the powers once and build prefix sums. For each query binary search the number of powers ≤ M (upper bound) and read the prefix sum.
 *
 * COMPLEXITY: Time O((n + q) log n), Space O(n)
 *
 * Run: java Q020_BishuAndSoldiers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_BishuAndSoldiers {
    static long[][] answer(int[] power, int[] queries) {
        int[] p = power.clone();
        Arrays.sort(p);
        long[] pre = new long[p.length + 1];
        for (int i = 0; i < p.length; i++) pre[i + 1] = pre[i] + p[i];
        long[][] res = new long[queries.length][];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0, hi = p.length;
            while (lo < hi) { int mid = (lo + hi) >>> 1; if (p[mid] <= queries[q]) lo = mid + 1; else hi = mid; }
            res[q] = new long[]{lo, pre[lo]};
        }
        return res;
    }

    public static void main(String[] args) {
        check(answer(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{3, 10, 2}), new long[][]{{3, 6}, {7, 28}, {2, 3}});
        check(answer(new int[]{5, 5}, new int[]{4}), new long[][]{{0, 0}});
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

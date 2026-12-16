/*
 * Problem   : ROTI-Prata SPOJ
 * Sheets    : Love Babbar 450 #120 (Searching & Sorting)
 *
 * QUESTION
 * (SPOJ PRATA) A cook of rank R makes his 1st prata in R minutes, the 2nd in 2R more, the k-th in k·R more. Cooks work in parallel. Find the minimum time to make P pratas.
 *
 * APPROACH
 * In time T a cook of rank R makes the largest k with R·k(k+1)/2 ≤ T. The total made grows with T → binary search the smallest T giving ≥ P pratas.
 *
 * COMPLEXITY: Time O(L · √P · log T), Space O(1)
 *
 * Run: java Q034_RotiPrataSpoj.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_RotiPrataSpoj {
    static long pratasIn(long t, int[] ranks) {
        long total = 0;
        for (int r : ranks) {
            long time = 0, k = 0;
            while (time + (k + 1) * r <= t) { k++; time += k * r; }
            total += k;
        }
        return total;
    }

    static long minTime(int p, int[] ranks) {
        long lo = 0, hi = (long) Arrays.stream(ranks).min().getAsInt() * p * (p + 1) / 2;
        while (lo < hi) { long mid = (lo + hi) / 2; if (pratasIn(mid, ranks) >= p) hi = mid; else lo = mid + 1; }
        return lo;
    }

    public static void main(String[] args) {
        check(minTime(10, new int[]{1, 2, 3, 4}), 12L);
        check(minTime(8, new int[]{1}), 36L);
        check(minTime(8, new int[]{1, 1, 1, 1, 1, 1, 1, 1}), 1L);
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

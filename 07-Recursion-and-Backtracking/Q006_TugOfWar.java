/*
 * Problem   : Tug of War
 * Sheets    : Love Babbar 450 #263 (BackTracking)
 *
 * QUESTION
 * Split n numbers into two subsets of sizes ⌊n/2⌋ and ⌈n/2⌉ so that the difference of their sums is minimum.
 *
 * APPROACH
 * Backtracking: choose ⌊n/2⌋ elements for the first subset, tracking the current sum; prune when not enough elements remain. Record the best difference.
 *
 * COMPLEXITY: Time O(C(n, n/2)), Space O(n)
 *
 * Run: java Q006_TugOfWar.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_TugOfWar {
    static long best;

    static void choose(int[] a, int i, int left, long sum, long total) {
        if (left == 0) { best = Math.min(best, Math.abs(total - 2 * sum)); return; }
        if (a.length - i < left) return;
        choose(a, i + 1, left - 1, sum + a[i], total);
        choose(a, i + 1, left, sum, total);
    }

    static long tugOfWar(int[] a) {
        best = Long.MAX_VALUE;
        choose(a, 0, a.length / 2, 0, Arrays.stream(a).asLongStream().sum());
        return best;
    }

    public static void main(String[] args) {
        check(tugOfWar(new int[]{3, 4, 5, -3, 100, 1, 89, 54, 23, 20}), 0L);
        check(tugOfWar(new int[]{23, 45, -34, 12, 0, 98, -99, 4, 189, -1, 4}), 1L);
        check(tugOfWar(new int[]{1, 2, 3}), 0L);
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

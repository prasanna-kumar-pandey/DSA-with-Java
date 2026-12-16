/*
 * Problem   : Maximize array sum after K negations
 * Sheets    : Love Babbar 450 #234 (Greedy)
 *
 * QUESTION
 * Exactly K times, negate any element (the same one may be chosen again). Maximise the array sum.
 *
 * APPROACH
 * Sort; negate negatives from the smallest while K lasts. If K is still odd afterwards, negate the element with the smallest absolute value once.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q020_MaximizeSumKNegations.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_MaximizeSumKNegations {
    static long largestSumAfterKNegations(int[] arr, int k) {
        int[] a = arr.clone();
        Arrays.sort(a);
        for (int i = 0; i < a.length && k > 0 && a[i] < 0; i++, k--) a[i] = -a[i];
        long sum = 0;
        int minAbs = Integer.MAX_VALUE;
        for (int x : a) { sum += x; minAbs = Math.min(minAbs, Math.abs(x)); }
        return k % 2 == 1 ? sum - 2L * minAbs : sum;
    }

    public static void main(String[] args) {
        check(largestSumAfterKNegations(new int[]{4, 2, 3}, 1), 5L);
        check(largestSumAfterKNegations(new int[]{3, -1, 0, 2}, 3), 6L);
        check(largestSumAfterKNegations(new int[]{2, -3, -1, 5, -4}, 2), 13L);
        check(largestSumAfterKNegations(new int[]{-2, 0, 5, -1, 2}, 4), 10L);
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

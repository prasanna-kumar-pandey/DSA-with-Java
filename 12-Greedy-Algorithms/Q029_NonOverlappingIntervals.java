/*
 * Problem   : Non-overlapping Intervals
 * Sheets    : Striver A2Z #273 (Step 12.2: Medium/Hard)
 * Practice  : https://leetcode.com/problems/non-overlapping-intervals/
 *
 * QUESTION
 * Return the minimum number of intervals to remove so the rest do not overlap (touching ends are fine).
 *
 * APPROACH
 * Keep the maximum number of non-overlapping intervals by sorting by end and picking greedily (like N meetings); the answer is n − kept.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q029_NonOverlappingIntervals.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_NonOverlappingIntervals {
    static int eraseOverlapIntervals(int[][] in) {
        int[][] a = in.clone();
        Arrays.sort(a, (x, y) -> Integer.compare(x[1], y[1]));
        int kept = 0, end = Integer.MIN_VALUE;
        for (int[] x : a) if (x[0] >= end) { kept++; end = x[1]; }
        return a.length - kept;
    }

    public static void main(String[] args) {
        check(eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}), 1);
        check(eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}}), 2);
        check(eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}}), 0);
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

/*
 * Problem   : Merge Overlapping Subintervals
 * Sheets    : Striver A2Z #71 (Step 3.3: Hard) · Striver A2Z #272 (Step 12.2: Medium/Hard) · Love Babbar 450 #14 (Array) · Love Babbar 450 #288 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/merge-intervals/
 *
 * QUESTION
 * Merge all overlapping intervals and return the non-overlapping intervals that cover the same ranges.
 *
 * APPROACH
 * Sort by start. Walk through: if the current interval starts after the last merged one ends, start a new interval; otherwise extend the last end to max(end, current end).
 *
 * COMPLEXITY: Time O(n log n), Space O(n) for the output
 *
 * Run: java Q050_MergeIntervals.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q050_MergeIntervals {
    static int[][] merge(int[][] intervals) {
        int[][] a = intervals.clone();
        Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> res = new ArrayList<>();
        for (int[] in : a) {
            if (res.isEmpty() || res.get(res.size() - 1)[1] < in[0]) res.add(new int[]{in[0], in[1]});
            else res.get(res.size() - 1)[1] = Math.max(res.get(res.size() - 1)[1], in[1]);
        }
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        check(merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}), new int[][]{{1, 6}, {8, 10}, {15, 18}});
        check(merge(new int[][]{{1, 4}, {4, 5}}), new int[][]{{1, 5}});
        check(merge(new int[][]{{8, 10}, {1, 3}, {2, 4}, {9, 9}}), new int[][]{{1, 4}, {8, 10}});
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

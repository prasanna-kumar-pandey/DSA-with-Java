/*
 * Problem   : Insert Interval
 * Sheets    : Striver A2Z #271 (Step 12.2: Medium/Hard)
 * Practice  : https://leetcode.com/problems/insert-interval/
 *
 * QUESTION
 * Insert a new interval into a sorted list of non-overlapping intervals, merging where needed.
 *
 * APPROACH
 * Three phases: copy intervals that end before the new one starts; merge all that overlap it (min start, max end); copy the rest.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q027_InsertInterval.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_InsertInterval {
    static int[][] insert(int[][] in, int[] nw) {
        List<int[]> res = new ArrayList<>();
        int i = 0, n = in.length;
        while (i < n && in[i][1] < nw[0]) res.add(in[i++]);
        int s = nw[0], e = nw[1];
        while (i < n && in[i][0] <= e) { s = Math.min(s, in[i][0]); e = Math.max(e, in[i][1]); i++; }
        res.add(new int[]{s, e});
        while (i < n) res.add(in[i++]);
        return res.toArray(new int[0][]);
    }

    public static void main(String[] args) {
        check(insert(new int[][]{{1, 3}, {6, 9}}, new int[]{2, 5}), new int[][]{{1, 5}, {6, 9}});
        check(insert(new int[][]{{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[]{4, 8}), new int[][]{{1, 2}, {3, 10}, {12, 16}});
        check(insert(new int[][]{}, new int[]{5, 7}), new int[][]{{5, 7}});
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

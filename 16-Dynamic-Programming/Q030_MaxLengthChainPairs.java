/*
 * Problem   : Maximum Length Chain of Pairs
 * Sheets    : Love Babbar 450 #402 (Dynamic Programming) · Love Babbar 450 #438 (Dynamic Programming)
 *
 * QUESTION
 * Pairs (a, b) with a < b can be chained when b of one pair is less than a of the next. Find the longest chain (pairs may be taken in any order).
 *
 * APPROACH
 * Greedy like activity selection: sort by the second element and take a pair whenever its first element is greater than the end of the chain.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q030_MaxLengthChainPairs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_MaxLengthChainPairs {
    static int maxChainLen(int[][] pairs) {
        int[][] p = pairs.clone();
        Arrays.sort(p, Comparator.comparingInt(x -> x[1]));
        int len = 0, end = Integer.MIN_VALUE;
        for (int[] x : p) if (x[0] > end) { len++; end = x[1]; }
        return len;
    }

    public static void main(String[] args) {
        check(maxChainLen(new int[][]{{5, 24}, {39, 60}, {15, 28}, {27, 40}, {50, 90}}), 3);
        check(maxChainLen(new int[][]{{5, 10}, {1, 11}}), 1);
        check(maxChainLen(new int[][]{{1, 2}, {2, 3}, {3, 4}}), 2);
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

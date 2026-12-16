/*
 * Problem   : House Robber (DP 6)
 * Sheets    : Striver A2Z #388 (Step 16.2: 1D DP)
 * Practice  : https://takeuforward.org/data-structure/dynamic-programming-house-robber-dp-6/
 *
 * QUESTION
 * Houses are arranged in a circle (the first and last are adjacent). Maximise the money robbed without robbing adjacent houses.
 *
 * APPROACH
 * Either the first house is excluded or the last one is: answer = max(linear(a[1..n-1]), linear(a[0..n-2])); a single house is a special case.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q011_HouseRobberII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_HouseRobberII {
    static long linear(int[] a, int from, int to) {
        long prev2 = 0, prev = 0;
        for (int i = from; i <= to; i++) { long cur = Math.max(prev, prev2 + a[i]); prev2 = prev; prev = cur; }
        return prev;
    }

    static long rob(int[] a) {
        if (a.length == 1) return a[0];
        return Math.max(linear(a, 0, a.length - 2), linear(a, 1, a.length - 1));
    }

    public static void main(String[] args) {
        check(rob(new int[]{2, 3, 2}), 3L);
        check(rob(new int[]{1, 2, 3, 1}), 4L);
        check(rob(new int[]{1, 2, 3}), 3L);
        check(rob(new int[]{5}), 5L);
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

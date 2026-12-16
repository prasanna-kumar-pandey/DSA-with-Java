/*
 * Problem   : DoubleHelix SPOJ
 * Sheets    : Love Babbar 450 #121 (Searching & Sorting)
 *
 * QUESTION
 * (SPOJ ANARC09B) Two strictly increasing sequences share some values (intersection points). Walk either sequence from the start, optionally switching to the other at an intersection point. Maximise the sum of the values walked.
 *
 * APPROACH
 * Merge-like two pointers: accumulate the sums of both sequences between consecutive intersection points; at each intersection add the larger of the two partial sums plus the common value, then reset. Finish with the larger tail.
 *
 * COMPLEXITY: Time O(n + m), Space O(1)
 *
 * Run: java Q036_DoubleHelixSpoj.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_DoubleHelixSpoj {
    static long maxPathSum(int[] a, int[] b) {
        long sa = 0, sb = 0, total = 0;
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) sa += a[i++];
            else if (a[i] > b[j]) sb += b[j++];
            else { total += Math.max(sa, sb) + a[i]; sa = sb = 0; i++; j++; }
        }
        while (i < a.length) sa += a[i++];
        while (j < b.length) sb += b[j++];
        return total + Math.max(sa, sb);
    }

    public static void main(String[] args) {
        check(maxPathSum(new int[]{3, 5, 7, 9, 20, 25, 30, 40, 55, 56, 57, 60, 62}, new int[]{1, 4, 7, 11, 14, 25, 44, 47, 55, 57, 100}), 450L);
        check(maxPathSum(new int[]{-5, 100, 1000, 1005}, new int[]{-12, 1000, 1001}), 2100L);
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

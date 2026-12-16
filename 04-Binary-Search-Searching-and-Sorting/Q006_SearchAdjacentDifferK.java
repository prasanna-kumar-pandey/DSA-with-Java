/*
 * Problem   : Searching in an array where adjacent differ by at most k
 * Sheets    : Love Babbar 450 #98 (Searching & Sorting)
 *
 * QUESTION
 * Adjacent elements of an array differ by at most k. Find the first index of x (or -1).
 *
 * APPROACH
 * From index i, x cannot appear before i + |a[i] − x| / k, so jump by max(1, |a[i] − x| / k).
 *
 * COMPLEXITY: Time O(n) worst, usually far fewer steps; Space O(1)
 *
 * Run: java Q006_SearchAdjacentDifferK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_SearchAdjacentDifferK {
    static int search(int[] a, int k, int x) {
        int i = 0;
        while (i < a.length) {
            if (a[i] == x) return i;
            i += Math.max(1, Math.abs(a[i] - x) / k);
        }
        return -1;
    }

    public static void main(String[] args) {
        check(search(new int[]{4, 5, 6, 7, 6}, 1, 6), 2);
        check(search(new int[]{20, 40, 50, 70, 70, 60}, 20, 60), 5);
        check(search(new int[]{1, 2, 3}, 1, 9), -1);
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

/*
 * Problem   : Count occurrences of a number in a sorted array with duplicates
 * Sheets    : Striver A2Z #83 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://takeuforward.org/data-structure/count-occurrences-in-sorted-array/
 *
 * QUESTION
 * Count how many times x occurs in a sorted array.
 *
 * APPROACH
 * last - first + 1 using the two binary searches (0 if x is absent).
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q013_CountOccurrences.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_CountOccurrences {
    static int bound(int[] a, int x, boolean strict) {
        int lo = 0, hi = a.length - 1, ans = a.length;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (strict ? a[mid] > x : a[mid] >= x) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    static int count(int[] a, int x) { return bound(a, x, true) - bound(a, x, false); }

    public static void main(String[] args) {
        check(count(new int[]{1, 1, 2, 2, 2, 2, 3}, 2), 4);
        check(count(new int[]{1, 1, 2, 2, 2, 2, 3}, 4), 0);
        check(count(new int[]{8, 8, 8}, 8), 3);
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

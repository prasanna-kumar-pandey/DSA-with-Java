/*
 * Problem   : Minimum removals from array to make max –min <= K
 * Sheets    : Love Babbar 450 #409 (Dynamic Programming)
 *
 * QUESTION
 * Remove the minimum number of elements so that max − min ≤ K for the remaining elements.
 *
 * APPROACH
 * Sort; the kept elements form a contiguous window with a[j] − a[i] ≤ K. Two pointers find the largest such window; answer = n − its size.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q040_MinRemovalsMaxMinK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_MinRemovalsMaxMinK {
    static int removals(int[] arr, int k) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int best = 0;
        for (int i = 0, j = 0; j < a.length; j++) {
            while (a[j] - a[i] > k) i++;
            best = Math.max(best, j - i + 1);
        }
        return a.length - best;
    }

    public static void main(String[] args) {
        check(removals(new int[]{1, 3, 4, 9, 10, 11, 12, 17, 20}, 4), 5);
        check(removals(new int[]{1, 5, 6, 2, 8}, 2), 3);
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

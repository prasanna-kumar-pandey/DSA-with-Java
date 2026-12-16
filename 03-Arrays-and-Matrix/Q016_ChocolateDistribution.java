/*
 * Problem   : Chocolate Distribution problem
 * Sheets    : Love Babbar 450 #30 (Array) · Love Babbar 450 #242 (Greedy)
 *
 * QUESTION
 * Packets contain different numbers of chocolates. Give one packet to each of m students so that the difference between the largest and smallest packet given is minimum.
 *
 * APPROACH
 * Sort; the best choice is m consecutive packets. Slide a window of size m and minimise a[i + m − 1] − a[i].
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q016_ChocolateDistribution.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_ChocolateDistribution {
    static int findMinDiff(int[] arr, int m) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + m - 1 < a.length; i++) best = Math.min(best, a[i + m - 1] - a[i]);
        return best;
    }

    public static void main(String[] args) {
        check(findMinDiff(new int[]{3, 4, 1, 9, 56, 7, 9, 12}, 5), 6);
        check(findMinDiff(new int[]{7, 3, 2, 4, 9, 12, 56}, 3), 2);
        check(findMinDiff(new int[]{12, 4, 7, 9, 2, 23, 25, 41, 30, 40, 28, 42, 30, 44, 48, 43, 50}, 7), 10);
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

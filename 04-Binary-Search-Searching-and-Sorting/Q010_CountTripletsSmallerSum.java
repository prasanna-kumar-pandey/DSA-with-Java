/*
 * Problem   : Count triplet with sum smaller than a given value
 * Sheets    : Love Babbar 450 #102 (Searching & Sorting)
 *
 * QUESTION
 * Count triplets i < j < k with a[i] + a[j] + a[k] < x.
 *
 * APPROACH
 * Sort. Fix i; two pointers j = i + 1, k = n − 1: if the sum is < x then all k' in (j, k] work with j → add k − j and move j; else move k.
 *
 * COMPLEXITY: Time O(n²), Space O(1)
 *
 * Run: java Q010_CountTripletsSmallerSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_CountTripletsSmallerSum {
    static long countTriplets(int[] arr, int x) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long count = 0;
        for (int i = 0; i + 2 < a.length; i++)
            for (int j = i + 1, k = a.length - 1; j < k; ) {
                if ((long) a[i] + a[j] + a[k] < x) { count += k - j; j++; } else k--;
            }
        return count;
    }

    public static void main(String[] args) {
        check(countTriplets(new int[]{-2, 0, 1, 3}, 2), 2L);
        check(countTriplets(new int[]{5, 1, 3, 4, 7}, 12), 4L);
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

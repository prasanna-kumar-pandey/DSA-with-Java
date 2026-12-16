/*
 * Problem   : Longest Bitonic Subsequence |(DP-46)
 * Sheets    : Striver A2Z #428 (Step 16.7: DP on LIS)
 * Practice  : https://takeuforward.org/dynamic-programming/striver-dp-series-dynamic-programming-problems/#
 *
 * QUESTION
 * Return the length of the longest bitonic subsequence (strictly increasing then strictly decreasing; either part may be empty).
 *
 * APPROACH
 * inc[i] = LIS ending at i (left to right); dec[i] = longest decreasing subsequence starting at i (LIS from the right). Answer = max inc[i] + dec[i] − 1.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q078_LongestBitonicSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q078_LongestBitonicSubsequence {
    static int longestBitonic(int[] a) {
        int n = a.length;
        int[] inc = new int[n], dec = new int[n];
        for (int i = 0; i < n; i++) { inc[i] = 1; for (int j = 0; j < i; j++) if (a[j] < a[i]) inc[i] = Math.max(inc[i], inc[j] + 1); }
        for (int i = n - 1; i >= 0; i--) { dec[i] = 1; for (int j = n - 1; j > i; j--) if (a[j] < a[i]) dec[i] = Math.max(dec[i], dec[j] + 1); }
        int best = 0;
        for (int i = 0; i < n; i++) best = Math.max(best, inc[i] + dec[i] - 1);
        return best;
    }

    public static void main(String[] args) {
        check(longestBitonic(new int[]{1, 2, 5, 3, 2}), 5);
        check(longestBitonic(new int[]{1, 11, 2, 10, 4, 5, 2, 1}), 6);
        check(longestBitonic(new int[]{12, 11, 40, 5, 3, 1}), 5);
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

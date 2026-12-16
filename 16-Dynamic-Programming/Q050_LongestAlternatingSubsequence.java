/*
 * Problem   : Longest alternating subsequence
 * Sheets    : Love Babbar 450 #422 (Dynamic Programming)
 *
 * QUESTION
 * Find the length of the longest subsequence whose consecutive differences strictly alternate in sign.
 *
 * APPROACH
 * up = longest alternating subsequence ending with a rise, down = ending with a fall. A rise extends a "down" sequence and vice versa; equal elements change nothing.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q050_LongestAlternatingSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q050_LongestAlternatingSubsequence {
    static int alternatingMaxLength(int[] a) {
        int up = 1, down = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[i - 1]) up = down + 1;
            else if (a[i] < a[i - 1]) down = up + 1;
        }
        return Math.max(up, down);
    }

    public static void main(String[] args) {
        check(alternatingMaxLength(new int[]{1, 5, 4}), 3);
        check(alternatingMaxLength(new int[]{1, 17, 5, 10, 13, 15, 10, 5, 16, 8}), 7);
        check(alternatingMaxLength(new int[]{3, 3, 3}), 1);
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

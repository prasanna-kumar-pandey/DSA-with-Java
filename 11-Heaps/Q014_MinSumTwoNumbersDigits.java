/*
 * Problem   : Minimum sum of two numbers formed from digits of an array
 * Sheets    : Love Babbar 450 #328 (Heap)
 *
 * QUESTION
 * Form two numbers using all the given digits so that their sum is minimum.
 *
 * APPROACH
 * Sort the digits and deal them alternately to the two numbers (smallest digits become the most significant ones).
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q014_MinSumTwoNumbersDigits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_MinSumTwoNumbersDigits {
    static long minSum(int[] digits) {
        int[] d = digits.clone();
        Arrays.sort(d);
        long a = 0, b = 0;
        for (int i = 0; i < d.length; i++) {
            if (i % 2 == 0) a = a * 10 + d[i]; else b = b * 10 + d[i];
        }
        return a + b;
    }

    public static void main(String[] args) {
        check(minSum(new int[]{6, 8, 4, 5, 2, 3}), 604L);
        check(minSum(new int[]{5, 3, 0, 7, 4}), 82L);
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

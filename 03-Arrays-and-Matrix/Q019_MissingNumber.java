/*
 * Problem   : Find missing number in an array
 * Sheets    : Striver A2Z #47 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/missing-number/
 *
 * QUESTION
 * An array contains n distinct numbers from 0..n (one is missing). Find the missing number.
 *
 * APPROACH
 * Sum formula: n(n+1)/2 minus the array sum (use long). Or XOR of all indices 0..n and all values: pairs cancel and the missing number remains — no overflow possible.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q019_MissingNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_MissingNumber {
    static int missingBySum(int[] a) {
        long n = a.length, sum = 0;
        for (int x : a) sum += x;
        return (int) (n * (n + 1) / 2 - sum);
    }

    static int missingByXor(int[] a) {
        int x = a.length;
        for (int i = 0; i < a.length; i++) x ^= i ^ a[i];
        return x;
    }

    public static void main(String[] args) {
        check(missingBySum(new int[]{3, 0, 1}), 2);
        check(missingByXor(new int[]{3, 0, 1}), 2);
        check(missingByXor(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}), 8);
        check(missingByXor(new int[]{0}), 1);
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

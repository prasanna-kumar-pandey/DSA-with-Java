/*
 * Problem   : Find the number that appears once, and other numbers twice.
 * Sheets    : Striver A2Z #49 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/single-number/
 *
 * QUESTION
 * Every element appears twice except one. Find that single element.
 *
 * APPROACH
 * XOR all elements: x ^ x = 0 and x ^ 0 = x, so the pairs cancel. (A HashMap of counts also works with O(n) space.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q023_SingleNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_SingleNumber {
    static int single(int[] a) {
        int x = 0;
        for (int v : a) x ^= v;
        return x;
    }

    public static void main(String[] args) {
        check(single(new int[]{2, 2, 1}), 1);
        check(single(new int[]{4, 1, 2, 1, 2}), 4);
        check(single(new int[]{-3}), -3);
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

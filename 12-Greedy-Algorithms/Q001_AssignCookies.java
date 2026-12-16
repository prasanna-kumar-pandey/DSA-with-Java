/*
 * Problem   : Assign Cookies
 * Sheets    : Striver A2Z #258 (Step 12.1: Easy Problems)
 * Practice  : https://leetcode.com/problems/assign-cookies/
 *
 * QUESTION
 * Child i is content with a cookie of size ≥ g[i]. Each child gets at most one cookie. Maximise the number of content children.
 *
 * APPROACH
 * Sort both. Give each child (smallest greed first) the smallest cookie that satisfies them, with two pointers.
 *
 * COMPLEXITY: Time O(n log n + m log m), Space O(1)
 *
 * Run: java Q001_AssignCookies.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_AssignCookies {
    static int findContentChildren(int[] g, int[] s) {
        int[] a = g.clone(), b = s.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        int child = 0;
        for (int i = 0; i < b.length && child < a.length; i++) if (b[i] >= a[child]) child++;
        return child;
    }

    public static void main(String[] args) {
        check(findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}), 1);
        check(findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}), 2);
        check(findContentChildren(new int[]{10, 9, 8, 7}, new int[]{5, 6, 7, 8}), 2);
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

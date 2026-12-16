/*
 * Problem   : Linear Search
 * Sheets    : Striver A2Z #45 (Step 3.1: Easy)
 * Practice  : https://takeuforward.org/data-structure/linear-search-in-c/
 *
 * QUESTION
 * Return the first index of x in the array, or -1 if it is not present.
 *
 * APPROACH
 * Check each element from left to right.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q015_LinearSearch.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_LinearSearch {
    static int search(int[] a, int x) {
        for (int i = 0; i < a.length; i++) if (a[i] == x) return i;
        return -1;
    }

    public static void main(String[] args) {
        check(search(new int[]{1, 2, 3, 4, 5}, 3), 2);
        check(search(new int[]{5, 4, 3, 2, 1}, 6), -1);
        check(search(new int[]{7, 7}, 7), 0);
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

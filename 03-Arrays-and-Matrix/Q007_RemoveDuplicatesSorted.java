/*
 * Problem   : Remove duplicates from Sorted array
 * Sheets    : Striver A2Z #41 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 *
 * QUESTION
 * Remove duplicates from a sorted array in place so each value appears once; return the number of unique elements k (the first k slots hold them).
 *
 * APPROACH
 * Two pointers: i marks the last unique value; scan j, and whenever a[j] differs from a[i], move it to a[++i]. A HashSet works too but costs O(n) space.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q007_RemoveDuplicatesSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_RemoveDuplicatesSorted {
    static int removeDuplicates(int[] a) {
        if (a.length == 0) return 0;
        int i = 0;
        for (int j = 1; j < a.length; j++) if (a[j] != a[i]) a[++i] = a[j];
        return i + 1;
    }

    public static void main(String[] args) {
        int[] a = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = removeDuplicates(a);
        check(k, 5);
        check(Arrays.copyOf(a, k), new int[]{0, 1, 2, 3, 4});
        check(removeDuplicates(new int[]{1, 1, 2}), 2);
        check(removeDuplicates(new int[]{}), 0);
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

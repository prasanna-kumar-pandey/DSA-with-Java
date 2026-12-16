/*
 * Problem   : Largest Element in an Array
 * Sheets    : Striver A2Z #38 (Step 3.1: Easy)
 * Practice  : https://takeuforward.org/data-structure/find-the-largest-element-in-an-array/
 *
 * QUESTION
 * Return the largest element of an array.
 *
 * APPROACH
 * Sorting and taking the last element costs O(n log n). One pass keeping the running maximum is O(n).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q001_LargestElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_LargestElement {
    static int largest(int[] a) {
        int max = a[0];
        for (int x : a) if (x > max) max = x;
        return max;
    }

    public static void main(String[] args) {
        check(largest(new int[]{3, 2, 1, 5, 2}), 5);
        check(largest(new int[]{8, 10, 5, 7, 9}), 10);
        check(largest(new int[]{-4, -9, -1}), -1);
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

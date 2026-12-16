/*
 * Problem   : Sort an array of 0's 1's and 2's
 * Sheets    : Striver A2Z #53 (Step 3.2: Medium) · Love Babbar 450 #4 (Array)
 * Practice  : https://leetcode.com/problems/sort-colors/
 *
 * QUESTION
 * Sort an array containing only 0s, 1s and 2s in one pass without a sorting function.
 *
 * APPROACH
 * Dutch National Flag: low, mid, high pointers. [0, low) are 0s, [low, mid) are 1s, (high, n-1] are 2s. If a[mid] is 0 swap with low and move both; if 1 move mid; if 2 swap with high and move high only (the swapped value is not checked yet). Counting 0/1/2 and rewriting also works in two passes.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q031_SortZeroOneTwo.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_SortZeroOneTwo {
    static void sortColors(int[] a) {
        int low = 0, mid = 0, high = a.length - 1;
        while (mid <= high) {
            if (a[mid] == 0) { int t = a[low]; a[low] = a[mid]; a[mid] = t; low++; mid++; }
            else if (a[mid] == 1) mid++;
            else { int t = a[mid]; a[mid] = a[high]; a[high] = t; high--; }
        }
    }

    public static void main(String[] args) {
        int[] a = {2, 0, 2, 1, 1, 0};
        sortColors(a);
        check(a, new int[]{0, 0, 1, 1, 2, 2});
        int[] b = {0, 2, 1, 2, 0};
        sortColors(b);
        check(b, new int[]{0, 0, 1, 2, 2});
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int[] x = r.ints(r.nextInt(30), 0, 3).toArray(), y = x.clone();
            sortColors(x);
            Arrays.sort(y);
            if (!Arrays.equals(x, y)) throw new AssertionError();
        }
        System.out.println("  200 random arrays sorted correctly   [OK]");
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

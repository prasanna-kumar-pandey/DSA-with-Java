/*
 * Problem   : Search Insert Position
 * Sheets    : Striver A2Z #80 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/search-insert-position/
 *
 * QUESTION
 * Return the index of target in a sorted array, or the index where it would be inserted to keep the order.
 *
 * APPROACH
 * This is exactly the lower bound of target.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q007_SearchInsertPosition.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_SearchInsertPosition {
    static int searchInsert(int[] a, int target) {
        int lo = 0, hi = a.length - 1, ans = a.length;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] >= target) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(searchInsert(new int[]{1, 3, 5, 6}, 5), 2);
        check(searchInsert(new int[]{1, 3, 5, 6}, 2), 1);
        check(searchInsert(new int[]{1, 3, 5, 6}, 7), 4);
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

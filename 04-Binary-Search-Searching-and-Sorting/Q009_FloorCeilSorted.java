/*
 * Problem   : Floor/Ceil in Sorted Array
 * Sheets    : Striver A2Z #81 (Step 4.1: Learning BS on 1D Arrays)
 *
 * QUESTION
 * In a sorted array find the floor of x (largest element ≤ x) and the ceil (smallest element ≥ x); -1 when it does not exist.
 *
 * APPROACH
 * Two binary searches: for the floor, when a[mid] ≤ x store it and go right; for the ceil (= value at the lower bound), when a[mid] ≥ x store it and go left.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q009_FloorCeilSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_FloorCeilSorted {
    static int[] floorCeil(int[] a, int x) {
        int floor = -1, ceil = -1, lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] <= x) { floor = a[mid]; lo = mid + 1; } else hi = mid - 1;
        }
        lo = 0;
        hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] >= x) { ceil = a[mid]; hi = mid - 1; } else lo = mid + 1;
        }
        return new int[]{floor, ceil};
    }

    public static void main(String[] args) {
        int[] a = {3, 4, 4, 7, 8, 10};
        check(floorCeil(a, 5), new int[]{4, 7});
        check(floorCeil(a, 8), new int[]{8, 8});
        check(floorCeil(a, 2), new int[]{-1, 3});
        check(floorCeil(a, 11), new int[]{10, -1});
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

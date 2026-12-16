/*
 * Problem   : Implement Upper Bound
 * Sheets    : Striver A2Z #79 (Step 4.1: Learning BS on 1D Arrays)
 *
 * QUESTION
 * Upper bound: the smallest index i with a[i] > x in a sorted array (n if none).
 *
 * APPROACH
 * Same as lower bound with a strict comparison.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q005_UpperBound.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_UpperBound {
    static int upperBound(int[] a, int x) {
        int lo = 0, hi = a.length - 1, ans = a.length;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] > x) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 3, 5};
        check(upperBound(a, 2), 3);
        check(upperBound(a, 3), 5);
        check(upperBound(a, 5), 6);
        check(upperBound(a, 0), 0);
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

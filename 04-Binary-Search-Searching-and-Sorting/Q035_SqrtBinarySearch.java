/*
 * Problem   : Find square root of a number in log n
 * Sheets    : Striver A2Z #94 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #93 (Searching & Sorting)
 *
 * QUESTION
 * Return ⌊√n⌋ for a non-negative integer n without using a sqrt function.
 *
 * APPROACH
 * Binary search on the answer in [0, n]: mid works if mid·mid ≤ n (use long). The last working mid is the answer.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q035_SqrtBinarySearch.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_SqrtBinarySearch {
    static int floorSqrt(long n) {
        long lo = 0, hi = n, ans = 0;
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            if (mid * mid <= n) { ans = mid; lo = mid + 1; } else hi = mid - 1;
        }
        return (int) ans;
    }

    public static void main(String[] args) {
        check(floorSqrt(28), 5);
        check(floorSqrt(36), 6);
        check(floorSqrt(0), 0);
        check(floorSqrt(2147483647L), 46340);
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

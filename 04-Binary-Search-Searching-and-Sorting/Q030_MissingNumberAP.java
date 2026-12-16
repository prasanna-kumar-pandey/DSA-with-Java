/*
 * Problem   : Missing Number in AP
 * Sheets    : Love Babbar 450 #117 (Searching & Sorting)
 *
 * QUESTION
 * A sorted arithmetic progression has exactly one missing term (not the first or last). Find it.
 *
 * APPROACH
 * The common difference is d = (last − first) / n. Binary search for the first index where a[i] ≠ first + i·d; the missing term is first + i·d.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q030_MissingNumberAP.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_MissingNumberAP {
    static int findMissing(int[] a) {
        int n = a.length, d = (a[n - 1] - a[0]) / n;
        int lo = 0, hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] == a[0] + mid * d) lo = mid + 1; else hi = mid;
        }
        return a[0] + lo * d;
    }

    public static void main(String[] args) {
        check(findMissing(new int[]{2, 4, 8, 10, 12, 14}), 6);
        check(findMissing(new int[]{1, 6, 11, 16, 21, 31}), 26);
        check(findMissing(new int[]{30, 20, 0}), 10);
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

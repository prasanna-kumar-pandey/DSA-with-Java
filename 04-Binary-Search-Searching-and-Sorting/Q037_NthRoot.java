/*
 * Problem   : Find the Nth root of a number using binary search
 * Sheets    : Striver A2Z #95 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://takeuforward.org/data-structure/nth-root-of-a-number-using-binary-search/
 *
 * QUESTION
 * Return the integer m^(1/n) if it is a whole number, otherwise -1.
 *
 * APPROACH
 * Binary search x in [1, m]; compute x^n with early exit as soon as it exceeds m (avoids overflow). Equal → answer; less → go right; more → go left.
 *
 * COMPLEXITY: Time O(n log m), Space O(1)
 *
 * Run: java Q037_NthRoot.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_NthRoot {
    static int compare(long x, int n, long m) {           // 1 if x^n > m, 0 if equal, -1 if smaller
        long p = 1;
        for (int i = 0; i < n; i++) {
            if (p > m / x) return 1;                          // p * x would exceed m (checked before multiplying: no overflow)
            p *= x;
        }
        return p == m ? 0 : -1;
    }

    static int nthRoot(int n, long m) {
        long lo = 1, hi = m;
        while (lo <= hi) {
            long mid = (lo + hi) / 2;
            int c = compare(mid, n, m);
            if (c == 0) return (int) mid;
            if (c < 0) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        check(nthRoot(3, 27), 3);
        check(nthRoot(4, 69), -1);
        check(nthRoot(2, 1_000_000_000_000L), 1_000_000);
        check(nthRoot(1, 14), 14);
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

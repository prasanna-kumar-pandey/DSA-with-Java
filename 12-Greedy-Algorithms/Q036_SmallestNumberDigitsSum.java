/*
 * Problem   : Find smallest number with given number of digits and sum of digits
 * Sheets    : Love Babbar 450 #251 (Greedy)
 *
 * QUESTION
 * Find the smallest number with d digits whose digits sum to s (-1 if impossible).
 *
 * APPROACH
 * Fill from the last digit: put 9s at the end while the remaining sum allows, keeping at least 1 for the first digit.
 *
 * COMPLEXITY: Time O(d), Space O(d)
 *
 * Run: java Q036_SmallestNumberDigitsSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_SmallestNumberDigitsSum {
    static String smallestNumber(int s, int d) {
        if (s > 9 * d || (s == 0 && d > 1)) return "-1";
        char[] res = new char[d];
        s -= 1;                                     // reserve 1 for the leading digit
        for (int i = d - 1; i > 0; i--) {
            int dig = Math.min(9, s);
            res[i] = (char) ('0' + dig);
            s -= dig;
        }
        res[0] = (char) ('0' + s + 1);
        return new String(res);
    }

    public static void main(String[] args) {
        check(smallestNumber(9, 2), "18");
        check(smallestNumber(20, 3), "299");
        check(smallestNumber(100, 2), "-1");
        check(smallestNumber(1, 3), "100");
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

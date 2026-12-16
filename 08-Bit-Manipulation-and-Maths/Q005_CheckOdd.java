/*
 * Problem   : Check if a number is odd or not
 * Sheets    : Striver A2Z #181 (Step 8.1: Learn Bit Manipulation)
 *
 * QUESTION
 * Check whether a number is odd using bits.
 *
 * APPROACH
 * The last bit of an odd number is 1: (n & 1) == 1. Works for negatives too, unlike n % 2 == 1 (which is -1 for negative odd numbers in Java).
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q005_CheckOdd.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_CheckOdd {
    static boolean isOdd(int n) { return (n & 1) == 1; }

    public static void main(String[] args) {
        check(isOdd(7), true);
        check(isOdd(10), false);
        check(isOdd(-3), true);
        check(-3 % 2 == 1, false);                       // the classic % trap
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

/*
 * Problem   : Check if the i-th bit is set or not
 * Sheets    : Striver A2Z #180 (Step 8.1: Learn Bit Manipulation)
 *
 * QUESTION
 * Check whether the i-th bit (0-based from the right) of n is set; also set, clear and toggle it.
 *
 * APPROACH
 * Shift a 1 to position i and use &, |, & ~ and ^.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q003_CheckIthBit.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_CheckIthBit {
    static boolean isSet(int n, int i) { return ((n >> i) & 1) == 1; }
    static int set(int n, int i) { return n | (1 << i); }
    static int clear(int n, int i) { return n & ~(1 << i); }
    static int toggle(int n, int i) { return n ^ (1 << i); }

    public static void main(String[] args) {
        check(isSet(13, 2), true);                       // 1101
        check(isSet(13, 1), false);
        check(set(9, 2), 13);
        check(clear(13, 3), 5);
        check(toggle(13, 0), 12);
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

/*
 * Problem   : Swap two numbers
 * Sheets    : Striver A2Z #185 (Step 8.1: Learn Bit Manipulation)
 *
 * QUESTION
 * Swap two numbers without a temporary variable.
 *
 * APPROACH
 * a = a ^ b; b = a ^ b (gives the original a); a = a ^ b (gives the original b). (Do not use it when a and b are the same memory location.)
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q009_SwapWithXor.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_SwapWithXor {
    static int[] swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        return new int[]{a, b};
    }

    public static void main(String[] args) {
        check(swap(5, 6), new int[]{6, 5});
        check(swap(-3, 100), new int[]{100, -3});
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

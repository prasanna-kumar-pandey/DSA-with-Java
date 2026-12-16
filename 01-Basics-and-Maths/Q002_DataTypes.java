/*
 * Problem   : Data Types
 * Sheets    : Striver A2Z #2 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Know Java's primitive types, their sizes and ranges, and the overflow traps that cause wrong answers in DSA problems.
 *
 * APPROACH
 * `int` is 32-bit (about ±2.1×10⁹); `long` is 64-bit (about ±9.2×10¹⁸). The product of two ints overflows silently, so cast one operand to `long` first. Use `Integer.MAX_VALUE` as infinity in min-problems. `char` is a 16-bit unsigned number, so `'a' + 1` is 98. Compare `Integer` objects with `.equals`, never `==` (only -128..127 are cached).
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q002_DataTypes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_DataTypes {
    public static void main(String[] args) {
        System.out.println("byte " + Byte.MIN_VALUE + ".." + Byte.MAX_VALUE + ", short " + Short.MAX_VALUE + ", int " + Integer.MAX_VALUE + ", long " + Long.MAX_VALUE);
        int a = 100_000, b = 100_000;
        check(a * b, 1410065408);                    // overflow! the real answer is 10^10
        check((long) a * b, 10_000_000_000L);         // cast first
        check(Integer.MAX_VALUE + 1, Integer.MIN_VALUE);
        check('a' + 1, 98);
        check((char) ('a' + 1), 'b');
        check(7 / 2, 3);
        check(7 / 2.0, 3.5);
        check(-7 / 2, -3);                            // integer division rounds toward zero
        check(Math.floorDiv(-7, 2), -4);
        check(-7 % 3, -1);
        check(Math.floorMod(-7, 3), 2);
        Integer x = 1000, y = 1000;
        check(x.equals(y), true);
        check(0.1 + 0.2 == 0.3, false);              // never compare doubles with ==
        check(Math.abs(0.1 + 0.2 - 0.3) < 1e-9, true);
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

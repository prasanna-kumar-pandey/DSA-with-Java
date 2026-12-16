/*
 * Problem   : Copy set bits in a range
 * Sheets    : Love Babbar 450 #445 (Bit Manipulation)
 *
 * QUESTION
 * Copy the set bits of y in the bit range [l, r] (1-based, from the least significant bit) into x.
 *
 * APPROACH
 * Build a mask with ones exactly in positions l..r: ((1 << (r − l + 1)) − 1) << (l − 1). Then x | (y & mask).
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q002_CopySetBitsRange.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_CopySetBitsRange {
    static int setSetBit(int x, int y, int l, int r) {
        int mask = ((1 << (r - l + 1)) - 1) << (l - 1);
        return x | (y & mask);
    }

    public static void main(String[] args) {
        check(setSetBit(44, 3, 1, 5), 47);
        check(setSetBit(16, 2, 1, 3), 18);
        check(setSetBit(10, 13, 2, 3), 14);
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

/*
 * Problem   : Count number of bits to be flipped to convert A to B
 * Sheets    : Striver A2Z #187 (Step 8.2: Interview Problems) · Love Babbar 450 #441 (Bit Manipulation)
 * Practice  : https://leetcode.com/problems/minimum-bit-flips-to-convert-number/
 *
 * QUESTION
 * Count the bits that must be flipped to convert a into b.
 *
 * APPROACH
 * Bits that differ are exactly the set bits of a ^ b; count them.
 *
 * COMPLEXITY: O(number of bits)
 *
 * Run: java Q011_MinBitFlips.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_MinBitFlips {
    static int minFlips(int a, int b) { return Integer.bitCount(a ^ b); }

    public static void main(String[] args) {
        check(minFlips(10, 7), 3);                     // 1010 vs 0111
        check(minFlips(3, 4), 3);
        check(minFlips(20, 20), 0);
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

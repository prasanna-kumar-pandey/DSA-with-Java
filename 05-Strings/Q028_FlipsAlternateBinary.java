/*
 * Problem   : Number of flips to make binary string alternate
 * Sheets    : Love Babbar 450 #74 (String)
 *
 * QUESTION
 * Minimum flips to make a binary string alternate (0101… or 1010…).
 *
 * APPROACH
 * Count mismatches against "0101…"; the other pattern needs n − that many flips. Return the smaller.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q028_FlipsAlternateBinary.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_FlipsAlternateBinary {
    static int minFlips(String s) {
        int startZero = 0;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) - '0' != i % 2) startZero++;
        return Math.min(startZero, s.length() - startZero);
    }

    public static void main(String[] args) {
        check(minFlips("0001010111"), 2);
        check(minFlips("001"), 1);
        check(minFlips("0101"), 0);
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

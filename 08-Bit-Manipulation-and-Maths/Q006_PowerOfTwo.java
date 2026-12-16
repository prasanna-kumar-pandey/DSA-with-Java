/*
 * Problem   : Check if a number is power of 2 or not
 * Sheets    : Striver A2Z #182 (Step 8.1: Learn Bit Manipulation) · Love Babbar 450 #443 (Bit Manipulation) · Love Babbar 450 #444 (Bit Manipulation)
 * Practice  : https://leetcode.com/problems/power-of-two/
 *
 * QUESTION
 * Check whether n is a power of two; and (Love Babbar) if n has exactly one set bit, return that bit's 1-based position, else -1.
 *
 * APPROACH
 * A power of two has exactly one set bit, so n & (n - 1) removes it and gives 0. Position: count trailing zeros + 1.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q006_PowerOfTwo.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_PowerOfTwo {
    static boolean isPowerOfTwo(int n) { return n > 0 && (n & (n - 1)) == 0; }

    static int onlySetBitPosition(int n) {
        if (!isPowerOfTwo(n)) return -1;
        return Integer.numberOfTrailingZeros(n) + 1;
    }

    public static void main(String[] args) {
        check(isPowerOfTwo(1), true);
        check(isPowerOfTwo(16), true);
        check(isPowerOfTwo(3), false);
        check(isPowerOfTwo(-16), false);
        check(onlySetBitPosition(8), 4);
        check(onlySetBitPosition(5), -1);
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

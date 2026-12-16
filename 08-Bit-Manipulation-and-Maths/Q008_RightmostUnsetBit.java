/*
 * Problem   : Set/Unset the rightmost unset bit
 * Sheets    : Striver A2Z #184 (Step 8.1: Learn Bit Manipulation)
 *
 * QUESTION
 * Set the rightmost unset (0) bit of n; also unset the rightmost set bit.
 *
 * APPROACH
 * n | (n + 1) sets the lowest 0 bit (adding 1 turns it to 1 and clears the 1s below it, which the OR restores). n & (n - 1) clears the lowest 1 bit.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q008_RightmostUnsetBit.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_RightmostUnsetBit {
    static int setRightmostUnset(int n) { return n | (n + 1); }
    static int unsetRightmostSet(int n) { return n & (n - 1); }

    public static void main(String[] args) {
        check(setRightmostUnset(10), 11);               // 1010 -> 1011
        check(setRightmostUnset(7), 15);                // 0111 -> 1111
        check(setRightmostUnset(11), 15);               // 1011 -> 1111
        check(unsetRightmostSet(12), 8);                // 1100 -> 1000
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

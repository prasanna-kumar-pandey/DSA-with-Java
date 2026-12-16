/*
 * Problem   : Find the two numbers appearing odd number of times
 * Sheets    : Striver A2Z #191 (Step 8.2: Interview Problems) · Love Babbar 450 #440 (Bit Manipulation)
 *
 * QUESTION
 * Two numbers occur an odd number of times (or once) and all others an even number of times (or twice). Find the two numbers (larger first).
 *
 * APPROACH
 * XOR everything to get x = a ^ b (non-zero). Its lowest set bit separates a from b; XOR the elements with that bit set into one bucket and the rest into another — each bucket yields one number.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q015_TwoOddOccurring.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_TwoOddOccurring {
    static int[] twoOdd(int[] a) {
        int x = 0;
        for (int v : a) x ^= v;
        int bit = x & -x;
        int p = 0, q = 0;
        for (int v : a) if ((v & bit) != 0) p ^= v; else q ^= v;
        return new int[]{Math.max(p, q), Math.min(p, q)};
    }

    public static void main(String[] args) {
        check(twoOdd(new int[]{4, 2, 4, 5, 2, 3, 3, 1}), new int[]{5, 1});
        check(twoOdd(new int[]{1, 2, 3, 2, 1, 4}), new int[]{4, 3});
        check(twoOdd(new int[]{2, 1, 3, 2}), new int[]{3, 1});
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

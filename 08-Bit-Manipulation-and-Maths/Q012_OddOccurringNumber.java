/*
 * Problem   : Find the number that appears odd number of times
 * Sheets    : Striver A2Z #188 (Step 8.2: Interview Problems)
 * Practice  : https://leetcode.com/problems/single-number/
 *
 * QUESTION
 * Every number occurs an even number of times except one that occurs an odd number of times. Find it.
 *
 * APPROACH
 * XOR of all elements: even occurrences cancel to 0.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q012_OddOccurringNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_OddOccurringNumber {
    static int oddOne(int[] a) { int x = 0; for (int v : a) x ^= v; return x; }

    public static void main(String[] args) {
        check(oddOne(new int[]{1, 2, 3, 2, 3, 1, 3}), 3);
        check(oddOne(new int[]{4, 4, 7}), 7);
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

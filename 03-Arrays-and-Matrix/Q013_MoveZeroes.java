/*
 * Problem   : Move Zeros to end
 * Sheets    : Striver A2Z #44 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/move-zeroes/
 *
 * QUESTION
 * Move all zeroes to the end of the array while keeping the relative order of the other elements, in place.
 *
 * APPROACH
 * Pointer j marks where the next non-zero goes. Scan i; whenever a[i] ≠ 0 swap it with a[j] and advance j.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q013_MoveZeroes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_MoveZeroes {
    static void moveZeroes(int[] a) {
        int j = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != 0) {
                int t = a[i]; a[i] = a[j]; a[j] = t;
                j++;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {0, 1, 0, 3, 12};
        moveZeroes(a);
        check(a, new int[]{1, 3, 12, 0, 0});
        int[] b = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};
        moveZeroes(b);
        check(b, new int[]{1, 2, 3, 2, 4, 5, 1, 0, 0, 0});
        int[] c = {0};
        moveZeroes(c);
        check(c, new int[]{0});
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

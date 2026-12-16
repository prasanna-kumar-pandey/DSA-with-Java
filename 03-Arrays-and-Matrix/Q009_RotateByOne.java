/*
 * Problem   : Left Rotate an array by one place
 * Sheets    : Striver A2Z #42 (Step 3.1: Easy) · Love Babbar 450 #7 (Array)
 * Practice  : https://leetcode.com/problems/rotate-array/
 *
 * QUESTION
 * Rotate an array by one place: left rotation moves every element one step left and the first element to the end; right (cyclic) rotation moves the last element to the front.
 *
 * APPROACH
 * Left: save a[0], shift a[1..n-1] left, put the saved value at the end. Right: save the last, shift right, put it at the front.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q009_RotateByOne.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_RotateByOne {
    static void rotateLeftByOne(int[] a) {
        if (a.length == 0) return;
        int first = a[0];
        for (int i = 1; i < a.length; i++) a[i - 1] = a[i];
        a[a.length - 1] = first;
    }

    static void rotateRightByOne(int[] a) {
        if (a.length == 0) return;
        int last = a[a.length - 1];
        for (int i = a.length - 1; i > 0; i--) a[i] = a[i - 1];
        a[0] = last;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        rotateLeftByOne(a);
        check(a, new int[]{2, 3, 4, 5, 1});
        int[] b = {1, 2, 3, 4, 5};
        rotateRightByOne(b);
        check(b, new int[]{5, 1, 2, 3, 4});
        int[] c = {9};
        rotateLeftByOne(c);
        check(c, new int[]{9});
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

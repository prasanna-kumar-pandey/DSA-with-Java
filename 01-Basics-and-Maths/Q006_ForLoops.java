/*
 * Problem   : For loops
 * Sheets    : Striver A2Z #6 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Use for loops to print a multiplication table and to sum the even numbers from 1 to n.
 *
 * APPROACH
 * A `for` loop has init; condition; update. Use it when the number of iterations is known. The enhanced for (`for (int x : arr)`) walks over every element.
 *
 * COMPLEXITY: O(n)
 *
 * Run: java Q006_ForLoops.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_ForLoops {
    static String table(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 10; i++) sb.append(n * i).append(i < 10 ? "," : "");
        return sb.toString();
    }

    static long sumEven(int n) {
        long s = 0;
        for (int i = 2; i <= n; i += 2) s += i;
        return s;
    }

    public static void main(String[] args) {
        check(table(7), "7,14,21,28,35,42,49,56,63,70");
        check(sumEven(10), 30L);
        check(sumEven(100_000), 2_500_050_000L);
        int[] a = {3, 1, 4, 1, 5};
        int max = Integer.MIN_VALUE;
        for (int x : a) max = Math.max(max, x);
        check(max, 5);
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

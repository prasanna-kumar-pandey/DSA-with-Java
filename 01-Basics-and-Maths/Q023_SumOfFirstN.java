/*
 * Problem   : Sum of first N numbers
 * Sheets    : Striver A2Z #23 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/data-structure/sum-of-first-n-natural-numbers/
 *
 * QUESTION
 * Find the sum 1 + 2 + … + n using recursion — in the parameterised way and the functional way.
 *
 * APPROACH
 * Parameterised: carry the running sum as an argument, sum(i, acc) → sum(i - 1, acc + i). Functional: return n + sum(n - 1), with sum(0) = 0. Check against the formula n(n + 1)/2.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q023_SumOfFirstN.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_SumOfFirstN {
    static long parameterised(int i, long acc) {
        if (i < 1) return acc;
        return parameterised(i - 1, acc + i);
    }

    static long functional(int n) {
        if (n == 0) return 0;
        return n + functional(n - 1);
    }

    public static void main(String[] args) {
        check(parameterised(5, 0), 15L);
        check(functional(5), 15L);
        check(functional(10_000), 10_000L * 10_001 / 2);
        check(functional(0), 0L);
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

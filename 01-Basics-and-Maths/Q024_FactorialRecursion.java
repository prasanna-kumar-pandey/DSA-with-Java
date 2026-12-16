/*
 * Problem   : Factorial of N numbers
 * Sheets    : Striver A2Z #24 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/data-structure/factorial-of-a-number-iterative-and-recursive/
 *
 * QUESTION
 * Compute n! recursively, and list all factorials that are ≤ a given limit.
 *
 * APPROACH
 * n! = n × (n - 1)!, with 0! = 1. Use `long`: 20! is the largest factorial that fits; 21! overflows.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q024_FactorialRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_FactorialRecursion {
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static List<Long> factorialsUpTo(long limit) {
        List<Long> out = new ArrayList<>();
        for (int i = 1; factorial(i) <= limit; i++) out.add(factorial(i));
        return out;
    }

    public static void main(String[] args) {
        check(factorial(0), 1L);
        check(factorial(5), 120L);
        check(factorial(20), 2432902008176640000L);
        check(factorialsUpTo(100), List.of(1L, 2L, 6L, 24L));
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

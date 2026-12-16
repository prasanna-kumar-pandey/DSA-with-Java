/*
 * Problem   : Calculate square of a number without using *, / and pow()
 * Sheets    : Love Babbar 450 #447 (Bit Manipulation)
 *
 * QUESTION
 * Compute n² without using *, / or pow().
 *
 * APPROACH
 * With m = n >> 1: if n is even, n² = 4·m² = (square(m) << 2); if n is odd, n² = 4·m² + 4·m + 1 = (square(m) << 2) + (m << 2) + 1. Recursion on m halves n each time.
 *
 * COMPLEXITY: Time O(log n), Space O(log n)
 *
 * Run: java Q004_SquareWithoutMultiply.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_SquareWithoutMultiply {
    static long square(long n) {
        if (n < 0) n = -n;
        if (n == 0) return 0;
        long m = n >> 1;
        return (n & 1) == 0 ? square(m) << 2 : (square(m) << 2) + (m << 2) + 1;
    }

    public static void main(String[] args) {
        check(square(5), 25L);
        check(square(-4), 16L);
        for (long i = -1000; i <= 1000; i++) if (square(i) != i * i) throw new AssertionError(i);
        System.out.println("  squares of -1000..1000 are all correct   [OK]");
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

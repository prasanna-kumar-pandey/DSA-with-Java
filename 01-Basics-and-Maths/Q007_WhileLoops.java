/*
 * Problem   : While loops
 * Sheets    : Striver A2Z #7 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Use while and do-while loops: count how many times a number can be halved until it becomes 1, and find the first power of 2 greater than a given number.
 *
 * APPROACH
 * `while` checks the condition first (may run zero times); `do-while` runs at least once. Use them when the number of iterations is not known in advance.
 *
 * COMPLEXITY: O(log n)
 *
 * Run: java Q007_WhileLoops.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_WhileLoops {
    static int halvings(int n) {
        int steps = 0;
        while (n > 1) {
            n /= 2;
            steps++;
        }
        return steps;
    }

    static int nextPowerOfTwo(int n) {
        int p = 1;
        do {
            p *= 2;
        } while (p <= n);
        return p;
    }

    public static void main(String[] args) {
        check(halvings(1), 0);
        check(halvings(1024), 10);
        check(halvings(1000), 9);
        check(nextPowerOfTwo(0), 2);
        check(nextPowerOfTwo(100), 128);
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

/*
 * Problem   : Understand recursion by print something N times
 * Sheets    : Striver A2Z #19 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/recursion/introduction-to-recursion-understand-recursion-by-printing-something-n-times/
 *
 * QUESTION
 * Understand recursion by printing something n times, and see what happens without a base case.
 *
 * APPROACH
 * `print(count, n)` prints and calls `print(count + 1, n)`; it stops when count > n (base case). Without a base case, calls never end until the stack overflows — which we catch here to demonstrate.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q019_RecursionBasics.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_RecursionBasics {
    static void print(int count, int n, List<String> out) {
        if (count > n) return;                 // base case
        out.add("Hello " + count);
        print(count + 1, n, out);              // smaller problem: one print fewer left
    }

    static int depth = 0;
    static void noBaseCase() { depth++; noBaseCase(); }

    public static void main(String[] args) {
        List<String> out = new ArrayList<>();
        print(1, 3, out);
        check(out, List.of("Hello 1", "Hello 2", "Hello 3"));
        try {
            noBaseCase();
        } catch (StackOverflowError e) {
            System.out.println("  without a base case the stack overflowed after " + (depth > 1000 ? "thousands of" : "a few") + " calls   [OK]");
        }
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

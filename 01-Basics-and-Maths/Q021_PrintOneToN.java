/*
 * Problem   : Print 1 to N using recursion
 * Sheets    : Striver A2Z #21 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/recursion/print-1-to-n-using-recursion/
 *
 * QUESTION
 * Print the numbers 1 to n using recursion — once by going forward, and once by **backtracking** (printing after the recursive call).
 *
 * APPROACH
 * Forward: print i, then recurse with i + 1. Backtracking: recurse with n - 1 first, then print n — the prints happen while the calls return, so they come out in increasing order.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q021_PrintOneToN.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_PrintOneToN {
    static void forward(int i, int n, List<Integer> out) {
        if (i > n) return;
        out.add(i);
        forward(i + 1, n, out);
    }

    static void backtrack(int n, List<Integer> out) {
        if (n == 0) return;
        backtrack(n - 1, out);
        out.add(n);                            // printed on the way back
    }

    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
        forward(1, 5, a);
        backtrack(5, b);
        check(a, List.of(1, 2, 3, 4, 5));
        check(b, List.of(1, 2, 3, 4, 5));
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

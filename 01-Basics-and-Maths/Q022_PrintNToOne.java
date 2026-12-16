/*
 * Problem   : Print N to 1 using recursion
 * Sheets    : Striver A2Z #22 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/recursion/print-n-to-1-using-recursion/
 *
 * QUESTION
 * Print the numbers from n down to 1 using recursion, both directly and by backtracking.
 *
 * APPROACH
 * Direct: print n then recurse with n - 1. Backtracking: f(i, n) recurses with i + 1 first and prints i afterwards, so the largest is printed first.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q022_PrintNToOne.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_PrintNToOne {
    static void direct(int n, List<Integer> out) {
        if (n == 0) return;
        out.add(n);
        direct(n - 1, out);
    }

    static void backtrack(int i, int n, List<Integer> out) {
        if (i > n) return;
        backtrack(i + 1, n, out);
        out.add(i);
    }

    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(), b = new ArrayList<>();
        direct(5, a);
        backtrack(1, 5, b);
        check(a, List.of(5, 4, 3, 2, 1));
        check(b, List.of(5, 4, 3, 2, 1));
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

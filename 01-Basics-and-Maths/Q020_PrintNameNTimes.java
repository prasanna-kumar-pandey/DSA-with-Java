/*
 * Problem   : Print name N times using recursion
 * Sheets    : Striver A2Z #20 (Step 1.5: Learn Basic Recursion)
 * Practice  : https://takeuforward.org/recursion/print-name-n-times-using-recursion/
 *
 * QUESTION
 * Print a name n times using recursion (no loops).
 *
 * APPROACH
 * f(i, n): if i > n stop; print the name; call f(i + 1, n).
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q020_PrintNameNTimes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_PrintNameNTimes {
    static void printName(String name, int i, int n, StringBuilder out) {
        if (i > n) return;
        out.append(name).append(';');
        printName(name, i + 1, n, out);
    }

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        printName("Riya", 1, 4, sb);
        check(sb.toString(), "Riya;Riya;Riya;Riya;");
        sb.setLength(0);
        printName("Riya", 1, 0, sb);
        check(sb.toString(), "");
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

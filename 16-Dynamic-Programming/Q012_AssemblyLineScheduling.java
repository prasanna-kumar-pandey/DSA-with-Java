/*
 * Problem   : Assembly Line SchedulingProblem
 * Sheets    : Love Babbar 450 #389 (Dynamic Programming)
 *
 * QUESTION
 * A car passes n stations, each on line 1 or line 2. a[l][i] is the time at station i of line l, t[l][i] the time to switch to the other line before station i, e[l] and x[l] the entry and exit times. Minimise the total time.
 *
 * APPROACH
 * f1 = best time to finish station i on line 1 = a[0][i] + min(f1, f2 + t[1][i]); symmetric for line 2. Add exit times at the end.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q012_AssemblyLineScheduling.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_AssemblyLineScheduling {
    static int carAssembly(int[][] a, int[][] t, int[] e, int[] x) {
        int f1 = e[0] + a[0][0], f2 = e[1] + a[1][0];
        for (int i = 1; i < a[0].length; i++) {
            int n1 = a[0][i] + Math.min(f1, f2 + t[1][i]);
            int n2 = a[1][i] + Math.min(f2, f1 + t[0][i]);
            f1 = n1; f2 = n2;
        }
        return Math.min(f1 + x[0], f2 + x[1]);
    }

    public static void main(String[] args) {
        int[][] a = {{4, 5, 3, 2}, {2, 10, 1, 4}}, t = {{0, 7, 4, 5}, {0, 9, 2, 8}};
        check(carAssembly(a, t, new int[]{10, 12}, new int[]{18, 7}), 35);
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

/*
 * Problem   : Optimum location of point to minimize total distance
 * Sheets    : Love Babbar 450 #95 (Searching & Sorting)
 *
 * QUESTION
 * Find the point on the line ax + by + c = 0 that minimises the sum of Euclidean distances to the given points, and return that minimum sum.
 *
 * APPROACH
 * Parametrise the line by x (y = −(ax + c)/b). The total distance is a convex function of x, so ternary search on x finds its minimum.
 *
 * COMPLEXITY: Time O(n · iterations), Space O(1)
 *
 * Run: java Q004_OptimumLocationPoint.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_OptimumLocationPoint {
    static double total(double x, int a, int b, int c, int[][] pts) {
        double y = -(a * x + c) / b, s = 0;
        for (int[] p : pts) s += Math.hypot(p[0] - x, p[1] - y);
        return s;
    }

    static double minDistance(int a, int b, int c, int[][] pts) {
        double lo = -1e6, hi = 1e6;
        for (int it = 0; it < 200; it++) {
            double m1 = lo + (hi - lo) / 3, m2 = hi - (hi - lo) / 3;
            if (total(m1, a, b, c, pts) < total(m2, a, b, c, pts)) hi = m2; else lo = m1;
        }
        return total((lo + hi) / 2, a, b, c, pts);
    }

    public static void main(String[] args) {
        int[][] pts = {{-3, -2}, {-1, 0}, {-1, 2}, {1, 2}, {3, 4}};
        double best = minDistance(1, -1, -3, pts);
        check(Math.abs(best - 20.7652) < 1e-3, true);
        double sampled = Double.MAX_VALUE;
        for (double x = -20; x <= 20; x += 0.001) sampled = Math.min(sampled, total(x, 1, -1, -3, pts));
        check(best <= sampled + 1e-9, true);
        System.out.printf("  minimum total distance = %.4f%n", best);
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

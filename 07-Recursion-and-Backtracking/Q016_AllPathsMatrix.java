/*
 * Problem   : Print all possible paths from top left to bottom right of a mXn matrix
 * Sheets    : Love Babbar 450 #270 (BackTracking)
 *
 * QUESTION
 * Print all paths from the top-left to the bottom-right of an m×n matrix moving only down or right.
 *
 * APPROACH
 * Recursion appending the current cell; at the bottom-right corner record the path; otherwise go down, then right, and backtrack.
 *
 * COMPLEXITY: Time O(C(m+n−2, m−1) · (m+n)), Space O(m+n)
 *
 * Run: java Q016_AllPathsMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_AllPathsMatrix {
    static void paths(int[][] m, int r, int c, List<Integer> cur, List<List<Integer>> out) {
        cur.add(m[r][c]);
        if (r == m.length - 1 && c == m[0].length - 1) out.add(new ArrayList<>(cur));
        else {
            if (r + 1 < m.length) paths(m, r + 1, c, cur, out);
            if (c + 1 < m[0].length) paths(m, r, c + 1, cur, out);
        }
        cur.remove(cur.size() - 1);
    }

    public static void main(String[] args) {
        List<List<Integer>> out = new ArrayList<>();
        paths(new int[][]{{1, 2, 3}, {4, 5, 6}}, 0, 0, new ArrayList<>(), out);
        check(out, List.of(List.of(1, 4, 5, 6), List.of(1, 2, 5, 6), List.of(1, 2, 3, 6)));
        out.clear();
        paths(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 0, 0, new ArrayList<>(), out);
        check(out.size(), 6);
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

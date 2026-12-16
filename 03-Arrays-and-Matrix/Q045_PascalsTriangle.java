/*
 * Problem   : Pascal's Triangle
 * Sheets    : Striver A2Z #66 (Step 3.3: Hard)
 * Practice  : https://leetcode.com/problems/pascals-triangle/
 *
 * QUESTION
 * Three variants: (1) the value at row r, column c of Pascal's triangle; (2) the whole n-th row; (3) the first n rows.
 *
 * APPROACH
 * (1) The value is C(r-1, c-1), computed with a running product in O(c). (2) Row n: each next value = previous × (n - k) / k. (3) Each row: ends are 1, inner value = sum of the two values above.
 *
 * COMPLEXITY: (1) O(c), (2) O(n), (3) O(n²)
 *
 * Run: java Q045_PascalsTriangle.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_PascalsTriangle {
    static long nCr(int n, int r) {
        long res = 1;
        for (int i = 0; i < r; i++) res = res * (n - i) / (i + 1);
        return res;
    }

    static List<Long> row(int n) {                       // n is 1-based
        List<Long> res = new ArrayList<>();
        long v = 1;
        res.add(v);
        for (int k = 1; k < n; k++) {
            v = v * (n - k) / k;
            res.add(v);
        }
        return res;
    }

    static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> tri = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> r = new ArrayList<>();
            for (int j = 0; j <= i; j++) r.add(j == 0 || j == i ? 1 : tri.get(i - 1).get(j - 1) + tri.get(i - 1).get(j));
            tri.add(r);
        }
        return tri;
    }

    public static void main(String[] args) {
        check(nCr(4, 2), 6L);                              // row 5, column 3
        check(row(5), List.of(1L, 4L, 6L, 4L, 1L));
        check(generate(5), List.of(List.of(1), List.of(1, 1), List.of(1, 2, 1), List.of(1, 3, 3, 1), List.of(1, 4, 6, 4, 1)));
        check(row(31).get(15), 155117520L);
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

/*
 * Problem   : Common elements in all rows of a given matrix
 * Sheets    : Love Babbar 450 #46 (Matrix)
 *
 * QUESTION
 * Return the distinct elements present in every row of a matrix (sorted).
 *
 * APPROACH
 * Map value → number of the last row in which it was counted. Row 0 inserts its values with 1; row i increments a value only if it was seen in all previous rows (count == i) — so duplicates within a row count once.
 *
 * COMPLEXITY: Time O(m·n), Space O(n)
 *
 * Run: java Q032_CommonElementsAllRows.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_CommonElementsAllRows {
    static List<Integer> commonInAllRows(int[][] mat) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : mat[0]) cnt.put(x, 1);
        for (int i = 1; i < mat.length; i++)
            for (int x : mat[i]) if (cnt.getOrDefault(x, 0) == i) cnt.put(x, i + 1);
        List<Integer> res = new ArrayList<>();
        cnt.forEach((v, c) -> { if (c == mat.length) res.add(v); });
        Collections.sort(res);
        return res;
    }

    public static void main(String[] args) {
        check(commonInAllRows(new int[][]{{1, 2, 1, 4, 8}, {3, 7, 8, 5, 1}, {8, 7, 7, 3, 1}, {8, 1, 2, 7, 9}}), List.of(1, 8));
        check(commonInAllRows(new int[][]{{2, 2}, {2, 3}}), List.of(2));
        check(commonInAllRows(new int[][]{{1}, {2}}), List.of());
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

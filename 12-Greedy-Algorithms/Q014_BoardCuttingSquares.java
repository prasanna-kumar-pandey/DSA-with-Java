/*
 * Problem   : Minimum Cost to cut a board into squares
 * Sheets    : Love Babbar 450 #230 (Greedy) · Love Babbar 450 #247 (Greedy)
 *
 * QUESTION
 * Cut an m×n board into 1×1 squares. Each vertical line i costs X[i] and each horizontal line j costs Y[j] per piece it crosses. Minimise the total cost. (SPOJ CHOCOLA is the same problem.)
 *
 * APPROACH
 * Sort both cost lists descending and always make the most expensive remaining cut first: a cut's cost is multiplied by the number of pieces in the other direction, so expensive cuts should be done while there are few pieces.
 *
 * COMPLEXITY: Time O(m log m + n log n), Space O(1)
 *
 * Run: java Q014_BoardCuttingSquares.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_BoardCuttingSquares {
    static long minimumCost(int[] x, int[] y) {
        Integer[] X = Arrays.stream(x).boxed().sorted(Comparator.reverseOrder()).toArray(Integer[]::new);
        Integer[] Y = Arrays.stream(y).boxed().sorted(Comparator.reverseOrder()).toArray(Integer[]::new);
        int i = 0, j = 0;
        long hPieces = 1, vPieces = 1, cost = 0;
        while (i < X.length && j < Y.length) {
            if (X[i] > Y[j]) { cost += X[i++] * hPieces; vPieces++; }
            else { cost += Y[j++] * vPieces; hPieces++; }
        }
        while (i < X.length) cost += X[i++] * hPieces;
        while (j < Y.length) cost += Y[j++] * vPieces;
        return cost;
    }

    public static void main(String[] args) {
        check(minimumCost(new int[]{2, 1, 3, 1, 4}, new int[]{4, 1, 2}), 42L);
        check(minimumCost(new int[]{2, 1, 3, 1, 4}, new int[]{4, 1, 2}), 42L);
        check(minimumCost(new int[]{1}, new int[]{1}), 3L);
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

/*
 * Problem   : Find the row with maximum number of 1's
 * Sheets    : Striver A2Z #90 (Step 4.2: Applying BS on 2D Arrays) · Love Babbar 450 #40 (Matrix)
 *
 * QUESTION
 * A binary matrix has each row sorted (0s then 1s). Return the index of the first row with the most 1s (-1 if there are no 1s).
 *
 * APPROACH
 * Per row, the count of 1s = m - (lower bound of 1) → O(n log m). Even better: start at the top-right corner and move left while you see 1s, down otherwise — O(n + m).
 *
 * COMPLEXITY: Time O(n + m), Space O(1)
 *
 * Run: java Q027_RowWithMaxOnes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_RowWithMaxOnes {
    static int rowWithMaxOnes(int[][] a) {
        int n = a.length, m = a[0].length, row = -1, j = m - 1;
        for (int i = 0; i < n; i++) {
            while (j >= 0 && a[i][j] == 1) { j--; row = i; }
        }
        return row;
    }

    public static void main(String[] args) {
        check(rowWithMaxOnes(new int[][]{{0, 1, 1, 1}, {0, 0, 1, 1}, {1, 1, 1, 1}, {0, 0, 0, 0}}), 2);
        check(rowWithMaxOnes(new int[][]{{0, 0}, {1, 1}}), 1);
        check(rowWithMaxOnes(new int[][]{{0, 0}, {0, 0}}), -1);
        check(rowWithMaxOnes(new int[][]{{0, 1}, {0, 1}}), 0);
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

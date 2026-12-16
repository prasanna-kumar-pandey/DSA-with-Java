/*
 * Problem   : Print the matrix in spiral manner
 * Sheets    : Striver A2Z #64 (Step 3.2: Medium) · Love Babbar 450 #37 (Matrix)
 * Practice  : https://leetcode.com/problems/spiral-matrix/
 *
 * QUESTION
 * Return all elements of an m×n matrix in spiral order (right, down, left, up, repeating inwards).
 *
 * APPROACH
 * Keep four boundaries top, bottom, left, right. Walk the top row, right column, bottom row (if top ≤ bottom still) and left column (if left ≤ right still), shrinking the boundaries after each side.
 *
 * COMPLEXITY: Time O(m·n), Space O(1) apart from the output
 *
 * Run: java Q043_SpiralMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_SpiralMatrix {
    static List<Integer> spiral(int[][] a) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = a.length - 1, left = 0, right = a[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) res.add(a[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) res.add(a[i][right]);
            right--;
            if (top <= bottom) { for (int j = right; j >= left; j--) res.add(a[bottom][j]); bottom--; }
            if (left <= right) { for (int i = bottom; i >= top; i--) res.add(a[i][left]); left++; }
        }
        return res;
    }

    public static void main(String[] args) {
        check(spiral(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}), List.of(1, 2, 3, 6, 9, 8, 7, 4, 5));
        check(spiral(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}), List.of(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7));
        check(spiral(new int[][]{{1}, {2}, {3}}), List.of(1, 2, 3));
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

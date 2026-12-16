/*
 * Problem   : Maximal Rectangles
 * Sheets    : Striver A2Z #222 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Striver A2Z #437 (Step 16.9: DP on Squares) · Love Babbar 450 #42 (Matrix)
 * Practice  : https://leetcode.com/problems/maximal-rectangle/
 *
 * QUESTION
 * Find the area of the largest rectangle containing only 1s in a binary matrix.
 *
 * APPROACH
 * Treat each row as the base of a histogram: heights[j] = consecutive 1s ending at this row in column j. Run "largest rectangle in histogram" on every row.
 *
 * COMPLEXITY: Time O(rows · cols), Space O(cols)
 *
 * Run: java Q045_MaximalRectangle.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_MaximalRectangle {
    static int largestRectangle(int[] h) {
        Deque<Integer> st = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= h.length; i++) {
            int cur = i == h.length ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int height = h[st.pop()];
                int left = st.isEmpty() ? -1 : st.peek();
                best = Math.max(best, height * (i - left - 1));
            }
            st.push(i);
        }
        return best;
    }

    static int maximalRectangle(char[][] m) {
        int[] heights = new int[m[0].length];
        int best = 0;
        for (char[] row : m) {
            for (int j = 0; j < row.length; j++) heights[j] = row[j] == '1' ? heights[j] + 1 : 0;
            best = Math.max(best, largestRectangle(heights));
        }
        return best;
    }

    public static void main(String[] args) {
        char[][] m = {"10100".toCharArray(), "10111".toCharArray(), "11111".toCharArray(), "10010".toCharArray()};
        check(maximalRectangle(m), 6);
        check(maximalRectangle(new char[][]{"0".toCharArray()}), 0);
        check(maximalRectangle(new char[][]{"0111".toCharArray(), "1111".toCharArray(), "1111".toCharArray(), "1100".toCharArray()}), 9);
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

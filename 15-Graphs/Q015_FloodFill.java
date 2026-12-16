/*
 * Problem   : Flood fill
 * Sheets    : Striver A2Z #338 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #337 (Graph)
 * Practice  : https://leetcode.com/problems/flood-fill/
 *
 * QUESTION
 * Starting from pixel (sr, sc), recolour it and every pixel connected to it (4 directions) with the same original colour.
 *
 * APPROACH
 * DFS from the start cell changing the colour; stop at cells with a different colour. If the new colour equals the original, nothing changes (avoids infinite recursion).
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q015_FloodFill.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_FloodFill {
    static void fill(int[][] img, int r, int c, int from, int to) {
        if (r < 0 || c < 0 || r >= img.length || c >= img[0].length || img[r][c] != from) return;
        img[r][c] = to;
        fill(img, r + 1, c, from, to);
        fill(img, r - 1, c, from, to);
        fill(img, r, c + 1, from, to);
        fill(img, r, c - 1, from, to);
    }

    static int[][] floodFill(int[][] img, int sr, int sc, int color) {
        if (img[sr][sc] != color) fill(img, sr, sc, img[sr][sc], color);
        return img;
    }

    public static void main(String[] args) {
        check(floodFill(new int[][]{{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2), new int[][]{{2, 2, 2}, {2, 2, 0}, {2, 0, 1}});
        check(floodFill(new int[][]{{0, 0, 0}, {0, 0, 0}}, 0, 0, 0), new int[][]{{0, 0, 0}, {0, 0, 0}});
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

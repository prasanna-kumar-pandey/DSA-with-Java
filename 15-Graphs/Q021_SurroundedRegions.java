/*
 * Problem   : Surrounded Regions (dfs)
 * Sheets    : Striver A2Z #342 (Step 15.2: Problems on BFS/DFS)
 * Practice  : https://leetcode.com/problems/surrounded-regions/
 *
 * QUESTION
 * Capture all regions of 'O' that are completely surrounded by 'X' (flip them to 'X'); regions touching the border survive.
 *
 * APPROACH
 * DFS from every border 'O' marking it safe ('#'). Then flip the remaining 'O' to 'X' and restore '#' to 'O'.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q021_SurroundedRegions.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_SurroundedRegions {
    static void mark(char[][] b, int r, int c) {
        if (r < 0 || c < 0 || r >= b.length || c >= b[0].length || b[r][c] != 'O') return;
        b[r][c] = '#';
        mark(b, r + 1, c); mark(b, r - 1, c); mark(b, r, c + 1); mark(b, r, c - 1);
    }

    static String[] solve(String[] rows) {
        char[][] b = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) b[i] = rows[i].toCharArray();
        int m = b.length, n = b[0].length;
        for (int i = 0; i < m; i++) { mark(b, i, 0); mark(b, i, n - 1); }
        for (int j = 0; j < n; j++) { mark(b, 0, j); mark(b, m - 1, j); }
        String[] out = new String[m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) b[i][j] = b[i][j] == '#' ? 'O' : 'X';
            out[i] = new String(b[i]);
        }
        return out;
    }

    public static void main(String[] args) {
        check(solve(new String[]{"XXXX", "XOOX", "XXOX", "XOXX"}), new String[]{"XXXX", "XXXX", "XXXX", "XOXX"});
        check(solve(new String[]{"X"}), new String[]{"X"});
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

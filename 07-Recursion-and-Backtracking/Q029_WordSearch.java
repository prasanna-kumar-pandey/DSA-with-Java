/*
 * Problem   : Word Search
 * Sheets    : Striver A2Z #172 (Step 7.3: Trying out all Combos / Hard)
 * Practice  : https://leetcode.com/problems/word-search/
 *
 * QUESTION
 * Return true if a word exists in a grid of letters, formed by sequentially adjacent cells (up/down/left/right), each cell used at most once.
 *
 * APPROACH
 * DFS from every cell that matches the first letter; mark the cell visited (temporarily change it), explore the four neighbours for the next letter, and restore it while backtracking.
 *
 * COMPLEXITY: Time O(m·n·4^L), Space O(L)
 *
 * Run: java Q029_WordSearch.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_WordSearch {
    static boolean dfs(char[][] g, String w, int i, int r, int c) {
        if (i == w.length()) return true;
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != w.charAt(i)) return false;
        char saved = g[r][c];
        g[r][c] = '#';
        boolean found = dfs(g, w, i + 1, r + 1, c) || dfs(g, w, i + 1, r - 1, c) || dfs(g, w, i + 1, r, c + 1) || dfs(g, w, i + 1, r, c - 1);
        g[r][c] = saved;
        return found;
    }

    static boolean exist(char[][] g, String w) {
        for (int r = 0; r < g.length; r++) for (int c = 0; c < g[0].length; c++) if (dfs(g, w, 0, r, c)) return true;
        return false;
    }

    public static void main(String[] args) {
        char[][] g = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        check(exist(g, "ABCCED"), true);
        check(exist(g, "SEE"), true);
        check(exist(g, "ABCB"), false);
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

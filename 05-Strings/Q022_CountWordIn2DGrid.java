/*
 * Problem   : Count of number of given string in 2D character array
 * Sheets    : Love Babbar 450 #69 (String)
 *
 * QUESTION
 * Count the number of ways a word can be formed in a 2-D character grid by moving up, down, left or right, never reusing a cell within one occurrence.
 *
 * APPROACH
 * Backtracking DFS from every cell matching the first letter; mark the cell while it is on the path and unmark when returning. Count complete matches.
 *
 * COMPLEXITY: Time O(R·C·3^L), Space O(L)
 *
 * Run: java Q022_CountWordIn2DGrid.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_CountWordIn2DGrid {
    static int count(char[][] g, String w, int r, int c, int k) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != w.charAt(k)) return 0;
        if (k == w.length() - 1) return 1;
        char t = g[r][c];
        g[r][c] = '#';
        int total = count(g, w, r + 1, c, k + 1) + count(g, w, r - 1, c, k + 1) + count(g, w, r, c + 1, k + 1) + count(g, w, r, c - 1, k + 1);
        g[r][c] = t;
        return total;
    }

    static int findOccurrence(String[] rows, String w) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        int total = 0;
        for (int r = 0; r < g.length; r++) for (int c = 0; c < g[0].length; c++) total += count(g, w, r, c, 0);
        return total;
    }

    public static void main(String[] args) {
        check(findOccurrence(new String[]{"AB", "BA"}, "AB"), 4);
        check(findOccurrence(new String[]{"BBABBM", "CBMBBA", "IBABBG", "GOZBBI", "ABBBBC", "MCIGAM"}, "MAGIC"), 3);
        check(findOccurrence(new String[]{"ABA"}, "ABA"), 2);       // left-to-right and right-to-left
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

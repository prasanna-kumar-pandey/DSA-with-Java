/*
 * Problem   : Search a Word in a 2D Grid of characters.
 * Sheets    : Love Babbar 450 #70 (String)
 *
 * QUESTION
 * Find all cells from which a word appears in a grid along a straight line in any of the 8 directions. Return the starting coordinates in row-major order.
 *
 * APPROACH
 * For each cell and each of the 8 direction vectors, walk the word's length checking characters.
 *
 * COMPLEXITY: Time O(R·C·8·L), Space O(1)
 *
 * Run: java Q024_SearchWordIn2DGrid.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_SearchWordIn2DGrid {
    static List<List<Integer>> searchWord(char[][] g, String w) {
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1}, dc = {-1, 0, 1, -1, 1, -1, 0, 1};
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < g.length; r++)
            for (int c = 0; c < g[0].length; c++)
                for (int d = 0; d < 8; d++) {
                    int k = 0, x = r, y = c;
                    while (k < w.length() && x >= 0 && y >= 0 && x < g.length && y < g[0].length && g[x][y] == w.charAt(k)) { k++; x += dr[d]; y += dc[d]; }
                    if (k == w.length()) { res.add(List.of(r, c)); break; }
                }
        return res;
    }

    public static void main(String[] args) {
        check(searchWord(new char[][]{{'a', 'b', 'c'}, {'d', 'r', 'f'}, {'g', 'h', 'i'}}, "abc"), List.of(List.of(0, 0)));
        check(searchWord(new char[][]{{'a', 'b', 'a', 'b'}, {'a', 'b', 'e', 'b'}, {'e', 'b', 'e', 'b'}}, "abe"), List.of(List.of(0, 0), List.of(0, 2), List.of(1, 0)));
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

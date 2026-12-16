/*
 * Problem   : Connected Components Problem in Matrix
 * Sheets    : Striver A2Z #336 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #345 (Graph)
 *
 * QUESTION
 * Count the islands in a grid ('1' land, '0' water). Land cells connect horizontally and vertically (the GFG version also counts diagonal neighbours — both shown).
 *
 * APPROACH
 * Scan the grid; each unvisited land cell starts a new island and a DFS/BFS sinks (marks) all of its connected land.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n) worst for recursion
 *
 * Run: java Q013_NumberOfIslands.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_NumberOfIslands {
    static void sink(char[][] g, int r, int c, boolean diagonal) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
        g[r][c] = '0';
        for (int dr = -1; dr <= 1; dr++)
            for (int dc = -1; dc <= 1; dc++)
                if ((dr != 0 || dc != 0) && (diagonal || dr == 0 || dc == 0)) sink(g, r + dr, c + dc, diagonal);
    }

    static int islands(String[] rows, boolean diagonal) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        int count = 0;
        for (int r = 0; r < g.length; r++) for (int c = 0; c < g[0].length; c++) if (g[r][c] == '1') { count++; sink(g, r, c, diagonal); }
        return count;
    }

    public static void main(String[] args) {
        check(islands(new String[]{"11110", "11010", "11000", "00000"}, false), 1);
        check(islands(new String[]{"11000", "11000", "00100", "00011"}, false), 3);
        check(islands(new String[]{"0110", "0110", "0001", "0001"}, true), 1);           // diagonal neighbours join them
        check(islands(new String[]{"0110", "0110", "0001", "0001"}, false), 2);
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

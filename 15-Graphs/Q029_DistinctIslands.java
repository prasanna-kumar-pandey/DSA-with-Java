/*
 * Problem   : Number of Distinct Islands [dfs multisource]
 * Sheets    : Striver A2Z #346 (Step 15.2: Problems on BFS/DFS)
 * Practice  : https://leetcode.com/problems/number-of-distinct-islands-ii/
 *
 * QUESTION
 * Count the islands with distinct shapes (two islands are the same if one can be translated onto the other).
 *
 * APPROACH
 * DFS each island recording the cells relative to the island's first cell (r − r0, c − c0) in visiting order; store the shape list in a HashSet.
 *
 * COMPLEXITY: Time O(m·n · log), Space O(m·n)
 *
 * Run: java Q029_DistinctIslands.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_DistinctIslands {
    static void dfs(int[][] g, int r, int c, int r0, int c0, List<String> shape) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1) return;
        g[r][c] = 0;
        shape.add((r - r0) + ":" + (c - c0));
        dfs(g, r + 1, c, r0, c0, shape); dfs(g, r - 1, c, r0, c0, shape); dfs(g, r, c + 1, r0, c0, shape); dfs(g, r, c - 1, r0, c0, shape);
    }

    static int countDistinctIslands(int[][] g) {
        Set<List<String>> shapes = new HashSet<>();
        for (int r = 0; r < g.length; r++) for (int c = 0; c < g[0].length; c++) if (g[r][c] == 1) {
            List<String> s = new ArrayList<>();
            dfs(g, r, c, r, c, s);
            shapes.add(s);
        }
        return shapes.size();
    }

    public static void main(String[] args) {
        check(countDistinctIslands(new int[][]{{1, 1, 0, 0, 0}, {1, 1, 0, 0, 0}, {0, 0, 0, 1, 1}, {0, 0, 0, 1, 1}}), 1);
        check(countDistinctIslands(new int[][]{{1, 1, 0, 1, 1}, {1, 0, 0, 0, 0}, {0, 0, 0, 0, 1}, {1, 1, 0, 1, 1}}), 3);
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

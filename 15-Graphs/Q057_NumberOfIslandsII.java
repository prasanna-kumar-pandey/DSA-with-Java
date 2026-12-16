/*
 * Problem   : Number of island II
 * Sheets    : Striver A2Z #377 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://leetcode.com/problems/number-of-islands-ii/
 *
 * QUESTION
 * An m×n grid starts as water. Land is added at given positions one by one; after each addition report the number of islands.
 *
 * APPROACH
 * Online DSU: each new land cell adds one island, then union it with each neighbouring land cell — every successful union reduces the count by one. Ignore duplicate additions.
 *
 * COMPLEXITY: Time O(k α(m·n)), Space O(m·n)
 *
 * Run: java Q057_NumberOfIslandsII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q057_NumberOfIslandsII {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static List<Integer> numIslands2(int m, int n, int[][] positions) {
        parent = new int[m * n];
        boolean[] land = new boolean[m * n];
        for (int i = 0; i < m * n; i++) parent[i] = i;
        List<Integer> res = new ArrayList<>();
        int count = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] p : positions) {
            int id = p[0] * n + p[1];
            if (!land[id]) {
                land[id] = true;
                count++;
                for (int[] d : dirs) {
                    int r = p[0] + d[0], c = p[1] + d[1];
                    if (r < 0 || c < 0 || r >= m || c >= n || !land[r * n + c]) continue;
                    int a = find(id), b = find(r * n + c);
                    if (a != b) { parent[a] = b; count--; }
                }
            }
            res.add(count);
        }
        return res;
    }

    public static void main(String[] args) {
        check(numIslands2(3, 3, new int[][]{{0, 0}, {0, 1}, {1, 2}, {2, 1}}), List.of(1, 1, 2, 3));
        check(numIslands2(4, 5, new int[][]{{1, 1}, {0, 1}, {3, 3}, {3, 4}, {1, 1}}), List.of(1, 1, 2, 2, 2));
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

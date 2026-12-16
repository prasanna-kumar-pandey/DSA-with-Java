/*
 * Problem   : Chinese Postman or Route Inspection
 * Sheets    : Love Babbar 450 #369 (Graph)
 *
 * QUESTION
 * (Route inspection) Find the length of the shortest closed walk that uses every edge of a connected weighted undirected graph at least once.
 *
 * APPROACH
 * If every degree is even, an Euler circuit works: answer = total weight. Otherwise the odd-degree vertices must be paired up and the shortest path between each pair travelled twice: answer = total + minimum-weight perfect matching of the odd vertices under shortest-path distances (Floyd-Warshall + bitmask DP over the odd vertices).
 *
 * COMPLEXITY: Time O(V³ + 2^k · k) for k odd vertices, Space O(V² + 2^k)
 *
 * Run: java Q026_ChinesePostman.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_ChinesePostman {
    static long chinesePostman(int n, int[][] edges) {
        long[][] d = new long[n][n];
        for (long[] row : d) Arrays.fill(row, Long.MAX_VALUE / 4);
        for (int i = 0; i < n; i++) d[i][i] = 0;
        int[] deg = new int[n];
        long total = 0;
        for (int[] e : edges) {
            total += e[2];
            deg[e[0]]++; deg[e[1]]++;
            d[e[0]][e[1]] = Math.min(d[e[0]][e[1]], e[2]);
            d[e[1]][e[0]] = Math.min(d[e[1]][e[0]], e[2]);
        }
        for (int k = 0; k < n; k++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
        List<Integer> odd = new ArrayList<>();
        for (int v = 0; v < n; v++) if (deg[v] % 2 == 1) odd.add(v);
        int k = odd.size();
        long[] dp = new long[1 << k];
        Arrays.fill(dp, Long.MAX_VALUE / 4);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << k); mask++) {
            if (dp[mask] >= Long.MAX_VALUE / 4) continue;
            int i = 0;
            while (i < k && (mask >> i & 1) == 1) i++;
            if (i == k) continue;
            for (int j = i + 1; j < k; j++)
                if ((mask >> j & 1) == 0) dp[mask | 1 << i | 1 << j] = Math.min(dp[mask | 1 << i | 1 << j], dp[mask] + d[odd.get(i)][odd.get(j)]);
        }
        return total + dp[(1 << k) - 1];
    }

    public static void main(String[] args) {
        check(chinesePostman(4, new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}}), 4L);
        check(chinesePostman(4, new int[][]{{0, 1, 1}, {1, 2, 1}, {2, 3, 1}, {3, 0, 1}, {0, 2, 1}}), 6L);
        check(chinesePostman(2, new int[][]{{0, 1, 5}}), 10L);
        int[][] e = {{0, 1, 3}, {0, 2, 1}, {1, 2, 1}, {1, 3, 1}, {2, 3, 6}, {2, 4, 1}, {3, 4, 1}};
        check(chinesePostman(5, e), 15L);      // odd vertices 1 and 3 (distance 1) -> 14 + 1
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

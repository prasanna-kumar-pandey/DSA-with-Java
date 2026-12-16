/*
 * Problem   : Optimal Binary Search Tree
 * Sheets    : Love Babbar 450 #428 (Dynamic Programming)
 *
 * QUESTION
 * Sorted keys have search frequencies. Build a BST minimising Σ freq · depth (root depth 1) and return that cost.
 *
 * APPROACH
 * cost[i][j] = min over root r in [i, j] of cost[i][r−1] + cost[r+1][j] + Σ freq[i..j] (every key in the range goes one level deeper under the root).
 *
 * COMPLEXITY: Time O(n³), Space O(n²)
 *
 * Run: java Q058_OptimalBinarySearchTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q058_OptimalBinarySearchTree {
    static int optimalSearchTree(int[] keys, int[] freq) {
        int n = keys.length;
        int[][] cost = new int[n + 1][n + 1];
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + freq[i];
        for (int len = 1; len <= n; len++)
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1, best = Integer.MAX_VALUE;
                for (int r = i; r <= j; r++) {
                    int left = r > i ? cost[i][r - 1] : 0, right = r < j ? cost[r + 1][j] : 0;
                    best = Math.min(best, left + right);
                }
                cost[i][j] = best + pre[j + 1] - pre[i];
            }
        return cost[0][n - 1];
    }

    public static void main(String[] args) {
        check(optimalSearchTree(new int[]{10, 12}, new int[]{34, 50}), 118);
        check(optimalSearchTree(new int[]{10, 12, 20}, new int[]{34, 8, 50}), 142);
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

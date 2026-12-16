/*
 * Problem   : Minimum path sum in Triangular Grid (DP 11)
 * Sheets    : Striver A2Z #393 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://leetcode.com/problems/triangle/
 *
 * QUESTION
 * In a triangle, move from the top to the bottom, each step to an adjacent number in the next row (j or j + 1). Return the minimum path sum.
 *
 * APPROACH
 * Bottom-up: start with the last row; dp[j] = tri[i][j] + min(dp[j], dp[j+1]) going up. The answer ends in dp[0].
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q021_TriangleMinPath.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_TriangleMinPath {
    static int minimumTotal(List<List<Integer>> tri) {
        int n = tri.size();
        int[] dp = new int[n + 1];
        for (int i = n - 1; i >= 0; i--)
            for (int j = 0; j <= i; j++) dp[j] = tri.get(i).get(j) + Math.min(dp[j], dp[j + 1]);
        return dp[0];
    }

    public static void main(String[] args) {
        check(minimumTotal(List.of(List.of(2), List.of(3, 4), List.of(6, 5, 7), List.of(4, 1, 8, 3))), 11);
        check(minimumTotal(List.of(List.of(-10))), -10);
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

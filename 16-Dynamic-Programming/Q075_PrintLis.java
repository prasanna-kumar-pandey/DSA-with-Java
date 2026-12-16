/*
 * Problem   : Printing Longest Increasing Subsequence|(DP-42)
 * Sheets    : Striver A2Z #424 (Step 16.7: DP on LIS)
 * Practice  : https://takeuforward.org/data-structure/printing-longest-increasing-subsequence-dp-42/
 *
 * QUESTION
 * Print one longest increasing subsequence.
 *
 * APPROACH
 * O(n²) DP with a parent array: when dp[i] improves from j, set parent[i] = j. Walk back from the index with the largest dp.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q075_PrintLis.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q075_PrintLis {
    static List<Integer> printLis(int[] a) {
        int n = a.length, bestEnd = 0;
        int[] dp = new int[n], parent = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            parent[i] = -1;
            for (int j = 0; j < i; j++) if (a[j] < a[i] && dp[j] + 1 > dp[i]) { dp[i] = dp[j] + 1; parent[i] = j; }
            if (dp[i] > dp[bestEnd]) bestEnd = i;
        }
        LinkedList<Integer> res = new LinkedList<>();
        for (int i = bestEnd; i >= 0; i = parent[i]) res.addFirst(a[i]);
        return res;
    }

    public static void main(String[] args) {
        check(printLis(new int[]{5, 4, 11, 1, 16, 8}), List.of(5, 11, 16));
        check(printLis(new int[]{1, 2, 2}), List.of(1, 2));
        check(printLis(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), List.of(2, 5, 7, 101));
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

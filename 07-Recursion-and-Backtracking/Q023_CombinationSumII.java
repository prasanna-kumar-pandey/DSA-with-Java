/*
 * Problem   : Combination Sum-II
 * Sheets    : Striver A2Z #166 (Step 7.2: Subsequences Pattern)
 * Practice  : https://leetcode.com/problems/combination-sum-ii/
 *
 * QUESTION
 * Candidates may contain duplicates and each may be used once. Return all unique combinations that sum to target.
 *
 * APPROACH
 * Sort. At each level loop i from start; skip a[i] if it equals a[i-1] at the same level (i > start) to avoid duplicate combinations; stop when a[i] > target (sorted); recurse with i + 1.
 *
 * COMPLEXITY: Time O(2ⁿ · k), Space O(n)
 *
 * Run: java Q023_CombinationSumII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_CombinationSumII {
    static void solve(int[] a, int start, int target, List<Integer> cur, List<List<Integer>> out) {
        if (target == 0) { out.add(new ArrayList<>(cur)); return; }
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            if (a[i] > target) break;
            cur.add(a[i]);
            solve(a, i + 1, target - a[i], cur, out);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> combinationSum2(int[] c, int target) {
        int[] a = c.clone();
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        solve(a, 0, target, new ArrayList<>(), out);
        return out;
    }

    public static void main(String[] args) {
        check(combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8), List.of(List.of(1, 1, 6), List.of(1, 2, 5), List.of(1, 7), List.of(2, 6)));
        check(combinationSum2(new int[]{2, 5, 2, 1, 2}, 5), List.of(List.of(1, 2, 2), List.of(5)));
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

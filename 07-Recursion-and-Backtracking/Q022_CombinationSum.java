/*
 * Problem   : Combination Sum
 * Sheets    : Striver A2Z #165 (Step 7.2: Subsequences Pattern) · Love Babbar 450 #265 (BackTracking)
 * Practice  : https://leetcode.com/problems/combination-sum/
 *
 * QUESTION
 * Given distinct candidates and a target, return all unique combinations where candidates may be used any number of times and sum to target.
 *
 * APPROACH
 * At index i either take a[i] again (stay at i, target reduced) if a[i] ≤ target, or move to i + 1. Record when target reaches 0.
 *
 * COMPLEXITY: Time O(2^(target/min) · k) roughly, Space O(target/min)
 *
 * Run: java Q022_CombinationSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_CombinationSum {
    static void solve(int[] a, int i, int target, List<Integer> cur, List<List<Integer>> out) {
        if (target == 0) { out.add(new ArrayList<>(cur)); return; }
        if (i == a.length) return;
        if (a[i] <= target) {
            cur.add(a[i]);
            solve(a, i, target - a[i], cur, out);
            cur.remove(cur.size() - 1);
        }
        solve(a, i + 1, target, cur, out);
    }

    static List<List<Integer>> combinationSum(int[] a, int target) {
        List<List<Integer>> out = new ArrayList<>();
        solve(a, 0, target, new ArrayList<>(), out);
        return out;
    }

    public static void main(String[] args) {
        check(combinationSum(new int[]{2, 3, 6, 7}, 7), List.of(List.of(2, 2, 3), List.of(7)));
        check(combinationSum(new int[]{2, 3, 5}, 8), List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5)));
        check(combinationSum(new int[]{2}, 1), List.of());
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

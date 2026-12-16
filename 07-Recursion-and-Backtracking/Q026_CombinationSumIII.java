/*
 * Problem   : Combination Sum –III
 * Sheets    : Striver A2Z #169 (Step 7.2: Subsequences Pattern)
 * Practice  : https://leetcode.com/problems/combination-sum-iii/
 *
 * QUESTION
 * Find all combinations of k distinct numbers from 1..9 that add up to n.
 *
 * APPROACH
 * Try numbers from start to 9 in increasing order; stop when the combination has k numbers or the sum goes negative.
 *
 * COMPLEXITY: Time O(C(9, k) · k), Space O(k)
 *
 * Run: java Q026_CombinationSumIII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_CombinationSumIII {
    static void solve(int start, int k, int n, List<Integer> cur, List<List<Integer>> out) {
        if (cur.size() == k) { if (n == 0) out.add(new ArrayList<>(cur)); return; }
        for (int x = start; x <= 9 && x <= n; x++) {
            cur.add(x);
            solve(x + 1, k, n - x, cur, out);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> combinationSum3(int k, int n) { List<List<Integer>> out = new ArrayList<>(); solve(1, k, n, new ArrayList<>(), out); return out; }

    public static void main(String[] args) {
        check(combinationSum3(3, 7), List.of(List.of(1, 2, 4)));
        check(combinationSum3(3, 9), List.of(List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4)));
        check(combinationSum3(4, 1), List.of());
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

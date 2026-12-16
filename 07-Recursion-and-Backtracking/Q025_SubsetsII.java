/*
 * Problem   : Subset Sum-II
 * Sheets    : Striver A2Z #168 (Step 7.2: Subsequences Pattern)
 * Practice  : https://leetcode.com/problems/subsets-ii/
 *
 * QUESTION
 * Return all unique subsets of an array that may contain duplicates.
 *
 * APPROACH
 * Sort, then at every recursion level record the current subset and try each next element from start, skipping a value equal to the previous one at the same level.
 *
 * COMPLEXITY: Time O(2ⁿ · n), Space O(n)
 *
 * Run: java Q025_SubsetsII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_SubsetsII {
    static void solve(int[] a, int start, List<Integer> cur, List<List<Integer>> out) {
        out.add(new ArrayList<>(cur));
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            cur.add(a[i]);
            solve(a, i + 1, cur, out);
            cur.remove(cur.size() - 1);
        }
    }

    static List<List<Integer>> subsetsWithDup(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        solve(a, 0, new ArrayList<>(), out);
        return out;
    }

    public static void main(String[] args) {
        check(subsetsWithDup(new int[]{1, 2, 2}), List.of(List.of(), List.of(1), List.of(1, 2), List.of(1, 2, 2), List.of(2), List.of(2, 2)));
        check(subsetsWithDup(new int[]{0}), List.of(List.of(), List.of(0)));
        check(subsetsWithDup(new int[]{4, 4, 4, 1, 4}).size(), 10);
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

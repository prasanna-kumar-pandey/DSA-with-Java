/*
 * Problem   : 4-Sum Problem
 * Sheets    : Striver A2Z #69 (Step 3.3: Hard) · Love Babbar 450 #100 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/4sum/
 *
 * QUESTION
 * Return all unique quadruplets whose sum equals target.
 *
 * APPROACH
 * Sort, fix the first two indices i < j (skipping duplicates), then two pointers for the last two. Use long sums because four ints can overflow.
 *
 * COMPLEXITY: Time O(n³), Space O(1) apart from the output
 *
 * Run: java Q048_FourSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q048_FourSum {
    static List<List<Integer>> fourSum(int[] nums, int target) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && a[j] == a[j - 1]) continue;
                int k = j + 1, l = n - 1;
                while (k < l) {
                    long s = (long) a[i] + a[j] + a[k] + a[l];
                    if (s < target) k++;
                    else if (s > target) l--;
                    else {
                        res.add(List.of(a[i], a[j], a[k], a[l]));
                        k++;
                        l--;
                        while (k < l && a[k] == a[k - 1]) k++;
                        while (k < l && a[l] == a[l + 1]) l--;
                    }
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        check(fourSum(new int[]{1, 0, -1, 0, -2, 2}, 0), List.of(List.of(-2, -1, 1, 2), List.of(-2, 0, 0, 2), List.of(-1, 0, 0, 1)));
        check(fourSum(new int[]{2, 2, 2, 2, 2}, 8), List.of(List.of(2, 2, 2, 2)));
        check(fourSum(new int[]{1000000000, 1000000000, 1000000000, 1000000000}, -294967296), List.of());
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

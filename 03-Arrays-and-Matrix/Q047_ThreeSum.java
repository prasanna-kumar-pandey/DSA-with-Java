/*
 * Problem   : 3-Sum Problem
 * Sheets    : Striver A2Z #68 (Step 3.3: Hard) · Love Babbar 450 #28 (Array)
 * Practice  : https://leetcode.com/problems/3sum/
 *
 * QUESTION
 * Return all unique triplets [a, b, c] from the array with a + b + c = 0 (Love Babbar: decide whether a triplet with a given sum X exists).
 *
 * APPROACH
 * Sort. Fix i (skip equal values), then two pointers j = i + 1 and k = n - 1: move j right if the sum is too small, k left if too big; on a match record it and skip duplicates on both sides.
 *
 * COMPLEXITY: Time O(n²), Space O(1) apart from the output
 *
 * Run: java Q047_ThreeSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_ThreeSum {
    static List<List<Integer>> threeSum(int[] nums, int target) {
        int[] a = nums.clone();
        Arrays.sort(a);
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            int j = i + 1, k = a.length - 1;
            while (j < k) {
                long s = (long) a[i] + a[j] + a[k];
                if (s < target) j++;
                else if (s > target) k--;
                else {
                    res.add(List.of(a[i], a[j], a[k]));
                    j++;
                    k--;
                    while (j < k && a[j] == a[j - 1]) j++;
                    while (j < k && a[k] == a[k + 1]) k--;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        check(threeSum(new int[]{-1, 0, 1, 2, -1, -4}, 0), List.of(List.of(-1, -1, 2), List.of(-1, 0, 1)));
        check(threeSum(new int[]{0, 1, 1}, 0), List.of());
        check(threeSum(new int[]{0, 0, 0, 0}, 0), List.of(List.of(0, 0, 0)));
        check(!threeSum(new int[]{1, 4, 45, 6, 10, 8}, 13).isEmpty(), true);   // 1 + 4 + 8
        check(!threeSum(new int[]{1, 2, 4, 3, 6}, 100).isEmpty(), false);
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

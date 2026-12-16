/*
 * Problem   : 2Sum Problem
 * Sheets    : Striver A2Z #52 (Step 3.2: Medium) · Love Babbar 450 #18 (Array)
 * Practice  : https://leetcode.com/problems/two-sum/
 *
 * QUESTION
 * Return the indices of the two numbers that add up to target (exactly one solution exists). Also: count all pairs (i < j) whose sum equals a given value (Love Babbar's version).
 *
 * APPROACH
 * HashMap from value to index: for each a[i], check whether target - a[i] was seen before. For counting pairs, add the number of times target - a[i] has been seen so far, then record a[i]. The sorted two-pointer method answers "does a pair exist?" in O(n log n) with O(1) space.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q029_TwoSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_TwoSum {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = idx.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            idx.put(a[i], i);
        }
        return new int[]{-1, -1};
    }

    static long countPairs(int[] a, int sum) {
        Map<Integer, Integer> seen = new HashMap<>();
        long count = 0;
        for (int x : a) {
            count += seen.getOrDefault(sum - x, 0);
            seen.merge(x, 1, Integer::sum);
        }
        return count;
    }

    static boolean existsTwoPointer(int[] a, int target) {
        int[] s = a.clone();
        Arrays.sort(s);
        int l = 0, r = s.length - 1;
        while (l < r) {
            int sum = s[l] + s[r];
            if (sum == target) return true;
            if (sum < target) l++; else r--;
        }
        return false;
    }

    public static void main(String[] args) {
        check(twoSum(new int[]{2, 7, 11, 15}, 9), new int[]{0, 1});
        check(twoSum(new int[]{3, 2, 4}, 6), new int[]{1, 2});
        check(twoSum(new int[]{3, 3}, 6), new int[]{0, 1});
        check(countPairs(new int[]{1, 5, 7, 1}, 6), 2L);
        check(countPairs(new int[]{1, 1, 1, 1}, 2), 6L);
        check(existsTwoPointer(new int[]{2, 6, 5, 8, 11}, 14), true);
        check(existsTwoPointer(new int[]{2, 6, 5, 8, 11}, 15), false);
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

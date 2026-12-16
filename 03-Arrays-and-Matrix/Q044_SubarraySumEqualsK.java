/*
 * Problem   : Find number of subarrays with sum K
 * Sheets    : Striver A2Z #65 (Step 3.2: Medium) · Love Babbar 450 #21 (Array)
 * Practice  : https://leetcode.com/problems/subarray-sum-equals-k/
 *
 * QUESTION
 * Count the subarrays whose sum equals k (values may be negative). Love Babbar's version: decide whether any subarray has sum 0.
 *
 * APPROACH
 * Prefix sums with a HashMap of counts: the number of subarrays ending at j with sum k equals how many earlier prefixes equal prefix[j] - k. Start with {0: 1} for subarrays that begin at index 0. A zero-sum subarray exists iff some prefix sum repeats (or is 0).
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q044_SubarraySumEqualsK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_SubarraySumEqualsK {
    static int countSubarrays(int[] a, int k) {
        Map<Long, Integer> count = new HashMap<>();
        count.put(0L, 1);
        long sum = 0;
        int res = 0;
        for (int x : a) {
            sum += x;
            res += count.getOrDefault(sum - k, 0);
            count.merge(sum, 1, Integer::sum);
        }
        return res;
    }

    static boolean hasZeroSumSubarray(int[] a) {
        Set<Long> seen = new HashSet<>();
        seen.add(0L);
        long sum = 0;
        for (int x : a) {
            sum += x;
            if (!seen.add(sum)) return true;
        }
        return false;
    }

    static int brute(int[] a, int k) {
        int c = 0;
        for (int i = 0; i < a.length; i++) { long s = 0; for (int j = i; j < a.length; j++) { s += a[j]; if (s == k) c++; } }
        return c;
    }

    public static void main(String[] args) {
        check(countSubarrays(new int[]{1, 1, 1}, 2), 2);
        check(countSubarrays(new int[]{1, 2, 3}, 3), 2);
        check(countSubarrays(new int[]{3, 1, 2, 4}, 6), 2);
        check(hasZeroSumSubarray(new int[]{4, 2, -3, 1, 6}), true);
        check(hasZeroSumSubarray(new int[]{4, 2, 0, 1, 6}), true);
        check(hasZeroSumSubarray(new int[]{-3, 2, 3, 1, 6}), false);
        Random r = new Random(6);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(20), -4, 5).toArray();
            int k = r.nextInt(9) - 4;
            if (countSubarrays(a, k) != brute(a, k)) throw new AssertionError();
        }
        System.out.println("  300 random tests match the brute force   [OK]");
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

/*
 * Problem   : Subset sum equal to target (DP- 14)
 * Sheets    : Striver A2Z #396 (Step 16.4: DP on Subsequences) · Love Babbar 450 #386 (Dynamic Programming)
 * Practice  : https://takeuforward.org/data-structure/subset-sum-equal-to-target-dp-14/
 *
 * QUESTION
 * Is there a subset of the array (non-negative numbers) with sum equal to target?
 *
 * APPROACH
 * dp[s] = can sum s be formed with the elements seen so far. For each element iterate s from target down to the element (downwards so each element is used once): dp[s] |= dp[s − x].
 *
 * COMPLEXITY: Time O(n · target), Space O(target)
 *
 * Run: java Q027_SubsetSumTarget.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_SubsetSumTarget {
    static boolean subsetSum(int[] a, int target) {
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int x : a) for (int s = target; s >= x; s--) dp[s] |= dp[s - x];
        return dp[target];
    }

    public static void main(String[] args) {
        check(subsetSum(new int[]{3, 34, 4, 12, 5, 2}, 9), true);
        check(subsetSum(new int[]{3, 34, 4, 12, 5, 2}, 30), false);
        check(subsetSum(new int[]{1, 2, 3, 4}, 0), true);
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

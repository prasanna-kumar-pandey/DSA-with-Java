/*
 * Problem   : Binary subarray with sum
 * Sheets    : Striver A2Z #233 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/binary-subarrays-with-sum/
 *
 * QUESTION
 * Count the non-empty subarrays of a binary array with sum equal to goal.
 *
 * APPROACH
 * exactly(goal) = atMost(goal) − atMost(goal − 1); atMost uses the sliding window adding r − l + 1 for each r.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q005_BinarySubarraysWithSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_BinarySubarraysWithSum {
    static int atMost(int[] a, int goal) {
        if (goal < 0) return 0;
        int l = 0, sum = 0, count = 0;
        for (int r = 0; r < a.length; r++) {
            sum += a[r];
            while (sum > goal) sum -= a[l++];
            count += r - l + 1;
        }
        return count;
    }

    static int numSubarraysWithSum(int[] a, int goal) { return atMost(a, goal) - atMost(a, goal - 1); }

    public static void main(String[] args) {
        check(numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2), 4);
        check(numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0), 15);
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

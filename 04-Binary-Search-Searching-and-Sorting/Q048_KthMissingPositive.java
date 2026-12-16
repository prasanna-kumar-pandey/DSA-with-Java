/*
 * Problem   : Kth Missing Positive Number
 * Sheets    : Striver A2Z #104 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/kth-missing-positive-number/
 *
 * QUESTION
 * Given a strictly increasing array of positive integers, return the k-th positive integer missing from it.
 *
 * APPROACH
 * Before index i, a[i] - (i + 1) numbers are missing. Binary search the last index with missing < k; the answer is k + (that index + 1) = k + lo.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q048_KthMissingPositive.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q048_KthMissingPositive {
    static int findKthPositive(int[] a, int k) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] - (mid + 1) < k) lo = mid + 1; else hi = mid - 1;
        }
        return k + lo;
    }

    public static void main(String[] args) {
        check(findKthPositive(new int[]{2, 3, 4, 7, 11}, 5), 9);
        check(findKthPositive(new int[]{1, 2, 3, 4}, 2), 6);
        check(findKthPositive(new int[]{5, 6, 7}, 3), 3);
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

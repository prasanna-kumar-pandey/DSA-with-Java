/*
 * Problem   : Subarray with k different integers
 * Sheets    : Striver A2Z #238 (Step 10.2: Hard Problems)
 * Practice  : https://leetcode.com/problems/subarrays-with-k-different-integers/
 *
 * QUESTION
 * Count subarrays with exactly k distinct integers.
 *
 * APPROACH
 * atMost(k) − atMost(k − 1), each a sliding window with a count map.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q010_SubarraysKDifferentIntegers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_SubarraysKDifferentIntegers {
    static int atMost(int[] a, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        int l = 0, res = 0;
        for (int r = 0; r < a.length; r++) {
            cnt.merge(a[r], 1, Integer::sum);
            while (cnt.size() > k) { if (cnt.merge(a[l], -1, Integer::sum) == 0) cnt.remove(a[l]); l++; }
            res += r - l + 1;
        }
        return res;
    }

    static int subarraysWithKDistinct(int[] a, int k) { return atMost(a, k) - atMost(a, k - 1); }

    public static void main(String[] args) {
        check(subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2), 7);
        check(subarraysWithKDistinct(new int[]{1, 2, 1, 3, 4}, 3), 3);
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

/*
 * Problem   : Koko Eating Bananas
 * Sheets    : Striver A2Z #96 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/koko-eating-bananas/
 *
 * QUESTION
 * Koko eats at speed k bananas per hour; in one hour she eats from only one pile (if the pile has fewer than k, she waits the rest of the hour). Find the minimum k that finishes all piles within h hours.
 *
 * APPROACH
 * Hours needed at speed k = Σ ceil(pile / k), which decreases as k grows → binary search k in [1, max pile].
 *
 * COMPLEXITY: Time O(n log max), Space O(1)
 *
 * Run: java Q039_KokoEatingBananas.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_KokoEatingBananas {
    static long hours(int[] piles, int k) {
        long h = 0;
        for (int p : piles) h += (p + k - 1) / k;
        return h;
    }

    static int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = Arrays.stream(piles).max().getAsInt(), ans = hi;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (hours(piles, mid) <= h) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(minEatingSpeed(new int[]{3, 6, 7, 11}, 8), 4);
        check(minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5), 30);
        check(minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6), 23);
        check(minEatingSpeed(new int[]{1000000000}, 2), 500000000);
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

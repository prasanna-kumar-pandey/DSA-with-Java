/*
 * Problem   : Capacity to Ship Packages within D Days
 * Sheets    : Striver A2Z #99 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
 *
 * QUESTION
 * Packages with given weights must be shipped in order within d days; each day the ship carries a prefix of the remaining packages up to its capacity. Find the minimum capacity.
 *
 * APPROACH
 * Binary search the capacity between max(weight) (must carry the heaviest) and Σweights (one day). For a capacity, count days greedily: start a new day when the next package does not fit.
 *
 * COMPLEXITY: Time O(n log Σw), Space O(1)
 *
 * Run: java Q043_ShipWithinDays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_ShipWithinDays {
    static int daysNeeded(int[] w, int cap) {
        int days = 1, load = 0;
        for (int x : w) {
            if (load + x > cap) { days++; load = 0; }
            load += x;
        }
        return days;
    }

    static int shipWithinDays(int[] w, int d) {
        int lo = Arrays.stream(w).max().getAsInt(), hi = Arrays.stream(w).sum(), ans = hi;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (daysNeeded(w, mid) <= d) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5), 15);
        check(shipWithinDays(new int[]{3, 2, 2, 4, 1, 4}, 3), 6);
        check(shipWithinDays(new int[]{1, 2, 3, 1, 1}, 4), 3);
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

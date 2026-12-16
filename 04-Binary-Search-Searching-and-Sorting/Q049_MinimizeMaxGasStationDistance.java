/*
 * Problem   : Minimize Max Distance to Gas Station
 * Sheets    : Striver A2Z #105 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/minimize-max-distance-to-gas-station/
 *
 * QUESTION
 * Gas stations are at sorted positions; add k new stations anywhere so that the maximum distance between adjacent stations is as small as possible. Return that distance (within 1e-6).
 *
 * APPROACH
 * Binary search on a real-valued answer d: a gap g needs ceil(g / d) - 1 new stations to make every piece ≤ d. If the total needed ≤ k, d is achievable. Iterate about 100 times (or until hi - lo < 1e-6). A priority-queue greedy also works in O(k log n).
 *
 * COMPLEXITY: Time O(n · log(range / 1e-6)), Space O(1)
 *
 * Run: java Q049_MinimizeMaxGasStationDistance.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q049_MinimizeMaxGasStationDistance {
    static double minmaxGasDist(int[] st, int k) {
        double lo = 0, hi = 0;
        for (int i = 1; i < st.length; i++) hi = Math.max(hi, st[i] - st[i - 1]);
        for (int iter = 0; iter < 100; iter++) {
            double mid = (lo + hi) / 2;
            long need = 0;
            for (int i = 1; i < st.length; i++) need += (long) Math.ceil((st[i] - st[i - 1]) / mid) - 1;
            if (need <= k) hi = mid; else lo = mid;
        }
        return hi;
    }

    public static void main(String[] args) {
        checkNear(minmaxGasDist(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 9), 0.5);
        checkNear(minmaxGasDist(new int[]{23, 24, 36, 39, 46, 56, 57, 65, 84, 98}, 1), 14.0);
        checkNear(minmaxGasDist(new int[]{1, 7}, 2), 2.0);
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

/*
 * Problem   : Minimise the maximum difference between heights [V.IMP]
 * Sheets    : Love Babbar 450 #9 (Array)
 *
 * QUESTION
 * For each tower you must either add K to its height or subtract K (heights may not become negative). Minimise the difference between the tallest and shortest tower.
 *
 * APPROACH
 * Sort. In an optimal answer some prefix is increased and the rest decreased. For a split after index i−1: smallest = min(a[0] + K, a[i] − K), largest = max(a[i−1] + K, a[n−1] − K). Skip splits where a[i] − K < 0. Start from the answer a[n−1] − a[0] (all moved the same way).
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q006_MinimizeHeightDifference.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_MinimizeHeightDifference {
    static int getMinDiff(int[] arr, int k) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int n = a.length, ans = a[n - 1] - a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] - k < 0) continue;
            int mn = Math.min(a[0] + k, a[i] - k), mx = Math.max(a[i - 1] + k, a[n - 1] - k);
            ans = Math.min(ans, mx - mn);
        }
        return ans;
    }

    static int brute(int[] a, int k) {
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << a.length); mask++) {
            int mn = Integer.MAX_VALUE, mx = Integer.MIN_VALUE;
            boolean ok = true;
            for (int i = 0; i < a.length; i++) {
                int h = (mask >> i & 1) == 1 ? a[i] + k : a[i] - k;
                if (h < 0) { ok = false; break; }
                mn = Math.min(mn, h); mx = Math.max(mx, h);
            }
            if (ok) best = Math.min(best, mx - mn);
        }
        return best;
    }

    public static void main(String[] args) {
        check(getMinDiff(new int[]{1, 5, 8, 10}, 2), 5);
        check(getMinDiff(new int[]{3, 9, 12, 16, 20}, 3), 11);
        Random r = new Random(7);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(1 + r.nextInt(8), 0, 30).toArray();
            int k = r.nextInt(10);
            if (Arrays.stream(a).allMatch(x -> x - k < 0) && a.length > 1) continue;
            if (getMinDiff(a, k) != brute(a, k)) throw new AssertionError(Arrays.toString(a) + " k=" + k);
        }
        System.out.println("  300 random cases match the 2^n brute force   [OK]");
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

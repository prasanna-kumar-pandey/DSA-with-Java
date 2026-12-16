/*
 * Problem   : Aggressive Cows
 * Sheets    : Striver A2Z #101 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #113 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/aggressive-cows-detailed-solution/
 *
 * QUESTION
 * Place c cows in n stalls (given positions) so that the minimum distance between any two cows is as large as possible. Return that distance.
 *
 * APPROACH
 * Sort the stalls. If a distance d is achievable, every smaller one is too → binary search the largest d. Check d greedily: put the first cow in the first stall and each next cow in the first stall at least d away.
 *
 * COMPLEXITY: Time O(n log n + n log(range)), Space O(1)
 *
 * Run: java Q045_AggressiveCows.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_AggressiveCows {
    static boolean canPlace(int[] s, int d, int cows) {
        int placed = 1, last = s[0];
        for (int i = 1; i < s.length; i++) {
            if (s[i] - last >= d) { placed++; last = s[i]; if (placed == cows) return true; }
        }
        return placed >= cows;
    }

    static int aggressiveCows(int[] stalls, int cows) {
        int[] s = stalls.clone();
        Arrays.sort(s);
        int lo = 1, hi = s[s.length - 1] - s[0], ans = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canPlace(s, mid, cows)) { ans = mid; lo = mid + 1; } else hi = mid - 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(aggressiveCows(new int[]{0, 3, 4, 7, 10, 9}, 4), 3);
        check(aggressiveCows(new int[]{4, 2, 1, 3, 6}, 2), 5);
        check(aggressiveCows(new int[]{1, 2, 8, 4, 9}, 3), 3);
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

/*
 * Problem   : Minimum number of platforms required for a railway
 * Sheets    : Striver A2Z #266 (Step 12.2: Medium/Hard) · Love Babbar 450 #226 (Greedy)
 * Practice  : https://takeuforward.org/data-structure/minimum-number-of-platforms-required-for-a-railway/
 *
 * QUESTION
 * Given train arrival and departure times, find the minimum number of platforms so no train waits.
 *
 * APPROACH
 * Sort arrivals and departures separately and merge: an arrival before (or at the same time as) the next departure needs a new platform; otherwise a platform is freed. Track the maximum in use.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q017_MinimumPlatforms.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_MinimumPlatforms {
    static int findPlatform(int[] arr, int[] dep) {
        int[] a = arr.clone(), d = dep.clone();
        Arrays.sort(a);
        Arrays.sort(d);
        int i = 0, j = 0, cur = 0, best = 0;
        while (i < a.length) {
            if (a[i] <= d[j]) { cur++; i++; best = Math.max(best, cur); }
            else { cur--; j++; }
        }
        return best;
    }

    public static void main(String[] args) {
        check(findPlatform(new int[]{900, 940, 950, 1100, 1500, 1800}, new int[]{910, 1200, 1120, 1130, 1900, 2000}), 3);
        check(findPlatform(new int[]{900, 1100, 1235}, new int[]{1000, 1200, 1240}), 1);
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

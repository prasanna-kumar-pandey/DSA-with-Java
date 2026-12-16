/*
 * Problem   : Minimum days to make M bouquets
 * Sheets    : Striver A2Z #97 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/
 *
 * QUESTION
 * bloomDay[i] is the day flower i blooms. A bouquet needs k adjacent bloomed flowers. Return the minimum day on which m bouquets can be made, or -1.
 *
 * APPROACH
 * If m·k > n it is impossible. Otherwise binary search the day: on day d count bouquets greedily by scanning runs of bloomed flowers (run / k each). Feasibility is monotonic in d.
 *
 * COMPLEXITY: Time O(n log(max day)), Space O(1)
 *
 * Run: java Q041_MinDaysBouquets.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_MinDaysBouquets {
    static boolean possible(int[] bloom, int day, int m, int k) {
        int run = 0, made = 0;
        for (int b : bloom) {
            if (b <= day) { if (++run == k) { made++; run = 0; } }
            else run = 0;
        }
        return made >= m;
    }

    static int minDays(int[] bloom, int m, int k) {
        if ((long) m * k > bloom.length) return -1;
        int lo = Arrays.stream(bloom).min().getAsInt(), hi = Arrays.stream(bloom).max().getAsInt(), ans = hi;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (possible(bloom, mid, m, k)) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(minDays(new int[]{1, 10, 3, 10, 2}, 3, 1), 3);
        check(minDays(new int[]{1, 10, 3, 10, 2}, 3, 2), -1);
        check(minDays(new int[]{7, 7, 7, 7, 12, 7, 7}, 2, 3), 12);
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

/*
 * Problem   : Check if it is possible to survive on Island
 * Sheets    : Love Babbar 450 #231 (Greedy)
 *
 * QUESTION
 * You must survive S days needing M units of food per day. The only shop sells at most N units per day and is closed on Sundays (day 1 is Monday). Find the minimum number of days you must shop, or -1.
 *
 * APPROACH
 * Impossible if N < M, or if S ≥ 7 and six shopping days cannot cover a week (6N < 7M). Otherwise buy as early as possible: days = ceil(S·M / N).
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q016_SurviveOnIsland.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_SurviveOnIsland {
    static int minimumDays(int s, int n, int m) {
        if (n < m) return -1;
        if (s >= 7 && 6 * n < 7 * m) return -1;
        return (s * m + n - 1) / n;
    }

    public static void main(String[] args) {
        check(minimumDays(10, 16, 2), 2);
        check(minimumDays(10, 20, 30), -1);
        check(minimumDays(14, 13, 12), -1);           // 6 shopping days x 13 < 7 days x 12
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

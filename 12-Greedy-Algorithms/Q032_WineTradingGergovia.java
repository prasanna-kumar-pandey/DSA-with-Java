/*
 * Problem   : GERGOVIA -Wine trading in Gergovia
 * Sheets    : Love Babbar 450 #245 (Greedy)
 *
 * QUESTION
 * (SPOJ GERGOVIA) Houses on a line want a[i] bottles (positive = buy, negative = sell; Σ a = 0). Moving one bottle between neighbours costs 1 unit of work. Find the minimum total work.
 *
 * APPROACH
 * Whatever is not settled at house i must be carried across the edge (i, i+1). So the work is Σ |prefix sums|.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q032_WineTradingGergovia.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_WineTradingGergovia {
    static long minWork(int[] a) {
        long carry = 0, work = 0;
        for (int x : a) { carry += x; work += Math.abs(carry); }
        return work;
    }

    public static void main(String[] args) {
        check(minWork(new int[]{5, -4, 1, -3, 1}), 9L);
        check(minWork(new int[]{-1000, -1000, -1000, 1000, 1000, 1000}), 9000L);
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

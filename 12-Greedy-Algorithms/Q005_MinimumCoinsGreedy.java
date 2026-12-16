/*
 * Problem   : Greedy algorithm to find minimum number of coins
 * Sheets    : Striver A2Z #260 (Step 12.1: Easy Problems) · Love Babbar 450 #224 (Greedy)
 * Practice  : https://takeuforward.org/data-structure/find-minimum-number-of-coins/
 *
 * QUESTION
 * Using Indian currency denominations {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000} (unlimited supply), make amount V with the fewest notes/coins.
 *
 * APPROACH
 * Take the largest denomination that fits repeatedly. This is optimal for canonical coin systems like this one; for arbitrary coins (e.g. {1, 3, 4} for 6) greedy fails and DP is needed (Step 16).
 *
 * COMPLEXITY: Time O(V / smallest) worst, O(number of coins in the answer) in practice
 *
 * Run: java Q005_MinimumCoinsGreedy.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_MinimumCoinsGreedy {
    static final int[] DENOMS = {2000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

    static List<Integer> minCoins(int v) {
        List<Integer> res = new ArrayList<>();
        for (int d : DENOMS) while (v >= d) { v -= d; res.add(d); }
        return res;
    }

    static int greedyCount(int[] coins, int v) { int c = 0; for (int d : coins) while (v >= d) { v -= d; c++; } return c; }

    public static void main(String[] args) {
        check(minCoins(43), List.of(20, 20, 2, 1));
        check(minCoins(1000), List.of(500, 500));
        check(minCoins(121), List.of(100, 20, 1));
        check(greedyCount(new int[]{4, 3, 1}, 6), 3);            // greedy 4+1+1, but 3+3 needs only 2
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

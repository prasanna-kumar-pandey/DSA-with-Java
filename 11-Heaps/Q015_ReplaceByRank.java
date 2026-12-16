/*
 * Problem   : Replace each array element by its corresponding rank
 * Sheets    : Striver A2Z #249 (Step 11.2: Medium Problems)
 * Practice  : https://takeuforward.org/data-structure/replace-elements-by-its-rank-in-the-array/
 *
 * QUESTION
 * Replace every element by its rank (1 = smallest; equal elements share a rank).
 *
 * APPROACH
 * Sort a copy, give consecutive ranks to distinct values in a map, then map each element.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q015_ReplaceByRank.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_ReplaceByRank {
    static int[] arrayRankTransform(int[] a) {
        int[] s = a.clone();
        Arrays.sort(s);
        Map<Integer, Integer> rank = new HashMap<>();
        for (int x : s) rank.putIfAbsent(x, rank.size() + 1);
        return Arrays.stream(a).map(rank::get).toArray();
    }

    public static void main(String[] args) {
        check(arrayRankTransform(new int[]{40, 10, 20, 30}), new int[]{4, 1, 2, 3});
        check(arrayRankTransform(new int[]{100, 100, 100}), new int[]{1, 1, 1});
        check(arrayRankTransform(new int[]{37, 12, 28, 9, 100, 56, 80, 5, 12}), new int[]{5, 3, 4, 2, 8, 6, 7, 1, 3});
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

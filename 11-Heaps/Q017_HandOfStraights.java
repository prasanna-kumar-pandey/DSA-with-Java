/*
 * Problem   : Hands of Straights
 * Sheets    : Striver A2Z #251 (Step 11.2: Medium Problems)
 * Practice  : https://leetcode.com/problems/hand-of-straights/
 *
 * QUESTION
 * Can the cards be rearranged into groups of groupSize consecutive values?
 *
 * APPROACH
 * Count cards in a TreeMap. Repeatedly take the smallest remaining card x; groups starting at x need x, x+1, …, x+size−1, each with at least count(x) copies; subtract.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q017_HandOfStraights.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_HandOfStraights {
    static boolean isNStraightHand(int[] hand, int size) {
        if (hand.length % size != 0) return false;
        TreeMap<Integer, Integer> cnt = new TreeMap<>();
        for (int x : hand) cnt.merge(x, 1, Integer::sum);
        while (!cnt.isEmpty()) {
            int first = cnt.firstKey(), c = cnt.get(first);
            for (int v = first; v < first + size; v++) {
                Integer have = cnt.get(v);
                if (have == null || have < c) return false;
                if (have == c) cnt.remove(v); else cnt.put(v, have - c);
            }
        }
        return true;
    }

    public static void main(String[] args) {
        check(isNStraightHand(new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8}, 3), true);
        check(isNStraightHand(new int[]{1, 2, 3, 4, 5}, 4), false);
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

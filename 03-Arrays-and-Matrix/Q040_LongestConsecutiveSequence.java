/*
 * Problem   : Longest Consecutive Sequence in an Array
 * Sheets    : Striver A2Z #61 (Step 3.2: Medium) · Love Babbar 450 #24 (Array)
 * Practice  : https://leetcode.com/problems/longest-consecutive-sequence/solution/
 *
 * QUESTION
 * Given an unsorted array, return the length of the longest sequence of consecutive integers (in any order), e.g. [100, 4, 200, 1, 3, 2] → 4 for 1, 2, 3, 4.
 *
 * APPROACH
 * Put all values in a HashSet. Only start counting from x if x - 1 is not in the set (x is the start of a run), then walk x + 1, x + 2, … Each number is visited at most twice. Sorting first gives O(n log n).
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q040_LongestConsecutiveSequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_LongestConsecutiveSequence {
    static int longest(int[] a) {
        Set<Integer> set = new HashSet<>();
        for (int x : a) set.add(x);
        int best = 0;
        for (int x : set) {
            if (set.contains(x - 1)) continue;
            int len = 1;
            while (set.contains(x + len)) len++;
            best = Math.max(best, len);
        }
        return best;
    }

    public static void main(String[] args) {
        check(longest(new int[]{100, 4, 200, 1, 3, 2}), 4);
        check(longest(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}), 9);
        check(longest(new int[]{}), 0);
        check(longest(new int[]{1, 9, 3, 10, 4, 20, 2}), 4);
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

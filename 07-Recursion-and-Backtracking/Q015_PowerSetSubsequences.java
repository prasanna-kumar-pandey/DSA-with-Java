/*
 * Problem   : Print all subsequences/Power Set
 * Sheets    : Striver A2Z #161 (Step 7.2: Subsequences Pattern) · Love Babbar 450 #56 (String)
 * Practice  : https://leetcode.com/problems/subsets/
 *
 * QUESTION
 * Return all subsets (the power set) of an array of distinct numbers, and all subsequences of a string.
 *
 * APPROACH
 * Pick / not-pick recursion: at each index either include the element or skip it; at the end record the current subset. 2ⁿ subsets. (The bit-mask method is in Step 8.)
 *
 * COMPLEXITY: Time O(2ⁿ · n), Space O(n) recursion
 *
 * Run: java Q015_PowerSetSubsequences.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_PowerSetSubsequences {
    static void subsets(int[] a, int i, List<Integer> cur, List<List<Integer>> out) {
        if (i == a.length) { out.add(new ArrayList<>(cur)); return; }
        cur.add(a[i]);
        subsets(a, i + 1, cur, out);
        cur.remove(cur.size() - 1);
        subsets(a, i + 1, cur, out);
    }

    static void subsequences(String s, int i, StringBuilder cur, List<String> out) {
        if (i == s.length()) { out.add(cur.toString()); return; }
        cur.append(s.charAt(i));
        subsequences(s, i + 1, cur, out);
        cur.deleteCharAt(cur.length() - 1);
        subsequences(s, i + 1, cur, out);
    }

    public static void main(String[] args) {
        List<List<Integer>> out = new ArrayList<>();
        subsets(new int[]{1, 2, 3}, 0, new ArrayList<>(), out);
        check(out, List.of(List.of(1, 2, 3), List.of(1, 2), List.of(1, 3), List.of(1), List.of(2, 3), List.of(2), List.of(3), List.of()));
        List<String> subs = new ArrayList<>();
        subsequences("abc", 0, new StringBuilder(), subs);
        check(subs, List.of("abc", "ab", "ac", "a", "bc", "b", "c", ""));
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

/*
 * Problem   : Sort Characters by frequency
 * Sheets    : Striver A2Z #115 (Step 5.2: Medium String Problems)
 * Practice  : https://leetcode.com/problems/sort-characters-by-frequency/
 *
 * QUESTION
 * Sort the characters of a string in decreasing order of frequency (ties in any order; here ties are broken by character for a stable test).
 *
 * APPROACH
 * Count each character, sort the distinct characters by (count desc, char asc) and repeat each by its count. Bucket sort by frequency gives O(n).
 *
 * COMPLEXITY: Time O(n + k log k) with k distinct characters, Space O(n)
 *
 * Run: java Q015_SortCharactersByFrequency.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_SortCharactersByFrequency {
    static String frequencySort(String s) {
        int[] cnt = new int[128];
        for (char c : s.toCharArray()) cnt[c]++;
        List<Character> chars = new ArrayList<>();
        for (char c = 0; c < 128; c++) if (cnt[c] > 0) chars.add(c);
        chars.sort((a, b) -> cnt[b] != cnt[a] ? cnt[b] - cnt[a] : a - b);
        StringBuilder sb = new StringBuilder();
        for (char c : chars) sb.append(String.valueOf(c).repeat(cnt[c]));
        return sb.toString();
    }

    public static void main(String[] args) {
        check(frequencySort("tree"), "eert");
        check(frequencySort("cccaaa"), "aaaccc");
        check(frequencySort("Aabb"), "bbAa");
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

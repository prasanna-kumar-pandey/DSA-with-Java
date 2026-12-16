/*
 * Problem   : Isomorphic String
 * Sheets    : Striver A2Z #112 (Step 5.1: Basic and Easy String Problems) · Love Babbar 450 #88 (String)
 * Practice  : https://leetcode.com/problems/isomorphic-strings/
 *
 * QUESTION
 * Two strings are isomorphic if the characters of s can be replaced to get t, with a one-to-one mapping (no two characters map to the same character).
 *
 * APPROACH
 * Remember for each character the last position where it appeared, in two arrays (one per string). At every index both characters must have the same "last seen" position; then update both.
 *
 * COMPLEXITY: Time O(n), Space O(1) (256-sized arrays)
 *
 * Run: java Q009_IsomorphicStrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_IsomorphicStrings {
    static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] ms = new int[256], mt = new int[256];
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (ms[a] != mt[b]) return false;
            ms[a] = i + 1;
            mt[b] = i + 1;
        }
        return true;
    }

    public static void main(String[] args) {
        check(isIsomorphic("egg", "add"), true);
        check(isIsomorphic("foo", "bar"), false);
        check(isIsomorphic("paper", "title"), true);
        check(isIsomorphic("badc", "baba"), false);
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

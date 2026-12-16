/*
 * Problem   : Check if two strings are anagram of each other
 * Sheets    : Striver A2Z #114 (Step 5.1: Basic and Easy String Problems)
 * Practice  : https://leetcode.com/problems/valid-anagram/
 *
 * QUESTION
 * Check whether t is an anagram of s (same letters with the same counts).
 *
 * APPROACH
 * Count letters of s up and letters of t down in one int[26]; all zeros means anagram. Sorting both strings and comparing also works in O(n log n).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q013_ValidAnagram.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_ValidAnagram {
    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) { cnt[s.charAt(i) - 'a']++; cnt[t.charAt(i) - 'a']--; }
        for (int c : cnt) if (c != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        check(isAnagram("anagram", "nagaram"), true);
        check(isAnagram("rat", "car"), false);
        check(isAnagram("listen", "silent"), true);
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

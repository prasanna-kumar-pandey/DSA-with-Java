/*
 * Problem   : Longest Substring Without Repeating Characters
 * Sheets    : Striver A2Z #229 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/longest-substring-without-repeating-characters/
 *
 * QUESTION
 * Return the length of the longest substring without repeating characters.
 *
 * APPROACH
 * Sliding window with last-seen positions: when s[r] was seen inside the window, jump l to lastSeen + 1. Record r - l + 1.
 *
 * COMPLEXITY: Time O(n), Space O(charset)
 *
 * Run: java Q001_LongestSubstringNoRepeat.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_LongestSubstringNoRepeat {
    static int lengthOfLongestSubstring(String s) {
        int[] last = new int[256];
        Arrays.fill(last, -1);
        int best = 0, l = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            if (last[c] >= l) l = last[c] + 1;
            last[c] = r;
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        check(lengthOfLongestSubstring("abcabcbb"), 3);
        check(lengthOfLongestSubstring("bbbbb"), 1);
        check(lengthOfLongestSubstring("pwwkew"), 3);
        check(lengthOfLongestSubstring(""), 0);
        check(lengthOfLongestSubstring("abba"), 2);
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

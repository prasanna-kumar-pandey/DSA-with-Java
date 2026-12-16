/*
 * Problem   : Longest Substring with At Most K Distinct Characters
 * Sheets    : Striver A2Z #237 (Step 10.2: Hard Problems)
 * Practice  : https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
 *
 * QUESTION
 * Return the length of the longest substring with at most k distinct characters.
 *
 * APPROACH
 * Window with a frequency array and a distinct counter; shrink while distinct > k.
 *
 * COMPLEXITY: Time O(n), Space O(charset)
 *
 * Run: java Q009_LongestSubstringKDistinct.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_LongestSubstringKDistinct {
    static int longest(String s, int k) {
        int[] cnt = new int[256];
        int l = 0, distinct = 0, best = 0;
        for (int r = 0; r < s.length(); r++) {
            if (cnt[s.charAt(r)]++ == 0) distinct++;
            while (distinct > k) if (--cnt[s.charAt(l++)] == 0) distinct--;
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        check(longest("eceba", 2), 3);
        check(longest("aa", 1), 2);
        check(longest("aabacbebebe", 3), 7);
        check(longest("abc", 0), 0);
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

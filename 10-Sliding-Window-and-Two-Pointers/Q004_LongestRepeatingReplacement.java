/*
 * Problem   : longest repeating character replacement
 * Sheets    : Striver A2Z #232 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/longest-repeating-character-replacement/
 *
 * QUESTION
 * You may replace at most k characters of an upper-case string. Return the length of the longest substring of one repeated letter you can get.
 *
 * APPROACH
 * A window is valid if (length − count of its most frequent letter) ≤ k. Keep maxFreq as the best count seen (it never needs to decrease for the answer to stay correct); shrink by one when invalid.
 *
 * COMPLEXITY: Time O(n), Space O(26)
 *
 * Run: java Q004_LongestRepeatingReplacement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_LongestRepeatingReplacement {
    static int characterReplacement(String s, int k) {
        int[] cnt = new int[26];
        int l = 0, maxFreq = 0, best = 0;
        for (int r = 0; r < s.length(); r++) {
            maxFreq = Math.max(maxFreq, ++cnt[s.charAt(r) - 'A']);
            if (r - l + 1 - maxFreq > k) cnt[s.charAt(l++) - 'A']--;
            best = Math.max(best, r - l + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        check(characterReplacement("ABAB", 2), 4);
        check(characterReplacement("AABABBA", 1), 4);
        check(characterReplacement("AAAA", 0), 4);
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

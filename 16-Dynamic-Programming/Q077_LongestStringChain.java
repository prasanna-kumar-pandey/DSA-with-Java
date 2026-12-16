/*
 * Problem   : Longest String Chain|(DP-45)
 * Sheets    : Striver A2Z #427 (Step 16.7: DP on LIS)
 * Practice  : https://leetcode.com/problems/longest-string-chain/
 *
 * QUESTION
 * Word a is a predecessor of b if inserting exactly one letter into a gives b. Return the longest chain of predecessors.
 *
 * APPROACH
 * Sort by length. dp[word] = 1 + max dp[word with one letter removed] (looked up in a HashMap).
 *
 * COMPLEXITY: Time O(n · L²), Space O(n)
 *
 * Run: java Q077_LongestStringChain.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q077_LongestStringChain {
    static int longestStrChain(String[] words) {
        String[] w = words.clone();
        Arrays.sort(w, Comparator.comparingInt(String::length));
        Map<String, Integer> dp = new HashMap<>();
        int best = 0;
        for (String s : w) {
            int cur = 1;
            for (int i = 0; i < s.length(); i++) cur = Math.max(cur, dp.getOrDefault(s.substring(0, i) + s.substring(i + 1), 0) + 1);
            dp.put(s, cur);
            best = Math.max(best, cur);
        }
        return best;
    }

    public static void main(String[] args) {
        check(longestStrChain(new String[]{"a", "b", "ba", "bca", "bda", "bdca"}), 4);
        check(longestStrChain(new String[]{"xbc", "pcxbcf", "xb", "cxbc", "pcxbc"}), 5);
        check(longestStrChain(new String[]{"abcd", "dbqca"}), 1);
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

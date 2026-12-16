/*
 * Problem   : Word Break
 * Sheets    : Striver A2Z #175 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #63 (String) · Love Babbar 450 #256 (BackTracking) · Love Babbar 450 #416 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/word-break/
 *
 * QUESTION
 * (a) Can the string be segmented into a sequence of dictionary words? (b) Print all ways to break it into dictionary words separated by spaces (Love Babbar's backtracking version).
 *
 * APPROACH
 * (a) dp[i] = true if s[0..i) can be segmented: dp[i] = OR over j < i of dp[j] && dict contains s[j..i). (b) Backtracking: try every dictionary prefix and recurse on the rest; memoise results per start index for speed.
 *
 * COMPLEXITY: (a) Time O(n² · L), Space O(n). (b) Exponential in the number of sentences
 *
 * Run: java Q032_WordBreak.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_WordBreak {
    static boolean wordBreak(String s, Set<String> dict) {
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++)
            for (int j = 0; j < i && !dp[i]; j++)
                if (dp[j] && dict.contains(s.substring(j, i))) dp[i] = true;
        return dp[s.length()];
    }

    static List<String> allSentences(String s, int start, Set<String> dict, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) return memo.get(start);
        List<String> res = new ArrayList<>();
        if (start == s.length()) res.add("");
        for (int end = start + 1; end <= s.length(); end++) {
            String w = s.substring(start, end);
            if (!dict.contains(w)) continue;
            for (String rest : allSentences(s, end, dict, memo)) res.add(rest.isEmpty() ? w : w + " " + rest);
        }
        memo.put(start, res);
        return res;
    }

    public static void main(String[] args) {
        check(wordBreak("leetcode", Set.of("leet", "code")), true);
        check(wordBreak("applepenapple", Set.of("apple", "pen")), true);
        check(wordBreak("catsandog", Set.of("cats", "dog", "sand", "and", "cat")), false);
        List<String> all = allSentences("catsanddog", 0, Set.of("cat", "cats", "and", "sand", "dog"), new HashMap<>());
        Collections.sort(all);
        check(all, List.of("cat sand dog", "cats and dog"));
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

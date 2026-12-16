/*
 * Problem   : Word Break Problem | (Trie solution)
 * Sheets    : Love Babbar 450 #375 (Trie)
 *
 * QUESTION
 * Can a string be segmented into dictionary words? Solve it with a trie.
 *
 * APPROACH
 * Put the dictionary in a trie. dp[i] = can s[i..] be segmented. For each i walk the trie from s[i]; every word end met at position j with dp[j+1] true makes dp[i] true. The trie walk stops as soon as no word continues.
 *
 * COMPLEXITY: Time O(n · maximum word length), Space O(dictionary + n)
 *
 * Run: java Q004_WordBreakTrie.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_WordBreakTrie {
    static class Node { Node[] next = new Node[26]; boolean end; }

    static boolean wordBreak(String s, String[] dict) {
        Node root = new Node();
        for (String w : dict) {
            Node cur = root;
            for (char c : w.toCharArray()) { if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node(); cur = cur.next[c - 'a']; }
            cur.end = true;
        }
        int n = s.length();
        boolean[] dp = new boolean[n + 1];
        dp[n] = true;
        for (int i = n - 1; i >= 0; i--) {
            Node cur = root;
            for (int j = i; j < n && !dp[i]; j++) {
                cur = cur.next[s.charAt(j) - 'a'];
                if (cur == null) break;
                if (cur.end && dp[j + 1]) dp[i] = true;
            }
        }
        return dp[0];
    }

    public static void main(String[] args) {
        String[] dict = {"i", "like", "sam", "sung", "samsung", "mobile", "ice", "cream", "icecream", "man", "go", "mango"};
        check(wordBreak("ilike", dict), true);
        check(wordBreak("ilikesamsung", dict), true);
        check(wordBreak("ilikemangoicecream", dict), true);
        check(wordBreak("ilikeorange", dict), false);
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

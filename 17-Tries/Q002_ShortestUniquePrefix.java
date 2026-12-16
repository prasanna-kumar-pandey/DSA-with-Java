/*
 * Problem   : Find shortest unique prefix for every word in a given list
 * Sheets    : Love Babbar 450 #374 (Trie)
 *
 * QUESTION
 * For every word find the shortest prefix that identifies it uniquely among the words (no word is a prefix of another).
 *
 * APPROACH
 * Insert all words into a trie with a counter of how many words pass through each node. A word's answer ends at the first node on its path whose counter is 1.
 *
 * COMPLEXITY: Time O(total length), Space O(total length · 26)
 *
 * Run: java Q002_ShortestUniquePrefix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_ShortestUniquePrefix {
    static class Node { Node[] next = new Node[26]; int pass; }

    static List<String> findPrefixes(String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node cur = root;
            for (char c : w.toCharArray()) {
                if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
                cur = cur.next[c - 'a'];
                cur.pass++;
            }
        }
        List<String> res = new ArrayList<>();
        for (String w : words) {
            Node cur = root;
            int len = 0;
            while (len < w.length()) {
                cur = cur.next[w.charAt(len) - 'a'];
                len++;
                if (cur.pass == 1) break;
            }
            res.add(w.substring(0, len));
        }
        return res;
    }

    public static void main(String[] args) {
        check(findPrefixes(new String[]{"zebra", "dog", "duck", "dove"}), List.of("z", "dog", "du", "dov"));
        check(findPrefixes(new String[]{"geeksgeeks", "geeksquiz", "geeksforgeeks"}), List.of("geeksg", "geeksq", "geeksf"));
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

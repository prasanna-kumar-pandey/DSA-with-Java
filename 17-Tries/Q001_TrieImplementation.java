/*
 * Problem   : Implement TRIE | INSERT | SEARCH | STARTSWITH
 * Sheets    : Striver A2Z #439 (Step 17.1: Theory) · Love Babbar 450 #373 (Trie)
 * Practice  : https://leetcode.com/problems/implement-trie-prefix-tree/
 *
 * QUESTION
 * Implement a Trie with insert(word), search(word) and startsWith(prefix).
 *
 * APPROACH
 * Each node has `Node[26] next` and `boolean end`. Insert creates missing nodes and marks the last; search walks the word and checks `end`; startsWith only needs the walk to succeed.
 *
 * COMPLEXITY: O(L) per operation, O(total characters · 26) space
 *
 * Run: java Q001_TrieImplementation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_TrieImplementation {
    static class Trie {
        private static class Node { Node[] next = new Node[26]; boolean end; }
        private final Node root = new Node();

        void insert(String w) {
            Node cur = root;
            for (char c : w.toCharArray()) {
                if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
                cur = cur.next[c - 'a'];
            }
            cur.end = true;
        }

        private Node walk(String s) {
            Node cur = root;
            for (char c : s.toCharArray()) { cur = cur.next[c - 'a']; if (cur == null) return null; }
            return cur;
        }

        boolean search(String w) { Node n = walk(w); return n != null && n.end; }
        boolean startsWith(String p) { return walk(p) != null; }
    }

    public static void main(String[] args) {
        Trie t = new Trie();
        t.insert("apple");
        check(t.search("apple"), true);
        check(t.search("app"), false);
        check(t.startsWith("app"), true);
        t.insert("app");
        check(t.search("app"), true);
        check(t.startsWith("b"), false);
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

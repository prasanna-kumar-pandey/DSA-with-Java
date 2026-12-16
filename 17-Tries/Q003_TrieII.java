/*
 * Problem   : Implement Trie – 2 (Prefix Tree)
 * Sheets    : Striver A2Z #440 (Step 17.2: Problems)
 * Practice  : https://takeuforward.org/data-structure/implement-trie-ii/
 *
 * QUESTION
 * Implement a Trie supporting insert(word), countWordsEqualTo(word), countWordsStartingWith(prefix) and erase(word) (duplicates allowed).
 *
 * APPROACH
 * Each node keeps `pass` (words going through it) and `end` (words ending here). Insert increments both along the path; erase decrements them; counts are read at the last node of the walk.
 *
 * COMPLEXITY: O(L) per operation
 *
 * Run: java Q003_TrieII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_TrieII {
    static class Trie {
        private static class Node { Node[] next = new Node[26]; int pass, end; }
        private final Node root = new Node();

        void insert(String w) {
            Node cur = root;
            for (char c : w.toCharArray()) {
                if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node();
                cur = cur.next[c - 'a'];
                cur.pass++;
            }
            cur.end++;
        }

        private Node walk(String s) {
            Node cur = root;
            for (char c : s.toCharArray()) { cur = cur.next[c - 'a']; if (cur == null || cur.pass == 0) return null; }
            return cur;
        }

        int countWordsEqualTo(String w) { Node n = walk(w); return n == null ? 0 : n.end; }
        int countWordsStartingWith(String p) { Node n = walk(p); return n == null ? 0 : n.pass; }

        void erase(String w) {
            if (countWordsEqualTo(w) == 0) return;
            Node cur = root;
            for (char c : w.toCharArray()) { cur = cur.next[c - 'a']; cur.pass--; }
            cur.end--;
        }
    }

    public static void main(String[] args) {
        Trie t = new Trie();
        t.insert("apple"); t.insert("apple"); t.insert("apps"); t.insert("apxl");
        check(t.countWordsEqualTo("apple"), 2);
        check(t.countWordsStartingWith("app"), 3);
        t.erase("apple");
        check(t.countWordsEqualTo("apple"), 1);
        check(t.countWordsStartingWith("ap"), 3);
        t.erase("apps");
        check(t.countWordsStartingWith("apps"), 0);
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

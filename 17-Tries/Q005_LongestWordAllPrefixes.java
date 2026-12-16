/*
 * Problem   : Longest String with All Prefixes
 * Sheets    : Striver A2Z #441 (Step 17.2: Problems)
 *
 * QUESTION
 * Find the longest string in the list such that every prefix of it is also in the list (ties → lexicographically smallest; "None" if no such string).
 *
 * APPROACH
 * Insert all words into a trie. A word is valid if every node on its path has the end flag set. Check each word and keep the best.
 *
 * COMPLEXITY: O(total characters)
 *
 * Run: java Q005_LongestWordAllPrefixes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_LongestWordAllPrefixes {
    static class Node { Node[] next = new Node[26]; boolean end; }

    static String completeString(String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node cur = root;
            for (char c : w.toCharArray()) { if (cur.next[c - 'a'] == null) cur.next[c - 'a'] = new Node(); cur = cur.next[c - 'a']; }
            cur.end = true;
        }
        String best = "";
        for (String w : words) {
            Node cur = root;
            boolean ok = true;
            for (char c : w.toCharArray()) { cur = cur.next[c - 'a']; if (!cur.end) { ok = false; break; } }
            if (ok && (w.length() > best.length() || (w.length() == best.length() && w.compareTo(best) < 0))) best = w;
        }
        return best.isEmpty() ? "None" : best;
    }

    public static void main(String[] args) {
        check(completeString(new String[]{"n", "ni", "nin", "ninj", "ninja", "ninga"}), "ninja");
        check(completeString(new String[]{"ab", "bc"}), "None");
        check(completeString(new String[]{"a", "b", "ab", "ba"}), "ab");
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

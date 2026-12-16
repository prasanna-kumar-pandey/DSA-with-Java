/*
 * Problem   : Number of Distinct Substrings in a String
 * Sheets    : Striver A2Z #442 (Step 17.2: Problems)
 * Practice  : https://takeuforward.org/data-structure/number-of-distinct-substrings-in-a-string-using-trie/
 *
 * QUESTION
 * Count the distinct substrings of a string (including the empty string, as in the Striver/CodeStudio version).
 *
 * APPROACH
 * Insert every suffix into a trie; every newly created node is a new distinct substring (a distinct path from the root). Answer = new nodes + 1 for the empty string.
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q007_DistinctSubstrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_DistinctSubstrings {
    static class Node { Node[] next = new Node[26]; }

    static int countDistinctSubstrings(String s) {
        Node root = new Node();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            Node cur = root;
            for (int j = i; j < s.length(); j++) {
                int c = s.charAt(j) - 'a';
                if (cur.next[c] == null) { cur.next[c] = new Node(); count++; }
                cur = cur.next[c];
            }
        }
        return count + 1;
    }

    static int brute(String s) {
        Set<String> set = new HashSet<>();
        for (int i = 0; i <= s.length(); i++) for (int j = i; j <= s.length(); j++) set.add(s.substring(i, j));
        return set.size();
    }

    public static void main(String[] args) {
        check(countDistinctSubstrings("abab"), 8);
        check(countDistinctSubstrings("ababa"), 10);
        check(countDistinctSubstrings("aaa"), 4);
        Random r = new Random(5);
        for (int t = 0; t < 100; t++) {
            StringBuilder sb = new StringBuilder();
            for (int i = r.nextInt(12); i > 0; i--) sb.append((char) ('a' + r.nextInt(3)));
            if (countDistinctSubstrings(sb.toString()) != brute(sb.toString())) throw new AssertionError(sb);
        }
        System.out.println("  100 random strings match the HashSet brute force   [OK]");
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

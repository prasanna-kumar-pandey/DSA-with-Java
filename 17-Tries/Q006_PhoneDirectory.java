/*
 * Problem   : Implement a Phone Directory
 * Sheets    : Love Babbar 450 #377 (Trie)
 *
 * QUESTION
 * For each prefix of the query string, list the distinct contacts that start with it in sorted order (["0"] if none).
 *
 * APPROACH
 * Insert the contacts into a trie whose nodes keep a sorted set of the contacts passing through them. Walk the query one character at a time; once a character is missing, every longer prefix also has no match.
 *
 * COMPLEXITY: Time O(total length · log n), Space O(total length · n) worst
 *
 * Run: java Q006_PhoneDirectory.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_PhoneDirectory {
    static class Node { Map<Character, Node> next = new HashMap<>(); TreeSet<String> words = new TreeSet<>(); }

    static List<List<String>> displayContacts(String[] contacts, String q) {
        Node root = new Node();
        for (String c : contacts) {
            Node cur = root;
            for (char ch : c.toCharArray()) { cur = cur.next.computeIfAbsent(ch, k -> new Node()); cur.words.add(c); }
        }
        List<List<String>> res = new ArrayList<>();
        Node cur = root;
        for (char ch : q.toCharArray()) {
            cur = cur == null ? null : cur.next.get(ch);
            res.add(cur == null ? List.of("0") : new ArrayList<>(cur.words));
        }
        return res;
    }

    public static void main(String[] args) {
        List<List<String>> r = displayContacts(new String[]{"geeikistest", "geeksforgeeks", "geeksfortest"}, "geeips");
        List<String> all = List.of("geeikistest", "geeksforgeeks", "geeksfortest");
        check(r, List.of(all, all, all, List.of("geeikistest"), List.of("0"), List.of("0")));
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

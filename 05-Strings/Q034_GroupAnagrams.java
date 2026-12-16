/*
 * Problem   : Given a sequence of words, print all anagrams together
 * Sheets    : Love Babbar 450 #82 (String) · Love Babbar 450 #376 (Trie)
 *
 * QUESTION
 * Group the words that are anagrams of each other (print all anagrams together).
 *
 * APPROACH
 * The key of a word is its sorted characters (or a 26-count signature); collect words in a map from key to list. (A trie keyed on the sorted word works the same way.)
 *
 * COMPLEXITY: Time O(n · L log L), Space O(n · L)
 *
 * Run: java Q034_GroupAnagrams.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_GroupAnagrams {
    static List<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            groups.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(w);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        check(groupAnagrams(new String[]{"act", "god", "cat", "dog", "tac"}), List.of(List.of("act", "cat", "tac"), List.of("god", "dog")));
        check(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}), List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat")));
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

/*
 * Problem   : Alien dictionary
 * Sheets    : Striver A2Z #355 (Step 15.3: Topo Sort and Problems) · Love Babbar 450 #346 (Graph)
 * Practice  : https://leetcode.com/problems/alien-dictionary/solution/
 *
 * QUESTION
 * Words are sorted in an alien language. Using the first k letters of the alphabet, find a valid order of the letters.
 *
 * APPROACH
 * Compare adjacent words: the first differing characters give an edge (earlier letter → later letter). Topologically sort the letters (Kahn). If a word is followed by its own proper prefix, the input is invalid.
 *
 * COMPLEXITY: Time O(total characters + k), Space O(k²)
 *
 * Run: java Q037_AlienDictionary.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_AlienDictionary {
    static String findOrder(String[] words, int k) {
        List<Set<Integer>> g = new ArrayList<>();
        for (int i = 0; i < k; i++) g.add(new HashSet<>());
        int[] indeg = new int[k];
        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i], b = words[i + 1];
            int j = 0;
            while (j < Math.min(a.length(), b.length()) && a.charAt(j) == b.charAt(j)) j++;
            if (j < Math.min(a.length(), b.length())) {
                if (g.get(a.charAt(j) - 'a').add(b.charAt(j) - 'a')) indeg[b.charAt(j) - 'a']++;
            } else if (a.length() > b.length()) return "";
        }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < k; i++) if (indeg[i] == 0) q.offer(i);
        StringBuilder sb = new StringBuilder();
        while (!q.isEmpty()) {
            int u = q.poll();
            sb.append((char) ('a' + u));
            for (int v : g.get(u)) if (--indeg[v] == 0) q.offer(v);
        }
        return sb.length() == k ? sb.toString() : "";
    }

    static boolean respects(String order, String[] words) {
        int[] rank = new int[26];
        for (int i = 0; i < order.length(); i++) rank[order.charAt(i) - 'a'] = i;
        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i], b = words[i + 1];
            int j = 0;
            while (j < Math.min(a.length(), b.length()) && a.charAt(j) == b.charAt(j)) j++;
            if (j < Math.min(a.length(), b.length()) && rank[a.charAt(j) - 'a'] > rank[b.charAt(j) - 'a']) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] w = {"baa", "abcd", "abca", "cab", "cad"};
        String order = findOrder(w, 4);
        check(order, "bdac");
        check(respects(order, w), true);
        check(findOrder(new String[]{"caa", "aaa", "aab"}, 3), "cab");
        check(findOrder(new String[]{"abc", "ab"}, 3), "");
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

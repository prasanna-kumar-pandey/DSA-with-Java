/*
 * Problem   : Word ladder –1
 * Sheets    : Striver A2Z #344 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #340 (Graph)
 * Practice  : https://leetcode.com/problems/word-ladder/
 *
 * QUESTION
 * Transform beginWord into endWord changing one letter at a time, every intermediate word in the dictionary. Return the length of the shortest sequence (counting both ends), or 0.
 *
 * APPROACH
 * BFS over words: for each word try all 26 letters at each position; words found in the remaining dictionary set are removed (visited) and enqueued with level + 1.
 *
 * COMPLEXITY: Time O(N · L · 26), Space O(N)
 *
 * Run: java Q025_WordLadder.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_WordLadder {
    static int ladderLength(String begin, String end, List<String> words) {
        Set<String> dict = new HashSet<>(words);
        if (!dict.contains(end)) return 0;
        Deque<String> q = new ArrayDeque<>(List.of(begin));
        dict.remove(begin);
        for (int level = 1; !q.isEmpty(); level++) {
            for (int s = q.size(); s > 0; s--) {
                char[] w = q.poll().toCharArray();
                if (new String(w).equals(end)) return level;
                for (int i = 0; i < w.length; i++) {
                    char orig = w[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        w[i] = c;
                        String nw = new String(w);
                        if (dict.remove(nw)) q.offer(nw);
                    }
                    w[i] = orig;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        check(ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog")), 5);
        check(ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")), 0);
        check(ladderLength("der", "dfs", List.of("des", "der", "dfr", "dgt", "dfs")), 3);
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

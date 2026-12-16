/*
 * Problem   : Word ladder –2
 * Sheets    : Striver A2Z #345 (Step 15.2: Problems on BFS/DFS)
 * Practice  : https://leetcode.com/problems/word-ladder-ii/
 *
 * QUESTION
 * Return all shortest transformation sequences from beginWord to endWord.
 *
 * APPROACH
 * BFS level by level recording, for every word, the level at which it was first reached. Then DFS backwards from endWord to beginWord, only stepping to words exactly one level lower — this lists all shortest paths without exploring longer ones.
 *
 * COMPLEXITY: Time O(N · L · 26 + output), Space O(N)
 *
 * Run: java Q027_WordLadderII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_WordLadderII {
    static List<List<String>> findLadders(String begin, String end, List<String> words) {
        Set<String> dict = new HashSet<>(words);
        List<List<String>> res = new ArrayList<>();
        if (!dict.contains(end)) return res;
        Map<String, Integer> level = new HashMap<>();
        level.put(begin, 0);
        Deque<String> q = new ArrayDeque<>(List.of(begin));
        dict.remove(begin);
        while (!q.isEmpty() && !level.containsKey(end)) {
            for (int s = q.size(); s > 0; s--) {
                String w = q.poll();
                for (String nb : neighbours(w)) if (dict.remove(nb)) { level.put(nb, level.get(w) + 1); q.offer(nb); }
            }
        }
        if (!level.containsKey(end)) return res;
        LinkedList<String> path = new LinkedList<>(List.of(end));
        back(end, begin, level, path, res);
        res.sort(Comparator.comparing(Object::toString));
        return res;
    }

    static List<String> neighbours(String w) {
        List<String> out = new ArrayList<>();
        char[] c = w.toCharArray();
        for (int i = 0; i < c.length; i++) {
            char o = c[i];
            for (char x = 'a'; x <= 'z'; x++) if (x != o) { c[i] = x; out.add(new String(c)); }
            c[i] = o;
        }
        return out;
    }

    static void back(String w, String begin, Map<String, Integer> level, LinkedList<String> path, List<List<String>> res) {
        if (w.equals(begin)) { res.add(new ArrayList<>(path)); return; }
        int l = level.get(w);
        for (String nb : neighbours(w)) {
            Integer nl = level.get(nb);
            if (nl != null && nl == l - 1) { path.addFirst(nb); back(nb, begin, level, path, res); path.removeFirst(); }
        }
    }

    public static void main(String[] args) {
        check(findLadders("hit", "cog", List.of("hot", "dot", "dog", "lot", "log", "cog")),
              List.of(List.of("hit", "hot", "dot", "dog", "cog"), List.of("hit", "hot", "lot", "log", "cog")));
        check(findLadders("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")), List.of());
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

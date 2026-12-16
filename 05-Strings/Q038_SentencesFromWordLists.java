/*
 * Problem   : Recursively print all sentences that can be formed from list of word lists
 * Sheets    : Love Babbar 450 #89 (String)
 *
 * QUESTION
 * Given lists of words, print every sentence that takes exactly one word from each list in order.
 *
 * APPROACH
 * Recursion over the list index, appending each word of the current list and recursing to the next list (a Cartesian product).
 *
 * COMPLEXITY: Time O(product of list sizes · lists), Space O(lists)
 *
 * Run: java Q038_SentencesFromWordLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_SentencesFromWordLists {
    static List<String> sentences(String[][] lists) {
        List<String> out = new ArrayList<>();
        build(lists, 0, new ArrayList<>(), out);
        return out;
    }

    static void build(String[][] lists, int i, List<String> cur, List<String> out) {
        if (i == lists.length) { out.add(String.join(" ", cur)); return; }
        for (String w : lists[i]) {
            cur.add(w);
            build(lists, i + 1, cur, out);
            cur.remove(cur.size() - 1);
        }
    }

    public static void main(String[] args) {
        List<String> s = sentences(new String[][]{{"you", "we"}, {"have", "are"}, {"sleep", "eat", "drink"}});
        check(s.size(), 12);
        check(s.get(0), "you have sleep");
        check(s.get(11), "we are drink");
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

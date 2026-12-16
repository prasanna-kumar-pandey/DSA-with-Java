/*
 * Problem   : Print all the permutations of the given string
 * Sheets    : Love Babbar 450 #57 (String) · Love Babbar 450 #267 (BackTracking)
 *
 * QUESTION
 * Print all distinct permutations of a string in lexicographic order.
 *
 * APPROACH
 * Sort the characters and backtrack: at each position try each unused character, skipping a character equal to the previous one when that previous one is unused (avoids duplicate permutations).
 *
 * COMPLEXITY: Time O(n · n!), Space O(n)
 *
 * Run: java Q012_PermutationsOfString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_PermutationsOfString {
    static List<String> permutations(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        List<String> out = new ArrayList<>();
        build(c, new boolean[c.length], new StringBuilder(), out);
        return out;
    }

    static void build(char[] c, boolean[] used, StringBuilder cur, List<String> out) {
        if (cur.length() == c.length) { out.add(cur.toString()); return; }
        for (int i = 0; i < c.length; i++) {
            if (used[i] || (i > 0 && c[i] == c[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            cur.append(c[i]);
            build(c, used, cur, out);
            cur.deleteCharAt(cur.length() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        check(permutations("ABC"), List.of("ABC", "ACB", "BAC", "BCA", "CAB", "CBA"));
        check(permutations("AAB"), List.of("AAB", "ABA", "BAA"));
        check(permutations("abcd").size(), 24);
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

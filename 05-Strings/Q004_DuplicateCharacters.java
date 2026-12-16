/*
 * Problem   : Find Duplicate characters in a string
 * Sheets    : Love Babbar 450 #49 (String)
 *
 * QUESTION
 * Print the characters that occur more than once in a string together with their counts (in order of first appearance).
 *
 * APPROACH
 * Count with a LinkedHashMap (keeps insertion order) and keep entries with count > 1.
 *
 * COMPLEXITY: Time O(n), Space O(alphabet)
 *
 * Run: java Q004_DuplicateCharacters.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_DuplicateCharacters {
    static Map<Character, Integer> duplicates(String s) {
        Map<Character, Integer> cnt = new LinkedHashMap<>();
        for (char c : s.toCharArray()) cnt.merge(c, 1, Integer::sum);
        cnt.values().removeIf(c -> c < 2);
        return cnt;
    }

    public static void main(String[] args) {
        check(duplicates("geeksforgeeks").toString(), "{g=2, e=4, k=2, s=2}");
        check(duplicates("geeksforgeeks").keySet().toString(), "[g, e, k, s]");
        check(duplicates("abc").isEmpty(), true);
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

/*
 * Problem   : Find the first repeated word in string.
 * Sheets    : Love Babbar 450 #75 (String)
 *
 * QUESTION
 * Find the first word in a sentence that repeats (the earliest second occurrence), or "none".
 *
 * APPROACH
 * Scan the words left to right with a HashSet; the first word already present is the answer.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q029_FirstRepeatedWord.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_FirstRepeatedWord {
    static String firstRepeated(String s) {
        Set<String> seen = new HashSet<>();
        for (String w : s.split("\\s+")) if (!seen.add(w)) return w;
        return "none";
    }

    public static void main(String[] args) {
        check(firstRepeated("Ravi had been saying that he had been there"), "had");
        check(firstRepeated("Ravi had been saying that"), "none");
        check(firstRepeated("he had had he"), "had");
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

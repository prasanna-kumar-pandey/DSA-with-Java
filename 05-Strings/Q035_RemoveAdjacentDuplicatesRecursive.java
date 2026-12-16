/*
 * Problem   : Recursively remove all adjacent duplicates
 * Sheets    : Love Babbar 450 #84 (String)
 *
 * QUESTION
 * Recursively remove every run of adjacent equal characters (the whole run disappears), repeating until no adjacent duplicates remain.
 *
 * APPROACH
 * One pass deletes every run of length ≥ 2 and keeps single characters; repeat passes until the string stops changing (each pass is O(n), at most n/2 passes).
 *
 * COMPLEXITY: Time O(n²) worst, Space O(n)
 *
 * Run: java Q035_RemoveAdjacentDuplicatesRecursive.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_RemoveAdjacentDuplicatesRecursive {
    static String rremove(String s) {
        while (true) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); ) {
                int j = i;
                while (j < s.length() && s.charAt(j) == s.charAt(i)) j++;
                if (j - i == 1) sb.append(s.charAt(i));
                i = j;
            }
            if (sb.length() == s.length()) return s;
            s = sb.toString();
        }
    }

    public static void main(String[] args) {
        check(rremove("geeksforgeek"), "gksforgk");
        check(rremove("acaaabbbacdddd"), "acac");
        check(rremove("azxxzy"), "ay");
        check(rremove("caaabbbaac"), "");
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

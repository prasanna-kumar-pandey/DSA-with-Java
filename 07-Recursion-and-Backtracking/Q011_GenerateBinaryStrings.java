/*
 * Problem   : Generate all binary strings
 * Sheets    : Striver A2Z #159 (Step 7.2: Subsequences Pattern)
 *
 * QUESTION
 * Generate all binary strings of length n that have no two consecutive 1s, in increasing order.
 *
 * APPROACH
 * Build character by character: we can always append '0'; we can append '1' only if the last character is not '1'.
 *
 * COMPLEXITY: Time O(Fib(n) · n) — the count of valid strings is a Fibonacci number, Space O(n)
 *
 * Run: java Q011_GenerateBinaryStrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_GenerateBinaryStrings {
    static void gen(int n, StringBuilder cur, List<String> out) {
        if (cur.length() == n) { out.add(cur.toString()); return; }
        cur.append('0');
        gen(n, cur, out);
        cur.deleteCharAt(cur.length() - 1);
        if (cur.length() == 0 || cur.charAt(cur.length() - 1) != '1') {
            cur.append('1');
            gen(n, cur, out);
            cur.deleteCharAt(cur.length() - 1);
        }
    }

    static List<String> generate(int n) { List<String> out = new ArrayList<>(); gen(n, new StringBuilder(), out); return out; }

    public static void main(String[] args) {
        check(generate(3), List.of("000", "001", "010", "100", "101"));
        check(generate(4).size(), 8);
        check(generate(10).size(), 144);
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

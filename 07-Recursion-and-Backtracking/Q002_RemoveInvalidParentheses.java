/*
 * Problem   : Remove Invalid Parentheses
 * Sheets    : Love Babbar 450 #257 (BackTracking)
 *
 * QUESTION
 * Remove the minimum number of parentheses to make the string valid; return all possible results (sorted).
 *
 * APPROACH
 * BFS by number of removals: level 0 is the string itself; each level removes one more character. Stop at the first level that contains valid strings and return all of them (a set avoids duplicates).
 *
 * COMPLEXITY: Time O(n · 2^n) worst, Space O(2^n)
 *
 * Run: java Q002_RemoveInvalidParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_RemoveInvalidParentheses {
    static boolean valid(String s) {
        int bal = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') bal++;
            else if (c == ')' && --bal < 0) return false;
        }
        return bal == 0;
    }

    static List<String> removeInvalidParentheses(String s) {
        Set<String> level = new HashSet<>(List.of(s));
        while (true) {
            List<String> ok = new ArrayList<>();
            for (String x : level) if (valid(x)) ok.add(x);
            if (!ok.isEmpty()) { Collections.sort(ok); return ok; }
            Set<String> next = new HashSet<>();
            for (String x : level)
                for (int i = 0; i < x.length(); i++)
                    if (x.charAt(i) == '(' || x.charAt(i) == ')') next.add(x.substring(0, i) + x.substring(i + 1));
            level = next;
        }
    }

    public static void main(String[] args) {
        check(removeInvalidParentheses("()())()"), List.of("(())()", "()()()"));
        check(removeInvalidParentheses("(a)())()"), List.of("(a())()", "(a)()()"));
        check(removeInvalidParentheses(")("), List.of(""));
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

/*
 * Problem   : Generate Parenthesis
 * Sheets    : Striver A2Z #160 (Step 7.2: Subsequences Pattern)
 * Practice  : https://leetcode.com/problems/generate-parentheses/
 *
 * QUESTION
 * Generate all combinations of n pairs of well-formed parentheses.
 *
 * APPROACH
 * Add '(' while open < n; add ')' only while close < open. Every leaf at length 2n is valid.
 *
 * COMPLEXITY: Time O(Catalan(n) · n), Space O(n)
 *
 * Run: java Q013_GenerateParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_GenerateParentheses {
    static void gen(int n, int open, int close, StringBuilder cur, List<String> out) {
        if (cur.length() == 2 * n) { out.add(cur.toString()); return; }
        if (open < n) { cur.append('('); gen(n, open + 1, close, cur, out); cur.deleteCharAt(cur.length() - 1); }
        if (close < open) { cur.append(')'); gen(n, open, close + 1, cur, out); cur.deleteCharAt(cur.length() - 1); }
    }

    static List<String> generateParenthesis(int n) { List<String> out = new ArrayList<>(); gen(n, 0, 0, new StringBuilder(), out); return out; }

    public static void main(String[] args) {
        check(generateParenthesis(3), List.of("((()))", "(()())", "(())()", "()(())", "()()()"));
        check(generateParenthesis(1), List.of("()"));
        check(generateParenthesis(5).size(), 42);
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

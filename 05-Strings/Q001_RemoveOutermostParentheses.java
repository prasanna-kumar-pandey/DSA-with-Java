/*
 * Problem   : Remove outermost Paranthesis
 * Sheets    : Striver A2Z #108 (Step 5.1: Basic and Easy String Problems)
 * Practice  : https://leetcode.com/problems/remove-outermost-parentheses/
 *
 * QUESTION
 * A valid parentheses string is split into primitive parts (non-empty valid strings that cannot be split further). Remove the outermost pair of every primitive part, e.g. "(()())(())" → "()()()".
 *
 * APPROACH
 * Track the nesting depth. Append '(' only when the depth before it is > 0, and ')' only when the depth after it is > 0 — so the outermost brackets are skipped.
 *
 * COMPLEXITY: Time O(n), Space O(n) for the output
 *
 * Run: java Q001_RemoveOutermostParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_RemoveOutermostParentheses {
    static String removeOuter(String s) {
        StringBuilder sb = new StringBuilder();
        int depth = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') { if (depth > 0) sb.append(c); depth++; }
            else { depth--; if (depth > 0) sb.append(c); }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        check(removeOuter("(()())(())"), "()()()");
        check(removeOuter("(()())(())(()(()))"), "()()()()(())");
        check(removeOuter("()()"), "");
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

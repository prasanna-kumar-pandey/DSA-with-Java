/*
 * Problem   : Check for balanced parenthesis
 * Sheets    : Striver A2Z #203 (Step 9.1: Learning) · Love Babbar 450 #62 (String) · Love Babbar 450 #278 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/valid-parentheses/
 *
 * QUESTION
 * Check whether a string of brackets ()[]{} is balanced.
 *
 * APPROACH
 * Push opening brackets; for a closing bracket the stack top must be the matching opening one. At the end the stack must be empty.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q013_BalancedParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_BalancedParentheses {
    static boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') st.push(c);
            else {
                if (st.isEmpty()) return false;
                char o = st.pop();
                if ((c == ')' && o != '(') || (c == ']' && o != '[') || (c == '}' && o != '{')) return false;
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        check(isValid("()[]{}"), true);
        check(isValid("{([])}"), true);
        check(isValid("(]"), false);
        check(isValid("(("), false);
        check(isValid("]"), false);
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

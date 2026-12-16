/*
 * Problem   : Length of the Longest Valid Substring
 * Sheets    : Love Babbar 450 #290 (Stacks & Queues)
 *
 * QUESTION
 * Find the length of the longest valid (well-formed) parentheses substring.
 *
 * APPROACH
 * Stack of indexes with a base: push −1 first. '(' pushes its index; ')' pops — if the stack becomes empty push the current index as the new base, otherwise the valid length is i − peek().
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q014_LongestValidParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_LongestValidParentheses {
    static int longestValidParentheses(String s) {
        Deque<Integer> st = new ArrayDeque<>(List.of(-1));
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') st.push(i);
            else {
                st.pop();
                if (st.isEmpty()) st.push(i);
                else best = Math.max(best, i - st.peek());
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check(longestValidParentheses("((()"), 2);
        check(longestValidParentheses(")()())"), 4);
        check(longestValidParentheses("()(())("), 6);
        check(longestValidParentheses(""), 0);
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

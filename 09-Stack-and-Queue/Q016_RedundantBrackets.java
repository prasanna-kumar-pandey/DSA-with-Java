/*
 * Problem   : Expression contains redundant bracket or not
 * Sheets    : Love Babbar 450 #291 (Stacks & Queues)
 *
 * QUESTION
 * Does a valid expression contain redundant brackets (a pair that encloses nothing useful, e.g. "((a+b))" or "(a)")?
 *
 * APPROACH
 * Push characters onto a stack. On ')' pop until '('; if no operator was popped in between, the brackets are redundant.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q016_RedundantBrackets.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_RedundantBrackets {
    static boolean hasRedundant(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c != ')') { st.push(c); continue; }
            boolean op = false;
            while (st.peek() != '(') { char t = st.pop(); if ("+-*/".indexOf(t) >= 0) op = true; }
            st.pop();
            if (!op) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        check(hasRedundant("((a+b))"), true);
        check(hasRedundant("(a+(b)/c)"), true);
        check(hasRedundant("(a+b*(c-d))"), false);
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

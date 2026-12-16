/*
 * Problem   : Evaluation of Postfix expression
 * Sheets    : Love Babbar 450 #284 (Stacks & Queues)
 *
 * QUESTION
 * Evaluate a postfix expression of single-digit operands and + − * /.
 *
 * APPROACH
 * Scan left to right: push operands; for an operator pop b then a and push a op b.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q012_PostfixEvaluation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_PostfixEvaluation {
    static int evaluatePostfix(String s) {
        Deque<Integer> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) { st.push(c - '0'); continue; }
            int b = st.pop(), a = st.pop();
            st.push(c == '+' ? a + b : c == '-' ? a - b : c == '*' ? a * b : a / b);
        }
        return st.pop();
    }

    public static void main(String[] args) {
        check(evaluatePostfix("231*+9-"), -4);
        check(evaluatePostfix("123+*8-"), -3);
        check(evaluatePostfix("52/"), 2);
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

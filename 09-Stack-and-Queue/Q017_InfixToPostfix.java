/*
 * Problem   : Infix to Postfix Conversion using Stack
 * Sheets    : Striver A2Z #205 (Step 9.2: Prefix, Infix, PostFix Conversion Problems)
 * Practice  : https://takeuforward.org/data-structure/infix-to-postfix/
 *
 * QUESTION
 * Convert an infix expression (single-letter or digit operands, + - * / ^ and parentheses) to postfix.
 *
 * APPROACH
 * Operands go to the output. '(' is pushed. ')' pops until '('. An operator pops operators of higher precedence (or equal, unless it is the right-associative '^') before being pushed. Pop the rest at the end.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q017_InfixToPostfix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_InfixToPostfix {
    static int prec(char c) { return c == '^' ? 3 : (c == '*' || c == '/') ? 2 : (c == '+' || c == '-') ? 1 : -1; }

    static String infixToPostfix(String s) {
        StringBuilder out = new StringBuilder();
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) out.append(c);
            else if (c == '(') st.push(c);
            else if (c == ')') { while (st.peek() != '(') out.append(st.pop()); st.pop(); }
            else {
                while (!st.isEmpty() && st.peek() != '(' && (prec(st.peek()) > prec(c) || (prec(st.peek()) == prec(c) && c != '^'))) out.append(st.pop());
                st.push(c);
            }
        }
        while (!st.isEmpty()) out.append(st.pop());
        return out.toString();
    }

    public static void main(String[] args) {
        check(infixToPostfix("a+b*(c^d-e)^(f+g*h)-i"), "abcd^e-fgh*+^*+i-");
        check(infixToPostfix("A*(B+C)/D"), "ABC+*D/");
        check(infixToPostfix("a^b^c"), "abc^^");
        check(infixToPostfix("a-b-c"), "ab-c-");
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

/*
 * Problem   : Convert Infix To Prefix Notation
 * Sheets    : Striver A2Z #210 (Step 9.2: Prefix, Infix, PostFix Conversion Problems)
 * Practice  : https://takeuforward.org/data-structure/infix-to-prefix/
 *
 * QUESTION
 * Convert an infix expression to prefix.
 *
 * APPROACH
 * Reverse the infix string and swap '(' with ')'; convert to postfix (with the associativity rule mirrored: equal-precedence operators are popped only for '^'); reverse the result.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q027_InfixToPrefix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_InfixToPrefix {
    static int prec(char c) { return c == '^' ? 3 : (c == '*' || c == '/') ? 2 : (c == '+' || c == '-') ? 1 : -1; }

    static String infixToPrefix(String infix) {
        StringBuilder rev = new StringBuilder(infix).reverse();
        for (int i = 0; i < rev.length(); i++) {
            if (rev.charAt(i) == '(') rev.setCharAt(i, ')');
            else if (rev.charAt(i) == ')') rev.setCharAt(i, '(');
        }
        StringBuilder out = new StringBuilder();
        Deque<Character> st = new ArrayDeque<>();
        for (char c : rev.toString().toCharArray()) {
            if (Character.isLetterOrDigit(c)) out.append(c);
            else if (c == '(') st.push(c);
            else if (c == ')') { while (st.peek() != '(') out.append(st.pop()); st.pop(); }
            else {
                while (!st.isEmpty() && st.peek() != '(' && (prec(st.peek()) > prec(c) || (prec(st.peek()) == prec(c) && c == '^'))) out.append(st.pop());
                st.push(c);
            }
        }
        while (!st.isEmpty()) out.append(st.pop());
        return out.reverse().toString();
    }

    public static void main(String[] args) {
        check(infixToPrefix("(A-B/C)*(A/K-L)"), "*-A/BC-/AKL");
        check(infixToPrefix("x+y*z/w+u"), "++x/*yzwu");
        check(infixToPrefix("a-b-c"), "--abc");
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

/*
 * Problem   : Arithmetic Expression evaluation
 * Sheets    : Love Babbar 450 #283 (Stacks & Queues)
 *
 * QUESTION
 * Evaluate an infix arithmetic expression with integers, + − * /, parentheses and spaces (integer division).
 *
 * APPROACH
 * Two stacks (Dijkstra's shunting idea): numbers and operators. On an operator, first apply every operator on the stack with greater or equal precedence; '(' is pushed; on ')' apply operators back to '('. Finally apply the rest.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q010_ExpressionEvaluation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_ExpressionEvaluation {
    static int prec(char op) { return op == '+' || op == '-' ? 1 : op == '*' || op == '/' ? 2 : 0; }

    static void apply(Deque<Long> nums, Deque<Character> ops) {
        long b = nums.pop(), a = nums.pop();
        char op = ops.pop();
        nums.push(op == '+' ? a + b : op == '-' ? a - b : op == '*' ? a * b : a / b);
    }

    static long evaluate(String s) {
        Deque<Long> nums = new ArrayDeque<>();
        Deque<Character> ops = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') continue;
            if (Character.isDigit(c)) {
                long v = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) v = v * 10 + (s.charAt(i++) - '0');
                i--;
                nums.push(v);
            } else if (c == '(') ops.push(c);
            else if (c == ')') { while (ops.peek() != '(') apply(nums, ops); ops.pop(); }
            else {
                while (!ops.isEmpty() && prec(ops.peek()) >= prec(c)) apply(nums, ops);
                ops.push(c);
            }
        }
        while (!ops.isEmpty()) apply(nums, ops);
        return nums.pop();
    }

    public static void main(String[] args) {
        check(evaluate("10 + 2 * 6"), 22L);
        check(evaluate("100 * 2 + 12"), 212L);
        check(evaluate("100 * ( 2 + 12 ) / 14"), 100L);
        check(evaluate("(1+(4+5+2)-3)+(6+8)"), 23L);
        check(evaluate("10 - 4 - 3"), 3L);                 // left associative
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

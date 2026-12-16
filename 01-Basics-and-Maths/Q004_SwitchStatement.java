/*
 * Problem   : Switch Statement
 * Sheets    : Striver A2Z #4 (Step 1.1: Things to Know in C++/Java/Python or any language)
 *
 * QUESTION
 * Given a day number 1–7, print the day name; given an operator character, compute the result. Use the classic `switch` and the modern arrow `switch` expression.
 *
 * APPROACH
 * Classic switch needs `break` to stop fall-through. Java 14+ switch expressions (`case 1 -> ...`) return a value and never fall through.
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q004_SwitchStatement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_SwitchStatement {
    static String dayName(int d) {
        String name;
        switch (d) {
            case 1: name = "Monday"; break;
            case 2: name = "Tuesday"; break;
            case 3: name = "Wednesday"; break;
            case 4: name = "Thursday"; break;
            case 5: name = "Friday"; break;
            case 6: name = "Saturday"; break;
            case 7: name = "Sunday"; break;
            default: name = "Invalid";
        }
        return name;
    }

    static int calc(int a, char op, int b) {
        return switch (op) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> {
                if (b == 0) throw new ArithmeticException("divide by zero");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("bad operator " + op);
        };
    }

    public static void main(String[] args) {
        check(dayName(3), "Wednesday");
        check(dayName(9), "Invalid");
        check(calc(7, '*', 6), 42);
        check(calc(7, '/', 2), 3);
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
